package com.example.domain

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class BankDrillItemTest {

    private fun sampleCard(
        id: String = "c1",
        q: String = "Compute the shaft power.",
        answerText: String = "12.5 kW",
        type: String = "problem",
        status: String = "confirmed",
    ) = QuestionCard(
        id = id,
        group = "PIPE",
        sheet = "PIPE",
        no = "1",
        subjectArea = "Thermodynamics 1",
        q = q,
        choices = emptyMap(),
        answer = "",
        answers = emptyList(),
        answerText = answerText,
        type = type,
        flag = "",
        myNotes = "",
        correction = "Use W = m * (h1 - h2).",
        source = "",
        topic = "Steam Cycles",
        subtopic = "Rankine Cycle",
        subsubtopic = "",
        status = status,
        basis = "",
    )

    @Test
    fun `parses plain decimal with unit`() {
        val parsed = BankDrillItem.parseNumericAnswer("12.5 kW")
        assertNotNull(parsed)
        assertEquals(12.5, parsed!!.value, 1e-9)
        assertEquals("kW", parsed.unit)
    }

    @Test
    fun `parses unicode minus scientific notation with unit and instantiates cleanly`() {
        val parsed = BankDrillItem.parseNumericAnswer("−3.2 x 10^-4 m")
        assertNotNull(parsed)
        assertEquals(-0.00032, parsed!!.value, 1e-12)
        assertEquals("m", parsed.unit)

        val spec = BankDrillItem.toDrillItem(sampleCard(answerText = "−3.2 x 10^-4 m"))
        assertEquals(DrillItemKind.NUMERIC, spec.kind)
        val inst = DrillMathEngine.instantiate(spec)
        val ans = inst.parts.single().answers.single()
        assertEquals(-0.00032, ans.expectedValue, 1e-12)
        assertEquals("m", ans.unit)
        assertEquals(DrillGradeResult.OK, DrillMathEngine.gradeAnswer(-0.00032, ans))
    }

    @Test
    fun `parses comma-grouped integer with unit`() {
        val parsed = BankDrillItem.parseNumericAnswer("1,250 rpm")
        assertNotNull(parsed)
        assertEquals(1250.0, parsed!!.value, 1e-9)
        assertEquals("rpm", parsed.unit)
    }

    @Test
    fun `parses currency prefixed number with empty unit`() {
        val parsed = BankDrillItem.parseNumericAnswer("\$4,500")
        assertNotNull(parsed)
        assertEquals(4500.0, parsed!!.value, 1e-9)
        assertEquals("", parsed.unit)
    }

    @Test
    fun `non-numeric or multi-value answers fall back to recall item`() {
        assertNull(BankDrillItem.parseNumericAnswer("A and C only"))
        assertNull(BankDrillItem.parseNumericAnswer("12.5 kW; 3.1 kN"))

        val textSpec = BankDrillItem.toDrillItem(sampleCard(answerText = "A and C only"))
        assertEquals(DrillItemKind.RECALL, textSpec.kind)
        assertTrue(textSpec.reveal.contains("Answer: A and C only"))

        val multiSpec = BankDrillItem.toDrillItem(sampleCard(answerText = "12.5 kW; 3.1 kN"))
        assertEquals(DrillItemKind.RECALL, multiSpec.kind)
        assertEquals(DrillTier.DIFFICULT, multiSpec.tier)
    }

    @Test
    fun `unconfirmed or non-problem cards are not usable`() {
        assertTrue(BankDrillItem.isUsable(sampleCard()))
        assertFalse(BankDrillItem.isUsable(sampleCard(status = "source_only")))
        assertFalse(BankDrillItem.isUsable(sampleCard(status = "warned")))
        assertFalse(BankDrillItem.isUsable(sampleCard(type = "mcq")))
        assertFalse(BankDrillItem.isUsable(sampleCard(answerText = "   ")))
    }

    @Test
    fun `item id prefixes bank card id cleanly`() {
        val spec = BankDrillItem.toDrillItem(sampleCard(id = "thermo_042"))
        assertEquals("bank:thermo_042", spec.id)
        assertEquals("thermo_042", BankDrillItem.cardIdFromItemId(spec.id))
        assertNull(BankDrillItem.cardIdFromItemId("regular_item_1"))
    }
}
