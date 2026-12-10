package julay.compiler

import julay.compiler.ast.*
import julay.compiler.pass.validateProcExprsInModule
import julay.parser.JulayLexer
import julay.parser.JulayParser
import julay.program.library.JULAY_FUNLIB
import julay.program.library.JULAY_MODULE
import julay.program.library.JULAY_PAIR
import julay.program.library.JULAY_TYPELIB
import julay.program.library.LibraryRegistry
import org.antlr.v4.runtime.CharStreams
import org.antlr.v4.runtime.CommonTokenStream
import org.antlr.v4.runtime.tree.ParseTree
import java.nio.file.Path
import kotlin.io.path.nameWithoutExtension
import kotlin.io.path.pathString

private val PAIR_MODULE = LibraryRegistry.typelibModulePath(JULAY_PAIR)
private val PAIR_TYPE_IMPORT = LibraryRegistry.typelibSymbolPath(JULAY_PAIR, "Pair")

private data class ParseResult(val tree: JulayParser.RootContext, val usesPairOperator: Boolean)

private fun explicitPairTypeUses(tree: ParseTree, sourcePath: Path): List<ProgramLoc> {
    val lines = linkedSetOf<Int>()
    fun walk(node: ParseTree, pairTypeParameterInScope: Boolean) {
        val typeParams = when (node) {
            is JulayParser.Fun_declContext -> node.typeParams()
            is JulayParser.Type_declContext -> node.typeParams()
            else -> null
        }
        val pairIsTypeParameter = pairTypeParameterInScope || typeParams?.ID()?.any { it.text == "Pair" } == true
        if (node is JulayParser.TypeAtomContext && node.ID()?.text == "Pair" &&
            (!pairIsTypeParameter || node.typeArgs() != null)
        ) {
            lines += node.ID().symbol.line
        }
        for (i in 0 until node.childCount) walk(node.getChild(i), pairIsTypeParameter)
    }
    walk(tree, false)
    return lines.map { SourceLoc(Pair(it, it), sourcePath) }
}

fun loadCompilationUnit(entryPath: Path, extraLibraryPaths: List<Path> = emptyList()): Pair<CompilationUnit, List<CompileError>> {
    val searchPath = buildModuleSearchPath(entryPath, extraLibraryPaths)
    val errors = mutableListOf<CompileError>()
    val loaded = mutableMapOf<String, LoadedModule>()
    val loadingStack = mutableListOf<String>()
    val reportedMissingModules = mutableSetOf<String>()
    val dirtyModules = mutableSetOf<String>()
    val dirtyLeafLocs = mutableMapOf<String, ProgramLoc>()
    val pairUsesWithoutImport = mutableListOf<ProgramLoc>()
    val entryFallbackLoc: ProgramLoc = SourceLoc(Pair(1, 1), entryPath)

    fun parseFile(path: Path): ParseResult? {
        val input = CharStreams.fromFileName(path.pathString)
        val lexer = JulayLexer(input)
        val tokens = CommonTokenStream(lexer)
        val parser = JulayParser(tokens)
        lexer.removeErrorListeners()
        parser.removeErrorListeners()
        val syntaxListener = CollectingSyntaxErrorListener(path, errors)
        lexer.addErrorListener(syntaxListener)
        parser.addErrorListener(syntaxListener)
        val parseRoot = parser.root()
        if (parser.numberOfSyntaxErrors > 0) return null
        return ParseResult(parseRoot, tokens.tokens.any { it.type == JulayLexer.TO })
    }

    fun registerModuleSymbols(module: LoadedModule, symbols: MutableMap<String, ResolvedSymbol>) {
        if (module.isStub) return
        module.root.declNodes().forEach { decl ->
            if (decl is CompileNode) return@forEach
            // Non-entry modules only expose `export`ed decls to importers.
            if (!module.isEntry && !decl.isExported) return@forEach
            val key = when {
                // Funlib .jul modules may export several funs; import as julay.funlib.<funName>.
                module.modulePath.startsWith("$JULAY_MODULE.$JULAY_FUNLIB.") ->
                    LibraryRegistry.funlibModulePath(decl.name())
                // Typelib modules export each decl as julay.typelib.<module>.<name>.
                module.modulePath.startsWith("$JULAY_MODULE.$JULAY_TYPELIB.") ->
                    "${module.modulePath}.${decl.name()}"
                // Proclib: one primary export matching the module file (e.g. Timer).
                module.modulePath.startsWith("$JULAY_MODULE.") ->
                    module.modulePath
                else ->
                    qualifiedKey(listOf(module.modulePath, decl.name()))
            }
            symbols[key] = if (module.isEntry) {
                ResolvedSymbol.LocalDecl(decl, module.sourcePath)
            } else {
                ResolvedSymbol.ImportedDecl(decl, module.modulePath, module.sourcePath)
            }
        }
        FunBuiltinRegistry.all.forEach { builtin ->
            symbols[qualifiedKey(listOf(JULAY_MODULE, JULAY_FUNLIB, builtin.name))] = ResolvedSymbol.FunLib(builtin)
        }
    }

    fun cacheStub(modulePath: String, sourcePath: Path, isEntry: Boolean): LoadedModule {
        val stub = stubLoadedModule(modulePath, sourcePath, isEntry)
        loaded[modulePath] = stub
        return stub
    }

    fun markDirty(modulePath: String, leaf: ProgramLoc) {
        dirtyModules.add(modulePath)
        dirtyLeafLocs.putIfAbsent(modulePath, leaf)
    }

    fun noteChildDependency(parentModule: String, child: LoadedModule, importLoc: ProgramLoc) {
        if (child.isStub || child.modulePath in dirtyModules) {
            val leaf = dirtyLeafLocs[child.modulePath] ?: importLoc
            markDirty(parentModule, leaf)
        }
    }

    fun loadModule(
        modulePath: String,
        isEntry: Boolean,
        requestedFrom: ProgramLoc? = null,
    ): LoadedModule {
        if (modulePath in loaded) return loaded.getValue(modulePath)
        val errorLoc = requestedFrom ?: entryFallbackLoc
        if (modulePath in loadingStack) {
            val cycle = (loadingStack + modulePath).joinToString(" -> ") { "$it.jul" }
            errors.add(OneLocCompileError(errorLoc, "Circular import: $cycle"))
            reportedMissingModules.add(modulePath)
            return cacheStub(modulePath, entryPath, isEntry)
        }

        val sourcePath = if (isEntry) {
            entryPath
        } else {
            // The Pair expression must always bind the shipped record and its helper.
            resolveModuleSourcePath(modulePath, if (modulePath == PAIR_MODULE) emptyList() else searchPath) ?: run {
                errors.add(
                    OneLocCompileError(
                        errorLoc,
                        "Cannot find module \"$modulePath\" (looked for ${moduleFileName(modulePath)} on module path)",
                    ),
                )
                reportedMissingModules.add(modulePath)
                return cacheStub(modulePath, entryPath, isEntry)
            }
        }

        loadingStack.add(modulePath)

        val parseResult = parseFile(sourcePath)
        if (parseResult == null) {
            loadingStack.removeLast()
            markDirty(modulePath, SourceLoc(Pair(1, 1), sourcePath))
            return cacheStub(modulePath, sourcePath, isEntry)
        }
        val syntaxRoot = ASTBuilder(sourcePath, stdlibPairModule = !isEntry && modulePath == PAIR_MODULE)
            .visit(parseResult.tree) as RootNode

        val errorsBefore = errors.size

        if (!isEntry) {
            syntaxRoot.declNodes().filterIsInstance<CompileNode>().forEach { compile ->
                errors.add(
                    OneLocCompileError(
                        compile.programLocation(),
                        "Compile directives are only allowed in the entry file",
                    ),
                )
            }
        }

        if (parseResult.usesPairOperator) {
            val child = loadModule(PAIR_MODULE, isEntry = false, requestedFrom = syntaxRoot.programLocation())
            noteChildDependency(modulePath, child, syntaxRoot.programLocation())
        }

        syntaxRoot.importNodes().forEach { importNode ->
            val parts = importNode.qualifiedName().parts()
            if (parts.size >= 2) {
                val importLoc = importNode.programLocation()
                val builtin = FunBuiltinRegistry.resolveQualified(parts)
                if (builtin != null) {
                    if (builtin.collectionConstructor == CollectionConstructor.Map) {
                        val child = loadModule(PAIR_MODULE, isEntry = false, requestedFrom = importLoc)
                        noteChildDependency(modulePath, child, importLoc)
                    }
                    return@forEach
                }
                if (LibraryRegistry.isProclibImport(parts) && LibraryRegistry.isKotlinLibrary(parts[2])) {
                    return@forEach
                }
                // Funlib .jul: import julay.funlib.<funName>. Load a same-named file if present,
                // and always load packaged funlib modules (e.g. math.jul exporting max/min).
                if (LibraryRegistry.isFunlibImport(parts)) {
                    val directModule = parts.joinToString(".")
                    if (resolveModuleSourcePath(directModule, searchPath) != null) {
                        val child = loadModule(directModule, isEntry = false, requestedFrom = importLoc)
                        noteChildDependency(modulePath, child, importLoc)
                    }
                    LibraryRegistry.julayFunlibJulModules.forEach { name ->
                        val child = loadModule(
                            LibraryRegistry.funlibModulePath(name),
                            isEntry = false,
                            requestedFrom = importLoc,
                        )
                        noteChildDependency(modulePath, child, importLoc)
                    }
                    return@forEach
                }
                if (LibraryRegistry.isTypelibImport(parts)) {
                    val child = loadModule(
                        LibraryRegistry.typelibModulePath(parts[2]),
                        isEntry = false,
                        requestedFrom = importLoc,
                    )
                    noteChildDependency(modulePath, child, importLoc)
                    return@forEach
                }
                val importedModule = if (parts.first() == JULAY_MODULE) {
                    parts.joinToString(".")
                } else {
                    parts.dropLast(1).joinToString(".")
                }
                val child = loadModule(importedModule, isEntry = false, requestedFrom = importLoc)
                noteChildDependency(modulePath, child, importLoc)
            }
        }

        collectJulayStdlibModulePaths(syntaxRoot).forEach { stdlibPath ->
            val child = loadModule(stdlibPath, isEntry = false, requestedFrom = null)
            noteChildDependency(modulePath, child, entryFallbackLoc)
        }

        val moduleSymbolsSnapshot = mutableMapOf<String, ResolvedSymbol>()
        loaded.values.forEach { registerModuleSymbols(it, moduleSymbolsSnapshot) }
        val (moduleImportTable, importErrors) = buildImportTable(
            syntaxRoot,
            sourcePath,
            moduleSymbolsSnapshot,
            reportedMissingModules,
        )
        errors.addAll(importErrors)

        val importedPair = moduleImportTable.shortNames["Pair"] as? ResolvedSymbol.ImportedDecl
        if ((isEntry || modulePath != PAIR_MODULE) && importedPair?.modulePath != PAIR_MODULE) {
            pairUsesWithoutImport += explicitPairTypeUses(parseResult.tree, sourcePath)
        }

        val collectionImports = moduleImportTable.shortNames.mapNotNull { (name, symbol) ->
            (symbol as? ResolvedSymbol.FunLib)?.builtin?.collectionConstructor?.let { name to it }
        }.toMap()
        val pairHelper = if (parseResult.usesPairOperator) {
            loaded[PAIR_MODULE]?.root?.declNodes()?.filterIsInstance<FunNode>()?.singleOrNull {
                it.name() == PAIR_OPERATOR_CALLEE
            }
        } else null
        val root = if (parseResult.usesPairOperator || collectionImports.isNotEmpty()) {
            ASTBuilder(sourcePath, collectionImports, pairHelper, errors).visit(parseResult.tree) as RootNode
        } else syntaxRoot

        val moduleDeclNames = collectDeclNames(root)
        val modulePClassNames = collectPClassNames(root)
        val moduleProcNames = collectProcAliasNames(root)
        val moduleLeafSpecNames = collectLeafSpecNames(root)
        errors.addAll(
            validateProcExprsInModule(
                root,
                moduleDeclNames,
                modulePClassNames,
                moduleProcNames,
                moduleImportTable,
                moduleSymbolsSnapshot,
                moduleLeafSpecNames,
            ),
        )

        // Bubble dirty-module diagnostics onto successful imports of modules that themselves failed.
        root.importNodes().forEach { importNode ->
            val qn = importNode.qualifiedName()
            val parts = qn.parts()
            if (parts.size < 2) return@forEach
            val resolved = resolveImportTarget(qn, sourcePath, moduleSymbolsSnapshot) ?: return@forEach
            val importedModulePath = resolvedImportModulePath(resolved) ?: return@forEach
            if (importedModulePath !in dirtyModules) return@forEach
            val leaf = dirtyLeafLocs[importedModulePath] ?: importNode.programLocation()
            errors.add(
                TwoLocsCompileError(
                    importNode.programLocation(),
                    leaf,
                    "Module \"$importedModulePath\" has load errors",
                ),
            )
            markDirty(modulePath, importNode.programLocation())
        }

        if (errors.size > errorsBefore) {
            val leaf = errors.asSequence()
                .drop(errorsBefore)
                .mapNotNull { it.primaryLoc() }
                .firstOrNull()
                ?: SourceLoc(Pair(1, 1), sourcePath)
            markDirty(modulePath, leaf)
        }

        val module = LoadedModule(modulePath, sourcePath, root, isEntry, moduleImportTable)
        loaded[modulePath] = module
        loadingStack.removeLast()
        return module
    }

    val entryModulePath = entryPath.nameWithoutExtension
    val entryModule = loadModule(entryModulePath, isEntry = true)
    if (entryModule.isStub) {
        return emptyCompilationUnit(entryPath) to errors
    }

    val moduleSymbols = mutableMapOf<String, ResolvedSymbol>()
    loaded.values.forEach { registerModuleSymbols(it, moduleSymbols) }

    val loadedList = loaded.values.filter { !it.isStub }.toList()

    val stdlibPair = loaded[PAIR_MODULE]?.takeUnless { it.isEntry }
        ?.root?.declNodes()?.filterIsInstance<ObjClassNode>()?.singleOrNull()
    val userPairs = loadedList.filter { it.modulePath != PAIR_MODULE || it.isEntry }
        .flatMap { it.root.declNodes() }
        .filter { (it is ObjClassNode || it is DomainDeclNode) && it.name() == "Pair" }
    if (stdlibPair != null) {
        userPairs.forEach { other ->
            errors.add(
                TwoLocsCompileError(
                    other.programLocation(), stdlibPair.programLocation(),
                    "Type \"Pair\" conflicts with the standard-library type $PAIR_TYPE_IMPORT",
                ),
            )
        }
    }
    // Implicitly loading Pair for inference does not make its source name visible.
    // Check after loading the graph so a user-defined Pair retains normal type lookup.
    if (userPairs.isEmpty()) {
        pairUsesWithoutImport.forEach { loc ->
            errors.add(OneLocCompileError(loc, "Type \"Pair\" requires import $PAIR_TYPE_IMPORT"))
        }
    }

    val allDecls = loadedList.flatMap { it.root.declNodes() }
    val mergedRoot = entryModule.root.withImportsAndDecls(entryModule.root.importNodes(), allDecls)

    val entryDeclNames = collectDeclNames(entryModule.root)
    val allPClassNames = collectPClassNames(mergedRoot)
    val allProcNames = collectProcAliasNames(mergedRoot)
    val allLeafSpecNames = collectLeafSpecNames(mergedRoot)

    return CompilationUnit(
        entryPath = entryPath,
        root = mergedRoot,
        modules = loadedList,
        importTable = entryModule.importTable,
        moduleSymbols = moduleSymbols,
        entryDeclNames = entryDeclNames,
        allPClassNames = allPClassNames,
        allProcNames = allProcNames,
        allLeafSpecNames = allLeafSpecNames,
    ) to errors
}

fun buildModuleSearchPath(entryPath: Path, extraLibraryPaths: List<Path>): List<Path> {
    val paths = mutableListOf<Path>()
    // Resolve so a bare "main.jul" still contributes its directory (cwd) as a search root.
    entryPath.toAbsolutePath().normalize().parent?.let { paths.add(it) }
    extraLibraryPaths.forEach { paths.add(it) }
    System.getenv("JULAY_PATH")?.split(':')?.filter { it.isNotEmpty() }?.forEach { paths.add(Path.of(it)) }
    return paths.distinct()
}

fun collectJulayStdlibModulePaths(node: ASTNode): Set<String> {
    val paths = mutableSetOf<String>()
    fun walk(n: ASTNode) {
        if (n is ValueProcExprNode && n.isQualified()) {
            val parts = n.qualifiedParts()!!
            if (LibraryRegistry.isProclibImport(parts) &&
                LibraryRegistry.isJulayStdlib(parts[2])
            ) {
                paths.add(parts.joinToString("."))
            }
        }
        n.children.forEach { walk(it) }
    }
    walk(node)
    return paths
}
