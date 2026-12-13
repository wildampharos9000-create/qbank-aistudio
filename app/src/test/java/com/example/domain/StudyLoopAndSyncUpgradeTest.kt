package com.example.domain

import com.example.data.repository.AssetBankLoader
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.rules.TemporaryFolder
import java.io.File

class StudyLoopAndSyncUpgradeTest {

    @get:Rule
    val tempFolder = TemporaryFolder()

    private val lightPalette = ReaderHtmlEngine.ThemePalette(
        surface = "#ffffff",
        surfaceContainerLow = "#f7f8fa",
        surfaceContainer = "#f0f2f6",
        surfaceContainerHigh = "#e6e9f0",
        onSurface = "#111111",
        onSurfaceVariant = "#555555",
        primary = "#1a56db",
        primaryContainer = "#e0ecff",
        onPrimaryContainer = "#0c2d6b",
        outlineVariant = "#d0d5dd",
        good = "#15803d",
        warn = "#b45309",
        bad = "#b91c1c",
        info = "#0369a1",
        isDark = false,
    )

    private fun sampleCard(
        id: String,
        group: String = "MDSP",
        subjectArea: String = "Machine Design 1",
        topic: String = "Keys, Pins, and Splines",
        subtopic: String = "",
        q: String = "Sample question $id",
    ) = QuestionCard(
        id = id,
        group = group,
        sheet = subjectArea,
        no = id,
        subjectArea = subjectArea,
        q = q,
        choices = mapOf("A" to "1", "B" to "2"),
        answer = "A",
        answers = listOf("A"),
        answerText = "1",
        type = "Concept",
        flag = "",
        myNotes = "",
        correction = "",
        source = "",
        topic = topic,
        subtopic = subtopic,
        subsubtopic = "",
        status = "confirmed",
        basis = "",
    )

    private fun sampleDrill(
        id: String,
        title: String,
        subject: String = "Machine Design 1",
        boardGroup: String = "MDSP",
        lesson: String = "",
        reviewer: String = "",
        formulas: List<Pair<String, String>> = emptyList(),
    ) = DrillPack(
        id = id,
        title = title,
        subject = subject,
        boardGroup = boardGroup,
        lesson = lesson,
        formulas = formulas,
        items = emptyList(),
        reviewer = reviewer,
    )

    @Test
    fun syncEngine_mapsSubjectWikiArticlesAndMapsAndPrefersWebpFigures() {
        val entries = listOf(
            ContentUpdateEngine.RemoteTreeEntry("QBank App/wiki/_articles/Machine Design 1.md", "blob", "s1"),
            ContentUpdateEngine.RemoteTreeEntry("QBank App/wiki/_articles/machine-design-1.map.json", "blob", "s2"),
            ContentUpdateEngine.RemoteTreeEntry("wiki/_articles/Thermodynamics 1.md", "blob", "s3"),
        )
        val mapped = QBankRepoSyncEngine.mapNativeQBankEntries(entries)
            .associate { it.remotePath to it.localRelPath }

        assertEquals(
            "notes/Wiki/Machine Design 1.md",
            mapped["QBank App/wiki/_articles/Machine Design 1.md"],
        )
        assertEquals(
            "wiki_maps/machine-design-1.map.json",
            mapped["QBank App/wiki/_articles/machine-design-1.map.json"],
        )
        assertEquals(
            "notes/Wiki/Thermodynamics 1.md",
            mapped["wiki/_articles/Thermodynamics 1.md"],
        )

        val manifestJson = """
            {
              "version": 1,
              "files": {
                "data/attachments/fig_shaft_torque.webp": { "sha": "abc", "size": 1234 },
                "data/attachments/nested/mohr_circle.webp": { "sha": "def", "size": 5678 },
                "data/bank/index.json": { "sha": "ghi", "size": 999 }
              }
            }
        """.trimIndent()
        val manifestFigures = QBankRepoSyncEngine.parseManifestWebpAttachments(manifestJson)
        assertEquals(
            listOf("app/www/data/attachments/fig_shaft_torque.webp"),
            manifestFigures["fig_shaft_torque.webp"],
        )
        assertEquals(
            listOf("app/www/data/attachments/nested/mohr_circle.webp"),
            manifestFigures["mohr_circle.webp"],
        )

        val primaryPng = mapOf(
            "fig_shaft_torque.png" to listOf("notes/MDSP/attachments/fig_shaft_torque.png"),
        )
        val merged = QBankRepoSyncEngine.mergeFiguresIndexes(primaryPng, manifestFigures)
        val encoded = QBankRepoSyncEngine.encodeFiguresIndexJson(merged)
        val candidates = QBankRepoSyncEngine.lookupIndexedFigurePaths(encoded, "fig_shaft_torque.png")
        assertTrue(candidates.isNotEmpty())
        assertTrue(
            "Expected .webp candidate ranked before .png, got $candidates",
            candidates.first().endsWith(".webp"),
        )
    }

    @Test
    fun syncEngine_classifiesWikiArticlesAndExtractsReviewerFrontmatter() {
        val dir = tempFolder.newFolder("content_root")
        val notesDir = File(dir, "notes")
        File(notesDir, "Wiki").mkdirs()
        File(notesDir, "Wiki/Machine Design 1.md").writeText(
            """
            ---
            title: Machine Design 1
            group: MDSP
            ---
            # Machine Design 1
            Complete reference encyclopedia.
            """.trimIndent(),
        )
        File(notesDir, "MDSP/Machine Design 1").mkdirs()
        File(notesDir, "MDSP/Machine Design 1/Keys - Reviewer.md").writeText(
            """
            ---
            title: Keys & Pins - Reviewer
            subject: Machine Design 1
            group: MDSP
            type: reviewer
            drill: md1-keys
            topic: Keys, Pins, and Splines
            ---
            # Keys & Pins
            """.trimIndent(),
        )
        File(notesDir, "MDSP/Machine Design 1/Shaft Design.md").writeText(
            """
            ---
            title: Shaft Design
            subject: Machine Design 1
            group: MDSP
            type: pack
            ---
            # Shaft Design
            """.trimIndent(),
        )

        val (count, _) = QBankRepoSyncEngine.rebuildNotesIndex(dir)
        assertEquals(3, count)
        val index = AssetBankLoader.parseNotesIndex(File(notesDir, "notes_index.json").readText())

        val wiki = index.firstOrNull { it.path == "Wiki/Machine Design 1.md" }
        assertNotNull(wiki)
        assertEquals("article", wiki!!.type)
        assertEquals("Machine Design 1", wiki.subject)

        val reviewer = index.firstOrNull { it.path.endsWith("Keys - Reviewer.md") }
        assertNotNull(reviewer)
        assertEquals("md1-keys", reviewer!!.companionDrillId)
        assertEquals("Keys, Pins, and Splines", reviewer.cardTopicHint)

        // Subject Wiki articles must be excluded from Topic Web Library paths
        val libraryOnly = LibraryGrouping.filterLibraryNotes(index)
        assertFalse(libraryOnly.any { it.type == "article" })
        assertTrue(libraryOnly.any { it.title == "Shaft Design" })

        // And exposed via subjectWikiArticles lookup map
        val wikiMap = LibraryGrouping.subjectWikiArticles(index)
        assertEquals(wiki.path, wikiMap["machine design 1"]?.path)

        // Upload safety toggle stays OFF by default; turning it ON allows pushing to qbank
        assertNotNull(
            QBankRepoSyncEngine.validateUploadAllowed(
                uploadEnabled = false,
                owner = "wildampharos9000-create",
                repo = "qbank",
                token = "ghp_dummy",
            ),
        )
        assertNull(
            QBankRepoSyncEngine.validateUploadAllowed(
                uploadEnabled = true,
                owner = "wildampharos9000-create",
                repo = "qbank",
                token = "ghp_dummy",
            ),
        )
    }

    @Test
    fun studyLoopResolver_matchesDueFirstCardsUsingWikiMapAndFindsCompanionDrill() {
        val now = 1_700_000_000_000L
        val cards = listOf(
            sampleCard(id = "c_rest", topic = "Stress analysis & Mohr's circle"),
            sampleCard(id = "c_new", topic = "Stress analysis & Mohr's circle"),
            sampleCard(id = "c_due", topic = "Stress analysis & Mohr's circle"),
            sampleCard(id = "c_other", subjectArea = "Thermodynamics 1", group = "PIPE", topic = "Steam Cycles"),
        )
        val srs = mapOf(
            "c_due" to SrsState(cardId = "c_due", reps = 2, due = now - 10_000L),
            "c_rest" to SrsState(cardId = "c_rest", reps = 3, due = now + 86_400_000L),
        )
        val wikiMap = StudyLoopResolver.parseWikiMapJson(
            """{"Stress analysis & Mohr's circle": "Stress analysis and failure theories"}""",
        )

        val note = PrimerNoteMeta(
            path = "MDSP/Machine Design 1/Stress analysis and failure theories.md",
            title = "Stress analysis and failure theories",
            subject = "Machine Design 1",
            boardGroup = "MDSP",
            semester = "",
            type = "pack",
            folder = "MDSP/Machine Design 1",
        )

        val matched = StudyLoopResolver.matchCardsForNote(
            note = note,
            allCards = cards,
            srsMap = srs,
            wikiSectionToBankTopics = wikiMap,
            nowMs = now,
            shuffleBuckets = false,
        )
        assertEquals(listOf("c_due", "c_new", "c_rest"), matched)

        // Companion drill resolution by explicit frontmatter `drill:` ID
        val reviewer = PrimerNoteMeta(
            path = "MDSP/Machine Design 1/Keys - Reviewer.md",
            title = "Keys & Pins - Reviewer",
            subject = "Machine Design 1",
            boardGroup = "MDSP",
            semester = "",
            type = "reviewer",
            folder = "MDSP/Machine Design 1",
            companionDrillId = "md1-keys",
        )
        val keysDrill = sampleDrill(
            id = "md1-keys",
            title = "Keys and Pins",
            formulas = listOf("Key shear stress" to "\\tau = 2T / (b L D)"),
        )
        val shaftsDrill = sampleDrill(
            id = "md1-shafts",
            title = "Shaft Design",
            reviewer = "[[Shaft Design]]",
        )
        assertEquals(
            "md1-keys",
            StudyLoopResolver.findCompanionDrill(reviewer, listOf(shaftsDrill, keysDrill))?.id,
        )

        // Reverse wikilink match from pack.reviewer
        val shaftPack = note.copy(title = "Shaft Design", path = "MDSP/Machine Design 1/Shaft Design.md")
        assertEquals(
            "md1-shafts",
            StudyLoopResolver.findCompanionDrill(shaftPack, listOf(shaftsDrill, keysDrill))?.id,
        )
    }

    @Test
    fun studyLoopResolver_extractsFormulasFromDrillAndAppendixWithoutExamples() {
        val markdown = listOf(
            "# Keys and Pins",
            "",
            "## Worked Example",
            "Suppose \$T = 100\\text{ N}\\cdot\\text{m}\$:",
            "\$\$",
            "F = \\frac{2(100)}{0.05} = 4000\\text{ N}",
            "\$\$",
            "",
            "## Core Relations",
            "**Bearing stress on a square key**",
            "\$\$",
            "\\sigma_c = \\frac{4T}{h L D}",
            "\$\$",
            "",
            "## Appendix A: Formula Sheet",
            "| Quantity | Formula |",
            "|---|---|",
            "| Tangential force | \$F_t = 2T / D\$ |",
            "- **Key width rule**: \$b = D / 4\$",
        ).joinToString("\n")

        val drill = sampleDrill(
            id = "md1-keys",
            title = "Keys",
            formulas = listOf("Key shear stress" to "\\tau = \\frac{2T}{b L D}"),
        )

        val formulas = StudyLoopResolver.extractFormulas(markdown, drill)
        assertTrue(formulas.any { it.name == "Key shear stress" && it.source == "Keys" })
        assertTrue(formulas.any { it.name.contains("Tangential force", ignoreCase = true) })
        assertTrue(formulas.any { it.name.contains("Key width rule", ignoreCase = true) })
        assertTrue(formulas.any { it.tex.contains("\\sigma_c") })
        // Worked example display block should be excluded
        assertFalse(formulas.any { it.tex.contains("4000") })
    }

    @Test
    fun readMore_fallsBackToSubjectWikiArticleWhenNoPackMatches() {
        val wikiArticle = PrimerNoteMeta(
            path = "Wiki/Fluid Mechanics.md",
            title = "Fluid Mechanics",
            subject = "Fluid Mechanics",
            boardGroup = "PIPE",
            semester = "",
            type = "article",
            folder = "Wiki",
        )
        val unrelatedPack = PrimerNoteMeta(
            path = "MDSP/Machine Design 1/Springs.md",
            title = "Helical Springs",
            subject = "Machine Design 1",
            boardGroup = "MDSP",
            semester = "",
            type = "pack",
            folder = "MDSP/Machine Design 1",
        )

        val found = ReadMore.findNote(
            query = ReadMore.Query(
                packSubject = "Fluid Mechanics",
                packLesson = "Unwritten Topic",
            ),
            notes = listOf(unrelatedPack, wikiArticle),
        )
        assertNotNull(found)
        assertEquals(wikiArticle.path, found!!.first.path)

        val card = sampleCard(
            id = "fm_1",
            group = "PIPE",
            subjectArea = "Fluid Mechanics",
            topic = "Unwritten Topic",
        )
        assertEquals(
            wikiArticle.path,
            StudyLoopResolver.findNoteForCard(card, listOf(unrelatedPack, wikiArticle))?.first?.path,
        )
    }

    @Test
    fun readerHtmlEngine_beautifyTexUpgradesFractionsProtectsUnitsAndStacksChains() {
        // Units inside \text{...} must remain untouched
        val withUnits = ReaderHtmlEngine.beautifyTex("""v = 12\,\text{m/s}""", displayMode = true)
        assertTrue(withUnits.contains("""\text{m/s}"""))

        // Algebraic ratio upgrades to \frac
        val ratio = ReaderHtmlEngine.beautifyTex("""\tau = P / A_s""", displayMode = true)
        assertTrue("Expected \\frac in: $ratio", ratio.contains("""\frac{P}{A_s}"""))

        // Parenthesized numerator upgrades cleanly
        val parenRatio = ReaderHtmlEngine.beautifyTex("""d_m = (d_p + d_c) / 2""", displayMode = true)
        assertTrue("Expected \\frac{d_p + d_c}{2} in: $parenRatio", parenRatio.contains("""\frac{d_p + d_c}{2}"""))

        // Multi-clause horizontal display equation stacks into gathered
        val multiClause = ReaderHtmlEngine.beautifyTex(
            """\sigma_1 = \frac{\sigma_x + \sigma_y}{2} + R,\quad \sigma_2 = \frac{\sigma_x + \sigma_y}{2} - R""",
            displayMode = true,
        )
        assertTrue(multiClause.contains("""\begin{gathered}"""))
        assertTrue(multiClause.contains("""\\"""))

        // fitWideMath script included in both reader and formula snippet HTML
        val snippetHtml = ReaderHtmlEngine.buildFormulaSnippetHtml(
            rawTex = """\tau = P / A_s""",
            textColorHex = "#111111",
            bgColorHex = "#ffffff",
        )
        assertTrue(snippetHtml.contains("fitAndNotify"))
        assertTrue(snippetHtml.contains("""\\frac{P}{A_s}"""))

        val compiled = ReaderHtmlEngine.compileMarkdown("# Test\n\n\$\$\\tau = P / A_s\$\$")
        val articleHtml = ReaderHtmlEngine.buildArticleDocument(
            compiled = compiled,
            palette = lightPalette,
            fontSizeSp = 17f,
            useSerif = false,
        )
        assertTrue(articleHtml.contains("fitWideMath"))
    }
}
