package julay.compiler.pass

import julay.compiler.ObjClassBuiltinRegistry
import julay.compiler.ast.*
import julay.compiler.decl.ActionDecl
import julay.compiler.decl.ProcClassDecl
import julay.compiler.decl.ProcDecl
import julay.compiler.decl.TransitUpdate
import julay.compiler.isDiscardBinding
import julay.program.action.TSAction
import julay.program.type.*

data class GoCodegenResult(
    val mainGo: String,
    val moduleName: String,
    val binaryName: String,
)

fun goCodegenPass(
    ast: RootNode,
    program: ProcDecl,
    procDecls: List<ProcDecl>,
    librariesInUse: Set<String> = emptySet(),
): GoCodegenResult {
    val leafMap = leafActionMap(ast, program.allProcNames(procDecls), librariesInUse)
    val alphabet = computeCompositionAlphabet(program, procDecls, leafMap)
    val occurrences = alphabet.leafOccurrences
    val distinctPclasses = occurrences.map { it.pclassName }.toSet()

    val procClasses = distinctPclasses.flatMap { proc ->
        ast.procClassPass(setOf(proc))
    }
    val procClassByName = procClasses.associateBy { it.name }
    val parentClassesOf: Map<String, Set<String>> = occurrences
        .filter { it.parentClass != null }
        .groupBy({ it.pclassName }, { it.parentClass!! })
        .mapValues { it.value.toSet() }

    val directionResult = computeChannelDirections(
        ast, program.allProcNames(procDecls), program, librariesInUse, procDecls,
    )
    // Parent↔child syncs use one channel per parent instance (canonical key per child class + action).
    val parentChildKeys = parentChildChannelKeys(alphabet)
    val directions = directionResult.directions
        .map { d -> parentChildKeys[d.channelKey]?.let { d.copy(channelKey = it.key) } ?: d }
        .distinctBy { Triple(it.channelKey, it.senderClass, it.receiverClass) }
    val parentChannels = parentChildKeys.values.distinct()
    // One Go channel per distinct composition channelKey (not merely per action name).
    val directionsByChannelKey = directions.groupBy { it.channelKey }
    val channelKeysByLeaf = alphabet.channelKeys.mapValues { (_, k) -> parentChildKeys[k]?.key ?: k }
    val handlerReplies = collectHandlerReplies(ast, distinctPclasses)

    val objClassDecls = ast.resolvedObjClassDecls()
        .filterNot { ObjClassBuiltinRegistry.isBuiltin(it.name) }
        .filterNot { decl -> decl.fields.any { it.type.containsUninterpretedType() } }

    val dynamicCtorNames = procClasses
        .filter { !it.isStatic }
        .flatMap { pc -> pc.constructors.map { it.action.name to pc.name } }
        .groupBy({ it.first }, { it.second })

    val sb = StringBuilder()
    // Body first so we can decide which std imports are needed.
    val bodySb = StringBuilder()

    // --- channel types & vars (non-local sync actions), one per channelKey ---
    val syncDirections = directions.filter { !it.isLocal }
    val emittedChannels = linkedSetOf<String>()
    for (dir in syncDirections) {
        val key = dir.channelKey
        if (!emittedChannels.add(key)) continue
        val an = key.toGoSafeIdent()
        val allForKey = directionsByChannelKey.getValue(key)
        val senderBound = allForKey.flatMap { it.senderBoundArgs }.distinct()
        val replyArgs = allForKey.flatMap { it.replyArgs }.distinct()
        val argTypes = resolveActionArgTypes(dir.actionName, procClassByName)

        if (replyArgs.isNotEmpty()) {
            bodySb.appendLine("type reply_$an struct {")
            for (arg in replyArgs) {
                val ty = argTypes[arg]?.toGoTypeString() ?: "any"
                bodySb.appendLine("\t${arg.toGoExportedIdent()} $ty")
            }
            bodySb.appendLine("}")
            bodySb.appendLine()
        }
        bodySb.appendLine("type msg_$an struct {")
        for (arg in senderBound) {
            val ty = argTypes[arg]?.toGoTypeString() ?: "any"
            bodySb.appendLine("\t${arg.toGoExportedIdent()} $ty")
        }
        if (replyArgs.isNotEmpty()) {
            bodySb.appendLine("\tReply chan reply_$an")
        }
        bodySb.appendLine("}")
        if (parentChannels.none { it.key == key }) {
            bodySb.appendLine("var ch_$an = make(chan msg_$an)")
        }
        bodySb.appendLine()
    }

    // --- obj structs ---
    for (obj in objClassDecls) {
        bodySb.appendLine("type ${obj.name} struct {")
        for (f in obj.fields) {
            bodySb.appendLine("\t${f.name.toGoObjFieldIdent()} ${f.type.toGoTypeString()}")
        }
        bodySb.appendLine("}")
        bodySb.appendLine()
        bodySb.appendLine("func (v ${obj.name}) ToString() string {")
        bodySb.appendLine("\treturn julay.ToStringOf(v)")
        bodySb.appendLine("}")
        bodySb.appendLine()
        bodySb.appendLine("func (v ${obj.name}) Key() string {")
        val keyParts = obj.fields.joinToString(" + \"|\" + ") { f ->
            "julay.KeyOf(v.${f.name.toGoObjFieldIdent()})"
        }.ifEmpty { "\"\"" }
        bodySb.appendLine("\treturn \"${obj.name}|\" + $keyParts")
        bodySb.appendLine("}")
        bodySb.appendLine()
    }

    // --- proc classes ---
    val emittedKeys = emittedChannels.toSet()
    val linkage = GoLinkage(
        parentChannels.filter { it.key in emittedKeys },
        parentClassesOf,
        handlerReplies,
    )
    for (pc in procClasses) {
        bodySb.append(
            emitProcClass(pc, directions, channelKeysByLeaf, dynamicCtorNames, procClassByName, linkage),
        )
        bodySb.appendLine()
    }

    // --- main ---
    bodySb.appendLine("func main() {")
    bodySb.appendLine("\targs := julay.ListOf(os.Args[1:]...)")
    val started = linkedSetOf<String>()
    for (occ in occurrences) {
        val pc = procClassByName[occ.pclassName] ?: continue
        if (!pc.isStatic) continue
        val initially = pc.constructors.firstOrNull { it.action.name == "initially" } ?: continue
        if (!started.add(pc.name)) continue
        bodySb.appendLine("\tjulay.AddProc()")
        bodySb.appendLine("\tgo new${pc.name}_${initially.action.name.toGoSafeIdent()}(args).run()")
    }
    bodySb.appendLine("\tjulay.WaitAll()")
    bodySb.appendLine("}")

    val body = bodySb.toString()
    val moduleName = program.name.toGoSafeIdent().lowercase().ifEmpty { "julayprog" }
    sb.appendLine("package main")
    sb.appendLine()
    sb.appendLine("import (")
    sb.appendLine("\t\"os\"")
    if ("strconv." in body) sb.appendLine("\t\"strconv\"")
    if ("strings." in body) sb.appendLine("\t\"strings\"")
    sb.appendLine()
    sb.appendLine("\t\"$moduleName/julay\"")
    sb.appendLine(")")
    sb.appendLine()
    sb.append(body)

    val mainGo = sb.toString()
    return GoCodegenResult(
        mainGo = mainGo,
        moduleName = moduleName,
        binaryName = program.name,
    )
}

private enum class CaseRole { Local, Sender, Receiver }

/** A parent↔child channel: owned by each [parentClass] instance, shared with its [childClass] children. */
private data class ParentChildChannel(val key: String, val parentClass: String, val childClass: String)

/** Program-wide wiring for parent/child channels and HTTP handler replies. */
private data class GoLinkage(
    val parentChannels: List<ParentChildChannel>,
    /** Child class → parent classes it is bound to (`B<A>`). */
    val parentClassesOf: Map<String, Set<String>>,
    /** Handler class → response action names (`A.snd ~> A.rcv`). */
    val handlerReplies: Map<String, Set<String>>,
) {
    fun ownedBy(pc: String) = parentChannels.filter { it.parentClass == pc }
    fun sharedTo(pc: String) = parentChannels.filter { it.childClass == pc }
    fun isParentChild(key: String) = parentChannels.any { it.key == key }
}

/**
 * Composition channel keys where a `B<A>` child meets its parent `A`, mapped to one canonical
 * key per (child, action) so `B<A> || B<C>` share one child field and Go message type; each
 * child instance has exactly one parent, which hands over its own channel at spawn.
 *
 * Service/client hubs keep the public action name as [AlphabetOffer.channelKey] even when
 * clients are composition-hidden. Those must stay global Go channels — otherwise a parent and
 * child that both call the same service (e.g. `ownerOf`) are misclassified as a parent↔child
 * sync and every peer is rewritten onto `p.ch_pc_…`.
 */
private fun parentChildChannelKeys(alphabet: CompositionAlphabetResult): Map<String, ParentChildChannel> {
    val out = linkedMapOf<String, ParentChildChannel>()
    alphabet.allOffers.filter { it.compositionHidden && !it.isLocal }.groupBy { it.channelKey }
        .forEach { (key, offers) ->
            // Parent↔child ordinary syncs use scoped keys (`scope#name#Child<Parent>`);
            // public service hubs keep the bare action name.
            if (!key.contains('#')) return@forEach
            val child = offers.firstOrNull { o ->
                o.parentClass != null && offers.any { it.pclassKey == o.parentClass && it.pclassKey != o.pclassKey }
            } ?: return@forEach
            val parent = child.parentClass!!
            out[key] = ParentChildChannel("pc#${child.pclassKey}#${child.name}", parent, child.pclassKey)
        }
    return out
}

/** `serveHttp(port, A.snd ~> A.rcv)` targets among [classes]: class → rcv actions. */
private fun collectHandlerReplies(ast: RootNode, classes: Set<String>): Map<String, Set<String>> =
    ast.handlerRefs().filter { it.handlerClass() in classes }
        .groupBy({ it.handlerClass() }, { it.handlerAction() })
        .mapValues { it.value.toSet() }

/** Go expression for channel [key] inside a proc method (`p.ch_X` for parent↔child, else global). */
private fun goChannelRef(key: String, linkage: GoLinkage): String {
    val id = key.toGoSafeIdent()
    return if (linkage.isParentChild(key)) "p.ch_$id" else "ch_$id"
}

private data class CaseEmit(
    val name: String,
    val decl: ActionDecl,
    val role: CaseRole,
    val dir: ActionChannelDirection?,
)

private fun resolveActionArgTypes(
    actionName: String,
    procClassByName: Map<String, ProcClassDecl>,
): Map<String, Type> {
    for (pc in procClassByName.values) {
        val decl = pc.transitions.firstOrNull { it.action.name == actionName }
            ?: pc.constructors.firstOrNull { it.action.name == actionName }
        if (decl != null) {
            return decl.action.args.associate { it.name to it.type }
        }
    }
    return emptyMap()
}

private fun emitProcClass(
    pc: ProcClassDecl,
    directions: List<ActionChannelDirection>,
    channelKeysByLeaf: Map<LeafActionId, String>,
    dynamicCtorNames: Map<String, List<String>>,
    procClassByName: Map<String, ProcClassDecl>,
    linkage: GoLinkage,
): String {
    val replyOwned = directions.filter {
        it.senderClass == pc.name && it.replyArgs.isNotEmpty()
    }.map { it.channelKey }.distinct()

    val sb = StringBuilder()
    sb.appendLine("type ${pc.name} struct {")
    for (v in pc.stateVars) {
        sb.appendLine("\t${v.name} ${v.type.toGoTypeString()}")
    }
    for (key in replyOwned) {
        val safe = key.toGoSafeIdent()
        sb.appendLine("\treply_$safe chan reply_$safe")
    }
    val channelFields = (linkage.ownedBy(pc.name) + linkage.sharedTo(pc.name)).map { it.key }.distinct()
    for (key in channelFields) {
        val safe = key.toGoSafeIdent()
        sb.appendLine("\tch_$safe chan msg_$safe")
    }
    for (action in linkage.handlerReplies[pc.name].orEmpty()) {
        sb.appendLine("\t${goHttpReplyField(action)} chan julay.HttpServerResponse")
    }
    sb.appendLine("}")
    sb.appendLine()

    // constructors
    for (ctor in pc.constructors) {
        sb.append(emitConstructor(pc, ctor, replyOwned, linkage.ownedBy(pc.name).map { it.key }.distinct()))
        sb.appendLine()
    }

    // run loop
    sb.append(emitRunLoop(pc, directions, channelKeysByLeaf, dynamicCtorNames, procClassByName, linkage))
    return sb.toString()
}

private fun emitConstructor(
    pc: ProcClassDecl,
    ctor: ActionDecl,
    replyOwned: List<String>,
    ownedChannels: List<String>,
): String {
    val stateVars = pc.stateVars.map { it.name }.toSet()
    val argBindings = ctor.action.args.associate { it.name to it.name.toGoSafeIdent() }
    val ctx = GoEmitCtx(stateVars = stateVars, argBindings = argBindings)

    val params = ctor.action.args.joinToString(", ") { arg ->
        "${arg.name.toGoSafeIdent()} ${arg.type.toGoTypeString()}"
    }
    val sb = StringBuilder()
    sb.appendLine("func new${pc.name}_${ctor.action.name.toGoSafeIdent()}($params) *${pc.name} {")
    sb.appendLine("\tp := &${pc.name}{")
    for (key in replyOwned) {
        val safe = key.toGoSafeIdent()
        sb.appendLine("\t\treply_$safe: make(chan reply_$safe, 1),")
    }
    for (key in ownedChannels) {
        val safe = key.toGoSafeIdent()
        sb.appendLine("\t\tch_$safe: make(chan msg_$safe),")
    }
    sb.appendLine("\t}")
    // binding for constructor args that come from equality in guard (usually equality to param)
    // For initially(args), args is already a param — transit uses state only typically.
    val bound = computeBoundArgs(ctor)
    for (arg in ctor.action.args) {
        if (arg.name in bound.equalityBound) {
            val rhsGo = equalityBoundArgGo(ctor, arg.name, ctx) ?: continue
            // Materialize if needed — usually the param itself
            if (rhsGo != arg.name.toGoSafeIdent()) {
                sb.appendLine("\t${arg.name.toGoSafeIdent()} := $rhsGo")
            }
        }
    }
    val (actionLetCode, ctxWithLets) = emitActionLetBindings(ctor, ctx, indent = "\t")
    sb.append(actionLetCode)
    var ctorCtx = ctxWithLets
    for (arm in ctor.errors) {
        val cond = arm.condExpr().toGoString(ctorCtx)
        val msg = arm.msgExpr().toGoString(ctorCtx)
        sb.appendLine("\tif $cond { julay.Fail(julay.ToStringOf($msg)) }")
    }
    val stateVarTypes = pc.stateVars.associate { it.name to it.type }
    val ctorTransit = emitTransitBody(ctor, ctorCtx, sequential = true, stateVarTypes).trimEnd()
    if (ctorTransit.isNotEmpty()) {
        sb.appendLine(ctorTransit.prependIndent("\t"))
    }
    for (stmt in ctor.afters) {
        sb.appendLine("\t${stmt.toGoStmtString(ctorCtx)}")
    }
    sb.appendLine("\treturn p")
    sb.appendLine("}")
    return sb.toString()
}

private fun channelKeyForOffer(
    pcName: String,
    actionName: String,
    channelKeysByLeaf: Map<LeafActionId, String>,
    isConstructor: Boolean = false,
): String {
    val match = channelKeysByLeaf.entries.firstOrNull { (id, _) ->
        id.pclassKey == pcName && id.actionName == actionName && id.isConstructor == isConstructor
    }
    return match?.value ?: actionName
}

private fun emitRunLoop(
    pc: ProcClassDecl,
    directions: List<ActionChannelDirection>,
    channelKeysByLeaf: Map<LeafActionId, String>,
    dynamicCtorNames: Map<String, List<String>>,
    procClassByName: Map<String, ProcClassDecl>,
    linkage: GoLinkage,
): String {
    val stateVars = pc.stateVars.map { it.name }.toSet()
    val runtimeTransitions = pc.transitions

    val sb = StringBuilder()
    sb.appendLine("func (p *${pc.name}) run() {")
    sb.appendLine("\tdefer julay.DoneProc()")
    sb.appendLine("\tfor {")

    val cases = mutableListOf<CaseEmit>()
    for (tr in runtimeTransitions) {
        val isInternal = tr.modifier == TSAction.SyncRole.Internal
        val offerKey = channelKeyForOffer(pc.name, tr.action.name, channelKeysByLeaf)
        val dirs = directions.filter { it.actionName == tr.action.name }
        val asSender = dirs.firstOrNull {
            it.senderClass == pc.name && !it.isLocal && it.channelKey == offerKey
        } ?: dirs.firstOrNull { it.senderClass == pc.name && !it.isLocal }
        val asReceiver = dirs.firstOrNull {
            it.receiverClass == pc.name && !it.isLocal && it.channelKey == offerKey
        } ?: dirs.firstOrNull { it.receiverClass == pc.name && !it.isLocal }
        val asLocal = dirs.firstOrNull { it.isLocal && it.senderClass == pc.name }
            ?: if (isInternal) {
                ActionChannelDirection(
                    actionName = tr.action.name,
                    senderClass = pc.name,
                    receiverClass = null,
                    senderBoundArgs = tr.action.args.map { it.name },
                    replyArgs = emptyList(),
                    isLocal = true,
                    channelKey = offerKey,
                )
            } else null

        when {
            isInternal || asLocal != null && asSender == null && asReceiver == null ->
                cases += CaseEmit(tr.action.name, tr, CaseRole.Local, asLocal)
            asSender != null -> cases += CaseEmit(tr.action.name, tr, CaseRole.Sender, asSender)
            asReceiver != null -> cases += CaseEmit(tr.action.name, tr, CaseRole.Receiver, asReceiver)
            else -> cases += CaseEmit(tr.action.name, tr, CaseRole.Local, asLocal)
        }
    }

    sb.appendLine("\t\tenabledAny := false")

    for (c in cases) {
        val safe = c.name.toGoSafeIdent()
        val decl = c.decl
        val baseCtx = GoEmitCtx(stateVars = stateVars).withGuard(true)
        when (c.role) {
            CaseRole.Local -> {
                val bound = computeBoundArgs(decl)
                // Emit membership choices + residual guard
                sb.append(emitEnablementLocals(safe, decl, bound, baseCtx))
            }
            CaseRole.Sender -> {
                val dir = c.dir!!
                val bound = computeBoundArgs(decl)
                sb.append(emitSenderEnablement(safe, decl, dir, bound, baseCtx, linkage))
            }
            CaseRole.Receiver -> {
                // Receiver enablement: residual guard only (no sender-owned args yet)
                val dir = c.dir!!
                val bound = computeBoundArgs(decl, availableFromOther = dir.senderBoundArgs.toSet())
                sb.append(emitReceiverEnablement(safe, decl, dir, bound, baseCtx, linkage))
            }
        }
    }

    sb.appendLine("\t\tif !enabledAny {")
    sb.appendLine("\t\t\treturn")
    sb.appendLine("\t\t}")
    sb.appendLine()
    sb.appendLine("\t\tselect {")

    for (c in cases) {
        val safe = c.name.toGoSafeIdent()
        val decl = c.decl
        when (c.role) {
            CaseRole.Local -> {
                sb.appendLine("\t\tcase <-case_$safe:")
                val (argBindings, letBindings) = localCaseArgBindings(decl, safe, stateVars, sb)
                sb.append(
                    emitFireBody(
                        pc, decl, c.dir, CaseRole.Local, stateVars, argBindings,
                        dynamicCtorNames, procClassByName, linkage,
                        letBindings = letBindings,
                    ),
                )
            }
            CaseRole.Sender -> {
                val dir = c.dir!!
                val chanId = dir.channelKey.toGoSafeIdent()
                // payload_* avoids shadowing the msg_* type name in Go.
                sb.appendLine("\t\tcase ch_send_$safe <- payload_$safe:")
                val argBindings = LinkedHashMap(senderScopedArgBindings(decl, dir, safe))
                if (dir.replyArgs.isNotEmpty()) {
                    sb.appendLine("\t\t\treplyMsg_$safe := <-p.reply_$chanId")
                    for (arg in dir.replyArgs) {
                        val local = actionScopedGoIdent(arg, safe)
                        sb.appendLine("\t\t\t$local := replyMsg_$safe.${arg.toGoExportedIdent()}")
                        argBindings[arg] = local
                    }
                }
                // Always commit after rendezvous (no post-reply abort / commit filters).
                sb.append(
                    emitFireBody(
                        pc, decl, dir, CaseRole.Sender, stateVars, argBindings,
                        dynamicCtorNames, procClassByName, linkage,
                    ),
                )
            }
            CaseRole.Receiver -> {
                val dir = c.dir!!
                val chanId = dir.channelKey.toGoSafeIdent()
                if (dir.senderBoundArgs.isEmpty() && dir.replyArgs.isEmpty()) {
                    sb.appendLine("\t\tcase <-case_$safe:")
                } else {
                    sb.appendLine("\t\tcase payload_$safe := <-case_$safe:")
                }
                val argBindings = LinkedHashMap<String, String>()
                for (arg in dir.senderBoundArgs) {
                    val local = actionScopedGoIdent(arg, safe)
                    sb.appendLine("\t\t\t$local := payload_$safe.${arg.toGoExportedIdent()}")
                    sb.appendLine("\t\t\t_ = $local")
                    argBindings[arg] = local
                }
                // Materialize receiver-bound args (including reply args) for body + reply channel.
                val bound = computeBoundArgs(decl, availableFromOther = dir.senderBoundArgs.toSet())
                // Action lets may appear in equality RHS used for reply args (`owner = keyOwner`).
                var recvCtx = GoEmitCtx(
                    stateVars = stateVars,
                    argBindings = argBindings.toMap(),
                )
                val (actionLetCode, ctxWithLets) = emitActionLetBindings(decl, recvCtx, indent = "\t\t\t")
                sb.append(actionLetCode)
                recvCtx = ctxWithLets
                // Membership before equality so `getKey in store & getVal = store[getKey]`
                // binds getKey before evaluating the map read.
                val receiverOwned = (bound.boundArgs - dir.senderBoundArgs.toSet()).toList()
                val receiverOrdered =
                    receiverOwned.filter { it in bound.membershipBound } +
                        receiverOwned.filter { it in bound.equalityBound && it !in bound.membershipBound } +
                        receiverOwned.filter {
                            it !in bound.membershipBound && it !in bound.equalityBound
                        }
                for (arg in receiverOrdered) {
                    val local = actionScopedGoIdent(arg, safe)
                    when {
                        arg in bound.membershipBound -> {
                            val setExpr = findMembershipSet(decl, arg) ?: continue
                            val elemTy = try {
                                setExpr.getType().let {
                                    when (it) {
                                        is SetType -> it.elementType
                                        is ListType -> it.elementType
                                        is MapType -> it.keyType
                                        else -> intType
                                    }
                                }.toGoTypeString()
                            } catch (_: RuntimeException) {
                                "any"
                            }
                            val setGo = setExpr.toGoString(
                                recvCtx.copy(argBindings = argBindings.toMap()),
                            )
                            sb.appendLine(
                                "\t\t\t$local, _ := julay.ChooseUniformFiltered(" +
                                    "${collectionElementsGo(setExpr, setGo)}, " +
                                    "func(__cand $elemTy) bool { return true })",
                            )
                            argBindings[arg] = local
                        }
                        arg in bound.equalityBound -> {
                            val eqCtx = recvCtx.copy(argBindings = argBindings.toMap())
                            val rhsGo = equalityBoundArgGo(decl, arg, eqCtx) ?: continue
                            sb.appendLine("\t\t\t$local := $rhsGo")
                            sb.appendLine("\t\t\t_ = $local")
                            argBindings[arg] = local
                        }
                    }
                }
                if (dir.replyArgs.isNotEmpty()) {
                    val fields = dir.replyArgs.joinToString(", ") { arg ->
                        "${arg.toGoExportedIdent()}: ${argBindings.getValue(arg)}"
                    }
                    sb.appendLine("\t\t\tpayload_$safe.Reply <- reply_$chanId{$fields}")
                }
                sb.append(
                    emitFireBody(
                        pc, decl, dir, CaseRole.Receiver, stateVars, argBindings,
                        dynamicCtorNames, procClassByName, linkage,
                        letBindings = recvCtx.letBindings,
                    ),
                )
            }
        }
    }

    sb.appendLine("\t\t}")
    sb.appendLine("\t}")
    sb.appendLine("}")
    return sb.toString()
}

private fun emitEnablementLocals(
    safe: String,
    decl: ActionDecl,
    bound: BoundArgAnalysis,
    ctx: GoEmitCtx,
): String {
    val sb = StringBuilder()
    // Membership-bound args: choose or disable
    val memArgs = decl.action.args.map { it.name }.filter { it in bound.membershipBound }
    val eqArgs = decl.action.args.map { it.name }.filter { it in bound.equalityBound }

    sb.appendLine("\t\tvar case_$safe <-chan struct{} = nil")
    if (memArgs.isEmpty() && eqArgs.isEmpty() && decl.action.args.isEmpty()) {
        val guard = residualGuardGo(decl, bound, ctx)
        sb.appendLine("\t\ten_$safe := ($guard)")
        sb.appendLine("\t\tif en_$safe {")
        sb.appendLine("\t\t\tenabledAny = true")
        sb.appendLine("\t\t\t__ch_$safe := make(chan struct{}, 1)")
        sb.appendLine("\t\t\t__ch_$safe <- struct{}{}")
        sb.appendLine("\t\t\tcase_$safe = __ch_$safe")
        sb.appendLine("\t\t}")
        return sb.toString()
    }

    // Equality bindings are often body/index expressions that panic on OOB. Only evaluate
    // them at enablement when the residual guard still mentions those args; otherwise the
    // fire path rebinds via localCaseArgBindings after the residual has passed.
    // Action lets are likewise deferred unless the residual (or membership predicate) needs them.
    val residualNeedsEq = eqArgs.any { arg ->
        residualMentionsArg(decl, bound, arg, skipMembershipOf = emptySet())
    }
    val residualNeedsLets = decl.actionLets.any { let ->
        !let.name.isDiscardBinding() &&
            residualMentionsArg(decl, bound, let.name, skipMembershipOf = emptySet())
    }
    var bindCtx = ctx
    if (residualNeedsLets || residualNeedsEq) {
        val eqToBind = if (residualNeedsEq || residualNeedsLets) eqArgs else emptyList()
        bindCtx = emitOrderedEqArgsAndActionLets(
            decl = decl,
            safe = safe,
            eqArgs = eqToBind,
            ctx = bindCtx,
            sb = sb,
            indent = "\t\t",
            emitLets = residualNeedsLets,
        )
    }
    // Membership: nested ChooseUniformFiltered (single arg first; multi-arg cartesian later)
    if (memArgs.size == 1) {
        val arg = memArgs.single()
        val local = actionScopedGoIdent(arg, safe)
        val setExpr = findMembershipSet(decl, arg)!!
        val setGo = setExpr.toGoString(bindCtx)
        val elemTy = elementTypeOfCollection(setExpr)?.toGoTypeString() ?: "any"
        val predCtx = bindCtx.withArgBindings(mapOf(arg to "__cand"))
        val predGuard = residualGuardGo(decl, bound, predCtx, skipMembershipOf = setOf(arg))
        sb.appendLine(
            "\t\t$local, ok_$safe := julay.ChooseUniformFiltered(" +
                "${collectionElementsGo(setExpr, setGo)}, func(__cand $elemTy) bool {",
        )
        sb.appendLine("\t\t\treturn ($predGuard)")
        sb.appendLine("\t\t})")
        sb.appendLine("\t\tif ok_$safe {")
        val extraGuard = residualGuardGo(
            decl, bound,
            bindCtx.withArgBindings(mapOf(arg to local)),
            skipMembershipOf = setOf(arg),
        )
        // pred already checked residual that mentions arg; still need residual without mem
        sb.appendLine("\t\t\tif ($extraGuard) {")
        sb.appendLine("\t\t\t\tenabledAny = true")
        sb.appendLine("\t\t\t\t__ch_$safe := make(chan struct{}, 1)")
        sb.appendLine("\t\t\t\t__ch_$safe <- struct{}{}")
        sb.appendLine("\t\t\t\tcase_$safe = __ch_$safe")
        sb.appendLine("\t\t\t}")
        sb.appendLine("\t\t}")
    } else {
        // Multi membership or only equality: evaluate residual (without eager eq binds when unused)
        val guard = residualGuardGo(decl, bound, bindCtx)
        sb.appendLine("\t\tif ($guard) {")
        sb.appendLine("\t\t\tenabledAny = true")
        sb.appendLine("\t\t\t__ch_$safe := make(chan struct{}, 1)")
        sb.appendLine("\t\t\t__ch_$safe <- struct{}{}")
        sb.appendLine("\t\t\tcase_$safe = __ch_$safe")
        sb.appendLine("\t\t}")
    }
    return sb.toString()
}

/** True when a non-binding residual conjunct still mentions [arg]. */
private fun residualMentionsArg(
    decl: ActionDecl,
    bound: BoundArgAnalysis,
    arg: String,
    skipMembershipOf: Set<String>,
): Boolean {
    for (g in decl.guards) {
        for (c in collectGuardConjuncts(g)) {
            if (bound.bindingConjuncts.containsKey(c.expr)) {
                val e = unwrapParenGo(c.expr)
                if (e is BinaryOpExprNode && e.op() == "in") {
                    val memArg = (unwrapParenGo(e.lhsOperand()) as? SymbolValueExprNode)?.symbol
                    if (memArg != null && memArg in skipMembershipOf) continue
                    if (memArg != null && memArg in bound.membershipBound) continue
                } else {
                    continue
                }
            }
            if (exprReferencesSymbol(c.expr, arg)) return true
        }
    }
    return false
}

/** Enablement-time locals for sender-bound / local-eq args (unique per action in `run()`). */
private fun senderScopedArgBindings(
    decl: ActionDecl,
    dir: ActionChannelDirection,
    safe: String,
): Map<String, String> {
    val bound = computeBoundArgs(decl)
    val localEq = decl.action.args.map { it.name }
        .filter { it !in dir.senderBoundArgs && it !in dir.replyArgs && it in bound.equalityBound }
    return (dir.senderBoundArgs + localEq).associateWith { actionScopedGoIdent(it, safe) }
}

private fun emitSenderEnablement(
    safe: String,
    decl: ActionDecl,
    dir: ActionChannelDirection,
    bound: BoundArgAnalysis,
    ctx: GoEmitCtx,
    linkage: GoLinkage,
): String {
    val chanId = dir.channelKey.toGoSafeIdent()
    val sb = StringBuilder()
    sb.appendLine("\t\tvar ch_send_$safe chan msg_$chanId = nil")
    sb.appendLine("\t\tvar payload_$safe msg_$chanId")
    var bindCtx = ctx
    val scoped = senderScopedArgBindings(decl, dir, safe)
    // Membership first (independent of action lets / equality), then eq+lets in dep order.
    for (arg in dir.senderBoundArgs) {
        if (arg !in bound.membershipBound) continue
        val local = scoped.getValue(arg)
        val setExpr = findMembershipSet(decl, arg)!!
        val setGo = setExpr.toGoString(bindCtx)
        val elemTy = elementTypeOfCollection(setExpr)?.toGoTypeString() ?: "any"
        val predCtx = bindCtx.withArgBindings(mapOf(arg to "__cand"))
        val pred = residualGuardGo(decl, bound, predCtx, skipMembershipOf = setOf(arg))
        sb.appendLine(
            "\t\t$local, ok_${safe}_$arg := julay.ChooseUniformFiltered(" +
                "${collectionElementsGo(setExpr, setGo)}, func(__cand $elemTy) bool {",
        )
        sb.appendLine("\t\t\treturn ($pred)")
        sb.appendLine("\t\t})")
        sb.appendLine("\t\t_ = ok_${safe}_$arg")
        bindCtx = bindCtx.withArgBindings(mapOf(arg to local))
    }
    val senderEq = dir.senderBoundArgs.filter { it in bound.equalityBound }
    val localEq = decl.action.args.map { it.name }
        .filter { it !in dir.senderBoundArgs && it !in dir.replyArgs && it in bound.equalityBound }
    val eqBindings = LinkedHashMap<String, String>()
    bindCtx = emitOrderedEqArgsAndActionLets(
        decl = decl,
        safe = safe,
        eqArgs = senderEq + localEq,
        ctx = bindCtx,
        sb = sb,
        indent = "\t\t",
        emitLets = true,
        outBindings = eqBindings,
    )
    // Prefer scoped names from [senderScopedArgBindings] (same as actionScopedGoIdent).
    for ((arg, local) in eqBindings) {
        bindCtx = bindCtx.withArgBindings(mapOf(arg to local))
    }
    // Reply args must not appear in residual guards (direction analysis rejects that).
    val guard = residualGuardGo(decl, bound, bindCtx, skipArgs = dir.replyArgs.toSet())
    val memOk = dir.senderBoundArgs.filter { it in bound.membershipBound }
        .joinToString(" && ") { "ok_${safe}_$it" }
        .ifEmpty { "true" }
    sb.appendLine("\t\tif ($memOk) && ($guard) {")
    sb.appendLine("\t\t\tenabledAny = true")
    val fields = buildString {
        for (arg in dir.senderBoundArgs) {
            append("${arg.toGoExportedIdent()}: ${scoped.getValue(arg)}, ")
        }
        if (dir.replyArgs.isNotEmpty()) {
            append("Reply: p.reply_$chanId, ")
        }
    }
    sb.appendLine("\t\t\tpayload_$safe = msg_$chanId{$fields}")
    sb.appendLine("\t\t\tch_send_$safe = ${goChannelRef(dir.channelKey, linkage)}")
    sb.appendLine("\t\t}")
    return sb.toString()
}

private fun emitReceiverEnablement(
    safe: String,
    decl: ActionDecl,
    dir: ActionChannelDirection,
    bound: BoundArgAnalysis,
    ctx: GoEmitCtx,
    linkage: GoLinkage,
): String {
    val chanId = dir.channelKey.toGoSafeIdent()
    val sb = StringBuilder()
    sb.appendLine("\t\tvar case_$safe chan msg_$chanId = nil")
    // Receiver residual must not reference sender-owned args
    val guard = residualGuardGo(decl, bound, ctx, skipArgs = dir.senderBoundArgs.toSet())
    sb.appendLine("\t\tif ($guard) {")
    sb.appendLine("\t\t\tenabledAny = true")
    sb.appendLine("\t\t\tcase_$safe = ${goChannelRef(dir.channelKey, linkage)}")
    sb.appendLine("\t\t}")
    return sb.toString()
}

/**
 * Equality args are rebound in the select case; membership args keep the
 * enablement-time locals (`arg_<name>_<action>`). Both use [actionScopedGoIdent].
 */
/** Returns arg bindings and any action-let bindings already emitted into [sb]. */
private fun localCaseArgBindings(
    decl: ActionDecl,
    safe: String,
    stateVars: Set<String>,
    sb: StringBuilder,
): Pair<Map<String, String>, Map<String, String>> {
    val bound = computeBoundArgs(decl)
    val bindings = LinkedHashMap<String, String>()
    var ctx = GoEmitCtx(stateVars = stateVars)
    // Membership locals already exist from enablement — register names first.
    for (arg in decl.action.args.map { it.name }) {
        if (arg in bound.membershipBound) {
            val local = actionScopedGoIdent(arg, safe)
            bindings[arg] = local
            ctx = ctx.withArgBindings(mapOf(arg to local))
        }
    }
    val eqArgs = decl.action.args.map { it.name }.filter { it in bound.equalityBound }
    ctx = emitOrderedEqArgsAndActionLets(
        decl = decl,
        safe = safe,
        eqArgs = eqArgs,
        ctx = ctx,
        sb = sb,
        indent = "\t\t\t",
        emitLets = true,
        outBindings = bindings,
    )
    return bindings to ctx.letBindings
}

/**
 * Bind equality args and action lets in dependency order: an equality RHS may mention an
 * action let, and an action let may mention equality-bound args (e.g. `let o := owners[key]`).
 */
private fun emitOrderedEqArgsAndActionLets(
    decl: ActionDecl,
    safe: String,
    eqArgs: List<String>,
    ctx: GoEmitCtx,
    sb: StringBuilder,
    indent: String,
    emitLets: Boolean,
    outBindings: MutableMap<String, String>? = null,
): GoEmitCtx {
    var bindCtx = ctx
    val pendingEq = eqArgs.toMutableList()
    val pendingLets =
        if (emitLets) {
            decl.actionLets.mapIndexed { i, u -> i to u }.toMutableList()
        } else {
            mutableListOf()
        }
    val argNames = decl.action.args.map { it.name }.toSet()
    val letNames = decl.actionLets.map { it.name }.filter { !it.isDiscardBinding() }.toSet()

    fun ready(expr: ExprNode): Boolean {
        for (a in argNames) {
            if (a in bindCtx.argBindings) continue
            if (exprReferencesSymbol(expr, a)) return false
        }
        for (n in letNames) {
            if (n in bindCtx.letBindings) continue
            if (exprReferencesSymbol(expr, n)) return false
        }
        return true
    }

    fun eqRhsReady(arg: String): Boolean {
        findEqualityRhs(decl, arg)?.let { return ready(it) }
        val fields = findFieldEqualityBindings(decl, arg)
        if (fields.isEmpty()) return false
        return fields.values.all { ready(it) }
    }

    var progress = true
    while (progress) {
        progress = false
        val eqIter = pendingEq.iterator()
        while (eqIter.hasNext()) {
            val arg = eqIter.next()
            if (!eqRhsReady(arg)) continue
            val rhsGo = equalityBoundArgGo(decl, arg, bindCtx) ?: continue
            val local = actionScopedGoIdent(arg, safe)
            sb.appendLine("$indent$local := $rhsGo")
            sb.appendLine("${indent}_ = $local")
            bindCtx = bindCtx.withArgBindings(mapOf(arg to local))
            outBindings?.put(arg, local)
            eqIter.remove()
            progress = true
        }
        val letIter = pendingLets.iterator()
        while (letIter.hasNext()) {
            val (i, update) = letIter.next()
            if (!update.name.isDiscardBinding() && update.name in bindCtx.letBindings) {
                letIter.remove()
                progress = true
                continue
            }
            if (!ready(update.init)) continue
            val bind =
                if (update.name.isDiscardBinding()) {
                    "__discard_al$i"
                } else {
                    "${update.name.toGoSafeIdent()}__al"
                }
            sb.appendLine("$indent$bind := ${update.init.toGoString(bindCtx)}")
            if (update.name.isDiscardBinding()) {
                sb.appendLine("${indent}_ = $bind")
            } else {
                bindCtx = bindCtx.withLet(update.name, bind)
            }
            letIter.remove()
            progress = true
        }
    }
    // Flush any remainder (should be rare; preserves prior best-effort emit).
    for (arg in pendingEq) {
        val rhsGo = equalityBoundArgGo(decl, arg, bindCtx) ?: continue
        val local = actionScopedGoIdent(arg, safe)
        sb.appendLine("$indent$local := $rhsGo")
        sb.appendLine("${indent}_ = $local")
        bindCtx = bindCtx.withArgBindings(mapOf(arg to local))
        outBindings?.put(arg, local)
    }
    if (pendingLets.isNotEmpty()) {
        val (letCode, withLets) = emitActionLetBindings(decl, bindCtx, indent = indent)
        sb.append(letCode)
        bindCtx = withLets
    }
    return bindCtx
}

private fun emitFireBody(
    pc: ProcClassDecl,
    decl: ActionDecl,
    dir: ActionChannelDirection?,
    @Suppress("UNUSED_PARAMETER") role: CaseRole,
    stateVars: Set<String>,
    argBindings: Map<String, String>,
    dynamicCtorNames: Map<String, List<String>>,
    procClassByName: Map<String, ProcClassDecl>,
    linkage: GoLinkage,
    letBindings: Map<String, String> = emptyMap(),
): String {
    var ctx = GoEmitCtx(stateVars = stateVars, argBindings = argBindings, letBindings = letBindings)

    val sb = StringBuilder()
    val (actionLetCode, ctxWithLets) = emitActionLetBindings(decl, ctx, indent = "\t\t\t")
    sb.append(actionLetCode)
    ctx = ctxWithLets
    // errors
    for (arm in decl.errors) {
        val cond = arm.condExpr().toGoString(ctx)
        val msg = arm.msgExpr().toGoString(ctx)
        sb.appendLine("\t\t\tif $cond { julay.Fail(julay.ToStringOf($msg)) }")
    }
    // before
    for (stmt in decl.befores) {
        sb.appendLine("\t\t\t${stmt.toGoStmtString(ctx)}")
    }
    // transit
    val stateVarTypes = pc.stateVars.associate { it.name to it.type }
    val transit = emitTransitBody(decl, ctx, sequential = false, stateVarTypes).trimEnd()
    if (transit.isNotEmpty()) {
        sb.appendLine(transit.prependIndent("\t\t\t"))
    }
    // after
    for (stmt in decl.afters) {
        sb.appendLine("\t\t\t${stmt.toGoStmtString(ctx)}")
    }
    // spawn if transition name matches a dynamic ctor (children only from their parents)
    val spawnTargets = dynamicCtorNames[decl.action.name].orEmpty()
        .filter { it != pc.name || !pc.isStatic }
        .filter { target ->
            val parents = linkage.parentClassesOf[target]
            // Parent-bound procs (`B<A>`) are only spawned by a declared parent;
            // unbound dynamics may be spawned by any peer that syncs their ctor.
            parents == null || parents.isEmpty() || pc.name in parents
        }
    for (childClass in spawnTargets) {
        val child = procClassByName[childClass] ?: continue
        val ctor = child.constructors.firstOrNull { it.action.name == decl.action.name } ?: continue
        val args = ctor.action.args.joinToString(", ") { arg ->
            argBindings[arg.name] ?: arg.name.toGoSafeIdent()
        }
        val shared = linkage.ownedBy(pc.name).filter { it.childClass == childClass }.map { it.key }.distinct()
        sb.appendLine("\t\t\tjulay.AddProc()")
        if (shared.isEmpty()) {
            sb.appendLine("\t\t\tgo new${childClass}_${ctor.action.name.toGoSafeIdent()}($args).run()")
        } else {
            val v = "__child_${childClass.toGoSafeIdent()}"
            sb.appendLine("\t\t\t$v := new${childClass}_${ctor.action.name.toGoSafeIdent()}($args)")
            for (key in shared) {
                val safe = key.toGoSafeIdent()
                sb.appendLine("\t\t\t$v.ch_$safe = p.ch_$safe")
            }
            sb.appendLine("\t\t\tgo $v.run()")
        }
    }
    if (decl.action.name in linkage.handlerReplies[pc.name].orEmpty()) {
        val respArg = decl.action.args.firstOrNull()?.name
        val resp = respArg?.let { argBindings[it] ?: it.toGoSafeIdent() }
        if (resp != null) sb.appendLine("\t\t\tp.${goHttpReplyField(decl.action.name)} <- $resp")
    }
    if (decl.isReturn) {
        sb.appendLine("\t\t\treturn")
    }
    return sb.toString()
}

private fun emitTransitBody(
    decl: ActionDecl,
    ctx: GoEmitCtx,
    sequential: Boolean,
    stateVarTypes: Map<String, Type> = emptyMap(),
): String {
    if (decl.transits.isEmpty()) return ""
    val sb = StringBuilder()
    emitTransitUpdatesGo(decl.transits, ctx, sequential, stateVarTypes, sb)
    return sb.toString()
}

private fun residualGuardGo(
    decl: ActionDecl,
    bound: BoundArgAnalysis,
    ctx: GoEmitCtx,
    skipMembershipOf: Set<String> = emptySet(),
    skipArgs: Set<String> = emptySet(),
): String {
    if (decl.guards.isEmpty()) return "true"
    val parts = mutableListOf<String>()
    for (g in decl.guards) {
        for (c in collectGuardConjuncts(g)) {
            if (bound.bindingConjuncts.containsKey(c.expr)) {
                // Still emit membership-as-check when equality won, or skip binding conjuncts
                val e = unwrapParenGo(c.expr)
                if (e is BinaryOpExprNode && e.op() == "in") {
                    val arg = (unwrapParenGo(e.lhsOperand()) as? SymbolValueExprNode)?.symbol
                    if (arg != null && arg in skipMembershipOf) continue
                    if (arg != null && arg in bound.membershipBound) continue
                } else {
                    continue // equality binding — skip
                }
            }
            // Skip conjuncts that reference skipArgs
            if (skipArgs.any { exprReferencesSymbol(c.expr, it) }) continue
            // Inline action-level lets (pure) so enablement sees the same bindings as fire.
            var subst = c.letEnv.entries.fold(c.expr) { acc, (n, r) -> substituteExpr(acc, n, r) }
            for (al in decl.actionLets.asReversed()) {
                if (!al.name.isDiscardBinding()) {
                    subst = substituteExpr(subst, al.name, al.init)
                }
            }
            parts += "(${subst.toGoString(ctx)})"
        }
    }
    return if (parts.isEmpty()) "true" else parts.joinToString(" && ")
}

private fun unwrapParenGo(expr: ExprNode): ExprNode =
    if (expr is ParenExprNode) unwrapParenGo(expr.innerExpr()) else expr

/**
 * Go expression that materializes an equality-bound arg: whole-arg RHS, or an object
 * literal rebuilt from field-path equations (`arg.x = …`).
 */
private fun equalityBoundArgGo(decl: ActionDecl, arg: String, ctx: GoEmitCtx): String? {
    findEqualityRhs(decl, arg)?.let { return it.toGoString(ctx) }
    val fieldBindings = findFieldEqualityBindings(decl, arg)
    if (fieldBindings.isEmpty()) return null
    val ty = decl.action.args.firstOrNull { it.name == arg }?.type as? ObjClassType ?: return null
    return materializeObjFromFieldBindings(ty, fieldBindings, prefix = emptyList(), ctx)
}

private fun findEqualityRhs(decl: ActionDecl, arg: String): ExprNode? {
    for (g in decl.guards) {
        for (c in collectGuardConjuncts(g)) {
            val e = unwrapParenGo(c.expr)
            if (e is BinaryOpExprNode && e.op() == "=") {
                val lhs = unwrapParenGo(e.lhsOperand())
                val rhs = unwrapParenGo(e.rhsOperand())
                if (equalityArgSymbol(lhs) == arg) {
                    return c.letEnv.entries.fold(rhs) { acc, (n, r) -> substituteExpr(acc, n, r) }
                }
                if (equalityArgSymbol(rhs) == arg) {
                    return c.letEnv.entries.fold(lhs) { acc, (n, r) -> substituteExpr(acc, n, r) }
                }
            }
            // Disjunctive / if binding: same analysis as ChannelDirectionPass.computeBoundArgs.
            val argNames = decl.action.args.map { it.name }.toSet()
            matchCaseOrIfEquality(c.expr, arg, argNames, argNames - arg)?.let { synth ->
                val folded = c.letEnv.entries.fold(synth) { acc, (n, r) -> substituteExpr(acc, n, r) }
                return typedCaseEqualityRhs(decl, arg, folded)
            }
        }
    }
    return null
}

private fun typedCaseEqualityRhs(decl: ActionDecl, arg: String, expr: ExprNode): ExprNode {
    val ty = decl.action.args.firstOrNull { it.name == arg }?.type ?: return expr
    fun stamp(e: ExprNode) {
        when (e) {
            is IfElseExprNode -> {
                stamp(e.thenExpr())
                stamp(e.elseExpr())
                e.setInferredType(TypePassType.Inferred(ty))
            }
            else -> Unit
        }
    }
    stamp(expr)
    return expr
}

/** Whole-arg symbol on an equality side, after peeling `arg + ""` / `"" + arg`. */
private fun equalityArgSymbol(expr: ExprNode): String? =
    (unwrapEmptyStringConcat(expr) as? SymbolValueExprNode)?.symbol

/**
 * Field-path equality bindings for [arg]: `arg.x = rhs`, `arg.a.b = rhs`, etc.
 * Path keys are the field segments under [arg].
 */
private fun findFieldEqualityBindings(decl: ActionDecl, arg: String): Map<List<String>, ExprNode> {
    val out = linkedMapOf<List<String>, ExprNode>()
    fun consider(argSide: ExprNode, other: ExprNode, letEnv: Map<String, ExprNode>) {
        val side = unwrapEmptyStringConcat(argSide)
        if (side !is FieldAccessExprNode || side.baseSymbol != arg) return
        if (side.fieldPath in out) return
        out[side.fieldPath] = letEnv.entries.fold(other) { acc, (n, r) -> substituteExpr(acc, n, r) }
    }
    for (g in decl.guards) {
        for (c in collectGuardConjuncts(g)) {
            val e = unwrapParenGo(c.expr)
            if (e !is BinaryOpExprNode || e.op() != "=") continue
            val lhs = unwrapParenGo(e.lhsOperand())
            val rhs = unwrapParenGo(e.rhsOperand())
            consider(lhs, rhs, c.letEnv)
            consider(rhs, lhs, c.letEnv)
        }
    }
    return out
}

/** Build `Type{Field: …, …}` from field-path bindings; unbound leaves use Go zeros. */
private fun materializeObjFromFieldBindings(
    ty: ObjClassType,
    bindings: Map<List<String>, ExprNode>,
    prefix: List<String>,
    ctx: GoEmitCtx,
): String {
    val fields = ty.fields.joinToString(", ") { field ->
        val path = prefix + field.name
        val goField = field.name.toGoObjFieldIdent()
        val value = when {
            path in bindings -> bindings.getValue(path).toGoString(ctx)
            field.type is ObjClassType -> {
                val nestedTy = field.type
                val hasNested = bindings.keys.any { it.size > path.size && it.take(path.size) == path }
                if (hasNested) {
                    materializeObjFromFieldBindings(nestedTy, bindings, path, ctx)
                } else {
                    nestedTy.goZeroLiteral()
                }
            }
            else -> field.type.goZeroLiteral()
        }
        "$goField: $value"
    }
    return "${ty.name}{$fields}"
}

private fun findMembershipSet(decl: ActionDecl, arg: String): ExprNode? {
    for (g in decl.guards) {
        for (c in collectGuardConjuncts(g)) {
            val e = unwrapParenGo(c.expr)
            if (e is BinaryOpExprNode && e.op() == "in") {
                val lhs = unwrapParenGo(e.lhsOperand())
                val rhs = unwrapParenGo(e.rhsOperand())
                if ((lhs as? SymbolValueExprNode)?.symbol == arg) {
                    return c.letEnv.entries.fold(rhs) { acc, (n, r) -> substituteExpr(acc, n, r) }
                }
            }
        }
    }
    return null
}

private fun elementTypeOfCollection(expr: ExprNode): Type? = try {
    when (val t = expr.getType()) {
        is SetType -> t.elementType
        is ListType -> t.elementType
        is MapType -> t.keyType
        else -> null
    }
} catch (_: RuntimeException) {
    null
}

/** Go expression yielding a `[]T` of candidates for membership choice (`set`/`list`/`map` keys). */
private fun collectionElementsGo(setExpr: ExprNode, setGo: String): String = try {
    when (setExpr.getType()) {
        is MapType -> "($setGo).Keys().Elements()"
        else -> "($setGo).Elements()"
    }
} catch (_: RuntimeException) {
    "($setGo).Elements()"
}
