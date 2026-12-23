package com.example.domain

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class ReviewGroupingTest {

    private fun note(
        path: String,
        title: String,
        subject: String,
        order: Int = -1,
        boardGroup: String = "PIPE",
    ) = PrimerNoteMeta(
        path = path,
        title = title,
        subject = subject,
        boardGroup = boardGroup,
        semester = "",
        type = "reviewer",
        folder = "",
        topicWebOrder = order,
    )

    @Test
    fun groupsByCanonicalSubjectAndOrdersByTopicOrder() {
        val outline = Taxonomy.parseOutline(
            """
            ## PIPE
            ### Thermodynamics 1 (10)
            > Group: PIPE
            ### Power Plant Design with Renewable Energy (20)
            > Group: PIPE
            """.trimIndent(),
        )
        val reviewers = listOf(
            note("ppe/b.md", "Steam Turbines - Reviewer", "Power Plant Engineering", order = 2),
            note("ppe/a.md", "Boilers - Reviewer", "Power Plant Design with Renewable Energy", order = 1),
            note("t1/a.md", "Ideal Gases - Reviewer", "Thermodynamics 1", order = 1),
        )

        val groups = ReviewGrouping.groupReviewers(reviewers, outline, StudyMode.PIPE, emptySet())
        assertEquals(2, groups.size)
        assertEquals("Thermodynamics 1", groups[0].subject)
        assertEquals("Power Plant Design with Renewable Energy", groups[1].subject)
        assertEquals(listOf("Boilers - Reviewer", "Steam Turbines - Reviewer"), groups[1].reviewers.map { it.title })
    }

    @Test
    fun filtersByUnreadDrillAndSearchTokens() {
        val outline = Taxonomy.Outline()
        val r1 = note("p/1.md", "Boilers - Reviewer", "Power Plant Engineering")
        val r2 = note("p/2.md", "Condensers - Reviewer", "Power Plant Engineering")

        val unread = ReviewGrouping.groupReviewers(
            listOf(r1, r2), outline, StudyMode.PIPE, packsDone = setOf("p/1.md"),
            filter = ReviewGrouping.ReviewFilter.UNREAD,
        )
        assertEquals(listOf("Condensers - Reviewer"), unread.single().reviewers.map { it.title })

        val withDrill = ReviewGrouping.groupReviewers(
            listOf(r1, r2), outline, StudyMode.PIPE, packsDone = emptySet(),
            filter = ReviewGrouping.ReviewFilter.WITH_DRILL,
            hasCompanionDrill = { it.path == "p/1.md" },
        )
        assertEquals(listOf("Boilers - Reviewer"), withDrill.single().reviewers.map { it.title })

        val searched = ReviewGrouping.groupReviewers(
            listOf(r1, r2), outline, StudyMode.PIPE, packsDone = emptySet(),
            query = "power condensers",
        )
        assertTrue(searched.size == 1 && searched[0].reviewers.map { it.title } == listOf("Condensers - Reviewer"))
    }
}
