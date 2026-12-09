package com.example.domain

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test
import kotlin.random.Random

class DrillSetEngineTest {

    private fun makeNumericItem(id: String, tier: DrillTier, hasVars: Boolean = true): DrillItemSpec =
        DrillItemSpec(
            id = id,
            title = "Item $id",
            stem = "Compute x",
            vars = if (hasVars) mapOf("a" to DrillVarSpec(min = 1.0, max = 10.0, step = 1.0)) else emptyMap(),
            parts = listOf(
                DrillPartSpec(
                    ask = "Find x",
                    hint = "",
                    work = "",
                    answers = listOf(DrillAnswerSpec("x", if (hasVars) "a*2" else "4", "kW")),
                ),
            ),
            kind = DrillItemKind.NUMERIC,
            tier = tier,
        )

    private fun samplePacks(): List<DrillPack> = listOf(
        DrillPack(
            id = "pk_shafts",
            title = "Shaft Design",
            subject = "Machine Design 1",
            boardGroup = "MDSP",
            lesson = "",
            formulas = emptyList(),
            kind = DrillPackKind.TOPIC,
            items = listOf(
                makeNumericItem("s_e1", DrillTier.EASY),
                makeNumericItem("s_e2", DrillTier.EASY),
                makeNumericItem("s_d1", DrillTier.DIFFICULT),
                makeNumericItem("s_x1", DrillTier.EXAM),
                makeNumericItem("s_x2", DrillTier.EXAM),
            ),
        ),
        DrillPack(
            id = "pk_springs",
            title = "Mechanical Springs",
            subject = "Machine Design 1",
            boardGroup = "MDSP",
            lesson = "",
            formulas = emptyList(),
            kind = DrillPackKind.TOPIC,
            items = listOf(
                makeNumericItem("sp_e1", DrillTier.EASY),
                makeNumericItem("sp_d1", DrillTier.DIFFICULT),
            ),
        ),
    )

    private fun sampleBankCards(): List<QuestionCard> = listOf(
        QuestionCard(
            id = "card_shaft_1",
            group = "MDSP",
            sheet = "MDSP",
            no = "1",
            subjectArea = "Machine Design 1",
            q = "Find shaft diameter.",
            choices = emptyMap(),
            answer = "",
            answers = emptyList(),
            answerText = "45 mm",
            type = "problem",
            flag = "",
            myNotes = "",
            correction = "",
            source = "",
            topic = "Shaft Design",
            subtopic = "Torsion",
            subsubtopic = "",
            status = "confirmed",
            basis = "",
        ),
        QuestionCard(
            id = "card_unconfirmed",
            group = "MDSP",
            sheet = "MDSP",
            no = "2",
            subjectArea = "Machine Design 1",
            q = "Draft problem.",
            choices = emptyMap(),
            answer = "",
            answers = emptyList(),
            answerText = "10 mm",
            type = "problem",
            flag = "",
            myNotes = "",
            correction = "",
            source = "",
            topic = "Shaft Design",
            subtopic = "",
            subsubtopic = "",
            status = "source_only",
            basis = "",
        ),
    )

    @Test
    fun `pool only holds items of chosen tier and topics`() {
        val shaftTopic = DrillSetEngine.topicId("Machine Design 1", "Shaft Design")
        val easyPool = DrillSetEngine.pool(listOf(shaftTopic), DrillTier.EASY, samplePacks(), sampleBankCards())
        assertEquals(setOf("s_e1", "s_e2"), easyPool.map { it.statKey }.toSet())
    }

    @Test
    fun `bank items join only at Difficult level`() {
        val shaftTopic = DrillSetEngine.topicId("Machine Design 1", "Shaft Design")
        val easyPool = DrillSetEngine.pool(listOf(shaftTopic), DrillTier.EASY, samplePacks(), sampleBankCards())
        val diffPool = DrillSetEngine.pool(listOf(shaftTopic), DrillTier.DIFFICULT, samplePacks(), sampleBankCards())
        val examPool = DrillSetEngine.pool(listOf(shaftTopic), DrillTier.EXAM, samplePacks(), sampleBankCards())

        assertFalse(easyPool.any { it.isBank })
        assertFalse(examPool.any { it.isBank })
        assertTrue(diffPool.any { it.isBank && it.statKey == "bank:card_shaft_1" })
        // Unconfirmed bank cards never join
        assertFalse(diffPool.any { it.statKey == "bank:card_unconfirmed" })
    }

    @Test
    fun `missed comes before never seen, and never seen before right`() {
        val pool = listOf("right_item", "unseen_item", "missed_item").map { id ->
            DrillSetEngine.PoolEntry(
                statKey = id,
                topicId = "Machine Design 1>Shaft Design",
                topicTitle = "Shaft Design",
                subject = "Machine Design 1",
                packId = "pk_shafts",
                item = makeNumericItem(id, DrillTier.DIFFICULT),
                isBank = false,
            )
        }
        val stats = mapOf(
            "missed_item" to DrillItemStat(statKey = "missed_item", seen = 2, right = 0, lastOk = false),
            "right_item" to DrillItemStat(statKey = "right_item", seen = 3, right = 3, lastOk = true),
        )
        // Base weights: missed = 0.0 (+ <0.9 < 0.9), unseen = 1.0 (+ <0.9 < 1.9), right = 2.6 (+ <0.9)
        // So strict ordering is guaranteed for any seed!
        val queue = DrillSetEngine.buildQueue(pool, stats, DrillTier.DIFFICULT, 3, Random(42))
        assertEquals(listOf("missed_item", "unseen_item", "right_item"), queue.map { it.statKey })
    }

    @Test
    fun `Easy fills a short pool by repeating while Exam does not`() {
        val shaftTopic = DrillSetEngine.topicId("Machine Design 1", "Shaft Design")
        val easyPool = DrillSetEngine.pool(listOf(shaftTopic), DrillTier.EASY, samplePacks(), sampleBankCards())
        val easyQueue = DrillSetEngine.buildQueue(easyPool, emptyMap(), DrillTier.EASY, 7, Random(7))
        assertEquals(7, easyQueue.size)

        val examPool = DrillSetEngine.pool(listOf(shaftTopic), DrillTier.EXAM, samplePacks(), sampleBankCards())
        val examQueue = DrillSetEngine.buildQueue(examPool, emptyMap(), DrillTier.EXAM, 7, Random(7))
        assertEquals(2, examQueue.size)
        assertEquals(2, examQueue.map { it.statKey }.distinct().size)
    }

    @Test
    fun `fixed Random seed produces the exact same queue twice`() {
        val topics = listOf(
            DrillSetEngine.topicId("Machine Design 1", "Shaft Design"),
            DrillSetEngine.topicId("Machine Design 1", "Mechanical Springs"),
        )
        val pool = DrillSetEngine.pool(topics, DrillTier.DIFFICULT, samplePacks(), sampleBankCards())
        val q1 = DrillSetEngine.buildQueue(pool, emptyMap(), DrillTier.DIFFICULT, 10, Random(12345))
        val q2 = DrillSetEngine.buildQueue(pool, emptyMap(), DrillTier.DIFFICULT, 10, Random(12345))
        assertEquals(q1.map { it.statKey }, q2.map { it.statKey })
    }
}
