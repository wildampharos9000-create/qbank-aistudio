package com.example.domain

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class LatexKeypadEngineTest {

    private fun keyById(category: LatexKeyCategory, id: String, mode: ConstantInsertMode = ConstantInsertMode.SYMBOL): LatexKeySpec =
        LatexKeypadEngine.rowsFor(category, mode).flatten().first { it.id == id }

    @Test
    fun fractionTemplatePlacesCaretInNumeratorAndJumpsToDenominator() {
        val frac = keyById(LatexKeyCategory.BASIC, "frac")
        var state = LatexEditState("")
        state = LatexKeypadEngine.insert(state, frac)
        assertEquals("\\frac{}{}", state.text)
        assertEquals(6, state.selectionStart) // \frac{|}{}

        state = LatexKeypadEngine.insert(state, keyById(LatexKeyCategory.BASIC, "d1"))
        state = LatexKeypadEngine.insert(state, keyById(LatexKeyCategory.BASIC, "d6"))
        assertEquals("\\frac{16}{}", state.text)

        state = LatexKeypadEngine.jumpNextPlaceholder(state)
        assertEquals(10, state.selectionStart) // \frac{16}{|}

        state = LatexKeypadEngine.insert(state, keyById(LatexKeyCategory.BASIC, "pi"))
        assertEquals("\\frac{16}{\\pi}", state.text)
        assertEquals("16/π", TexText.toPlain(state.text))
    }

    @Test
    fun selectionIsWrappedBySquareRootAndFraction() {
        val sqrt = keyById(LatexKeyCategory.BASIC, "sqrt")
        val wrappedSqrt = LatexKeypadEngine.insert(LatexEditState("2gh", 0, 3), sqrt)
        assertEquals("\\sqrt{2gh}", wrappedSqrt.text)
        assertEquals(wrappedSqrt.text.length, wrappedSqrt.selectionStart)

        val frac = keyById(LatexKeyCategory.BASIC, "frac")
        val wrappedFrac = LatexKeypadEngine.insert(LatexEditState("16T", 0, 3), frac)
        assertEquals("\\frac{16T}{}", wrappedFrac.text)
        assertEquals(11, wrappedFrac.selectionStart) // inside denominator {}
    }

    @Test
    fun preventsCommandCollisionWithFollowingLetter() {
        val eta = keyById(LatexKeyCategory.GREEK, "eta")
        val letterKey = LatexKeySpec("x", "x", "x")
        var state = LatexKeypadEngine.insert(LatexEditState(""), eta)
        state = LatexKeypadEngine.insert(state, letterKey)
        assertEquals("\\eta x", state.text)
        assertEquals("η x", TexText.toPlain(state.text))
    }

    @Test
    fun smartBackspaceDeletesWholeLatexTokens() {
        var state = LatexEditState("\\tau = \\frac{}{}")
        state = LatexKeypadEngine.backspace(state)
        assertEquals("\\tau = ", state.text)

        val greekOnly = LatexKeypadEngine.backspace(LatexEditState("\\sigma"))
        assertEquals("", greekOnly.text)

        val degree = LatexKeypadEngine.backspace(LatexEditState("30^\\circ"))
        assertEquals("30", degree.text)
    }

    @Test
    fun physicalConstantsSupportSymbolAndValueModesAndRenderCleanly() {
        val gSymbol = keyById(LatexKeyCategory.CONSTANTS, "const_g", ConstantInsertMode.SYMBOL)
        val gValue = keyById(LatexKeyCategory.CONSTANTS, "const_g", ConstantInsertMode.VALUE)
        assertEquals("g", gSymbol.latex)
        assertEquals("9.81\\,\\text{m/s}^2", gValue.latex)
        assertEquals("9.81 m/s^2", TexText.toPlain(gValue.latex))

        val rAirValue = keyById(LatexKeyCategory.CONSTANTS, "const_rair", ConstantInsertMode.VALUE)
        assertTrue(TexText.toPlain(rAirValue.latex).contains("0.287"))
    }

    @Test
    fun inlineMathDelimitersWrapSelectionOrPlaceCaretInside() {
        val empty = LatexKeypadEngine.insertInlineMathDelimiters(LatexEditState(""))
        assertEquals("\$\$", empty.text)
        assertEquals(1, empty.selectionStart)

        val wrapped = LatexKeypadEngine.insertInlineMathDelimiters(LatexEditState("PV = mRT", 0, 8))
        assertEquals("\$PV = mRT\$", wrapped.text)
        assertEquals(wrapped.text.length, wrapped.selectionStart)
    }

    @Test
    fun allPresetsRenderThroughTexTextWithoutBackslashes() {
        LatexKeypadEngine.ME_EQUATION_PRESETS.forEach { preset ->
            val rendered = TexText.toPlain(preset.latex)
            assertTrue("Preset ${preset.id} rendered empty", rendered.isNotBlank())
            assertTrue("Preset ${preset.id} leaked backslash: $rendered", !rendered.contains('\\'))
        }
    }
}
