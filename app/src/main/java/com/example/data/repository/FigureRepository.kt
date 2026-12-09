package com.example.data.repository

import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import com.example.data.remote.GitHubSyncClient
import com.example.domain.FigureHelper
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.File

sealed interface FigureLoadResult {
    data class Loaded(val bitmap: Bitmap, val cachedFile: File) : FigureLoadResult
    data object NeedsToken : FigureLoadResult
    data object Unavailable : FigureLoadResult
}

/**
 * On-demand figure loader & disk cache for Phase 9.
 * Fetches images from the main `qbank` GitHub repository (`notes/<folder>/Images/<file>`,
 * falling back to `notes/<folder>/<file>`), caches them under `cacheDir/figures/<sha1>`,
 * and decodes them with `BitmapFactory` down-sampled to the target display width.
 */
class FigureRepository(
    private val context: Context,
    private val syncClient: GitHubSyncClient,
) {
    private val cacheDir: File
        get() = File(context.cacheDir, FIGURES_DIR_NAME)

    suspend fun loadFigure(
        folder: String,
        file: String,
        owner: String,
        repo: String,
        token: String,
        reqWidthPx: Int,
    ): FigureLoadResult = withContext(Dispatchers.IO) {
        val candidates = FigureHelper.candidateRepoPaths(folder, file)
        if (candidates.isEmpty()) return@withContext FigureLoadResult.Unavailable

        // 1. Check disk cache across candidate paths first (works offline / airplane mode).
        for (repoPath in candidates) {
            val cached = cacheFileFor(repoPath)
            if (cached.isFile && cached.length() > 0L) {
                val bmp = decodeDownsampled(cached, reqWidthPx)
                if (bmp != null) {
                    return@withContext FigureLoadResult.Loaded(bmp, cached)
                }
            }
        }

        // 2. If not cached and no GitHub token is configured, prompt user gently.
        if (token.isBlank()) {
            return@withContext FigureLoadResult.NeedsToken
        }

        // 3. Fetch on demand from GitHub (defaulting to main qbank repo).
        val cleanOwner = owner.trim().ifEmpty { FigureHelper.DEFAULT_FIGURES_OWNER }
        val cleanRepo = repo.trim().ifEmpty { FigureHelper.DEFAULT_FIGURES_REPO }
        if (!cacheDir.exists()) cacheDir.mkdirs()

        for (repoPath in candidates) {
            val result = syncClient.downloadRawFile(
                owner = cleanOwner,
                repo = cleanRepo,
                branch = "main",
                path = repoPath,
                token = token,
            )
            val bytes = result.getOrNull() ?: continue
            if (bytes.isEmpty()) continue

            val target = cacheFileFor(repoPath)
            val part = File(cacheDir, "${target.name}.part")
            runCatching {
                part.writeBytes(bytes)
                if (target.exists()) target.delete()
                if (!part.renameTo(target)) {
                    part.copyTo(target, overwrite = true)
                    part.delete()
                }
            }
            val bmp = decodeDownsampled(target, reqWidthPx)
            if (bmp != null) {
                return@withContext FigureLoadResult.Loaded(bmp, target)
            }
        }

        FigureLoadResult.Unavailable
    }

    suspend fun decodeFullForZoom(file: File, maxWidthPx: Int): Bitmap? = withContext(Dispatchers.IO) {
        if (!file.isFile) return@withContext null
        decodeDownsampled(file, maxWidthPx)
    }

    suspend fun clearCache(): Boolean = withContext(Dispatchers.IO) {
        val dir = cacheDir
        if (!dir.exists()) return@withContext true
        dir.deleteRecursively()
    }

    private fun cacheFileFor(repoPath: String): File =
        File(cacheDir, FigureHelper.cacheKeySha1(repoPath))

    private fun decodeDownsampled(file: File, reqWidthPx: Int): Bitmap? {
        return try {
            val bounds = BitmapFactory.Options().apply { inJustDecodeBounds = true }
            BitmapFactory.decodeFile(file.absolutePath, bounds)
            if (bounds.outWidth <= 0 || bounds.outHeight <= 0) return null
            val sampleSize = FigureHelper.calculateInSampleSize(
                srcWidth = bounds.outWidth,
                srcHeight = bounds.outHeight,
                reqWidthPx = reqWidthPx.coerceAtLeast(360),
            )
            val opts = BitmapFactory.Options().apply {
                inSampleSize = sampleSize
                inPreferredConfig = Bitmap.Config.ARGB_8888
            }
            BitmapFactory.decodeFile(file.absolutePath, opts)
        } catch (_: Throwable) {
            null
        }
    }

    companion object {
        private const val FIGURES_DIR_NAME = "figures"
    }
}
