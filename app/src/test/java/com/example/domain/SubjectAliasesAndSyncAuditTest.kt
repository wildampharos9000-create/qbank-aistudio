package com.example.domain

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.rules.TemporaryFolder
import java.io.File

class SubjectAliasesAndSyncAuditTest {

    @get:Rule
    val tempFolder = TemporaryFolder()

    private val sampleOutline = Taxonomy.parseOutline(
        """
        ## MESL (Mathematics, Engineering Economics, Basic Engineering Sciences and ME Laws)
        ### Differential Equations
        - First-Order ODEs
        ### Calculus 1
        - Limits

        ## PIPE (Power and Industrial Plant Engineering)
        ### Air-conditioning and Ventilation Systems
        - Psychrometrics
        ### Control Engineering
        - PID Control
        ### Power Plant Design with Renewable Energy
        - Steam Power Plants
        ### Renewable Energy and Energy Management
        - Nuclear Energy

        ## MDSP (Machine Design, Materials, and Shop Practice)
        ### Materials Science and Engineering for ME
        - Crystal Structures
        """.trimIndent(),
    )

    @Test
    fun canonicalizesAllFourConfirmedDuplicatePairsWithoutTouchingDistinctSubjects() {
        assertEquals(
            "Materials Science and Engineering for ME",
            SubjectAliases.canonicalSubject("Materials Science and Engineering", sampleOutline),
        )
        assertEquals(
            "Air-conditioning and Ventilation Systems",
            SubjectAliases.canonicalSubject("Air Conditioning and Ventilation", sampleOutline),
        )
        assertEquals(
            "Control Engineering",
            SubjectAliases.canonicalSubject("Instrumentation and Control", sampleOutline),
        )
        assertEquals(
            "Power Plant Design with Renewable Energy",
            SubjectAliases.canonicalSubject("Power Plant Engineering", sampleOutline),
        )
        // Distinct PIPE subject must NOT be collapsed into Power Plant Design
        assertEquals(
            "Renewable Energy and Energy Management",
            SubjectAliases.canonicalSubject("Renewable Energy and Energy Management", sampleOutline),
        )
    }

    @Test
    fun libraryGroupingMergesMaterialsScienceDuplicatesIntoSingleCardWithWikiReference() {
        val notes = listOf(
            PrimerNoteMeta(
                path = "MDSP/Materials Science and Engineering/Crystal Structures.md",
                title = "Crystal Structures",
                subject = "Materials Science and Engineering",
                boardGroup = "MDSP",
                semester = "",
                type = "pack",
                folder = "MDSP/Materials Science and Engineering",
            ),
            PrimerNoteMeta(
                path = "Wiki/Materials Science and Engineering for ME.md",
                title = "Materials Science and Engineering for ME",
                subject = "Materials Science and Engineering for ME",
                boardGroup = "MDSP",
                semester = "",
                type = "article",
                folder = "Wiki",
            ),
        )
        val roadmapEntries = listOf(
            LibraryGrouping.TopicWebRoadmapEntry(
                title = "Phase Diagrams",
                subject = "Materials Science and Engineering",
                boardGroup = "MDSP",
                globalLevel = 2,
                needs = listOf("Crystal Structures"),
                status = LibraryGrouping.TopicWebPackStatus.PLANNED,
            ),
        )

        val wikiMap = LibraryGrouping.subjectWikiArticles(notes)
        val groups = LibraryGrouping.groupBySubjectTopicWeb(
            notes = notes,
            outline = sampleOutline,
            mode = StudyMode.MDSP,
            roadmapEntries = roadmapEntries,
            subjectWikiBySubject = wikiMap,
        )

        assertEquals(1, groups.size)
        assertEquals("Materials Science and Engineering for ME", groups.first().subject)
        assertEquals(1, groups.first().writtenCount)
        assertEquals(1, groups.first().plannedCount)
        assertNotNull(SubjectAliases.resolveWikiArticle(groups.first().subject, wikiMap, sampleOutline))
    }

    @Test
    fun differentialEquationsGetsFallbackReferenceAndNumericalMethodsSurfacesUnderMesl() {
        val diffEqPack = PrimerNoteMeta(
            path = "MESL/Differential Equations/First-Order ODEs.md",
            title = "First-Order ODEs",
            subject = "Differential Equations",
            boardGroup = "MESL",
            semester = "",
            type = "pack",
            folder = "MESL/Differential Equations",
        )
        val numMethodsWiki = PrimerNoteMeta(
            path = "Wiki/Numerical Methods.md",
            title = "Numerical Methods",
            subject = "Numerical Methods",
            boardGroup = "",
            semester = "",
            type = "article",
            folder = "Wiki",
        )

        val wikiMap = LibraryGrouping.subjectWikiArticles(listOf(diffEqPack, numMethodsWiki))
        val meslGroups = LibraryGrouping.groupBySubjectTopicWeb(
            notes = listOf(diffEqPack, numMethodsWiki),
            outline = sampleOutline,
            mode = StudyMode.MESL,
            subjectWikiBySubject = wikiMap,
        )

        val subjects = meslGroups.map { it.subject }
        assertTrue("Differential Equations should appear in MESL", "Differential Equations" in subjects)
        assertTrue("Numerical Methods wiki should surface in MESL", "Numerical Methods" in subjects)

        val resolvedDiffEqWiki = SubjectAliases.resolveWikiArticle("Differential Equations", wikiMap, sampleOutline)
        assertEquals("Numerical Methods", resolvedDiffEqWiki?.title)
        assertTrue(SubjectAliases.isFallbackWikiArticle("Differential Equations", resolvedDiffEqWiki, sampleOutline))

        // If a direct Differential Equations.md article is later added, it must win over the fallback
        val directDiffEqWiki = PrimerNoteMeta(
            path = "Wiki/Differential Equations.md",
            title = "Differential Equations",
            subject = "Differential Equations",
            boardGroup = "MESL",
            semester = "",
            type = "article",
            folder = "Wiki",
        )
        val upgradedMap = LibraryGrouping.subjectWikiArticles(listOf(diffEqPack, numMethodsWiki, directDiffEqWiki))
        val exact = SubjectAliases.resolveWikiArticle("Differential Equations", upgradedMap, sampleOutline)
        assertEquals("Differential Equations", exact?.title)
        assertFalse(SubjectAliases.isFallbackWikiArticle("Differential Equations", exact, sampleOutline))
    }

    @Test
    fun studyLoopMatchesAliasedSubjectNotesAndCards() {
        assertTrue(StudyLoopResolver.subjectsMatch("Instrumentation and Control", "Control Engineering"))
        assertTrue(StudyLoopResolver.subjectsMatch("Power Plant Engineering", "Power Plant Design with Renewable Energy"))
        assertFalse(StudyLoopResolver.subjectsMatch("Power Plant Engineering", "Renewable Energy and Energy Management"))
        assertEquals("control-engineering", SubjectAliases.wikiMapSlug("Instrumentation and Control"))
    }

    @Test
    fun ensureLocalNativeIndexesUpToDateRebuildsLegacyIndexesAndBumpsSchemaVersion() {
        val dir = tempFolder.newFolder("content")
        File(dir, "topic_outline.md").writeText(
            """
            ## MDSP (Machine Design, Materials, and Shop Practice)
            ### Materials Science and Engineering for ME
            ## MESL (Mathematics, Engineering Economics, Basic Engineering Sciences and ME Laws)
            ### Differential Equations
            """.trimIndent(),
        )
        val packFile = File(dir, "notes/MDSP/Materials Science and Engineering/Crystal Structures.md")
        packFile.parentFile?.mkdirs()
        packFile.writeText(
            """
            ---
            type: reading-pack
            subject: Materials Science and Engineering
            board-subject: MDSP
            ---
            # Crystal Structures
            """.trimIndent(),
        )
        val numWiki = File(dir, "notes/Wiki/Numerical Methods.md")
        numWiki.parentFile?.mkdirs()
        numWiki.writeText("# Numerical Methods\n")

        // Before schema refresh: schema version is 0
        assertEquals(0, QBankRepoSyncEngine.readIndexSchemaVersion(dir))
        assertTrue(QBankRepoSyncEngine.ensureLocalNativeIndexesUpToDate(dir))
        assertEquals(QBankRepoSyncEngine.INDEX_SCHEMA_VERSION, QBankRepoSyncEngine.readIndexSchemaVersion(dir))
        // Second call is a fast no-op
        assertFalse(QBankRepoSyncEngine.ensureLocalNativeIndexesUpToDate(dir))

        val parsed = com.example.data.repository.AssetBankLoader.parseNotesIndex(
            File(dir, "notes/notes_index.json").readText(),
        )
        assertTrue(parsed.any { it.subject == "Materials Science and Engineering for ME" && it.boardGroup == "MDSP" })
        assertTrue(parsed.any { it.title == "Numerical Methods" && it.boardGroup == "MESL" })
    }
}
