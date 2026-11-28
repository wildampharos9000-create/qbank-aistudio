package com.example.ui

import androidx.compose.ui.test.ExperimentalTestApi
import androidx.compose.ui.test.hasTestTag
import androidx.compose.ui.test.hasText
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onAllNodesWithText
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import com.example.MainActivity
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

/**
 * Drives the real app on the real bundled content: the Cards filter, the Sets pane and the
 * Review screen.
 */
@OptIn(ExperimentalTestApi::class)
@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36], qualifiers = "w411dp-h891dp-xxhdpi")
class ScreensSmokeTest {

    @get:Rule
    val rule = createAndroidComposeRule<MainActivity>()

    @Suppress("UNUSED_PARAMETER")
    private fun shot(name: String) {
        // Screenshots don't render under Robolectric in this setup; kept as step markers.
    }

    private fun cardCount(): Int {
        val re = Regex("""^([\d,]+) cards$""")
        val nodes = rule.onAllNodesWithText("cards", substring = true).fetchSemanticsNodes()
        for (n in nodes) {
            val texts = n.config.getOrElseNullable(androidx.compose.ui.semantics.SemanticsProperties.Text) { null } ?: continue
            for (t in texts) {
                val m = re.find(t.text) ?: continue
                return m.groupValues[1].replace(",", "").toInt()
            }
        }
        return -1
    }

    @Test
    fun cardsFilterSetsAndReview() {
        rule.onNodeWithTag("nav_cards").performClick()
        rule.waitUntil(120_000) { cardCount() > 20_000 }
        val all = cardCount()
        shot("01-cards-browse")

        // MDSP alone shows MDSP cards only.
        rule.onNodeWithTag("cards_subject_chip").performClick()
        rule.waitUntilExactlyOneExists(hasTestTag("filing_chip_0_MDSP"), 10_000)
        rule.onNodeWithTag("filing_chip_0_MDSP").performClick()
        rule.waitUntil(20_000) { cardCount() in 1 until all }
        val mdsp = cardCount()
        assertTrue("MDSP should show cards, got $mdsp", mdsp in 5_000..9_000)

        // Subjects offered are only MDSP subjects; pick one and topics appear.
        rule.waitUntilExactlyOneExists(hasTestTag("filing_chip_1_Machine Design 1"), 10_000)
        assertTrue(rule.onAllNodesWithText("Thermodynamics 1", substring = true).fetchSemanticsNodes().isEmpty())
        rule.onNodeWithTag("filing_chip_1_Machine Design 1").performClick()
        rule.waitUntilAtLeastOneExists(hasText("TOPIC"), 10_000)
        rule.waitUntil(20_000) { cardCount() in 1 until mdsp }
        shot("02-filter-mdsp-md1")
        rule.onNodeWithTag("filing_done_button").performClick()

        // Sets pane holds the card sets and quick decks.
        rule.onNodeWithTag("cards_pane_sets").performClick()
        rule.waitUntilAtLeastOneExists(hasText("BOARD EXAM DECKS"), 10_000)
        rule.onNodeWithText("Browse by subject").assertExists()
        shot("03-cards-sets")

        // Review is about reading packs now, with no card sets on it.
        rule.onNodeWithTag("nav_review").performClick()
        rule.waitUntilAtLeastOneExists(hasText("READING PACKS"), 20_000)
        assertTrue(rule.onAllNodesWithText("BOARD EXAM DECKS").fetchSemanticsNodes().isEmpty())
        shot("04-review")
    }
}
