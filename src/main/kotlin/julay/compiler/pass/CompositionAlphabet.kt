package julay.compiler.pass

import julay.compiler.CompileError
import julay.compiler.OneLocCompileError
import julay.compiler.ProgramLoc
import julay.compiler.TwoLocsCompileError
import julay.compiler.ast.ASTNode
import julay.compiler.ast.HandlerRefExprNode
import julay.compiler.ast.ProcClassNode
import julay.compiler.ast.RootNode
import julay.compiler.decl.ActionDecl
import julay.compiler.decl.ProcClassDecl
import julay.compiler.decl.ProcDecl
import julay.program.Variable
import julay.program.action.SymbolicAction
import julay.program.action.TSAction
/** Identity of a leaf action offer for channel-key assignment (occurrence-scoped). */
data class LeafActionId(
    val pclassKey: String,
    val occurrenceId: String,
    val actionName: String,
    val isConstructor: Boolean,
)

/**
 * One action offer in a (possibly derived) alphabet.
 * [compositionHidden] means the offer was internalized by `||` matching (not source `internal`).
 * Ordinary peers get a private [channelKey]; service hubs keep the public action name while
 * meeting clients are marked composition-hidden.
 * [occurrenceId] distinguishes multiple occurrences of the same proc class.
 * [introducingAssembly] is the named proc/assembly that introduced this leaf (for TLA naming).
 * [isStatic] is true for `static proc` classes (hub / static-static sync shapes).
 * [parentClass] is inferred during binary `||` (ctor/return orientation): the parent class `A`.
 */
data class AlphabetOffer(
    val pclassKey: String,
    val occurrenceId: String,
    val introducingAssembly: String,
    val name: String,
    val args: List<Variable>,
    val modifier: TSAction.SyncRole,
    val isConstructor: Boolean,
    val loc: ProgramLoc,
    val channelKey: String,
    val compositionHidden: Boolean = false,
    val sourceInternal: Boolean = false,
    val isStatic: Boolean = false,
    val parentClass: String? = null,
    val isReturn: Boolean = false,
) {
    val isService: Boolean get() = modifier == TSAction.SyncRole.Service
    val isClient: Boolean get() = modifier == TSAction.SyncRole.Client
    @Deprecated("Use isService", ReplaceWith("isService"))
    val isProvider: Boolean get() = isService
    val leafId: LeafActionId get() = LeafActionId(pclassKey, occurrenceId, name, isConstructor)

    /** Local to one occurrence: `internal` (does not sync across classes). */
    val isLocal: Boolean get() = sourceInternal

    fun signatureCompatible(other: AlphabetOffer): Boolean =
        actionArgsCompatible(args, other.args) &&
            sourceInternal == other.sourceInternal &&
            // Ordinary must agree on modifier; service↔client may differ.
            (isService || other.isService || isClient || other.isClient || modifier == other.modifier)

    fun toSymbolicAction(): SymbolicAction =
        SymbolicAction(
            name = name,
            args = args,
            isInternal = sourceInternal,
            channelKey = channelKey,
        )
}

data class CompositionAlphabetResult(
    /** External alphabet (not source-internal or composition-hidden). */
    val external: List<AlphabetOffer>,
    /** All offers including hidden and source-internal (for channel binding / analyze). */
    val allOffers: List<AlphabetOffer>,
    val channelKeys: Map<LeafActionId, String>,
    /** Distinct leaf occurrences in left-to-right composition order. */
    val leafOccurrences: List<LeafOccurrence>,
    val errors: List<CompileError>,
)

/** One leaf proc-class occurrence in a composition (JAR / analyze / TLA). */
data class LeafOccurrence(
    val pclassName: String,
    val occurrenceId: String,
    /** Named assembly that introduced this occurrence (for TLA `{Class}_{Assembly}` renaming). */
    val introducingAssembly: String,
    /** Inferred parent proc class for a child occurrence (from `||` sync orientation). */
    val parentClass: String? = null,
)

private var scopeCounter = 0
private var occurrenceCounter = 0

private fun freshScopeId(hint: String): String {
    scopeCounter += 1
    val safe = hint.ifEmpty { "comp" }.replace(Regex("[^A-Za-z0-9_]"), "_")
    return "${safe}_$scopeCounter"
}

private fun freshOccurrenceId(pclass: String): String {
    occurrenceCounter += 1
    val safe = pclass.replace(Regex("[^A-Za-z0-9_]"), "_")
    return "${safe}_occ$occurrenceCounter"
}

/** Reset between compilations so codegen strings stay stable within a run when desired. */
fun resetCompositionScopeCounter() {
    scopeCounter = 0
    occurrenceCounter = 0
}

fun leafActionMap(ast: RootNode, procs: Set<String>, librariesInUse: Set<String>): Map<String, List<AlphabetOffer>> {
    return ast.declNodes()
        .flatMap { it.procClassPass(procs) }
        .associate { pc -> pc.name to pc.toAlphabetOffers() }
}

private fun ProcClassDecl.toAlphabetOffers(): List<AlphabetOffer> =
    transitions.map { it.toAlphabetOffer(name, isConstructor = false, isStatic = isStatic) } +
        constructors.map { it.toAlphabetOffer(name, isConstructor = true, isStatic = isStatic) }

/** Template offers (no occurrence id yet) for a leaf pclass. */
private fun ActionDecl.toAlphabetOffer(
    pclassKey: String,
    isConstructor: Boolean,
    isStatic: Boolean,
): AlphabetOffer {
    val sourceInternal = modifier == TSAction.SyncRole.Internal
    val channelKey = when {
        sourceInternal -> "$pclassKey#internal#${action.name}"
        else -> action.name
    }
    return AlphabetOffer(
        pclassKey = pclassKey,
        occurrenceId = "",
        introducingAssembly = pclassKey,
        name = action.name,
        args = action.args,
        modifier = modifier,
        isConstructor = isConstructor,
        loc = loc,
        channelKey = channelKey,
        compositionHidden = false,
        sourceInternal = sourceInternal,
        isStatic = isStatic,
        isReturn = isReturnAction,
    )
}

/**
 * Collect leaf occurrences under [root] by expanding named assemblies independently
 * (`M || M` yields two expansions). Left-to-right, occurrence-preserving.
 */
fun collectLeafOccurrences(
    root: ProcDecl,
    procDecls: List<ProcDecl>,
): List<LeafOccurrence> {
    resetCompositionScopeCounter()
    val procDeclMap = procDecls.associateBy { it.name }
    val out = mutableListOf<LeafOccurrence>()

    fun resolve(pd: ProcDecl): ProcDecl = procDeclMap[pd.name] ?: pd

    fun walk(pd: ProcDecl, introducingAssembly: String) {
        val resolved = resolve(pd)
        if (resolved.components.isEmpty()) {
            val pclass = resolved.name
            out += LeafOccurrence(
                pclassName = pclass,
                occurrenceId = freshOccurrenceId(pclass),
                introducingAssembly = introducingAssembly,
                parentClass = null,
            )
            return
        }
        // Each child component is an independent expansion; the assembly name for nested
        // named procs is that child's name when it has its own declaration.
        for (child in resolved.components) {
            val childResolved = resolve(child)
            val childIntro = if (childResolved.components.isNotEmpty() || child.name in procDeclMap) {
                child.name
            } else {
                introducingAssembly
            }
            walk(child, childIntro)
        }
    }

    walk(root, root.name)
    return out
}

/**
 * Compute the inductive alphabet of [root] (a JAR/analyze/TLA target), assigning private channel
 * keys to composition-hidden ordinary syncs so nested assemblies do not cross-sync on the same
 * surface name. Expands named assemblies by occurrence (`M || M` → two independent expansions).
 */
fun computeCompositionAlphabet(
    root: ProcDecl,
    procDecls: List<ProcDecl>,
    leafOffersByPclass: Map<String, List<AlphabetOffer>>,
): CompositionAlphabetResult {
    resetCompositionScopeCounter()
    val procDeclMap = procDecls.associateBy { it.name }
    val channelKeys = mutableMapOf<LeafActionId, String>()
    val errors = mutableListOf<CompileError>()
    val leafOccurrences = mutableListOf<LeafOccurrence>()
    val parentOfOcc = mutableMapOf<String, String>()

    fun recordKeys(offers: List<AlphabetOffer>) {
        offers.forEach { offer ->
            channelKeys[offer.leafId] = offer.channelKey
        }
    }

    fun resolve(pd: ProcDecl): ProcDecl = procDeclMap[pd.name] ?: pd

    fun stampLeafOffers(
        pclass: String,
        introducingAssembly: String,
    ): List<AlphabetOffer> {
        val occurrenceId = freshOccurrenceId(pclass)
        leafOccurrences += LeafOccurrence(pclass, occurrenceId, introducingAssembly, parentClass = null)
        val templates = leafOffersByPclass[pclass] ?: emptyList()
        val offers = templates.map { template ->
            val channelKey = when {
                template.sourceInternal -> "$occurrenceId#internal#${template.name}"
                else -> template.name
            }
            template.copy(
                occurrenceId = occurrenceId,
                introducingAssembly = introducingAssembly,
                channelKey = channelKey,
                parentClass = null,
            )
        }
        recordKeys(offers)
        return offers
    }

    fun alphabetOf(pd: ProcDecl, introducingAssembly: String, scopeHint: String): List<AlphabetOffer> {
        val resolved = resolve(pd)
        if (resolved.components.isEmpty()) {
            return stampLeafOffers(resolved.name, introducingAssembly)
        }
        val childAlphabets = resolved.components.map { child ->
            val childResolved = resolve(child)
            val childIntro = if (childResolved.components.isNotEmpty() || child.name in procDeclMap) {
                child.name
            } else {
                introducingAssembly
            }
            alphabetOf(child, childIntro, child.name)
        }
        if (childAlphabets.isEmpty()) return emptyList()
        var acc = childAlphabets[0]
        for (i in 1 until childAlphabets.size) {
            val scopeId = freshScopeId(if (i == 1) scopeHint.ifEmpty { resolved.name } else resolved.name)
            val (composed, composeErrors) = composeAlphabets(acc, childAlphabets[i], scopeId, parentOfOcc)
            errors.addAll(composeErrors)
            acc = composed
        }
        recordKeys(acc)
        return acc
    }

    val allOffers = alphabetOf(root, root.name, root.name)
    val parentByOcc = allOffers.mapNotNull { o -> o.parentClass?.let { o.occurrenceId to it } }.toMap()
    val stampedLeaves = leafOccurrences.map { lo ->
        lo.copy(parentClass = parentByOcc[lo.occurrenceId] ?: lo.parentClass)
    }

    val external = allOffers.filter { !it.isLocal && !it.compositionHidden }
    return CompositionAlphabetResult(
        external = external,
        allOffers = allOffers,
        channelKeys = channelKeys.toMap(),
        leafOccurrences = stampedLeaves,
        errors = errors,
    )
}

/**
 * Compose two alphabets under [scopeId]. Matching ordinary pairs become composition-hidden
 * with a private [scopeId]-scoped channel key. Service/client rules are local to this step.
 * Same proc-class on both sides never syncs (same-class rule).
 * Timers and source-internals are treated as settled/local and never re-sync.
 */
fun composeAlphabets(
    left: List<AlphabetOffer>,
    right: List<AlphabetOffer>,
    scopeId: String,
    parentOfOcc: MutableMap<String, String> = mutableMapOf(),
): Pair<List<AlphabetOffer>, List<CompileError>> {
    // Local (internal) and already composition-hidden offers never re-sync at an outer step;
    // they pass through with their channel keys (binary sync scoping).
    val leftSettled = left.filter { it.isLocal || it.compositionHidden }
    val rightSettled = right.filter { it.isLocal || it.compositionHidden }
    val leftExt = left.filter { !it.isLocal && !it.compositionHidden }
    val rightExt = right.filter { !it.isLocal && !it.compositionHidden }

    val errors = mutableListOf<CompileError>()
    val result = mutableListOf<AlphabetOffer>()
    // Seed occurrence→parent from already-stamped offers (prior compose steps).
    (left + right).forEach { o ->
        val p = o.parentClass ?: return@forEach
        parentOfOcc.putIfAbsent(o.occurrenceId, p)
    }
    fun withParents(offers: List<AlphabetOffer>): List<AlphabetOffer> =
        offers.map { o ->
            val p = parentOfOcc[o.occurrenceId] ?: o.parentClass
            if (p != null && o.parentClass != p) o.copy(parentClass = p) else o
        }
    result.addAll(withParents(leftSettled))
    result.addAll(withParents(rightSettled))

    val leftByName = leftExt.groupBy { it.name }
    val rightByName = rightExt.groupBy { it.name }
    val allNames = leftByName.keys + rightByName.keys

    for (name in allNames) {
        val l = withParents(leftByName[name].orEmpty())
        val r = withParents(rightByName[name].orEmpty())
        when {
            l.isEmpty() -> result.addAll(r)
            r.isEmpty() -> result.addAll(l)
            name == "initially" -> {
                // Multiple initially constructors are independent boots, not a sync pair.
                result.addAll(l)
                result.addAll(r)
            }
            else -> {
                val both = l + r
                val hasOrdinary = both.any {
                    it.modifier == TSAction.SyncRole.Default
                }
                val hasService = both.any { it.isService }
                val hasClient = both.any { it.isClient }
                if (hasOrdinary && (hasService || hasClient)) {
                    val ord = both.first { it.modifier == TSAction.SyncRole.Default }
                    val tagged = both.first { it.isService || it.isClient }
                    val tag = if (tagged.isService) "service" else "client"
                    errors.add(
                        TwoLocsCompileError(
                            ord.loc,
                            tagged.loc,
                            "Action \"$name\" cannot mix an untagged transition with a `$tag` " +
                                "transition; tag the client as `client` (or hide ordinary peers first)",
                        ),
                    )
                    result.addAll(l)
                    result.addAll(r)
                    continue
                }
                if (hasService) {
                    // Service stays external (further clients can still sync); clients that meet
                    // it leave the external alphabet. Keep the public channelKey (action name).
                    result.addAll(
                        (l + r).map { offer ->
                            if (offer.isClient) offer.copy(compositionHidden = true) else offer
                        },
                    )
                    continue
                }
                if (hasClient) {
                    // Clients never pairwise-hide with each other.
                    result.addAll(l)
                    result.addAll(r)
                    continue
                }
                val parentChild = inferAndPairParentChild(name, l, r, scopeId, errors, parentOfOcc)
                if (parentChild != null) {
                    result.addAll(parentChild)
                    continue
                }
                // Same pclass on both sides: allow unambiguous 1:1 pairing of distinct
                // *static* occurrences (e.g. with (i) { C1[i] || C2[i] } for Counter).
                // Dynamic same-class duplicates stay open for later shape checking.
                // Ambiguous multi-offer static sides still error.
                val classes = both.map { it.pclassKey }.toSet()
                if (classes.size == 1) {
                    val leftOne = l.singleOrNull()
                    val rightOne = r.singleOrNull()
                    val oneToOneStatic =
                        hasOrdinary &&
                            leftOne != null &&
                            rightOne != null &&
                            leftOne.isStatic &&
                            rightOne.isStatic &&
                            leftOne.occurrenceId != rightOne.occurrenceId &&
                            leftOne.signatureCompatible(rightOne)
                    if (oneToOneStatic) {
                        val hiddenKey = "$scopeId#$name"
                        result.addAll(l.map { it.copy(channelKey = hiddenKey, compositionHidden = true) })
                        result.addAll(r.map { it.copy(channelKey = hiddenKey, compositionHidden = true) })
                        continue
                    }
                    if (hasOrdinary && both.any { it.isStatic }) {
                        val pclass = classes.first()
                        val sample = both[0]
                        val other = both.getOrElse(1) { sample }
                        errors.add(
                            TwoLocsCompileError(
                                sample.loc,
                                other.loc,
                                "Multiple occurrences of \"$pclass\" expose unsynced action \"$name\" in the composition; " +
                                    "sync each occurrence with a different-class peer, tag the action `internal`, " +
                                    "or tag callers `client` with a single `service` for \"$name\"",
                            ),
                        )
                    }
                    result.addAll(l)
                    result.addAll(r)
                    continue
                }
                // All-dynamic with no orientable parent↔child edge: illegal.
                if (both.all { !it.isStatic }) {
                    val sample = both[0]
                    val other = both.firstOrNull { it.pclassKey != sample.pclassKey } ?: sample
                    errors.add(
                        TwoLocsCompileError(
                            sample.loc,
                            other.loc,
                            "Action \"$name\" has an illegal sync shape (dynamic-to-dynamic); " +
                                "nest the child under its parent with `||` so a constructor or return " +
                                "orients the parent↔child edge",
                        ),
                    )
                    result.addAll(l)
                    result.addAll(r)
                    continue
                }
                val ctorErr = childCtorPeerError(name, both)
                if (ctorErr != null) {
                    errors.add(ctorErr)
                    result.addAll(l)
                    result.addAll(r)
                    continue
                }
                // Ordinary hub / two-static: require matching signatures, then hide.
                val mismatch = findSignatureMismatch(l, r)
                if (mismatch != null) {
                    errors.add(
                        TwoLocsCompileError(
                            mismatch.first.loc,
                            mismatch.second.loc,
                            "Expected action \"$name\" to have the same signature on both sides of composition",
                        ),
                    )
                    result.addAll(l)
                    result.addAll(r)
                    continue
                }
                val hiddenKey = "$scopeId#$name"
                result.addAll(l.map { it.copy(channelKey = hiddenKey, compositionHidden = true) })
                result.addAll(r.map { it.copy(channelKey = hiddenKey, compositionHidden = true) })
            }
        }
    }
    // Propagate occurrence-level parents onto every offer of that occurrence.
    val stamped = result.map { o ->
        val p = parentOfOcc[o.occurrenceId] ?: return@map o
        if (o.parentClass != p) o.copy(parentClass = p) else o
    }
    return stamped to errors
}

private data class ParentChildOrient(val childClass: String, val parentClass: String)

/**
 * Orient parent↔child from ctor/return/prior edge; stamp [AlphabetOffer.parentClass]; hide pairs.
 * Child × every open parent-class offer (covers-all occurrences). Returns null when no
 * orientable parent↔child edge applies (caller handles hub / error paths).
 */
private fun inferAndPairParentChild(
    name: String,
    left: List<AlphabetOffer>,
    right: List<AlphabetOffer>,
    scopeId: String,
    errors: MutableList<CompileError>,
    parentOfOcc: MutableMap<String, String>,
): List<AlphabetOffer>? {
    val both = left + right
    val orient = orientParentChild(name, both, errors, parentOfOcc) ?: return null
    val stamped = stampInferredParent(both, orient, errors, parentOfOcc)
    val childOffers = stamped.filter { it.pclassKey == orient.childClass }
    val parentOffers = stamped.filter { it.pclassKey == orient.parentClass }
    if (childOffers.isEmpty() || parentOffers.isEmpty()) return null
    val keyed = mutableMapOf<LeafActionId, AlphabetOffer>()
    for (parent in parentOffers) {
        for (child in childOffers) {
            if (!parent.signatureCompatible(child) || parent.isConstructor) {
                errors.add(
                    TwoLocsCompileError(
                        parent.loc,
                        child.loc,
                        if (parent.isConstructor) {
                            "Action \"$name\": parent \"${orient.parentClass}\" cannot offer a constructor " +
                                "when syncing with child \"${orient.childClass}\""
                        } else {
                            "Expected action \"$name\" to have the same signature on both sides of composition"
                        },
                    ),
                )
                continue
            }
            val key = "$scopeId#$name#${orient.childClass}<${orient.parentClass}>"
            keyed[parent.leafId] = parent.copy(channelKey = key, compositionHidden = true)
            keyed[child.leafId] = child.copy(
                channelKey = key,
                compositionHidden = true,
                parentClass = orient.parentClass,
            )
        }
    }
    if (keyed.isEmpty()) return null
    return stamped.map { keyed[it.leafId] ?: it }
}

/** Infer child/parent class for this action meet, or null if not a parent↔child sync. */
private fun orientParentChild(
    name: String,
    both: List<AlphabetOffer>,
    errors: MutableList<CompileError>,
    parentOfOcc: MutableMap<String, String>,
): ParentChildOrient? {
    val classes = both.map { it.pclassKey }.distinct()
    if (classes.size < 2) return null

    // Occurrence-level prior parents that point at a peer in this meet.
    val prior = both.mapNotNull { o ->
        val p = o.parentClass ?: parentOfOcc[o.occurrenceId] ?: return@mapNotNull null
        if (p in classes && p != o.pclassKey) o.pclassKey to p else null
    }.distinct()
    if (prior.isNotEmpty()) {
        val childClasses = prior.map { it.first }.distinct()
        val parentClasses = prior.map { it.second }.distinct()
        if (childClasses.size == 1 && parentClasses.size == 1) {
            return ParentChildOrient(childClasses[0], parentClasses[0])
        }
        val sample = both.first()
        val other = both.firstOrNull { it.pclassKey != sample.pclassKey } ?: sample
        errors.add(
            TwoLocsCompileError(
                sample.loc,
                other.loc,
                "Action \"$name\" has conflicting inferred parents: " +
                    prior.joinToString("; ") { "\"${it.first}\" under \"${it.second}\"" },
            ),
        )
        return null
    }

    val ctorClasses = both.filter { it.isConstructor }.map { it.pclassKey }.distinct()
    if (ctorClasses.size >= 2) {
        val a = both.first { it.isConstructor }
        val b = both.first { it.isConstructor && it.pclassKey != a.pclassKey }
        errors.add(
            TwoLocsCompileError(
                a.loc,
                b.loc,
                "Action \"$name\" cannot sync constructor-to-constructor " +
                    "(\"${a.pclassKey}\" and \"${b.pclassKey}\")",
            ),
        )
        return null
    }
    if (ctorClasses.size == 1) {
        val child = ctorClasses[0]
        val parents = classes.filter { it != child }
        if (parents.size == 1) return ParentChildOrient(child, parents[0])
        if (parents.size > 1) {
            val ctor = both.first { it.isConstructor }
            errors.add(
                OneLocCompileError(
                    ctor.loc,
                    "Child constructor \"$name\" of \"$child\" is ambiguous: could parent under " +
                        parents.joinToString(" or ") { "\"$it\"" } + "; nest under one parent with `||`",
                ),
            )
            return null
        }
    }

    val returnClasses = both.filter { it.isReturn }.map { it.pclassKey }.distinct()
    if (returnClasses.size == 1) {
        val child = returnClasses[0]
        val parents = classes.filter { it != child }
        if (parents.size == 1) return ParentChildOrient(child, parents[0])
    }
    return null
}

private fun stampInferredParent(
    offers: List<AlphabetOffer>,
    orient: ParentChildOrient,
    errors: MutableList<CompileError>,
    parentOfOcc: MutableMap<String, String>,
): List<AlphabetOffer> =
    offers.map { o ->
        if (o.pclassKey != orient.childClass) return@map o
        val existing = o.parentClass ?: parentOfOcc[o.occurrenceId]
        when {
            existing == null -> {
                parentOfOcc[o.occurrenceId] = orient.parentClass
                o.copy(parentClass = orient.parentClass)
            }
            existing == orient.parentClass -> {
                parentOfOcc[o.occurrenceId] = orient.parentClass
                o.copy(parentClass = orient.parentClass)
            }
            else -> {
                errors.add(
                    OneLocCompileError(
                        o.loc,
                        "Proc \"${o.pclassKey}\" cannot have parent \"${orient.parentClass}\" " +
                            "(already under \"$existing\"); nest under one parent with `||`",
                    ),
                )
                o
            }
        }
    }

/** Exactly two classes where one offer's inferred parent is the other class. */
private fun isParentChildPair(offers: List<AlphabetOffer>): Boolean {
    val classes = offers.map { it.pclassKey }.distinct()
    if (classes.size != 2) return false
    return offers.any { o -> o.parentClass != null && o.parentClass in classes && o.parentClass != o.pclassKey }
}

/** A child constructor may only sync with its inferred parent. */
private fun childCtorPeerError(name: String, offers: List<AlphabetOffer>): CompileError? {
    val ctor = offers.firstOrNull { it.isConstructor && it.parentClass != null } ?: return null
    val peer = offers.firstOrNull { it.pclassKey != ctor.pclassKey && it.pclassKey != ctor.parentClass } ?: return null
    return TwoLocsCompileError(
        ctor.loc,
        peer.loc,
        "Child constructor \"$name\" of \"${ctor.pclassKey}\" may only sync with its parent \"${ctor.parentClass}\", " +
            "not \"${peer.pclassKey}\"",
    )
}

private fun findSignatureMismatch(
    left: List<AlphabetOffer>,
    right: List<AlphabetOffer>,
): Pair<AlphabetOffer, AlphabetOffer>? {
    val ref = left[0]
    for (o in left + right) {
        if (!ref.signatureCompatible(o)) return ref to o
    }
    // Also require a single offer per side for pairwise sync (Julay sync size 2), except a
    // static hub meeting several dynamic offers.
    val hub = (left + right).count { it.isStatic } == 1
    if (!hub && (left.size != 1 || right.size != 1)) {
        return left[0] to right[0]
    }
    return null
}

private fun findSignatureMismatch(offers: List<AlphabetOffer>): Pair<AlphabetOffer, AlphabetOffer>? {
    if (offers.isEmpty()) return null
    val ref = offers[0]
    for (o in offers) {
        if (!ref.signatureCompatible(o)) return ref to o
    }
    return null
}

/** Every `A.snd ~> A.rcv` handler reference in a before/after of a proc class. */
fun RootNode.handlerRefs(): List<HandlerRefExprNode> {
    val out = mutableListOf<HandlerRefExprNode>()
    fun walk(n: ASTNode) {
        if (n is HandlerRefExprNode) out += n
        n.children.forEach { walk(it) }
    }
    declNodes().filterIsInstance<ProcClassNode>()
        .flatMap { pc -> pc.localDecls().flatMap { it.constructors() + it.transitions() } }
        .flatMap { it.befores + it.afters }
        .forEach { walk(it) }
    return out
}

/** (class, action) pairs synced with the HTTP runtime: handler request ctors and response actions. */
fun RootNode.handlerRuntimeActions(): Set<Pair<String, String>> =
    handlerRefs().flatMap { listOf(it.handlerClass() to it.handlerCtor(), it.handlerClass() to it.handlerAction()) }.toSet()

/**
 * Ordinary offers still external after composition (candidates for sync / `unsynced`).
 * Includes unbound constructors other than `initially` (lifecycle / folded Init).
 */
fun unboundOrdinaryOffers(
    external: List<AlphabetOffer>,
    runtimeSynced: Set<Pair<String, String>> = emptySet(),
): List<AlphabetOffer> =
    external
        .filter { offer ->
            (offer.pclassKey to offer.name) !in runtimeSynced &&
                offer.name != "initially" &&
                !offer.isService &&
                !offer.isClient &&
                !offer.isLocal
        }
        .distinctBy { it.channelKey }

/**
 * Bidirectional ordinary-sync check (transitions and non-`initially` constructors):
 * - unbound ordinary not listed in [unsyncedAllowed] → error
 * - name in [unsyncedAllowed] but already synced or absent from the alphabet → error
 */
fun unboundOrdinaryActionErrors(
    alphabet: CompositionAlphabetResult,
    unsyncedAllowed: Collection<String> = emptyList(),
    runtimeSynced: Set<Pair<String, String>> = emptySet(),
    allowlistLoc: ProgramLoc? = null,
): List<CompileError> {
    val unbound = unboundOrdinaryOffers(alphabet.external, runtimeSynced)
    val unboundNames = unbound.map { it.name }.toSet()
    val allowed = unsyncedAllowed.toSet()
    val alphabetNames = alphabet.allOffers.map { it.name }.toSet()
    val errors = mutableListOf<CompileError>()

    for (offer in unbound.distinctBy { it.pclassKey to it.name }) {
        if (offer.name !in allowed) {
            errors += OneLocCompileError(
                offer.loc,
                "Action \"${offer.name}\" of \"${offer.pclassKey}\" is not synchronized with any peer; " +
                    "tag it `internal` if a solo step is intentional, or list it in " +
                    "`unsynced` on the composition spec",
            )
        }
    }

    val loc = allowlistLoc
        ?: alphabet.external.firstOrNull()?.loc
        ?: alphabet.allOffers.firstOrNull()?.loc
    for (name in allowed.sorted()) {
        when {
            name in unboundNames -> Unit
            name !in alphabetNames -> {
                if (loc != null) {
                    errors += OneLocCompileError(
                        loc,
                        "Action \"$name\" is listed in `unsynced` but is not in the composition alphabet",
                    )
                }
            }
            else -> {
                if (loc != null) {
                    errors += OneLocCompileError(
                        loc,
                        "Action \"$name\" is listed in `unsynced` but is synchronized with a peer",
                    )
                }
            }
        }
    }
    return errors
}

/**
 * Static procs may appear at most once in the top-level composition.
 */
fun staticOccurrenceErrors(
    leafOccurrences: List<LeafOccurrence>,
    leafOffersByPclass: Map<String, List<AlphabetOffer>>,
): List<CompileError> {
    val staticClasses = leafOffersByPclass
        .filter { (_, offers) -> offers.any { it.isStatic } }
        .keys
    val errors = mutableListOf<CompileError>()
    for ((pclass, occs) in leafOccurrences.groupBy { it.pclassName }) {
        if (pclass !in staticClasses) continue
        if (occs.size <= 1) continue
        val sampleLoc = leafOffersByPclass[pclass]?.firstOrNull()?.loc
        if (sampleLoc != null) {
            errors += OneLocCompileError(
                sampleLoc,
                "Static proc \"$pclass\" may appear at most once in the composition; found ${occs.size} occurrences",
            )
        }
    }
    return errors
}

/**
 * Action-shape rules for ordinary (non-service/client) multi-class offers that were not
 * composition-hidden by [composeAlphabets]:
 * - one static + any number of dynamics (hub)
 * - exactly two statics
 * - a single class (local / unsynced — allowed; warned separately)
 *
 * Names with service/client offers are skipped (compose handles them). Composition-hidden
 * ordinary pairs are also skipped.
 */
fun actionShapeErrors(allOffers: List<AlphabetOffer>): List<CompileError> {
    val errors = mutableListOf<CompileError>()
    val byName = allOffers
        .filter { !it.isLocal && it.name != "initially" }
        .groupBy { it.name }
    for ((name, offers) in byName) {
        if (offers.any { it.isService || it.isClient }) continue
        // Composition-hidden ordinary pairs were validated by composeAlphabets.
        val open = offers.filter { !it.compositionHidden }
        if (open.isEmpty()) continue
        val classes = open.map { it.pclassKey }.toSet()
        if (classes.size == 1) {
            val occs = open.distinctBy { it.occurrenceId }
            if (occs.size >= 2) {
                errors += TwoLocsCompileError(
                    occs[0].loc,
                    occs[1].loc,
                    "Multiple occurrences of \"${classes.first()}\" expose unsynced action \"$name\" in the composition; " +
                        "sync each occurrence with a different-class peer, tag the action `internal`, " +
                        "or tag callers `client` with a single `service` for \"$name\"",
                )
            }
            continue
        }
        if (classes.size == 0) continue
        val staticCount = classes.count { c -> open.any { it.pclassKey == c && it.isStatic } }
        val dynamicCount = classes.size - staticCount
        val sample = open.first()
        val ok = when {
            isParentChildPair(open) -> true
            staticCount == 1 -> true // hub: 1 static + any dynamics
            staticCount == 2 && dynamicCount == 0 -> true
            else -> false
        }
        if (!ok) {
            val shape = when {
                staticCount == 0 -> "dynamic-to-dynamic"
                staticCount >= 3 -> "three or more static classes"
                staticCount >= 2 && dynamicCount > 0 -> "two or more static classes plus a dynamic class"
                else -> "invalid participant set"
            }
            errors += OneLocCompileError(
                sample.loc,
                "Action \"$name\" has an illegal sync shape ($shape); " +
                    "allowed shapes are one static hub with any number of dynamics, " +
                    "exactly two static classes, a parent and its child, or a single class",
            )
        }
        val mismatch = findSignatureMismatch(open)
        if (mismatch != null) {
            errors += TwoLocsCompileError(
                mismatch.first.loc,
                mismatch.second.loc,
                "Expected action \"$name\" to have the same signature on every offering class",
            )
        }
    }
    return errors
}

/**
 * Alphabet integrity for JAR / analyze / check composition roots:
 * - static single-occurrence ([staticOccurrenceErrors])
 * - ordinary multi-class shape checks ([actionShapeErrors]) for non-hidden leftovers
 * - at most one service per action name (always when this pass runs)
 * - when [requireCompleteSync] is true (top-level JAR `compile` target only):
 *   every external client must have a service of the same name.
 *
 * Incomplete sync of `client` actions is allowed on intermediate assemblies and
 * TLA+ targets; only the compiled top-level JAR process must fully wire clients.
 * Unbound ordinary actions are checked separately via [unboundOrdinaryActionErrors]
 * (JAR always; TLA with optional `unsynced` allowlist on the composition Spec).
 *
 * Same-class ordinary duplicates are reported eagerly in [composeAlphabets] (JAR path).
 */
fun alphabetIntegrityErrors(
    alphabet: CompositionAlphabetResult,
    requireCompleteSync: Boolean = true,
    leafOffersByPclass: Map<String, List<AlphabetOffer>> = emptyMap(),
): List<CompileError> {
    val staticErrs = if (leafOffersByPclass.isNotEmpty()) {
        staticOccurrenceErrors(alphabet.leafOccurrences, leafOffersByPclass)
    } else {
        emptyList()
    }
    val shapeErrs = actionShapeErrors(alphabet.allOffers)
    val errors = mutableListOf<CompileError>()
    errors += staticErrs
    errors += shapeErrs

    val external = alphabet.external
    val serviceCountByName = external.filter { it.isService }.groupBy { it.name }
    for ((name, offers) in serviceCountByName) {
        val services = offers.distinctBy { it.occurrenceId }
        if (services.size >= 2) {
            val locs = services.map { it.loc }
            errors += if (locs.size >= 2) {
                TwoLocsCompileError(
                    locs[0],
                    locs[1],
                    "Action \"$name\" has more than one service in the composition",
                )
            } else {
                OneLocCompileError(
                    locs[0],
                    "Action \"$name\" has more than one service in the composition",
                )
            }
        }
    }

    if (!requireCompleteSync) return errors

    val serviceNames = serviceCountByName.keys
    for ((name, clients) in external.filter { it.isClient }.groupBy { it.name }) {
        if (name !in serviceNames) {
            errors += OneLocCompileError(
                clients.first().loc,
                "Action \"$name\" is tagged `client` but has no `service` in the composition",
            )
        }
    }
    return errors
}

/**
 * Parent/child rules on a whole composition alphabet:
 * - ambiguity: a parent action that could pair with two child classes, or with a child
 *   and a non-child class
 *
 * Child constructors syncing with a non-parent are reported while composing ([composeAlphabets]).
 */
fun childSyncErrors(alphabet: CompositionAlphabetResult): List<CompileError> {
    val errors = mutableListOf<CompileError>()
    val syncable = alphabet.allOffers.filter { !it.isLocal && it.name != "initially" }
    val byName = syncable.groupBy { it.name }
    for ((name, offers) in byName) {
        val parents = offers.filter { o -> offers.any { it.parentClass == o.pclassKey && it.pclassKey != o.pclassKey } }
            .map { it.pclassKey }.distinct()
        for (parent in parents) {
            val parentOffers = offers.filter { it.pclassKey == parent }
            val parentParents = parentOffers.mapNotNull { it.parentClass }.toSet()
            val peers = offers.filter { o ->
                o.pclassKey != parent &&
                    parentOffers.any { p -> canPair(p, o) } &&
                    (o.isStatic || o.parentClass == parent || o.pclassKey in parentParents)
            }.distinctBy { it.pclassKey }
            if (peers.size >= 2 && peers.any { it.parentClass == parent }) {
                errors += TwoLocsCompileError(
                    peers[0].loc,
                    peers[1].loc,
                    "Action \"$name\" of parent \"$parent\" is ambiguous: it could pair with " +
                        peers.joinToString(" and ") { "\"${it.pclassKey}\"" } + "; rename one side",
                )
            }
        }
    }
    return errors.distinctBy { it.toString() }
}

/** Service pairs with client, ordinary with ordinary; two clients (or two services) never sync. */
private fun canPair(a: AlphabetOffer, b: AlphabetOffer): Boolean = when {
    a.isService -> b.isClient
    a.isClient -> b.isService
    else -> !b.isService && !b.isClient
}

/**
 * Compiled-artifact rule: every occurrence with an inferred parent needs that parent class
 * present as a leaf in the flattened composition.
 */
fun childParentPresenceErrors(alphabet: CompositionAlphabetResult, rootName: String): List<CompileError> {
    val classes = alphabet.leafOccurrences.map { it.pclassName }.toSet()
    return alphabet.leafOccurrences
        .filter { it.parentClass != null && it.parentClass !in classes }
        .distinctBy { it.pclassName to it.parentClass }
        .map { occ ->
            val loc = alphabet.allOffers.firstOrNull { it.occurrenceId == occ.occurrenceId }?.loc
                ?: alphabet.allOffers.firstOrNull()?.loc
                ?: julay.compiler.SourceLoc(0 to 0)
            OneLocCompileError(
                loc,
                "Child \"${occ.pclassName}\" in \"$rootName\" requires its inferred parent " +
                    "\"${occ.parentClass}\" in the same composition",
            )
        }
}

/** Copy inferred parents from [alphabet] onto [leaves] by class occurrence order (L→R). */
fun applyInferredParents(leaves: List<SpecLeaf>, alphabet: CompositionAlphabetResult): List<SpecLeaf> {
    val parentsByClass = alphabet.leafOccurrences
        .groupBy { it.pclassName }
        .mapValues { (_, occs) -> occs.map { it.parentClass } }
    val seen = mutableMapOf<String, Int>()
    return leaves.map { leaf ->
        val idx = seen.getOrDefault(leaf.name, 0)
        seen[leaf.name] = idx + 1
        val parent = parentsByClass[leaf.name]?.getOrNull(idx)
        if (parent != null) leaf.copy(parentClass = parent) else leaf
    }
}
