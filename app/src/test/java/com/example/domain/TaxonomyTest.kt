package com.example.domain

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class TaxonomyTest {

    private fun card(
        id: String,
        group: String,
        subject: String,
        topic: String = "",
        subtopic: String = "",
        subsubtopic: String = "",
    ) = QuestionCard(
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
        topic = topic,
        subtopic = subtopic,
        subsubtopic = subsubtopic,
        status = "confirmed",
        basis = "",
    )

    private val sampleOutlineText = """
        ## 1st Year - 1st Semester

        ### Calculus 1 (10)
        > Group: MESL
        - **Limits** (5)
            - Basic Limits (3)
                - Direct Substitution (2)
                - L'Hopital Rule (1)
        - **Derivatives** (5)

        ### Thermodynamics 1 (8)
        > Group: PIPE
        - **First Law** (4)
        - **Second Law** (4)

        ### Machine Design 1 (12)
        > Group: MDSP
        - **Shafts** (6)
            - Torsion (4)
            - Bending (2)
        - **Springs** (6)
            - Helical (6)
                - Compression (4)
                - Extension (2)

        ### Machine Design 2 (4)
        > Group: MDSP
        - **Gears** (4)
    """.trimIndent()

    private fun sampleCards(): List<QuestionCard> = listOf(
        card("m1", "MESL", "Calculus 1", "Limits", "Basic Limits", "Direct Substitution; L'Hopital Rule"),
        card("m2", "MESL", "Calculus 1", "Derivatives"),
        card("p1", "PIPE", "Thermodynamics 1", "First Law"),
        card("d1", "MDSP", "Machine Design 1", "Shafts", "Torsion"),
        card("d2", "MDSP", "Machine Design 1", "Springs", "Helical", "Compression; Extension"),
        card("d3", "MDSP", "Machine Design 2", "Gears"),
    )

    @Test
    fun `parseOutline preserves curriculum order instead of alphabetical order`() {
        val outline = Taxonomy.parseOutline(sampleOutlineText)
        assertEquals(
            listOf("Calculus 1", "Thermodynamics 1", "Machine Design 1", "Machine Design 2"),
            outline.subjects.map { it.name },
        )
        assertEquals("MDSP", outline.groupForSubject("Machine Design 1"))

        val tree = Taxonomy.buildTree(sampleCards(), outline)
        assertEquals(listOf("MESL", "PIPE", "MDSP"), tree.map { it.name })
        val mdsp = tree.first { it.name == "MDSP" }
        assertEquals(listOf("Machine Design 1", "Machine Design 2"), mdsp.children.map { it.name })
        val md1 = mdsp.children.first { it.name == "Machine Design 1" }
        assertEquals(listOf("Shafts", "Springs"), md1.children.map { it.name })
    }

    @Test
    fun `MDSP filter gives only MDSP cards`() {
        val outline = Taxonomy.parseOutline(sampleOutlineText)
        val tree = Taxonomy.buildTree(sampleCards(), outline)

        val ids = Taxonomy.cascadeCardIds(tree, setOf("MDSP"))
        assertEquals(setOf("d1", "d2", "d3"), ids)
    }

    @Test
    fun `two board groups MESL and MDSP give cards from both`() {
        val outline = Taxonomy.parseOutline(sampleOutlineText)
        val tree = Taxonomy.buildTree(sampleCards(), outline)

        val ids = Taxonomy.cascadeCardIds(tree, setOf("MESL", "MDSP"))
        assertEquals(setOf("m1", "m2", "d1", "d2", "d3"), ids)
    }

    @Test
    fun `picking a topic under subject A leaves another picked subject B whole`() {
        val outline = Taxonomy.parseOutline(sampleOutlineText)
        val tree = Taxonomy.buildTree(sampleCards(), outline)

        // Pick both Machine Design 1 and Machine Design 2, then narrow only MD1 to Springs.
        val chosen = setOf(
            "MDSP|Machine Design 1",
            "MDSP|Machine Design 1|Springs",
            "MDSP|Machine Design 2",
        )
        val ids = Taxonomy.cascadeCardIds(tree, chosen)
        assertEquals(setOf("d2", "d3"), ids)
    }

    @Test
    fun `sub-subtopics split on semicolon and appear as level-5 children`() {
        val outline = Taxonomy.parseOutline(sampleOutlineText)
        val tree = Taxonomy.buildTree(sampleCards(), outline)

        assertEquals(listOf("Compression", "Extension"), Taxonomy.splitSubsubtopics("Compression; Extension; compression"))

        val helical = Taxonomy.findNodeByPath(tree, listOf("MDSP", "Machine Design 1", "Springs", "Helical"))!!
        assertEquals(listOf("Compression", "Extension"), helical.children.map { it.name })
        assertEquals(listOf("d2"), helical.children[0].cardIds)
        assertEquals(listOf("d2"), helical.children[1].cardIds)
    }

    @Test
    fun `unticking a parent drops all chosen descendants under it`() {
        val outline = Taxonomy.parseOutline(sampleOutlineText)
        val tree = Taxonomy.buildTree(sampleCards(), outline)

        val mdsp = tree.first { it.name == "MDSP" }
        val md1 = mdsp.children.first { it.name == "Machine Design 1" }
        val initial = setOf(
            "MDSP",
            "MDSP|Machine Design 1",
            "MDSP|Machine Design 1|Springs",
            "MDSP|Machine Design 2",
        )
        val afterUntickMd1 = Taxonomy.toggle(initial, md1)
        assertEquals(setOf("MDSP", "MDSP|Machine Design 2"), afterUntickMd1)

        val afterUntickMdsp = Taxonomy.toggle(afterUntickMd1, mdsp)
        assertEquals(emptySet<String>(), afterUntickMdsp)
        assertNull(Taxonomy.cascadeCardIds(tree, afterUntickMdsp))
    }

    @Test
    fun `upgradeKeys maps legacy group-less keys into 5-level keys`() {
        val outline = Taxonomy.parseOutline(sampleOutlineText)
        val tree = Taxonomy.buildTree(sampleCards(), outline)

        val upgraded = Taxonomy.upgradeKeys(
            tree,
            listOf("Machine Design 1|Springs", "Calculus 1", "MDSP|Machine Design 2"),
        )
        assertEquals(
            setOf(
                "MDSP|Machine Design 1|Springs",
                "MESL|Calculus 1",
                "MDSP|Machine Design 2",
            ),
            upgraded,
        )
    }
}
