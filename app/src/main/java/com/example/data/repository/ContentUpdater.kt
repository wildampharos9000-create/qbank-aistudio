package com.example.data.repository

import android.content.Context
import com.example.data.remote.GitHubSyncClient
import com.example.domain.ContentUpdateEngine
import com.example.domain.QBankRepoSyncEngine
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.async
import kotlinx.coroutines.awaitAll
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.sync.Semaphore
import kotlinx.coroutines.sync.withPermit
import kotlinx.coroutines.withContext
import org.json.JSONObject
import java.io.File
import java.util.concurrent.atomic.AtomicInteger

sealed interface ContentUpdateResult {
    data object UpToDate : ContentUpdateResult
    data class Updated(
        val downloadedCount: Int,
        val detailMessage: String = "",
    ) : ContentUpdateResult
    data class Failed(val message: String) : ContentUpdateResult
}

/**
 * Read-only GitHub content puller.
 *
 * Supports BOTH:
 * 1. Direct pull from the live `qbank` repository layout (`TOPIC OUTLINE.md`, `bank/`, `notes/`,
 *    `QBank App/study/`, `QBank App/drillbank/`), building indexes, board groups, drill packs,
 *    and a figure path index on-device so reorganized folders keep working automatically.
 * 2. Pre-built Android assets layout (`app/src/main/assets/` in `qbank-aistudio`).
 *
 * Writes every downloaded file to `<path>.part` first, swaps atomically only after all files
 * succeed, and never touches Room study progress or pushes anything to GitHub.
 */
class ContentUpdater(
    private val context: Context,
    private val syncClient: GitHubSyncClient,
) {
    private val contentDir: File
        get() = File(context.filesDir, ContentSource.CONTENT_DIR_NAME)

    private val shaFile: File
        get() = File(contentDir, SHAS_FILE_NAME)

    private val layoutFile: File
        get() = File(contentDir, LAYOUT_FILE_NAME)

    suspend fun checkAndDownload(
        owner: String,
        repo: String,
        branch: String,
        token: String,
        onProgress: (String) -> Unit = {},
    ): ContentUpdateResult = withContext(Dispatchers.IO) {
        val cleanOwner = owner.trim()
        val cleanRepo = repo.trim()
        val cleanBranch = branch.trim().ifEmpty { ContentUpdateEngine.DEFAULT_CONTENT_BRANCH }
        if (!ContentUpdateEngine.hasConfiguredSource(cleanOwner, cleanRepo)) {
            return@withContext ContentUpdateResult.Failed("Enter a GitHub owner and repository first.")
        }

        onProgress("Checking $cleanOwner/$cleanRepo ($cleanBranch)…")
        val rootFetch = syncClient.fetchGitTreeNode(
            owner = cleanOwner,
            repo = cleanRepo,
            treeRef = cleanBranch,
            token = token,
            recursive = false,
        )
        if (rootFetch.isFailure) {
            return@withContext ContentUpdateResult.Failed(
                rootFetch.exceptionOrNull()?.message ?: "Could not reach GitHub. Try again.",
            )
        }

        val rootEntries = rootFetch.getOrThrow().entries
        val layout = QBankRepoSyncEngine.detectLayout(rootEntries)
        if (layout == QBankRepoSyncEngine.RepoLayout.UNKNOWN) {
            return@withContext ContentUpdateResult.Failed(
                "No QBank content folders (bank/, notes/, or app/src/main/assets/) found in $cleanOwner/$cleanRepo ($cleanBranch).",
            )
        }

        val scanResult = when (layout) {
            QBankRepoSyncEngine.RepoLayout.NATIVE_QBANK ->
                scanNativeQBankTrees(cleanOwner, cleanRepo, rootEntries, token, onProgress)
            QBankRepoSyncEngine.RepoLayout.APP_ASSETS ->
                scanAppAssetsTree(cleanOwner, cleanRepo, rootEntries, token, onProgress)
            QBankRepoSyncEngine.RepoLayout.UNKNOWN ->
                Result.failure(IllegalStateException("Unknown repository layout."))
        }
        if (scanResult.isFailure) {
            return@withContext ContentUpdateResult.Failed(
                scanResult.exceptionOrNull()?.message ?: "Failed to scan repository folders.",
            )
        }

        val allEntries = scanResult.getOrThrow()
        val mappedAssets = when (layout) {
            QBankRepoSyncEngine.RepoLayout.NATIVE_QBANK -> QBankRepoSyncEngine.mapNativeQBankEntries(allEntries)
            QBankRepoSyncEngine.RepoLayout.APP_ASSETS -> QBankRepoSyncEngine.mapAppAssetsEntries(allEntries)
            QBankRepoSyncEngine.RepoLayout.UNKNOWN -> emptyList()
        }
        if (mappedAssets.isEmpty()) {
            return@withContext ContentUpdateResult.Failed(
                "No cards, notes, or drills were found in $cleanOwner/$cleanRepo ($cleanBranch).",
            )
        }

        val remoteShas = LinkedHashMap<String, String>(mappedAssets.size)
        val remotePathByLocal = LinkedHashMap<String, String>(mappedAssets.size)
        for (asset in mappedAssets) {
            remoteShas[asset.localRelPath] = asset.sha
            remotePathByLocal[asset.localRelPath] = asset.remotePath
        }

        val rootDir = contentDir
        val previousLayout = readSavedLayout()
        val layoutChanged = previousLayout != null && previousLayout != layout.name
        val localShas = if (layoutChanged) emptyMap() else readLocalShas()
        val toDownload = ContentUpdateEngine.filesToDownload(remoteShas, localShas)
        val removed = ContentUpdateEngine.removedFiles(remoteShas, localShas)

        // Always refresh the lightweight figure path index for native qbank repos so diagrams
        // resolve even after folders are reorganized — preferring pre-compressed `.webp`
        // attachments from `app/manifest.json` when present.
        if (layout == QBankRepoSyncEngine.RepoLayout.NATIVE_QBANK) {
            val notesFigures = QBankRepoSyncEngine.extractFiguresIndex(allEntries)
            val manifestFigures = fetchManifestWebpFigures(cleanOwner, cleanRepo, cleanBranch, token)
            val figuresIndex = QBankRepoSyncEngine.mergeFiguresIndexes(manifestFigures, notesFigures)
            if (figuresIndex.isNotEmpty()) {
                if (!rootDir.exists()) rootDir.mkdirs()
                writeTextAtomically(
                    File(rootDir, QBankRepoSyncEngine.FIGURES_INDEX_REL_PATH),
                    QBankRepoSyncEngine.encodeFiguresIndexJson(figuresIndex),
                )
            }
        }

        val schemaOutdated = layout == QBankRepoSyncEngine.RepoLayout.NATIVE_QBANK &&
            QBankRepoSyncEngine.readIndexSchemaVersion(rootDir) < QBankRepoSyncEngine.INDEX_SCHEMA_VERSION

        val needsIndexRebuild = layout == QBankRepoSyncEngine.RepoLayout.NATIVE_QBANK && (
            toDownload.isNotEmpty() ||
                removed.isNotEmpty() ||
                layoutChanged ||
                schemaOutdated ||
                !File(rootDir, "bank/bank_index.json").isFile ||
                !File(rootDir, "notes/notes_index.json").isFile
            )

        if (toDownload.isEmpty() && removed.isEmpty() && !needsIndexRebuild) {
            return@withContext ContentUpdateResult.UpToDate
        }

        if (!rootDir.exists()) rootDir.mkdirs()

        val stagedParts = java.util.Collections.synchronizedList(mutableListOf<Pair<File, File>>())
        try {
            if (toDownload.isNotEmpty()) {
                val completed = AtomicInteger(0)
                val total = toDownload.size
                val sem = Semaphore(DOWNLOAD_CONCURRENCY)
                onProgress("Downloading 0 / $total files…")

                val downloadFailure = coroutineScope {
                    val jobs = toDownload.map { relPath ->
                        async(Dispatchers.IO) {
                            sem.withPermit {
                                val repoPath = remotePathByLocal[relPath]
                                    ?: (ContentUpdateEngine.ASSETS_PREFIX + relPath)
                                val bytesResult = syncClient.downloadRawFile(
                                    owner = cleanOwner,
                                    repo = cleanRepo,
                                    branch = cleanBranch,
                                    path = repoPath,
                                    token = token,
                                )
                                if (bytesResult.isFailure) {
                                    return@withPermit bytesResult.exceptionOrNull()?.message
                                        ?: "Download failed on $relPath."
                                }
                                val bytes = bytesResult.getOrThrow()
                                val target = File(rootDir, relPath)
                                target.parentFile?.mkdirs()
                                val part = File(target.parentFile, "${target.name}.part")
                                part.writeBytes(bytes)
                                stagedParts.add(part to target)
                                val done = completed.incrementAndGet()
                                if (done == total || done % 3 == 0 || total <= 15) {
                                    onProgress("Downloading $done / $total files…")
                                }
                                null
                            }
                        }
                    }
                    jobs.awaitAll().firstOrNull { it != null }
                }

                if (downloadFailure != null) {
                    cleanupParts(stagedParts)
                    return@withContext ContentUpdateResult.Failed(downloadFailure)
                }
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
            if (removed.isNotEmpty()) {
                pruneEmptySubdirs(rootDir)
            }

            var detailMessage = ""
            if (needsIndexRebuild) {
                onProgress("Organizing cards, notes & drills…")
                val summary = withContext(Dispatchers.Default) {
                    QBankRepoSyncEngine.rebuildAllNativeIndexes(
                        contentDir = rootDir,
                        changedRelPaths = toDownload.toSet(),
                        forceRegroupAll = layoutChanged || removed.any { it.startsWith("bank/") },
                    )
                }
                detailMessage = buildSummaryDetail(summary, toDownload.size)
            }

            writeLocalShas(remoteShas)
            writeSavedLayout(layout.name)
            ContentUpdateResult.Updated(
                downloadedCount = toDownload.size,
                detailMessage = detailMessage,
            )
        } catch (e: Exception) {
            cleanupParts(stagedParts)
            ContentUpdateResult.Failed(
                e.message?.takeIf { it.isNotBlank() } ?: "Update failed, try again.",
            )
        }
    }

    private suspend fun scanNativeQBankTrees(
        owner: String,
        repo: String,
        rootEntries: List<ContentUpdateEngine.RemoteTreeEntry>,
        token: String,
        onProgress: (String) -> Unit,
    ): Result<List<ContentUpdateEngine.RemoteTreeEntry>> = runCatching {
        val collected = ArrayList<ContentUpdateEngine.RemoteTreeEntry>()

        // Include root outline file(s)
        for (e in rootEntries) {
            if (e.type == "blob" &&
                (e.path.equals("TOPIC OUTLINE.md", ignoreCase = true) ||
                    e.path.equals("topic_outline.md", ignoreCase = true))
            ) {
                collected.add(e)
            }
        }

        fun findTree(list: List<ContentUpdateEngine.RemoteTreeEntry>, name: String) =
            list.firstOrNull { it.type == "tree" && it.path.equals(name, ignoreCase = true) }

        findTree(rootEntries, "bank")?.let { node ->
            onProgress("Scanning bank/…")
            collected.addAll(
                syncClient.fetchFullSubtree(owner, repo, node.sha, node.path, token).getOrThrow(),
            )
        }

        findTree(rootEntries, "notes")?.let { node ->
            onProgress("Scanning notes/…")
            collected.addAll(
                syncClient.fetchFullSubtree(owner, repo, node.sha, node.path, token).getOrThrow(),
            )
        }

        findTree(rootEntries, "drills")?.let { node ->
            onProgress("Scanning drills/…")
            collected.addAll(
                syncClient.fetchFullSubtree(owner, repo, node.sha, node.path, token).getOrThrow(),
            )
        }

        // Only walk study/ and drillbank/ inside QBank App — skip app/www/, android/, tmp/, etc.
        findTree(rootEntries, "QBank App")?.let { appNode ->
            onProgress("Scanning drills in QBank App/…")
            val appChildren = syncClient.fetchGitTreeNode(
                owner = owner,
                repo = repo,
                treeRef = appNode.sha,
                token = token,
                recursive = false,
            ).getOrThrow().entries

            findTree(appChildren, "study")?.let { studyNode ->
                collected.addAll(
                    syncClient.fetchFullSubtree(
                        owner,
                        repo,
                        studyNode.sha,
                        "${appNode.path}/${studyNode.path}",
                        token,
                    ).getOrThrow(),
                )
            }
            findTree(appChildren, "drillbank")?.let { bankNode ->
                collected.addAll(
                    syncClient.fetchFullSubtree(
                        owner,
                        repo,
                        bankNode.sha,
                        "${appNode.path}/${bankNode.path}",
                        token,
                    ).getOrThrow(),
                )
            }
            findTree(appChildren, "topic-web")?.let { twNode ->
                collected.addAll(
                    syncClient.fetchFullSubtree(
                        owner,
                        repo,
                        twNode.sha,
                        "${appNode.path}/${twNode.path}",
                        token,
                    ).getOrThrow(),
                )
            }
            findTree(appChildren, "wiki")?.let { wikiNode ->
                onProgress("Scanning Subject Wiki articles…")
                val wikiChildren = syncClient.fetchGitTreeNode(
                    owner = owner,
                    repo = repo,
                    treeRef = wikiNode.sha,
                    token = token,
                    recursive = false,
                ).getOrNull()?.entries.orEmpty()
                findTree(wikiChildren, "_articles")?.let { artNode ->
                    collected.addAll(
                        syncClient.fetchFullSubtree(
                            owner,
                            repo,
                            artNode.sha,
                            "${appNode.path}/${wikiNode.path}/${artNode.path}",
                            token,
                        ).getOrThrow(),
                    )
                }
            }
        }

        // Also support top-level study/, drillbank/, topic-web/, or wiki/ if ever reorganized out of QBank App/
        findTree(rootEntries, "study")?.let { node ->
            collected.addAll(syncClient.fetchFullSubtree(owner, repo, node.sha, node.path, token).getOrThrow())
        }
        findTree(rootEntries, "drillbank")?.let { node ->
            collected.addAll(syncClient.fetchFullSubtree(owner, repo, node.sha, node.path, token).getOrThrow())
        }
        findTree(rootEntries, "topic-web")?.let { node ->
            collected.addAll(syncClient.fetchFullSubtree(owner, repo, node.sha, node.path, token).getOrThrow())
        }
        findTree(rootEntries, "wiki")?.let { wikiNode ->
            val wikiChildren = syncClient.fetchGitTreeNode(
                owner = owner,
                repo = repo,
                treeRef = wikiNode.sha,
                token = token,
                recursive = false,
            ).getOrNull()?.entries.orEmpty()
            findTree(wikiChildren, "_articles")?.let { artNode ->
                collected.addAll(
                    syncClient.fetchFullSubtree(
                        owner,
                        repo,
                        artNode.sha,
                        "${wikiNode.path}/${artNode.path}",
                        token,
                    ).getOrThrow(),
                )
            }
        }

        collected
    }

    private suspend fun fetchManifestWebpFigures(
        owner: String,
        repo: String,
        branch: String,
        token: String,
    ): Map<String, List<String>> = runCatching {
        val bytes = syncClient.downloadRawFile(
            owner = owner,
            repo = repo,
            branch = branch,
            path = "app/manifest.json",
            token = token,
        ).getOrNull() ?: return@runCatching emptyMap()
        QBankRepoSyncEngine.parseManifestWebpAttachments(bytes.toString(Charsets.UTF_8))
    }.getOrDefault(emptyMap())

    private suspend fun scanAppAssetsTree(
        owner: String,
        repo: String,
        rootEntries: List<ContentUpdateEngine.RemoteTreeEntry>,
        token: String,
        onProgress: (String) -> Unit,
    ): Result<List<ContentUpdateEngine.RemoteTreeEntry>> = runCatching {
        onProgress("Scanning app/src/main/assets/…")
        var currentEntries = rootEntries
        val hops = listOf("app", "src", "main", "assets")
        var assetsNode: ContentUpdateEngine.RemoteTreeEntry? = null
        for ((idx, hop) in hops.withIndex()) {
            val found = currentEntries.firstOrNull { it.type == "tree" && it.path == hop }
                ?: return@runCatching emptyList()
            if (idx == hops.lastIndex) {
                assetsNode = found
            } else {
                currentEntries = syncClient.fetchGitTreeNode(
                    owner = owner,
                    repo = repo,
                    treeRef = found.sha,
                    token = token,
                    recursive = false,
                ).getOrThrow().entries
            }
        }
        val target = assetsNode ?: return@runCatching emptyList()
        syncClient.fetchFullSubtree(
            owner = owner,
            repo = repo,
            treeSha = target.sha,
            pathPrefix = ContentUpdateEngine.ASSETS_PREFIX.trimEnd('/'),
            token = token,
        ).getOrThrow()
    }

    private fun buildSummaryDetail(summary: QBankRepoSyncEngine.SyncSummary, downloadedCount: Int): String {
        val parts = ArrayList<String>(3)
        if (summary.totalCards > 0) parts.add("${summary.totalCards} cards")
        if (summary.totalNotes > 0) parts.add("${summary.totalNotes} notes")
        if (summary.totalDrillPacks > 0) parts.add("${summary.totalDrillPacks} drill packs")
        val totals = parts.joinToString(" · ")
        return if (totals.isNotEmpty()) {
            "Synced $downloadedCount file${if (downloadedCount == 1) "" else "s"} ($totals)"
        } else {
            "Downloaded $downloadedCount updated file${if (downloadedCount == 1) "" else "s"}"
        }
    }

    /**
     * Deletes `filesDir/content/` so the app returns to a completely empty slate.
     * Never touches Room database or user progress/edits.
     */
    suspend fun clearDownloadedContent(): Boolean = withContext(Dispatchers.IO) {
        val dir = contentDir
        if (!dir.exists()) return@withContext true
        dir.deleteRecursively()
    }

    private fun cleanupParts(parts: List<Pair<File, File>>) {
        synchronized(parts) {
            for ((part, _) in parts) {
                runCatching { if (part.exists()) part.delete() }
            }
        }
    }

    private fun pruneEmptySubdirs(rootDir: File) {
        rootDir.walkBottomUp().forEach { dir ->
            if (dir != rootDir && dir.isDirectory && dir.listFiles().isNullOrEmpty()) {
                runCatching { dir.delete() }
            }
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
        writeTextAtomically(shaFile, obj.toString())
    }

    private fun readSavedLayout(): String? =
        layoutFile.takeIf { it.isFile }?.runCatching { readText(Charsets.UTF_8).trim() }?.getOrNull()

    private fun writeSavedLayout(layoutName: String) {
        writeTextAtomically(layoutFile, layoutName)
    }

    private fun writeTextAtomically(target: File, text: String) {
        target.parentFile?.mkdirs()
        val part = File(target.parentFile, "${target.name}.part")
        part.writeText(text, Charsets.UTF_8)
        if (target.exists()) target.delete()
        if (!part.renameTo(target)) {
            part.copyTo(target, overwrite = true)
            part.delete()
        }
    }

    companion object {
        private const val SHAS_FILE_NAME = ".shas.json"
        private const val LAYOUT_FILE_NAME = ".repo_layout"
        private const val DOWNLOAD_CONCURRENCY = 4
    }
}
