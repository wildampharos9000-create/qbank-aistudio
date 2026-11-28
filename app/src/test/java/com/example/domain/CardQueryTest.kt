package com.example.domain

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class CardQueryTest {

    private val now = 1_700_000_000_000L
    private val dayMs = SpacedRepetitionEngine.DAY_MS

    private fun card(
        id: String,
        q: String = "What is the stress on a shaft?",
        subjectArea: String = "Machine Design 1",
        topic: String = "Shaft Design",
        subtopic: String = "Torsion",
        subsubtopic: String = "",
        group: String = "MDSP",
        sheet: String = "Refresher",
        source: String = "PSME 2024",
        type: String = "MCQ",
        status: String = "confirmed",
        choices: Map<String, String> = mapOf("A" to "10 MPa", "B" to "20 MPa"),
        answerText: String = "10 MPa",
        myNotes: String = "",
        correction: String = "",
        basis: String = "",
        flag: String = "",
        edited: Boolean = false,
    ) = QuestionCard(
        id = id,
        group = group,
        sheet = sheet,
        no = "1",
        subjectArea = subjectArea,
        q = q,
        choices = choices,
        answer = "A",
        answers = listOf("A"),
        answerText = answerText,
        type = type,
        flag = flag,
        myNotes = myNotes,
        correction = correction,
        source = source,
        topic = topic,
        subtopic = subtopic,
        subsubtopic = subsubtopic,
        status = status,
        basis = basis,
        edited = edited,
    )

    @Test
    fun `matches plain words, exact phrases, and negation`() {
        val c1 = card("1", q = "Calculate flywheel rim velocity in belt drive")
        val c2 = card("2", q = "Calculate flywheel spring stiffness")
        val ctx = CardQuery.CardEvalContext(emptyMap(), emptyMap(), emptySet(), now)

        val q1 = CardQuery.parseQuery("flywheel \"belt drive\"")
        assertTrue(q1.errors.isEmpty())
        assertTrue(q1.matches(c1, ctx))
        assertFalse(q1.matches(c2, ctx))

        val q2 = CardQuery.parseQuery("flywheel -spring")
        assertTrue(q2.matches(c1, ctx))
        assertFalse(q2.matches(c2, ctx))
    }

    @Test
    fun `matches phone check query is due and quoted area`() {
        val mdDue = card("md1", subjectArea = "Machine Design 1")
        val mdNew = card("md2", subjectArea = "Machine Design 1")
        val thDue = card("th1", subjectArea = "Thermodynamics 1")
        val srs = mapOf(
            "md1" to SrsState("md1", reps = 2, ivl = 4, due = now - dayMs, last = now - 5 * dayMs),
            "th1" to SrsState("th1", reps = 1, ivl = 1, due = now - 1000L, last = now - dayMs),
        )
        val ctx = CardQuery.CardEvalContext(srs, emptyMap(), emptySet(), now)
        val parsed = CardQuery.parseQuery("""is:due area:"Machine Design 1"""")
        assertTrue(parsed.errors.isEmpty())

        val hits = listOf(mdDue, mdNew, thDue).filter { parsed.matches(it, ctx) }
        assertEquals(listOf("md1"), hits.map { it.id })
    }

    @Test
    fun `matches area none, topic, subtopic, type, status, has, and source`() {
        val unfiled = card("u1", subjectArea = "", topic = "", type = "Problem Solving", status = "unchecked", myNotes = "Use F=ma")
        val filed = card("f1", subjectArea = "Heat Transfer", topic = "Conduction", subtopic = "Flat Wall", type = "MCQ", status = "confirmed")
        val ctx = CardQuery.CardEvalContext(emptyMap(), emptyMap(), emptySet(), now)

        assertTrue(CardQuery.parseQuery("area:none topic:none type:problem status:unchecked has:notes").matches(unfiled, ctx))
        assertFalse(CardQuery.parseQuery("area:none").matches(filed, ctx))
        assertTrue(CardQuery.parseQuery("area:heat topic:conduct sub:wall type:mcq status:conf source:psme").matches(filed, ctx))
    }

    @Test
    fun `matches flags by digit or colour name and is states`() {
        val cFlagged = card("1", edited = true)
        val cSusp = card("2")
        val cBuried = card("3")
        val srs = mapOf(
            "1" to SrsState("1", flagColor = 1, reps = 3, ivl = 15, ef = 2.6, due = now + 5 * dayMs),
            "2" to SrsState("2", flagColor = 4, suspended = true),
            "3" to SrsState("3", buriedUntil = now + 3600_000L),
        )
        val attempts = mapOf(
            "1" to AttemptSummary("1", totalAttempts = 2, correctAttempts = 1, lastCorrect = false, lastTimestamp = now),
        )
        val ctx = CardQuery.CardEvalContext(srs, attempts, bookmarks = setOf("1"), now = now)

        assertTrue(CardQuery.parseQuery("flag:red flag:1 is:flagged is:edited is:starred is:missed is:review").matches(cFlagged, ctx))
        assertFalse(CardQuery.parseQuery("flag:red").matches(cSusp, ctx))
        assertTrue(CardQuery.parseQuery("flag:blue is:suspended").matches(cSusp, ctx))
        assertTrue(CardQuery.parseQuery("is:buried -is:suspended").matches(cBuried, ctx))
        assertTrue(CardQuery.parseQuery("prop:ivl>10 prop:reps>=3 prop:ease>=2.5 prop:due<=6").matches(cFlagged, ctx))
        assertFalse(CardQuery.parseQuery("prop:ivl>20").matches(cFlagged, ctx))
    }

    @Test
    fun `reports unrecognised operators in errors`() {
        val parsed = CardQuery.parseQuery("is:bogus flag:magenta prop:bad>1 type:weird has:nothing")
        assertEquals(5, parsed.errors.size)
        assertEquals(0, parsed.termCount)
    }

    @Test
    fun `duplicateKeys normalises punctuation and case`() {
        val a = card("a", q = "What is the  First Law of Thermodynamics?")
        val b = card("b", q = "what is the first law of thermodynamics")
        val c = card("c", q = "What is the Second Law of Thermodynamics?")
        val dups = CardQuery.duplicateKeys(listOf(a, b, c))
        assertEquals(setOf("what is the first law of thermodynamics"), dups)
    }

    @Test
    fun `parseDueDaysRange parses single days and ranges`() {
        assertEquals(0..0, CardQuery.parseDueDaysRange("0"))
        assertEquals(5..5, CardQuery.parseDueDaysRange(" 5 "))
        assertEquals(1..7, CardQuery.parseDueDaysRange("1-7"))
        assertEquals(2..6, CardQuery.parseDueDaysRange("6 - 2"))
        assertNull(CardQuery.parseDueDaysRange("abc"))
        assertNull(CardQuery.parseDueDaysRange(""))
    }

    @Test
    fun `buildFindReplacePlan respects scope and case sensitivity`() {
        val c1 = card("1", q = "Find MPa stress", choices = mapOf("A" to "10 mpa", "B" to "20 kPa"), answerText = "10 MPa", myNotes = "Check MPa")
        val planAllInsensitive = CardQuery.buildFindReplacePlan(listOf(c1), "mpa", "N/mm^2", CardQuery.ReplaceScope.ALL, matchCase = false)
        assertEquals(
            mapOf(
                "q" to "Find N/mm^2 stress",
                "A" to "10 N/mm^2",
                "answerText" to "10 N/mm^2",
                "myNotes" to "Check N/mm^2",
            ),
            planAllInsensitive["1"],
        )

        val planQCaseSensitive = CardQuery.buildFindReplacePlan(listOf(c1), "mpa", "N/mm^2", CardQuery.ReplaceScope.QUESTION, matchCase = true)
        assertTrue(planQCaseSensitive.isEmpty())

        val planOptsCaseSensitive = CardQuery.buildFindReplacePlan(listOf(c1), "mpa", "MPa", CardQuery.ReplaceScope.OPTIONS, matchCase = true)
        assertEquals(mapOf("A" to "10 MPa"), planOptsCaseSensitive["1"])
    }
}
