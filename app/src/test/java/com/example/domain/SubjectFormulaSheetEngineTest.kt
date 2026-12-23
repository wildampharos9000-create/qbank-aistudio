package com.example.domain

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class SubjectFormulaSheetEngineTest {

    private fun meta(path: String, title: String, type: String, order: Int) = PrimerNoteMeta(
        path = path,
        title = title,
        subject = "Thermodynamics 1",
        boardGroup = "PIPE",
        semester = "",
        type = type,
        folder = "",
        topicWebOrder = order,
    )

    @Test
    fun prefersPacksDeduplicatesTexAndFallsBackToUnmatchedReviewers() {
        val packBody = """
            ## Appendix A: Formula Sheet
            - **Ideal gas law:** ${'$'}PV = mRT${'$'}
            - **Specific volume:** ${'$'}v = V / m${'$'}
        """.trimIndent()
        val dupReviewerBody = """
            ## 2. Formulas
            - **Ideal gas:** ${'$'}PV = mRT${'$'}
            - **Extra formula:** ${'$'}P_1 V_1 = P_2 V_2${'$'}
        """.trimIndent()
        val fallbackRevBody = """
            ## 2. Formulas
            - **COP cooling:** ${'$'}\text{COP}_R = \frac{Q_L}{W_{\text{net}}}${'$'}
        """.trimIndent()

        val items = SubjectFormulaSheetEngine.buildSubjectFormulas(
            subject = "Thermodynamics 1",
            notesWithBodies = listOf(
                Triple(meta("t1/p1.md", "Ideal Gases", "pack", 1), packBody, null),
                Triple(meta("t1/r1.md", "Ideal Gases - Reviewer", "reviewer", 1), dupReviewerBody, null),
                Triple(meta("t1/r2.md", "Refrigeration Cycles - Reviewer", "reviewer", 2), fallbackRevBody, null),
            ),
        )

        // r1 skipped because p1 covers "Ideal Gases"; r2 included as fallback
        assertEquals(3, items.size)
        assertEquals(listOf("Ideal Gases", "Refrigeration Cycles - Reviewer"), SubjectFormulaSheetEngine.distinctTopics(items))

        val copMatches = SubjectFormulaSheetEngine.filterFormulas(items, "cop")
        assertEquals(1, copMatches.size)
        assertTrue(copMatches[0].tex.contains("COP"))

        val topicFiltered = SubjectFormulaSheetEngine.filterFormulas(items, "", packTitleFilter = "Ideal Gases")
        assertEquals(2, topicFiltered.size)
    }
}
