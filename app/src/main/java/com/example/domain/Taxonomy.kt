package com.example.domain

/**
 * The one filing tree used everywhere cards are picked by where they are filed:
 * board group › subject › topic › subtopic › sub-subtopic.
 *
 * Board groups and the order of subjects, topics and subtopics come from
 * assets/topic_outline.md (curriculum order). Node keys are the path joined with "|",
 * e.g. "MDSP|Machine Design 1|Springs".
 */
object Taxonomy {

    val GROUPS = listOf("MESL", "PIPE", "MDSP")
    val LEVEL_NAMES = listOf("Board group", "Subject", "Topic", "Subtopic", "Sub-subtopic")

    data class OutlineSubject(
        val name: String,
        val group: String,
        val order: Int,
        val topics: List<String>,
        val subtopics: Map<String, List<String>>,
    )

    private val countSuffix = Regex("""\s*\(\d+\)\s*$""")

    /** Reads `### Subject (n)`, `> Group: X`, `- **Topic** (n)` and indented `- Subtopic (n)` lines. */
    fun parseOutline(text: String): Map<String, OutlineSubject> {
        val out = LinkedHashMap<String, OutlineSubject>()
        var name: String? = null
        var group = ""
        var topics = mutableListOf<String>()
        var subs = LinkedHashMap<String, MutableList<String>>()
        var currentTopic: String? = null
        fun flush() {
            val n = name ?: return
            out[n.lowercase()] = OutlineSubject(n, group, out.size, topics.toList(), subs.mapValues { it.value.toList() })
        }
        for (line in text.lines()) {
            if (line.startsWith("### ")) {
                flush()
                name = line.removePrefix("### ").replace(countSuffix, "").trim()
                group = ""
                topics = mutableListOf()
                subs = LinkedHashMap()
                currentTopic = null
                continue
            }
            if (name == null) continue
            if (line.startsWith("## ") || line.startsWith("# ")) {
                flush()
                name = null
                continue
            }
            val g = Regex("""^>\s*Group:\s*(\w+)""").find(line)
            if (g != null) {
                group = g.groupValues[1].uppercase()
                continue
            }
            val m = Regex("""^( *)- (.+)$""").find(line) ?: continue
            val indent = m.groupValues[1].length
            val label = m.groupValues[2].replace(countSuffix, "").replace("**", "").trim()
            if (label.isEmpty()) continue
            when {
                indent < 2 -> {
                    currentTopic = label
                    topics.add(label)
                }
                indent in 2..5 -> currentTopic?.let { subs.getOrPut(it.lowercase()) { mutableListOf() }.add(label) }
            }
        }
        flush()
        return out
    }

    fun splitSubsub(raw: String): List<String> =
        raw.split(';').map { it.trim() }.filter { it.isNotEmpty() }.distinctBy { it.lowercase() }

    fun groupOf(card: QuestionCard, outline: Map<String, OutlineSubject>): String {
        val g = card.group.trim().uppercase()
        if (g in GROUPS) return g
        val fromOutline = outline[card.subjectArea.trim().lowercase()]?.group
        if (!fromOutline.isNullOrEmpty()) return fromOutline
        return if (g == "MD") "MDSP" else g.ifEmpty { "OTHER" }
    }

    private class Builder(val name: String, val path: List<String>) {
        val ids = ArrayList<String>()
        val kids = LinkedHashMap<String, Builder>()
        fun child(label: String): Builder =
            kids.getOrPut(label.lowercase()) { Builder(label, path + label) }
    }

    /** Builds the five-level tree. A card with a blank level stops at the level above it. */
    fun buildTree(cards: List<QuestionCard>, outline: Map<String, OutlineSubject>): List<TopicNode> {
        val roots = LinkedHashMap<String, Builder>()
        for (c in cards) {
            val g = groupOf(c, outline)
            val gb = roots.getOrPut(g) { Builder(g, listOf(g)) }
            gb.ids.add(c.id)
            val subject = c.subjectArea.trim().ifEmpty { "Unfiled" }
            val sb = gb.child(subject)
            sb.ids.add(c.id)
            val topic = c.topic.trim()
            if (topic.isEmpty()) continue
            val tb = sb.child(topic)
            tb.ids.add(c.id)
            val sub = c.subtopic.trim()
            if (sub.isEmpty()) continue
            val ub = tb.child(sub)
            ub.ids.add(c.id)
            for (ss in splitSubsub(c.subsubtopic)) ub.child(ss).ids.add(c.id)
        }

        fun indexIn(list: List<String>?, name: String): Int {
            val i = list?.indexOfFirst { it.equals(name, ignoreCase = true) } ?: -1
            return if (i < 0) Int.MAX_VALUE else i
        }

        fun finish(b: Builder, depth: Int): TopicNode {
            val subjectInfo = if (depth >= 1) outline[b.path[1].lowercase()] else null
            val ordered: List<Builder> = when (depth) {
                0 -> b.kids.values.sortedWith(
                    compareBy<Builder>({ outline[it.name.lowercase()]?.order ?: Int.MAX_VALUE }, { it.name.lowercase() }),
                )
                1 -> b.kids.values.sortedWith(compareBy<Builder>({ indexIn(subjectInfo?.topics, it.name) }, { it.name.lowercase() }))
                2 -> b.kids.values.sortedWith(
                    compareBy<Builder>({ indexIn(subjectInfo?.subtopics?.get(b.name.lowercase()), it.name) }, { it.name.lowercase() }),
                )
                else -> b.kids.values.sortedBy { it.name.lowercase() }
            }
            return TopicNode(b.name, b.path, b.ids.toList(), ordered.map { finish(it, depth + 1) })
        }

        val groupOrder = { g: String -> GROUPS.indexOf(g).let { if (it < 0) GROUPS.size else it } }
        return roots.values.sortedWith(compareBy({ groupOrder(it.name) }, { it.name })).map { finish(it, 0) }
    }

    fun key(node: TopicNode): String = node.path.joinToString("|")

    /** Every node of [tree] by key. */
    fun index(tree: List<TopicNode>): Map<String, TopicNode> {
        val out = HashMap<String, TopicNode>()
        fun walk(list: List<TopicNode>) {
            for (n in list) {
                out[key(n)] = n
                walk(n.children)
            }
        }
        walk(tree)
        return out
    }

    /**
     * Cascading filter. Under each node, if any of its children is chosen only the chosen
     * children count; otherwise the whole node counts. Returns null when nothing is chosen.
     */
    fun cascadeCardIds(tree: List<TopicNode>, chosen: Set<String>): Set<String>? {
        if (chosen.isEmpty()) return null
        val out = HashSet<String>()
        fun collect(siblings: List<TopicNode>, whole: (TopicNode) -> Unit) {
            val picked = siblings.filter { key(it) in chosen }
            val use = if (picked.isEmpty()) siblings else picked
            for (n in use) whole(n)
        }
        fun visit(n: TopicNode) {
            if (n.children.none { key(it) in chosen }) out.addAll(n.cardIds)
            else collect(n.children, ::visit)
        }
        collect(tree, ::visit)
        return out
    }

    /**
     * Choices offered for each level, given what is chosen above. Level 0 and 1 always show;
     * a deeper level shows once something is chosen at the level above it.
     */
    fun levelOptions(tree: List<TopicNode>, chosen: Set<String>): List<List<TopicNode>> {
        val levels = mutableListOf<List<TopicNode>>()
        levels.add(tree)
        var parents = tree.filter { key(it) in chosen }.ifEmpty { tree }
        var depth = 1
        while (depth < LEVEL_NAMES.size) {
            val options = parents.flatMap { it.children }
            if (options.isEmpty()) break
            if (depth >= 2 && parents.none { key(it) in chosen }) break
            levels.add(options)
            parents = options.filter { key(it) in chosen }
            if (parents.isEmpty()) break
            depth++
        }
        return levels
    }

    /** Turn a node on or off; turning it off also drops everything chosen under it. */
    fun toggle(chosen: Set<String>, node: TopicNode): Set<String> {
        val k = key(node)
        return if (k in chosen) chosen.filterTo(LinkedHashSet()) { it != k && !it.startsWith("$k|") }
        else LinkedHashSet(chosen).apply { add(k) }
    }

    /** Keeps only keys that still exist, and upgrades old keys saved before board groups led the path. */
    fun upgradeKeys(tree: List<TopicNode>, raw: Collection<String>): Set<String> {
        val idx = index(tree)
        val out = LinkedHashSet<String>()
        for (k in raw) {
            if (k in idx) {
                out.add(k)
                continue
            }
            val hit = tree.map { "${it.name}|$k" }.filter { it in idx }
            if (hit.size == 1) out.add(hit[0])
        }
        return out
    }

    /** "MDSP › Machine Design 1 › Springs, PIPE" style summary of the deepest picks. */
    fun summarize(chosen: Collection<String>): String {
        if (chosen.isEmpty()) return ""
        val deepest = chosen.filter { k -> chosen.none { it != k && it.startsWith("$k|") } }
        val labels = deepest.map { it.split("|").drop(if (it.contains('|')) 1 else 0).joinToString(" › ") }
        return if (labels.size > 2) "${labels[0]}, ${labels[1]} and ${labels.size - 2} more" else labels.joinToString(", ")
    }
}
