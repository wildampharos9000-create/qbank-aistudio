package com.example.domain

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Test

class ReadMoreTest {

    private fun note(
        path: String,
        title: String,
        subject: String,
        type: String = "pack",
    ) = PrimerNoteMeta(
        path = path,
        title = title,
        subject = subject,
        boardGroup = "PIPE",
        semester = "",
        type = type,
        folder = "",
    )

    @Test
    fun `lesson matching pack title opens that reading pack`() {
        val notes = listOf(
            note("pipe/shaft.md", "D5A.3 Shaft Design", "Machine Design 1", type = "pack"),
            note("pipe/springs.md", "D5A.7 Mechanical Springs", "Machine Design 1", type = "pack"),
        )
        val q = ReadMore.Query(
            itemTitle = "Torsional shear stress in solid shaft",
            packSubject = "Machine Design 1",
            packLesson = "D5A.3 Shaft Design",
            packTitle = "Shaft Design",
        )
        val found = ReadMore.findNote(q, notes)
        assertNotNull(found)
        assertEquals("pipe/shaft.md", found!!.first.path)
    }

    @Test
    fun `pack from another subject loses to match from same subject`() {
        val notes = listOf(
            note("other/rankine.md", "Steam Rankine Cycle Power", "Power Plant Design", type = "pack"),
            note("same/rankine.md", "Steam Rankine Cycle", "Thermodynamics 2", type = "pack"),
        )
        val q = ReadMore.Query(
            itemTitle = "Steam Rankine Cycle",
            packSubject = "Thermodynamics 2",
            packTitle = "Steam Rankine Cycle",
        )
        val found = ReadMore.findNote(q, notes)
        assertNotNull(found)
        assertEquals("same/rankine.md", found!!.first.path)
    }

    @Test
    fun `item with no meaningful words in common returns null`() {
        val notes = listOf(
            note("mdsp/gears.md", "D6.12 Spur Gears", "Machine Design 2", type = "pack"),
            note("pipe/boilers.md", "Steam Boilers and Furnaces", "Power Plant Design", type = "reviewer"),
        )
        val q = ReadMore.Query(
            itemTitle = "Psychrometric Wet Bulb Enthalpy",
            packSubject = "Air-conditioning and Ventilation Systems",
            packTitle = "Psychrometrics",
        )
        assertNull(ReadMore.findNote(q, notes))
    }

    @Test
    fun `heading pick chooses Rankine cycle efficiency for Rankine efficiency`() {
        val markdown = """
            # Steam Power Cycles
            ## Carnot vapor cycle
            Some intro text.
            ## Rankine cycle efficiency
            Efficiency is net work divided by heat added.
            ### Boiler feedwater pumps
            Pump work details.
        """.trimIndent()
        val headings = ReadMore.parseHeadings(markdown)
        val picked = ReadMore.pickHeading("Rankine efficiency", headings)
        assertEquals("Rankine cycle efficiency", picked)
    }

    @Test
    fun `explicit wikilink resolves note and heading directly`() {
        val notes = listOf(
            note("pipe/rankine.md", "P2.1 Vapor Power Cycles", "Thermodynamics 2", type = "pack"),
        )
        val q = ReadMore.Query(
            wikilink = "[[P2.1 Vapor Power Cycles#Rankine cycle efficiency]]",
            packSubject = "Thermodynamics 2",
        )
        val target = ReadMore.resolve(q, notes) { emptyList() }
        assertNotNull(target)
        assertEquals("pipe/rankine.md", target!!.note.path)
        assertEquals("Rankine cycle efficiency", target.heading)
    }
}
