package com.example.domain

import kotlin.random.Random

/**
 * Search-language parser and bulk card-browser helpers, ported from the original web app's
 * `cards.js` (`parseQuery`, `isState`, `propOf`, `dupKey`, `replacePlan`, `parseDays`).
 *
 * Supported terms (ANDed; prefix with `-` to negate; quotes allow spaces):
 * - Plain words / `"exact phrase"` — searched across stem, choices, answer text, filing path, ID
 * - `subject:` (older `area:` still accepted), `topic:`, `sub:` / `subtopic:`, `ss:` / `subsub:` / `subsubtopic:`
 *   (use `:none` for empty)
 * - `source:` / `sheet:` / `deck:`, `group:`, `id:`
 * - `type:mcq|problem|direct|none`
 * - `status:confirmed|unchecked|unknown` (prefix match)
 * - `is:due|review|rotation|new|flagged|suspended|buried|edited|starred|marked|missed|problem|mcq`
 * - `flag:0-7` or `flag:red|orange|green|blue|pink|turquoise|purple|none`
 * - `has:notes|note|correction|basis|problem|answer|source`
 * - `prop:ivl|reps|lapses|ease|due` with `>`, `<`, `>=`, `<=`, `=`, `!=` and a number
 */
object CardQuery {

    private val TOKEN_REGEX = Regex("""(-)?(?:([a-zA-Z]+):)?(?:"([^"]*)"?|([^\s"]+))""")
    private val PROP_REGEX = Regex("""^(ivl|reps|lapses|ease|due)(>=|<=|!=|>|<|=)(-?\d+(?:\.\d+)?)$""")

    private val FLAG_NAMES = mapOf(
        "none" to 0,
        "red" to 1,
        "orange" to 2,
        "green" to 3,
        "blue" to 4,
        "pink" to 5,
        "turquoise" to 6,
        "purple" to 7,
    )

    private val VALID_IS_STATES = setOf(
        "due", "review", "rotation", "new", "flagged", "suspended",
        "buried", "edited", "starred", "marked", "bookmarked", "missed", "problem", "mcq",
    )

    enum class ReplaceScope(val key: String, val label: String) {
        ALL("all", "All text"),
        QUESTION("q", "Question"),
        OPTIONS("opts", "Options"),
        ANSWER_TEXT("answerText", "Answer text"),
        MY_NOTES("myNotes", "My notes"),
    }

    data class CardEvalContext(
        val srsMap: Map<String, SrsState>,
        val attemptMap: Map<String, AttemptSummary>,
        val bookmarks: Set<String>,
        val now: Long = System.currentTimeMillis(),
        val editedIds: Set<String> = emptySet(),
    )

    data class ParsedQuery(
        val terms: List<(QuestionCard, CardEvalContext) -> Boolean>,
        val errors: List<String>,
    ) {
        val termCount: Int get() = terms.size

        fun matches(card: QuestionCard, ctx: CardEvalContext): Boolean {
            for (term in terms) {
                if (!term(card, ctx)) return false
            }
            return true
        }
    }

    data class TipItem(val syntax: String, val insertToken: String, val description: String)

    val searchTips: List<TipItem> = listOf(
        TipItem("flywheel rim", "flywheel rim", "Both words, anywhere on the card"),
        TipItem("\"belt drive\"", "\"belt drive\"", "The exact phrase"),
        TipItem("-spring", "-spring", "Cards without the word"),
        TipItem("subject:\"Machine Design 1\"", "subject:\"Machine Design 1\"", "Subject contains text"),
        TipItem("group:mdsp", "group:mdsp", "Board group (mesl, pipe, mdsp)"),
        TipItem("topic:\"gear trains\"", "topic:\"gear trains\"", "Topic (also sub:, ss:)"),
        TipItem("source:refresher", "source:refresher", "Source file, group, or sheet"),
        TipItem("type:mcq  type:problem", "type:mcq", "Card type (mcq, problem, direct, none)"),
        TipItem("status:unchecked", "status:unchecked", "Answer verification status"),
        TipItem("is:due  is:new  is:suspended", "is:due", "Also buried, flagged, edited, starred, missed"),
        TipItem("flag:1  flag:red", "flag:red", "Flag colour (1–7 or name; flag:0 has none)"),
        TipItem("prop:ivl>10", "prop:ivl>10", "Interval in days (also reps, lapses, ease, due)"),
        TipItem("has:notes", "has:notes", "Also correction, basis, problem, answer, source"),
        TipItem("subject:none", "subject:none", "Not filed under a subject"),
    )

    fun typeKey(card: QuestionCard): String {
        if (card.isProblemType) return "problem"
        val t = card.type
        if (Regex("direct", RegexOption.IGNORE_CASE).containsMatchIn(t)) return "direct"
        if (Regex("theory|mcq|multiple", RegexOption.IGNORE_CASE).containsMatchIn(t)) return "mcq"
        return "none"
    }

    fun isState(word: String, card: QuestionCard, ctx: CardEvalContext): Boolean {
        val s = ctx.srsMap[card.id]
        val now = ctx.now
        return when (word.lowercase()) {
            "due" -> SpacedRepetitionEngine.isDue(s, now)
            "review", "rotation" -> s != null && !SpacedRepetitionEngine.isNew(s)
            "new" -> SpacedRepetitionEngine.isNew(s) && !SpacedRepetitionEngine.isHidden(s, now)
            "flagged" -> (s?.flagColor ?: 0) > 0
            "suspended" -> s?.suspended == true
            "buried" -> s != null && s.buriedUntil > now
            "edited" -> card.edited || card.id in ctx.editedIds
            "starred", "marked", "bookmarked" -> card.id in ctx.bookmarks
            "missed" -> {
                val a = ctx.attemptMap[card.id]
                a != null && !a.lastCorrect
            }
            "problem" -> card.isProblemType
            "mcq" -> card.isMcq
            else -> false
        }
    }

    fun propOf(name: String, srs: SrsState?, now: Long): Double {
        val fresh = SpacedRepetitionEngine.isNew(srs)
        return when (name.lowercase()) {
            "ivl" -> if (fresh) 0.0 else (srs?.ivl ?: 0).toDouble()
            "reps" -> (srs?.reps ?: 0).toDouble()
            "lapses" -> (srs?.lapses ?: 0).toDouble()
            "ease" -> if (fresh) 0.0 else (srs?.ef ?: 2.5)
            "due" -> if (fresh) Double.POSITIVE_INFINITY else ((srs!!.due - now).toDouble() / SpacedRepetitionEngine.DAY_MS)
            else -> Double.NaN
        }
    }

    fun cmpNum(a: Double, op: String, b: Double): Boolean {
        if (a.isNaN() || b.isNaN()) return false
        return when (op) {
            ">" -> a > b
            "<" -> a < b
            ">=" -> a >= b
            "<=" -> a <= b
            "!=" -> a != b
            "=" -> a == b
            else -> false
        }
    }

    /** Question text reduced to lowercase alphanumeric words, for duplicate detection. */
    fun dupKey(card: QuestionCard): String =
        card.q.lowercase()
            .replace(Regex("<[^>]+>"), " ")
            .replace(Regex("[^a-z0-9]+"), " ")
            .trim()

    fun haystack(card: QuestionCard): String = buildString {
        append(card.q).append(' ')
        for (v in card.choices.values) append(v).append(' ')
        append(card.answerText).append(' ')
        append(card.subjectArea).append(' ')
        append(card.topic).append(' ')
        append(card.subtopic).append(' ')
        append(card.subsubtopic).append(' ')
        append(card.id)
    }.lowercase()

    fun parseQuery(input: String): ParsedQuery {
        val terms = mutableListOf<(QuestionCard, CardEvalContext) -> Boolean>()
        val errors = mutableListOf<String>()
        if (input.isBlank()) return ParsedQuery(terms, errors)

        for (match in TOKEN_REGEX.findAll(input)) {
            if (match.value.isEmpty()) continue
            val neg = match.groupValues[1].isNotEmpty()
            val key = match.groupValues[2].lowercase()
            val rawVal = if (match.groups[3] != null) match.groupValues[3] else match.groupValues[4]
            val lv = rawVal.lowercase().trim()

            val predicate: ((QuestionCard, CardEvalContext) -> Boolean)? = when (key) {
                // "area" is the old name, kept so earlier saved searches still work.
                "subject", "area" -> { card, _ ->
                    if (lv == "none") card.subjectArea.isBlank()
                    else card.subjectArea.lowercase().contains(lv)
                }
                "topic" -> { card, _ ->
                    if (lv == "none") card.topic.isBlank()
                    else card.topic.lowercase().contains(lv)
                }
                "sub", "subtopic" -> { card, _ ->
                    if (lv == "none") card.subtopic.isBlank()
                    else card.subtopic.lowercase().contains(lv)
                }
                "ss", "subsub", "subsubtopic" -> { card, _ ->
                    if (lv == "none") card.subsubtopic.isBlank()
                    else card.subsubtopic.lowercase().contains(lv)
                }
                "source", "sheet", "deck" -> { card, _ ->
                    "${card.group} ${card.sheet} ${card.source}".lowercase().contains(lv)
                }
                "group" -> { card, _ ->
                    card.group.lowercase().contains(lv)
                }
                "id" -> { card, _ ->
                    card.id.lowercase().contains(lv)
                }
                "type" -> {
                    val tk = when {
                        Regex("^(mcq|theory|multiple)").containsMatchIn(lv) -> "mcq"
                        Regex("^(problem|solv|ps)").containsMatchIn(lv) -> "problem"
                        Regex("^direct").containsMatchIn(lv) -> "direct"
                        Regex("^(none|blank|notset)").containsMatchIn(lv) -> "none"
                        else -> null
                    }
                    if (tk == null) {
                        errors.add("type:$rawVal")
                        null
                    } else {
                        { card, _ -> typeKey(card) == tk }
                    }
                }
                "status" -> { card, _ ->
                    (card.status.ifBlank { "unknown" }).lowercase().startsWith(lv)
                }
                "is" -> {
                    if (lv !in VALID_IS_STATES) {
                        errors.add("is:$rawVal")
                        null
                    } else {
                        { card, ctx -> isState(lv, card, ctx) }
                    }
                }
                "flag" -> {
                    val fn = if (Regex("^\\d$").matches(lv)) lv.toIntOrNull() else FLAG_NAMES[lv]
                    if (fn == null || fn !in 0..7) {
                        errors.add("flag:$rawVal")
                        null
                    } else {
                        { card, ctx -> (ctx.srsMap[card.id]?.flagColor ?: 0) == fn }
                    }
                }
                "has" -> {
                    val getter: ((QuestionCard) -> String)? = when (lv) {
                        "notes", "note" -> { c -> c.myNotes }
                        "correction" -> { c -> c.correction }
                        "basis" -> { c -> c.basis }
                        "problem" -> { c -> c.flag }
                        "answer" -> { c -> c.answerText }
                        "source" -> { c -> c.source }
                        else -> null
                    }
                    if (getter == null) {
                        errors.add("has:$rawVal")
                        null
                    } else {
                        { card, _ -> getter(card).trim().isNotEmpty() }
                    }
                }
                "prop" -> {
                    val pm = PROP_REGEX.find(lv)
                    if (pm == null) {
                        errors.add("prop:$rawVal")
                        null
                    } else {
                        val propName = pm.groupValues[1]
                        val op = pm.groupValues[2]
                        val num = pm.groupValues[3].toDouble()
                        val pred: (QuestionCard, CardEvalContext) -> Boolean = { card, ctx ->
                            cmpNum(propOf(propName, ctx.srsMap[card.id], ctx.now), op, num)
                        }
                        pred
                    }
                }
                else -> {
                    val word = if (key.isNotEmpty()) "$key:$lv" else lv
                    if (word.isEmpty()) null
                    else { card, _ -> haystack(card).contains(word) }
                }
            }

            if (predicate != null) {
                terms.add(if (neg) { card, ctx -> !predicate(card, ctx) } else predicate)
            }
        }
        return ParsedQuery(terms, errors)
    }

    /**
     * Parses a due-date offset string like `"0"`, `"3"`, or `"1-7"`.
     * Returns an inclusive day range, or null if invalid.
     */
    fun parseDueDaysRange(input: String): IntRange? {
        val m = Regex("""^\s*(\d+)\s*(?:-\s*(\d+))?\s*$""").find(input) ?: return null
        val a = m.groupValues[1].toIntOrNull() ?: return null
        val b = if (m.groupValues[2].isNotEmpty()) m.groupValues[2].toIntOrNull() ?: return null else a
        return if (b < a) b..a else a..b
    }

    fun pickDayInRange(range: IntRange, random: Random = Random.Default): Int =
        if (range.first == range.last) range.first else random.nextInt(range.first, range.last + 1)

    /**
     * Builds a map of `cardId -> changedFields` for a bulk find-and-replace operation,
     * matching `replacePlan` in `cards.js`.
     */
    fun buildFindReplacePlan(
        cards: List<QuestionCard>,
        find: String,
        replaceWith: String,
        scope: ReplaceScope,
        matchCase: Boolean,
    ): Map<String, Map<String, String>> {
        if (find.isEmpty()) return emptyMap()
        val options = if (matchCase) emptySet() else setOf(RegexOption.IGNORE_CASE)
        val regex = Regex(Regex.escape(find), options)
        val fields = when (scope) {
            ReplaceScope.ALL -> listOf("q", "A", "B", "C", "D", "answerText", "myNotes")
            ReplaceScope.QUESTION -> listOf("q")
            ReplaceScope.OPTIONS -> listOf("A", "B", "C", "D")
            ReplaceScope.ANSWER_TEXT -> listOf("answerText")
            ReplaceScope.MY_NOTES -> listOf("myNotes")
        }

        val plan = LinkedHashMap<String, Map<String, String>>()
        for (card in cards) {
            val changes = LinkedHashMap<String, String>()
            for (field in fields) {
                val current = when (field) {
                    "q" -> card.q
                    "A", "B", "C", "D" -> card.choices[field].orEmpty()
                    "answerText" -> card.answerText
                    "myNotes" -> card.myNotes
                    else -> ""
                }
                if (current.isEmpty()) continue
                val updated = regex.replace(current) { replaceWith }
                if (updated != current) {
                    changes[field] = updated
                }
            }
            if (changes.isNotEmpty()) {
                plan[card.id] = changes
            }
        }
        return plan
    }

    /** Returns the set of duplicate `dupKey`s that appear more than once in [cards]. */
    fun duplicateKeys(cards: List<QuestionCard>): Set<String> {
        val counts = HashMap<String, Int>()
        for (card in cards) {
            val k = dupKey(card)
            if (k.isNotEmpty()) counts[k] = (counts[k] ?: 0) + 1
        }
        return counts.filterValues { it > 1 }.keys
    }
}
