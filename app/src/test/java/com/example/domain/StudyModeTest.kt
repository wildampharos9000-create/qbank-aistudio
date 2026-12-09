package com.example.domain

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class StudyModeTest {

    private val sampleOutline = Taxonomy.parseOutline(
        """
        ## 1st Year - 1st Semester

        ### Calculus 1 (10)
        > Group: MESL
        - **Limits** (5)

        ### Thermodynamics 1 (8)
        > Group: PIPE
        - **First Law** (4)

        ### Machine Design 1 (12)
        > Group: MDSP
        - **Shafts** (6)
        """.trimIndent(),
    )

    private fun card(id: String, group: String, subject: String) = QuestionCard(
        id = id,
        group = group,
        sheet = "Bank",
        no = id,
        subjectArea = subject,
        q = "Question $id",
        choices = mapOf("A" to "1", "B" to "2"),
        answer = "A",
        answers = listOf("A"),
        answerText = "1",
        type = "Theory",
        flag = "",
        myNotes = "",
        correction = "",
        source = "",
        topic = "",
        subtopic = "",
        subsubtopic = "",
        status = "confirmed",
        basis = "",
    )

    private fun note(path: String, boardGroup: String, subject: String, type: String = "primer") =
        PrimerNoteMeta(
            path = path,
            title = path,
            subject = subject,
            boardGroup = boardGroup,
            semester = "1st Year",
            type = type,
            folder = "",
        )

    private fun pack(id: String, boardGroup: String, subject: String) = DrillPack(
        id = id,
        title = id,
        subject = subject,
        boardGroup = boardGroup,
        lesson = "Lesson 1",
        formulas = emptyList(),
        items = emptyList(),
    )

    @Test
    fun `each study mode has a distinct default color palette and parses case-insensitively`() {
        val palettes = StudyMode.entries.map { it.defaultPalette }.toSet()
        assertEquals(3, palettes.size)
        assertEquals(StudyMode.PIPE, StudyMode.fromCode("pipe"))
        assertEquals(StudyMode.MESL, StudyMode.fromCode(" MESL "))
        assertEquals(StudyMode.MDSP, StudyMode.fromCode("Mdsp"))
        assertEquals(StudyMode.PIPE, StudyMode.fromCode(null))
        assertEquals(StudyMode.PIPE, StudyMode.fromCode("unknown"))
    }

    @Test
    fun `AppSettings resolves activePalette per study mode independently`() {
        val settings = AppSettings(
            studyMode = StudyMode.MESL,
            pipePalette = PaletteOption.CORAL,
            meslPalette = PaletteOption.IRIS,
            mdspPalette = PaletteOption.SAGE,
        )
        assertEquals(PaletteOption.IRIS, settings.activePalette)
        assertEquals(PaletteOption.CORAL, settings.paletteFor(StudyMode.PIPE))
        assertEquals(PaletteOption.SAGE, settings.paletteFor(StudyMode.MDSP))
    }

    @Test
    fun `filterCards and filterNotes strictly isolate the active mode`() {
        val cards = listOf(
            card("p1", "PIPE", "Thermodynamics 1"),
            card("m1", "MESL", "Calculus 1"),
            card("d1", "MDSP", "Machine Design 1"),
        )
        assertEquals(listOf("p1"), StudyModeScope.filterCards(cards, StudyMode.PIPE).map { it.id })
        assertEquals(listOf("m1"), StudyModeScope.filterCards(cards, StudyMode.MESL).map { it.id })
        assertEquals(listOf("d1"), StudyModeScope.filterCards(cards, StudyMode.MDSP).map { it.id })

        val notes = listOf(
            note("pipe/thermo.md", "PIPE", "Thermodynamics 1"),
            note("mesl/calc.md", "MESL", "Calculus 1", type = "pack"),
            note("mdsp/shafts.md", "MDSP", "Machine Design 1"),
            note("other/orientation.md", "Other", "Orientation"),
            note("index.md", "", ""),
        )
        assertEquals(listOf("pipe/thermo.md"), StudyModeScope.filterNotes(notes, StudyMode.PIPE).map { it.path })
        assertEquals(listOf("mesl/calc.md"), StudyModeScope.filterNotes(notes, StudyMode.MESL).map { it.path })
        assertEquals(listOf("mdsp/shafts.md"), StudyModeScope.filterNotes(notes, StudyMode.MDSP).map { it.path })
    }

    @Test
    fun `filterDrillPacks keeps active mode and universal blank-group packs while excluding other modes`() {
        val packs = listOf(
            pack("p_thermo", "PIPE", "Thermodynamics 1"),
            pack("d_shafts", "MDSP", "Machine Design 1"),
            pack("m_calc_via_outline", "", "Calculus 1"),
            pack("u_units", "", "Units and Dimensions"),
        )

        val pipeIds = StudyModeScope.filterDrillPacks(packs, sampleOutline, StudyMode.PIPE).map { it.id }
        assertEquals(listOf("p_thermo", "u_units"), pipeIds)

        val meslIds = StudyModeScope.filterDrillPacks(packs, sampleOutline, StudyMode.MESL).map { it.id }
        assertEquals(listOf("m_calc_via_outline", "u_units"), meslIds)

        val mdspIds = StudyModeScope.filterDrillPacks(packs, sampleOutline, StudyMode.MDSP).map { it.id }
        assertEquals(listOf("d_shafts", "u_units"), mdspIds)
    }

    @Test
    fun `filterReviewSets scopes explicit groups, taxonomy selections, fixed card lists, and subjects`() {
        val cards = listOf(
            card("p1", "PIPE", "Thermodynamics 1"),
            card("m1", "MESL", "Calculus 1"),
            card("d1", "MDSP", "Machine Design 1"),
        )
        val cardsById = cards.associateBy { it.id }

        val sets = listOf(
            SavedReviewSet(id = "s_group_pipe", name = "PIPE only", boardGroup = "PIPE"),
            SavedReviewSet(id = "s_tax_mesl", name = "Calc limits", taxSel = listOf("MESL|Calculus 1|Limits")),
            SavedReviewSet(id = "s_fixed_mdsp", name = "Shafts pick", cardIds = listOf("d1")),
            SavedReviewSet(id = "s_subj_pipe", name = "Thermo subject", subjectArea = "Thermodynamics 1"),
            SavedReviewSet(id = "s_generic", name = "All bookmarks", bookmarksOnly = true),
        )

        val pipeSetIds = StudyModeScope.filterReviewSets(sets, StudyMode.PIPE, cardsById, sampleOutline).map { it.id }
        assertEquals(listOf("s_group_pipe", "s_subj_pipe", "s_generic"), pipeSetIds)

        val meslSetIds = StudyModeScope.filterReviewSets(sets, StudyMode.MESL, cardsById, sampleOutline).map { it.id }
        assertEquals(listOf("s_tax_mesl", "s_generic"), meslSetIds)

        val mdspSetIds = StudyModeScope.filterReviewSets(sets, StudyMode.MDSP, cardsById, sampleOutline).map { it.id }
        assertEquals(listOf("s_fixed_mdsp", "s_generic"), mdspSetIds)
    }

    @Test
    fun `filterDrillSets and filterSavedSections hide items belonging to other modes`() {
        val packs = listOf(
            pack("p_thermo", "PIPE", "Thermodynamics 1"),
            pack("d_shafts", "MDSP", "Machine Design 1"),
            pack("u_units", "", "Units and Dimensions"),
        )
        val drillSets = listOf(
            SavedDrillSet(id = "ds_pipe", name = "Thermo drill", tier = DrillTier.EASY, topicIds = listOf("Thermodynamics 1 > First Law")),
            SavedDrillSet(id = "ds_mdsp", name = "Shafts drill", tier = DrillTier.AVERAGE, topicIds = listOf("Machine Design 1 > Shafts")),
            SavedDrillSet(id = "ds_units", name = "Units drill", tier = DrillTier.EASY, topicIds = listOf("Units and Dimensions > SI")),
        )

        val pipeDrillSets = StudyModeScope.filterDrillSets(drillSets, StudyMode.PIPE, packs, sampleOutline).map { it.id }
        assertEquals(listOf("ds_pipe", "ds_units"), pipeDrillSets)

        val sections = listOf(
            SavedNoteSection(key = "k1", path = "pipe/thermo.md", heading = "Cycle", noteTitle = "Thermo"),
            SavedNoteSection(key = "k2", path = "mesl/calc.md", heading = "Limits", noteTitle = "Calc"),
        )
        val pipeSections = StudyModeScope.filterSavedSections(sections, setOf("pipe/thermo.md")).map { it.key }
        assertEquals(listOf("k1"), pipeSections)
    }

    @Test
    fun `filterRecents scopes questions, notes, drills, sets, and topics to the active mode`() {
        val cardsById = mapOf(
            "p1" to card("p1", "PIPE", "Thermodynamics 1"),
            "m1" to card("m1", "MESL", "Calculus 1"),
        )
        val notesByPath = mapOf(
            "pipe/thermo.md" to note("pipe/thermo.md", "PIPE", "Thermodynamics 1"),
            "mdsp/shafts.md" to note("mdsp/shafts.md", "MDSP", "Machine Design 1"),
        )
        val packsById = mapOf(
            "p_thermo" to pack("p_thermo", "PIPE", "Thermodynamics 1"),
            "d_shafts" to pack("d_shafts", "MDSP", "Machine Design 1"),
            "u_units" to pack("u_units", "", "Units and Dimensions"),
        )
        val recents = listOf(
            RecentEntry("q:p1", "Card", "Thermo Q", "question", "p1", 10L),
            RecentEntry("q:m1", "Card", "Calc Q", "question", "m1", 9L),
            RecentEntry("n:pipe", "Note", "Thermo Note", "note", "pipe/thermo.md", 8L),
            RecentEntry("n:mdsp", "Note", "Shafts Note", "note", "mdsp/shafts.md", 7L),
            RecentEntry("d:pipe", "Drill", "Thermo Drill", "drill", "p_thermo", 6L),
            RecentEntry("d:mdsp", "Drill", "Shafts Drill", "drill", "d_shafts", 5L),
            RecentEntry("d:units", "Drill", "Units Drill", "drill", "u_units", 4L),
            RecentEntry("d:bank_pipe", "Drill", "PIPE Problem Bank", "drill", BankDrillItem.BANK_DRILL_ID, 3L),
            RecentEntry("d:bank_mesl", "Drill", "MESL Problem Bank", "drill", BankDrillItem.BANK_DRILL_ID, 2L),
            RecentEntry("t:pipe", "Topic", "PIPE Topic", "topic", "PIPE|Thermodynamics 1", 1L),
            RecentEntry("t:mesl", "Topic", "MESL Topic", "topic", "MESL|Calculus 1", 0L),
        )

        val filtered = StudyModeScope.filterRecents(
            recents = recents,
            mode = StudyMode.PIPE,
            cardsById = cardsById,
            notesByPath = notesByPath,
            packsById = packsById,
            outline = sampleOutline,
            visibleReviewSetIds = emptySet(),
            visibleDrillSetIds = emptySet(),
        ).map { it.key }

        assertTrue("q:p1" in filtered)
        assertTrue("n:pipe" in filtered)
        assertTrue("d:pipe" in filtered)
        assertTrue("d:units" in filtered)
        assertTrue("d:bank_pipe" in filtered)
        assertTrue("t:pipe" in filtered)
        assertFalse("q:m1" in filtered)
        assertFalse("n:mdsp" in filtered)
        assertFalse("d:mdsp" in filtered)
        assertFalse("d:bank_mesl" in filtered)
        assertFalse("t:mesl" in filtered)
    }
}
