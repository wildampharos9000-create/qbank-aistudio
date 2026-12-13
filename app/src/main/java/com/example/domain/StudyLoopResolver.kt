package com.example.domain

import org.json.JSONObject
import java.io.File

/**
 * Pure-Kotlin 360° Study Loop engine connecting Reading Packs, Reviewers, Subject Wiki
 * Reference articles, Question Bank cards, Companion Drills, and offline Formula Sheets.
 */
object StudyLoopResolver {

    data class FormulaEntry(
        val name: String,
        val tex: String,
        val source: String = "",
    )

    data class StudyLoopContext(
        val matchedCardIds: List<String> = emptyList(),
        val totalMatchedCards: Int = 0,
        val companionDrill: DrillPack? = null,
        val formulas: List<FormulaEntry> = emptyList(),
    ) {
        val hasAnyAction: Boolean
            get() = totalMatchedCards > 0 || companionDrill != null || formulas.isNotEmpty()
    }

    private val STRIP_REVIEWER_SUFFIX_RE = Regex("""\s*-\s*reviewer\s*$""", RegexOption.IGNORE_CASE)
    private val DISPLAY_MATH_RE = Regex("""\$\$([\s\S]+?)\$\$""")
    private val INLINE_MATH_RE = Regex("""\$([^$\n]+?)\$""")
    private val HEADING_LINE_RE = Regex("""^#{1,4}\s+(.+)$""")
    private val BOLD_LABEL_RE = Regex("""\*\*([^*]{2,64})\*\*""")
    private val NON_ALNUM_RE = Regex("""[^a-z0-9]+""")

    /**
     * Parses a `QBank App/wiki/_articles/<subject>.map.json` file mapping
     * `bankTopic -> articleSection`. Returns normalized section -> list of bank topic aliases.
     */
    fun parseWikiMapJson(rawJson: String?): Map<String, List<String>> {
        if (rawJson.isNullOrBlank()) return emptyMap()
        return try {
            val obj = JSONObject(rawJson)
            val bySection = LinkedHashMap<String, MutableList<String>>()
            val keys = obj.keys()
            while (keys.hasNext()) {
                val bankTopic = keys.next().trim()
                val section = obj.optString(bankTopic, "").trim()
                if (bankTopic.isNotEmpty() && section.isNotEmpty()) {
                    bySection.getOrPut(section.lowercase()) { ArrayList() }.add(bankTopic)
                }
            }
            bySection
        } catch (_: Exception) {
            emptyMap()
        }
    }

    /** Loads all synced `wiki_maps/<subject>.map.json` files for a subject (or all subjects if blank). */
    fun loadWikiMapsFromDir(contentDir: File, subjectHint: String = ""): Map<String, List<String>> {
        val dir = File(contentDir, QBankRepoSyncEngine.WIKI_MAPS_REL_DIR)
        if (!dir.isDirectory) return emptyMap()
        val files = dir.listFiles { f -> f.isFile && f.name.lowercase().endsWith(".map.json") }
            ?.sortedBy { it.name.lowercase() }
            .orEmpty()
        if (files.isEmpty()) return emptyMap()

        val slugHint = subjectHint.trim().lowercase().replace(NON_ALNUM_RE, "-").trim('-')
        val preferred = if (slugHint.isNotBlank()) {
            files.filter { it.name.lowercase().removeSuffix(".map.json") == slugHint }
        } else {
            emptyList()
        }
        val toRead = preferred.ifEmpty { files }
        val merged = LinkedHashMap<String, MutableList<String>>()
        for (file in toRead) {
            val raw = runCatching { file.readText(Charsets.UTF_8) }.getOrNull() ?: continue
            for ((sec, topics) in parseWikiMapJson(raw)) {
                val target = merged.getOrPut(sec) { ArrayList() }
                for (t in topics) {
                    if (t !in target) target.add(t)
                }
            }
        }
        return merged
    }

    /**
     * Resolves the best matching Question Bank card IDs for a Reading Pack, Reviewer, or Subject
     * Wiki Reference article, ordered **Due → New/Untried → Rest**.
     */
    fun matchCardsForNote(
        note: PrimerNoteMeta,
        allCards: List<QuestionCard>,
        srsMap: Map<String, SrsState> = emptyMap(),
        attemptMap: Map<String, AttemptSummary> = emptyMap(),
        wikiSectionToBankTopics: Map<String, List<String>> = emptyMap(),
        nowMs: Long = System.currentTimeMillis(),
        shuffleBuckets: Boolean = true,
    ): List<String> {
        if (allCards.isEmpty()) return emptyList()
        val visible = allCards.filter { !SpacedRepetitionEngine.isHidden(srsMap[it.id], nowMs) }
        if (visible.isEmpty()) return emptyList()

        val noteSubject = note.subject.ifBlank {
            if (note.type.equals("article", ignoreCase = true)) note.title else ""
        }.trim()
        val sameSubjectCards = if (noteSubject.isNotBlank()) {
            visible.filter { card ->
                subjectsMatch(card.subjectArea, noteSubject)
            }
        } else {
            emptyList()
        }

        // Subject Wiki Reference articles cover the entire subject directly
        if (note.type.equals("article", ignoreCase = true)) {
            val pool = sameSubjectCards.ifEmpty {
                visible.filter { ReadMore.wordOverlap(noteSubject.ifBlank { note.title }, it.subjectArea) >= 0.7 }
            }
            return prioritizeCards(pool, srsMap, attemptMap, nowMs, shuffleBuckets)
        }

        val cleanTitle = cleanNoteTitle(note.title)
        val phrases = buildList {
            if (note.cardTopicHint.isNotBlank()) add(note.cardTopicHint.trim())
            if (cleanTitle.isNotBlank()) add(cleanTitle)
            // Pull reverse aliases from *.map.json if any section key matches this note
            val titleLow = cleanTitle.lowercase()
            for ((secLow, bankTopics) in wikiSectionToBankTopics) {
                if (secLow == titleLow ||
                    secLow.contains(titleLow) ||
                    titleLow.contains(secLow) ||
                    ReadMore.wordOverlap(cleanTitle, secLow) >= 0.6
                ) {
                    addAll(bankTopics)
                }
            }
        }.map { it.trim() }.filter { it.length >= 3 }.distinct()

        if (phrases.isEmpty()) return emptyList()

        val candidatePool = sameSubjectCards.ifEmpty { visible }
        val scored = ArrayList<Pair<QuestionCard, Double>>()

        for (card in candidatePool) {
            val score = scoreCardForPhrases(card, phrases, sameSubject = sameSubjectCards.isNotEmpty())
            if (score >= 0.5) {
                scored.add(card to score)
            }
        }

        val matched = if (scored.isNotEmpty()) {
            scored.sortedByDescending { it.second }.map { it.first }
        } else if (sameSubjectCards.isNotEmpty()) {
            // Soft fallback within the same subject: check question text word overlap so
            // packs whose topic names differ from bank taxonomy still launch useful cards.
            val titleWords = ReadMore.meaningfulWords(phrases.joinToString(" ")).toSet()
            val textHits = if (titleWords.isNotEmpty()) {
                sameSubjectCards.filter { card ->
                    val hay = "${card.topic} ${card.subtopic} ${card.subsubtopic} ${card.q.take(180)}"
                    val hayWords = ReadMore.meaningfulWords(hay).toSet()
                    val hits = titleWords.count { it in hayWords }
                    hits >= 2 || (titleWords.size == 1 && hits == 1)
                }
            } else {
                emptyList()
            }
            textHits.ifEmpty { sameSubjectCards }
        } else {
            emptyList()
        }

        return prioritizeCards(matched, srsMap, attemptMap, nowMs, shuffleBuckets)
    }

    /**
     * Finds the best companion [DrillPack] for a Reading Pack, Reviewer, or Subject Wiki article.
     * Priority: explicit `drill:` frontmatter ID → reverse `pack.reviewer` link → title/lesson overlap.
     */
    fun findCompanionDrill(
        note: PrimerNoteMeta,
        drillPacks: List<DrillPack>,
    ): DrillPack? {
        if (drillPacks.isEmpty()) return null

        // 1. Explicit `drill:` frontmatter ID (e.g. Reviewers: `drill: md1-keys`)
        val explicitId = note.companionDrillId.trim()
        if (explicitId.isNotEmpty()) {
            drillPacks.firstOrNull { it.id.equals(explicitId, ignoreCase = true) }?.let { return it }
            val normExplicit = explicitId.lowercase().replace(NON_ALNUM_RE, "")
            drillPacks.firstOrNull {
                it.id.lowercase().replace(NON_ALNUM_RE, "") == normExplicit
            }?.let { return it }
        }

        val cleanTitle = cleanNoteTitle(note.title)
        val noteSubject = note.subject.ifBlank {
            if (note.type.equals("article", ignoreCase = true)) note.title else ""
        }.trim()

        // 2. Reverse match on DrillPack.reviewer field
        if (note.title.isNotBlank()) {
            drillPacks.firstOrNull { pack ->
                val rev = pack.reviewer.trim()
                rev.isNotEmpty() && (
                    rev.equals(note.title, ignoreCase = true) ||
                        rev.equals(cleanTitle, ignoreCase = true) ||
                        cleanNoteTitle(rev).equals(cleanTitle, ignoreCase = true)
                    )
            }?.let { return it }
        }

        // 3. Subject Wiki Reference article -> first drill pack for that subject
        if (note.type.equals("article", ignoreCase = true) && noteSubject.isNotBlank()) {
            val subjectDrills = drillPacks.filter { subjectsMatch(it.subject, noteSubject) }
            if (subjectDrills.isNotEmpty()) {
                return subjectDrills.firstOrNull { it.kind == DrillPackKind.TOPIC } ?: subjectDrills.first()
            }
        }

        // 4. Score overlap between note title / cardTopicHint and drill pack title / lesson
        val queries = listOf(cleanTitle, note.cardTopicHint.trim()).filter { it.length >= 3 }.distinct()
        if (queries.isEmpty()) return null

        var bestPack: DrillPack? = null
        var bestScore = 0.0
        for (pack in drillPacks) {
            val packTarget = "${pack.title} ${pack.lesson}".trim()
            if (packTarget.isEmpty()) continue
            var s = 0.0
            val pLow = pack.title.trim().lowercase()
            for (q in queries) {
                val qLow = q.lowercase()
                if (pLow == qLow || (qLow.length >= 5 && (pLow.contains(qLow) || qLow.contains(pLow)))) {
                    s = maxOf(s, 0.95)
                } else {
                    s = maxOf(s, ReadMore.wordOverlap(q, packTarget))
                    s = maxOf(s, ReadMore.wordOverlap(pack.title, q) * 0.95)
                }
            }
            if (s <= 0.0) continue
            val sameSubject = noteSubject.isBlank() || subjectsMatch(pack.subject, noteSubject)
            if (!sameSubject) s *= 0.72
            // Small preference for lesson drills on reviewers and topic drills on general packs
            if (note.type.equals("reviewer", ignoreCase = true) && pack.kind == DrillPackKind.LESSON) {
                s += 0.04
            }
            if (s > bestScore) {
                bestScore = s
                bestPack = pack
            }
        }
        return if (bestScore >= 0.55) bestPack else null
    }

    /**
     * Builds an offline Formula Sheet for [note] by combining:
     * 1. Curated formulas from [companionDrill] (if available),
     * 2. Formula tables/lists/equations inside the note's `Appendix A` / Formula sections, and
     * 3. Standalone `$$...$$` display equations in the body (labeled by nearest heading/bold label).
     */
    fun extractFormulas(
        markdown: String,
        companionDrill: DrillPack? = null,
        maxCount: Int = 48,
    ): List<FormulaEntry> {
        val out = ArrayList<FormulaEntry>()
        val seenTex = HashSet<String>()

        fun addUnique(name: String, rawTex: String, source: String) {
            if (out.size >= maxCount) return
            val cleaned = cleanFormulaTex(rawTex)
            if (cleaned.length < 3) return
            // Skip plain numeric answers or single variables without operators/relations
            if (!cleaned.contains('=') && !cleaned.contains('\\') && !cleaned.contains('^') && !cleaned.contains('/')) {
                return
            }
            val normKey = cleaned.replace(Regex("\\s+"), "").lowercase()
            if (!seenTex.add(normKey)) return
            out.add(
                FormulaEntry(
                    name = name.trim().ifBlank { "Equation ${out.size + 1}" },
                    tex = cleaned,
                    source = source,
                ),
            )
        }

        // 1. Curated drillbank / lesson drill formulas first (highest signal-to-noise)
        companionDrill?.formulas?.forEach { (name, tex) ->
            addUnique(name = name, rawTex = tex, source = companionDrill.title)
        }

        if (markdown.isBlank()) return out

        val lines = markdown.replace("\r\n", "\n").lines()
        var currentHeading = ""
        var inFormulaSection = false
        var insideExampleCallout = false
        var i = 0

        // Pass A: Prefer Appendix A / Formula Summary / Solving Guide sections
        while (i < lines.size && out.size < maxCount) {
            val rawLine = lines[i]
            val trimmed = rawLine.trim()
            val hMatch = HEADING_LINE_RE.matchEntire(trimmed)
            if (hMatch != null) {
                currentHeading = hMatch.groupValues[1].replace(Regex("[*_`]"), "").trim()
                val hLow = currentHeading.lowercase()
                inFormulaSection = "appendix a" in hLow || "formula" in hLow || "equation" in hLow || "solving guide" in hLow
                insideExampleCallout = false
                i++
                continue
            }
            if (trimmed.startsWith("> [!example]", ignoreCase = true) ||
                trimmed.startsWith("> [!question]", ignoreCase = true)
            ) {
                insideExampleCallout = true
                i++
                continue
            }
            if (insideExampleCallout && !trimmed.startsWith(">")) {
                insideExampleCallout = false
            }

            if (inFormulaSection && !insideExampleCallout) {
                // Markdown table row: | Name | $formula$ | ... |
                if (trimmed.startsWith("|") && trimmed.endsWith("|") && !trimmed.contains("---")) {
                    val cells = trimmed.trim('|').split('|').map { it.trim() }
                    if (cells.size >= 2) {
                        val eqCell = cells.firstOrNull { it.contains('$') }
                        val nameCell = cells.firstOrNull { !it.contains('$') && it.isNotBlank() }
                        if (eqCell != null) {
                            val tex = extractTexFromCell(eqCell)
                            if (tex.isNotBlank()) {
                                addUnique(
                                    name = (nameCell ?: currentHeading).replace(Regex("[*_`]"), ""),
                                    rawTex = tex,
                                    source = currentHeading,
                                )
                            }
                        }
                    }
                    i++
                    continue
                }
                // Bullet / line with inline math in a formula section: - **Lead:** $l = np$
                val inlineEqs = INLINE_MATH_RE.findAll(trimmed).toList()
                if (inlineEqs.isNotEmpty() && !trimmed.startsWith("$$")) {
                    val label = BOLD_LABEL_RE.find(trimmed)?.groupValues?.getOrNull(1)
                        ?: trimmed.substringBefore('$').trimStart('-', '*', '>', ' ').trimEnd(':', '—', '-', ' ')
                    for (m in inlineEqs) {
                        val candidate = m.groupValues[1].trim()
                        if (candidate.contains('=')) {
                            addUnique(name = label.ifBlank { currentHeading }, rawTex = candidate, source = currentHeading)
                        }
                    }
                }
            }
            i++
        }

        // Pass B: Standalone display equations `$$...$$` across the note (skipping worked examples)
        currentHeading = ""
        insideExampleCallout = false
        var inExampleSection = false
        var lastLabel = ""
        val sb = StringBuilder()
        var inDisplayBlock = false
        for (rawLine in lines) {
            if (out.size >= maxCount) break
            val trimmed = rawLine.trim()
            val hMatch = HEADING_LINE_RE.matchEntire(trimmed)
            if (hMatch != null) {
                currentHeading = hMatch.groupValues[1].replace(Regex("[*_`]"), "").trim()
                val hLow = currentHeading.lowercase()
                inExampleSection = "example" in hLow || "sample problem" in hLow || "worked problem" in hLow
                lastLabel = ""
                insideExampleCallout = false
                inDisplayBlock = false
                sb.clear()
                continue
            }
            if (trimmed.startsWith("> [!example]", ignoreCase = true) ||
                trimmed.startsWith("> [!question]", ignoreCase = true)
            ) {
                insideExampleCallout = true
                continue
            }
            if (insideExampleCallout && !trimmed.startsWith(">")) {
                insideExampleCallout = false
            }
            if (insideExampleCallout || inExampleSection) continue

            val stripped = trimmed.removePrefix(">").trim()
            if (!inDisplayBlock) {
                // Single-line $$...$$
                val single = DISPLAY_MATH_RE.find(stripped)
                if (single != null) {
                    val tex = single.groupValues[1].trim()
                    addUnique(
                        name = lastLabel.ifBlank { currentHeading },
                        rawTex = tex,
                        source = currentHeading,
                    )
                    continue
                }
                if (stripped.startsWith("$$")) {
                    inDisplayBlock = true
                    sb.clear()
                    sb.append(stripped.removePrefix("$$")).append('\n')
                    continue
                }
                // Capture bold phrase or short lead-in line as label for the next display equation
                BOLD_LABEL_RE.find(stripped)?.groupValues?.getOrNull(1)?.let { bold ->
                    if (bold.length in 3..64) lastLabel = bold
                } ?: run {
                    if (stripped.endsWith(":") && stripped.length in 4..72 && !stripped.contains('$')) {
                        lastLabel = stripped.trimEnd(':').trimStart('-', '*', ' ')
                    }
                }
            } else {
                val closeIdx = stripped.indexOf("$$")
                if (closeIdx >= 0) {
                    sb.append(stripped.substring(0, closeIdx))
                    inDisplayBlock = false
                    addUnique(
                        name = lastLabel.ifBlank { currentHeading },
                        rawTex = sb.toString().trim(),
                        source = currentHeading,
                    )
                    sb.clear()
                } else {
                    sb.append(stripped).append('\n')
                }
            }
        }

        return out
    }

    /**
     * Resolves the best teaching note & section heading for a Question Bank card
     * (Reading Pack → Reviewer → Subject Wiki Reference fallback).
     */
    fun findNoteForCard(
        card: QuestionCard,
        notes: List<PrimerNoteMeta>,
        linkIndex: WikiLinks.NoteLinkIndex = WikiLinks.NoteLinkIndex(notes),
    ): Pair<PrimerNoteMeta, String?>? {
        if (notes.isEmpty()) return null
        val query = ReadMore.Query(
            itemTitle = card.subsubtopic.ifBlank { card.subtopic.ifBlank { card.topic } },
            packSubject = card.subjectArea,
            cardTopic = card.topic,
            cardSubtopic = card.subtopic,
        )
        return ReadMore.findNote(query, notes, linkIndex)
    }

    /** Computes the full StudyLoopContext for a loaded note. */
    fun resolveForNote(
        note: PrimerNoteMeta,
        markdown: String,
        allCards: List<QuestionCard>,
        drillPacks: List<DrillPack>,
        srsMap: Map<String, SrsState>,
        attemptMap: Map<String, AttemptSummary>,
        wikiSectionToBankTopics: Map<String, List<String>> = emptyMap(),
        nowMs: Long = System.currentTimeMillis(),
    ): StudyLoopContext {
        val matchedIds = matchCardsForNote(
            note = note,
            allCards = allCards,
            srsMap = srsMap,
            attemptMap = attemptMap,
            wikiSectionToBankTopics = wikiSectionToBankTopics,
            nowMs = nowMs,
        )
        val drill = findCompanionDrill(note, drillPacks)
        val formulas = extractFormulas(markdown, drill)
        return StudyLoopContext(
            matchedCardIds = matchedIds,
            totalMatchedCards = matchedIds.size,
            companionDrill = drill,
            formulas = formulas,
        )
    }

    private fun cleanNoteTitle(title: String): String =
        STRIP_REVIEWER_SUFFIX_RE.replace(title.trim(), "").trim()

    private fun subjectsMatch(a: String, b: String): Boolean {
        val na = a.trim().lowercase()
        val nb = b.trim().lowercase()
        if (na.isEmpty() || nb.isEmpty()) return false
        if (na == nb) return true
        val normA = na.replace(NON_ALNUM_RE, " ").trim()
        val normB = nb.replace(NON_ALNUM_RE, " ").trim()
        if (normA == normB) return true
        // Handle common short/long subject names (e.g. "Power Plant Engineering" vs "Power Plant Design with Renewable Energy")
        return ReadMore.wordOverlap(normA, normB) >= 0.75 || ReadMore.wordOverlap(normB, normA) >= 0.75
    }

    private fun scoreCardForPhrases(
        card: QuestionCard,
        phrases: List<String>,
        sameSubject: Boolean,
    ): Double {
        val fields = listOf(card.topic, card.subtopic, card.subsubtopic).filter { it.isNotBlank() }
        if (fields.isEmpty()) return 0.0
        val combined = fields.joinToString(" ")
        var best = 0.0
        for (phrase in phrases) {
            val pLow = phrase.lowercase()
            for (f in fields) {
                val fLow = f.trim().lowercase()
                if (fLow == pLow || (pLow.length >= 5 && (fLow.contains(pLow) || pLow.contains(fLow)))) {
                    best = maxOf(best, 1.0)
                }
            }
            if (best < 1.0) {
                best = maxOf(best, ReadMore.wordOverlap(phrase, combined))
                best = maxOf(best, ReadMore.wordOverlap(combined, phrase) * 0.9)
            }
        }
        return if (sameSubject) best else best * 0.8
    }

    private fun prioritizeCards(
        cards: List<QuestionCard>,
        srsMap: Map<String, SrsState>,
        attemptMap: Map<String, AttemptSummary>,
        nowMs: Long,
        shuffleBuckets: Boolean,
    ): List<String> {
        val due = ArrayList<String>()
        val untried = ArrayList<String>()
        val rest = ArrayList<String>()
        for (c in cards) {
            val s = srsMap[c.id]
            when {
                s != null && SpacedRepetitionEngine.isDue(s, nowMs) -> due.add(c.id)
                attemptMap[c.id] == null && s == null -> untried.add(c.id)
                else -> rest.add(c.id)
            }
        }
        if (shuffleBuckets) {
            untried.shuffle()
            rest.shuffle()
        }
        return due + untried + rest
    }

    private fun extractTexFromCell(cell: String): String {
        val display = DISPLAY_MATH_RE.find(cell)?.groupValues?.getOrNull(1)?.trim()
        if (!display.isNullOrBlank()) return display
        val inlines = INLINE_MATH_RE.findAll(cell).map { it.groupValues[1].trim() }.toList()
        return inlines.firstOrNull { it.contains('=') } ?: inlines.firstOrNull().orEmpty()
    }

    private fun cleanFormulaTex(raw: String): String =
        raw.trim()
            .removePrefix("$$")
            .removeSuffix("$$")
            .removePrefix("$")
            .removeSuffix("$")
            .trim()
}
