package julay.compiler

import java.io.File
import java.nio.file.Files
import kotlin.io.path.writeText
import kotlin.test.Test
import kotlin.test.assertFalse
import kotlin.test.assertTrue
import kotlin.test.fail

/**
 * Regressions for Go backend bugs that passed Julay typechecking but failed `go build`:
 * - obj field `key` clashing with generated `Key()` (Keyer)
 * - duplicate `arg :=` across actions in one `run()` (Go switch shares scope)
 * - unused hub-bound locals when a service has no clients
 */
class GoCodegenCollisionTest {

    @Test
    fun objFieldNamedKeyDoesNotClashWithKeyMethod() {
        val dir = Files.createTempDirectory("go-key-field")
        val buildDir = File("KeyFieldObj-jul-build")
        try {
            val src = dir.resolve("key_field.jul")
            src.writeText(
                """
                import julay.funlib.exitProgram

                type Entry {
                    key : String
                    n : Int
                }

                static proc S {
                    var e : Entry
                    constructor initially(args : List<String>) {
                        transit:
                            e := Entry { key := "a", n := 1 }
                    }
                    internal transition done() {
                        guard: e.key = "a"
                        after: exitProgram(0)
                    }
                }
                proc KeyFieldObj := S
                compile KeyFieldObj
                """.trimIndent(),
            )
            compileJulFile(src, keepBuild = true)
            assertTrue(File("KeyFieldObj").exists(), "expected KeyFieldObj binary")
            val goText = readGo(buildDir)
            assertTrue(
                goText.contains("Key_ string") || goText.contains("\tKey_ "),
                "field key should mangle to Key_ to avoid Key() clash;\n$goText",
            )
            assertTrue(
                Regex("""func \(v Entry\) Key\(\) string""").containsMatchIn(goText),
                "Entry should still implement Key();\n$goText",
            )
            assertTrue(
                goText.contains("v.Key_") || goText.contains("(e).Key_") || goText.contains("e.Key_"),
                "field reads should use Key_;\n$goText",
            )
            assertFalse(
                Regex("""type Entry struct \{[^}]*\bKey string""").containsMatchIn(goText),
                "must not emit field Key alongside Key() method;\n$goText",
            )
        } finally {
            dir.toFile().deleteRecursively()
            buildDir.deleteRecursively()
            File("KeyFieldObj").delete()
            File("KeyFieldObj.jar").delete()
        }
    }

    @Test
    fun duplicateArgNameAcrossActionsCompiles() {
        val dir = Files.createTempDirectory("go-dup-arg")
        val buildDir = File("DupArgBind-jul-build")
        try {
            val src = dir.resolve("dup_arg.jul")
            src.writeText(
                """
                import julay.funlib.exitProgram

                static proc Hub {
                    var a : String
                    var b : String
                    constructor initially(args : List<String>) {
                        transit:
                            a := "x"
                            b := "y"
                    }
                    service transition first(key : String) {
                        guard: key = a
                    }
                    service transition second(key : String) {
                        guard: key = b
                    }
                }
                static proc Client {
                    var step : String
                    constructor initially(args : List<String>) {
                        transit: step := "one"
                    }
                    client transition first(key : String) {
                        guard: step = "one" & key = "x"
                        transit: step := "two"
                    }
                    client transition second(key : String) {
                        guard: step = "two" & key = "y"
                        transit: step := "done"
                    }
                    internal transition exitSystem() {
                        guard: step = "done"
                        after: exitProgram(0)
                    }
                }
                proc DupArgBind := Hub || Client
                compile DupArgBind
                """.trimIndent(),
            )
            compileJulFile(src, keepBuild = true)
            assertTrue(File("DupArgBind").exists(), "expected DupArgBind binary")
            val goText = readGo(buildDir)
            // Scoped locals: arg_key_first / arg_key_second (not two bare `key :=` in one run).
            assertTrue(
                goText.contains("arg_key_first") && goText.contains("arg_key_second"),
                "expected action-scoped arg locals;\n$goText",
            )
        } finally {
            dir.toFile().deleteRecursively()
            buildDir.deleteRecursively()
            File("DupArgBind").delete()
            File("DupArgBind.jar").delete()
        }
    }

    @Test
    fun clientlessServiceBoundArgIsNotUnusedGoLocal() {
        val dir = Files.createTempDirectory("go-unused-svc")
        val buildDir = File("UnusedSvcArg-jul-build")
        try {
            val src = dir.resolve("unused_svc.jul")
            src.writeText(
                """
                import julay.funlib.exitProgram

                static proc Hub {
                    var n : Int
                    constructor initially(args : List<String>) {
                        transit: n := 0
                    }
                    service transition report(count : Int) {
                        guard: count = n
                    }
                    internal transition exitSystem() {
                        guard: true
                        after: exitProgram(0)
                    }
                }
                proc UnusedSvcArg := Hub
                compile UnusedSvcArg
                """.trimIndent(),
            )
            // Must succeed go build (unused count previously broke compilation).
            compileJulFile(src, keepBuild = true)
            assertTrue(File("UnusedSvcArg").exists(), "expected UnusedSvcArg binary")
            val goText = readGo(buildDir)
            assertTrue(
                goText.contains("_ = arg_count_report") || goText.contains("_ = count_report") ||
                    goText.contains("_ = count"),
                "hub-bound service arg should be referenced or discarded;\n$goText",
            )
        } finally {
            dir.toFile().deleteRecursively()
            buildDir.deleteRecursively()
            File("UnusedSvcArg").delete()
            File("UnusedSvcArg.jar").delete()
        }
    }

    @Test
    fun replyDataOnlyGoBuildAlwaysCommits() {
        val dir = Files.createTempDirectory("go-reply-data")
        val buildDir = File("ReplyDataGo-jul-build")
        try {
            val src = dir.resolve("reply_data.jul")
            src.writeText(
                """
                import julay.funlib.mapOf
                import julay.funlib.setOf
                import julay.funlib.exitProgram

                static proc Store {
                    var owners : Map<String, String> := mapOf()
                    constructor initially(args : List<String>) {}
                    service transition ownerOf(key : String, owner : String) {
                        guard:
                            owner = if (key in owners) { owners[key] } else { "" }
                    }
                }
                static proc Client {
                    var step : String := "lookup"
                    var putKey : String := "k1"
                    var known : String := ""
                    constructor initially(args : List<String>) {}
                    client transition ownerOf(key : String, owner : String) {
                        guard:
                            & step = "lookup"
                            & key = putKey
                        transit:
                            if (owner ~in setOf("")) {
                                known := owner
                                step := "done"
                            }
                    }
                    internal transition exitSystem() {
                        guard: step = "done"
                        after: exitProgram(0)
                    }
                }
                proc ReplyDataGo := Store || Client
                compile ReplyDataGo
                """.trimIndent(),
            )
            compileJulFile(src, keepBuild = true)
            assertTrue(File("ReplyDataGo").exists(), "expected ReplyDataGo binary")
            val goText = readGo(buildDir)
            assertTrue(
                goText.contains("replyMsg_"),
                "expected reply channel receive for ownerOf;\n$goText",
            )
            // Post-reply abort wrapped fire in `if (residual)`; data-only always fires after reply.
            assertFalse(
                Regex("""replyMsg_\w+\s*:=.*\n\s*if\s*\(""", RegexOption.MULTILINE)
                    .containsMatchIn(goText),
                "must not wrap sender fire in a post-reply residual if;\n$goText",
            )
        } finally {
            dir.toFile().deleteRecursively()
            buildDir.deleteRecursively()
            File("ReplyDataGo").delete()
            File("ReplyDataGo.jar").delete()
        }
    }

    @Test
    fun actionLetAfterEqualityBoundArgCompiles() {
        val dir = Files.createTempDirectory("go-let-after-arg")
        val buildDir = File("LetAfterEqArg-jul-build")
        try {
            val src = dir.resolve("let_after_eq.jul")
            src.writeText(
                """
                import julay.funlib.exitProgram
                import julay.funlib.mapOf

                static proc S {
                    var owners : Map<String, String>
                    var me : String
                    var done : Boolean
                    constructor initially(args : List<String>) {
                        transit:
                            owners := mapOf("a" to "alice")
                            me := "bob"
                            done := false
                    }
                    internal transition putIfOwner(key : String, val : Int) {
                        let iAmOwner : Boolean := if (key in owners) { owners[key] = me } else { false }
                        guard:
                            ~done & key = "a" & val = 1
                        transit:
                            if (iAmOwner) {
                                owners[key] := me
                            }
                            done := true
                    }
                    internal transition exitSystem() {
                        guard: done
                        after: exitProgram(0)
                    }
                }
                proc LetAfterEqArg := S
                compile LetAfterEqArg
                """.trimIndent(),
            )
            compileJulFile(src, keepBuild = true)
            assertTrue(File("LetAfterEqArg").exists(), "expected LetAfterEqArg binary")
            val goText = readGo(buildDir)
            // Equality-bound arg must be declared before the action-let that reads it.
            val keyIdx = goText.indexOf("arg_key_putIfOwner")
            val letIdx = goText.indexOf("iAmOwner__al")
            assertTrue(keyIdx >= 0, "expected arg_key_putIfOwner;\n$goText")
            assertTrue(letIdx >= 0, "expected iAmOwner__al;\n$goText")
            assertTrue(
                keyIdx < letIdx,
                "bound arg must precede action-let that uses it (key@$keyIdx let@$letIdx);\n$goText",
            )
        } finally {
            dir.toFile().deleteRecursively()
            buildDir.deleteRecursively()
            File("LetAfterEqArg").delete()
            File("LetAfterEqArg.jar").delete()
        }
    }

    @Test
    fun syncHandoffArgPrefixDoesNotShadowMsgType() {
        val dir = Files.createTempDirectory("go-arg-prefix")
        val buildDir = File("ArgPrefixHandoff-jul-build")
        try {
            val src = dir.resolve("arg_prefix.jul")
            src.writeText(
                """
                import julay.funlib.exitProgram
                import julay.funlib.println

                static proc S {
                    var n : Int
                    var done : Boolean
                    constructor initially(args : List<String>) {
                        transit:
                            n := 3
                            done := false
                    }
                    service transition handoff(msg : String) {
                        guard: ~done & (msg = n + "")
                        transit: done := true
                        after: println("coerce " + msg)
                    }
                    internal transition exitSystem() {
                        guard: done
                        after: exitProgram(0)
                    }
                }
                static proc T {
                    constructor initially(args : List<String>) {
                        transit:
                    }
                    client transition handoff(msg : String) {
                        guard: msg = "3"
                    }
                }
                proc ArgPrefixHandoff := S || T
                compile ArgPrefixHandoff
                """.trimIndent(),
            )
            compileJulFile(src, keepBuild = true)
            assertTrue(File("ArgPrefixHandoff").exists(), "expected ArgPrefixHandoff binary")
            val goText = readGo(buildDir)
            assertTrue(
                goText.contains("arg_msg_handoff"),
                "expected arg_msg_handoff local;\n$goText",
            )
            assertTrue(
                goText.contains("type msg_handoff struct"),
                "message type msg_handoff must remain usable;\n$goText",
            )
            assertFalse(
                Regex("""(?m)^\s*msg_handoff\s*:=""").containsMatchIn(goText),
                "must not declare a local named msg_handoff;\n$goText",
            )
            assertTrue(
                Regex("""payload_\w+\s*=\s*msg_handoff\{""").containsMatchIn(goText),
                "expected payload = msg_handoff{...};\n$goText",
            )
        } finally {
            dir.toFile().deleteRecursively()
            buildDir.deleteRecursively()
            File("ArgPrefixHandoff").delete()
            File("ArgPrefixHandoff.jar").delete()
        }
    }

    private fun readGo(buildDir: File): String {
        if (!buildDir.exists()) fail("missing $buildDir")
        return buildDir.listFiles()?.filter { it.extension == "go" }
            ?.joinToString("\n") { it.readText() }
            ?: fail("no .go files in $buildDir")
    }
}
