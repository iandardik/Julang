package julay.compiler

import julay.compiler.ast.AgSpecExprNode
import julay.compiler.ast.CompositeProcExprNode
import julay.compiler.ast.LeafSpecNode
import julay.compiler.ast.ProcClassNode
import julay.compiler.ast.ProcNode
import julay.compiler.ast.SpecNode
import julay.compiler.ast.ValueProcExprNode
import julay.compiler.pass.compositionLeavesOfSpec
import julay.compiler.pass.compileSpecToTla
import julay.compiler.pass.CompilerOptConfig
import julay.compiler.pass.TlaOptConfig
import julay.compiler.pass.childParentPresenceErrors
import julay.compiler.pass.childSyncErrors
import julay.compiler.pass.findCircularAgPairs
import julay.compiler.pass.handlerRuntimeActions
import julay.compiler.pass.lifecycleErrors
import julay.compiler.pass.computeCompositionAlphabet
import julay.compiler.pass.expandLeavesToPclasses
import julay.compiler.pass.leafActionMap
import julay.compiler.pass.peerCompositionErrors
import julay.compiler.pass.procPass
import julay.compiler.pass.unboundOrdinaryActionErrors
import java.nio.file.Path

/**
 * Compile [source]. Returns true on success, false after printing diagnostics.
 * The CLI exits with status 1 when this returns false; unit tests may ignore the result.
 */
fun compileJulFile(
    source: Path,
    keepBuild: Boolean,
    extraLibraryPaths: List<Path> = emptyList(),
    compilerJar: Path = resolveCompilerJar(),
    allowUnindexedSpec: Boolean = false,
    compileNames: List<String> = emptyList(),
    compileTlaNames: List<String> = emptyList(),
    @Suppress("UNUSED_PARAMETER") compilerOptConfig: CompilerOptConfig = CompilerOptConfig.ALL_ON,
    tlaOptConfig: TlaOptConfig = TlaOptConfig.ALL_ON,
    @Suppress("UNUSED_PARAMETER") verbose: Boolean = false,
): Boolean {
    val checked = prepareCheckedCompilation(
        source,
        extraLibraryPaths,
        allowUnindexedSpec = allowUnindexedSpec,
        compileNames = compileNames,
        compileTlaNames = compileTlaNames,
    ) ?: return false
    val (unit, ast, procDecls, jarTargets, specTargets, tlaProcTargets, librariesInUse) = checked

    if (jarTargets.isEmpty() && specTargets.isEmpty() && tlaProcTargets.isEmpty()) {
        println("No procs or specs to compile.")
        return true
    }

    for (program in jarTargets) {
        val components = program.allProcNames(procDecls)
        if (!runErrorAndWarningPasses(
                ast,
                components,
                librariesInUse,
                program.name,
                program = program,
                procDecls = procDecls,
            )
        ) {
            return false
        }
    }

    jarTargets.forEach {
        compileProgram(
            it, ast, procDecls, librariesInUse, keepBuild, compilerJar,
            compilerOptConfig = compilerOptConfig,
        )
    }

    val compositionSpecs = unit.modules
        .flatMap { it.root.declNodes().filterIsInstance<SpecNode>() }
        .associateBy { it.name() }
    val leafSpecs = unit.modules
        .flatMap { it.root.declNodes().filterIsInstance<LeafSpecNode>() }
        .associateBy { it.name() }
    val pclasses = unit.modules
        .flatMap { it.root.declNodes() }
        .mapNotNull { decl ->
            when (decl) {
                is ProcClassNode -> decl.name() to decl
                is LeafSpecNode -> decl.name() to decl.asProcClass()
                else -> null
            }
        }
        .toMap()
    val procAliases = unit.modules
        .flatMap { it.root.declNodes().filterIsInstance<ProcNode>() }
        .associateBy { it.name() }

    for (specDecl in specTargets) {
        val specNode = compositionSpecs[specDecl.name]
            ?: leafSpecs[specDecl.name]?.let { syntheticLeafSpec(it) }
        if (specNode == null) {
            println("Internal error: missing SpecNode for \"${specDecl.name}\"")
            return false
        }
        // Unmatched clients still allowed for TLA; unbound ordinary needs `unsynced` allowlist.
        if (!runTlaStructuralPass(
                ast, specDecl, procDecls, librariesInUse,
                unsyncedAllowed = specNode.unsyncedActionNames(),
                allowlistLoc = specNode.programLocation(),
            )
        ) {
            return false
        }
        val invariantNames = unit.modules
            .flatMap { it.root.declNodes().filterIsInstance<julay.compiler.ast.InvariantNode>() }
            .map { it.name() }
            .toSet()
        val systemDeclNames = (
            pclasses.keys + leafSpecs.keys + procAliases.keys + compositionSpecs.keys
            ).toSet()
        val leaves = expandLeavesToPclasses(
            compositionLeavesOfSpec(specNode, invariantNames, systemDeclNames),
            pclasses,
            procAliases,
            compositionSpecs,
            leafSpecs,
        )
        val peerErrors = peerCompositionErrors(leaves, leafSpecs, pclasses)
        if (peerErrors.isNotEmpty()) {
            peerErrors.forEach { System.err.println(it) }
            System.err.println("Found errors while compiling \"${specDecl.name}\"; exiting.")
            return false
        }
        compileSpecToTla(specNode, ast, unit, tlaOptConfig = tlaOptConfig)
    }

    // Circular AG side conditions: product C1 ∥ C2 with TLC-checked SC1/SC2.
    val circularPairs = findCircularAgPairs(compositionSpecs.values.toList())
    for (pair in circularPairs) {
        val leftAg = pair.left.specNodeValue() as AgSpecExprNode
        val rightAg = pair.right.specNodeValue() as AgSpecExprNode
        val loc = pair.left.programLocation()
        val productSys = CompositeProcExprNode(
            listOf(leftAg.systemExpr(), rightAg.systemExpr()),
            loc,
        )
        val sideName = if (circularPairs.size == 1) {
            "CircSide"
        } else {
            "${pair.left.specNodeName()}_${pair.right.specNodeName()}_CircSide"
        }
        val sideSpec = SpecNode(sideName, productSys, loc)
        val sideProgram = sideSpec.procPass().first()
        if (!runTlaStructuralPass(
                ast, sideProgram, procDecls, librariesInUse,
                unsyncedAllowed = sideSpec.unsyncedActionNames(),
                allowlistLoc = sideSpec.programLocation(),
            )
        ) {
            return false
        }
        val invariantNames = unit.modules
            .flatMap { it.root.declNodes().filterIsInstance<julay.compiler.ast.InvariantNode>() }
            .map { it.name() }
            .toSet()
        val systemDeclNames = (
            pclasses.keys + leafSpecs.keys + procAliases.keys + compositionSpecs.keys
            ).toSet()
        val leaves = expandLeavesToPclasses(
            compositionLeavesOfSpec(sideSpec, invariantNames, systemDeclNames),
            pclasses,
            procAliases,
            compositionSpecs,
            leafSpecs,
        )
        val peerErrors = peerCompositionErrors(leaves, leafSpecs, pclasses)
        if (peerErrors.isNotEmpty()) {
            peerErrors.forEach { System.err.println(it) }
            System.err.println("Found errors while compiling \"$sideName\"; exiting.")
            return false
        }
        compileSpecToTla(sideSpec, ast, unit, tlaOptConfig = tlaOptConfig, circularSide = pair)
    }

    for (proc in tlaProcTargets) {
        if (!runTlaStructuralPass(ast, proc, procDecls, librariesInUse)) {
            return false
        }
        // Synthetic plain-system spec: equivalent to <true> P <true> (no assume, no guarantee).
        compileSpecToTla(syntheticProcSpec(proc.name), ast, unit, tlaOptConfig = tlaOptConfig)
    }
    return true
}

/**
 * Preflight for TLA+ targets: parent/child rules plus bidirectional unbound-ordinary
 * check ([unsyncedAllowed] from the composition Spec's `unsynced` list). Other
 * alphabet integrity (e.g. dangling clients) remains JAR-only.
 */
private fun runTlaStructuralPass(
    ast: julay.compiler.ast.RootNode,
    program: julay.compiler.decl.ProcDecl,
    procDecls: List<julay.compiler.decl.ProcDecl>,
    librariesInUse: Set<String> = emptySet(),
    unsyncedAllowed: List<String> = emptyList(),
    allowlistLoc: ProgramLoc? = null,
): Boolean {
    val leafMap = leafActionMap(ast, program.allProcNames(procDecls).toSet(), librariesInUse)
    val alphabet = computeCompositionAlphabet(program, procDecls, leafMap)
    val components = program.allProcNames(procDecls).toSet()
    val lifecycle = ast.declNodes().filterIsInstance<julay.compiler.ast.ProcClassNode>()
        .filter { it.name() in components }
        .flatMap { it.lifecycleErrors() }
    val unbound = unboundOrdinaryActionErrors(
        alphabet,
        unsyncedAllowed = unsyncedAllowed,
        runtimeSynced = ast.handlerRuntimeActions(),
        allowlistLoc = allowlistLoc,
    )
    val childErrors = lifecycle + childSyncErrors(alphabet) +
        childParentPresenceErrors(alphabet, program.name) + unbound
    if (childErrors.isNotEmpty()) {
        childErrors.forEach { System.err.println(it) }
        System.err.println("Found errors while compiling \"${program.name}\"; exiting.")
        return false
    }
    return true
}

/** Plain `spec Name := Name` — TLA with no assumption and no guarantee invariants. */
internal fun syntheticProcSpec(procName: String): SpecNode {
    val loc = SourceLoc(0 to 0)
    return SpecNode(procName, ValueProcExprNode(procName, null, loc), loc)
}

/** Leaf spec compile target → plain system (decl params are body binders, not create-index). */
internal fun syntheticLeafSpec(leaf: LeafSpecNode): SpecNode {
    val loc = leaf.programLocation()
    val body = ValueProcExprNode(leaf.leafSpecName(), null, loc)
    return SpecNode(leaf.leafSpecName(), body, loc)
}
