package com.example.domain

/**
 * Single 5-level filing tree for QBank:
 * Board group (MESL, PIPE, MDSP) › Subject › Topic › Subtopic › Sub-subtopic.
 *
 * Pure Kotlin (no Android dependencies) so every rule can be unit-tested on the JVM.
 */
object Taxonomy {

    val BOARD_GROUPS: List<String> = listOf("MESL", "PIPE", "MDSP")

    val LEVEL_NAMES: List<String> = listOf(
        "Board group",
        "Subject",
        "Topic",
        "Subtopic",
        "Sub-subtopic",
    )

    val LEVEL_PLURALS: List<String> = listOf(
        "Board groups",
        "Subjects",
        "Topics",
        "Subtopics",
        "Sub-subtopics",
    )

    data class SubjectOutline(
        val name: String,
        val group: String,
        val semester: String,
        val position: Int,
        val topics: List<String>,
        val subtopicsByTopic: Map<String, List<String>>,
        val subsubtopicsBySubtopic: Map<Pair<String, String>, List<String>>,
    )

    data class Outline(
        val subjects: List<SubjectOutline> = emptyList(),
        val subjectGroup: Map<String, String> = emptyMap(),
        val subjectPosition: Map<String, Int> = emptyMap(),
        val topicOrder: Map<String, Map<String, Int>> = emptyMap(),
        val subtopicOrder: Map<Pair<String, String>, Map<String, Int>> = emptyMap(),
        val subsubtopicOrder: Map<Triple<String, String, String>, Map<String, Int>> = emptyMap(),
    ) {
        val bySubjectLower: Map<String, SubjectOutline> = subjects.associateBy { it.name.lowercase() }

        fun groupForSubject(subject: String): String? = subjectGroup[subject.lowercase()]
    }

    private val SUBJECT_HEADING_RE = Regex("^###\\s+(.+?)(?:\\s+\\(\\d+\\))?\\s*$")
    private val GROUP_LINE_RE = Regex("^>\\s*Group:\\s*([A-Za-z0-9_-]+)\\s*$", RegexOption.IGNORE_CASE)
    private val TOPIC_LINE_RE = Regex("^-\\s+\\*\\*(.+?)\\*\\*(?:\\s*\\(\\d+\\))?\\s*$")
    private val COUNT_SUFFIX_RE = Regex("\\s*\\(\\d+\\)\\s*$")

    /**
     * Parses `app/src/main/assets/topic_outline.md` into curriculum-ordered subjects,
     * board groups, topics, subtopics, and sub-subtopics.
     */
    fun parseOutline(text: String): Outline {
        val subjects = mutableListOf<SubjectOutline>()
        val subjectGroup = LinkedHashMap<String, String>()
        val subjectPosition = LinkedHashMap<String, Int>()
        val topicOrder = LinkedHashMap<String, LinkedHashMap<String, Int>>()
        val subtopicOrder = LinkedHashMap<Pair<String, String>, LinkedHashMap<String, Int>>()
        val subsubtopicOrder = LinkedHashMap<Triple<String, String, String>, LinkedHashMap<String, Int>>()

        var currentSemester = ""
        var curSubject: String? = null
        var curGroup = ""
        var curPos = 0
        var curTopics = mutableListOf<String>()
        var curSubs = LinkedHashMap<String, MutableList<String>>()
        var curSubsubs = LinkedHashMap<Pair<String, String>, MutableList<String>>()
        var curTopic: String? = null
        var curSubtopic: String? = null

        fun flushSubject() {
            val s = curSubject ?: return
            val sKey = s.lowercase()
            val g = curGroup.uppercase().ifBlank { "OTHER" }
            subjects.add(
                SubjectOutline(
                    name = s,
                    group = g,
                    semester = currentSemester,
                    position = curPos,
                    topics = curTopics.toList(),
                    subtopicsByTopic = curSubs.mapValues { it.value.toList() },
                    subsubtopicsBySubtopic = curSubsubs.mapValues { it.value.toList() },
                ),
            )
            subjectGroup[sKey] = g
            subjectPosition[sKey] = curPos
            curPos++
        }

        for (rawLine in text.replace("\r\n", "\n").lineSequence()) {
            val trimmed = rawLine.trim()
            if (trimmed.isEmpty()) continue

            if (trimmed.startsWith("## ") && !trimmed.startsWith("### ")) {
                currentSemester = trimmed.removePrefix("## ").trim()
                continue
            }

            val subjMatch = SUBJECT_HEADING_RE.find(trimmed)
            if (subjMatch != null) {
                flushSubject()
                curSubject = subjMatch.groupValues[1].trim()
                curGroup = ""
                curTopics = mutableListOf()
                curSubs = LinkedHashMap()
                curSubsubs = LinkedHashMap()
                curTopic = null
                curSubtopic = null
                continue
            }

            val s = curSubject ?: continue
            val sKey = s.lowercase()

            val grpMatch = GROUP_LINE_RE.find(trimmed)
            if (grpMatch != null) {
                curGroup = grpMatch.groupValues[1].trim().uppercase()
                continue
            }

            val topicMatch = TOPIC_LINE_RE.find(rawLine.trimStart())
            if (topicMatch != null && !rawLine.startsWith(" ")) {
                val tName = topicMatch.groupValues[1].trim()
                if (tName.isNotEmpty()) {
                    curTopic = tName
                    curSubtopic = null
                    val tMap = topicOrder.getOrPut(sKey) { LinkedHashMap() }
                    if (tName.lowercase() !in tMap) {
                        tMap[tName.lowercase()] = tMap.size
                        curTopics.add(tName)
                    }
                }
                continue
            }

            val indent = rawLine.indexOfFirst { it != ' ' && it != '\t' }
            if (indent > 0 && trimmed.startsWith("- ")) {
                val clean = trimmed.removePrefix("- ").replace(COUNT_SUFFIX_RE, "").trim()
                if (clean.isEmpty()) continue
                val t = curTopic ?: continue
                val tKey = t.lowercase()
                if (indent <= 6) {
                    // Subtopic (4 spaces)
                    curSubtopic = clean
                    val stMap = subtopicOrder.getOrPut(sKey to tKey) { LinkedHashMap() }
                    if (clean.lowercase() !in stMap) {
                        stMap[clean.lowercase()] = stMap.size
                        curSubs.getOrPut(t) { mutableListOf() }.add(clean)
                    }
                } else {
                    // Sub-subtopic (8+ spaces)
                    val st = curSubtopic ?: continue
                    val stKey = st.lowercase()
                    val ssMap = subsubtopicOrder.getOrPut(Triple(sKey, tKey, stKey)) { LinkedHashMap() }
                    if (clean.lowercase() !in ssMap) {
                        ssMap[clean.lowercase()] = ssMap.size
                        curSubsubs.getOrPut(t to st) { mutableListOf() }.add(clean)
                    }
                }
            }
        }
        flushSubject()

        return Outline(
            subjects = subjects,
            subjectGroup = subjectGroup,
            subjectPosition = subjectPosition,
            topicOrder = topicOrder,
            subtopicOrder = subtopicOrder,
            subsubtopicOrder = subsubtopicOrder,
        )
    }

    /** Splits a card's `; `-separated sub-subtopic field into up to 5 distinct non-blank names. */
    fun splitSubsubtopics(raw: String): List<String> {
        if (raw.isBlank()) return emptyList()
        val seen = LinkedHashSet<String>()
        val out = mutableListOf<String>()
        for (part in raw.split(';')) {
            val clean = part.trim()
            if (clean.isNotEmpty() && seen.add(clean.lowercase())) {
                out.add(clean)
                if (out.size >= 5) break
            }
        }
        return out
    }

    /** Stable node key for a [TopicNode]: path joined with `|`. */
    fun nodeKey(node: TopicNode): String = node.path.joinToString("|")

    /**
     * Builds the 5-level filing tree:
     * `[group, subject, topic, subtopic, subsub]`.
     *
     * Roots are `MESL`, `PIPE`, and `MDSP` in that order (plus any unexpected group after them
     * if cards carry one). A card with a blank level stops at the level above it.
     */
    fun buildTree(cards: List<QuestionCard>, outline: Outline): List<TopicNode> {
        val groupIds = LinkedHashMap<String, MutableList<String>>()
        val subjectIds = LinkedHashMap<String, LinkedHashMap<String, MutableList<String>>>()
        val topicIds = LinkedHashMap<Pair<String, String>, LinkedHashMap<String, MutableList<String>>>()
        val subtopicIds = LinkedHashMap<Triple<String, String, String>, LinkedHashMap<String, MutableList<String>>>()
        val subsubIds = LinkedHashMap<List<String>, LinkedHashMap<String, MutableList<String>>>()

        // Preserve canonical casing for display names when differing only by case.
        val canonicalSubject = HashMap<String, String>()
        val canonicalTopic = HashMap<Pair<String, String>, String>()
        val canonicalSubtopic = HashMap<Triple<String, String, String>, String>()
        val canonicalSubsub = HashMap<List<String>, String>()

        for (s in outline.subjects) {
            canonicalSubject[s.name.lowercase()] = s.name
            for (t in s.topics) {
                canonicalTopic[s.name.lowercase() to t.lowercase()] = t
            }
            for ((t, subs) in s.subtopicsByTopic) {
                for (st in subs) {
                    canonicalSubtopic[Triple(s.name.lowercase(), t.lowercase(), st.lowercase())] = st
                }
            }
            for ((tSt, sss) in s.subsubtopicsBySubtopic) {
                for (ss in sss) {
                    canonicalSubsub[listOf(s.name.lowercase(), tSt.first.lowercase(), tSt.second.lowercase(), ss.lowercase())] = ss
                }
            }
        }

        for (card in cards) {
            val rawGroup = card.group.trim().uppercase()
            val subjRaw = card.subjectArea.trim()
            val group = when {
                rawGroup in BOARD_GROUPS -> rawGroup
                rawGroup.isNotEmpty() -> rawGroup
                else -> outline.groupForSubject(subjRaw) ?: "OTHER"
            }

            groupIds.getOrPut(group) { mutableListOf() }.add(card.id)
            if (subjRaw.isEmpty()) continue

            val sLower = subjRaw.lowercase()
            val subj = canonicalSubject.getOrPut(sLower) { subjRaw }
            subjectIds.getOrPut(group) { LinkedHashMap() }
                .getOrPut(subj) { mutableListOf() }
                .add(card.id)

            val topicRaw = card.topic.trim()
            if (topicRaw.isEmpty()) continue
            val tLower = topicRaw.lowercase()
            val topic = canonicalTopic.getOrPut(sLower to tLower) { topicRaw }
            topicIds.getOrPut(group to subj) { LinkedHashMap() }
                .getOrPut(topic) { mutableListOf() }
                .add(card.id)

            val subRaw = card.subtopic.trim()
            if (subRaw.isEmpty()) continue
            val stLower = subRaw.lowercase()
            val subtopic = canonicalSubtopic.getOrPut(Triple(sLower, tLower, stLower)) { subRaw }
            subtopicIds.getOrPut(Triple(group, subj, topic)) { LinkedHashMap() }
                .getOrPut(subtopic) { mutableListOf() }
                .add(card.id)

            val subsubs = splitSubsubtopics(card.subsubtopic)
            if (subsubs.isEmpty()) continue
            val parentListKey = listOf(group, subj, topic, subtopic)
            val ssMap = subsubIds.getOrPut(parentListKey) { LinkedHashMap() }
            for (ssRaw in subsubs) {
                val ssKey = listOf(sLower, tLower, stLower, ssRaw.lowercase())
                val ss = canonicalSubsub.getOrPut(ssKey) { ssRaw }
                ssMap.getOrPut(ss) { mutableListOf() }.add(card.id)
            }
        }

        val orderedGroups = buildList {
            for (g in BOARD_GROUPS) {
                if (g in groupIds) add(g)
            }
            groupIds.keys.filter { it !in BOARD_GROUPS }.sorted().forEach { add(it) }
        }

        return orderedGroups.map { group ->
            val subjMap = subjectIds[group].orEmpty()
            val orderedSubjects = subjMap.keys.sortedWith(
                compareBy<String> { outline.subjectPosition[it.lowercase()] ?: Int.MAX_VALUE }
                    .thenBy { it.lowercase() },
            )
            val subjectNodes = orderedSubjects.map { subj ->
                val sLower = subj.lowercase()
                val tMap = topicIds[group to subj].orEmpty()
                val tOrd = outline.topicOrder[sLower].orEmpty()
                val orderedTopics = tMap.keys.sortedWith(
                    compareBy<String> { tOrd[it.lowercase()] ?: Int.MAX_VALUE }
                        .thenBy { it.lowercase() },
                )
                val topicNodes = orderedTopics.map { topic ->
                    val tLower = topic.lowercase()
                    val stMap = subtopicIds[Triple(group, subj, topic)].orEmpty()
                    val stOrd = outline.subtopicOrder[sLower to tLower].orEmpty()
                    val orderedSubs = stMap.keys.sortedWith(
                        compareBy<String> { stOrd[it.lowercase()] ?: Int.MAX_VALUE }
                            .thenBy { it.lowercase() },
                    )
                    val subNodes = orderedSubs.map { sub ->
                        val stLower = sub.lowercase()
                        val ssMap = subsubIds[listOf(group, subj, topic, sub)].orEmpty()
                        val ssOrd = outline.subsubtopicOrder[Triple(sLower, tLower, stLower)].orEmpty()
                        val orderedSubsubs = ssMap.keys.sortedWith(
                            compareBy<String> { ssOrd[it.lowercase()] ?: Int.MAX_VALUE }
                                .thenBy { it.lowercase() },
                        )
                        val subsubNodes = orderedSubsubs.map { ss ->
                            TopicNode(
                                name = ss,
                                path = listOf(group, subj, topic, sub, ss),
                                cardIds = ssMap[ss].orEmpty(),
                                children = emptyList(),
                            )
                        }
                        TopicNode(
                            name = sub,
                            path = listOf(group, subj, topic, sub),
                            cardIds = stMap[sub].orEmpty(),
                            children = subsubNodes,
                        )
                    }
                    TopicNode(
                        name = topic,
                        path = listOf(group, subj, topic),
                        cardIds = tMap[topic].orEmpty(),
                        children = subNodes,
                    )
                }
                TopicNode(
                    name = subj,
                    path = listOf(group, subj),
                    cardIds = subjMap[subj].orEmpty(),
                    children = topicNodes,
                )
            }
            TopicNode(
                name = group,
                path = listOf(group),
                cardIds = groupIds[group].orEmpty(),
                children = subjectNodes,
            )
        }
    }

    /**
     * Cascading multi-select filter resolution:
     * Under each node, if any of its children (or deeper descendants) is chosen, only the chosen
     * children count; otherwise, if the node itself is chosen, the whole node counts.
     *
     * Returns `null` when [chosen] is empty (meaning no taxonomy filter is active).
     */
    fun cascadeCardIds(tree: List<TopicNode>, chosen: Set<String>): Set<String>? {
        if (chosen.isEmpty()) return null

        val hasChosenDescendant = HashMap<String, Boolean>()
        fun markSubtree(node: TopicNode): Boolean {
            val k = nodeKey(node)
            var anyChild = false
            for (c in node.children) {
                if (markSubtree(c)) anyChild = true
            }
            val result = (k in chosen) || anyChild
            hasChosenDescendant[k] = result
            return result
        }
        for (root in tree) markSubtree(root)

        val out = LinkedHashSet<String>()
        fun collect(node: TopicNode) {
            val k = nodeKey(node)
            if (hasChosenDescendant[k] != true) return
            val activeChildren = node.children.filter { hasChosenDescendant[nodeKey(it)] == true }
            if (activeChildren.isNotEmpty()) {
                for (c in activeChildren) collect(c)
            } else if (k in chosen) {
                out.addAll(node.cardIds)
            }
        }
        for (root in tree) collect(root)
        return out
    }

    data class LevelChoices(
        val groups: List<TopicNode>,
        val subjects: List<TopicNode>,
        val topics: List<TopicNode>,
        val subtopics: List<TopicNode>,
        val subsubtopics: List<TopicNode>,
    )

    /**
     * Returns the choices visible at each of the 5 hierarchy levels for the cascading chip filter.
     * Board group and subject always show (with subjects limited to chosen groups if any group
     * is chosen). Each deeper level shows the children of what is chosen one level up.
     */
    fun levelOptions(tree: List<TopicNode>, chosen: Set<String>): LevelChoices {
        val groups = tree
        val chosenGroups = groups.filter { nodeKey(it) in chosen }
        val subjects = (if (chosenGroups.isNotEmpty()) chosenGroups else groups).flatMap { it.children }
        val chosenSubjects = subjects.filter { nodeKey(it) in chosen }
        val topics = chosenSubjects.flatMap { it.children }
        val chosenTopics = topics.filter { nodeKey(it) in chosen }
        val subtopics = chosenTopics.flatMap { it.children }
        val chosenSubtopics = subtopics.filter { nodeKey(it) in chosen }
        val subsubtopics = chosenSubtopics.flatMap { it.children }
        return LevelChoices(
            groups = groups,
            subjects = subjects,
            topics = topics,
            subtopics = subtopics,
            subsubtopics = subsubtopics,
        )
    }

    /**
     * Toggles [node] in [chosen].
     * - Unticking a node also drops everything chosen under it.
     * - Ticking a board group prunes deeper selections under other groups that are not ticked,
     *   so hidden chips never remain active.
     */
    fun toggle(chosen: Set<String>, node: TopicNode): Set<String> {
        val key = nodeKey(node)
        val prefix = "$key|"
        if (key in chosen) {
            return chosen.filterTo(LinkedHashSet()) { it != key && !it.startsWith(prefix) }
        }
        val next = LinkedHashSet(chosen)
        next.add(key)
        if (node.path.size == 1) {
            // Board group ticked: keep only groups and descendants under ticked groups.
            val activeGroups = next.filter { '|' !in it }.toSet()
            return next.filterTo(LinkedHashSet()) { k ->
                val g = k.substringBefore('|')
                g in activeGroups
            }
        }
        return next
    }

    /**
     * Upgrades pre-Fix-1 saved node keys (which lacked the leading board group, e.g.
     * `"Machine Design 1|Springs"`) to their single matching live key
     * (`"MDSP|Machine Design 1|Springs"`). Keys already live in [tree] are kept as-is.
     */
    fun upgradeKeys(tree: List<TopicNode>, raw: Collection<String>): Set<String> {
        if (raw.isEmpty()) return emptySet()
        val live = HashSet<String>()
        val withoutGroup = HashMap<String, MutableList<String>>()
        fun walk(nodes: List<TopicNode>) {
            for (n in nodes) {
                val k = nodeKey(n)
                live.add(k)
                if (n.path.size >= 2) {
                    val stripped = n.path.drop(1).joinToString("|")
                    withoutGroup.getOrPut(stripped) { mutableListOf() }.add(k)
                }
                walk(n.children)
            }
        }
        walk(tree)

        val out = LinkedHashSet<String>()
        for (k in raw) {
            when {
                k in live -> out.add(k)
                else -> {
                    val matches = withoutGroup[k]
                    if (matches != null && matches.size == 1) {
                        out.add(matches[0])
                    }
                }
            }
        }
        return out
    }

    /**
     * Short human-readable summary of a cascading selection for the Cards filter chip,
     * e.g. `"MDSP"`, `"Machine Design 1 › Springs"`, or `"Machine Design 1 › Springs +1"`.
     */
    fun summarizeSelection(chosen: Set<String>): String {
        if (chosen.isEmpty()) return "All subjects"
        // Keep only the deepest chosen leaves (omit ancestors whose children are also chosen).
        val leaves = chosen.filter { k ->
            val prefix = "$k|"
            chosen.none { other -> other.startsWith(prefix) }
        }
        val formatted = leaves.map { k ->
            val parts = k.split('|')
            // Drop the redundant board group prefix when a deeper level is picked so the chip stays short.
            val displayParts = if (parts.size >= 2) parts.drop(1) else parts
            displayParts.joinToString(" › ")
        }
        return when {
            formatted.isEmpty() -> "All subjects"
            formatted.size == 1 -> formatted[0]
            else -> "${formatted[0]} +${formatted.size - 1}"
        }
    }

    /** Finds a node in [tree] by its exact path, or upgrades a legacy group-less path. */
    fun findNodeByPath(tree: List<TopicNode>, path: List<String>): TopicNode? {
        if (path.isEmpty()) return null
        fun walkExact(target: List<String>): TopicNode? {
            var level = tree
            var found: TopicNode? = null
            for (seg in target) {
                found = level.firstOrNull { it.name == seg } ?: return null
                level = found.children
            }
            return found
        }
        walkExact(path)?.let { return it }
        val upgraded = upgradeKeys(tree, listOf(path.joinToString("|"))).firstOrNull() ?: return null
        return walkExact(upgraded.split('|'))
    }
}
