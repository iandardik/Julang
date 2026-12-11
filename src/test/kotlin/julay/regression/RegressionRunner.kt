package julay.regression

import java.io.File
import java.nio.file.Files
import kotlin.test.assertTrue

object RegressionRunner {
    private val httpLock = Any()

    fun runAll(projectRoot: File) {
        val caseFilter = System.getenv("REGRESSION_CASE")?.trim()?.takeIf { it.isNotEmpty() }
        val cases = RegressionCases.loadAll(projectRoot).filter { case ->
            caseFilter == null ||
                case.id == caseFilter ||
                case.id.startsWith("$caseFilter/") ||
                case.id.endsWith("/$caseFilter")
        }
        check(cases.isNotEmpty()) {
            "No regression cases matched REGRESSION_CASE=${caseFilter ?: "(unset)"}"
        }
        ensureCompilerJar(projectRoot)
        val failures = mutableListOf<Pair<String, Throwable>>()
        cases.forEach { case ->
            if (case.disabled) {
                println("Regression case: ${case.id} (skipped, disabled)")
                return@forEach
            }
            println("Regression case: ${case.id}")
            val block = {
                try {
                    runCase(projectRoot, case)
                    println("  passed: ${case.id}")
                } catch (e: Throwable) {
                    System.err.println("  FAILED: ${case.id}")
                    failures += case.id to e
                }
            }
            if ("http" in case.tags) {
                synchronized(httpLock) { block() }
            } else {
                block()
            }
        }
        if (failures.isNotEmpty()) {
            val summary = failures.joinToString("\n") { (id, err) ->
                val cause = err.cause?.message ?: err.message ?: err.toString()
                "  - $id: ${cause.lineSequence().firstOrNull() ?: cause}"
            }
            throw AssertionError(
                "Regression failures (${failures.size}):\n$summary",
                failures.first().second,
            )
        }
    }

    /** Go builds do not need Gradle warmup; just require julayc.jar to exist. */
    private fun ensureCompilerJar(projectRoot: File) {
        val compilerJar = File(projectRoot, "build/libs/julayc.jar").takeIf { it.exists() }
            ?: File(projectRoot, "julayc.jar")
        check(compilerJar.exists()) {
            "julayc.jar not found. Run ./gradlew shadowJar first."
        }
    }

    fun runCase(projectRoot: File, case: CaseFile) {
        val deadlineMs = System.currentTimeMillis() + RegressionTimeouts.CASE_MS
        val workspaceParent = File(projectRoot, "build/regression-workspace")
        workspaceParent.mkdirs()
        val workspace = Files.createTempDirectory(
            workspaceParent.toPath(),
            "${case.id.replace('/', '-')}-",
        ).toFile()
        var background: JulProcess.Running? = null
        try {
            val source = File(projectRoot, case.source)
            check(source.exists()) { "Missing source file: ${case.source}" }
            RegressionTimeouts.requireRemaining(case.id, deadlineMs)
            val compileResult = JulCompiler.compile(
                projectRoot,
                workspace,
                source,
                timeoutMs = RegressionTimeouts.capMs(RegressionTimeouts.CASE_MS, deadlineMs),
                compileArgs = case.compileArgs,
            )

            if (case.expectCompileFailure) {
                assertCompileFailure(case, compileResult)
                return
            }

            case.expectCompileOutputContains.forEach { needle ->
                assertTrue(
                    compileResult.output.contains(needle),
                    "Compiler output for case ${case.id} missing expected substring: $needle\n--- output ---\n${compileResult.output}",
                )
            }

            if (case.programs.isEmpty()) {
                if (case.expectBinaries) {
                    check(compileResult.binaries.isNotEmpty()) {
                        "Expected binaries for case ${case.id} but none were produced\n--- compiler output ---\n${compileResult.output}"
                    }
                    assertTrue(
                        !compileResult.output.contains("never called by a peer"),
                        "Unexpected orphan error for case ${case.id}\n--- output ---\n${compileResult.output}",
                    )
                } else {
                    check(compileResult.binaries.isNotEmpty() || case.expectCompileOutputContains.isNotEmpty()) {
                        "No program binaries produced for ${case.source}\n--- compiler output ---\n${compileResult.output}"
                    }
                }
                return
            }

            check(compileResult.binaries.isNotEmpty()) {
                "No program binaries produced for ${case.source}\n--- compiler output ---\n${compileResult.output}"
            }

            stageWorkspaceFiles(projectRoot, workspace, case)

            case.programs.forEach { program ->
                RegressionTimeouts.requireRemaining(case.id, deadlineMs)
                background = runProgram(
                    projectRoot, case, workspace, compileResult.binaries, program, background, deadlineMs,
                )
            }
        } finally {
            background?.destroy()
            workspace.deleteRecursively()
        }
    }

    /** Copy CLI arg paths that exist under the project root into the isolated workspace. */
    private fun stageWorkspaceFiles(projectRoot: File, workspace: File, case: CaseFile) {
        case.programs
            .flatMap { it.run?.args ?: emptyList() }
            .distinct()
            .forEach { arg ->
                val src = File(projectRoot, arg)
                if (!src.isFile) return@forEach
                val dest = File(workspace, arg)
                dest.parentFile.mkdirs()
                Files.copy(src.toPath(), dest.toPath(), java.nio.file.StandardCopyOption.REPLACE_EXISTING)
            }
    }

    private fun assertCompileFailure(case: CaseFile, compileResult: CompileResult) {
        assertTrue(
            compileResult.binaries.isEmpty(),
            "Expected compile failure for case ${case.id} but binaries were produced: ${compileResult.binaries.keys}",
        )
        assertTrue(
            compileResult.exitCode != 0,
            "Expected non-zero julayc exit for case ${case.id} but got ${compileResult.exitCode}\n--- output ---\n${compileResult.output}",
        )
        case.expectCompileOutputContains.forEach { needle ->
            assertTrue(
                compileResult.output.contains(needle),
                "Compiler output for case ${case.id} missing expected substring: $needle\n--- output ---\n${compileResult.output}",
            )
        }
    }

    private fun cappedRun(run: RunConfig, deadlineMs: Long): RunConfig {
        val remaining = RegressionTimeouts.remainingMs(deadlineMs)
        check(remaining > 0) { "No time remaining for program run" }
        return run.copy(
            timeoutMs = minOf(run.timeoutMs, remaining),
            durationMs = run.durationMs?.let { minOf(it, remaining) },
        )
    }

    private fun runProgram(
        projectRoot: File,
        case: CaseFile,
        workspace: File,
        binaries: Map<String, File>,
        program: ProgramCase,
        background: JulProcess.Running?,
        deadlineMs: Long,
    ): JulProcess.Running? {
        val binary = binaries[program.name]
            ?: throw AssertionError("No binary for program ${program.name} in case ${case.id}; have ${binaries.keys}")
        val run = program.run
            ?: throw AssertionError("Program ${program.name} in case ${case.id} has no run config")
        val capped = cappedRun(run, deadlineMs)

        var activeBackground = background
        try {
            // HTTP cases get an ephemeral port passed as the last CLI arg (see server fixtures).
            val httpPort = if (capped.http.isNotEmpty() || case.tags.contains("http")) {
                HttpProbe.allocatePort()
            } else {
                null
            }
            val runArgs = if (httpPort != null) capped.args + httpPort.toString() else capped.args

            if (program.dependsOn != null) {
                val depBinary = binaries[program.dependsOn]
                    ?: throw AssertionError("dependsOn ${program.dependsOn} not found for ${program.name}")
                activeBackground?.destroy()
                val depArgs = if (httpPort != null) listOf(httpPort.toString()) else emptyList()
                activeBackground = JulProcess.startBackground(depBinary, workspace, emptyList(), depArgs)
                if (httpPort != null) {
                    HttpProbe.waitForPort(httpPort, portWaitMs(deadlineMs))
                }
            }

            val stdout = when {
                capped.http.isNotEmpty() -> {
                    activeBackground?.destroy()
                    activeBackground = JulProcess.startBackground(binary, workspace, capped.stdin, runArgs)
                    val port = httpPort!!
                    HttpProbe.waitForPort(port, portWaitMs(deadlineMs))
                    capped.http.forEach { HttpProbe.postExpectBody(port, it.post, it.expectBody) }
                    val captureMs = capped.durationMs ?: 3_000L
                    activeBackground!!.collect(RegressionTimeouts.capMs(captureMs, deadlineMs))
                }
                capped.background -> {
                    activeBackground?.destroy()
                    activeBackground = JulProcess.startBackground(binary, workspace, capped.stdin, runArgs)
                    if (httpPort != null) {
                        HttpProbe.waitForPort(httpPort, portWaitMs(deadlineMs))
                    }
                    val captureMs = capped.durationMs ?: capped.timeoutMs
                    activeBackground!!.collect(RegressionTimeouts.capMs(captureMs, deadlineMs))
                }
                else -> {
                    val result = JulProcess.runToCompletion(binary, workspace, capped, capped.timeoutMs)
                    if (result.exitCode != 0) {
                        throw AssertionError(
                            "Program exited with code ${result.exitCode}\n--- stdout ---\n${result.stdout}",
                        )
                    }
                    result.stdout
                }
            }

            if (program.expectFailure) {
                throw AssertionError(
                    "Expected program ${program.name} in case ${case.id} to fail but it completed successfully",
                )
            }
            StdoutMatcher.assertMatches(projectRoot, stdout, capped)
        } catch (e: AssertionError) {
            if (!program.expectFailure) throw e
            val message = e.message ?: ""
            program.expectFailureOutputContains.forEach { needle ->
                assertTrue(
                    message.contains(needle),
                    "Failure output for ${program.name} in case ${case.id} missing expected substring: $needle\n--- message ---\n$message",
                )
            }
        }
        return activeBackground
    }

    private fun portWaitMs(deadlineMs: Long): Long =
        RegressionTimeouts.capMs(10_000L, deadlineMs)
}
