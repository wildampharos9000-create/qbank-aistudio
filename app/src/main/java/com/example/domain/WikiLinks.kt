package com.example.domain

/**
 * Pure Kotlin Obsidian `[[wiki link]]` resolver ported from `qbank-slim/QBank App/web/js/store.js`
 * (`indexPrimers` / `resolveWikilink`).
 */
object WikiLinks {

    private val LEADING_NUMBER_RE = Regex("^[\\d.]+\\s*[-–—]?\\s*")
    private val SANITIZE_RE = Regex("""[\\/:*?"<>|]""")
    private val TRAILING_SLASH_RE = Regex("""\\+\s*$""")

    data class ParsedTarget(
        val noteName: String,
        val heading: String?,
    )

    /** Splits `"Note name#Heading|Alias"` into `(noteName = "Note name", heading = "Heading")`. */
    fun parseTarget(rawTarget: String): ParsedTarget {
        val beforePipe = rawTarget.substringBefore('|')
        val hashIdx = beforePipe.indexOf('#')
        val notePart = (if (hashIdx >= 0) beforePipe.substring(0, hashIdx) else beforePipe)
            .replace(TRAILING_SLASH_RE, "")
            .trim()
        val headingPart = if (hashIdx >= 0) {
            beforePipe.substring(hashIdx + 1).trim().ifEmpty { null }
        } else {
            null
        }
        return ParsedTarget(noteName = notePart, heading = headingPart)
    }

    /** Precomputed lookup index built once when `notes_index.json` loads. */
    class NoteLinkIndex(val notes: List<PrimerNoteMeta>) {
        private val byTitle: Map<String, PrimerNoteMeta>
        private val lowerPaths: List<Pair<String, PrimerNoteMeta>>

        init {
            val map = HashMap<String, PrimerNoteMeta>(notes.size * 2)
            for (n in notes) {
                val tKey = n.title.trim().lowercase()
                val prev = map[tKey]
                if (prev == null || n.path.count { it == '/' } < prev.path.count { it == '/' }) {
                    map[tKey] = n
                }
                val stripped = tKey.replace(LEADING_NUMBER_RE, "").trim()
                if (stripped.isNotEmpty() && stripped !in map) {
                    map[stripped] = n
                }
            }
            byTitle = map
            lowerPaths = notes.map { it.path.lowercase() to it }
        }

        /**
         * Resolves a wiki link target (e.g. `"P1.1 Introduction, Systems, and Basic Concepts#Zeroth Law"`)
         * to its [PrimerNoteMeta], or `null` if no note matches.
         */
        fun resolve(target: String): PrimerNoteMeta? {
            val raw = parseTarget(target).noteName
            if (raw.isEmpty()) return null
            val t = raw.lowercase()
            val candidates = ArrayList<String>(3)
            candidates.add(t)
            val sanitized = t.replace(SANITIZE_RE, "-")
            if (sanitized != t) candidates.add(sanitized)
            val slashIdx = t.lastIndexOf('/')
            if (slashIdx >= 0 && slashIdx + 1 < t.length) {
                candidates.add(t.substring(slashIdx + 1))
            }
            for (c in candidates) {
                byTitle[c]?.let { return it }
                val stripped = c.replace(LEADING_NUMBER_RE, "").trim()
                if (stripped.isNotEmpty()) {
                    byTitle[stripped]?.let { return it }
                }
            }
            val suffix = "$t.md"
            val slashSuffix = "/$suffix"
            for ((pth, note) in lowerPaths) {
                if (pth == suffix || pth.endsWith(slashSuffix)) {
                    return note
                }
            }
            return null
        }
    }

    fun normalizeHeadingKey(heading: String): String =
        heading.lowercase()
            .replace(Regex("[^a-z0-9]+"), " ")
            .trim()
}
