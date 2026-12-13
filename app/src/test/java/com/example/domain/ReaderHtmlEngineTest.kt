package com.example.domain

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class ReaderHtmlEngineTest {

    private val darkPalette = ReaderHtmlEngine.ThemePalette(
        surface = "#0b0f17",
        surfaceContainerLow = "#151b26",
        surfaceContainer = "#1a2130",
        surfaceContainerHigh = "#1e2636",
        onSurface = "#eef3fb",
        onSurfaceVariant = "#9ba8be",
        primary = "#8ab4f8",
        primaryContainer = "#1a3a6b",
        onPrimaryContainer = "#d6e4ff",
        outlineVariant = "#2d384c",
        good = "#34d399",
        warn = "#fbc046",
        bad = "#ff7b7b",
        info = "#60a5fa",
        isDark = true,
    )

    @Test
    fun normalizeTexHandlesUnitsPesoAndBlockquoteContinuations() {
        val raw = """
            \begin{aligned}
            > R &= 8.314 \text{ kJ/kmol·K} \\
            > C &= ₱120 · 4
            \end{aligned}
        """.trimIndent()
        val norm = ReaderHtmlEngine.normalizeTexForKatex(raw)
        assertFalse(norm.contains("\n>"))
        assertTrue(norm.contains("\\text{ kJ/kmol}\\cdot \\text{K}"))
        assertTrue(norm.contains("\\text{PHP }120"))
        assertTrue(norm.contains("\\cdot "))
    }

    @Test
    fun compileMarkdownStripsFrontmatterAndProtectsCurrency() {
        val md = listOf(
            "---",
            "type: pack",
            "title: Sample Pack",
            "---",
            "# First Law",
            "A turbine costs \\\$100 and produces \$W = \\dot{m}(h_1 - h_2)\$ of power.",
        ).joinToString("\n")
        val compiled = ReaderHtmlEngine.compileMarkdown(md)
        assertFalse(compiled.bodyHtml.contains("type: pack"))
        assertEquals(1, compiled.headings.size)
        assertEquals("First Law", compiled.headings[0].title)
        assertTrue(compiled.bodyHtml.contains("&#36;100"))
        assertEquals(1, compiled.mathSlots.size)
        assertFalse(compiled.mathSlots[0].display)
        assertEquals("W = \\dot{m}(h_1 - h_2)", compiled.mathSlots[0].tex)
    }

    @Test
    fun compileMarkdownRendersNestedAndFoldableObsidianCallouts() {
        val md = listOf(
            "> [!example] Worked Problem",
            "> Find the enthalpy drop.",
            ">",
            "> \$\$",
            "> \\Delta h = \\frac{Q}{m}",
            "> \$\$",
            ">",
            "> > [!success] Answer",
            "> > \$\\Delta h = 42\\text{ kJ/kg}\$",
            "",
            "> [!question]- Self-check: What happens if \$p\$ doubles?",
            "> Work increases by a factor of two.",
            "",
            "> [!tip]+ Quick fact",
            "> Always check steam tables in kPa.",
        ).joinToString("\n")

        val compiled = ReaderHtmlEngine.compileMarkdown(md)
        assertTrue(compiled.bodyHtml.contains("class=\"callout callout-example\""))
        assertTrue(compiled.bodyHtml.contains("class=\"callout callout-success\""))
        assertTrue(compiled.bodyHtml.contains("<details class=\"callout callout-question callout-fold\">"))
        assertTrue(compiled.bodyHtml.contains("<details class=\"callout callout-tip callout-fold\" open>"))
        assertEquals(3, compiled.mathSlots.size)
        assertTrue(compiled.mathSlots[0].display)
    }

    @Test
    fun compileMarkdownRendersFootnotesTablesOrderedListsWikilinksAndFigures() {
        val md = listOf(
            "## Summary Table",
            "Read [[Thermodynamics/First Law|First Law]] and [[Missing Note]].",
            "See the constant[^r].",
            "",
            "| Property | Symbol | Unit |",
            "| :--- | :---: | ---: |",
            "| Pressure | \$P\$ | kPa |",
            "",
            "1. Compute enthalpy",
            "   - Check saturation table",
            "2. Compute work",
            "",
            "![[rankine_cycle.png|Rankine T-s Diagram]]",
            "",
            "[^r]: Universal gas constant \$R_u = 8.314\$.",
        ).joinToString("\n")

        val compiled = ReaderHtmlEngine.compileMarkdown(md) { target ->
            target.contains("First Law")
        }

        assertTrue(compiled.bodyHtml.contains("class=\"wikilink\""))
        assertTrue(compiled.bodyHtml.contains("class=\"wikilink missing\""))
        assertTrue(compiled.bodyHtml.contains("class=\"fn-link\""))
        assertTrue(compiled.bodyHtml.contains("class=\"footnotes\""))
        assertTrue(compiled.bodyHtml.contains("id=\"fn-r\""))
        assertTrue(compiled.bodyHtml.contains("class=\"tbl-wrap\""))
        assertTrue(compiled.bodyHtml.contains("text-align:center"))
        assertTrue(compiled.bodyHtml.contains("text-align:right"))
        assertTrue(compiled.bodyHtml.contains("<ol>"))
        assertTrue(compiled.bodyHtml.contains("<ul>"))
        assertTrue(compiled.bodyHtml.contains("class=\"qbank-fig\""))
        assertTrue(compiled.bodyHtml.contains("data-file=\"rankine_cycle.png\""))
        assertEquals(2, compiled.mathSlots.size)
    }

    @Test
    fun compileMarkdownEscapesRawHtmlAndBuildsOfflineKatexDocument() {
        val md = "Unsafe <script>alert(1)</script> text with \$x^2\$"
        val compiled = ReaderHtmlEngine.compileMarkdown(md)
        assertFalse(compiled.bodyHtml.contains("<script>alert"))
        assertTrue(compiled.bodyHtml.contains("&lt;script&gt;"))

        val doc = ReaderHtmlEngine.buildArticleDocument(
            compiled = compiled,
            palette = darkPalette,
            fontSizeSp = 17f,
            useSerif = false,
            boardGroup = "PIPE",
            yearLabel = "3rd Year",
            showDoneCard = true,
            isPackDone = false,
        )
        assertTrue(doc.contains("${ReaderHtmlEngine.KATEX_PREFIX}katex.min.css"))
        assertTrue(doc.contains("${ReaderHtmlEngine.KATEX_PREFIX}katex.min.js"))
        assertTrue(doc.contains("window.QBankBridge"))
        assertTrue(doc.contains("Mark as done"))

        val snippet = ReaderHtmlEngine.buildFormulaSnippetHtml(
            rawTex = "\\frac{1}{2} m v^2",
            textColorHex = "#eef3fb",
            bgColorHex = "#1a2130",
        )
        assertTrue(snippet.contains("FormulaBridge"))
        assertTrue(snippet.contains("${ReaderHtmlEngine.KATEX_PREFIX}katex.min.js"))
    }

    @Test
    fun normalizeTexFixesLeadingAndPostSpaceSuperscriptDegreesAndBarePercent() {
        // Exact user-reported bug: 25\,^\circ\text{C} fails in KaTeX because \, is not an atom for ^
        assertEquals("25\\,{}^\\circ\\text{C}", ReaderHtmlEngine.normalizeTexForKatex("25\\,^\\circ\\text{C}"))
        assertEquals("263.94\\ {}^\\circ\\text{C}", ReaderHtmlEngine.normalizeTexForKatex("263.94\\ ^\\circ\\text{C}"))
        assertEquals("{}^\\circ\\text{SH}", ReaderHtmlEngine.normalizeTexForKatex("^\\circ\\text{SH}"))
        assertEquals("= {}^\\circ\\text{API}", ReaderHtmlEngine.normalizeTexForKatex("= ^\\circ\\text{API}"))
        // Bare % inside math would otherwise comment out the rest of the expression
        assertEquals("\\eta = 85\\%", ReaderHtmlEngine.normalizeTexForKatex("\\eta = 85%"))
        // Already escaped \% must stay \%
        assertEquals("\\eta = 85\\%", ReaderHtmlEngine.normalizeTexForKatex("\\eta = 85\\%"))
        // Existing attached superscripts like x^2 or 25^\circ must NOT be altered
        assertEquals("x^2 + 25^\\circ", ReaderHtmlEngine.normalizeTexForKatex("x^2 + 25^\\circ"))
    }
}
