package com.example.domain

import java.io.File
import java.net.URLEncoder

/**
 * Pure-Kotlin logic for Phase 8 OTA content updates from GitHub (`app/src/main/assets/`).
 * Separated from Android/network classes so every filtering, diffing, and path-choice rule
 * is covered by fast JVM unit tests.
 */
object ContentUpdateEngine {
    const val DEFAULT_CONTENT_OWNER = "wildampharos9000-create"
    const val DEFAULT_CONTENT_REPO = "qbank"
    const val DEFAULT_CONTENT_BRANCH = "main"
    const val ASSETS_PREFIX = "app/src/main/assets/"
    const val AUTO_CHECK_INTERVAL_MS = 24L * 60L * 60L * 1000L

    fun hasConfiguredSource(owner: String, repo: String): Boolean =
        owner.trim().isNotEmpty() && repo.trim().isNotEmpty()

    private val IMAGE_EXTENSIONS = setOf("png", "jpg", "jpeg", "webp", "gif", "svg", "bmp")

    data class RemoteTreeEntry(
        val path: String,
        val type: String,
        val sha: String,
    )

    /**
     * Keeps only blobs under `app/src/main/assets/` in `bank/`, `notes/`, `drills/`,
     * or `topic_outline.md`, skipping images (Phase 9) and unsafe paths.
     * Returns map of relative asset path (e.g. `bank/Calculus 1.json`) -> git blob SHA.
     */
    fun filterAllowedAssets(entries: List<RemoteTreeEntry>): Map<String, String> {
        val out = LinkedHashMap<String, String>()
        for (entry in entries) {
            if (entry.type != "blob") continue
            if (entry.sha.isBlank()) continue
            if (!entry.path.startsWith(ASSETS_PREFIX)) continue
            val rel = entry.path.removePrefix(ASSETS_PREFIX)
            if (!isAllowedRelativePath(rel)) continue
            out[rel] = entry.sha
        }
        return out
    }

    fun isAllowedRelativePath(rel: String): Boolean {
        if (rel.isBlank() || rel.startsWith("/") || rel.contains("..")) return false
        val inAllowedRoot = rel == "topic_outline.md" ||
            rel.startsWith("bank/") ||
            rel.startsWith("notes/") ||
            rel.startsWith("drills/")
        if (!inAllowedRoot) return false
        val ext = rel.substringAfterLast('.', "").lowercase()
        if (ext in IMAGE_EXTENSIONS) return false
        return true
    }

    /**
     * Returns the sorted list of relative asset paths whose remote SHA differs from
     * the saved local SHA map (or is not yet downloaded).
     */
    fun filesToDownload(
        remoteShas: Map<String, String>,
        localShas: Map<String, String>,
    ): List<String> = remoteShas.entries
        .filter { (path, sha) -> localShas[path] != sha }
        .map { it.key }
        .sorted()

    /**
     * Returns relative paths that existed locally in a previous update but were removed upstream.
     */
    fun removedFiles(
        remoteShas: Map<String, String>,
        localShas: Map<String, String>,
    ): List<String> = localShas.keys
        .filter { it !in remoteShas }
        .sorted()

    /**
     * Resolves a downloaded content file under [contentDir] if it exists and stays inside
     * [contentDir]. Returns `null` when absent so callers fall back to the bundled APK asset.
     */
    fun resolveDownloadedFile(contentDir: File, relativePath: String): File? {
        if (relativePath.isBlank() || relativePath.startsWith("/") || relativePath.contains("..")) {
            return null
        }
        val base = contentDir.canonicalFile
        val target = File(base, relativePath).canonicalFile
        val basePath = base.path.trimEnd(File.separatorChar) + File.separatorChar
        if (!target.path.startsWith(basePath)) return null
        return if (target.isFile) target else null
    }

    /**
     * Percent-encodes each path segment separately so `/` separators are preserved
     * while spaces, parentheses, brackets, and non-ASCII characters are valid in GitHub URLs.
     */
    fun encodePathSegments(path: String): String =
        path.split("/")
            .filter { it.isNotEmpty() }
            .joinToString("/") { segment ->
                URLEncoder.encode(segment, "UTF-8")
                    .replace("+", "%20")
                    .replace("%21", "!")
                    .replace("%27", "'")
                    .replace("%28", "(")
                    .replace("%29", ")")
                    .replace("%7E", "~")
            }

    fun shouldAutoCheck(
        lastCheckAt: Long,
        nowMs: Long,
        minIntervalMs: Long = AUTO_CHECK_INTERVAL_MS,
    ): Boolean = lastCheckAt <= 0L || (nowMs - lastCheckAt) >= minIntervalMs
}
