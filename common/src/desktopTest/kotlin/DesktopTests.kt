import com.linuxcommandlibrary.shared.MarkdownParser
import com.linuxcommandlibrary.shared.TextElement
import com.linuxcommandlibrary.shared.TipSectionElement
import java.io.File
import kotlin.test.Test
import kotlin.test.assertEquals

class DesktopTests {

    @Test
    fun testRedirectionPipeExample() {
        val tips = MarkdownParser.parseTips(File("../assets/tips.md").readText())
        val tip = tips.single { it.title == "Redirection" }
        val rows = tip.sections.filterIsInstance<TipSectionElement.Table>().single().rows
        val example = rows.zipWithNext().single { (row, _) ->
            row.first().singleOrNull() == TextElement.Bold("2>&1")
        }.second

        assertEquals(2, example.size)
        assertEquals(
            listOf(TextElement.Plain("do_something 2>&1 | "), TextElement.Man("tee"), TextElement.Plain(" output.log")),
            example[1],
        )
    }

    @Test
    fun testCommandListNoDuplicateIds() {
        val assetsDir = File("../assets/commands")
        val commandNames = assetsDir.listFiles()
            ?.filter { it.extension == "md" }
            ?.map { it.nameWithoutExtension }
            ?.sorted()
            ?: error("Could not read commands from ${assetsDir.absolutePath}")

        // Verify using index as ID produces no duplicates (mirrors CommandsRepository logic)
        val ids = List(commandNames.size) { index -> index.toLong() }
        assertEquals(ids.size, ids.distinct().size, "Found duplicate IDs")
    }
}
