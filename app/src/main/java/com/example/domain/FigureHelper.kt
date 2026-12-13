package com.example.domain

import java.security.MessageDigest

/**
 * Pure-Kotlin helpers for Phase 9 on-demand reading-pack figures:
 * - Markdown/Obsidian figure parsing (preserving filename and readable caption)
 * - GitHub repository path candidate generation & per-segment URL encoding
 * - Stable SHA-1 cache file keys
 * - Power-of-two BitmapFactory downsampling calculation
 */
object FigureHelper {
    const val DEFAULT_FIGURES_OWNER = ""
    const val DEFAULT_FIGURES_REPO = ""

    data class ParsedFigure(
        val file: String,
        val caption: String,
    )

    private val OBSIDIAN_EMBED_REGEX = Regex("!\\[\\[([^\\]|]+)(?:\\|([^\\]]+))?\\]\\]")
    private val MARKDOWN_IMAGE_REGEX = Regex("!\\[([^\\]]*)\\]\\(([^)]+)\\)")

    /**
     * Parses one or more figure embeds on a single markdown line (including side-by-side
     * Obsidian embeds like `![[fig1.png|320]] ![[fig2.png|320]]`).
     * Returns an empty list if the line is not a pure figure embed line.
     */
    fun parseFigureLine(trimmedLine: String): List<ParsedFigure> {
        if (trimmedLine.isBlank()) return emptyList()
        if (trimmedLine.startsWith("![[")) {
            val matches = OBSIDIAN_EMBED_REGEX.findAll(trimmedLine).toList()
            if (matches.isEmpty()) return emptyList()
            val remainder = OBSIDIAN_EMBED_REGEX.replace(trimmedLine, "").trim()
            if (remainder.isNotEmpty()) return emptyList()
            return matches.mapNotNull { m ->
                val rawFile = m.groupValues[1].trim()
                if (rawFile.isEmpty()) return@mapNotNull null
                val alias = m.groupValues.getOrNull(2)?.trim().orEmpty()
                val caption = alias.takeIf { it.isNotBlank() && !it.all(Char::isDigit) }
                    ?: humanizeFilename(rawFile)
                ParsedFigure(file = rawFile, caption = caption)
            }
        }
        val mdMatch = MARKDOWN_IMAGE_REGEX.matchEntire(trimmedLine)
        if (mdMatch != null) {
            val alt = mdMatch.groupValues[1].trim()
            val rawTarget = mdMatch.groupValues[2].trim().substringBefore(" ")
                .trim('<', '>')
            if (rawTarget.isEmpty()) return emptyList()
            val caption = alt.ifBlank { humanizeFilename(rawTarget) }
            return listOf(ParsedFigure(file = rawTarget, caption = caption))
        }
        return emptyList()
    }

    fun humanizeFilename(file: String): String {
        val base = file.substringAfterLast('/').substringBeforeLast('.')
        return base.replace(Regex("^[\\d.\\-]+"), "")
            .replace('-', ' ')
            .replace('_', ' ')
            .trim()
            .ifBlank { base }
    }

    /**
     * Builds the ordered list of GitHub repository paths to try for a figure inside [folder].
     * Tries `notes/<folder>/Images/<file>` first, then falls back to `notes/<folder>/<file>`.
     */
    fun candidateRepoPaths(folder: String, file: String): List<String> {
        val cleanFile = file.trim().trimStart('/')
        if (cleanFile.isEmpty()) return emptyList()
        val cleanFolder = folder.trim().trim('/')
        val prefix = if (cleanFolder.isNotEmpty()) "notes/$cleanFolder" else "notes"

        return if (cleanFile.contains("/")) {
            val direct = "$prefix/$cleanFile"
            val leaf = cleanFile.substringAfterLast('/')
            listOf(direct, "$prefix/Images/$leaf").distinct()
        } else {
            listOf("$prefix/Images/$cleanFile", "$prefix/$cleanFile")
        }
    }

    /**
     * Generates alternate extension candidate paths (e.g. `.webp` -> `.png`/`.jpg`) so retrofitted
     * MD1/PPE packs whose links say `.webp` while `Images/` holds `.png` still resolve cleanly.
     */
    fun alternateExtensionRepoPaths(folder: String, file: String): List<String> {
        val cleanFile = file.trim().trimStart('/')
        if (cleanFile.isEmpty()) return emptyList()
        val cleanFolder = folder.trim().trim('/')
        val prefix = if (cleanFolder.isNotEmpty()) "notes/$cleanFolder" else "notes"
        val leafName = cleanFile.substringAfterLast('/')
        val dot = leafName.lastIndexOf('.')
        if (dot <= 0) return emptyList()
        val stem = leafName.substring(0, dot)
        val ext = leafName.substring(dot + 1).lowercase()
        val altExts = when (ext) {
            "webp" -> listOf("png", "jpg", "jpeg")
            "png" -> listOf("webp", "jpg", "jpeg")
            "jpg", "jpeg" -> listOf("png", "webp")
            else -> emptyList()
        }
        return altExts.map { alt -> "$prefix/Images/$stem.$alt" }
    }

    fun encodeRepoPath(path: String): String = ContentUpdateEngine.encodePathSegments(path)

    fun cacheKeySha1(path: String): String {
        val digest = MessageDigest.getInstance("SHA-1").digest(path.toByteArray(Charsets.UTF_8))
        val sb = StringBuilder(digest.size * 2)
        for (b in digest) {
            sb.append(String.format("%02x", b.toInt() and 0xff))
        }
        return sb.toString()
    }

    /**
     * Computes a power-of-two `BitmapFactory.Options.inSampleSize` so the decoded image
     * width stays close to [reqWidthPx] without wasting memory on large diagrams.
     */
    fun calculateInSampleSize(srcWidth: Int, srcHeight: Int, reqWidthPx: Int): Int {
        if (srcWidth <= 0 || srcHeight <= 0 || reqWidthPx <= 0) return 1
        var inSampleSize = 1
        while (srcWidth / (inSampleSize * 2) >= reqWidthPx) {
            inSampleSize *= 2
        }
        return inSampleSize.coerceAtLeast(1)
    }
}
