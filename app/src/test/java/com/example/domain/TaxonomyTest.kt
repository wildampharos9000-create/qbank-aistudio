package com.example.domain

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class TaxonomyTest {

    private val outlineText = """
        # Q-BANK TOPIC OUTLINE

        ## 1st Year - 1st Semester

        ### Thermodynamics 1  (10)
        > Group: PIPE
        - **Laws** (5)
            - First law (3)
            - Second law (2)

        ### Machine Design 1  (10)
        > Group: MDSP
        - **Springs** (6)
            - Spring types (4)
        - **Shafts** (4)
            - Torsion (4)

        ### Calculus 1  (2)
        > Group: MESL
        - **Limits** (2)
    """.trimIndent()

    private fun card(id: String, group: String, subject: String, topic: String = "", sub: String = "", ss: String = "") =
        QuestionCard(
            id = id, group = group, sheet = "", no = "", subjectArea = subject, q = "q", choices = emptyMap(),
            answer = "", answers = emptyList(), answerText = "", type = "", flag = "", myNotes = "", correction = "",
            source = "", topic = topic, subtopic = sub, subsubtopic = ss, status = "", basis = "",
        )

    private val cards = listOf(
        card("t1", "PIPE", "Thermodynamics 1", "Laws", "First law"),
        card("t2", "PIPE", "Thermodynamics 1", "Laws", "Second law"),
        card("m1", "MDSP", "Machine Design 1", "Springs", "Spring types", "Helical; Leaf"),
        card("m2", "MDSP", "Machine Design 1", "Shafts", "Torsion"),
        card("m3", "MD", "Machine Design 1", "Springs"),
        card("c1", "MESL", "Calculus 1", "Limits"),
    )

    private val outline = Taxonomy.parseOutline(outlineText)
    private val tree = Taxonomy.buildTree(cards, outline)

    @Test
    fun outlineGivesGroupsAndOrder() {
        assertEquals("MDSP", outline["machine design 1"]?.group)
        assertEquals(listOf("Springs", "Shafts"), outline["machine design 1"]?.topics)
        assertEquals(listOf("First law", "Second law"), outline["thermodynamics 1"]?.subtopics?.get("laws"))
    }

    @Test
    fun treeStartsAtBoardGroupsInExamOrder() {
        assertEquals(listOf("MESL", "PIPE", "MDSP"), tree.map { it.name })
        val md = tree.first { it.name == "MDSP" }.children.single()
        assertEquals("Machine Design 1", md.name)
        assertEquals(listOf("Springs", "Shafts"), md.children.map { it.name })
        // An old "MD" card lands under MDSP.
        assertTrue("m3" in md.cardIds)
    }

    @Test
    fun nothingChosenMeansNoFilter() {
        assertNull(Taxonomy.cascadeCardIds(tree, emptySet()))
    }

    @Test
    fun mdspShowsOnlyMdspCards() {
        assertEquals(setOf("m1", "m2", "m3"), Taxonomy.cascadeCardIds(tree, setOf("MDSP")))
    }

    @Test
    fun twoGroupsGiveTheirUnion() {
        assertEquals(setOf("m1", "m2", "m3", "c1"), Taxonomy.cascadeCardIds(tree, setOf("MDSP", "MESL")))
    }

    @Test
    fun topicNarrowsOnlyItsOwnSubject() {
        val chosen = setOf("PIPE", "MDSP", "MDSP|Machine Design 1", "MDSP|Machine Design 1|Springs")
        // PIPE has nothing picked under it, so all of PIPE stays.
        assertEquals(setOf("t1", "t2", "m1", "m3"), Taxonomy.cascadeCardIds(tree, chosen))
    }

    @Test
    fun subSubtopicsSplitOnSemicolons() {
        val chosen = setOf(
            "MDSP", "MDSP|Machine Design 1", "MDSP|Machine Design 1|Springs",
            "MDSP|Machine Design 1|Springs|Spring types", "MDSP|Machine Design 1|Springs|Spring types|Leaf",
        )
        assertEquals(setOf("m1"), Taxonomy.cascadeCardIds(tree, chosen))
    }

    @Test
    fun levelsOnlyOfferChildrenOfPicks() {
        val levels = Taxonomy.levelOptions(tree, setOf("MDSP"))
        assertEquals(2, levels.size)
        assertEquals(listOf("Machine Design 1"), levels[1].map { it.name })
        val deeper = Taxonomy.levelOptions(tree, setOf("MDSP", "MDSP|Machine Design 1"))
        assertEquals(listOf("Springs", "Shafts"), deeper[2].map { it.name })
    }

    @Test
    fun untickingAParentDropsItsChildren() {
        val md = tree.first { it.name == "MDSP" }
        val next = Taxonomy.toggle(setOf("MDSP", "MDSP|Machine Design 1", "PIPE"), md)
        assertEquals(setOf("PIPE"), next)
    }

    @Test
    fun oldKeysWithoutGroupAreUpgraded() {
        assertEquals(
            setOf("MDSP|Machine Design 1|Springs"),
            Taxonomy.upgradeKeys(tree, listOf("Machine Design 1|Springs", "Gone|Nothing")),
        )
    }
}
