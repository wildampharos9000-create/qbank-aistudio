package com.example.domain

/**
 * Pure Kotlin aggregator that combines Appendix A formulas from every reading pack
 * (and fallback exam reviewer) inside one canonical subject into a single searchable sheet.
 */
object SubjectFormulaSheetEngine {

    data class SubjectFormulaItem(
        val id: String,
        val subject: String,
        val packTitle: String,
        val packPath: String,
        val packType: String,
        val name: String,
        val tex: String,
        val source: String,
        val searchText: String,
    )

    private val STRIP_REVIEWER_SUFFIX_RE = Regex("""\s*-\s*reviewer\s*$""", RegexOption.IGNORE_CASE)
    private val STRIP_OPTIONAL_SUFFIX_RE = Regex("""\s*\(optional\)\s*$""", RegexOption.IGNORE_CASE)
    private val NON_ALNUM_RE = Regex("""[^a-z0-9]+""")

    fun buildSubjectFormulas(
        subject: String,
        notesWithBodies: List<Triple<PrimerNoteMeta, String, DrillPack?>>,
    ): List<SubjectFormulaItem> {
        if (notesWithBodies.isEmpty()) return emptyList()

        // Prefer reading packs over reviewers for the same topic so equations appear once per topic
        val packs = notesWithBodies
            .filter { it.first.type == "pack" }
            .sortedWith(
                compareBy<Triple<PrimerNoteMeta, String, DrillPack?>>(
                    { if (it.first.topicWebOrder >= 0) it.first.topicWebOrder else Int.MAX_VALUE },
                    { it.first.title.lowercase() },
                ),
            )
        val packTopicKeys = packs.mapTo(HashSet()) { topicKey(it.first.title) }

        val fallbackReviewers = notesWithBodies
            .filter { (it.first.type == "reviewer" || it.first.type == "formula-sheet") && topicKey(it.first.title) !in packTopicKeys }
            .sortedWith(
                compareBy<Triple<PrimerNoteMeta, String, DrillPack?>>(
                    { if (it.first.topicWebOrder >= 0) it.first.topicWebOrder else Int.MAX_VALUE },
                    { it.first.title.lowercase() },
                ),
            )

        val ordered = packs + fallbackReviewers
        val seenTex = HashSet<String>()
        val out = ArrayList<SubjectFormulaItem>()

        for ((meta, body, drill) in ordered) {
            if (body.isBlank() && drill == null) continue
            val entries = StudyLoopResolver.extractFormulas(body, drill)
            for (e in entries) {
                val texNorm = normalizeTexKey(e.tex)
                if (texNorm.isEmpty() || !seenTex.add(texNorm)) continue
                val cleanName = e.name.ifBlank { "Equation" }
                val searchBlob = buildSearchBlob(cleanName, meta.title, e.source, e.tex)
                out.add(
                    SubjectFormulaItem(
                        id = "${meta.path}|${out.size}|${texNorm.hashCode()}",
                        subject = subject,
                        packTitle = meta.title,
                        packPath = meta.path,
                        packType = meta.type,
                        name = cleanName,
                        tex = e.tex,
                        source = e.source,
                        searchText = searchBlob,
                    ),
                )
            }
        }
        return out
    }

    fun filterFormulas(
        items: List<SubjectFormulaItem>,
        query: String,
        packTitleFilter: String? = null,
    ): List<SubjectFormulaItem> {
        val tokens = query.trim().lowercase().split(Regex("\\s+")).filter { it.isNotEmpty() }
        return items.filter { item ->
            (packTitleFilter.isNullOrBlank() || item.packTitle == packTitleFilter) &&
                (tokens.isEmpty() || tokens.all { tok ->
                    tok in item.searchText || tok in item.tex.lowercase()
                })
        }
    }

    fun distinctTopics(items: List<SubjectFormulaItem>): List<String> {
        val seen = LinkedHashSet<String>()
        for (item in items) {
            if (item.packTitle.isNotBlank()) seen.add(item.packTitle)
        }
        return seen.toList()
    }

    private fun topicKey(title: String): String {
        val stripped = title
            .replace(STRIP_REVIEWER_SUFFIX_RE, "")
            .replace(STRIP_OPTIONAL_SUFFIX_RE, "")
            .lowercase()
        return NON_ALNUM_RE.replace(stripped, " ").trim()
    }

    private fun normalizeTexKey(tex: String): String =
        tex.replace(Regex("""\s+"""), "").trim().lowercase()

    internal fun buildSearchBlob(name: String, packTitle: String, source: String, tex: String): String {
        val strippedTex = tex
            .replace(Regex("""\\text\{([^}]*)\}"""), " $1 ")
            .replace(Regex("""\\([a-zA-Z]+)"""), " $1 ")
            .replace(Regex("""[{}_^\\(),.;:\[\]=+\-*/|]+"""), " ")
        return "$name $packTitle $source $strippedTex"
            .lowercase()
            .replace(Regex("""\s+"""), " ")
            .trim()
    }
}
