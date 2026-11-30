package com.example.data.repository

import android.content.Context
import com.example.data.remote.GitHubSyncClient
import com.example.domain.ContentUpdateEngine
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.json.JSONObject
import java.io.File

sealed interface ContentUpdateResult {
    data object UpToDate : ContentUpdateResult
    data class Updated(val downloadedCount: Int) : ContentUpdateResult
    data class Failed(val message: String) : ContentUpdateResult
}

/**
 * Downloads updated bank JSON, reading packs, drills, and topic_outline.md from GitHub
 * (`app/src/main/assets/` on the configured content repository/branch) into `filesDir/content/`.
 *
 * Writes every downloaded file to `<path>.part` first, then renames atomically, and only
 * updates `.shas.json` after all changed files succeed so a halfway failure never corrupts
 * active content. Study progress in Room is never touched.
 */
class ContentUpdater(
    private val context: Context,
    private val syncClient: GitHubSyncClient,
) {
    private val contentDir: File
        get() = File(context.filesDir, ContentSource.CONTENT_DIR_NAME)

    private val shaFile: File
        get() = File(contentDir, SHAS_FILE_NAME)

    suspend fun checkAndDownload(
        owner: String,
        repo: String,
        branch: String,
        token: String,
    ): ContentUpdateResult = withContext(Dispatchers.IO) {
        val cleanOwner = owner.trim().ifEmpty { ContentUpdateEngine.DEFAULT_CONTENT_OWNER }
        val cleanRepo = repo.trim().ifEmpty { ContentUpdateEngine.DEFAULT_CONTENT_REPO }
        val cleanBranch = branch.trim().ifEmpty { ContentUpdateEngine.DEFAULT_CONTENT_BRANCH }

        val treeResult = syncClient.fetchGitTree(
            owner = cleanOwner,
            repo = cleanRepo,
            branch = cleanBranch,
            token = token,
        )
        if (treeResult.isFailure) {
            return@withContext ContentUpdateResult.Failed("Update failed, try again")
        }

        val remoteShas = ContentUpdateEngine.filterAllowedAssets(treeResult.getOrThrow())
        if (remoteShas.isEmpty()) {
            return@withContext ContentUpdateResult.UpToDate
        }

        val localShas = readLocalShas()
        val toDownload = ContentUpdateEngine.filesToDownload(remoteShas, localShas)
        val removed = ContentUpdateEngine.removedFiles(remoteShas, localShas)
        if (toDownload.isEmpty() && removed.isEmpty()) {
            return@withContext ContentUpdateResult.UpToDate
        }

        val rootDir = contentDir
        if (!rootDir.exists()) rootDir.mkdirs()

        val stagedParts = mutableListOf<Pair<File, File>>()
        try {
            for (relPath in toDownload) {
                val repoPath = ContentUpdateEngine.ASSETS_PREFIX + relPath
                val bytesResult = syncClient.downloadRawFile(
                    owner = cleanOwner,
                    repo = cleanRepo,
                    branch = cleanBranch,
                    path = repoPath,
                    token = token,
                )
                val bytes = bytesResult.getOrElse {
                    cleanupParts(stagedParts)
                    return@withContext ContentUpdateResult.Failed("Update failed, try again")
                }

                val target = File(rootDir, relPath)
                target.parentFile?.mkdirs()
                val part = File(target.parentFile, "${target.name}.part")
                part.writeBytes(bytes)
                stagedParts.add(part to target)
            }

            // All downloads succeeded — atomically move .part files into place.
            for ((part, target) in stagedParts) {
                if (target.exists()) target.delete()
                if (!part.renameTo(target)) {
                    part.copyTo(target, overwrite = true)
                    part.delete()
                }
            }

            // Delete files removed upstream (only inside filesDir/content).
            for (relRemoved in removed) {
                val oldFile = ContentUpdateEngine.resolveDownloadedFile(rootDir, relRemoved)
                oldFile?.delete()
            }

            writeLocalShas(remoteShas)
            ContentUpdateResult.Updated(downloadedCount = toDownload.size)
        } catch (_: Exception) {
            cleanupParts(stagedParts)
            ContentUpdateResult.Failed("Update failed, try again")
        }
    }

    /**
     * Deletes `filesDir/content/` so the app returns to the APK's built-in content.
     * Never touches Room database or user progress/edits.
     */
    suspend fun resetToBuiltIn(): Boolean = withContext(Dispatchers.IO) {
        val dir = contentDir
        if (!dir.exists()) return@withContext true
        dir.deleteRecursively()
    }

    private fun cleanupParts(parts: List<Pair<File, File>>) {
        for ((part, _) in parts) {
            runCatching { if (part.exists()) part.delete() }
        }
    }

    private fun readLocalShas(): Map<String, String> {
        val f = shaFile
        if (!f.isFile) return emptyMap()
        return try {
            val obj = JSONObject(f.readText(Charsets.UTF_8))
            val out = LinkedHashMap<String, String>()
            val keys = obj.keys()
            while (keys.hasNext()) {
                val k = keys.next()
                out[k] = obj.optString(k, "")
            }
            out
        } catch (_: Exception) {
            emptyMap()
        }
    }

    private fun writeLocalShas(shas: Map<String, String>) {
        val obj = JSONObject()
        for ((k, v) in shas) obj.put(k, v)
        val target = shaFile
        target.parentFile?.mkdirs()
        val part = File(target.parentFile, "${target.name}.part")
        part.writeText(obj.toString(), Charsets.UTF_8)
        if (target.exists()) target.delete()
        if (!part.renameTo(target)) {
            part.copyTo(target, overwrite = true)
            part.delete()
        }
    }

    companion object {
        private const val SHAS_FILE_NAME = ".shas.json"
    }
}
