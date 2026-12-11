package julay.test

import java.io.File
import kotlin.test.fail

/**
 * Shared TLC / tla2tools location for the test suite.
 * Gradle downloads the jar and passes `-Dtla2tools.jar=…`; missing or empty jars
 * must fail the suite up front rather than skip or fail mid-test.
 */
object TlcTools {
    fun jarPathProperty(): String? =
        System.getProperty("tla2tools.jar")?.takeIf { it.isNotBlank() }

    fun jarFile(): File {
        val prop = jarPathProperty()
            ?: fail(
                "TLC/tla2tools is not configured: system property tla2tools.jar is missing. " +
                    "Run tests via ./gradlew test (which downloads build/tla2tools/tla2tools.jar).",
            )
        return File(prop)
    }

    /** High-level gate: refuse TLC-dependent work if the jar is absent or empty. */
    fun requirePresent() {
        val jar = jarFile()
        if (!jar.isFile || jar.length() == 0L) {
            fail(
                "TLC/tla2tools not found where expected: ${jar.path}. " +
                    "Refusing to run TLC-dependent tests. " +
                    "Ensure ./gradlew downloadTla2tools (or ./gradlew test) can fetch tla2tools.jar.",
            )
        }
    }
}
