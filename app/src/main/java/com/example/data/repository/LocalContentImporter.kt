package com.example.data.repository

import android.content.Context
import android.net.Uri
import android.provider.OpenableColumns
import com.example.domain.LocalContentImport
import com.example.domain.Taxonomy
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.File
import java.io.FileInputStream
import java.io.FileOutputStream

/**
 * Android ContentResolver bridge for Phase 10d local file loading.
 * Reads picked URIs on [Dispatchers.IO], parses on [Dispatchers.Default], and writes validated
 * content into the same Phase 8 `filesDir/content/` directory used by [ContentSource].
 */
class LocalContentImporter(
    private val context: Context,
    private val contentSource: ContentSource,
) {

    suspend fun importCardJsonUris(
        uris: List<Uri>,
        onProgress: (String) -> Unit,
        downloadedOnly: Boolean = false,
    ): LocalContentImport.Outcome {
        if (uris.isEmpty()) return LocalContentImport.Outcome.Failure("", "No card files selected")

        val files = withContext(Dispatchers.IO) {
            val list = ArrayList<Pair<String, String>>(uris.size)
            for ((idx, uri) in uris.withIndex()) {
                val name = resolveDisplayName(uri, fallback = "cards_${idx + 1}.json")
                onProgress("Reading $name (${idx + 1}/${uris.size})…")
                val text = context.contentResolver.openInputStream(uri)?.use { stream ->
                    stream.bufferedReader(Charsets.UTF_8).readText()
                } ?: return@withContext Result.failure<List<Pair<String, String>>>(
                    IllegalStateException("Could not open $name"),
                )
                list.add(name to text)
            }
            Result.success(list)
        }.getOrElse { err ->
            return LocalContentImport.Outcome.Failure("", err.message ?: "Could not read file")
        }

        val (existingIndex, outlineText) = withContext(Dispatchers.IO) {
            val idx = if (downloadedOnly) {
                contentSource.readDownloadedText("bank/bank_index.json").orEmpty()
            } else {
                runCatching { contentSource.readText("bank/bank_index.json") }.getOrDefault("")
            }
            val outline = runCatching { contentSource.readText("topic_outline.md") }.getOrDefault("")
            idx to outline
        }

        return withContext(Dispatchers.Default) {
            val outline = Taxonomy.parseOutline(outlineText)
            LocalContentImport.stageAndCommitCardJsonFiles(
                contentDir = contentSource.contentDir,
                files = files,
                existingBankIndexJson = existingIndex,
                outline = outline,
                onProgress = onProgress,
            )
        }
    }

    suspend fun importNoteUris(
        uris: List<Uri>,
        onProgress: (String) -> Unit,
        downloadedOnly: Boolean = false,
    ): LocalContentImport.Outcome {
        if (uris.isEmpty()) return LocalContentImport.Outcome.Failure("", "No note files selected")

        val files = withContext(Dispatchers.IO) {
            val list = ArrayList<Pair<String, ByteArray>>(uris.size)
            for ((idx, uri) in uris.withIndex()) {
                val name = resolveDisplayName(uri, fallback = "note_${idx + 1}.md")
                onProgress("Reading $name (${idx + 1}/${uris.size})…")
                val bytes = context.contentResolver.openInputStream(uri)?.use { it.readBytes() }
                    ?: return@withContext Result.failure<List<Pair<String, ByteArray>>>(
                        IllegalStateException("Could not open $name"),
                    )
                list.add(name to bytes)
            }
            Result.success(list)
        }.getOrElse { err ->
            return LocalContentImport.Outcome.Failure("", err.message ?: "Could not read note file")
        }

        val (existingIndex, outlineText) = withContext(Dispatchers.IO) {
            val idx = if (downloadedOnly) {
                contentSource.readDownloadedText("notes/notes_index.json").orEmpty()
            } else {
                runCatching { contentSource.readText("notes/notes_index.json") }.getOrDefault("")
            }
            val outline = runCatching { contentSource.readText("topic_outline.md") }.getOrDefault("")
            idx to outline
        }

        return withContext(Dispatchers.Default) {
            val outline = Taxonomy.parseOutline(outlineText)
            LocalContentImport.stageAndCommitNoteFiles(
                contentDir = contentSource.contentDir,
                files = files,
                existingNotesIndexJson = existingIndex,
                outline = outline,
                onProgress = onProgress,
            )
        }
    }

    suspend fun importWorkbookUris(
        uris: List<Uri>,
        onProgress: (String) -> Unit,
        downloadedOnly: Boolean = false,
    ): LocalContentImport.Outcome {
        if (uris.isEmpty()) return LocalContentImport.Outcome.Failure("", "No workbook selected")

        // Copy picked .xlsx URIs to temporary cache files on IO so our two-pass ZipInputStream
        // parser can stream 24,000+ rows without holding the whole file in RAM.
        val tempFiles = ArrayList<Pair<String, File>>(uris.size)
        try {
            val copyResult = withContext(Dispatchers.IO) {
                for ((idx, uri) in uris.withIndex()) {
                    val name = resolveDisplayName(uri, fallback = "workbook_${idx + 1}.xlsx")
                    onProgress("Copying $name (${idx + 1}/${uris.size})…")
                    val tmp = File.createTempFile("qbank_import_", ".xlsx", context.cacheDir)
                    val opened = context.contentResolver.openInputStream(uri)
                    if (opened == null) {
                        tmp.delete()
                        return@withContext Result.failure<Unit>(IllegalStateException("Could not open $name"))
                    }
                    opened.use { input ->
                        FileOutputStream(tmp).use { output ->
                            input.copyTo(output, bufferSize = 64 * 1024)
                        }
                    }
                    tempFiles.add(name to tmp)
                }
                Result.success(Unit)
            }
            if (copyResult.isFailure) {
                return LocalContentImport.Outcome.Failure(
                    fileName = "",
                    message = copyResult.exceptionOrNull()?.message ?: "Could not read workbook",
                )
            }

            val (existingIndex, outlineText) = withContext(Dispatchers.IO) {
                val idx = if (downloadedOnly) {
                    contentSource.readDownloadedText("bank/bank_index.json").orEmpty()
                } else {
                    runCatching { contentSource.readText("bank/bank_index.json") }.getOrDefault("")
                }
                val outline = runCatching { contentSource.readText("topic_outline.md") }.getOrDefault("")
                idx to outline
            }

            return withContext(Dispatchers.Default) {
                val outline = Taxonomy.parseOutline(outlineText)
                val inputs = tempFiles.map { (name, file) ->
                    name to { FileInputStream(file) as java.io.InputStream }
                }
                LocalContentImport.stageAndCommitWorkbooks(
                    contentDir = contentSource.contentDir,
                    workbooks = inputs,
                    existingBankIndexJson = existingIndex,
                    outline = outline,
                    onProgress = onProgress,
                )
            }
        } finally {
            withContext(Dispatchers.IO) {
                for ((_, f) in tempFiles) {
                    runCatching { if (f.exists()) f.delete() }
                }
            }
        }
    }

    private fun resolveDisplayName(uri: Uri, fallback: String): String {
        runCatching {
            context.contentResolver.query(uri, arrayOf(OpenableColumns.DISPLAY_NAME), null, null, null)?.use { c ->
                val idx = c.getColumnIndex(OpenableColumns.DISPLAY_NAME)
                if (idx >= 0 && c.moveToFirst()) {
                    val name = c.getString(idx)
                    if (!name.isNullOrBlank()) return name
                }
            }
        }
        val lastSeg = uri.lastPathSegment?.substringAfterLast('/')?.substringAfterLast(':')
        return if (!lastSeg.isNullOrBlank()) lastSeg else fallback
    }
}
