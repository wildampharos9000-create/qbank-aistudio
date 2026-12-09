package com.example.domain

import com.example.data.repository.AssetBankLoader
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test
import java.io.File

class LibraryGroupingTest {

    private val sampleNotes = listOf(
        PrimerNoteMeta(
            path = "Home.md",
            title = "Home",
            subject = "",
            boardGroup = "",
            semester = "",
            type = "index",
            folder = "",
        ),
        PrimerNoteMeta(
            path = "Scratchpad.md",
            title = "Scratchpad",
            subject = "",
            boardGroup = "",
            semester = "",
            type = "scratch",
            folder = "",
        ),
        PrimerNoteMeta(
            path = "MESL/General Mathematics/M1A.0 Course Overview.md",
            title = "M1A.0 Course Overview",
            subject = "General Mathematics",
            boardGroup = "MESL",
            semester = "",
            type = "overview",
            folder = "MESL/General Mathematics",
        ),
        PrimerNoteMeta(
            path = "MESL/General Mathematics/M1A.1 Algebra and Equations.md",
            title = "M1A.1 Algebra and Equations",
            subject = "General Mathematics",
            boardGroup = "MESL",
            semester = "1st Year - 1st Semester",
            type = "pack",
            folder = "MESL/General Mathematics",
        ),
        PrimerNoteMeta(
            path = "MESL/Calculus 2/M2A.0 Course Overview.md",
            title = "M2A.0 Course Overview",
            subject = "Calculus 2",
            boardGroup = "MESL",
            semester = "1st Year - 2nd Semester",
            type = "overview",
            folder = "MESL/Calculus 2",
        ),
        PrimerNoteMeta(
            path = "PIPE/Thermodynamics 1/P1.0 Course Overview.md",
            title = "P1.0 Course Overview",
            subject = "Thermodynamics 1",
            boardGroup = "PIPE",
            semester = "2nd Year - 1st Semester",
            type = "overview",
            folder = "PIPE/Thermodynamics 1",
        ),
        PrimerNoteMeta(
            path = "PIPE/Thermodynamics 2/P2A.0 Course Overview.md",
            title = "P2A.0 Course Overview",
            subject = "Thermodynamics 2",
            boardGroup = "PIPE",
            semester = "2nd Year - 2nd Semester",
            type = "overview",
            folder = "PIPE/Thermodynamics 2",
        ),
    )

    @Test
    fun excludesVaultRootAndScratchFiles() {
        val lib = LibraryGrouping.filterLibraryNotes(sampleNotes)
        assertFalse(lib.any { it.path == "Home.md" })
        assertFalse(lib.any { it.path == "Scratchpad.md" })
        assertEquals(5, lib.size)
    }

    @Test
    fun collapsesSemestersIntoSimpleYearGroupsAndDistributesCourseOverview() {
        val groups = LibraryGrouping.groupByYear(sampleNotes)
        assertEquals(listOf("1st Year", "2nd Year"), groups.map { it.yearLabel })

        val firstYear = groups[0]
        assertEquals(listOf("General Mathematics", "Calculus 2"), firstYear.courses.map { it.subject })

        val genMathNotes = firstYear.courses.first { it.subject == "General Mathematics" }.notes
        assertEquals(
            listOf("M1A.0 Course Overview", "M1A.1 Algebra and Equations"),
            genMathNotes.map { it.title },
        )

        val secondYear = groups[1]
        assertEquals(listOf("Thermodynamics 1", "Thermodynamics 2"), secondYear.courses.map { it.subject })
    }

    @Test
    fun filteredCourseOverviewWithBlankSemesterStillResolvesYearFromSiblings() {
        val onlyOverview = sampleNotes.filter { it.title == "M1A.0 Course Overview" }
        val groups = LibraryGrouping.groupByYear(allNotes = sampleNotes, filteredNotes = onlyOverview)
        assertEquals(listOf("1st Year"), groups.map { it.yearLabel })
        assertEquals(listOf("General Mathematics"), groups[0].courses.map { it.subject })
        assertEquals(listOf("M1A.0 Course Overview"), groups[0].courses[0].notes.map { it.title })
    }

    @Test
    fun extractYearLabelHandlesSemesterStrings() {
        assertEquals("1st Year", LibraryGrouping.extractYearLabel("1st Year - 1st Semester"))
        assertEquals("1st Year", LibraryGrouping.extractYearLabel("1st Year - 2nd Semester"))
        assertEquals("2nd Year", LibraryGrouping.extractYearLabel("2nd Year - 1st Semester"))
        assertEquals("3rd Year", LibraryGrouping.extractYearLabel("3rd Year - 2nd Semester"))
        assertEquals("4th Year", LibraryGrouping.extractYearLabel("4th Year - 2nd Semester"))
        assertEquals("", LibraryGrouping.extractYearLabel(""))
    }

    @Test
    fun stripFrontmatterHandlesUtf8Bom() {
        val md = "\uFEFF---\r\nsubject: General Mathematics\r\nsemester: 1st Year - 1st Semester\r\n---\r\n# General Mathematics\r\n"
        assertEquals("# General Mathematics\r\n", AssetBankLoader.stripFrontmatter(md))
    }

    @Test
    fun bundledNotesIndexGroupsCleanlyIntoFirstToFourthYear() {
        val file = listOf("src/main/assets/notes/notes_index.json", "app/src/main/assets/notes/notes_index.json")
            .map(::File)
            .first { it.exists() }
        val notes = AssetBankLoader.parseNotesIndex(file.readText())
        val groups = LibraryGrouping.groupByYear(notes)

        assertEquals(
            listOf("1st Year", "2nd Year", "3rd Year", "4th Year"),
            groups.map { it.yearLabel },
        )

        val allGroupedNotes = groups.flatMap { y -> y.courses.flatMap { it.notes } }
        assertFalse(allGroupedNotes.any { it.path == "Home.md" })
        assertFalse(allGroupedNotes.any { it.path == "How To Use This Vault.md" })
        assertFalse(allGroupedNotes.any { it.path == "ME BOARDS - Master Topic Index.md" })
        assertFalse(allGroupedNotes.any { it.path == "Scratchpad.md" })
        assertTrue(allGroupedNotes.all { it.folder.isNotBlank() && it.subject.isNotBlank() })

        val firstYearGenMath = groups.first { it.yearLabel == "1st Year" }
            .courses.firstOrNull { it.subject == "General Mathematics" }
        assertNotNull(firstYearGenMath)
        assertEquals("General Mathematics Overview", firstYearGenMath!!.notes.first().title)
        assertEquals(6, firstYearGenMath.notes.size)
    }
}
