package com.example.domain

import com.example.data.repository.AssetBankLoader
import org.json.JSONArray
import org.json.JSONObject
import java.io.File

/**
 * Pure-Kotlin repository sync, normalization, and safety engine so QBank Android can pull
 * directly (read-only) from the live `qbank` repository AND stay resilient when folders,
 * notes, cards, or drills are reorganized — while still supporting `app/src/main/assets/`
 * repositories (`qbank-aistudio`).
 */
object QBankRepoSyncEngine {

    enum class RepoLayout {
        NATIVE_QBANK,
        APP_ASSETS,
        UNKNOWN,
    }

    data class MappedAsset(
        val remotePath: String,
        val localRelPath: String,
        val sha: String,
    )

    data class SyncSummary(
        val cardSubjects: Int,
        val totalCards: Int,
        val totalNotes: Int,
        val totalDrillPacks: Int,
    )

    const val FIGURES_INDEX_REL_PATH = "figures_index.json"
    const val TOPIC_WEB_ORDER_REL_PATH = "topic_web/order.json"
    const val TOPIC_WEB_RENAMES_REL_PATH = "topic_web/renames.json"
    const val WIKI_MAPS_REL_DIR = "wiki_maps"
    private const val RAW_STUDY_PREFIX = "drills/_raw/study/"
    private const val RAW_DRILLBANK_PREFIX = "drills/_raw/drillbank/"
    private const val REVIEWERS_NOTES_PREFIX = "notes/Reviewers/"
    private const val WIKI_NOTES_PREFIX = "notes/Wiki/"
    private const val WIKI_MAPS_PREFIX = "wiki_maps/"

    private val IMAGE_EXTENSIONS = setOf("png", "jpg", "jpeg", "webp", "gif", "svg", "bmp")
    private val PACK_TYPES = setOf("reading-pack", "pack")
    private val REVIEWER_TYPES = setOf("reviewer", "formula-sheet")
    private val LECTURE_TYPES = setOf("lecture", "class-lecture", "class-notes")
    private val TIER_ORDER = listOf("easy", "average", "difficult", "exam")
    private val GROUP_ORDER = mapOf("MESL" to 0, "PIPE" to 1, "MDSP" to 2, "Other" to 3, "" to 4)

    private val PACK_NAME_RE = Regex("^([A-Z][0-9A-Z]*)\\.(\\d+)\\s+(.+)\\.md$", RegexOption.IGNORE_CASE)
    private val CODE_PREFIX_RE = Regex("^[MPD]\\d+[A-Z]?\\.\\d+\\s+", RegexOption.IGNORE_CASE)
    private val DAY_NIGHT_RE = Regex("\\b(Day|Night)\\b", RegexOption.IGNORE_CASE)
    private val LESSON_NUM_RE = Regex("(\\d+(?:\\.\\d+)?)")
    private val NEEDS_HEADER_RE = Regex("^needs:[ \\t]*(.*)$")
    private val NEEDS_ITEM_RE = Regex("^\\s+-\\s*(.+?)\\s*$")

    // -------------------------------------------------------------------------
    // 1. Safety guard (never push into the live `qbank` repo while in dev)
    // -------------------------------------------------------------------------

    fun isProtectedMainRepo(repo: String): Boolean {
        val clean = repo.trim().removeSuffix(".git").lowercase()
        return clean == "qbank"
    }

    /**
     * Returns null if uploading is allowed, or a plain-English reason explaining why it is blocked.
     */
    fun validateUploadAllowed(
        uploadEnabled: Boolean,
        owner: String,
        repo: String,
        token: String,
    ): String? {
        if (!uploadEnabled) {
            return "Read-only safety lock is on. Uploads are disabled during development so the live repo stays untouched."
        }
        val cleanOwner = owner.trim()
        val cleanRepo = repo.trim()
        if (cleanOwner.isEmpty() || cleanRepo.isEmpty()) {
            return "Enter an upload owner and repository first."
        }
        if (isProtectedMainRepo(cleanRepo)) {
            return "Safety lock: uploading directly to the live 'qbank' repo is blocked during development. Point uploads to a separate test/clone repo instead."
        }
        if (token.isBlank()) {
            return "Add a GitHub access token with write permission first."
        }
        return null
    }

    // -------------------------------------------------------------------------
    // 2. Layout detection & remote -> local path mapping
    // -------------------------------------------------------------------------

    fun detectLayout(rootEntries: List<ContentUpdateEngine.RemoteTreeEntry>): RepoLayout {
        val topNames = rootEntries.map { it.path.substringBefore('/') }.toSet()
        val hasNative = topNames.any {
            it.equals("bank", ignoreCase = true) ||
                it.equals("notes", ignoreCase = true) ||
                it.equals("TOPIC OUTLINE.md", ignoreCase = true) ||
                it.equals("QBank App", ignoreCase = true)
        }
        if (hasNative) return RepoLayout.NATIVE_QBANK

        val hasAppAssets = rootEntries.any {
            it.path == "app" || it.path.startsWith(ContentUpdateEngine.ASSETS_PREFIX)
        }
        if (hasAppAssets) return RepoLayout.APP_ASSETS

        return RepoLayout.UNKNOWN
    }

    /**
     * Maps entries from a native `qbank` repo tree into safe relative paths under `filesDir/content/`.
     * Resilient to reorganized subfolders inside `notes/`, `QBank App/study/`, and `QBank App/drillbank/`.
     */
    fun mapNativeQBankEntries(entries: List<ContentUpdateEngine.RemoteTreeEntry>): List<MappedAsset> {
        val byLocal = LinkedHashMap<String, MappedAsset>()
        for (entry in entries) {
            if (entry.type != "blob" || entry.sha.isBlank()) continue
            val path = entry.path.trimStart('/')
            if (!isSafeRepoPath(path)) continue

            val localRel = mapNativePath(path) ?: continue
            byLocal[localRel] = MappedAsset(
                remotePath = path,
                localRelPath = localRel,
                sha = entry.sha,
            )
        }
        return byLocal.values.sortedBy { it.localRelPath }
    }

    fun mapAppAssetsEntries(entries: List<ContentUpdateEngine.RemoteTreeEntry>): List<MappedAsset> {
        val filtered = ContentUpdateEngine.filterAllowedAssets(entries)
        return filtered.entries
            .sortedBy { it.key }
            .map { (rel, sha) ->
                MappedAsset(
                    remotePath = ContentUpdateEngine.ASSETS_PREFIX + rel,
                    localRelPath = rel,
                    sha = sha,
                )
            }
    }

    private fun mapNativePath(path: String): String? {
        // Root topic outline (TOPIC OUTLINE.md or topic_outline.md)
        if (!path.contains('/') &&
            (path.equals("TOPIC OUTLINE.md", ignoreCase = true) || path.equals("topic_outline.md", ignoreCase = true))
        ) {
            return "topic_outline.md"
        }

        // Bank subject JSON files at bank/<Subject>.json
        if (path.startsWith("bank/", ignoreCase = true)) {
            val rest = path.substring(5)
            if (!rest.contains('/') && rest.lowercase().endsWith(".json") &&
                !rest.equals("bank_index.json", ignoreCase = true)
            ) {
                return "bank/$rest"
            }
            return null
        }

        // All active markdown notes recursively under notes/
        // Skip hidden (.), archived (_), Excalidraw/, Day/Night split packs, and Obsidian-only Course Overviews
        if (path.startsWith("notes/", ignoreCase = true)) {
            val rest = path.substring(6)
            if (rest.isBlank() || hasExcludedSegment(rest)) return null
            if (rest.lowercase().endsWith(".md")) {
                val fileName = rest.substringAfterLast('/')
                if (fileName.endsWith("Overview.md", ignoreCase = true)) return null
                val stem = fileName.removeSuffix(".md").removeSuffix(".MD")
                if (DAY_NIGHT_RE.containsMatchIn(stem)) return null
                return "notes/$rest"
            }
            return null
        }

        // Topic Web metadata (`QBank App/topic-web/{order,renames,...}.json` or `topic-web/...`)
        val topicWebRel = when {
            path.startsWith("QBank App/topic-web/", ignoreCase = true) -> path.substring("QBank App/topic-web/".length)
            path.startsWith("topic-web/", ignoreCase = true) -> path.substring("topic-web/".length)
            else -> null
        }
        if (topicWebRel != null) {
            if (topicWebRel.equals("order.json", ignoreCase = true)) return TOPIC_WEB_ORDER_REL_PATH
            if (topicWebRel.equals("renames.json", ignoreCase = true)) return TOPIC_WEB_RENAMES_REL_PATH
            if (!topicWebRel.contains('/') && topicWebRel.lowercase().endsWith(".json")) {
                return "topic_web/$topicWebRel"
            }
            return null
        }

        // Lesson drills AND exam-focused reviewers under QBank App/study/** or study/**
        // Skips _Archive/, hidden folders, and PC-only `* - Drill.md` Markdown copies
        val studyRel = when {
            path.startsWith("QBank App/study/", ignoreCase = true) -> path.substring("QBank App/study/".length)
            path.startsWith("study/", ignoreCase = true) -> path.substring("study/".length)
            else -> null
        }
        if (studyRel != null) {
            if (studyRel.isBlank() || hasExcludedSegment(studyRel)) return null
            val lower = studyRel.lowercase()
            if (lower.endsWith(".drill.json")) {
                return RAW_STUDY_PREFIX + studyRel
            }
            if (lower.endsWith(".md") && !lower.endsWith(" - drill.md")) {
                return REVIEWERS_NOTES_PREFIX + studyRel
            }
            return null
        }

        // Topic drill bank under QBank App/drillbank/** or drillbank/**
        val drillbankRel = when {
            path.startsWith("QBank App/drillbank/", ignoreCase = true) -> path.substring("QBank App/drillbank/".length)
            path.startsWith("drillbank/", ignoreCase = true) -> path.substring("drillbank/".length)
            else -> null
        }
        if (drillbankRel != null) {
            if (drillbankRel.isNotBlank() && !hasExcludedSegment(drillbankRel) && drillbankRel.lowercase().endsWith(".json")) {
                return RAW_DRILLBANK_PREFIX + drillbankRel
            }
            return null
        }

        // Subject Wiki Reference articles & card-map files under QBank App/wiki/_articles/**
        val wikiRel = when {
            path.startsWith("QBank App/wiki/_articles/", ignoreCase = true) ->
                path.substring("QBank App/wiki/_articles/".length)
            path.startsWith("wiki/_articles/", ignoreCase = true) ->
                path.substring("wiki/_articles/".length)
            else -> null
        }
        if (wikiRel != null && wikiRel.isNotBlank() && !wikiRel.contains('/')) {
            val lower = wikiRel.lowercase()
            if (lower.endsWith(".md")) {
                return WIKI_NOTES_PREFIX + wikiRel
            }
            if (lower.endsWith(".map.json")) {
                return WIKI_MAPS_PREFIX + wikiRel
            }
            return null
        }

        // Pre-built drills/drill_packs.json at root if present
        if (path.equals("drills/drill_packs.json", ignoreCase = true)) {
            return "drills/drill_packs.json"
        }

        return null
    }

    /**
     * Collects image paths under `notes/` from the GitHub tree so reading-pack diagrams still
     * resolve even if folders are renamed or reorganized in `qbank`.
     */
    fun extractFiguresIndex(entries: List<ContentUpdateEngine.RemoteTreeEntry>): Map<String, List<String>> {
        val map = LinkedHashMap<String, MutableList<String>>()
        for (entry in entries) {
            if (entry.type != "blob") continue
            val path = entry.path.trimStart('/')
            if (!isSafeRepoPath(path)) continue
            if (!path.startsWith("notes/", ignoreCase = true)) continue
            val rest = path.substring(6)
            if (hasExcludedSegment(rest)) continue
            val ext = path.substringAfterLast('.', "").lowercase()
            if (ext !in IMAGE_EXTENSIONS) continue
            val leaf = path.substringAfterLast('/').lowercase()
            if (leaf.isBlank()) continue
            map.getOrPut(leaf) { ArrayList() }.add(path)
        }
        return map
    }

    /**
     * Extracts pre-compressed `.webp` (and other image) attachment paths from `app/manifest.json`
     * (`files["data/attachments/..."]` -> `app/www/data/attachments/...`) so diagrams load 2-5x faster.
     */
    fun parseManifestWebpAttachments(manifestJson: String?): Map<String, List<String>> {
        if (manifestJson.isNullOrBlank()) return emptyMap()
        return try {
            val root = JSONObject(manifestJson)
            val out = LinkedHashMap<String, MutableList<String>>()
            fun addIfAttachment(rel: String) {
                if (!rel.startsWith("data/attachments/", ignoreCase = true)) return
                val ext = rel.substringAfterLast('.', "").lowercase()
                if (ext !in IMAGE_EXTENSIONS) return
                val leaf = rel.substringAfterLast('/').lowercase()
                if (leaf.isBlank()) return
                val target = out.getOrPut(leaf) { ArrayList() }
                val fullPath = "app/www/$rel"
                if (fullPath !in target) target.add(fullPath)
            }
            val filesObj = root.optJSONObject("files")
            if (filesObj != null) {
                val keys = filesObj.keys()
                while (keys.hasNext()) {
                    addIfAttachment(keys.next())
                }
            } else {
                val filesArr = root.optJSONArray("files")
                if (filesArr != null) {
                    for (i in 0 until filesArr.length()) {
                        val item = filesArr.optJSONObject(i) ?: continue
                        val rel = item.optString("path", "").trim()
                        if (rel.isNotEmpty()) addIfAttachment(rel)
                    }
                }
            }
            out
        } catch (_: Exception) {
            emptyMap()
        }
    }

    /** Merges primary (e.g. manifest `.webp`) and secondary (e.g. `notes/.../Images/`) figure maps. */
    fun mergeFiguresIndexes(
        primary: Map<String, List<String>>,
        secondary: Map<String, List<String>>,
    ): Map<String, List<String>> {
        val out = LinkedHashMap<String, MutableList<String>>(primary.size + secondary.size)
        for ((k, list) in primary) {
            out.getOrPut(k) { ArrayList() }.addAll(list)
        }
        for ((k, list) in secondary) {
            val target = out.getOrPut(k) { ArrayList() }
            for (p in list) {
                if (p !in target) target.add(p)
            }
        }
        return out
    }

    fun encodeFiguresIndexJson(index: Map<String, List<String>>): String {
        val root = JSONObject()
        for ((key, paths) in index) {
            val arr = JSONArray()
            for (p in paths) arr.put(p)
            root.put(key, arr)
        }
        return root.toString()
    }

    /**
     * Resolves a figure filename against `figures_index.json`.
     * First tries exact lowercase filename; if absent (e.g., retrofitted MD1/PPE packs linking
     * `.webp` while `Images/` holds `.png`), falls back to matching any indexed image with the
     * same filename stem!
     */
    fun lookupIndexedFigurePaths(indexJson: String?, fileName: String, folderHint: String = ""): List<String> {
        if (indexJson.isNullOrBlank() || fileName.isBlank()) return emptyList()
        val leaf = fileName.trim().substringAfterLast('/').lowercase()
        if (leaf.isBlank()) return emptyList()
        return try {
            val root = JSONObject(indexJson)
            val stem = leaf.substringBeforeLast('.', "")
            val matched = LinkedHashSet<String>()
            val exactArr = root.optJSONArray(leaf)
            if (exactArr != null && exactArr.length() > 0) {
                for (i in 0 until exactArr.length()) {
                    val p = exactArr.optString(i)
                    if (p.isNotBlank()) matched.add(p)
                }
            }
            // Prefer pre-compressed .webp sibling if available even when markdown references .png/.jpg
            if (stem.isNotBlank() && !leaf.endsWith(".webp")) {
                val webpArr = root.optJSONArray("$stem.webp")
                if (webpArr != null) {
                    for (i in 0 until webpArr.length()) {
                        val p = webpArr.optString(i)
                        if (p.isNotBlank()) matched.add(p)
                    }
                }
            }
            // Stem fallback (.webp <-> .png / .jpg / .jpeg) when neither exact nor .webp sibling matched
            if (matched.isEmpty() && stem.isNotBlank()) {
                val keys = root.keys()
                while (keys.hasNext()) {
                    val k = keys.next()
                    if (k.substringBeforeLast('.', "") == stem) {
                        val arr = root.optJSONArray(k) ?: continue
                        for (i in 0 until arr.length()) {
                            val p = arr.optString(i)
                            if (p.isNotBlank()) matched.add(p)
                        }
                    }
                }
            }
            val candidates = matched.toList()
            if (candidates.size <= 1) return candidates
            val cleanHint = folderHint.trim().trim('/').lowercase()
            candidates.sortedByDescending { p ->
                val lp = p.lowercase()
                val folderScore = when {
                    cleanHint.isNotBlank() && lp.contains("/$cleanHint/") -> 4
                    cleanHint.isNotBlank() && cleanHint.substringAfterLast('/').let { it.isNotBlank() && lp.contains(it) } -> 2
                    else -> 0
                }
                val extScore = when {
                    lp.endsWith(".webp") -> 3
                    lp.endsWith(".png") -> 2
                    lp.endsWith(".jpg") || lp.endsWith(".jpeg") -> 1
                    else -> 0
                }
                folderScore + extScore
            }
        } catch (_: Exception) {
            emptyList()
        }
    }

    private fun isSafeRepoPath(path: String): Boolean {
        if (path.isBlank() || path.startsWith("/")) return false
        return path.split('/').none { it == ".." }
    }

    /**
     * Excludes hidden folders (`.obsidian`, `.trash`), underscore folders (`_Archive`, `_Superseded`),
     * `Excalidraw/` scratch folders, and `Reference/` textbook scratch folders (e.g. Sta Maria / Stoecker
     * book snippets under Refrigeration Systems) — matching `qbank`'s `build-data.js` and `topic_web.py`.
     */
    private fun hasExcludedSegment(path: String): Boolean =
        path.split('/').any { seg ->
            seg.startsWith(".") ||
                seg.startsWith("_") ||
                seg.equals("Excalidraw", ignoreCase = true) ||
                seg.equals("Reference", ignoreCase = true)
        }

    // -------------------------------------------------------------------------
    // 3. On-device bank regrouping + bank_index.json
    // -------------------------------------------------------------------------

    fun rebuildBankIndexAndRegroup(
        contentDir: File,
        changedRelPaths: Set<String> = emptySet(),
        forceRegroupAll: Boolean = false,
    ): Pair<Int, Int> {
        val bankDir = File(contentDir, "bank")
        if (!bankDir.isDirectory) return 0 to 0

        val outlineFile = File(contentDir, "topic_outline.md")
        val outlineText = if (outlineFile.isFile) outlineFile.readText(Charsets.UTF_8) else ""
        val outline = Taxonomy.parseOutline(outlineText)
        val indexMissing = !File(bankDir, "bank_index.json").isFile
        val regroupAll = forceRegroupAll || indexMissing || "topic_outline.md" in changedRelPaths

        val jsonFiles = bankDir.listFiles()
            ?.filter { it.isFile && it.name.lowercase().endsWith(".json") && !it.name.equals("bank_index.json", ignoreCase = true) }
            ?.sortedBy { it.name.lowercase() }
            .orEmpty()

        val subjects = ArrayList<SubjectBankMeta>(jsonFiles.size)
        var totalCards = 0

        for (file in jsonFiles) {
            val subjectName = file.name.dropLast(5)
            val relPath = "bank/${file.name}"
            val shouldRewrite = regroupAll || relPath in changedRelPaths
            val meta = processBankFile(file, subjectName, outline, shouldRewrite)
            if (meta != null) {
                subjects.add(meta)
                totalCards += meta.count
            }
        }

        subjects.sortBy { it.subject.lowercase() }
        writeTextAtomically(File(bankDir, "bank_index.json"), LocalContentImport.encodeBankIndexJson(subjects))
        return subjects.size to totalCards
    }

    private fun processBankFile(
        file: File,
        subjectName: String,
        outline: Taxonomy.Outline,
        rewriteRegrouped: Boolean,
    ): SubjectBankMeta? {
        return try {
            val raw = file.readText(Charsets.UTF_8).removePrefix("\uFEFF").trim()
            if (!raw.startsWith("[")) return null
            val arr = JSONArray(raw)
            val groupCounts = HashMap<String, Int>()
            val outCards = if (rewriteRegrouped) ArrayList<JSONObject>(arr.length()) else null
            var validCount = 0

            for (i in 0 until arr.length()) {
                val obj = arr.optJSONObject(i) ?: continue
                val parsed = AssetBankLoader.parseCardObject(obj) ?: continue
                val origGroup = obj.optString("sourceGroup", "").ifBlank {
                    obj.optString("group", "OTHER").ifBlank { "OTHER" }
                }
                val resolvedGroup = LocalContentImport.resolveBoardGroup(
                    subjectArea = parsed.subjectArea,
                    fallbackSubject = subjectName,
                    sourceGroup = origGroup,
                    outline = outline,
                )
                groupCounts[resolvedGroup] = (groupCounts[resolvedGroup] ?: 0) + 1
                validCount++
                if (outCards != null) {
                    obj.put("sourceGroup", origGroup)
                    obj.put("group", resolvedGroup)
                    outCards.add(obj)
                }
            }

            if (outCards != null) {
                writeCardLinesAtomically(file, outCards)
            }

            val subjectGroup = outline.groupForSubject(subjectName)
                ?: groupCounts.maxByOrNull { it.value }?.key
                ?: "OTHER"

            SubjectBankMeta(
                file = file.name,
                subject = subjectName,
                group = subjectGroup,
                count = validCount,
            )
        } catch (_: Exception) {
            null
        }
    }

    // -------------------------------------------------------------------------
    // 4. Resilient recursive notes discovery + Topic Web order + renames + notes_index.json
    // -------------------------------------------------------------------------

    data class TopicWebRename(
        val oldTitle: String,
        val newTitle: String,
        val course: String,
    )

    fun normalizeTopicKey(name: String): String =
        CODE_PREFIX_RE.replace(name.trim(), "").replace(":", "-").lowercase()

    fun parseTopicWebOrderJson(rawJson: String?): Map<String, Int> {
        if (rawJson.isNullOrBlank()) return emptyMap()
        return try {
            val arr = JSONObject(rawJson).optJSONArray("order") ?: return emptyMap()
            val out = LinkedHashMap<String, Int>(arr.length())
            for (i in 0 until arr.length()) {
                val title = arr.optString(i, "").trim()
                if (title.isNotEmpty()) {
                    out[normalizeTopicKey(title)] = i + 1
                }
            }
            out
        } catch (_: Exception) {
            emptyMap()
        }
    }

    /**
     * Fallback parser for structured Topic Web JSON files under `topic_web/` (e.g., `topics.json`,
     * `planned.json`, `roadmap.json`) if upstream ever ships unwritten topics in JSON without Markdown.
     */
    fun parseTopicWebJsonFallback(rawJson: String?): List<LibraryGrouping.TopicWebRoadmapEntry> {
        if (rawJson.isNullOrBlank()) return emptyList()
        return try {
            val trimmed = rawJson.trim()
            val arr = when {
                trimmed.startsWith("[") -> JSONArray(trimmed)
                trimmed.startsWith("{") -> {
                    val obj = JSONObject(trimmed)
                    obj.optJSONArray("topics")
                        ?: obj.optJSONArray("entries")
                        ?: obj.optJSONArray("planned")
                        ?: obj.optJSONArray("nodes")
                        ?: return emptyList()
                }
                else -> return emptyList()
            }
            val out = ArrayList<LibraryGrouping.TopicWebRoadmapEntry>(arr.length())
            for (i in 0 until arr.length()) {
                val item = arr.optJSONObject(i) ?: continue
                val rawTitle = item.optString("title", item.optString("topic", item.optString("name", "")))
                    .trim()
                    .let { s ->
                        if (s.startsWith("[[") && s.endsWith("]]")) {
                            s.substring(2, s.length - 2).substringBefore('|').substringBefore('#').trim()
                        } else {
                            s
                        }
                    }
                if (rawTitle.isEmpty()) continue
                val subject = item.optString("course", item.optString("subject", "")).trim()
                val group = item.optString("group", item.optString("boardGroup", "")).trim()
                val level = item.optInt("level", item.optInt("globalLevel", 0)).coerceAtLeast(0)
                val needsArr = item.optJSONArray("needs")
                val needs = if (needsArr != null) {
                    (0 until needsArr.length()).mapNotNull { idx ->
                        val rawNeed = needsArr.optString(idx, "").trim()
                        val cleaned = if (rawNeed.startsWith("[[") && rawNeed.endsWith("]]")) {
                            rawNeed.substring(2, rawNeed.length - 2).substringBefore('|').substringBefore('#').trim()
                        } else {
                            rawNeed
                        }
                        cleaned.takeIf { it.isNotEmpty() }
                    }
                } else {
                    emptyList()
                }
                val rawStatus = item.optString("pack", item.optString("status", "")).trim().lowercase()
                val isOptionalTitle = rawTitle.endsWith("(optional)", ignoreCase = true)
                val isOptional = item.optBoolean("optional", false) ||
                    rawStatus == "optional" ||
                    isOptionalTitle
                val isWritten = item.optBoolean("written", false) ||
                    rawStatus in setOf("yes", "true", "written", "✓")
                val status = when {
                    isWritten -> LibraryGrouping.TopicWebPackStatus.WRITTEN
                    isOptional -> LibraryGrouping.TopicWebPackStatus.OPTIONAL
                    else -> LibraryGrouping.TopicWebPackStatus.PLANNED
                }
                val cleanTitle = if (isOptionalTitle) {
                    rawTitle.dropLast("(optional)".length).trim()
                } else {
                    rawTitle
                }
                out.add(
                    LibraryGrouping.TopicWebRoadmapEntry(
                        title = cleanTitle,
                        subject = subject,
                        boardGroup = group,
                        globalLevel = level,
                        needs = needs,
                        status = status,
                    ),
                )
            }
            out
        } catch (_: Exception) {
            emptyList()
        }
    }

    fun parseTopicWebRenamesJson(rawJson: String?): List<TopicWebRename> {
        if (rawJson.isNullOrBlank()) return emptyList()
        return try {
            val arr = JSONObject(rawJson).optJSONArray("renames") ?: return emptyList()
            buildList(arr.length()) {
                for (i in 0 until arr.length()) {
                    val o = arr.optJSONObject(i) ?: continue
                    val oldT = o.optString("old", "").trim()
                    val newT = o.optString("new", "").trim()
                    val course = o.optString("course", "").trim()
                    if (oldT.isNotEmpty() && newT.isNotEmpty() && !oldT.equals(newT, ignoreCase = true)) {
                        add(TopicWebRename(oldTitle = oldT, newTitle = newT, course = course))
                    }
                }
            }
        } catch (_: Exception) {
            emptyList()
        }
    }

    /**
     * Resolves an old saved note path (e.g. `.../Calculus 1/M1B.1 Limits and Continuity.md`)
     * to its renamed note path (`.../Calculus 1/Limits and Continuity.md`) using `renames.json`
     * and the current indexed notes. Returns null if no rename applies.
     */
    fun resolveRenamedNotePath(
        oldPath: String,
        renames: List<TopicWebRename>,
        currentNotes: List<PrimerNoteMeta>,
    ): Pair<String, String>? {
        if (oldPath.isBlank() || renames.isEmpty() || currentNotes.isEmpty()) return null
        if (currentNotes.any { it.path == oldPath }) return null

        val oldStem = oldPath.substringAfterLast('/').removeSuffix(".md").removeSuffix(".MD")
        val oldFolder = oldPath.substringBeforeLast('/', "")
        val oldCourse = oldFolder.substringAfterLast('/')

        val matchedRename = renames.firstOrNull { r ->
            r.oldTitle.equals(oldStem, ignoreCase = true) &&
                (r.course.isBlank() || oldCourse.isBlank() || r.course.equals(oldCourse, ignoreCase = true))
        } ?: renames.firstOrNull { it.oldTitle.equals(oldStem, ignoreCase = true) }
            ?: return null

        val targetNote = currentNotes.firstOrNull { n ->
            n.title.equals(matchedRename.newTitle, ignoreCase = true) &&
                (matchedRename.course.isBlank() || n.subject.equals(matchedRename.course, ignoreCase = true))
        } ?: currentNotes.firstOrNull { it.title.equals(matchedRename.newTitle, ignoreCase = true) }
            ?: return null

        return targetNote.path to targetNote.title
    }

    fun parseFrontmatterNeeds(markdown: String): List<String> {
        val norm = markdown.removePrefix("\uFEFF").replace("\r\n", "\n")
        if (!norm.startsWith("---")) return emptyList()
        val end = norm.indexOf("\n---", startIndex = 3)
        if (end < 0) return emptyList()
        val out = ArrayList<String>()
        var inside = false
        for (line in norm.substring(3, end).lineSequence()) {
            val headMatch = NEEDS_HEADER_RE.matchEntire(line)
            if (headMatch != null) {
                val inline = headMatch.groupValues[1].trim()
                if (inline.startsWith("[") && inline.endsWith("]")) {
                    val inner = inline.substring(1, inline.length - 1).trim()
                    if (inner.isNotEmpty()) {
                        for (part in inner.split(',')) {
                            val clean = cleanNeedLink(part)
                            if (clean.isNotEmpty()) out.add(clean)
                        }
                    }
                    break
                }
                inside = true
                continue
            }
            if (inside) {
                val m = NEEDS_ITEM_RE.matchEntire(line) ?: break
                val clean = cleanNeedLink(m.groupValues[1])
                if (clean.isNotEmpty()) out.add(clean)
            }
        }
        return out
    }

    private fun cleanNeedLink(raw: String): String {
        var item = raw.trim().trim('"').trim('\'')
        if (item.startsWith("[[") && item.endsWith("]]")) {
            item = item.substring(2, item.length - 2)
        }
        return item.substringBefore('|').substringBefore('#').trim()
    }

    /**
     * Cross-course Topic Web topological level computation (matching `topic_web.py:build`):
     * Level 0 needs nothing; every other pack's level is `1 + max(level[need])`.
     * Cycle-safe and case/code-insensitive.
     */
    fun computeCrossCourseLevels(
        titles: List<String>,
        needsByTitle: Map<String, List<String>>,
    ): Map<String, Int> {
        val byKey = LinkedHashMap<String, List<String>>()
        for (t in titles) {
            byKey[normalizeTopicKey(t)] = needsByTitle[t].orEmpty()
        }
        val memo = HashMap<String, Int>()
        fun levelOf(k: String, stack: Set<String>): Int {
            memo[k]?.let { return it }
            if (k in stack) return 0
            var best = 0
            val nextStack = stack + k
            for (need in byKey[k].orEmpty()) {
                val nk = normalizeTopicKey(need)
                if (nk in byKey && nk != k) {
                    val depLevel = levelOf(nk, nextStack) + 1
                    if (depLevel > best) best = depLevel
                }
            }
            memo[k] = best
            return best
        }
        for (k in byKey.keys) levelOf(k, emptySet())
        val out = LinkedHashMap<String, Int>(titles.size)
        for (t in titles) {
            out[t] = memo[normalizeTopicKey(t)] ?: 0
        }
        return out
    }

    /**
     * Topological reading order per course from `needs:` links (alphabetical tie-break, cycle-safe),
     * matching `tools/sync_from_qbank.py:reading_order`.
     */
    fun computeReadingOrder(
        titles: List<String>,
        needsByTitle: Map<String, List<String>>,
    ): Map<String, Int> {
        val pending = titles.distinct().sortedBy { it.lowercase() }.toMutableList()
        val known = pending.toSet()
        val done = HashSet<String>()
        val ordered = ArrayList<String>(pending.size)

        while (pending.isNotEmpty()) {
            val ready = pending.firstOrNull { t ->
                val reqs = needsByTitle[t].orEmpty()
                reqs.all { n -> n in done || n !in known || n == t }
            }
            if (ready == null) {
                ordered.addAll(pending)
                break
            }
            ordered.add(ready)
            done.add(ready)
            pending.remove(ready)
        }

        val out = LinkedHashMap<String, Int>(ordered.size)
        ordered.forEachIndexed { idx, title -> out[title] = idx + 1 }
        return out
    }

    fun rebuildNotesIndex(contentDir: File): Pair<Int, Map<String, String>> {
        val notesDir = File(contentDir, "notes")
        if (!notesDir.isDirectory) return 0 to emptyMap()

        val outlineFile = File(contentDir, "topic_outline.md")
        val outline = Taxonomy.parseOutline(if (outlineFile.isFile) outlineFile.readText(Charsets.UTF_8) else "")

        val orderFile = File(contentDir, TOPIC_WEB_ORDER_REL_PATH)
        val topicWebOrder = parseTopicWebOrderJson(
            if (orderFile.isFile) runCatching { orderFile.readText(Charsets.UTF_8) }.getOrNull() else null,
        )

        val mdFiles = notesDir.walkTopDown()
            .onEnter { dir ->
                dir == notesDir ||
                    (!dir.name.startsWith(".") &&
                        !dir.name.startsWith("_") &&
                        !dir.name.equals("Excalidraw", ignoreCase = true) &&
                        !dir.name.equals("Reference", ignoreCase = true))
            }
            .filter { it.isFile && it.name.lowercase().endsWith(".md") }
            .sortedBy { it.relativeTo(notesDir).invariantSeparatorsPath.lowercase() }
            .toList()

        data class RawNote(
            val meta: PrimerNoteMeta,
            val needs: List<String>,
            val legacyLesson: Int,
        )

        val rawList = ArrayList<RawNote>(mdFiles.size)
        val allPackTitles = ArrayList<String>()
        val allPackNeeds = LinkedHashMap<String, List<String>>()
        val courseGroupMap = LinkedHashMap<String, String>()

        for (file in mdFiles) {
            val relPath = file.relativeTo(notesDir).invariantSeparatorsPath
            val text = runCatching { file.readText(Charsets.UTF_8) }.getOrNull() ?: continue
            val fm = LocalContentImport.parseFrontmatter(text)
            val fmType = fm["type"]?.trim()?.lowercase().orEmpty()
            // Skip PC-only drill-set markdown copies and Day/Night packs
            if (fmType == "drill-set") continue

            val parts = relPath.split('/')
            val fileName = parts.last()
            val folder = if (parts.size > 1) parts.dropLast(1).joinToString("/") else ""
            val title = fileName.substringBeforeLast('.')
            if (DAY_NIGHT_RE.containsMatchIn(title)) continue

            val type = classifyNoteType(fileName, folder, fm)
            // Skip Obsidian-only Course Overview notes from the app's notes index
            if (type == "overview") continue
            val subject = inferNoteSubject(parts, fm)
            val boardGroup = inferNoteBoardGroup(parts, subject, fm, outline)
            val semester = fm["semester"]?.ifBlank { null }
                ?: outline.bySubjectLower[subject.lowercase()]?.semester.orEmpty()

            if (subject.isNotBlank() && boardGroup.isNotBlank() && subject !in courseGroupMap) {
                courseGroupMap[subject] = boardGroup
            }

            val legacyLesson = PACK_NAME_RE.matchEntire(fileName)?.groupValues?.getOrNull(2)?.toIntOrNull() ?: 0
            val needs = if (type == "pack") parseFrontmatterNeeds(text) else emptyList()
            if (type == "pack") {
                allPackTitles.add(title)
                allPackNeeds[title] = needs
            }

            val companionDrillId = fm["drill"]?.trim().orEmpty()
            val cardTopicHint = fm["topic"]?.trim().orEmpty()

            rawList.add(
                RawNote(
                    meta = PrimerNoteMeta(
                        path = relPath,
                        title = title,
                        subject = if (folder.isEmpty()) "" else subject,
                        boardGroup = if (folder.isEmpty()) "" else boardGroup,
                        semester = semester,
                        type = type,
                        folder = folder,
                        needs = needs,
                        companionDrillId = companionDrillId,
                        cardTopicHint = cardTopicHint,
                    ),
                    needs = needs,
                    legacyLesson = legacyLesson,
                ),
            )
        }

        // Cross-course Topic Web level fallback when `topic_web/order.json` is absent or misses a pack
        val crossCourseLevels = computeCrossCourseLevels(allPackTitles, allPackNeeds)

        val orderByPath = HashMap<String, Int>(rawList.size)
        val enrichedMetas = ArrayList<PrimerNoteMeta>(rawList.size)
        for (raw in rawList) {
            val isPack = raw.meta.type == "pack"
            val key = normalizeTopicKey(raw.meta.title)
            val explicitOrder = if (isPack) topicWebOrder[key] else null
            val computedLevel = if (isPack) (crossCourseLevels[raw.meta.title] ?: 0) else -1
            val rank = when {
                isPack -> explicitOrder ?: (10_000 + computedLevel * 100 + raw.legacyLesson)
                raw.legacyLesson > 0 -> raw.legacyLesson
                else -> 0
            }
            orderByPath[raw.meta.path] = rank
            enrichedMetas.add(
                if (isPack) {
                    raw.meta.copy(
                        topicWebLevel = computedLevel,
                        topicWebOrder = explicitOrder ?: -1,
                    )
                } else {
                    raw.meta
                },
            )
        }

        val backfilled = LibraryGrouping.backfillMissingSemesters(enrichedMetas)
        val sorted = backfilled.sortedWith(
            compareBy<PrimerNoteMeta> { if (it.folder.isEmpty()) 0 else 1 }
                .thenBy { GROUP_ORDER[it.boardGroup] ?: 9 }
                .thenBy { it.subject.lowercase() }
                .thenBy {
                    when (it.type) {
                        "overview" -> 0
                        "roadmap" -> 0
                        "reviewer" -> 1
                        "pack" -> 2
                        "lecture" -> 3
                        else -> 4
                    }
                }
                .thenBy { orderByPath[it.path] ?: Int.MAX_VALUE }
                .thenBy { it.title.lowercase() },
        )

        writeTextAtomically(File(notesDir, "notes_index.json"), LocalContentImport.encodeNotesIndexJson(sorted))
        return sorted.size to courseGroupMap
    }

    private fun classifyNoteType(fileName: String, folder: String, fm: Map<String, String>): String {
        val fmType = fm["type"]?.trim()?.lowercase().orEmpty()
        val fmGenerated = fm["generated"]?.trim()?.lowercase().orEmpty()
        val fileLow = fileName.trim().lowercase()
        if (fmType == "roadmap" ||
            fmGenerated == "topic_web" ||
            fileLow == "roadmap.md" ||
            fileLow.endsWith(" roadmap.md") ||
            fileLow.endsWith("-roadmap.md") ||
            fileLow.endsWith("_roadmap.md") ||
            fileLow == "topic web.md" ||
            fileLow.endsWith(" topic web.md") ||
            fileLow.endsWith("-topic-web.md")
        ) {
            return "roadmap"
        }
        if (fmType == "index") {
            return "index"
        }
        if (folder.isEmpty()) {
            return if (fileName.equals("Scratchpad.md", ignoreCase = true)) "scratch" else "index"
        }
        if (fileName.endsWith("Overview.md", ignoreCase = true) || fmType == "overview" || fmType == "course-overview") {
            return "overview"
        }
        if (folder.equals("Wiki", ignoreCase = true) ||
            folder.startsWith("Wiki/", ignoreCase = true) ||
            fmType == "article" ||
            fmType == "wiki"
        ) {
            return "article"
        }
        if (fmType in REVIEWER_TYPES ||
            fileName.endsWith(" - Reviewer.md", ignoreCase = true) ||
            folder.startsWith("Reviewers/", ignoreCase = true) ||
            folder.equals("Reviewers", ignoreCase = true)
        ) {
            return "reviewer"
        }
        if (fmType in PACK_TYPES || PACK_NAME_RE.matches(fileName)) {
            return "pack"
        }
        if (fmType in LECTURE_TYPES) {
            return "lecture"
        }
        return "note"
    }

    private fun inferNoteSubject(pathParts: List<String>, fm: Map<String, String>): String {
        fm["subject"]?.trim()?.takeIf { it.isNotEmpty() }?.let { return it }
        fm["course"]?.trim()?.takeIf { it.isNotEmpty() }?.let { return it }
        if (pathParts.size == 2 && pathParts[0].equals("Wiki", ignoreCase = true)) {
            return pathParts[1].substringBeforeLast('.')
        }
        if (pathParts.size >= 3) {
            if (pathParts[0].equals("Reviewers", ignoreCase = true)) {
                return pathParts[1]
            }
            // Standard layout: <Board Group Folder>/<Course>/file.md (or deeper subfolder inside course)
            return if (normalizeBoardGroup(pathParts[0]) != null) pathParts[1] else pathParts[pathParts.size - 2]
        }
        if (pathParts.size == 2) {
            return pathParts[0]
        }
        return ""
    }

    private fun inferNoteBoardGroup(
        pathParts: List<String>,
        subject: String,
        fm: Map<String, String>,
        outline: Taxonomy.Outline,
    ): String {
        val fmRaw = fm["board-subject"] ?: fm["boardGroup"] ?: fm["group"] ?: fm["area"]
        if (!fmRaw.isNullOrBlank()) {
            normalizeBoardGroup(fmRaw)?.let { return it }
        }
        for (segment in pathParts.dropLast(1)) {
            normalizeBoardGroup(segment)?.let { return it }
        }
        if (subject.isNotBlank()) {
            outline.groupForSubject(subject)?.let { return it }
        }
        return ""
    }

    private fun normalizeBoardGroup(raw: String): String? {
        val u = raw.trim().uppercase()
        return when {
            u == "MESL" || "(MESL)" in u || "MATHEMATICS, ENGINEERING ECONOMICS" in u -> "MESL"
            u == "PIPE" || "(PIPE)" in u || "POWER AND INDUSTRIAL PLANT" in u -> "PIPE"
            u == "MDSP" || "(MDSP)" in u || "MACHINE DESIGN, MATERIALS" in u || u == "MD" -> "MDSP"
            u == "OTHER" || u == "OTHER SUBJECTS" -> "Other"
            else -> null
        }
    }

    // -------------------------------------------------------------------------
    // 5. On-device drills normalization -> drills/drill_packs.json
    // -------------------------------------------------------------------------

    fun rebuildDrillPacks(
        contentDir: File,
        courseGroupMap: Map<String, String> = emptyMap(),
    ): Int {
        val rawStudyDir = File(contentDir, RAW_STUDY_PREFIX)
        val rawBankDir = File(contentDir, RAW_DRILLBANK_PREFIX)
        val hasRawStudy = rawStudyDir.isDirectory && rawStudyDir.walkTopDown().any { it.isFile && it.name.endsWith(".drill.json") }
        val hasRawBank = rawBankDir.isDirectory && rawBankDir.walkTopDown().any { it.isFile && it.name.endsWith(".json") }
        if (!hasRawStudy && !hasRawBank) {
            // Keep any pre-built drills/drill_packs.json as-is
            val existing = File(contentDir, "drills/drill_packs.json")
            return if (existing.isFile) {
                runCatching { JSONObject(existing.readText(Charsets.UTF_8)).optJSONArray("packs")?.length() ?: 0 }.getOrDefault(0)
            } else {
                0
            }
        }

        val outlineFile = File(contentDir, "topic_outline.md")
        val outline = Taxonomy.parseOutline(if (outlineFile.isFile) outlineFile.readText(Charsets.UTF_8) else "")

        fun resolveGroup(subject: String): String {
            if (subject.isBlank()) return ""
            return outline.groupForSubject(subject)
                ?: courseGroupMap[subject]
                ?: courseGroupMap.entries.firstOrNull { it.key.equals(subject, ignoreCase = true) }?.value
                ?: ""
        }

        data class PackRow(
            val boardGroup: String,
            val subject: String,
            val kind: String,
            val order: Double,
            val title: String,
            val json: JSONObject,
        )

        val rows = ArrayList<PackRow>()

        // 1. Lesson drills (`study/<course>/*.drill.json`)
        if (hasRawStudy) {
            val studyFiles = rawStudyDir.walkTopDown()
                .onEnter { dir -> dir == rawStudyDir || (!dir.name.startsWith(".") && !dir.name.startsWith("_")) }
                .filter { it.isFile && it.name.lowercase().endsWith(".drill.json") }
                .sortedBy { it.relativeTo(rawStudyDir).invariantSeparatorsPath.lowercase() }
                .toList()
            for (file in studyFiles) {
                runCatching {
                    val d = JSONObject(file.readText(Charsets.UTF_8).removePrefix("\uFEFF"))
                    val courseFolder = file.relativeTo(rawStudyDir).invariantSeparatorsPath.substringBefore('/', "")
                    val itemsArr = JSONArray()
                    val formulasArr = JSONArray()
                    val sections = d.optJSONArray("sections") ?: JSONArray()
                    for (si in 0 until sections.length()) {
                        val sec = sections.optJSONObject(si) ?: continue
                        val secTitle = sec.optString("title", "")
                        val secItems = sec.optJSONArray("items") ?: JSONArray()
                        for (ii in 0 until secItems.length()) {
                            val rawItem = secItems.optJSONObject(ii) ?: continue
                            val norm = normalizeDrillItem(rawItem, section = secTitle)
                            itemsArr.put(norm)
                            if (norm.optString("type") == "recall" && secTitle.lowercase().contains("formula")) {
                                formulasArr.put(
                                    JSONObject().apply {
                                        put("name", norm.optString("stem", ""))
                                        put("tex", norm.optString("reveal", ""))
                                    },
                                )
                            }
                        }
                    }
                    val id = d.optString("id", file.nameWithoutExtension)
                    val subject = d.optString("subject", "").ifBlank { courseFolder }
                    val group = resolveGroup(subject)
                    val lesson = d.optString("lesson", "")
                    val title = d.optString("title", id)
                    val order = extractLessonNumber(lesson)
                    val packObj = JSONObject().apply {
                        put("id", id)
                        put("kind", "lesson")
                        put("title", title)
                        put("subject", subject)
                        put("boardGroup", group)
                        put("lesson", lesson)
                        put("order", order)
                        put("guide", "")
                        put("formulas", formulasArr)
                        put("items", itemsArr)
                        d.optString("reviewer", "").takeIf { it.isNotBlank() }?.let { put("reviewer", it) }
                    }
                    rows.add(PackRow(group, subject, "lesson", order, title, packObj))
                }
            }
        }

        // 2. Topic drill bank (`drillbank/*.json`)
        if (hasRawBank) {
            val bankFiles = rawBankDir.walkTopDown()
                .filter { it.isFile && it.name.lowercase().endsWith(".json") }
                .sortedBy { it.relativeTo(rawBankDir).invariantSeparatorsPath.lowercase() }
                .toList()
            for (file in bankFiles) {
                runCatching {
                    val t = JSONObject(file.readText(Charsets.UTF_8).removePrefix("\uFEFF"))
                    val rawFormulas = t.optJSONArray("formulas") ?: JSONArray()
                    val fmap = LinkedHashMap<String, JSONObject>()
                    val formulasOut = JSONArray()
                    for (fi in 0 until rawFormulas.length()) {
                        val f = rawFormulas.optJSONObject(fi) ?: continue
                        val fid = f.optString("id", "")
                        if (fid.isNotEmpty()) fmap[fid] = f
                        val tex = f.optString("tex", "")
                        val md = f.optString("md", "")
                        formulasOut.put(
                            JSONObject().apply {
                                put("name", f.optString("name", ""))
                                put("tex", if (tex.isNotEmpty()) "$" + tex + "$" else md)
                            },
                        )
                    }
                    val rawItems = t.optJSONArray("items") ?: JSONArray()
                    val normalizedItems = ArrayList<JSONObject>(rawItems.length())
                    for (ii in 0 until rawItems.length()) {
                        val rawItem = rawItems.optJSONObject(ii) ?: continue
                        val refIds = rawItem.optJSONArray("f")
                        val hintParts = ArrayList<String>()
                        if (refIds != null) {
                            for (ri in 0 until refIds.length()) {
                                val f = fmap[refIds.optString(ri, "")] ?: continue
                                val fname = f.optString("name", "")
                                val ftex = f.optString("tex", "")
                                val fmd = f.optString("md", "")
                                val body = if (ftex.isNotEmpty()) "$$" + ftex + "$$" else fmd
                                hintParts.add("**$fname**: $body")
                            }
                        }
                        val tier = rawItem.optString("tier", "easy").ifBlank { "easy" }
                        normalizedItems.add(
                            normalizeDrillItem(rawItem, tier = tier, defaultHint = hintParts.joinToString("\n\n")),
                        )
                    }
                    normalizedItems.sortBy { obj ->
                        val idx = TIER_ORDER.indexOf(obj.optString("tier", ""))
                        if (idx >= 0) idx else 9
                    }
                    val itemsArr = JSONArray()
                    for (itObj in normalizedItems) itemsArr.put(itObj)

                    val tid = t.optString("id", file.nameWithoutExtension)
                    val subject = t.optString("subject", "")
                    val group = resolveGroup(subject)
                    val lesson = t.optString("lesson", "")
                    val title = t.optString("title", tid)
                    val order = t.optDouble("order", 999.0).let { if (it.isNaN()) 999.0 else it }
                    val packObj = JSONObject().apply {
                        put("id", "bank-$tid")
                        put("kind", "topic")
                        put("title", title)
                        put("subject", subject)
                        put("boardGroup", group)
                        put("lesson", lesson)
                        put("order", order)
                        put("guide", formatSolvingGuide(t.opt("solvingGuide")))
                        put("formulas", formulasOut)
                        put("items", itemsArr)
                        t.optString("reviewer", "").takeIf { it.isNotBlank() }?.let { put("reviewer", it) }
                    }
                    rows.add(PackRow(group, subject, "topic", order, title, packObj))
                }
            }
        }

        rows.sortWith(
            compareBy<PackRow> { GROUP_ORDER[it.boardGroup] ?: 9 }
                .thenBy { it.subject }
                .thenBy { it.kind }
                .thenBy { it.order }
                .thenBy { it.title },
        )

        val packsArr = JSONArray()
        for (row in rows) packsArr.put(row.json)
        val outRoot = JSONObject().put("packs", packsArr)
        writeTextAtomically(File(contentDir, "drills/drill_packs.json"), outRoot.toString() + "\n")
        return rows.size
    }

    private fun normalizeDrillItem(
        raw: JSONObject,
        section: String = "",
        tier: String = "",
        defaultHint: String = "",
    ): JSONObject {
        val kind = raw.optString("type", "").ifBlank { "numeric" }
        val item = JSONObject().apply {
            put("id", raw.optString("id", ""))
            put("type", kind)
            put("section", section)
            put("tier", tier)
            put("title", raw.optString("title", ""))
        }
        if (kind == "recall") {
            item.put("stem", raw.optString("ask", raw.optString("stem", "")))
            item.put("reveal", raw.optString("reveal", ""))
            return item
        }

        item.put("stem", raw.optString("stem", ""))
        item.put("given", raw.optString("given", ""))

        // Normalize vars (scalar numbers -> {pick: [val]})
        val varsOut = JSONObject()
        val rawVars = raw.optJSONObject("vars")
        if (rawVars != null) {
            val keys = rawVars.keys()
            while (keys.hasNext()) {
                val k = keys.next()
                val v = rawVars.opt(k)
                varsOut.put(k, normalizeVarSpec(v))
            }
        }
        item.put("vars", varsOut)

        // Preserve calc evaluation order as [[name, expr], ...]
        val calcArr = JSONArray()
        val rawCalc = raw.opt("calc")
        when (rawCalc) {
            is JSONArray -> {
                for (i in 0 until rawCalc.length()) {
                    val pair = rawCalc.optJSONArray(i) ?: continue
                    if (pair.length() >= 2) {
                        calcArr.put(JSONArray().put(pair.optString(0)).put(pair.optString(1)))
                    }
                }
            }
            is JSONObject -> {
                val keys = rawCalc.keys()
                while (keys.hasNext()) {
                    val k = keys.next()
                    calcArr.put(JSONArray().put(k).put(rawCalc.optString(k, "")))
                }
            }
        }
        item.put("calc", calcArr)
        item.put("ensure", raw.optJSONArray("ensure") ?: JSONArray())

        val rawParts = raw.optJSONArray("parts")
        val partsOut = JSONArray()
        if (rawParts != null && rawParts.length() > 0) {
            for (pi in 0 until rawParts.length()) {
                val p = rawParts.optJSONObject(pi) ?: continue
                partsOut.put(normalizeDrillPart(p, defaultHint))
            }
        } else {
            val synth = JSONObject().apply {
                put("ask", raw.optString("ask", ""))
                put("hint", raw.optString("hint", ""))
                put("work", raw.optString("work", ""))
                val ansArr = JSONArray()
                raw.optJSONObject("ans")?.let { ansArr.put(it) }
                put("answers", ansArr)
            }
            partsOut.put(normalizeDrillPart(synth, defaultHint))
        }
        item.put("parts", partsOut)
        return item
    }

    private fun normalizeVarSpec(spec: Any?): JSONObject {
        val out = JSONObject()
        when (spec) {
            is Number -> out.put("pick", JSONArray().put(spec.toDouble()))
            is JSONObject -> {
                for (k in listOf("min", "max", "step", "pick", "exact")) {
                    if (spec.has(k) && !spec.isNull(k)) {
                        out.put(k, spec.get(k))
                    }
                }
            }
        }
        return out
    }

    private fun normalizeDrillPart(p: JSONObject, defaultHint: String): JSONObject {
        val rawAnswers = p.optJSONArray("answers") ?: JSONArray()
        val answersOut = JSONArray()
        for (ai in 0 until rawAnswers.length()) {
            val a = rawAnswers.optJSONObject(ai) ?: continue
            val rawVal = a.opt("value")
            val valStr = when {
                rawVal == null || rawVal == JSONObject.NULL -> ""
                rawVal is String -> rawVal
                else -> rawVal.toString()
            }
            answersOut.put(
                JSONObject().apply {
                    put("label", a.optString("label", ""))
                    put("value", valStr)
                    put("unit", a.optString("unit", ""))
                    if (a.has("dp") && !a.isNull("dp")) put("dp", a.optInt("dp")) else put("dp", JSONObject.NULL)
                    put("tol", a.optDouble("tol", 0.01).let { if (it.isNaN()) 0.01 else it })
                    put("int", a.optBoolean("int", false))
                },
            )
        }
        return JSONObject().apply {
            put("ask", p.optString("ask", ""))
            put("hint", p.optString("hint", "").ifBlank { defaultHint })
            put("work", p.optString("work", ""))
            put("answers", answersOut)
        }
    }

    private fun formatSolvingGuide(guide: Any?): String {
        if (guide is String) return guide.trim()
        if (guide !is JSONArray) return ""
        val out = ArrayList<String>()
        for (i in 0 until guide.length()) {
            val g = guide.optJSONObject(i) ?: continue
            g.optString("title", "").takeIf { it.isNotBlank() }?.let { out.add("## $it") }
            g.optString("spot", "").takeIf { it.isNotBlank() }?.let { out.add("**Spot it.** $it") }
            val steps = g.optJSONArray("steps")
            if (steps != null && steps.length() > 0) {
                out.add("**3-minute steps**")
                val lines = (0 until steps.length()).map { idx -> "${idx + 1}. ${steps.optString(idx)}" }
                out.add(lines.joinToString("\n"))
            }
            g.optString("traps", "").takeIf { it.isNotBlank() }?.let { out.add("> **Traps and conventions.** $it") }
            g.optString("check", "").takeIf { it.isNotBlank() }?.let { out.add("**Sanity check.** $it") }
        }
        return out.joinToString("\n\n")
    }

    private fun extractLessonNumber(text: String): Double {
        val m = LESSON_NUM_RE.find(text) ?: return 999.0
        return m.groupValues[1].toDoubleOrNull() ?: 999.0
    }

    // -------------------------------------------------------------------------
    // 6. Full on-device rebuild orchestrator for NATIVE_QBANK content
    // -------------------------------------------------------------------------

    fun rebuildAllNativeIndexes(
        contentDir: File,
        changedRelPaths: Set<String> = emptySet(),
        forceRegroupAll: Boolean = false,
    ): SyncSummary {
        val (subjectsCount, totalCards) = rebuildBankIndexAndRegroup(contentDir, changedRelPaths, forceRegroupAll)
        val (totalNotes, courseGroupMap) = rebuildNotesIndex(contentDir)
        val totalDrills = rebuildDrillPacks(contentDir, courseGroupMap)
        return SyncSummary(
            cardSubjects = subjectsCount,
            totalCards = totalCards,
            totalNotes = totalNotes,
            totalDrillPacks = totalDrills,
        )
    }

    private fun writeCardLinesAtomically(target: File, cards: List<JSONObject>) {
        target.parentFile?.mkdirs()
        val part = File(target.parentFile, "${target.name}.part")
        part.bufferedWriter(Charsets.UTF_8).use { writer ->
            writer.write("[\n")
            for (i in cards.indices) {
                writer.write(cards[i].toString())
                if (i < cards.lastIndex) writer.write(",\n") else writer.write("\n")
            }
            writer.write("]\n")
        }
        commitAtomic(part, target)
    }

    private fun writeTextAtomically(target: File, text: String) {
        target.parentFile?.mkdirs()
        val part = File(target.parentFile, "${target.name}.part")
        part.writeText(text, Charsets.UTF_8)
        commitAtomic(part, target)
    }

    private fun commitAtomic(part: File, target: File) {
        if (target.exists()) target.delete()
        if (!part.renameTo(target)) {
            part.copyTo(target, overwrite = true)
            part.delete()
        }
    }
}
