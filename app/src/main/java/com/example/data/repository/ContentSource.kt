package com.example.data.repository

import android.content.Context
import com.example.domain.ContentUpdateEngine
import java.io.File
import java.io.FileInputStream
import java.io.InputStream

/**
 * Single point of truth for "downloaded OTA content first, bundled APK asset fallback" (Phase 8).
 * All loaders (`AssetBankLoader`, `AssetDrillLoader`, `loadNoteBody`, `loadTopicOutline`) read
 * through this helper so downloaded updates apply transparently across the whole app.
 */
class ContentSource(private val context: Context) {

    val contentDir: File
        get() = File(context.filesDir, CONTENT_DIR_NAME)

    fun openStream(relativePath: String): InputStream {
        val downloaded = ContentUpdateEngine.resolveDownloadedFile(contentDir, relativePath)
        return if (downloaded != null) {
            FileInputStream(downloaded)
        } else {
            context.assets.open(relativePath)
        }
    }

    fun openDownloadedStream(relativePath: String): InputStream? {
        val downloaded = ContentUpdateEngine.resolveDownloadedFile(contentDir, relativePath)
        return downloaded?.let { FileInputStream(it) }
    }

    fun readText(relativePath: String): String =
        openStream(relativePath).bufferedReader(Charsets.UTF_8).use { it.readText() }

    fun readDownloadedText(relativePath: String): String? =
        openDownloadedStream(relativePath)?.bufferedReader(Charsets.UTF_8)?.use { it.readText() }

    fun hasDownloadedContent(): Boolean {
        val dir = contentDir
        return dir.isDirectory && (dir.listFiles()?.isNotEmpty() == true)
    }

    companion object {
        const val CONTENT_DIR_NAME = "content"
    }
}
