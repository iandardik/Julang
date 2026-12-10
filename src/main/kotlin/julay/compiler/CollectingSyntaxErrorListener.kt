package julay.compiler

import julay.parser.JulayLexer
import org.antlr.v4.runtime.BaseErrorListener
import org.antlr.v4.runtime.BufferedTokenStream
import org.antlr.v4.runtime.Parser
import org.antlr.v4.runtime.RecognitionException
import org.antlr.v4.runtime.Recognizer
import org.antlr.v4.runtime.Token
import java.nio.file.Path

/**
 * Collects ANTLR syntax errors as [CompileError]s, with friendlier wording for
 * common mistakes (e.g. writing `then` in an if-expression).
 */
class CollectingSyntaxErrorListener(
    private val path: Path,
    private val errors: MutableList<CompileError>,
) : BaseErrorListener() {
    override fun syntaxError(
        recognizer: Recognizer<*, *>?,
        offendingSymbol: Any?,
        line: Int,
        charPositionInLine: Int,
        msg: String,
        e: RecognitionException?,
    ) {
        errors.add(
            OneLocCompileError(
                SourceLoc(Pair(line, line), path),
                rewriteSyntaxError(msg, offendingSymbol, recognizer),
            ),
        )
    }
}

internal fun rewriteSyntaxError(
    msg: String,
    offendingSymbol: Any? = null,
    recognizer: Recognizer<*, *>? = null,
): String {
    if (looksLikeThenAfterIf(offendingSymbol, recognizer) ||
        Regex("""extraneous input 'then' expecting""", RegexOption.IGNORE_CASE).containsMatchIn(msg) ||
        Regex("""mismatched input 'then'""", RegexOption.IGNORE_CASE).containsMatchIn(msg)
    ) {
        return "Unexpected \"then\" after if-condition; write if (cond) expr else expr " +
            "(Julay if-expressions do not use \"then\")"
    }
    // `name := ...` where grammar requires `name : Type := ...` (let / var / arg, etc.)
    if (msg.contains("mismatched input ':=' expecting ':'")) {
        val name = previousIdentifier(offendingSymbol, recognizer)
        return if (name != null) {
            "\"$name\" is missing a type declaration"
        } else {
            "Missing type declaration before \":=\"; expected \": Type\""
        }
    }

    // `TypeName(field := ...)` — object literals use braces, not call parentheses.
    // ANTLR often reports this as "no viable alternative at input '{Message(\n  field :='"
    // (inside a set) or `setOf(Message(\n  field :='`. Prefer the innermost type name.
    if (msg.contains("no viable alternative at input") && msg.contains(":=")) {
        val names = Regex("""([A-Za-z_][A-Za-z0-9_]*)\(""").findAll(msg).map { it.groupValues[1] }.toList()
        val name = names.lastOrNull()
        if (name != null && msg.substringAfter("$name(").contains(":=")) {
            return "Object values use braces: $name { field := ... }, not $name(...)"
        }
    }

    // `pos := Point(x := 0)` — parser finishes `Point` as an expression, then `(` is
    // "extraneous" at statement level. Same shape for invalid named call args.
    if (msg.contains("extraneous input '('") || msg.contains("mismatched input '('")) {
        objectLiteralNameAfterParen(offendingSymbol, recognizer)?.let { name ->
            return "Object values use braces: $name { field := ... }, not $name(...)"
        }
    }

    // `(1, 2)` mistaken for a list / tuple
    if (Regex("""no viable alternative at input '\([^']*,""").containsMatchIn(msg)) {
        return "Unexpected \"(...)\"; list values use listOf(a, b), not (a, b)"
    }

    // Old bracket / brace value literals
    if (
        Regex("""no viable alternative at input '\[[^\]]*\]?'""").containsMatchIn(msg) ||
        msg.contains("extraneous input '['") ||
        msg.contains("mismatched input '['")
    ) {
        return "Unexpected \"[...]\"; list values use listOf(...), map values use mapOf(k to v)"
    }
    if (
        Regex("""no viable alternative at input '\{[^}]*\}?'""").containsMatchIn(msg) ||
        msg.contains("extraneous input '{'")
    ) {
        // Keep obj-literal and sort-domain braces distinguishable when possible
        if (!msg.contains(":=")) {
            return "Unexpected \"{...}\" value; set values use setOf(...)"
        }
    }

    // Trailing comma in listOf(1,) / setOf(1,) / mapOf(...)
    if (Regex("""no viable alternative at input '[^']*,\s*\)'""").containsMatchIn(msg)) {
        return "Unexpected trailing comma in collection literal"
    }

    // ANTLR often embeds the rest of the file in `at input '...'` / `at: '...'`
    // after a bad string or recover-fail; keep a short one-line snippet.
    return "Syntax error: ${compactAntlrMessage(msg)}"
}

/** Collapse newlines and truncate long quoted payloads in ANTLR messages. */
internal fun compactAntlrMessage(msg: String, maxSnippet: Int = 60): String {
    // Prefer truncating quoted regions ANTLR uses for the offending text.
    val quoted = Regex("""'(?:\\'|[^'])*'""")
    return quoted.replace(msg) { mr ->
        val raw = mr.value
        // Strip surrounding quotes for shortening, then re-wrap.
        val inner = raw.substring(1, raw.length - 1)
            .replace("\\n", "\n")
            .replace("\\r", "")
            .replace("\\t", " ")
            .replace('\n', ' ')
            .replace('\r', ' ')
            .replace(Regex("""\s+"""), " ")
            .trim()
        val short = if (inner.length <= maxSnippet) {
            inner
        } else {
            inner.take(maxSnippet).trimEnd() + "…"
        }
        "'$short'"
    }.let { compacted ->
        // Also flatten any remaining newlines outside quotes.
        compacted.replace('\n', ' ').replace(Regex("""\s+"""), " ").trim()
    }
}

/**
 * Detect `if (...) then` — `then` is parsed as an identifier expression, so the
 * first syntax error may land later (e.g. on the then-branch body).
 */
private fun looksLikeThenAfterIf(
    offendingSymbol: Any?,
    recognizer: Recognizer<*, *>?,
): Boolean {
    val token = offendingSymbol as? Token ?: return false
    val parser = recognizer as? Parser ?: return false
    val stream = parser.tokenStream ?: return false
    // Collect recent default-channel tokens up to and including a nearby "then" ID.
    val recent = mutableListOf<Token>()
    var i = token.tokenIndex
    while (i >= 0 && recent.size < 40) {
        val t = stream.get(i)
        if (t.channel == Token.DEFAULT_CHANNEL) {
            recent.add(t)
        }
        i--
    }
    recent.reverse()
    // Find ID "then" followed eventually by our error region; require IF ... RPAREN before it.
    for (idx in recent.indices) {
        val t = recent[idx]
        if (t.type != JulayLexer.ID || t.text != "then") continue
        // Look left for IF ... RPAREN immediately before this then
        var j = idx - 1
        while (j >= 0 && recent[j].channel != Token.DEFAULT_CHANNEL) j--
        if (j < 0 || recent[j].type != JulayLexer.RPAREN) continue
        var k = j - 1
        var depth = 1
        while (k >= 0 && depth > 0) {
            when (recent[k].type) {
                JulayLexer.RPAREN -> depth++
                JulayLexer.LPAREN -> depth--
            }
            k--
        }
        // k now before matching LPAREN; previous should be IF
        while (k >= 0 && recent[k].channel != Token.DEFAULT_CHANNEL) k--
        if (k >= 0 && recent[k].type == JulayLexer.IF) return true
    }
    return false
}

/**
 * Recover the innermost callee of `outer(Inner(field := ...))` or `Inner(field := ...)`.
 */
private fun objectLiteralNameAfterParen(
    offendingSymbol: Any?,
    recognizer: Recognizer<*, *>?,
): String? {
    val token = offendingSymbol as? Token ?: return null
    val parser = recognizer as? Parser ?: return null
    val stream = parser.tokenStream ?: return null
    var name = previousIdentifier(token, parser) ?: return null
    // Recovery can report the opening parenthesis before the next tokens are buffered.
    (stream as? BufferedTokenStream)?.fill()
    fun nextDefault(after: Token): Token? =
        (after.tokenIndex + 1 until stream.size()).asSequence()
            .map { stream.get(it) }.firstOrNull { it.channel == Token.DEFAULT_CHANNEL }
    var open = token
    while (true) {
        val field = nextDefault(open)?.takeIf { it.type == JulayLexer.ID } ?: return null
        val separator = nextDefault(field) ?: return null
        when (separator.type) {
            JulayLexer.ASGN_EQ -> return name
            JulayLexer.LPAREN -> {
                name = field.text
                open = separator
            }
            else -> return null
        }
    }
}

private fun previousIdentifier(
    offendingSymbol: Any?,
    recognizer: Recognizer<*, *>?,
): String? {
    val token = offendingSymbol as? Token ?: return null
    val parser = recognizer as? Parser ?: return null
    val stream = parser.tokenStream ?: return null
    var i = token.tokenIndex - 1
    while (i >= 0) {
        val prev = stream.get(i)
        if (prev.channel != Token.DEFAULT_CHANNEL) {
            i--
            continue
        }
        return if (prev.type == JulayLexer.ID) prev.text else null
    }
    return null
}
