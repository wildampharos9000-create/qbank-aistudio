package com.example.domain

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class MathExpressionModelTest {

    @Test
    fun stackedFractionWrapsPrecedingOperandAndEvaluates() {
        var st = MathExpressionState()
        st = st.insertRawDigits("12")
        st = st.insertFraction() // wraps 12 into numerator, moves cursor to denominator
        st = st.insertRawDigits("4")
        assertEquals("((12)/(4))", st.toEvalString())
        assertTrue(st.isStructurallyComplex())
        assertEquals(3.0, DrillMathEngine.evaluateKeypad(st.toEvalString()), 1e-6)
    }

    @Test
    fun nestedFractionsAndTapAnywhereInsertion() {
        // Build (1 + 3/2) / 5 = 2.5 / 5 = 0.5
        var st = MathExpressionState()
        st = st.insertFraction() // empty fraction, cursor in numerator
        st = st.insertToken("1")
        st = st.insertToken("+")
        st = st.insertToken("3")
        st = st.insertFraction() // nested fraction inside numerator: 3 / []
        st = st.insertToken("2")
        // Move right out of inner denom, out of outer num, into outer denom
        st = st.moveRight() // exits nested fraction (now after nested frac in outer numerator)
        st = st.moveRight() // moves into outer denominator
        st = st.insertToken("5")

        val evalStr = st.toEvalString()
        assertEquals(0.5, DrillMathEngine.evaluateKeypad(evalStr), 1e-6)

        // Direct tap-anywhere cursor placement: insert "2*" before the outer fraction
        st = st.setCursor(MathCursor(emptyList(), 0))
        st = st.insertToken("2")
        st = st.insertToken("×")
        assertEquals(1.0, DrillMathEngine.evaluateKeypad(st.toEvalString()), 1e-6)
    }

    @Test
    fun expandedScientificKeypadFunctionsEvaluateAccurately() {
        assertEquals(30.0, DrillMathEngine.evaluateKeypad("sin⁻¹(0.5)"), 1e-6)
        assertEquals(60.0, DrillMathEngine.evaluateKeypad("cos⁻¹(0.5)"), 1e-6)
        assertEquals(45.0, DrillMathEngine.evaluateKeypad("tan⁻¹(1)"), 1e-6)
        assertEquals(kotlin.math.E * kotlin.math.E, DrillMathEngine.evaluateKeypad("e^(2)"), 1e-6)
        assertEquals(7.5, DrillMathEngine.evaluateKeypad("abs(-7.5)"), 1e-6)
        assertEquals(25.0, DrillMathEngine.evaluateKeypad("5²"), 1e-6)
        assertEquals(1000.0, DrillMathEngine.evaluateKeypad("10^(3)"), 1e-6)
        assertFalse(MathExpressionState.fromPlainString("42.5").isStructurallyComplex())
    }
}
