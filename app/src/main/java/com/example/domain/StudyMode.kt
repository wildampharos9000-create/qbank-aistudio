package com.example.domain

/**
 * Focused board-exam study modes selectable from the Today screen.
 * Each mode carries its own default color palette and scopes every tab
 * (Today, Library, Review, Drill, Cards, Search) to that board group.
 */
enum class StudyMode(
    val code: String,
    val label: String,
    val fullName: String,
    val defaultPalette: PaletteOption,
) {
    PIPE(
        code = "PIPE",
        label = "PIPE",
        fullName = "Power & Industrial Plant",
        defaultPalette = PaletteOption.CORAL,
    ),
    MESL(
        code = "MESL",
        label = "MESL",
        fullName = "Math, Econ & Laws",
        defaultPalette = PaletteOption.COBALT,
    ),
    MDSP(
        code = "MDSP",
        label = "MDSP",
        fullName = "Machine Design & Shop",
        defaultPalette = PaletteOption.SAGE,
    );

    fun matchesGroup(group: String?): Boolean =
        group != null && group.trim().equals(code, ignoreCase = true)

    companion object {
        fun fromCode(code: String?): StudyMode =
            entries.firstOrNull { it.code.equals(code?.trim(), ignoreCase = true) } ?: PIPE
    }
}

/**
 * Pure Kotlin content-scoping helpers so selecting a [StudyMode] filters out
 * other modes' subjects, cards, notes, reading packs, drills, sets, and recents
 * without ever mutating or deleting stored Room study progress.
 */
object StudyModeScope {

    fun filterCards(cards: List<QuestionCard>, mode: StudyMode): List<QuestionCard> =
        cards.filter { mode.matchesGroup(it.group) }

    fun filterNotes(notes: List<PrimerNoteMeta>, mode: StudyMode): List<PrimerNoteMeta> =
        notes.filter { mode.matchesGroup(it.boardGroup) }

    /**
     * Resolves a drill pack's board group (explicit field first, then topic outline fallback).
     * Packs belonging to another board group are excluded; universal packs with no board group
     * (such as Units and Dimensions) stay available in every mode.
     */
    fun resolveDrillPackGroup(pack: DrillPack, outline: Taxonomy.Outline): String {
        val explicit = pack.boardGroup.trim().uppercase()
        if (explicit in Taxonomy.BOARD_GROUPS) return explicit
        outline.groupForSubject(pack.subject)?.let { resolved ->
            val upper = resolved.trim().uppercase()
            if (upper in Taxonomy.BOARD_GROUPS) return upper
        }
        return explicit
    }

    fun filterDrillPacks(
        packs: List<DrillPack>,
        outline: Taxonomy.Outline,
        mode: StudyMode,
    ): List<DrillPack> = packs.filter { pack ->
        val group = resolveDrillPackGroup(pack, outline)
        group.isBlank() || mode.matchesGroup(group)
    }

    fun filterSavedSections(
        sections: List<SavedNoteSection>,
        modeNotePaths: Set<String>,
    ): List<SavedNoteSection> = sections.filter { it.path in modeNotePaths }

    /**
     * Keeps saved card sets that belong to [mode] or are mode-agnostic (e.g. a generic
     * "Bookmarked" filter set), hiding sets explicitly targeting another board group.
     */
    fun filterReviewSets(
        sets: List<SavedReviewSet>,
        mode: StudyMode,
        cardsById: Map<String, QuestionCard>,
        outline: Taxonomy.Outline,
    ): List<SavedReviewSet> = sets.filter { set ->
        reviewSetMatchesMode(set, mode, cardsById, outline)
    }

    fun reviewSetMatchesMode(
        set: SavedReviewSet,
        mode: StudyMode,
        cardsById: Map<String, QuestionCard>,
        outline: Taxonomy.Outline,
    ): Boolean {
        val explicitGroup = set.boardGroup?.trim()
        if (!explicitGroup.isNullOrEmpty()) {
            return mode.matchesGroup(explicitGroup)
        }
        if (set.taxSel.isNotEmpty()) {
            val topGroups = set.taxSel.mapNotNull { key ->
                key.substringBefore('|').trim().uppercase().takeIf { it in Taxonomy.BOARD_GROUPS }
            }
            if (topGroups.isNotEmpty()) {
                return topGroups.any { mode.matchesGroup(it) }
            }
        }
        val fixedIds = set.cardIds
        if (fixedIds != null) {
            if (fixedIds.isEmpty()) return false
            return fixedIds.any { id ->
                val card = cardsById[id]
                card != null && mode.matchesGroup(card.group)
            }
        }
        val subj = set.subjectArea?.trim()
        if (!subj.isNullOrEmpty()) {
            val resolved = outline.groupForSubject(subj)
            if (resolved != null) return mode.matchesGroup(resolved)
        }
        return true
    }

    /**
     * Keeps custom drill sets whose chosen topics belong to [mode] (or universal/unmapped topics),
     * filtering out drill sets targeting only other board groups.
     */
    fun filterDrillSets(
        sets: List<SavedDrillSet>,
        mode: StudyMode,
        allPacks: List<DrillPack>,
        outline: Taxonomy.Outline,
    ): List<SavedDrillSet> {
        val packGroupBySubject = HashMap<String, String>()
        for (p in allPacks) {
            val g = resolveDrillPackGroup(p, outline)
            if (g.isNotBlank() && p.subject.isNotBlank()) {
                packGroupBySubject.putIfAbsent(p.subject.trim().lowercase(), g)
            }
        }
        return sets.filter { set ->
            if (set.topicIds.isEmpty()) return@filter true
            val resolvedGroups = set.topicIds.mapNotNull { tid ->
                val subject = tid.substringBefore('>').trim()
                if (subject.isEmpty()) return@mapNotNull null
                val fromOutline = outline.groupForSubject(subject)?.uppercase()
                val fromPack = packGroupBySubject[subject.lowercase()]
                (fromOutline ?: fromPack)?.takeIf { it in Taxonomy.BOARD_GROUPS }
            }
            resolvedGroups.isEmpty() || resolvedGroups.any { mode.matchesGroup(it) }
        }
    }

    /**
     * Filters Today's "Pick up where you left off" entries to items in [mode].
     */
    fun filterRecents(
        recents: List<RecentEntry>,
        mode: StudyMode,
        cardsById: Map<String, QuestionCard>,
        notesByPath: Map<String, PrimerNoteMeta>,
        packsById: Map<String, DrillPack>,
        outline: Taxonomy.Outline,
        visibleReviewSetIds: Set<String>,
        visibleDrillSetIds: Set<String>,
    ): List<RecentEntry> = recents.filter { entry ->
        when (entry.targetType) {
            "question" -> {
                val card = cardsById[entry.targetId]
                card != null && mode.matchesGroup(card.group)
            }
            "note" -> {
                val note = notesByPath[entry.targetId]
                note != null && mode.matchesGroup(note.boardGroup)
            }
            "drill" -> {
                if (entry.targetId == BankDrillItem.BANK_DRILL_ID) {
                    val titleUpper = entry.title.uppercase()
                    val otherModes = StudyMode.entries.filter { it != mode }
                    otherModes.none { other -> titleUpper.startsWith("${other.code} ") || titleUpper.startsWith("${other.code}·") }
                } else {
                    val pack = packsById[entry.targetId] ?: return@filter false
                    val g = resolveDrillPackGroup(pack, outline)
                    g.isBlank() || mode.matchesGroup(g)
                }
            }
            "set" -> entry.targetId in visibleReviewSetIds
            "drill_set" -> entry.targetId in visibleDrillSetIds
            "topic" -> {
                val rootGroup = entry.targetId.substringBefore('|').trim()
                mode.matchesGroup(rootGroup)
            }
            else -> true
        }
    }
}
