package com.example.domain

import org.junit.Assert.assertEquals
import org.junit.Test

class TexTextTest {
    private fun plain(tex: String) = TexText.toPlain(tex)

    @Test
    fun greekAndOperators() {
        assertEquals("η = 1 − T_L/T_H", plain("\\eta = 1 - T_L/T_H"))
        assertEquals("a × b ≤ c", plain("a \\times b \\le c"))
    }

    @Test
    fun fractionsAndRoots() {
        assertEquals("1/2", plain("\\tfrac12"))
        assertEquals("(a + b)/c", plain("\\frac{a + b}{c}"))
        assertEquals("π D^2/4", plain("\\frac{\\pi D^2}{4}"))
        assertEquals("√2gh", plain("\\sqrt{2gh}"))
        assertEquals("√(x+1)", plain("\\sqrt{x+1}"))
    }

    @Test
    fun scriptsAndText() {
        assertEquals("h_g = HWE − TWE", plain("h_g = \\text{HWE} - \\text{TWE}"))
        assertEquals("K_S = 1", plain("K_{S} = 1"))
        assertEquals("30° angle", plain("30^\\circ \\text{ angle}"))
    }

    @Test
    fun runsCarryShift() {
        val runs = TexText.toRuns("x^{2}_i")
        assertEquals(listOf(TexText.Run("x"), TexText.Run("2", TexText.Shift.SUP), TexText.Run("i", TexText.Shift.SUB)), runs)
    }

    @Test
    fun unknownCommandsKeepTheirName() {
        assertEquals("foo x", plain("\\foo x"))
    }
}
