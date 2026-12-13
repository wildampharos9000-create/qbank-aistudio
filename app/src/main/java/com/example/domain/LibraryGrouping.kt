package com.example.domain

/**
 * Filtering, Subject Topic-Web grouping, and Board-Group Topic Web Roadmap computation
 * for the Library tab.
 *
 * The bundled/synced `notes/` directory mirrors an Obsidian vault whose root holds vault-only
 * files (e.g. `Home.md`, `How To Use This Vault.md`, `ME BOARDS - Master Topic Index.md`,
 * `Scratchpad.md`, `Topic Web Roadmap.md`) and legacy board-group `ROADMAP.md` files
 * (`MESL ROADMAP.md`, `PIPE ROADMAP.md`, `MDSP ROADMAP.md`). Those are excluded from the
 * Subject reading-pack list; the Library instead surfaces an interactive visual Topic Web
 * Roadmap built directly from the live `needs:` prerequisite graph and `topic-web/order.json`.
 */
object LibraryGrouping {

    private val EXCLUDED_TYPES = setOf("index", "scratch", "overview", "course-overview", "roadmap", "article")
    private val YEAR_REGEX = Regex("^(\\d+(?:st|nd|rd|th))\\s+Year", RegexOption.IGNORE_CASE)

    data class CourseGroup(
        val subject: String,
        val notes: List<PrimerNoteMeta>,
    )

    data class YearGroup(
        val yearLabel: String,
        val courses: List<CourseGroup>,
    )

    data class SubjectTopicItem(
        val note: PrimerNoteMeta,
        val status: TopicWebPackStatus = TopicWebPackStatus.WRITTEN,
        val globalLevel: Int = note.topicWebLevel,
        val needs: List<String> = note.needs,
    ) {
        val isWritten: Boolean get() = status == TopicWebPackStatus.WRITTEN
    }

    data class SubjectTopicWebGroup(
        val subject: String,
        val notes: List<PrimerNoteMeta>,
        val items: List<SubjectTopicItem> = notes.map { SubjectTopicItem(it) },
        val plannedCount: Int = 0,
        val optionalCount: Int = 0,
    ) {
        val writtenCount: Int get() = notes.size
        val unwrittenCount: Int get() = plannedCount + optionalCount
    }

    enum class TopicWebPackStatus {
        WRITTEN,
        PLANNED,
        OPTIONAL,
    }

    data class TopicWebRoadmapEntry(
        val title: String,
        val subject: String,
        val boardGroup: String,
        val globalLevel: Int,
        val needs: List<String>,
        val status: TopicWebPackStatus,
    )

    data class TopicWebPrerequisite(
        val title: String,
        val resolvedNote: PrimerNoteMeta?,
        val boardGroup: String,
        val isCrossGroup: Boolean,
        val isDone: Boolean,
    )

    data class TopicWebNode(
        val note: PrimerNoteMeta,
        val globalLevel: Int,
        val isDone: Boolean,
        val isInProgress: Boolean,
        val progressFraction: Float,
        val isReady: Boolean,
        val prerequisites: List<TopicWebPrerequisite>,
        val unlocksCount: Int,
        val status: TopicWebPackStatus = TopicWebPackStatus.WRITTEN,
    ) {
        val isWritten: Boolean get() = status == TopicWebPackStatus.WRITTEN
    }

    data class TopicWebLevelTier(
        val globalLevel: Int,
        val stageNumber: Int,
        val nodes: List<TopicWebNode>,
        val plannedNodes: List<TopicWebNode> = emptyList(),
    ) {
        val totalCount: Int get() = nodes.size
        val doneCount: Int get() = nodes.count { it.isDone }
        val isComplete: Boolean get() = nodes.isNotEmpty() && doneCount == nodes.size
        val hasInProgress: Boolean get() = nodes.any { it.isInProgress }
        val hasReady: Boolean get() = nodes.any { it.isReady }
    }

    data class TopicWebRoadmap(
        val mode: StudyMode,
        val tiers: List<TopicWebLevelTier>,
        val totalPacks: Int,
        val donePacks: Int,
        val activeTierIndex: Int,
        val nextRecommended: TopicWebNode?,
        val plannedCount: Int = 0,
        val optionalCount: Int = 0,
    ) {
        val unwrittenCount: Int get() = plannedCount + optionalCount
        val hasAnyTopics: Boolean get() = totalPacks > 0 || unwrittenCount > 0
        val levelCount: Int get() = tiers.count { it.nodes.isNotEmpty() }.let { if (it > 0) it else tiers.size }
        val progressFraction: Float
            get() = if (totalPacks > 0) donePacks.toFloat() / totalPacks.toFloat() else 0f
    }

    /** True for Obsidian-only Course Overview markdown files that should not appear in the app. */
    fun isCourseOverview(note: PrimerNoteMeta): Boolean {
        val typeLow = note.type.trim().lowercase()
        if (typeLow == "overview" || typeLow == "course-overview") return true
        val titleLow = note.title.trim().lowercase()
        if (titleLow == "course overview" || titleLow.endsWith(" - course overview") || titleLow.endsWith(" course overview")) {
            return true
        }
        val fileNameLow = note.path.substringAfterLast('/').trim().lowercase()
        if (fileNameLow == "course overview.md" || fileNameLow.endsWith(" - course overview.md") || fileNameLow.endsWith("overview.md")) {
            return true
        }
        return false
    }

    /**
     * True for Obsidian textbook/scratch notes tucked inside a `Reference/` subfolder
     * (e.g., `Refrigeration Systems/Reference/Sta Maria Book/...` or `Thermodynamics 1/Reference/...`).
     * In the main `qbank` repo (`build-data.js` and `topic_web.py`), these are excluded from app packs.
     */
    fun isReferenceNote(note: PrimerNoteMeta): Boolean {
        val segments = note.path.split('/') + note.folder.split('/')
        return segments.any { it.equals("Reference", ignoreCase = true) }
    }

    /**
     * True for generated Topic Web markdown maps (`MESL Topic Web.md`, `PIPE Topic Web.md`,
     * `MDSP Topic Web.md`, `Topic Web Roadmap.md`) and legacy per-group `ROADMAP.md` files.
     * These must never be filed alongside subject reading packs in the Library list.
     */
    fun isRoadmapNote(note: PrimerNoteMeta): Boolean {
        val typeLow = note.type.trim().lowercase()
        if (typeLow == "roadmap") return true
        val titleLow = note.title.trim().lowercase()
        if (titleLow == "roadmap" ||
            titleLow.endsWith(" roadmap") ||
            titleLow.endsWith("-roadmap") ||
            titleLow.endsWith("_roadmap") ||
            titleLow.startsWith("roadmap-") ||
            titleLow.startsWith("roadmap_") ||
            titleLow == "topic web" ||
            titleLow.endsWith(" topic web") ||
            titleLow.endsWith("-topic-web")
        ) {
            return true
        }
        val fileNameLow = note.path.substringAfterLast('/').trim().lowercase()
        if (fileNameLow == "roadmap.md" ||
            fileNameLow.endsWith(" roadmap.md") ||
            fileNameLow.endsWith("-roadmap.md") ||
            fileNameLow.endsWith("_roadmap.md") ||
            fileNameLow.startsWith("roadmap-") ||
            fileNameLow.startsWith("roadmap_") ||
            fileNameLow == "topic web.md" ||
            fileNameLow.endsWith(" topic web.md") ||
            fileNameLow.endsWith("-topic-web.md")
        ) {
            return true
        }
        return false
    }

    /** True for study notes that belong in the Library (reading packs, notes; excludes vault root, overviews, Reference/ & roadmaps). */
    fun isLibraryNote(note: PrimerNoteMeta): Boolean {
        if (note.folder.isBlank()) return false
        if (note.type.lowercase() in EXCLUDED_TYPES) return false
        if (isCourseOverview(note)) return false
        if (isReferenceNote(note)) return false
        if (isRoadmapNote(note)) return false
        return true
    }

    /** Returns only app-facing library notes (excludes Obsidian vault root, Course Overviews, Reference/, Wiki articles & Roadmap files). */
    fun filterLibraryNotes(notes: List<PrimerNoteMeta>): List<PrimerNoteMeta> =
        notes.filter(::isLibraryNote)

    /** Maps lowercase subject name (both raw and canonical) -> synced Subject Wiki Reference article (`type == "article"`). */
    fun subjectWikiArticles(allNotes: List<PrimerNoteMeta>): Map<String, PrimerNoteMeta> {
        val out = LinkedHashMap<String, PrimerNoteMeta>()
        for (note in allNotes) {
            if (!note.type.equals("article", ignoreCase = true)) continue
            val rawSubj = note.subject.ifBlank { note.title }.trim()
            val key = rawSubj.lowercase()
            if (key.isNotEmpty() && key !in out) {
                out[key] = note
            }
            val canonicalKey = SubjectAliases.canonicalKey(rawSubj)
            if (canonicalKey.isNotEmpty() && canonicalKey !in out) {
                out[canonicalKey] = note
            }
            val titleKey = note.title.trim().lowercase()
            if (titleKey.isNotEmpty() && titleKey !in out) {
                out[titleKey] = note
            }
        }
        return out
    }

    /**
     * Finds the best raw Markdown Topic Web / roadmap note in the vault for [mode]:
     * prefers the per-group `<MODE> Topic Web.md`, then the master `Topic Web Roadmap.md`,
     * then any legacy `<MODE> ROADMAP.md`.
     */
    fun findRoadmapMarkdownNote(
        allNotes: List<PrimerNoteMeta>,
        mode: StudyMode,
    ): PrimerNoteMeta? {
        val modeCode = mode.code.lowercase()
        allNotes.firstOrNull { n ->
            n.title.trim().equals("$modeCode topic web", ignoreCase = true) ||
                n.path.substringAfterLast('/').trim().equals("$modeCode topic web.md", ignoreCase = true)
        }?.let { return it }

        allNotes.firstOrNull { n ->
            n.title.trim().equals("Topic Web Roadmap", ignoreCase = true) ||
                n.path.substringAfterLast('/').trim().equals("Topic Web Roadmap.md", ignoreCase = true)
        }?.let { return it }

        return allNotes.firstOrNull { n ->
            isRoadmapNote(n) && (
                mode.matchesGroup(n.boardGroup) ||
                    n.title.trim().lowercase().startsWith("$modeCode ") ||
                    n.title.trim().lowercase().startsWith("$modeCode-")
                )
        } ?: allNotes.firstOrNull(::isRoadmapNote)
    }

    private val LEVEL_HEADING_RE = Regex("^##\\s+Level\\s+(\\d+)\\b", RegexOption.IGNORE_CASE)

    /**
     * Parses `Topic Web Roadmap.md` (5-column `| Topic | Course | Group | Needs | Pack |`)
     * or a board-group `<MODE> Topic Web.md` (4-column `| Topic | Course | Needs | Pack |`)
     * produced by `QBank App/tools/topic_web.py` in `qbank` main.
     */
    fun parseTopicWebRoadmapMarkdown(
        markdown: String,
        defaultBoardGroup: String = "",
    ): List<TopicWebRoadmapEntry> {
        if (markdown.isBlank()) return emptyList()
        val out = ArrayList<TopicWebRoadmapEntry>()
        var currentLevel = -1
        for (rawLine in markdown.lineSequence()) {
            val line = rawLine.trim()
            val headingMatch = LEVEL_HEADING_RE.find(line)
            if (headingMatch != null) {
                currentLevel = headingMatch.groupValues[1].toIntOrNull() ?: -1
                continue
            }
            if (currentLevel < 0 || !line.startsWith("|")) continue
            val cols = line.trim('|').split('|').map { it.trim() }
            if (cols.size < 4) continue
            val firstLow = cols[0].lowercase()
            if (firstLow == "topic" || firstLow.all { it == '-' || it == ':' || it == ' ' }) continue

            val (rawTopic, rawCourse, group, rawNeeds, rawPack) = if (cols.size >= 5) {
                listOf(cols[0], cols[1], cols[2], cols[3], cols[4])
            } else {
                listOf(cols[0], cols[1], defaultBoardGroup, cols[2], cols[3])
            }
            val cleanedTitle = stripWikilink(rawTopic.replace(Regex("[*_`]"), "")).trim()
            val course = rawCourse.replace(Regex("[*_`]"), "").trim()
            if (cleanedTitle.isEmpty()) continue
            val isOptionalTitle = cleanedTitle.endsWith("(optional)", ignoreCase = true)
            val title = if (isOptionalTitle) {
                cleanedTitle.dropLast("(optional)".length).trim()
            } else {
                cleanedTitle
            }
            if (title.isEmpty()) continue
            val packLow = rawPack.replace(Regex("[*_`]"), "").trim().lowercase()
            val status = when {
                packLow in setOf("yes", "✓", "true", "written") -> TopicWebPackStatus.WRITTEN
                packLow == "optional" || isOptionalTitle -> TopicWebPackStatus.OPTIONAL
                else -> TopicWebPackStatus.PLANNED
            }
            val needs = splitMarkdownNeedsList(rawNeeds)
            out.add(
                TopicWebRoadmapEntry(
                    title = title,
                    subject = course,
                    boardGroup = group.replace(Regex("[*_`]"), "").trim(),
                    globalLevel = currentLevel,
                    needs = needs,
                    status = status,
                ),
            )
        }
        return out
    }

    private fun stripWikilink(raw: String): String {
        var s = raw.trim()
        if (s.startsWith("[[") && s.endsWith("]]")) {
            s = s.substring(2, s.length - 2)
        }
        return s.substringBefore('|').substringBefore('#').trim()
    }

    /**
     * Splits a comma-separated Needs cell while preserving commas inside `[[...]]` links
     * (e.g. `[[Matter, Atomic Structure, Periodicity, and Chemical Bonding]], [[Algebra and Equations]]`).
     */
    private fun splitMarkdownNeedsList(raw: String): List<String> {
        val clean = raw.trim()
        if (clean.isEmpty() || clean.equals("nothing", ignoreCase = true)) return emptyList()
        val parts = ArrayList<String>()
        val buf = StringBuilder()
        var bracketDepth = 0
        var i = 0
        while (i < clean.length) {
            if (i + 1 < clean.length && clean[i] == '[' && clean[i + 1] == '[') {
                bracketDepth++
                buf.append("[[")
                i += 2
            } else if (i + 1 < clean.length && clean[i] == ']' && clean[i + 1] == ']' && bracketDepth > 0) {
                bracketDepth--
                buf.append("]]")
                i += 2
            } else if (clean[i] == ',' && bracketDepth == 0) {
                val item = stripWikilink(buf.toString())
                if (item.isNotEmpty() && !item.endsWith("(not found)", ignoreCase = true)) {
                    parts.add(item)
                }
                buf.clear()
                i++
            } else {
                buf.append(clean[i])
                i++
            }
        }
        if (buf.isNotEmpty()) {
            val item = stripWikilink(buf.toString())
            if (item.isNotEmpty() && !item.endsWith("(not found)", ignoreCase = true)) {
                parts.add(item)
            }
        }
        return parts
    }

    /**
     * Enriches loaded notes with cross-course Topic Web prerequisite levels (matching `topic_web.py:build`)
     * and authoritative `topic-web/order.json` ranks so the app works immediately even on previously synced data.
     */
    fun enrichNotesWithTopicWeb(
        notes: List<PrimerNoteMeta>,
        topicWebOrderByKey: Map<String, Int> = emptyMap(),
    ): List<PrimerNoteMeta> {
        if (notes.isEmpty()) return notes
        val packs = notes.filter { n ->
            isLibraryNote(n) && n.type.lowercase() !in setOf("reviewer", "formula-sheet")
        }
        if (packs.isEmpty()) return notes

        val titles = packs.map { it.title }
        val needsByTitle = LinkedHashMap<String, List<String>>(packs.size)
        for (p in packs) {
            needsByTitle[p.title] = p.needs
        }
        val computedLevels = QBankRepoSyncEngine.computeCrossCourseLevels(titles, needsByTitle)
        val hasAnyNeeds = packs.any { it.needs.isNotEmpty() }

        return notes.map { note ->
            val isPack = isLibraryNote(note) && note.type.lowercase() !in setOf("reviewer", "formula-sheet")
            if (!isPack) {
                note
            } else {
                val key = QBankRepoSyncEngine.normalizeTopicKey(note.title)
                val orderRank = topicWebOrderByKey[key] ?: note.topicWebOrder
                val level = when {
                    hasAnyNeeds -> computedLevels[note.title] ?: note.topicWebLevel.coerceAtLeast(0)
                    note.topicWebLevel >= 0 -> note.topicWebLevel
                    else -> 0
                }
                if (level != note.topicWebLevel || orderRank != note.topicWebOrder) {
                    note.copy(topicWebLevel = level, topicWebOrder = orderRank)
                } else {
                    note
                }
            }
        }
    }

    /**
     * Builds the interactive visual Topic Web Roadmap for the active board exam subject group
     * (`PIPE`, `MESL`, or `MDSP`) using the full cross-course prerequisite graph across all notes
     * plus optional planned/optional entries parsed from `Topic Web Roadmap.md` / `<MODE> Topic Web.md`.
     */
    fun buildTopicWebRoadmap(
        allNotes: List<PrimerNoteMeta>,
        mode: StudyMode,
        packsDone: Set<String>,
        notePositions: Map<String, Float>,
        roadmapEntries: List<TopicWebRoadmapEntry> = emptyList(),
    ): TopicWebRoadmap {
        val enrichedAll = enrichNotesWithTopicWeb(allNotes)
        val allPacks = enrichedAll.filter { n ->
            isLibraryNote(n) && n.type.lowercase() !in setOf("reviewer", "formula-sheet")
        }
        val byNormKey = LinkedHashMap<String, PrimerNoteMeta>(allPacks.size * 2)
        for (p in allPacks) {
            val k = QBankRepoSyncEngine.normalizeTopicKey(p.title)
            if (k.isNotEmpty() && k !in byNormKey) byNormKey[k] = p
        }

        // Map authoritative global levels from Topic Web Roadmap.md when available
        val roadmapLevelByKey = HashMap<String, Int>(roadmapEntries.size * 2)
        for (entry in roadmapEntries) {
            val k = QBankRepoSyncEngine.normalizeTopicKey(entry.title)
            if (k.isNotEmpty() && k !in roadmapLevelByKey) {
                roadmapLevelByKey[k] = entry.globalLevel
            }
        }

        // Count how many downstream written packs depend on each pack
        val unlocksByKey = HashMap<String, Int>(allPacks.size)
        for (p in allPacks) {
            val seen = HashSet<String>()
            for (need in p.needs) {
                val nk = QBankRepoSyncEngine.normalizeTopicKey(need)
                if (nk.isNotEmpty() && seen.add(nk)) {
                    unlocksByKey[nk] = (unlocksByKey[nk] ?: 0) + 1
                }
            }
        }

        val modePacks = allPacks.filter { mode.matchesGroup(it.boardGroup) }
        val modePlannedEntries = roadmapEntries.filter { entry ->
            entry.status != TopicWebPackStatus.WRITTEN &&
                mode.matchesGroup(entry.boardGroup) &&
                QBankRepoSyncEngine.normalizeTopicKey(entry.title) !in byNormKey
        }

        if (modePacks.isEmpty() && modePlannedEntries.isEmpty()) {
            return TopicWebRoadmap(
                mode = mode,
                tiers = emptyList(),
                totalPacks = 0,
                donePacks = 0,
                activeTierIndex = 0,
                nextRecommended = null,
            )
        }

        fun resolvePrerequisites(rawNeeds: List<String>): List<TopicWebPrerequisite> =
            rawNeeds.map { rawNeed ->
                val nk = QBankRepoSyncEngine.normalizeTopicKey(rawNeed)
                val resolved = byNormKey[nk]
                val depGroup = resolved?.boardGroup.orEmpty()
                val isCross = depGroup.isNotBlank() && !mode.matchesGroup(depGroup)
                TopicWebPrerequisite(
                    title = resolved?.title ?: rawNeed.trim(),
                    resolvedNote = resolved,
                    boardGroup = depGroup,
                    isCrossGroup = isCross,
                    isDone = resolved != null && resolved.path in packsDone,
                )
            }

        val writtenNodes = modePacks.map { pack ->
            val isDone = pack.path in packsDone
            val frac = (notePositions[pack.path] ?: 0f).coerceIn(0f, 1f)
            val isInProgress = !isDone && frac > 0.01f
            val prereqs = resolvePrerequisites(pack.needs)
            val sameGroupPrereqs = prereqs.filter { !it.isCrossGroup && it.resolvedNote != null }
            val isReady = !isDone && sameGroupPrereqs.all { it.isDone }
            val packKey = QBankRepoSyncEngine.normalizeTopicKey(pack.title)
            val resolvedLevel = roadmapLevelByKey[packKey] ?: pack.topicWebLevel.coerceAtLeast(0)
            TopicWebNode(
                note = pack,
                globalLevel = resolvedLevel,
                isDone = isDone,
                isInProgress = isInProgress,
                progressFraction = frac,
                isReady = isReady,
                prerequisites = prereqs,
                unlocksCount = unlocksByKey[packKey] ?: 0,
                status = TopicWebPackStatus.WRITTEN,
            )
        }

        val plannedNodes = modePlannedEntries.map { entry ->
            val cleanTitle = entry.title.removeSuffix(" (optional)").trim()
            val canonicalSubj = SubjectAliases.canonicalSubject(entry.subject).ifBlank { entry.subject }
            val prereqs = resolvePrerequisites(entry.needs)
            val syntheticMeta = PrimerNoteMeta(
                path = "planned://${mode.code}/$canonicalSubj/$cleanTitle",
                title = cleanTitle,
                subject = canonicalSubj,
                boardGroup = entry.boardGroup.ifBlank { mode.code },
                semester = "",
                type = if (entry.status == TopicWebPackStatus.OPTIONAL) "optional" else "planned",
                folder = "${entry.boardGroup}/$canonicalSubj",
                needs = entry.needs,
                topicWebLevel = entry.globalLevel,
            )
            TopicWebNode(
                note = syntheticMeta,
                globalLevel = entry.globalLevel.coerceAtLeast(0),
                isDone = false,
                isInProgress = false,
                progressFraction = 0f,
                isReady = false,
                prerequisites = prereqs,
                unlocksCount = 0,
                status = entry.status,
            )
        }

        val allLevels = (writtenNodes.map { it.globalLevel } + plannedNodes.map { it.globalLevel })
            .toSortedSet()
        val writtenByLevel = writtenNodes.groupBy { it.globalLevel }
        val plannedByLevel = plannedNodes.groupBy { it.globalLevel }

        val tiers = allLevels.mapIndexed { idx, level ->
            val sortedWritten = writtenByLevel[level].orEmpty().sortedWith(
                compareBy<TopicWebNode> {
                    if (it.note.topicWebOrder >= 0) it.note.topicWebOrder else Int.MAX_VALUE
                }
                    .thenBy { it.note.subject.lowercase() }
                    .thenBy { it.note.title.lowercase() },
            )
            val sortedPlanned = plannedByLevel[level].orEmpty().sortedWith(
                compareBy<TopicWebNode> { if (it.status == TopicWebPackStatus.PLANNED) 0 else 1 }
                    .thenBy { it.note.subject.lowercase() }
                    .thenBy { it.note.title.lowercase() },
            )
            TopicWebLevelTier(
                globalLevel = level,
                stageNumber = idx + 1,
                nodes = sortedWritten,
                plannedNodes = sortedPlanned,
            )
        }

        val orderedWritten = tiers.flatMap { it.nodes }
        val nextRecommended = orderedWritten.firstOrNull { it.isInProgress }
            ?: orderedWritten.firstOrNull { it.isReady }
            ?: orderedWritten.firstOrNull { !it.isDone }

        val writtenTiers = tiers.filter { it.nodes.isNotEmpty() }
        val activeTierIndex = writtenTiers.indexOfFirst { !it.isComplete }
            .let { if (it >= 0) it else writtenTiers.lastIndex.coerceAtLeast(0) }

        return TopicWebRoadmap(
            mode = mode,
            tiers = tiers,
            totalPacks = orderedWritten.size,
            donePacks = orderedWritten.count { it.isDone },
            activeTierIndex = activeTierIndex,
            nextRecommended = nextRecommended,
            plannedCount = plannedNodes.count { it.status == TopicWebPackStatus.PLANNED },
            optionalCount = plannedNodes.count { it.status == TopicWebPackStatus.OPTIONAL },
        )
    }

    /**
     * Groups Library topics into connected Topic-Web paths by Subject, ordered by `topic_outline.md`
     * while preserving each topic's Topic-Web dependency order from `topic-web/order.json` & `needs:`.
     *
     * When [roadmapEntries] are supplied, unwritten `PLANNED` and `OPTIONAL` topics from the updated
     * Topic Web (and subjects with 0 written packs yet) are merged directly into their Subject's
     * timeline without inflating [SubjectTopicWebGroup.notes] / [SubjectTopicWebGroup.writtenCount].
     */
    fun groupBySubjectTopicWeb(
        notes: List<PrimerNoteMeta>,
        outline: Taxonomy.Outline = Taxonomy.Outline(),
        mode: StudyMode? = null,
        roadmapEntries: List<TopicWebRoadmapEntry> = emptyList(),
        subjectWikiBySubject: Map<String, PrimerNoteMeta> = emptyMap(),
    ): List<SubjectTopicWebGroup> {
        val libNotes = notes.filter { note ->
            isLibraryNote(note) && note.type.lowercase() !in setOf("reviewer", "formula-sheet")
        }

        val writtenTitleKeys = HashSet<String>(libNotes.size * 2)
        for (n in libNotes) {
            val k = QBankRepoSyncEngine.normalizeTopicKey(n.title)
            if (k.isNotEmpty()) writtenTitleKeys.add(k)
        }

        val roadmapLevelByKey = HashMap<String, Int>(roadmapEntries.size * 2)
        for (entry in roadmapEntries) {
            val k = QBankRepoSyncEngine.normalizeTopicKey(entry.title)
            if (k.isNotEmpty() && k !in roadmapLevelByKey) {
                roadmapLevelByKey[k] = entry.globalLevel
            }
        }

        // Canonical subject display name keyed by normalized lowercase subject name
        val canonicalSubject = LinkedHashMap<String, String>()
        val writtenBySubjKey = LinkedHashMap<String, MutableList<PrimerNoteMeta>>()
        val itemsBySubjKey = LinkedHashMap<String, MutableList<SubjectTopicItem>>()

        fun registerSubject(rawName: String): String {
            val clean = SubjectAliases.canonicalSubject(rawName, outline).trim().ifBlank { "General" }
            val key = clean.lowercase()
            if (key !in canonicalSubject) {
                canonicalSubject[key] = outline.bySubjectLower[key]?.name ?: clean
            }
            return key
        }

        for (note in libNotes) {
            val subjName = note.subject.ifBlank { note.folder.ifBlank { "General" } }
            val key = registerSubject(subjName)
            val displaySubj = canonicalSubject[key] ?: subjName
            val normalizedNote = if (note.subject != displaySubj && displaySubj != "General") {
                note.copy(subject = displaySubj)
            } else {
                note
            }
            writtenBySubjKey.getOrPut(key) { ArrayList() }.add(normalizedNote)
            val normKey = QBankRepoSyncEngine.normalizeTopicKey(normalizedNote.title)
            val resolvedLevel = roadmapLevelByKey[normKey] ?: normalizedNote.topicWebLevel
            itemsBySubjKey.getOrPut(key) { ArrayList() }.add(
                SubjectTopicItem(
                    note = if (resolvedLevel != normalizedNote.topicWebLevel) {
                        normalizedNote.copy(topicWebLevel = resolvedLevel)
                    } else {
                        normalizedNote
                    },
                    status = TopicWebPackStatus.WRITTEN,
                    globalLevel = resolvedLevel,
                    needs = normalizedNote.needs,
                ),
            )
        }

        // Merge unwritten (planned / optional) topics from the updated Topic Web
        val seenPlannedKeys = HashSet<String>()
        for (entry in roadmapEntries) {
            if (entry.status == TopicWebPackStatus.WRITTEN) continue
            val cleanTitle = entry.title.removeSuffix(" (optional)").removeSuffix(" (Optional)").trim()
            val normKey = QBankRepoSyncEngine.normalizeTopicKey(cleanTitle)
            if (normKey.isEmpty() || normKey in writtenTitleKeys) continue

            val canonicalEntrySubj = SubjectAliases.canonicalSubject(entry.subject, outline)
            val resolvedGroup = entry.boardGroup.ifBlank {
                outline.groupForSubject(canonicalEntrySubj)
                    ?: SubjectAliases.fallbackBoardGroup(canonicalEntrySubj).orEmpty()
            }
            if (mode != null && resolvedGroup.isNotBlank() && !mode.matchesGroup(resolvedGroup)) {
                continue
            }
            val canonicalEntryKey = canonicalEntrySubj.trim().lowercase()
            if (mode != null && resolvedGroup.isBlank()) {
                // Only include ungrouped planned entry if its subject already exists in this mode's written notes
                if (canonicalEntryKey !in writtenBySubjKey) continue
            }
            if (!seenPlannedKeys.add("$normKey|$canonicalEntryKey")) continue

            val subjName = canonicalEntrySubj.ifBlank { "General" }
            val subjKey = registerSubject(subjName)
            val displaySubj = canonicalSubject[subjKey] ?: subjName
            val syntheticMeta = PrimerNoteMeta(
                path = "planned://${resolvedGroup.ifBlank { mode?.code ?: "ALL" }}/$displaySubj/$cleanTitle",
                title = cleanTitle,
                subject = displaySubj,
                boardGroup = resolvedGroup.ifBlank { mode?.code.orEmpty() },
                semester = "",
                type = if (entry.status == TopicWebPackStatus.OPTIONAL) "optional" else "planned",
                folder = "${resolvedGroup.ifBlank { mode?.code ?: "TopicWeb" }}/$displaySubj",
                needs = entry.needs,
                topicWebLevel = entry.globalLevel,
            )
            itemsBySubjKey.getOrPut(subjKey) { ArrayList() }.add(
                SubjectTopicItem(
                    note = syntheticMeta,
                    status = entry.status,
                    globalLevel = entry.globalLevel,
                    needs = entry.needs,
                ),
            )
        }

        // Surface subjects that have a synced Subject Wiki Reference article in this mode even with 0 packs/planned topics
        if (mode != null && subjectWikiBySubject.isNotEmpty()) {
            val seenWikiPaths = HashSet<String>()
            for ((_, wiki) in subjectWikiBySubject) {
                if (!seenWikiPaths.add(wiki.path)) continue
                val rawSubj = wiki.subject.ifBlank { wiki.title }.trim()
                if (rawSubj.isEmpty()) continue
                val canonicalSubj = SubjectAliases.canonicalSubject(rawSubj, outline)
                val resolvedGroup = wiki.boardGroup.ifBlank {
                    outline.groupForSubject(canonicalSubj)
                        ?: SubjectAliases.fallbackBoardGroup(canonicalSubj).orEmpty()
                }
                if (resolvedGroup.isBlank() || !mode.matchesGroup(resolvedGroup)) continue
                val subjKey = canonicalSubj.lowercase()
                if (subjKey !in itemsBySubjKey) {
                    registerSubject(canonicalSubj)
                    itemsBySubjKey[subjKey] = ArrayList()
                }
            }
        }

        if (itemsBySubjKey.isEmpty()) return emptyList()

        val orderedKeys = itemsBySubjKey.keys.sortedWith(
            compareBy<String> { outline.subjectPosition[it] ?: Int.MAX_VALUE }
                .thenBy { canonicalSubject[it]?.lowercase() ?: it },
        )

        return orderedKeys.map { subjKey ->
            val displayName = canonicalSubject[subjKey] ?: subjKey
            val rawWritten = writtenBySubjKey[subjKey].orEmpty()
            val preSortedWritten = rawWritten.sortedWith(
                compareBy<PrimerNoteMeta> { if (it.topicWebOrder >= 0) it.topicWebOrder else Int.MAX_VALUE }
                    .thenBy { if (it.topicWebLevel >= 0) it.topicWebLevel else Int.MAX_VALUE },
            )
            val orderedWritten = orderByNeedsWithinSubject(preSortedWritten)

            val rawItems = itemsBySubjKey[subjKey].orEmpty()
            val preSortedItems = rawItems.sortedWith(
                compareBy<SubjectTopicItem> { if (it.globalLevel >= 0) it.globalLevel else Int.MAX_VALUE }
                    .thenBy { if (it.note.topicWebOrder >= 0) it.note.topicWebOrder else Int.MAX_VALUE }
                    .thenBy {
                        when (it.status) {
                            TopicWebPackStatus.WRITTEN -> 0
                            TopicWebPackStatus.PLANNED -> 1
                            TopicWebPackStatus.OPTIONAL -> 2
                        }
                    }
                    .thenBy { it.note.title.lowercase() },
            )
            val orderedItems = orderItemsByNeedsWithinSubject(preSortedItems)

            SubjectTopicWebGroup(
                subject = displayName,
                notes = orderedWritten,
                items = orderedItems,
                plannedCount = orderedItems.count { it.status == TopicWebPackStatus.PLANNED },
                optionalCount = orderedItems.count { it.status == TopicWebPackStatus.OPTIONAL },
            )
        }
    }

    /**
     * Cycle-safe topological sort placing prerequisite reading packs (`needs`) ahead of dependents
     * while preserving each note's Topic-Web input order as tiebreaker.
     */
    private fun orderByNeedsWithinSubject(notes: List<PrimerNoteMeta>): List<PrimerNoteMeta> {
        if (notes.size <= 1) return notes
        val indexByTitle = HashMap<String, Int>(notes.size * 2)
        notes.forEachIndexed { idx, note ->
            val key = QBankRepoSyncEngine.normalizeTopicKey(note.title)
            if (key.isNotEmpty() && key !in indexByTitle) indexByTitle[key] = idx
        }
        val adj = Array(notes.size) { mutableListOf<Int>() }
        val inDeg = IntArray(notes.size)
        notes.forEachIndexed { idx, note ->
            val seen = HashSet<Int>()
            for (need in note.needs) {
                val depIdx = indexByTitle[QBankRepoSyncEngine.normalizeTopicKey(need)] ?: continue
                if (depIdx != idx && seen.add(depIdx)) {
                    adj[depIdx].add(idx)
                    inDeg[idx]++
                }
            }
        }
        val ready = java.util.PriorityQueue<Int>()
        for (i in notes.indices) {
            if (inDeg[i] == 0) ready.add(i)
        }
        val result = ArrayList<PrimerNoteMeta>(notes.size)
        val emitted = BooleanArray(notes.size)
        while (ready.isNotEmpty()) {
            val u = ready.poll() ?: break
            emitted[u] = true
            result.add(notes[u])
            for (v in adj[u]) {
                inDeg[v]--
                if (inDeg[v] == 0) ready.add(v)
            }
        }
        if (result.size < notes.size) {
            for (i in notes.indices) {
                if (!emitted[i]) result.add(notes[i])
            }
        }
        return result
    }

    private fun orderItemsByNeedsWithinSubject(items: List<SubjectTopicItem>): List<SubjectTopicItem> {
        if (items.size <= 1) return items
        val indexByTitle = HashMap<String, Int>(items.size * 2)
        items.forEachIndexed { idx, item ->
            val key = QBankRepoSyncEngine.normalizeTopicKey(item.note.title)
            if (key.isNotEmpty() && key !in indexByTitle) indexByTitle[key] = idx
        }
        val adj = Array(items.size) { mutableListOf<Int>() }
        val inDeg = IntArray(items.size)
        items.forEachIndexed { idx, item ->
            val seen = HashSet<Int>()
            for (need in item.needs) {
                val depIdx = indexByTitle[QBankRepoSyncEngine.normalizeTopicKey(need)] ?: continue
                if (depIdx != idx && seen.add(depIdx)) {
                    adj[depIdx].add(idx)
                    inDeg[idx]++
                }
            }
        }
        val ready = java.util.PriorityQueue<Int>()
        for (i in items.indices) {
            if (inDeg[i] == 0) ready.add(i)
        }
        val result = ArrayList<SubjectTopicItem>(items.size)
        val emitted = BooleanArray(items.size)
        while (ready.isNotEmpty()) {
            val u = ready.poll() ?: break
            emitted[u] = true
            result.add(items[u])
            for (v in adj[u]) {
                inDeg[v]--
                if (inDeg[v] == 0) ready.add(v)
            }
        }
        if (result.size < items.size) {
            for (i in items.indices) {
                if (!emitted[i]) result.add(items[i])
            }
        }
        return result
    }

    /**
     * Fills in blank `semester` values on subject-folder notes using sibling notes in the same folder or subject.
     */
    fun backfillMissingSemesters(notes: List<PrimerNoteMeta>): List<PrimerNoteMeta> {
        val semesterByFolder = HashMap<String, String>()
        val semesterBySubject = HashMap<String, String>()
        for (note in notes) {
            val sem = note.semester.trim()
            if (sem.isEmpty()) continue
            if (note.folder.isNotBlank() && note.folder !in semesterByFolder) {
                semesterByFolder[note.folder] = sem
            }
            if (note.subject.isNotBlank() && note.subject !in semesterBySubject) {
                semesterBySubject[note.subject] = sem
            }
        }
        return notes.map { note ->
            if (note.semester.isNotBlank() || !isLibraryNote(note)) {
                note
            } else {
                val inferred = semesterByFolder[note.folder]
                    ?: semesterBySubject[note.subject]
                    ?: ""
                if (inferred.isNotBlank()) note.copy(semester = inferred) else note
            }
        }
    }

    fun extractYearLabel(semester: String): String {
        val trimmed = semester.trim()
        if (trimmed.isEmpty()) return ""
        YEAR_REGEX.find(trimmed)?.let { match ->
            return "${match.groupValues[1].lowercase()} Year"
        }
        return when {
            trimmed.startsWith("1") -> "1st Year"
            trimmed.startsWith("2") -> "2nd Year"
            trimmed.startsWith("3") -> "3rd Year"
            trimmed.startsWith("4") -> "4th Year"
            trimmed.startsWith("5") -> "5th Year"
            else -> ""
        }
    }

    fun yearSortOrder(yearLabel: String): Int {
        val s = yearLabel.trim().lowercase()
        return when {
            s.startsWith("1") -> 1
            s.startsWith("2") -> 2
            s.startsWith("3") -> 3
            s.startsWith("4") -> 4
            s.startsWith("5") -> 5
            else -> 9
        }
    }

    /** Legacy year grouping kept for backwards compatibility with existing callers/tests. */
    fun groupByYear(
        allNotes: List<PrimerNoteMeta>,
        filteredNotes: List<PrimerNoteMeta> = allNotes,
    ): List<YearGroup> {
        val normalizedAll = backfillMissingSemesters(allNotes)
        val semByPath = normalizedAll.associate { it.path to it.semester }
        val libFiltered = filteredNotes
            .filter(::isLibraryNote)
            .map { note ->
                val resolvedSem = note.semester.ifBlank { semByPath[note.path].orEmpty() }
                if (resolvedSem != note.semester) note.copy(semester = resolvedSem) else note
            }

        return libFiltered
            .groupBy { extractYearLabel(it.semester).ifBlank { "Other" } }
            .toList()
            .sortedBy { (year, _) -> yearSortOrder(year) }
            .map { (year, yearNotes) ->
                val courses = yearNotes
                    .groupBy { it.subject.ifBlank { "General" } }
                    .map { (subject, subjectNotes) ->
                        CourseGroup(subject = subject, notes = subjectNotes)
                    }
                YearGroup(yearLabel = year, courses = courses)
            }
    }
}
