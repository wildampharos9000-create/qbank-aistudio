package com.example.domain

/**
 * Pure filtering, topic-tree selection, counting, and queue dealing/redealing logic for
 * SavedReviewSet (Phases 2 and 3). Kept Android-free for fast JVM unit testing.
 */
object ReviewSetEngine {

    /** Stable key for a [TopicNode] based on its full outline path. */
    fun nodeKey(node: TopicNode): String = node.path.joinToString("|")

    /** Maps every node key in [tree] to its parent key (or null for root subject areas). */
    fun buildParentMap(tree: List<TopicNode>): Map<String, String?> {
        val out = LinkedHashMap<String, String?>()
        fun walk(nodes: List<TopicNode>, parent: String?) {
            for (n in nodes) {
                val k = nodeKey(n)
                out[k] = parent
                walk(n.children, k)
            }
        }
        walk(tree, null)
        return out
    }

    /**
     * Expands a saved key set so any checked parent automatically includes all of its
     * descendants, while pruning keys that no longer exist in [tree].
     */
    fun normalizeSelection(tree: List<TopicNode>, rawKeys: Collection<String>): Set<String> {
        val live = HashSet<String>()
        fun collectLive(nodes: List<TopicNode>) {
            for (n in nodes) {
                live.add(nodeKey(n))
                collectLive(n.children)
            }
        }
        collectLive(tree)

        val pruned = Taxonomy.upgradeKeys(tree, rawKeys).filterTo(HashSet()) { it in live }
        val expanded = LinkedHashSet<String>()
        fun addSubtree(n: TopicNode) {
            expanded.add(nodeKey(n))
            for (c in n.children) addSubtree(c)
        }
        fun walk(nodes: List<TopicNode>) {
            for (n in nodes) {
                val k = nodeKey(n)
                if (k in pruned) addSubtree(n) else walk(n.children)
            }
        }
        walk(tree)
        return expanded
    }

    /**
     * Toggles [node] on or off in [selected], propagating downward to all descendants and
     * clearing ancestors when unchecking (matching `views.js` `setSubtree`).
     */
    fun toggleSubtree(
        node: TopicNode,
        checked: Boolean,
        selected: Set<String>,
        parentMap: Map<String, String?>,
    ): Set<String> {
        val next = LinkedHashSet(selected)
        fun walk(n: TopicNode) {
            val k = nodeKey(n)
            if (checked) next.add(k) else next.remove(k)
            for (c in n.children) walk(c)
        }
        walk(node)
        if (!checked) {
            var p = parentMap[nodeKey(node)]
            while (p != null) {
                next.remove(p)
                p = parentMap[p]
            }
        }
        return next
    }

    enum class CheckState { OFF, MIXED, ON }

    /** Computes ON / MIXED / OFF state for [node] against [selected]. */
    fun nodeCheckState(node: TopicNode, selected: Set<String>): CheckState {
        if (node.children.isEmpty()) {
            return if (nodeKey(node) in selected) CheckState.ON else CheckState.OFF
        }
        var total = 1
        var on = if (nodeKey(node) in selected) 1 else 0
        fun walk(list: List<TopicNode>) {
            for (c in list) {
                total++
                if (nodeKey(c) in selected) on++
                walk(c.children)
            }
        }
        walk(node.children)
        return when {
            on == 0 -> CheckState.OFF
            on == total -> CheckState.ON
            else -> CheckState.MIXED
        }
    }

    /** Union of card IDs owned by every checked node in [tree]. */
    fun selectedCardIds(tree: List<TopicNode>, selected: Set<String>): Set<String> {
        val out = LinkedHashSet<String>()
        fun walk(list: List<TopicNode>) {
            for (n in list) {
                if (nodeKey(n) in selected) {
                    out.addAll(n.cardIds)
                } else {
                    walk(n.children)
                }
            }
        }
        walk(tree)
        return out
    }

    /**
     * Counts how many unique cards in [eligibleIds] sit under each node of [tree].
     * Used for live counts in the Set Editor tree picker.
     */
    fun countEligibleByNode(tree: List<TopicNode>, eligibleIds: Set<String>): Map<String, Int> {
        val out = HashMap<String, Int>()
        fun walk(nodes: List<TopicNode>) {
            for (n in nodes) {
                val count = n.cardIds.count { it in eligibleIds }
                out[nodeKey(n)] = count
                walk(n.children)
            }
        }
        walk(tree)
        return out
    }

    /**
     * Human-readable summary of the highest picked levels in [selected], e.g.
     * `"Thermodynamics 1 › First Law, Machine Design 1"`.
     */
    fun summarizeTaxSelection(selected: Collection<String>): String {
        if (selected.isEmpty()) return ""
        val set = selected.toSet()
        val topPicked = mutableListOf<String>()
        for (k in selected) {
            val sep = k.lastIndexOf('|')
            val parent = if (sep > 0) k.substring(0, sep) else null
            if (parent != null && parent in set) continue
            topPicked.add(k.replace("|", " › "))
        }
        return when {
            topPicked.size > 2 -> "${topPicked[0]}, ${topPicked[1]} and ${topPicked.size - 2} more"
            else -> topPicked.joinToString(", ")
        }
    }

    /**
     * Returns all cards matching [set].
     *
     * - When `set.cardIds` is non-null, starts from that fixed list (preserving order) and applies
     *   any active narrowing filters.
     * - When `set.taxSel` is non-empty, requires cards to belong to at least one picked tree node.
     * - When [excludeHidden] is true (e.g. when dealing a study session), skips suspended/buried cards.
     */
    fun matchingCards(
        set: SavedReviewSet,
        allCards: List<QuestionCard>,
        cardsById: Map<String, QuestionCard>,
        topicTree: List<TopicNode>,
        srsMap: Map<String, SrsState>,
        attemptMap: Map<String, AttemptSummary>,
        bookmarks: Set<String>,
        now: Long = System.currentTimeMillis(),
        excludeHidden: Boolean = false,
        ignoreTaxSelection: Boolean = false,
    ): List<QuestionCard> {
        val base: List<QuestionCard> = if (set.cardIds != null) {
            set.cardIds.mapNotNull { cardsById[it] }
        } else {
            allCards
        }

        val taxCardIds: Set<String>? = if (!ignoreTaxSelection && set.taxSel.isNotEmpty()) {
            val normalized = normalizeSelection(topicTree, set.taxSel)
            selectedCardIds(topicTree, normalized)
        } else {
            null
        }

        return base.filter { c ->
            if (excludeHidden && SpacedRepetitionEngine.isHidden(srsMap[c.id], now)) return@filter false
            if (taxCardIds != null && c.id !in taxCardIds) return@filter false
            if (set.boardGroup != null && !c.group.equals(set.boardGroup, ignoreCase = true)) return@filter false
            if (set.subjectArea != null && !c.subjectArea.equals(set.subjectArea, ignoreCase = true)) return@filter false
            if (!set.topic.isNullOrBlank() && !c.topic.contains(set.topic, ignoreCase = true)) return@filter false
            if (c.isMcq && !set.includeMcq) return@filter false
            if (!c.isMcq && !set.includeOpen) return@filter false
            if (set.bookmarksOnly && c.id !in bookmarks) return@filter false
            if (set.mistakesOnly) {
                val att = attemptMap[c.id]
                if (att == null || att.lastCorrect) return@filter false
            }
            val isWarned = c.warningHeadline != null
            if (isWarned) {
                set.includeWarned
            } else {
                when (c.status) {
                    "confirmed" -> set.includeVerified
                    "unchecked" -> set.includeSourceOnly
                    else -> set.includeSourceOnly || set.includeWarned
                }
            }
        }
    }

    data class SetCounts(
        val total: Int,
        val due: Int,
        val fresh: Int,
    )

    fun countSet(
        matching: List<QuestionCard>,
        srsMap: Map<String, SrsState>,
        now: Long = System.currentTimeMillis(),
    ): SetCounts {
        var due = 0
        var fresh = 0
        for (c in matching) {
            val s = srsMap[c.id]
            if (SpacedRepetitionEngine.isHidden(s, now)) continue
            if (SpacedRepetitionEngine.isNew(s)) fresh++
            else if (SpacedRepetitionEngine.isDue(s, now)) due++
        }
        return SetCounts(total = matching.size, due = due, fresh = fresh)
    }

    /**
     * Deals a fresh session queue for [set]: due cards first (soonest due first, up to `maxRev`),
     * then unseen new cards (up to `maxNew`), and if neither is available (e.g. all cards were
     * recently studied), falls back to the remaining matching non-hidden cards so the user can
     * still practice the set on demand.
     */
    fun dealQueue(
        set: SavedReviewSet,
        matching: List<QuestionCard>,
        srsMap: Map<String, SrsState>,
        now: Long = System.currentTimeMillis(),
        shuffleOthers: Boolean = true,
    ): List<String> {
        val visible = matching.filter { !SpacedRepetitionEngine.isHidden(srsMap[it.id], now) }
        val pool = visible.ifEmpty { matching }
        if (pool.isEmpty()) return emptyList()

        val due = pool.filter { SpacedRepetitionEngine.isDue(srsMap[it.id], now) }
            .sortedBy { srsMap[it.id]?.due ?: 0L }
            .map { it.id }
        val freshRaw = pool.filter { SpacedRepetitionEngine.isNew(srsMap[it.id]) }.map { it.id }
        val fresh = if (shuffleOthers) freshRaw.shuffled() else freshRaw

        // For fixed card lists, keep the entire matching list available up to generous limits
        // unless the user narrowed maxNew/maxRev.
        val revCap = set.maxRev.coerceAtLeast(0)
        val newCap = if (set.cardIds != null) maxOf(set.maxNew, pool.size) else set.maxNew.coerceAtLeast(0)

        val primary = due.take(revCap) + fresh.take(newCap)
        if (primary.isNotEmpty()) return primary

        // Fallback: all cards are already scheduled in the future; deal them so "Start" always works.
        val rest = pool.map { it.id }
        val ordered = if (shuffleOthers) rest.shuffled() else rest
        return ordered.take(maxOf(25, set.maxNew))
    }

    /**
     * Keeps already-answered cards (`runQueue.take(runIndex)`) and `runResults`, and redeals
     * the remaining unreviewed portion from [matching]. Matches `redealRest` in `views.js`.
     */
    fun redealRest(
        set: SavedReviewSet,
        matching: List<QuestionCard>,
        srsMap: Map<String, SrsState>,
        now: Long = System.currentTimeMillis(),
        shuffleOthers: Boolean = true,
    ): SavedReviewSet {
        val safeIdx = set.runIndex.coerceIn(0, set.runQueue.size)
        val done = set.runQueue.take(safeIdx)
        val doneSet = done.toHashSet()
        val remainingMatching = matching.filter { it.id !in doneSet }
        val tail = dealQueue(set, remainingMatching, srsMap, now, shuffleOthers)
        return set.copy(
            runQueue = done + tail,
            runIndex = done.size,
        )
    }

    /** Short plain-language description of what a set contains. */
    fun describeSet(set: SavedReviewSet): String {
        val bits = mutableListOf<String>()
        val taxDesc = summarizeTaxSelection(set.taxSel)
        if (taxDesc.isNotEmpty()) bits.add(taxDesc)
        if (set.boardGroup != null) bits.add(set.boardGroup)
        if (set.subjectArea != null) bits.add(set.subjectArea)
        if (!set.topic.isNullOrBlank()) bits.add(set.topic)
        if (set.cardIds != null) bits.add("${set.cardIds.size} picked cards")
        if (bits.isEmpty()) bits.add("All subjects")
        if (!set.includeMcq && set.includeOpen) bits.add("Problem-solving only")
        if (!set.includeOpen && set.includeMcq) bits.add("Multiple choice only")
        if (set.bookmarksOnly) bits.add("Bookmarks only")
        if (set.mistakesOnly) bits.add("Mistakes only")
        if (set.includeVerified && !set.includeSourceOnly && !set.includeWarned) bits.add("Fact-verified")
        return bits.joinToString(" · ")
    }
}
