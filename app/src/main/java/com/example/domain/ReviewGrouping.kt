package com.example.domain

/**
 * Pure Kotlin grouping, ordering, and filtering for the Review tab's Exam Reviewers list
 * (scales cleanly from a handful of reviewers to 291+ across all 42 board subjects).
 */
object ReviewGrouping {

    enum class ReviewFilter(val label: String) {
        ALL("All"),
        UNREAD("Unread"),
        WITH_DRILL("With drill"),
    }

    data class SubjectReviewerGroup(
        val subject: String,
        val boardGroup: String,
        val reviewers: List<PrimerNoteMeta>,
    ) {
        val totalCount: Int get() = reviewers.size
        fun doneCount(packsDone: Set<String>): Int = reviewers.count { it.path in packsDone }
    }

    fun groupReviewers(
        reviewers: List<PrimerNoteMeta>,
        outline: Taxonomy.Outline,
        mode: StudyMode,
        packsDone: Set<String>,
        query: String = "",
        filter: ReviewFilter = ReviewFilter.ALL,
        hasCompanionDrill: (PrimerNoteMeta) -> Boolean = { false },
    ): List<SubjectReviewerGroup> {
        if (reviewers.isEmpty()) return emptyList()

        val tokens = query.trim().lowercase().split(Regex("\\s+")).filter { it.isNotEmpty() }

        val filtered = reviewers.filter { note ->
            when (filter) {
                ReviewFilter.ALL -> true
                ReviewFilter.UNREAD -> note.path !in packsDone
                ReviewFilter.WITH_DRILL -> hasCompanionDrill(note)
            } && if (tokens.isEmpty()) {
                true
            } else {
                val canonSubj = SubjectAliases.canonicalSubject(note.subject, outline)
                val hay = "${note.title} $canonSubj ${note.subject} ${note.cardTopicHint}".lowercase()
                tokens.all { it in hay }
            }
        }

        if (filtered.isEmpty()) return emptyList()

        val bySubject = LinkedHashMap<String, MutableList<PrimerNoteMeta>>()
        for (note in filtered) {
            val canon = SubjectAliases.canonicalSubject(note.subject, outline)
                .trim()
                .ifBlank { "General" }
            bySubject.getOrPut(canon) { ArrayList() }.add(note)
        }

        val outlineOrder = HashMap<String, Int>()
        outline.subjects.forEachIndexed { idx, s ->
            outlineOrder.putIfAbsent(s.name.lowercase(), idx)
        }

        return bySubject.entries.map { (subj, list) ->
            val sortedNotes = list.sortedWith(
                compareBy<PrimerNoteMeta>(
                    { if (it.topicWebOrder >= 0) it.topicWebOrder else Int.MAX_VALUE },
                    { if (it.topicWebLevel >= 0) it.topicWebLevel else Int.MAX_VALUE },
                    { it.title.lowercase() },
                ),
            )
            val resolvedGroup = outline.groupForSubject(subj)
                ?: SubjectAliases.fallbackBoardGroup(subj)
                ?: mode.code
            SubjectReviewerGroup(
                subject = subj,
                boardGroup = resolvedGroup,
                reviewers = sortedNotes,
            )
        }.sortedWith(
            compareBy<SubjectReviewerGroup>(
                { outlineOrder[it.subject.lowercase()] ?: Int.MAX_VALUE },
                { it.subject.lowercase() },
            ),
        )
    }
}
