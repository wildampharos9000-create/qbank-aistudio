package com.example.domain

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class WikiLinksTest {

    // Five real notes from app/src/main/assets/notes/notes_index.json
    private val realNotes = listOf(
        PrimerNoteMeta(
            path = "Mathematics, Engineering Economics and Basic Engineering Sciences (MESL)/Calculus 1/M1B.1 Limits and Continuity.md",
            title = "M1B.1 Limits and Continuity",
            subject = "Calculus 1",
            boardGroup = "MESL",
            semester = "1st Year - 1st Semester",
            type = "pack",
            folder = "Mathematics, Engineering Economics and Basic Engineering Sciences (MESL)/Calculus 1",
        ),
        PrimerNoteMeta(
            path = "Mathematics, Engineering Economics and Basic Engineering Sciences (MESL)/Calculus 1/M1B.2 Differentiation Fundamentals and Techniques.md",
            title = "M1B.2 Differentiation Fundamentals and Techniques",
            subject = "Calculus 1",
            boardGroup = "MESL",
            semester = "1st Year - 1st Semester",
            type = "pack",
            folder = "Mathematics, Engineering Economics and Basic Engineering Sciences (MESL)/Calculus 1",
        ),
        PrimerNoteMeta(
            path = "Machine Design, Materials and Shop Practice (MDSP)/Machine Design 1/D5A.7 Mechanical Springs.md",
            title = "D5A.7 Mechanical Springs",
            subject = "Machine Design 1",
            boardGroup = "MDSP",
            semester = "4th Year - 1st Semester",
            type = "pack",
            folder = "Machine Design, Materials and Shop Practice (MDSP)/Machine Design 1",
        ),
        PrimerNoteMeta(
            path = "Machine Design, Materials and Shop Practice (MDSP)/Machine Design 2/D6.1 Pressure Vessels.md",
            title = "D6.1 Pressure Vessels",
            subject = "Machine Design 2",
            boardGroup = "MDSP",
            semester = "4th Year - 2nd Semester",
            type = "pack",
            folder = "Machine Design, Materials and Shop Practice (MDSP)/Machine Design 2",
        ),
        PrimerNoteMeta(
            path = "ME BOARDS - Master Topic Index.md",
            title = "ME BOARDS - Master Topic Index",
            subject = "",
            boardGroup = "",
            semester = "",
            type = "index",
            folder = "",
        ),
    )

    @Test
    fun `resolves five real note titles including headings aliases and paths`() {
        val index = WikiLinks.NoteLinkIndex(realNotes)

        assertEquals(
            realNotes[0].path,
            index.resolve("M1B.1 Limits and Continuity")?.path,
        )
        assertEquals(
            realNotes[1].path,
            index.resolve("M1B.2 Differentiation Fundamentals and Techniques#Chain Rule|Chain rule")?.path,
        )
        assertEquals(
            realNotes[2].path,
            index.resolve("Machine Design 1/D5A.7 Mechanical Springs")?.path,
        )
        assertEquals(
            realNotes[3].path,
            index.resolve("D6.1 Pressure Vessels#Thin-Walled Cylinders")?.path,
        )
        assertEquals(
            realNotes[4].path,
            index.resolve("ME BOARDS - Master Topic Index")?.path,
        )
        assertNull(index.resolve("Nonexistent Note Title"))
    }

    @Test
    fun `parseTarget splits note name heading and drops display alias`() {
        val parsed = WikiLinks.parseTarget("D5A.7 Mechanical Springs#Wahl Factor|Wahl stress factor")
        assertEquals("D5A.7 Mechanical Springs", parsed.noteName)
        assertEquals("Wahl Factor", parsed.heading)

        val sameNoteHeading = WikiLinks.parseTarget("#Key Formulas")
        assertEquals("", sameNoteHeading.noteName)
        assertEquals("Key Formulas", sameNoteHeading.heading)
    }
}
