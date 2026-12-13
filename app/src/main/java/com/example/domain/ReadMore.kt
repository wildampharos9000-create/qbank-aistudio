package com.example.domain

/**
 * Pure Kotlin "Read more" resolver that matches a drill item to the reading pack (or reviewer)
 * and exact `##` / `###` section heading that teaches it.
 *
 * Ported from `readMoreFor` in `qbank-slim/QBank App/web/js/drill.js` and Phase 10b rules.
 */
object ReadMore {

    const val MIN_SCORE = 0.6
    const val EXACT_TOPIC_SCORE = 0.9
    const val CROSS_SUBJECT_MULTIPLIER = 0.8

    data class HeadingInfo(
        val level: Int,
        val title: String,
        val lineIndex: Int = 0,
    )

    data class Query(
        val itemTitle: String = "",
        val itemSection: String = "",
        val itemStem: String = "",
        val packSubject: String = "",
        val packLesson: String = "",
        val packTitle: String = "",
        val wikilink: String = "",
        val cardTopic: String = "",
        val cardSubtopic: String = "",
    )

    data class Target(
        val note: PrimerNoteMeta,
        val heading: String?,
    )

    private val WIKILINK_RE = Regex("""\[\[([^\]\n]+)]]""")
    private val HEADING_RE = Regex("""^(#{1,3})\s+(.+)$""")
    private val STRIP_MD_RE = Regex("""[*_`$]""")
    private val SPLIT_RE = Regex("""[^a-z0-9]+""")

    private val STOP_WORDS = setOf(
        "and", "the", "for", "with", "from", "into", "that", "this", "are", "was", "were",
        "not", "but", "all", "can", "has", "have", "had", "its", "one", "two", "per",
        "using", "use", "find", "calculate", "compute", "determine", "given", "when", "what",
        "how", "which", "about", "under", "over", "between", "through", "problem", "problems",
        "drill", "lesson", "part", "step", "unit", "units", "plant", "plants", "reviewer",
        "overview", "course", "note", "notes", "topic", "topics", "basic", "basics",
        "introduction", "general", "review",
    )

    /** Meaningful lowercase words (length >= 3, excluding common stop words). */
    fun meaningfulWords(text: String): List<String> =
        text.lowercase()
            .replace('&', ' ')
            .split(SPLIT_RE)
            .filter { it.length >= 3 && it !in STOP_WORDS }
            .map { stemWord(it) }
            .distinct()

    private fun stemWord(word: String): String =
        if (word.length > 4 && word.endsWith('s') && !word.endsWith("ss")) word.dropLast(1) else word

    /** Fraction of meaningful words in [query] that appear in [candidate]. */
    fun wordOverlap(query: String, candidate: String): Double {
        val qWords = meaningfulWords(query)
        if (qWords.isEmpty()) return 0.0
        val cWords = meaningfulWords(candidate).toSet()
        if (cWords.isEmpty()) return 0.0
        val hits = qWords.count { it in cWords }
        return hits.toDouble() / qWords.size.toDouble()
    }

    /** Extracts a `[[wikilink]]` target if [raw] is wrapped or contains one, else trims [raw]. */
    private fun extractWikilink(raw: String): String? {
        val trimmed = raw.trim()
        if (trimmed.isEmpty()) return null
        val match = WIKILINK_RE.find(trimmed)
        return (match?.groupValues?.getOrNull(1) ?: trimmed).trim().ifEmpty { null }
    }

    /**
     * Resolves the best matching note for [query] from [notes], returning `(note, explicitHeading)`
     * where `explicitHeading` is non-null only when a `[[Note#Heading]]` wikilink supplied one.
     */
    fun findNote(
        query: Query,
        notes: List<PrimerNoteMeta>,
        linkIndex: WikiLinks.NoteLinkIndex = WikiLinks.NoteLinkIndex(notes),
    ): Pair<PrimerNoteMeta, String?>? {
        if (notes.isEmpty()) return null

        // Step 1: explicit [[wikilink]] on the pack or item
        val linkCandidate = extractWikilink(query.wikilink)
            ?: WIKILINK_RE.find(query.itemStem)?.groupValues?.getOrNull(1)?.trim()
        if (!linkCandidate.isNullOrBlank()) {
            val resolved = linkIndex.resolve(linkCandidate)
            if (resolved != null) {
                return resolved to WikiLinks.parseTarget(linkCandidate).heading
            }
        }

        // Step 2: score "pack" notes first, then "reviewer" notes
        val exactPhrases = buildList {
            fun addPhrase(s: String) {
                val clean = s.trim()
                if (clean.length >= 3) add(clean.lowercase())
                val afterDot = clean.substringAfter('·', "").trim()
                if (afterDot.length >= 3) add(afterDot.lowercase())
            }
            addPhrase(query.cardTopic)
            addPhrase(query.packLesson)
            addPhrase(query.packTitle)
        }.distinct()

        val titleQueries = listOf(
            query.itemTitle,
            query.cardSubtopic,
            query.cardTopic,
            query.packTitle,
            query.packLesson,
        ).map { it.trim() }.filter { it.isNotEmpty() }.distinct()

        if (exactPhrases.isEmpty() && titleQueries.isEmpty()) return null

        fun scoreNote(note: PrimerNoteMeta): Double {
            val titleLower = note.title.trim().lowercase()
            var base = 0.0
            if (exactPhrases.any { phrase -> titleLower.contains(phrase) }) {
                base = EXACT_TOPIC_SCORE
            } else {
                for (q in titleQueries) {
                    val ov = wordOverlap(q, note.title)
                    if (ov > base) base = ov
                }
            }
            if (base <= 0.0) return 0.0
            val sameSubject = query.packSubject.isBlank() ||
                note.subject.equals(query.packSubject, ignoreCase = true)
            return if (sameSubject) base else base * CROSS_SUBJECT_MULTIPLIER
        }

        for (kind in listOf("pack", "reviewer")) {
            var bestNote: PrimerNoteMeta? = null
            var bestScore = 0.0
            for (note in notes) {
                if (!note.type.equals(kind, ignoreCase = true)) continue
                val s = scoreNote(note)
                if (s > bestScore) {
                    bestScore = s
                    bestNote = note
                }
            }
            if (bestNote != null && bestScore >= MIN_SCORE) {
                return bestNote to null
            }
        }

        // Step 3: fallback to Subject Wiki Reference article for the matching subject
        if (query.packSubject.isNotBlank()) {
            val subjectLow = query.packSubject.trim().lowercase()
            val directWiki = notes.firstOrNull { note ->
                note.type.equals("article", ignoreCase = true) && (
                    note.subject.trim().equals(subjectLow, ignoreCase = true) ||
                        note.title.trim().equals(subjectLow, ignoreCase = true)
                    )
            }
            if (directWiki != null) return directWiki to null
        }
        var bestWiki: PrimerNoteMeta? = null
        var bestWikiScore = 0.0
        for (note in notes) {
            if (!note.type.equals("article", ignoreCase = true)) continue
            val s = scoreNote(note)
            if (s > bestWikiScore) {
                bestWikiScore = s
                bestWiki = note
            }
        }
        if (bestWiki != null && bestWikiScore >= 0.45) {
            return bestWiki to null
        }
        return null
    }

    /** Parses `#`, `##`, and `###` headings from Markdown note text. */
    fun parseHeadings(markdown: String): List<HeadingInfo> {
        val result = mutableListOf<HeadingInfo>()
        markdown.lines().forEachIndexed { idx, line ->
            val trimmed = line.trim()
            val match = HEADING_RE.find(trimmed)
            if (match != null) {
                result.add(
                    HeadingInfo(
                        level = match.groupValues[1].length,
                        title = match.groupValues[2].replace(STRIP_MD_RE, "").trim(),
                        lineIndex = idx,
                    ),
                )
            }
        }
        return result
    }

    /**
     * Step 3: chooses the `##` or `###` heading sharing the most meaningful words with [itemTitle].
     * Returns `null` when no heading shares a meaningful word (open at top of note).
     */
    fun pickHeading(itemTitle: String, headings: List<HeadingInfo>): String? {
        val queryWords = meaningfulWords(itemTitle).toSet()
        if (queryWords.isEmpty()) return null

        var bestTitle: String? = null
        var bestHits = 0
        var bestRatio = 0.0

        for (h in headings) {
            if (h.level != 2 && h.level != 3) continue
            val hWords = meaningfulWords(h.title).toSet()
            if (hWords.isEmpty()) continue
            val hits = queryWords.count { it in hWords }
            if (hits <= 0) continue
            val ratio = hits.toDouble() / hWords.size.toDouble()
            if (hits > bestHits || (hits == bestHits && ratio > bestRatio)) {
                bestHits = hits
                bestRatio = ratio
                bestTitle = h.title
            }
        }
        return bestTitle
    }

    /** Full resolution combining note selection and heading selection from [loadHeadings]. */
    fun resolve(
        query: Query,
        notes: List<PrimerNoteMeta>,
        linkIndex: WikiLinks.NoteLinkIndex = WikiLinks.NoteLinkIndex(notes),
        loadHeadings: (PrimerNoteMeta) -> List<HeadingInfo>,
    ): Target? {
        val (note, explicitHeading) = findNote(query, notes, linkIndex) ?: return null
        if (!explicitHeading.isNullOrBlank()) {
            return Target(note = note, heading = explicitHeading)
        }
        val titleForHeading = query.itemTitle.ifBlank { query.cardSubtopic.ifBlank { query.cardTopic } }
        val heading = if (titleForHeading.isNotBlank()) {
            pickHeading(titleForHeading, loadHeadings(note))
        } else {
            null
        }
        return Target(note = note, heading = heading)
    }
}
