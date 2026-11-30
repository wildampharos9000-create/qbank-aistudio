package com.example.domain

/**
 * Pure Kotlin filing-picker logic and bulk topic-rename edit builder (Phase 5).
 * Kept Android-free for fast JVM unit tests.
 */
object FiledUnder {

    const val MAX_SUBSUBTOPICS = 5

    data class FilingValue(
        val subjectArea: String = "",
        val topic: String = "",
        val subtopic: String = "",
        val subsubtopics: List<String> = emptyList(),
    ) {
        val subsubtopicJoined: String get() = subsubtopics.joinToString("; ")
    }

    data class SubjectGroupSection(
        val group: String,
        val subjects: List<String>,
    )

    /** Card type options matching `CardQuery.typeKey` and bank conventions. */
    enum class CardTypeOption(val label: String, val storedValue: String, val queryKey: String) {
        MCQ("Multiple choice", "Theory", "mcq"),
        PROBLEM("Problem", "Problem", "problem"),
        IDENTIFICATION("Identification", "Direct", "direct");

        companion object {
            fun fromCard(card: QuestionCard): CardTypeOption = when (CardQuery.typeKey(card)) {
                "problem" -> PROBLEM
                "direct" -> IDENTIFICATION
                "mcq" -> MCQ
                else -> if (card.choices.isNotEmpty()) MCQ else IDENTIFICATION
            }

            fun fromRawType(raw: String): CardTypeOption? {
                val t = raw.trim()
                return when {
                    t.isEmpty() -> null
                    Regex("problem|solv|comput", RegexOption.IGNORE_CASE).containsMatchIn(t) -> PROBLEM
                    Regex("direct|ident", RegexOption.IGNORE_CASE).containsMatchIn(t) -> IDENTIFICATION
                    Regex("theory|mcq|multiple", RegexOption.IGNORE_CASE).containsMatchIn(t) -> MCQ
                    else -> null
                }
            }
        }
    }

    /**
     * Merges [outline] subjects and card-present subjects from [tree], grouped under
     * MESL, PIPE, and MDSP headings in outline order. Never invents new board groups.
     */
    fun subjectSections(outline: Taxonomy.Outline, tree: List<TopicNode>): List<SubjectGroupSection> {
        val byGroup = LinkedHashMap<String, MutableList<String>>()
        val seen = LinkedHashSet<String>()
        for (g in Taxonomy.BOARD_GROUPS) byGroup[g] = mutableListOf()

        for (s in outline.subjects) {
            val g = if (s.group in Taxonomy.BOARD_GROUPS) s.group else continue
            if (seen.add(s.name.lowercase())) {
                byGroup.getOrPut(g) { mutableListOf() }.add(s.name)
            }
        }
        for (groupNode in tree) {
            val g = if (groupNode.name in Taxonomy.BOARD_GROUPS) groupNode.name else continue
            for (subjNode in groupNode.children) {
                if (seen.add(subjNode.name.lowercase())) {
                    byGroup.getOrPut(g) { mutableListOf() }.add(subjNode.name)
                }
            }
        }
        return Taxonomy.BOARD_GROUPS.mapNotNull { g ->
            val items = byGroup[g].orEmpty()
            if (items.isEmpty()) null else SubjectGroupSection(g, items)
        }
    }

    /** Merged topics for [subject] in outline order, followed by any card-only topics. */
    fun topicsFor(subject: String, outline: Taxonomy.Outline, tree: List<TopicNode>): List<String> {
        if (subject.isBlank()) return emptyList()
        val seen = LinkedHashSet<String>()
        val out = mutableListOf<String>()
        outline.bySubjectLower[subject.trim().lowercase()]?.topics?.forEach { t ->
            if (seen.add(t.lowercase())) out.add(t)
        }
        val subjNode = findSubjectNode(tree, subject)
        subjNode?.children?.forEach { tNode ->
            if (seen.add(tNode.name.lowercase())) out.add(tNode.name)
        }
        return out
    }

    /** Merged subtopics for ([subject], [topic]) in outline order, followed by card-only ones. */
    fun subtopicsFor(
        subject: String,
        topic: String,
        outline: Taxonomy.Outline,
        tree: List<TopicNode>,
    ): List<String> {
        if (subject.isBlank() || topic.isBlank()) return emptyList()
        val seen = LinkedHashSet<String>()
        val out = mutableListOf<String>()
        val subjOutline = outline.bySubjectLower[subject.trim().lowercase()]
        subjOutline?.subtopicsByTopic?.entries
            ?.firstOrNull { it.key.equals(topic.trim(), ignoreCase = true) }
            ?.value
            ?.forEach { st -> if (seen.add(st.lowercase())) out.add(st) }

        val topicNode = findSubjectNode(tree, subject)
            ?.children
            ?.firstOrNull { it.name.equals(topic.trim(), ignoreCase = true) }
        topicNode?.children?.forEach { stNode ->
            if (seen.add(stNode.name.lowercase())) out.add(stNode.name)
        }
        return out
    }

    /** Merged sub-subtopics for ([subject], [topic], [subtopic]) in outline order + card-only. */
    fun subsubtopicsFor(
        subject: String,
        topic: String,
        subtopic: String,
        outline: Taxonomy.Outline,
        tree: List<TopicNode>,
    ): List<String> {
        if (subject.isBlank() || topic.isBlank() || subtopic.isBlank()) return emptyList()
        val seen = LinkedHashSet<String>()
        val out = mutableListOf<String>()
        val subjOutline = outline.bySubjectLower[subject.trim().lowercase()]
        subjOutline?.subsubtopicsBySubtopic?.entries
            ?.firstOrNull {
                it.key.first.equals(topic.trim(), ignoreCase = true) &&
                    it.key.second.equals(subtopic.trim(), ignoreCase = true)
            }
            ?.value
            ?.forEach { ss -> if (seen.add(ss.lowercase())) out.add(ss) }

        val subNode = findSubjectNode(tree, subject)
            ?.children
            ?.firstOrNull { it.name.equals(topic.trim(), ignoreCase = true) }
            ?.children
            ?.firstOrNull { it.name.equals(subtopic.trim(), ignoreCase = true) }
        subNode?.children?.forEach { ssNode ->
            if (seen.add(ssNode.name.lowercase())) out.add(ssNode.name)
        }
        return out
    }

    /**
     * Updates Subject and clears lower levels unless the old value also exists under the new parent.
     */
    fun selectSubject(
        current: FilingValue,
        newSubject: String,
        outline: Taxonomy.Outline,
        tree: List<TopicNode>,
    ): FilingValue {
        val cleanSubj = newSubject.trim()
        if (cleanSubj.equals(current.subjectArea.trim(), ignoreCase = true)) {
            return current.copy(subjectArea = cleanSubj)
        }
        val validTopics = topicsFor(cleanSubj, outline, tree)
        val keptTopic = validTopics.firstOrNull { it.equals(current.topic.trim(), ignoreCase = true) } ?: ""
        if (keptTopic.isEmpty()) {
            return FilingValue(subjectArea = cleanSubj)
        }
        val validSubs = subtopicsFor(cleanSubj, keptTopic, outline, tree)
        val keptSub = validSubs.firstOrNull { it.equals(current.subtopic.trim(), ignoreCase = true) } ?: ""
        if (keptSub.isEmpty()) {
            return FilingValue(subjectArea = cleanSubj, topic = keptTopic)
        }
        val validSubsubs = subsubtopicsFor(cleanSubj, keptTopic, keptSub, outline, tree)
        val keptSubsubs = current.subsubtopics.mapNotNull { existing ->
            validSubsubs.firstOrNull { it.equals(existing.trim(), ignoreCase = true) }
        }.take(MAX_SUBSUBTOPICS)
        return FilingValue(
            subjectArea = cleanSubj,
            topic = keptTopic,
            subtopic = keptSub,
            subsubtopics = keptSubsubs,
        )
    }

    /**
     * Updates Topic and clears Subtopic / Sub-subtopics unless the old value also exists under the new parent.
     */
    fun selectTopic(
        current: FilingValue,
        newTopic: String,
        outline: Taxonomy.Outline,
        tree: List<TopicNode>,
    ): FilingValue {
        val cleanTopic = newTopic.trim()
        if (cleanTopic.equals(current.topic.trim(), ignoreCase = true)) {
            return current.copy(topic = cleanTopic)
        }
        if (cleanTopic.isEmpty()) {
            return current.copy(topic = "", subtopic = "", subsubtopics = emptyList())
        }
        val validSubs = subtopicsFor(current.subjectArea, cleanTopic, outline, tree)
        val keptSub = validSubs.firstOrNull { it.equals(current.subtopic.trim(), ignoreCase = true) } ?: ""
        if (keptSub.isEmpty()) {
            return current.copy(topic = cleanTopic, subtopic = "", subsubtopics = emptyList())
        }
        val validSubsubs = subsubtopicsFor(current.subjectArea, cleanTopic, keptSub, outline, tree)
        val keptSubsubs = current.subsubtopics.mapNotNull { existing ->
            validSubsubs.firstOrNull { it.equals(existing.trim(), ignoreCase = true) }
        }.take(MAX_SUBSUBTOPICS)
        return current.copy(topic = cleanTopic, subtopic = keptSub, subsubtopics = keptSubsubs)
    }

    /**
     * Updates Subtopic and clears Sub-subtopics that do not exist under the new parent.
     */
    fun selectSubtopic(
        current: FilingValue,
        newSubtopic: String,
        outline: Taxonomy.Outline,
        tree: List<TopicNode>,
    ): FilingValue {
        val cleanSub = newSubtopic.trim()
        if (cleanSub.equals(current.subtopic.trim(), ignoreCase = true)) {
            return current.copy(subtopic = cleanSub)
        }
        if (cleanSub.isEmpty()) {
            return current.copy(subtopic = "", subsubtopics = emptyList())
        }
        val validSubsubs = subsubtopicsFor(current.subjectArea, current.topic, cleanSub, outline, tree)
        val keptSubsubs = current.subsubtopics.mapNotNull { existing ->
            validSubsubs.firstOrNull { it.equals(existing.trim(), ignoreCase = true) }
        }.take(MAX_SUBSUBTOPICS)
        return current.copy(subtopic = cleanSub, subsubtopics = keptSubsubs)
    }

    /**
     * Builds per-card field updates for renaming a topic (depth 3), subtopic (depth 4),
     * or sub-subtopic (depth 5) across all cards currently filed at [nodePath].
     *
     * [nodePath] follows the 5-level taxonomy: `[group, subject, topic, (subtopic), (subsubtopic)]`.
     * Returns pairs of `(cardId, updatedFieldMap)` using card JSON field names (`topic`, `subtopic`, `subsubtopic`).
     */
    fun buildRenameEdits(
        cards: List<QuestionCard>,
        nodePath: List<String>,
        newNameRaw: String,
    ): List<Pair<String, Map<String, String>>> {
        if (nodePath.size !in 3..5) return emptyList()
        val isSubsub = nodePath.size == 5
        val newName = if (isSubsub) newNameRaw.replace(";", ",").trim() else newNameRaw.trim()
        if (newName.isEmpty()) return emptyList()

        val group = nodePath[0]
        val subject = nodePath[1]
        val topic = nodePath[2]
        val subtopic = nodePath.getOrNull(3)
        val subsub = nodePath.getOrNull(4)

        val oldName = nodePath.last()
        if (oldName == newName) return emptyList()

        val out = mutableListOf<Pair<String, Map<String, String>>>()
        for (card in cards) {
            if (!card.group.equals(group, ignoreCase = true)) continue
            if (!card.subjectArea.trim().equals(subject, ignoreCase = true)) continue
            if (!card.topic.trim().equals(topic, ignoreCase = true)) continue

            when (nodePath.size) {
                3 -> {
                    out.add(card.id to mapOf("topic" to newName))
                }
                4 -> {
                    if (!card.subtopic.trim().equals(subtopic, ignoreCase = true)) continue
                    out.add(card.id to mapOf("subtopic" to newName))
                }
                5 -> {
                    if (!card.subtopic.trim().equals(subtopic, ignoreCase = true)) continue
                    val parts = Taxonomy.splitSubsubtopics(card.subsubtopic)
                    if (parts.none { it.equals(subsub, ignoreCase = true) }) continue
                    val seen = LinkedHashSet<String>()
                    val replaced = mutableListOf<String>()
                    for (p in parts) {
                        val candidate = if (p.equals(subsub, ignoreCase = true)) newName else p
                        if (seen.add(candidate.lowercase())) replaced.add(candidate)
                    }
                    out.add(card.id to mapOf("subsubtopic" to replaced.joinToString("; ")))
                }
            }
        }
        return out
    }

    private fun findSubjectNode(tree: List<TopicNode>, subject: String): TopicNode? {
        val needle = subject.trim()
        for (g in tree) {
            g.children.firstOrNull { it.name.equals(needle, ignoreCase = true) }?.let { return it }
        }
        return null
    }
}
