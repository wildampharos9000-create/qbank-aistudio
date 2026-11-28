package com.example.domain

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class ReviewSetEngineTest {

    private val now = 1_700_000_000_000L
    private val dayMs = SpacedRepetitionEngine.DAY_MS

    private fun card(
        id: String,
        area: String,
        topic: String,
        sub: String = "General",
        group: String = "MDSP",
        type: String = "MCQ",
        status: String = "confirmed",
        flag: String = "",
    ) = QuestionCard(
        id = id,
        group = group,
        sheet = "Bank",
        no = id,
        subjectArea = area,
        q = "Question $id",
        choices = if (type == "MCQ") mapOf("A" to "1", "B" to "2") else emptyMap(),
        answer = if (type == "MCQ") "A" else "",
        answers = if (type == "MCQ") listOf("A") else emptyList(),
        answerText = "1",
        type = type,
        flag = flag,
        myNotes = "",
        correction = "",
        source = "",
        topic = topic,
        subtopic = sub,
        subsubtopic = "",
        status = status,
        basis = "",
    )

    private fun sampleTree(): Pair<List<QuestionCard>, List<TopicNode>> {
        val c1 = card("c1", "Machine Design 1", "Shafts", "Torsion")
        val c2 = card("c2", "Machine Design 1", "Shafts", "Bending")
        val c3 = card("c3", "Machine Design 1", "Springs", "Helical")
        val c4 = card("c4", "Thermodynamics 1", "First Law", "Closed", group = "PIPE")
        val c5 = card("c5", "Thermodynamics 1", "Second Law", "Carnot", group = "PIPE", status = "unchecked")

        val shaftsSub1 = TopicNode("Torsion", listOf("Machine Design 1", "Shafts", "Torsion"), listOf("c1"))
        val shaftsSub2 = TopicNode("Bending", listOf("Machine Design 1", "Shafts", "Bending"), listOf("c2"))
        val shafts = TopicNode("Shafts", listOf("Machine Design 1", "Shafts"), listOf("c1", "c2"), listOf(shaftsSub1, shaftsSub2))
        val springs = TopicNode("Springs", listOf("Machine Design 1", "Springs"), listOf("c3"))
        val md1 = TopicNode("Machine Design 1", listOf("Machine Design 1"), listOf("c1", "c2", "c3"), listOf(shafts, springs))

        val firstLaw = TopicNode("First Law", listOf("Thermodynamics 1", "First Law"), listOf("c4"))
        val secondLaw = TopicNode("Second Law", listOf("Thermodynamics 1", "Second Law"), listOf("c5"))
        val th1 = TopicNode("Thermodynamics 1", listOf("Thermodynamics 1"), listOf("c4", "c5"), listOf(firstLaw, secondLaw))

        return listOf(c1, c2, c3, c4, c5) to listOf(md1, th1)
    }

    @Test
    fun `fixed cardIds set returns exact matching list`() {
        val (cards, tree) = sampleTree()
        val set = SavedReviewSet(
            id = "s1",
            name = "Picked",
            cardIds = listOf("c5", "c1", "c3"),
            includeMcq = true,
            includeOpen = true,
            includeVerified = true,
            includeSourceOnly = true,
            includeWarned = true,
        )
        val matched = ReviewSetEngine.matchingCards(
            set = set,
            allCards = cards,
            cardsById = cards.associateBy { it.id },
            topicTree = tree,
            srsMap = emptyMap(),
            attemptMap = emptyMap(),
            bookmarks = emptySet(),
            now = now,
        )
        assertEquals(listOf("c5", "c1", "c3"), matched.map { it.id })
    }

    @Test
    fun `toggleSubtree propagates downward and clears ancestors on uncheck`() {
        val (_, tree) = sampleTree()
        val parentMap = ReviewSetEngine.buildParentMap(tree)
        val md1 = tree[0]
        val shafts = md1.children[0]
        val torsion = shafts.children[0]

        val allMd1 = ReviewSetEngine.toggleSubtree(md1, checked = true, selected = emptySet(), parentMap = parentMap)
        assertEquals(ReviewSetEngine.CheckState.ON, ReviewSetEngine.nodeCheckState(md1, allMd1))
        assertEquals(setOf("c1", "c2", "c3"), ReviewSetEngine.selectedCardIds(tree, allMd1))

        // Uncheck one leaf -> parent Shafts and grandparent MD1 become MIXED, c1 excluded
        val withoutTorsion = ReviewSetEngine.toggleSubtree(torsion, checked = false, selected = allMd1, parentMap = parentMap)
        assertEquals(ReviewSetEngine.CheckState.OFF, ReviewSetEngine.nodeCheckState(torsion, withoutTorsion))
        assertEquals(ReviewSetEngine.CheckState.MIXED, ReviewSetEngine.nodeCheckState(shafts, withoutTorsion))
        assertEquals(ReviewSetEngine.CheckState.MIXED, ReviewSetEngine.nodeCheckState(md1, withoutTorsion))
        assertEquals(setOf("c2", "c3"), ReviewSetEngine.selectedCardIds(tree, withoutTorsion))
    }

    @Test
    fun `dealQueue puts due cards first then new cards and respects caps`() {
        val (cards, _) = sampleTree()
        val srs = mapOf(
            "c3" to SrsState("c3", reps = 2, ivl = 2, due = now - 2 * dayMs),
            "c1" to SrsState("c1", reps = 1, ivl = 1, due = now - dayMs),
        )
        val set = SavedReviewSet(id = "s1", name = "Test", maxNew = 2, maxRev = 10)
        val queue = ReviewSetEngine.dealQueue(set, cards, srs, now = now, shuffleOthers = false)
        assertEquals(listOf("c3", "c1", "c2", "c4"), queue)
    }

    @Test
    fun `redealRest preserves answered prefix and runResults while updating remainder`() {
        val (cards, _) = sampleTree()
        val set = SavedReviewSet(
            id = "s1",
            name = "Active Run",
            runQueue = listOf("c1", "c2", "c3", "c4"),
            runIndex = 2,
            runResults = mapOf("c1" to true, "c2" to false),
            maxNew = 10,
            maxRev = 10,
        )
        // Suppose user edited set to only include c1, c2, c5
        val newMatching = cards.filter { it.id in setOf("c1", "c2", "c5") }
        val redealt = ReviewSetEngine.redealRest(set, newMatching, emptyMap(), now = now, shuffleOthers = false)

        assertEquals(2, redealt.runIndex)
        assertEquals(listOf("c1", "c2", "c5"), redealt.runQueue)
        assertEquals(mapOf("c1" to true, "c2" to false), redealt.runResults)
        assertTrue(redealt.hasActiveRun)
    }
}
