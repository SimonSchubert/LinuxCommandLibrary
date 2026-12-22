package com.linuxcommandlibrary.desktop

import java.io.DataOutputStream
import java.io.File
import java.util.Arrays
import java.util.zip.ZipEntry
import java.util.zip.ZipOutputStream

fun main(args: Array<String>) {
    buildStarDict(File("assets/commands"), File(args.single()))
}

private const val baseName = "linux-command-library"
private const val maxUInt32 = 0xffff_ffffL

private class Command(val file: File) {
    val word = file.nameWithoutExtension.toByteArray()
    // StarDict folds only ASCII letters before comparing UTF-8 bytes.
    val folded = file.nameWithoutExtension.map { if (it in 'A'..'Z') it.lowercaseChar() else it }
        .joinToString("").toByteArray()
}

internal fun buildStarDict(source: File, output: File): File {
    val commands = source.listFiles().orEmpty()
        .filter { it.isFile && it.extension == "md" }
        .map(::Command)
        .sortedWith { a, b ->
            val order = Arrays.compareUnsigned(a.folded, b.folded)
            if (order == 0) Arrays.compareUnsigned(a.word, b.word) else order
        }
    require(commands.isNotEmpty()) { "No Markdown commands in $source" }

    output.mkdirs()
    val dict = output.resolve("$baseName.dict")
    val idx = output.resolve("$baseName.idx")
    val info = output.resolve("$baseName.ifo")
    dict.outputStream().buffered().use { data ->
        DataOutputStream(idx.outputStream().buffered()).use { index ->
            var offset = 0L
            for (command in commands) {
                val file = command.file
                require(file.nameWithoutExtension.isNotBlank() && command.word.size < 256) { "Invalid headword in $file" }
                val text = plainText(file.readText())
                require(text.isNotBlank() && '\u0000' !in text) { "Invalid definition in $file" }
                val bytes = text.toByteArray()
                require(offset + bytes.size <= maxUInt32) { "StarDict 32-bit limit exceeded at $file" }
                index.write(command.word)
                index.writeByte(0)
                index.writeInt(offset.toInt())
                index.writeInt(bytes.size)
                data.write(bytes)
                offset += bytes.size
            }
        }
    }
    info.writeText(
        """
        StarDict's dict ifo file
        version=2.4.2
        bookname=Linux Command Library
        wordcount=${commands.size}
        idxfilesize=${idx.length()}
        sametypesequence=m
        """.trimIndent() + "\n",
    )

    val archive = output.resolve("$baseName-stardict.zip")
    ZipOutputStream(archive.outputStream().buffered()).use { zip ->
        for (file in listOf(info, idx, dict)) {
            zip.putNextEntry(ZipEntry(file.name))
            file.inputStream().use { it.copyTo(zip) }
            zip.closeEntry()
        }
    }
    return archive
}

private val comments = Regex("""(?s)<!--.*?-->""")
private val heading = Regex("""^#{1,6} +""")
private val section = Regex("""# [A-Z][A-Z ]+""")
private val resource = Regex("""\[([^]]+)]\((https?://.+)\)""")
private val markup = Regex(
    """```(.+?)```|`([^`]+)`|\[([^]]+)]\((?:/man/|https?://)[^)]+\)|\*\*(.+?)\*\*|(?<!\w)_([^\s_](?:.*?[^\s_])?)_(?!\w)""",
)

private val languageFence = Regex("```[a-zA-Z0-9+-]*")
private val blankLines = Regex("\\n{3,}")

internal fun plainText(markdown: String): String {
    var fenced = false
    return comments.replace(markdown, "").lineSequence().mapNotNull { line ->
        // Some pages have a closing fence without a matching opener.
        if (fenced && section.matches(line)) fenced = false
        when {
            fenced -> {
                fenced = "```" !in line
                line.replace("```", "").takeUnless { it.isEmpty() && !fenced }
            }
            line.startsWith("```") -> {
                fenced = "```" !in line.drop(3)
                if (languageFence.matches(line.trimEnd())) return@mapNotNull null
                val code = line.replace("```", "")
                resource.matchEntire(code)?.let { "${it.groupValues[1]} (${it.groupValues[2]})" } ?: code
            }
            else -> markup.replace(line.replace(heading, "").removePrefix("> ")) { match ->
                match.groupValues.drop(1).first { it.isNotEmpty() }
            }
        }
    }.joinToString("\n").replace(blankLines, "\n\n").trim()
}
