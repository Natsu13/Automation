package cz.natsu.automation

import cz.natsu.automation.engine.Script
import org.junit.Assume.assumeTrue
import org.junit.Test
import java.io.File

/**
 * Runs a script file on the PC, without the phone. Skipped unless SCRIPT_FILE is set:
 *
 *   $env:SCRIPT_FILE = "C:\path\test.txt"; .\gradlew :app:testDebugUnitTest --tests "*ScriptPlayground*" --rerun -i
 *
 * Variables can be given as SCRIPT_VARS="a=1;b=text". Calls of blocks fail ("neznámá funkce"),
 * everything else of the language works. The result and the variables are printed.
 */
class ScriptPlayground {
    private class Vars(val values: MutableMap<String, Any?>) : Script.Host {
        override fun get(name: String): Any? = if (name in values) values[name] else Script.MISSING
        override fun set(name: String, value: Any?) {
            values[name] = value
        }

        override fun chip(index: Int): String = ""
    }

    @Test
    fun run() {
        val path = System.getenv("SCRIPT_FILE")
        assumeTrue("SCRIPT_FILE not set", !path.isNullOrBlank())
        val vars = Vars(
            System.getenv("SCRIPT_VARS").orEmpty().split(';').filter { '=' in it }
                .associateTo(mutableMapOf()) { it.substringBefore('=').trim() to it.substringAfter('=') },
        )
        val result = try {
            Script.text(Script.run(File(path!!).readText(), vars))
        } catch (e: Exception) {
            "CHYBA: ${e.message}"
        }
        println("=== výsledek ===\n$result\n=== proměnné ===")
        vars.values.forEach { (k, v) -> println("$k = ${Script.text(v)}") }
    }
}
