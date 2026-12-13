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
    fun excludesVaultRootScratchAndCourseOverviewFiles() {
        val lib = LibraryGrouping.filterLibraryNotes(sampleNotes)
        assertFalse(lib.any { it.path == "Home.md" })
        assertFalse(lib.any { it.path == "Scratchpad.md" })
        assertFalse(lib.any { it.type == "overview" || it.title.contains("Course Overview", ignoreCase = true) })
        assertEquals(1, lib.size)
        assertEquals("M1A.1 Algebra and Equations", lib[0].title)
    }

    @Test
    fun groupBySubjectTopicWebBuildsSubjectGroupsWithoutYearOrOtherWrappers() {
        val packNotes = listOf(
            PrimerNoteMeta(
                path = "PIPE/Thermodynamics 1/P1.2 First Law.md",
                title = "P1.2 First Law",
                subject = "Thermodynamics 1",
                boardGroup = "PIPE",
                semester = "2nd Year - 1st Semester",
                type = "pack",
                folder = "PIPE/Thermodynamics 1",
                needs = listOf("P1.1 Properties"),
            ),
            PrimerNoteMeta(
                path = "PIPE/Thermodynamics 1/P1.1 Properties.md",
                title = "P1.1 Properties",
                subject = "Thermodynamics 1",
                boardGroup = "PIPE",
                semester = "2nd Year - 1st Semester",
                type = "pack",
                folder = "PIPE/Thermodynamics 1",
                needs = emptyList(),
            ),
            PrimerNoteMeta(
                path = "PIPE/Thermodynamics 1/P1.0 Course Overview.md",
                title = "P1.0 Course Overview",
                subject = "Thermodynamics 1",
                boardGroup = "PIPE",
                semester = "",
                type = "overview",
                folder = "PIPE/Thermodynamics 1",
            ),
        )
        val groups = LibraryGrouping.groupBySubjectTopicWeb(packNotes, Taxonomy.Outline())
        assertEquals(1, groups.size)
        assertEquals("Thermodynamics 1", groups[0].subject)
        assertEquals(2, groups[0].notes.size)
        assertFalse(groups[0].notes.any { it.type == "overview" })
        assertEquals(listOf("P1.1 Properties", "P1.2 First Law"), groups[0].notes.map { it.title })
        assertEquals(listOf("P1.1 Properties"), groups[0].notes[1].needs)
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
    fun bundledNotesIndexShipsEmptyForFreshStart() {
        val file = listOf("src/main/assets/notes/notes_index.json", "app/src/main/assets/notes/notes_index.json")
            .map(::File)
            .first { it.exists() }
        val notes = AssetBankLoader.parseNotesIndex(file.readText())
        assertTrue(notes.isEmpty())
        assertTrue(LibraryGrouping.groupByYear(notes).isEmpty())
    }

    @Test
    fun excludesLegacyAndGeneratedRoadmapFilesFromLibraryAndSubjects() {
        val notesWithRoadmaps = listOf(
            PrimerNoteMeta(
                path = "Power and Industrial Plant Engineering (PIPE)/PIPE ROADMAP.md",
                title = "PIPE ROADMAP",
                subject = "Power and Industrial Plant Engineering (PIPE)",
                boardGroup = "PIPE",
                semester = "",
                type = "note",
                folder = "Power and Industrial Plant Engineering (PIPE)",
            ),
            PrimerNoteMeta(
                path = "Mathematics, Engineering Economics and Basic Engineering Sciences (MESL)/MESL ROADMAP.md",
                title = "MESL ROADMAP",
                subject = "Mathematics, Engineering Economics and Basic Engineering Sciences (MESL)",
                boardGroup = "MESL",
                semester = "",
                type = "roadmap",
                folder = "Mathematics, Engineering Economics and Basic Engineering Sciences (MESL)",
            ),
            PrimerNoteMeta(
                path = "Topic Web Roadmap.md",
                title = "Topic Web Roadmap",
                subject = "",
                boardGroup = "",
                semester = "",
                type = "roadmap",
                folder = "",
            ),
            PrimerNoteMeta(
                path = "PIPE/Thermodynamics 1/Introduction, Systems, and Basic Concepts.md",
                title = "Introduction, Systems, and Basic Concepts",
                subject = "Thermodynamics 1",
                boardGroup = "PIPE",
                semester = "2nd Year - 1st Semester",
                type = "pack",
                folder = "PIPE/Thermodynamics 1",
            ),
        )

        val lib = LibraryGrouping.filterLibraryNotes(notesWithRoadmaps)
        assertEquals(1, lib.size)
        assertEquals("Introduction, Systems, and Basic Concepts", lib[0].title)

        val subjectGroups = LibraryGrouping.groupBySubjectTopicWeb(notesWithRoadmaps, Taxonomy.Outline())
        assertEquals(listOf("Thermodynamics 1"), subjectGroups.map { it.subject })

        // Raw markdown lookup prefers the updated Topic Web Roadmap over legacy group ROADMAP.md
        val rawRoadmap = LibraryGrouping.findRoadmapMarkdownNote(notesWithRoadmaps, StudyMode.PIPE)
        assertNotNull(rawRoadmap)
        assertEquals("Topic Web Roadmap", rawRoadmap?.title)
    }

    @Test
    fun buildTopicWebRoadmapComputesCrossGroupLevelsOrderAndReadiness() {
        val allNotes = listOf(
            // MESL chain: Algebra (L0) -> Differentiation (L1) -> Integration (L2)
            PrimerNoteMeta(
                path = "MESL/General Mathematics/Algebra.md",
                title = "Algebra",
                subject = "General Mathematics",
                boardGroup = "MESL",
                semester = "",
                type = "pack",
                folder = "MESL/General Mathematics",
                needs = emptyList(),
            ),
            PrimerNoteMeta(
                path = "MESL/Calculus 1/Differentiation.md",
                title = "Differentiation",
                subject = "Calculus 1",
                boardGroup = "MESL",
                semester = "",
                type = "pack",
                folder = "MESL/Calculus 1",
                needs = listOf("Algebra"),
            ),
            PrimerNoteMeta(
                path = "MESL/Calculus 2/Integration.md",
                title = "Integration",
                subject = "Calculus 2",
                boardGroup = "MESL",
                semester = "",
                type = "pack",
                folder = "MESL/Calculus 2",
                needs = listOf("Differentiation"),
            ),
            // PIPE chain: Intro (L0) -> Fluid Properties (L1) -> Fluid Statics (L3 because Integration is L2!)
            PrimerNoteMeta(
                path = "PIPE/Thermodynamics 1/Intro.md",
                title = "Intro",
                subject = "Thermodynamics 1",
                boardGroup = "PIPE",
                semester = "",
                type = "pack",
                folder = "PIPE/Thermodynamics 1",
                needs = emptyList(),
            ),
            PrimerNoteMeta(
                path = "PIPE/Fluid Mechanics/Fluid Properties.md",
                title = "Fluid Properties",
                subject = "Fluid Mechanics",
                boardGroup = "PIPE",
                semester = "",
                type = "pack",
                folder = "PIPE/Fluid Mechanics",
                needs = listOf("Intro"),
            ),
            PrimerNoteMeta(
                path = "PIPE/Fluid Mechanics/Fluid Statics.md",
                title = "Fluid Statics",
                subject = "Fluid Mechanics",
                boardGroup = "PIPE",
                semester = "",
                type = "pack",
                folder = "PIPE/Fluid Mechanics",
                needs = listOf("Fluid Properties", "Integration"),
            ),
        )

        val roadmap = LibraryGrouping.buildTopicWebRoadmap(
            allNotes = allNotes,
            mode = StudyMode.PIPE,
            packsDone = setOf("PIPE/Thermodynamics 1/Intro.md"),
            notePositions = emptyMap(),
        )

        assertEquals(StudyMode.PIPE, roadmap.mode)
        assertEquals(3, roadmap.totalPacks)
        assertEquals(1, roadmap.donePacks)
        assertEquals(listOf(0, 1, 3), roadmap.tiers.map { it.globalLevel })

        // Next recommended is Fluid Properties (L1, ready because Intro is done)
        assertEquals("Fluid Properties", roadmap.nextRecommended?.note?.title)
        assertTrue(roadmap.nextRecommended?.isReady == true)

        // Fluid Statics sits at L3 and flags Integration as a cross-group MESL prerequisite
        val staticsNode = roadmap.tiers.last().nodes.single()
        assertEquals("Fluid Statics", staticsNode.note.title)
        assertFalse(staticsNode.isReady) // Fluid Properties (same-group) is not done yet
        val crossPrereq = staticsNode.prerequisites.first { it.title == "Integration" }
        assertTrue(crossPrereq.isCrossGroup)
        assertEquals("MESL", crossPrereq.boardGroup)
        assertNotNull(crossPrereq.resolvedNote)
    }

    @Test
    fun excludesReferenceBookNotesAndGroupTopicWebFilesFromRefrigerationAndRoadmap() {
        val notes = listOf(
            PrimerNoteMeta(
                path = "Power and Industrial Plant Engineering (PIPE)/PIPE Topic Web.md",
                title = "PIPE Topic Web",
                subject = "Power and Industrial Plant Engineering (PIPE)",
                boardGroup = "PIPE",
                semester = "",
                type = "note",
                folder = "Power and Industrial Plant Engineering (PIPE)",
            ),
            PrimerNoteMeta(
                path = "Topic Web Roadmap.md",
                title = "Topic Web Roadmap",
                subject = "",
                boardGroup = "",
                semester = "",
                type = "roadmap",
                folder = "",
            ),
            PrimerNoteMeta(
                path = "Power and Industrial Plant Engineering (PIPE)/Refrigeration Systems/Vapor Compression Refrigeration.md",
                title = "Vapor Compression Refrigeration",
                subject = "Refrigeration Systems",
                boardGroup = "PIPE",
                semester = "3rd Year - 2nd Semester",
                type = "pack",
                folder = "Power and Industrial Plant Engineering (PIPE)/Refrigeration Systems",
                needs = emptyList(),
            ),
            PrimerNoteMeta(
                path = "Power and Industrial Plant Engineering (PIPE)/Refrigeration Systems/Multi-Stage, Cascade, and Absorption Refrigeration.md",
                title = "Multi-Stage, Cascade, and Absorption Refrigeration",
                subject = "Refrigeration Systems",
                boardGroup = "PIPE",
                semester = "3rd Year - 2nd Semester",
                type = "pack",
                folder = "Power and Industrial Plant Engineering (PIPE)/Refrigeration Systems",
                needs = listOf("Vapor Compression Refrigeration"),
            ),
            PrimerNoteMeta(
                path = "Power and Industrial Plant Engineering (PIPE)/Refrigeration Systems/Reference/Sta Maria Book/Problem solving/Chapter 1/Carnot Cycle (TSTS).md",
                title = "Carnot Cycle (TSTS)",
                subject = "Refrigeration Systems",
                boardGroup = "PIPE",
                semester = "3rd Year - 2nd Semester",
                type = "note",
                folder = "Power and Industrial Plant Engineering (PIPE)/Refrigeration Systems/Reference/Sta Maria Book/Problem solving/Chapter 1",
            ),
            PrimerNoteMeta(
                path = "Power and Industrial Plant Engineering (PIPE)/Refrigeration Systems/Reference/Stoecker Book/Stoecker Book.md",
                title = "Stoecker Book",
                subject = "Refrigeration Systems",
                boardGroup = "PIPE",
                semester = "",
                type = "note",
                folder = "Power and Industrial Plant Engineering (PIPE)/Refrigeration Systems/Reference/Stoecker Book",
            ),
        )

        val subjects = LibraryGrouping.groupBySubjectTopicWeb(notes, Taxonomy.Outline())
        assertEquals(listOf("Refrigeration Systems"), subjects.map { it.subject })
        assertEquals(
            listOf("Vapor Compression Refrigeration", "Multi-Stage, Cascade, and Absorption Refrigeration"),
            subjects[0].notes.map { it.title },
        )

        // Raw markdown lookup prefers per-group PIPE Topic Web over master Topic Web Roadmap
        val rawMd = LibraryGrouping.findRoadmapMarkdownNote(notes, StudyMode.PIPE)
        assertEquals("PIPE Topic Web", rawMd?.title)
    }

    @Test
    fun parseTopicWebRoadmapMarkdownParsesWrittenPlannedAndOptionalAndCommasInsideLinks() {
        val md = """
            ---
            type: index
            generated: topic_web
            ---
            # Topic Web Roadmap

            ## Level 1
            | Topic | Course | Group | Needs | Pack |
            |---|---|---|---|---|
            | [[Chemical Equations, Stoichiometry, Gases, and Solutions]] | Chemistry for Engineers | MESL | [[Matter, Atomic Structure, Periodicity, and Chemical Bonding]], [[Algebra and Equations]] | yes |

            ## Level 9
            | Topic | Course | Group | Needs | Pack |
            |---|---|---|---|---|
            | [[Vapor Compression Refrigeration]] | Refrigeration Systems | PIPE | [[Refrigeration and Heat Pump Cycles]] | yes |
            | Thermodynamic Bridge to Refrigeration | Refrigeration Systems | PIPE | [[Refrigeration and Heat Pump Cycles]] | planned |

            ## Level 11
            | Topic | Course | Group | Needs | Pack |
            |---|---|---|---|---|
            | Cryogenics and Air Separation (optional) | Refrigeration Systems | PIPE | [[Vapor Compression Refrigeration]] | optional |
        """.trimIndent()

        val entries = LibraryGrouping.parseTopicWebRoadmapMarkdown(md)
        assertEquals(4, entries.size)
        assertEquals(
            listOf("Matter, Atomic Structure, Periodicity, and Chemical Bonding", "Algebra and Equations"),
            entries[0].needs,
        )
        assertEquals(LibraryGrouping.TopicWebPackStatus.WRITTEN, entries[1].status)
        assertEquals(9, entries[1].globalLevel)
        assertEquals(LibraryGrouping.TopicWebPackStatus.PLANNED, entries[2].status)
        assertEquals(LibraryGrouping.TopicWebPackStatus.OPTIONAL, entries[3].status)
        assertEquals(11, entries[3].globalLevel)

        // Integrating parsed entries into buildTopicWebRoadmap surfaces planned/optional without inflating written totalPacks
        val writtenOnly = listOf(
            PrimerNoteMeta(
                path = "PIPE/Refrigeration Systems/Vapor Compression Refrigeration.md",
                title = "Vapor Compression Refrigeration",
                subject = "Refrigeration Systems",
                boardGroup = "PIPE",
                semester = "",
                type = "pack",
                folder = "PIPE/Refrigeration Systems",
            ),
        )
        val roadmap = LibraryGrouping.buildTopicWebRoadmap(
            allNotes = writtenOnly,
            mode = StudyMode.PIPE,
            packsDone = emptySet(),
            notePositions = emptyMap(),
            roadmapEntries = entries,
        )
        assertEquals(1, roadmap.totalPacks)
        assertEquals(1, roadmap.plannedCount)
        assertEquals(1, roadmap.optionalCount)
        assertEquals(listOf(9, 11), roadmap.tiers.map { it.globalLevel })
        assertEquals(1, roadmap.tiers.first { it.globalLevel == 9 }.nodes.size)
        assertEquals(1, roadmap.tiers.first { it.globalLevel == 9 }.plannedNodes.size)
        assertEquals("Cryogenics and Air Separation", roadmap.tiers.first { it.globalLevel == 11 }.plannedNodes.single().note.title)
        assertTrue(roadmap.hasAnyTopics)
    }

    @Test
    fun groupBySubjectTopicWebMergesPlannedAndOptionalTopicsAndSurfacesPlannedOnlyAndWikiOnlySubjects() {
        val outlineMd = """
            # Q-BANK TOPIC OUTLINE

            ## 3rd Year - 2nd Semester

            ### Refrigeration Systems (40)
            > Group: PIPE

            ### Industrial Plant Engineering (30)
            > Group: PIPE

            ### Power Plant Engineering (50)
            > Group: PIPE

            ### Calculus 1 (60)
            > Group: MESL
        """.trimIndent()
        val outline = Taxonomy.parseOutline(outlineMd)

        val writtenNotes = listOf(
            PrimerNoteMeta(
                path = "PIPE/Refrigeration Systems/Vapor Compression Refrigeration.md",
                title = "Vapor Compression Refrigeration",
                subject = "Refrigeration Systems",
                boardGroup = "PIPE",
                semester = "3rd Year - 2nd Semester",
                type = "pack",
                folder = "PIPE/Refrigeration Systems",
                topicWebLevel = 9,
                topicWebOrder = 10,
                needs = emptyList(),
            ),
        )

        val roadmapEntries = listOf(
            // Already written — must NOT duplicate
            LibraryGrouping.TopicWebRoadmapEntry(
                title = "Vapor Compression Refrigeration",
                subject = "Refrigeration Systems",
                boardGroup = "PIPE",
                globalLevel = 9,
                needs = emptyList(),
                status = LibraryGrouping.TopicWebPackStatus.WRITTEN,
            ),
            // Planned topic in the same subject at an earlier level
            LibraryGrouping.TopicWebRoadmapEntry(
                title = "Thermodynamic Bridge to Refrigeration",
                subject = "Refrigeration Systems",
                boardGroup = "PIPE",
                globalLevel = 8,
                needs = emptyList(),
                status = LibraryGrouping.TopicWebPackStatus.PLANNED,
            ),
            // Optional topic in the same subject at a later level
            LibraryGrouping.TopicWebRoadmapEntry(
                title = "Cryogenics and Air Separation",
                subject = "Refrigeration Systems",
                boardGroup = "PIPE",
                globalLevel = 11,
                needs = listOf("Vapor Compression Refrigeration"),
                status = LibraryGrouping.TopicWebPackStatus.OPTIONAL,
            ),
            // Planned-only subject with 0 written packs (missing boardGroup resolved via outline!)
            LibraryGrouping.TopicWebRoadmapEntry(
                title = "Compressed Air Systems",
                subject = "Industrial Plant Engineering",
                boardGroup = "",
                globalLevel = 10,
                needs = listOf("Piping Networks"),
                status = LibraryGrouping.TopicWebPackStatus.PLANNED,
            ),
            LibraryGrouping.TopicWebRoadmapEntry(
                title = "Piping Networks",
                subject = "Industrial Plant Engineering",
                boardGroup = "PIPE",
                globalLevel = 10,
                needs = emptyList(),
                status = LibraryGrouping.TopicWebPackStatus.PLANNED,
            ),
            // Different board group — must be excluded when mode = PIPE
            LibraryGrouping.TopicWebRoadmapEntry(
                title = "Improper Integrals",
                subject = "Calculus 1",
                boardGroup = "MESL",
                globalLevel = 2,
                needs = emptyList(),
                status = LibraryGrouping.TopicWebPackStatus.PLANNED,
            ),
        )

        val wikiBySubject = mapOf(
            "power plant engineering" to PrimerNoteMeta(
                path = "wiki/Power Plant Engineering.md",
                title = "Power Plant Engineering",
                subject = "Power Plant Engineering",
                boardGroup = "PIPE",
                semester = "3rd Year - 2nd Semester",
                type = "wiki",
                folder = "wiki",
            ),
        )

        val groups = LibraryGrouping.groupBySubjectTopicWeb(
            notes = writtenNotes,
            outline = outline,
            mode = StudyMode.PIPE,
            roadmapEntries = roadmapEntries,
            subjectWikiBySubject = wikiBySubject,
        )

        assertEquals(
            listOf("Refrigeration Systems", "Industrial Plant Engineering", "Power Plant Design with Renewable Energy"),
            groups.map { it.subject },
        )

        // Refrigeration Systems: 1 written pack (uninflated), 1 planned + 1 optional, ordered by globalLevel
        val refrig = groups[0]
        assertEquals(1, refrig.notes.size)
        assertEquals(1, refrig.writtenCount)
        assertEquals(1, refrig.plannedCount)
        assertEquals(1, refrig.optionalCount)
        assertEquals(2, refrig.unwrittenCount)
        assertEquals(
            listOf(
                "Thermodynamic Bridge to Refrigeration",
                "Vapor Compression Refrigeration",
                "Cryogenics and Air Separation",
            ),
            refrig.items.map { it.note.title },
        )
        assertEquals(
            listOf(false, true, false),
            refrig.items.map { it.isWritten },
        )

        // Industrial Plant Engineering: 0 written packs, 2 planned topics ordered by `needs:`
        val ipe = groups[1]
        assertEquals(0, ipe.writtenCount)
        assertEquals(2, ipe.plannedCount)
        assertEquals(listOf("Piping Networks", "Compressed Air Systems"), ipe.items.map { it.note.title })

        // Power Plant Engineering: surfaced as wiki-only subject with 0 packs and 0 planned
        val ppe = groups[2]
        assertEquals(0, ppe.writtenCount)
        assertEquals(0, ppe.unwrittenCount)
        assertTrue(ppe.items.isEmpty())

        // Roadmap with 0 written packs in MESL still reports hasAnyTopics = true due to planned entry
        val meslRoadmap = LibraryGrouping.buildTopicWebRoadmap(
            allNotes = emptyList(),
            mode = StudyMode.MESL,
            packsDone = emptySet(),
            notePositions = emptyMap(),
            roadmapEntries = roadmapEntries,
        )
        assertEquals(0, meslRoadmap.totalPacks)
        assertEquals(1, meslRoadmap.plannedCount)
        assertTrue(meslRoadmap.hasAnyTopics)
    }

    @Test
    fun parseTopicWebRoadmapMarkdownHandlesFormattedCellsAndCheckmarks() {
        val md = """
            ## Level 2
            | Topic | Course | Group | Needs | Pack |
            |---|---|---|---|---|
            | **[[Heat Conduction]]** | _Heat Transfer_ | PIPE | [[First Law]] | ✓ |
            | `Radiation Exchange` (optional) | Heat Transfer | PIPE | [[Heat Conduction]] | - |
            | Boiling and Condensation | Heat Transfer | PIPE | - | no |
        """.trimIndent()

        val entries = LibraryGrouping.parseTopicWebRoadmapMarkdown(md)
        assertEquals(3, entries.size)
        assertEquals("Heat Conduction", entries[0].title)
        assertEquals("Heat Transfer", entries[0].subject)
        assertEquals(LibraryGrouping.TopicWebPackStatus.WRITTEN, entries[0].status)

        assertEquals("Radiation Exchange", entries[1].title)
        assertEquals(LibraryGrouping.TopicWebPackStatus.OPTIONAL, entries[1].status)

        assertEquals("Boiling and Condensation", entries[2].title)
        assertEquals(LibraryGrouping.TopicWebPackStatus.PLANNED, entries[2].status)
    }
}


