package com.example.data.repository

import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import com.example.data.remote.GitHubHttpException
import com.example.data.remote.GitHubSyncClient
import com.example.domain.ContentUpdateEngine
import com.example.domain.FigureHelper
import com.example.domain.QBankRepoSyncEngine
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.File

sealed interface FigureLoadResult {
    data class Loaded(val bitmap: Bitmap, val cachedFile: File) : FigureLoadResult
    data object NeedsToken : FigureLoadResult
    data object Unavailable : FigureLoadResult
}

/**
 * On-demand figure loader & disk cache.
 * Fetches images read-only from the configured GitHub repository (`notes/<folder>/Images/<file>`,
 * falling back to `notes/<folder>/<file>` and `figures_index.json` so reorganized folders still
 * resolve), caches them under `cacheDir/figures/<sha1>`, and decodes down-sampled bitmaps.
 */
class FigureRepository(
    private val context: Context,
    private val syncClient: GitHubSyncClient,
) {
    private val cacheDir: File
        get() = File(context.cacheDir, FIGURES_DIR_NAME)

    private val figuresIndexFile: File
        get() = File(
            File(context.filesDir, ContentSource.CONTENT_DIR_NAME),
            QBankRepoSyncEngine.FIGURES_INDEX_REL_PATH,
        )

    suspend fun loadFigure(
        folder: String,
        file: String,
        owner: String,
        repo: String,
        branch: String = ContentUpdateEngine.DEFAULT_CONTENT_BRANCH,
        token: String,
        reqWidthPx: Int,
    ): FigureLoadResult = withContext(Dispatchers.IO) {
        val indexedPaths = readIndexedPaths(file, folder)
        val defaultPaths = FigureHelper.candidateRepoPaths(folder, file)
        val altPaths = FigureHelper.alternateExtensionRepoPaths(folder, file)
        val candidates = (indexedPaths + defaultPaths + altPaths).distinct()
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

        // 2. Fetch on demand from the configured GitHub repo (supports public repos without a token).
        val cleanOwner = owner.trim()
        val cleanRepo = repo.trim()
        val cleanBranch = branch.trim().ifEmpty { ContentUpdateEngine.DEFAULT_CONTENT_BRANCH }
        if (cleanOwner.isEmpty() || cleanRepo.isEmpty()) {
            return@withContext if (token.isBlank()) FigureLoadResult.NeedsToken else FigureLoadResult.Unavailable
        }
        if (!cacheDir.exists()) cacheDir.mkdirs()

        var sawAuthFailureWithoutToken = false
        for (repoPath in candidates) {
            val result = syncClient.downloadRawFile(
                owner = cleanOwner,
                repo = cleanRepo,
                branch = cleanBranch,
                path = repoPath,
                token = token,
            )
            if (result.isFailure) {
                val httpCode = (result.exceptionOrNull() as? GitHubHttpException)?.code
                if (token.isBlank() && (httpCode == 401 || httpCode == 403 || httpCode == 404)) {
                    sawAuthFailureWithoutToken = true
                }
                continue
            }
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

        if (sawAuthFailureWithoutToken) FigureLoadResult.NeedsToken else FigureLoadResult.Unavailable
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

    private fun readIndexedPaths(file: String, folder: String): List<String> {
        val idxFile = figuresIndexFile
        if (!idxFile.isFile) return emptyList()
        val raw = runCatching { idxFile.readText(Charsets.UTF_8) }.getOrNull() ?: return emptyList()
        return QBankRepoSyncEngine.lookupIndexedFigurePaths(raw, file, folder)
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
