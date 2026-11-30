package com.example.domain

import org.junit.Assert.assertEquals
import org.junit.Test

class FiledUnderTest {

    private fun card(
        id: String,
        group: String,
        subject: String,
        topic: String,
        subtopic: String = "",
        subsubtopic: String = "",
    ) = QuestionCard(
        id = id,
        group = group,
        sheet = "Bank",
        no = id,
        subjectArea = subject,
        q = "Q$id",
        choices = mapOf("A" to "1"),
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

    private val outline = Taxonomy.parseOutline(
        """
        ### Machine Design 1
        > Group: MDSP
        - **Shafts**
            - Torsion
                - Hollow Shafts
            - Shared Sub
        - **Springs**
            - Helical
            - Shared Sub

        ### Machine Design 2
        > Group: MDSP
        - **Shafts**
            - Torsion
        - **Gears**
        """.trimIndent(),
    )

    @Test
    fun `changing subject clears lower levels when invalid and keeps them when still valid`() {
        val tree = emptyList<TopicNode>()
        val start = FiledUnder.FilingValue(
            subjectArea = "Machine Design 1",
            topic = "Shafts",
            subtopic = "Torsion",
            subsubtopics = listOf("Hollow Shafts"),
        )

        // Machine Design 2 also has Shafts › Torsion, but not Hollow Shafts.
        val movedShared = FiledUnder.selectSubject(start, "Machine Design 2", outline, tree)
        assertEquals("Machine Design 2", movedShared.subjectArea)
        assertEquals("Shafts", movedShared.topic)
        assertEquals("Torsion", movedShared.subtopic)
        assertEquals(emptyList<String>(), movedShared.subsubtopics)

        // Changing topic to Gears clears subtopic and sub-subtopics.
        val changedTopic = FiledUnder.selectTopic(movedShared, "Gears", outline, tree)
        assertEquals("Gears", changedTopic.topic)
        assertEquals("", changedTopic.subtopic)
        assertEquals(emptyList<String>(), changedTopic.subsubtopics)
    }

    @Test
    fun `changing topic keeps matching subtopic if valid under new topic`() {
        val start = FiledUnder.FilingValue(
            subjectArea = "Machine Design 1",
            topic = "Shafts",
            subtopic = "Shared Sub",
            subsubtopics = listOf("Custom Leaf"),
        )
        val next = FiledUnder.selectTopic(start, "Springs", outline, emptyList())
        assertEquals("Springs", next.topic)
        assertEquals("Shared Sub", next.subtopic)
        assertEquals(emptyList<String>(), next.subsubtopics)
    }

    @Test
    fun `buildRenameEdits renames topic subtopic and semicolon-joined sub-subtopic cleanly`() {
        val cards = listOf(
            card("c1", "MDSP", "Machine Design 1", "Springs", "Helical", "Compression; Fatigue"),
            card("c2", "MDSP", "Machine Design 1", "Springs", "Helical", "Compression"),
            card("c3", "MDSP", "Machine Design 1", "Springs", "Leaf", "Compression"),
            card("c4", "MDSP", "Machine Design 1", "Shafts", "Torsion", "Compression"),
        )

        // Rename topic "Springs" -> "Mechanical Springs"
        val topicEdits = FiledUnder.buildRenameEdits(
            cards = cards,
            nodePath = listOf("MDSP", "Machine Design 1", "Springs"),
            newNameRaw = "Mechanical Springs",
        )
        assertEquals(listOf("c1", "c2", "c3"), topicEdits.map { it.first })
        assertEquals(mapOf("topic" to "Mechanical Springs"), topicEdits.first().second)

        // Rename subtopic "Helical" -> "Helical Coil"
        val subEdits = FiledUnder.buildRenameEdits(
            cards = cards,
            nodePath = listOf("MDSP", "Machine Design 1", "Springs", "Helical"),
            newNameRaw = "Helical Coil",
        )
        assertEquals(listOf("c1", "c2"), subEdits.map { it.first })
        assertEquals(mapOf("subtopic" to "Helical Coil"), subEdits.first().second)

        // Rename sub-subtopic "Compression" under Springs › Helical -> "Axial Compression"
        val ssEdits = FiledUnder.buildRenameEdits(
            cards = cards,
            nodePath = listOf("MDSP", "Machine Design 1", "Springs", "Helical", "Compression"),
            newNameRaw = "Axial Compression",
        )
        assertEquals(
            mapOf(
                "c1" to mapOf("subsubtopic" to "Axial Compression; Fatigue"),
                "c2" to mapOf("subsubtopic" to "Axial Compression"),
            ),
            ssEdits.toMap(),
        )
    }
}
