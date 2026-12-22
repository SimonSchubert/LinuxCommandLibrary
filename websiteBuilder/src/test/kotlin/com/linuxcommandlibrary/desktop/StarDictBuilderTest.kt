package com.linuxcommandlibrary.desktop

import java.io.File
import java.nio.ByteBuffer
import java.util.zip.ZipFile
import kotlin.io.path.createTempDirectory
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import kotlin.test.assertFalse

class StarDictBuilderTest {
    private fun withDirectory(test: (File) -> Unit) {
        val dir = createTempDirectory().toFile()
        try {
            test(dir)
        } finally {
            dir.deleteRecursively()
        }
    }

    @Test
    fun archiveContainsSortedByteIndexedDefinitions() = withDirectory { dir ->
        val expected = linkedMapOf("alpha" to "café", "Beta" to "日本語", "z" to "last", "Ä" to "end")
        for ((name, text) in expected.entries.reversed()) {
            dir.resolve("$name.md").writeText("**$text**\n")
        }
        // Case-only variants can coexist on case-sensitive file systems.
        val variant = dir.resolve("Alpha.md")
        val words = if (variant.createNewFile()) {
            variant.writeText("first")
            mapOf("Alpha" to "first") + expected
        } else {
            expected
        }
        val archive = buildStarDict(dir, dir.resolve("output"))
        assertEquals("linux-command-library-stardict.zip", archive.name)
        ZipFile(archive).use { zip ->
            val base = "linux-command-library"
            fun bytes(ext: String) = zip.getInputStream(zip.getEntry("$base.$ext")).use { it.readBytes() }
            assertEquals(listOf("$base.dict", "$base.idx", "$base.ifo"), zip.entries().asSequence().map { it.name }.sorted().toList())
            val data = bytes("dict")
            val index = ByteBuffer.wrap(bytes("idx"))
            assertEquals(
                listOf(
                    "StarDict's dict ifo file", "version=2.4.2", "bookname=Linux Command Library",
                    "wordcount=${words.size}", "idxfilesize=${index.remaining()}", "sametypesequence=m",
                ),
                bytes("ifo").decodeToString().trimEnd().lines(),
            )
            var position = 0
            for ((word, text) in words) {
                val start = index.position()
                while (index.get().toInt() != 0) Unit
                assertEquals(word, index.array().decodeToString(start, index.position() - 1))
                val offset = index.int
                val size = index.int
                assertEquals(position, offset)
                assertEquals(text, data.decodeToString(offset, offset + size))
                position += size
            }
            assertFalse(index.hasRemaining())
            assertEquals(data.size, position)
        }
    }

    @Test
    fun preservesExamplesAndCrossReferences() {
        val markdown = """
            # PARAMETERS
            **--out** _FILE_NAME_
            > Use `output_file`.
            <!-- verified: hidden -->
            # TLDR
            ```echo "${'$'}HOME" | grep '**/*.md' > file_name```
            ```bash
            # keep shell comments
            echo _literal_
            ```
            ```first command
            second command```
            ```
            # SEE ALSO
            [cat](/man/cat)(1)
        """.trimIndent()
        assertEquals(
            """
            PARAMETERS
            --out FILE_NAME
            Use output_file.

            TLDR
            echo "${'$'}HOME" | grep '**/*.md' > file_name
            # keep shell comments
            echo _literal_
            first command
            second command
            SEE ALSO
            cat(1)
            """.trimIndent(),
            plainText(markdown),
        )
    }

    @Test
    fun rejectsEmptyInputAndInvalidDefinitions() = withDirectory { dir ->
        val output = dir.resolve("output")
        assertFailsWith<IllegalArgumentException> { buildStarDict(dir, output) }
        for (invalid in listOf("<!-- verified -->", "bad\u0000text")) {
            dir.resolve("bad.md").writeText(invalid)
            assertFailsWith<IllegalArgumentException> { buildStarDict(dir, output) }
        }
    }
}
