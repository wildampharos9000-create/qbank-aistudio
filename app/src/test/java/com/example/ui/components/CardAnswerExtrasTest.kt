package com.example.ui.components

import com.example.domain.OptionShuffler
import com.example.domain.QuestionCard
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class CardAnswerExtrasTest {

    private fun sampleCard(
        id: String = "TEST|1",
        q: String = "What is the unit of heat?",
        choices: Map<String, String> = mapOf(
            "A" to "Joule",
            "B" to "Watt",
            "C" to "Pascal",
            "D" to "Newton",
        ),
        answer: String = "A",
        answers: List<String> = listOf("A"),
        answerText: String = "Joule",
        type: String = "Theory",
        flag: String = "",
        myNotes: String = "",
        correction: String = "",
        basis: String = "",
    ) = QuestionCard(
        id = id,
        group = "PIPE",
        sheet = "Test",
        no = "1",
        subjectArea = "Thermodynamics 1",
        q = q,
        choices = choices,
        answer = answer,
        answers = answers,
        answerText = answerText,
        type = type,
        flag = flag,
        myNotes = myNotes,
        correction = correction,
        source = "",
        topic = "",
        subtopic = "",
        subsubtopic = "",
        status = "confirmed",
        basis = basis,
    )

    @Test
    fun lookupUrlEncodesQuestionAndAnswerText() {
        val card = sampleCard(
            q = "Cp - Cv = R holds for?",
            answerText = "Ideal gas & 100%",
        )
        assertEquals(
            "https://www.google.com/search?q=Cp%20-%20Cv%20%3D%20R%20holds%20for%3F%20Ideal%20gas%20%26%20100%25",
            lookupUrl(card),
        )
    }

    @Test
    fun lookupUrlFallsBackToChoiceTextWhenAnswerTextBlank() {
        val card = sampleCard(
            q = "Unit of power",
            choices = mapOf("A" to "Joule", "B" to "Watt"),
            answer = "B",
            answers = listOf("B"),
            answerText = "",
        )
        assertEquals(
            "https://www.google.com/search?q=Unit%20of%20power%20Watt",
            lookupUrl(card),
        )
    }

    @Test
    fun lookupUrlUsesQuestionOnlyWhenNoAnswerRecorded() {
        val card = sampleCard(
            q = "Define entropy",
            choices = emptyMap(),
            answer = "",
            answers = emptyList(),
            answerText = "",
        )
        assertEquals(
            "https://www.google.com/search?q=Define%20entropy",
            lookupUrl(card),
        )
    }

    @Test
    fun printedHintShownOnlyWhenShuffledKeyMovedAndNotesCiteLetter() {
        // Find a shuffleSeed that moves source letter "A" to a different display letter.
        val base = sampleCard(
            id = "PIPE|PIPE Bank|106",
            flag = "FACT-CHECKED: key A kept",
        )
        val movingSeed = (1..20).first { seed ->
            OptionShuffler.displayLetter(base, "A", true, seed) != "A"
        }
        val shownLetter = OptionShuffler.displayLetter(base, "A", true, movingSeed)

        val hint = printedHintText(base, shuffleOptions = true, shuffleSeed = movingSeed)
        assertEquals(
            "The notes use the letters as printed: $shownLetter here is A in print.",
            hint,
        )

        // Disabled shuffle -> no hint needed.
        assertNull(printedHintText(base, shuffleOptions = false, shuffleSeed = movingSeed))

        // Notes without letter references -> no hint needed.
        val plainNotesCard = base.copy(flag = "FACT-CHECKED: verified by formula", myNotes = "", correction = "", basis = "")
        assertNull(printedHintText(plainNotesCard, shuffleOptions = true, shuffleSeed = movingSeed))

        // Arrow notation ("B -> A") triggers the hint too.
        val arrowCard = plainNotesCard.copy(basis = "[checked; B -> A]")
        assertNotNull(printedHintText(arrowCard, shuffleOptions = true, shuffleSeed = movingSeed))

        // Problem card with choices hidden -> no hint.
        val problemCard = base.copy(type = "Problem solving")
        assertNull(printedHintText(problemCard, shuffleOptions = true, shuffleSeed = movingSeed))
    }

    @Test
    fun formatRevealedAnswerLineUsesDisplayLetter() {
        val card = sampleCard(id = "PIPE|TEST|42", answer = "A", answers = listOf("A"), answerText = "Joule")
        val movingSeed = (1..20).first { seed ->
            OptionShuffler.displayLetter(card, "A", true, seed) != "A"
        }
        val shownLetter = OptionShuffler.displayLetter(card, "A", true, movingSeed)
        val line = formatRevealedAnswerLine(card, shuffleOptions = true, shuffleSeed = movingSeed, choicesShown = true)
        assertTrue(line.startsWith("Answer: $shownLetter — Joule"))
    }
}
