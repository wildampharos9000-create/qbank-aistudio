package com.example.domain

/**
 * Single source of truth for canonicalizing known subject name variants across the live `qbank`
 * repository (`notes/`, `bank/`, `QBank App/wiki/_articles/`, `QBank App/study/`, `drillbank/`,
 * and `notes/Topic Web Roadmap.md`) so Library cards, Subject Wiki `Reference` chips, Topic Web
 * Roadmaps, and 360° Study Loop lookups never duplicate or orphan a subject.
 *
 * Confirmed aliases audited against live `wildampharos9000-create/qbank` (`TOPIC OUTLINE.md`):
 * - `Materials Science and Engineering` -> `Materials Science and Engineering for ME` (MDSP)
 * - `Air Conditioning and Ventilation` -> `Air-conditioning and Ventilation Systems` (PIPE)
 * - `Instrumentation and Control` -> `Control Engineering` (PIPE)
 * - `Power Plant Engineering` -> `Power Plant Design with Renewable Energy` (PIPE)
 *   (Note: `Renewable Energy and Energy Management` is a distinct PIPE subject and MUST NOT
 *    be aliased here.)
 */
object SubjectAliases {

    private val CANONICAL_BY_LOWER: Map<String, String> = mapOf(
        "materials science and engineering" to "Materials Science and Engineering for ME",
        "materials science & engineering" to "Materials Science and Engineering for ME",
        "materials science and engineering for me" to "Materials Science and Engineering for ME",
        "air conditioning and ventilation" to "Air-conditioning and Ventilation Systems",
        "air-conditioning and ventilation" to "Air-conditioning and Ventilation Systems",
        "air conditioning and ventilation systems" to "Air-conditioning and Ventilation Systems",
        "air-conditioning and ventilation systems" to "Air-conditioning and Ventilation Systems",
        "instrumentation and control" to "Control Engineering",
        "instrumentation & control" to "Control Engineering",
        "control engineering" to "Control Engineering",
        "power plant engineering" to "Power Plant Design with Renewable Energy",
        "power plant design with renewable energy" to "Power Plant Design with Renewable Energy",
    )

    /**
     * Fallback board group for valid Subject Wiki / standalone subjects that exist in `qbank`
     * without a `###` heading in `TOPIC OUTLINE.md` (e.g. `Numerical Methods` under MESL).
     */
    private val FALLBACK_BOARD_GROUP_BY_LOWER: Map<String, String> = mapOf(
        "numerical methods" to "MESL",
    )

    /**
     * Fallback Subject Wiki Reference mapping when a course does not yet have its own dedicated
     * article in `QBank App/wiki/_articles/`. Exact direct articles always win if added later.
     */
    private val FALLBACK_WIKI_SUBJECT_BY_LOWER: Map<String, String> = mapOf(
        "differential equations" to "Numerical Methods",
    )

    private val NON_ALNUM_RE = Regex("[^a-z0-9]+")

    /**
     * Returns the canonical subject name matching `TOPIC OUTLINE.md` when [raw] is a known alias
     * or case/punctuation variant, while preserving distinct subjects untouched.
     */
    fun canonicalSubject(raw: String, outline: Taxonomy.Outline? = null): String {
        val trimmed = raw.trim()
        if (trimmed.isEmpty()) return ""
        val lower = trimmed.lowercase()
        CANONICAL_BY_LOWER[lower]?.let { canonical ->
            return outline?.bySubjectLower?.get(canonical.lowercase())?.name ?: canonical
        }
        outline?.bySubjectLower?.get(lower)?.name?.let { return it }
        return trimmed
    }

    /** Normalized lowercase key after canonicalization. */
    fun canonicalKey(raw: String, outline: Taxonomy.Outline? = null): String =
        canonicalSubject(raw, outline).trim().lowercase()

    /**
     * Resolves a fallback board group for known standalone subjects absent from `TOPIC OUTLINE.md`
     * (e.g., `Numerical Methods` -> `"MESL"`). Returns null for ungrouped/universal subjects.
     */
    fun fallbackBoardGroup(subject: String): String? {
        val key = canonicalKey(subject)
        return FALLBACK_BOARD_GROUP_BY_LOWER[key]
    }

    /**
     * Resolves the best Subject Wiki Reference article for [subject]:
     * 1. Exact lowercase match
     * 2. Canonicalized subject match
     * 3. Curated fallback Reference article (e.g., `Differential Equations` -> `Numerical Methods`
     *    when `Differential Equations.md` is not present in `wiki/_articles/` yet)
     */
    fun resolveWikiArticle(
        subject: String,
        wikiBySubject: Map<String, PrimerNoteMeta>,
        outline: Taxonomy.Outline? = null,
    ): PrimerNoteMeta? {
        if (subject.isBlank() || wikiBySubject.isEmpty()) return null
        val rawLower = subject.trim().lowercase()
        wikiBySubject[rawLower]?.let { return it }

        val canonicalLower = canonicalKey(subject, outline)
        if (canonicalLower.isNotEmpty()) {
            wikiBySubject[canonicalLower]?.let { return it }
            FALLBACK_WIKI_SUBJECT_BY_LOWER[canonicalLower]?.let { fallbackSubj ->
                wikiBySubject[fallbackSubj.lowercase()]?.let { return it }
            }
        }
        return null
    }

    /**
     * Returns true when [resolveWikiArticle] returns a fallback article from a closely related
     * subject rather than an exact-title article for [subject].
     */
    fun isFallbackWikiArticle(
        subject: String,
        article: PrimerNoteMeta?,
        outline: Taxonomy.Outline? = null,
    ): Boolean {
        if (article == null || subject.isBlank()) return false
        val subjKey = canonicalKey(subject, outline)
        val artKey = canonicalKey(article.subject.ifBlank { article.title }, outline)
        return subjKey.isNotEmpty() && artKey.isNotEmpty() && subjKey != artKey
    }

    /** Returns the slug used to match `wiki_maps/<slug>.map.json` after canonicalizing [subject]. */
    fun wikiMapSlug(subject: String, outline: Taxonomy.Outline? = null): String =
        canonicalSubject(subject, outline)
            .trim()
            .lowercase()
            .replace(NON_ALNUM_RE, "-")
            .trim('-')
}
