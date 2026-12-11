package julay.regression

import julay.test.TlcTools
import java.io.File
import java.nio.file.Files
import java.util.concurrent.TimeUnit
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

class BackendAgreementTest {
    @Test
    fun `mapOf keeps the last value for equal keys`() {
        assertBackendAgreement(
            "map/duplicate-map-keys.jul", "DuplicateMapKeys", "LastEntryWins",
            expectedOutput = "literal=2\ncomputed=4\nother=5\n",
            expectedDistinctStates = 2,
        )
    }

    @Test
    fun `integer division and remainder truncate toward zero`() {
        assertBackendAgreement(
            "expr/signed-integer-arithmetic.jul", "SignedIntegerArithmetic", "SignedResults",
            expectedOutput = "signed=true\nboundary=true\n",
            expectedDistinctStates = 1,
        )
    }

    private fun assertBackendAgreement(
        fixture: String,
        program: String,
        invariant: String,
        expectedOutput: String,
        expectedDistinctStates: Int,
    ) {
        val root = File(".").canonicalFile
        val workspace = Files.createTempDirectory("julay-backend-agreement").toFile()
        try {
            val compiled = JulCompiler.compile(root, workspace, File(root, "regression/input/$fixture"))
            assertEquals(0, compiled.exitCode, compiled.output)
            val binary = checkNotNull(compiled.binaries[program]) { compiled.output }
            val native = JulProcess.runToCompletion(
                binary, workspace,
                RunConfig(
                    timeoutMs = 10_000,
                    durationMs = null,
                    stdin = emptyList(),
                    args = emptyList(),
                    background = false,
                    expectStdout = expectedOutput,
                    expectStdoutContains = emptyList(),
                    expectStdoutLinesUnordered = emptyList(),
                    expectStdoutMatches = null,
                    http = emptyList(),
                ),
            )
            assertEquals(0, native.exitCode, native.stdout)
            assertEquals(expectedOutput, native.stdout)

            val module = "${program}Spec"
            val config = File(workspace, "$module.cfg")
            assertTrue(config.readLines().any { it.trim() == "INVARIANT $invariant" }, config.readText())
            val log = File(workspace, "tlc.log")
            val process = ProcessBuilder(
                "java", "-XX:+UseParallelGC", "-cp", TlcTools.jarFile().absolutePath,
                "tlc2.TLC", "-workers", "1", "-config", config.name, "$module.tla",
            ).directory(workspace).redirectErrorStream(true).redirectOutput(log).start()
            val finished = process.waitFor(30, TimeUnit.SECONDS)
            if (!finished) process.destroyForcibly().waitFor(5, TimeUnit.SECONDS)
            val output = log.readText()
            assertTrue(finished, "TLC timed out on $module\n$output")
            assertEquals(0, process.exitValue(), output)
            assertTrue("Model checking completed. No error has been found." in output, output)
            assertTrue(", $expectedDistinctStates distinct states found," in output, output)
        } finally {
            workspace.deleteRecursively()
        }
    }
}
