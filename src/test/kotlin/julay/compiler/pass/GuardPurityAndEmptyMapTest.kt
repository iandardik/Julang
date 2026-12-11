package julay.compiler.pass

import julay.compiler.prepareCheckedCompilation
import java.nio.file.Files
import kotlin.test.Test
import kotlin.test.assertNotNull
import kotlin.test.assertNull

class GuardPurityAndEmptyMapTest {
    @Test
    fun emptyMapOfInRecordLiteralTypeChecks() {
        val src = """
            import julay.funlib.mapOf
            type Delivery { counts : Map<String, Int> }
            static proc Box {
                var d : Delivery
                constructor initially(args : List<String>) {
                    transit:
                        d := Delivery { counts := mapOf() }
                }
                internal transition noop() {
                    guard: true
                    transit: d := d
                }
            }
            proc T := Box
            compile T
        """.trimIndent()
        assertNotNull(compileSnippet(src), "empty mapOf() in record field must type-check")
    }

    @Test
    fun trimAndSplitAllowedInGuards() {
        val src = """
            import julay.funlib.trim
            import julay.funlib.split
            import julay.funlib.length
            import julay.funlib.startsWith
            static proc Box {
                var s : String
                constructor initially(args : List<String>) {
                    transit: s := " a "
                }
                internal transition check() {
                    guard: startsWith(trim(s), "a") & length(split(s, " ")) >= 1
                    transit: s := trim(s)
                }
            }
            proc T := Box
            compile T
        """.trimIndent()
        assertNotNull(compileSnippet(src), "trim/split must be allowed in guards")
    }

    @Test
    fun readFileRejectedInGuard() {
        val src = """
            import julay.funlib.readFile
            static proc Box {
                var x : Int
                constructor initially(args : List<String>) { transit: x := 0 }
                internal transition tick() {
                    guard: readFile("f") ~= ""
                    transit: x := x + 1
                }
            }
            proc T := Box
            compile T
        """.trimIndent()
        assertNull(compileSnippet(src), "readFile in guard must be a type error")
    }

    @Test
    fun printlnRejectedInGuard() {
        val src = """
            import julay.funlib.println
            static proc Box {
                var x : Int
                constructor initially(args : List<String>) { transit: x := 0 }
                internal transition tick() {
                    guard: println("nope")
                    transit: x := x + 1
                }
            }
            proc T := Box
            compile T
        """.trimIndent()
        assertNull(compileSnippet(src), "println in guard must be a type error")
    }

    private fun compileSnippet(source: String) =
        Files.createTempFile("guard-purity-", ".jul").toFile().let { f ->
            f.writeText(source)
            try {
                prepareCheckedCompilation(f.toPath())
            } finally {
                f.delete()
            }
        }
}
