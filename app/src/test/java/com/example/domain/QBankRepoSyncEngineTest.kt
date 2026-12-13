package com.example.domain

import com.example.data.repository.AssetBankLoader
import com.example.data.repository.AssetDrillLoader
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.rules.TemporaryFolder
import java.io.File
import kotlin.random.Random

class QBankRepoSyncEngineTest {

    @get:Rule
    val tempFolder = TemporaryFolder()

    private val sampleOutline = """
        # Q-BANK TOPIC OUTLINE

        ## 2nd Year - 1st Semester

        ### Thermodynamics 1 (100)
        > Group: PIPE
        - **Properties** (50)

        ### Machine Design 1 (80)
        > Group: MDSP
        - **Shafts** (40)

        ### Calculus 1 (90)
        > Group: MESL
        - **Limits** (30)
    """.trimIndent()

    @Test
    fun detectLayout_recognizesNativeQBankAppAssetsAndUnknown() {
        val nativeEntries = listOf(
            ContentUpdateEngine.RemoteTreeEntry("TOPIC OUTLINE.md", "blob", "s1"),
            ContentUpdateEngine.RemoteTreeEntry("bank", "tree", "s2"),
            ContentUpdateEngine.RemoteTreeEntry("notes", "tree", "s3"),
            ContentUpdateEngine.RemoteTreeEntry("QBank App", "tree", "s4"),
        )
        assertEquals(QBankRepoSyncEngine.RepoLayout.NATIVE_QBANK, QBankRepoSyncEngine.detectLayout(nativeEntries))

        val appAssetsEntries = listOf(
            ContentUpdateEngine.RemoteTreeEntry("app", "tree", "a1"),
            ContentUpdateEngine.RemoteTreeEntry("gradle", "tree", "a2"),
        )
        assertEquals(QBankRepoSyncEngine.RepoLayout.APP_ASSETS, QBankRepoSyncEngine.detectLayout(appAssetsEntries))

        val unknownEntries = listOf(
            ContentUpdateEngine.RemoteTreeEntry("README.md", "blob", "u1"),
            ContentUpdateEngine.RemoteTreeEntry("docs", "tree", "u2"),
        )
        assertEquals(QBankRepoSyncEngine.RepoLayout.UNKNOWN, QBankRepoSyncEngine.detectLayout(unknownEntries))
    }

    @Test
    fun mapNativeQBankEntries_mapsContentRecursivelyAndSkipsUnsafeOrUnrelatedFiles() {
        val entries = listOf(
            ContentUpdateEngine.RemoteTreeEntry("TOPIC OUTLINE.md", "blob", "sha_outline"),
            ContentUpdateEngine.RemoteTreeEntry("bank/Thermodynamics 1.json", "blob", "sha_bank1"),
            ContentUpdateEngine.RemoteTreeEntry("bank/bank_index.json", "blob", "sha_idx_skip"),
            ContentUpdateEngine.RemoteTreeEntry("notes/Reorganized/Thermo/First Law.md", "blob", "sha_note1"),
            ContentUpdateEngine.RemoteTreeEntry("notes/.obsidian/workspace.md", "blob", "sha_hidden"),
            ContentUpdateEngine.RemoteTreeEntry("notes/PIPE/Thermo/Images/cycle.png", "blob", "sha_img"),
            ContentUpdateEngine.RemoteTreeEntry("QBank App/study/thermo/p1.drill.json", "blob", "sha_study"),
            ContentUpdateEngine.RemoteTreeEntry("QBank App/drillbank/brayton.json", "blob", "sha_dbank"),
            ContentUpdateEngine.RemoteTreeEntry("QBank App/web/js/views.js", "blob", "sha_web"),
            ContentUpdateEngine.RemoteTreeEntry("bank/../secret.json", "blob", "sha_traversal"),
            ContentUpdateEngine.RemoteTreeEntry("notes/Reorganized", "tree", "sha_dir"),
        )

        val mapped = QBankRepoSyncEngine.mapNativeQBankEntries(entries)
        val byLocal = mapped.associate { it.localRelPath to it.remotePath }

        assertEquals(
            mapOf(
                "topic_outline.md" to "TOPIC OUTLINE.md",
                "bank/Thermodynamics 1.json" to "bank/Thermodynamics 1.json",
                "notes/Reorganized/Thermo/First Law.md" to "notes/Reorganized/Thermo/First Law.md",
                "drills/_raw/study/thermo/p1.drill.json" to "QBank App/study/thermo/p1.drill.json",
                "drills/_raw/drillbank/brayton.json" to "QBank App/drillbank/brayton.json",
            ),
            byLocal,
        )
    }

    @Test
    fun figuresIndex_findsMovedDiagramsAndPrefersFolderHint() {
        val entries = listOf(
            ContentUpdateEngine.RemoteTreeEntry("notes/PIPE/Thermodynamics 1/Images/fig_cycle.PNG", "blob", "i1"),
            ContentUpdateEngine.RemoteTreeEntry("notes/MDSP/Machine Design 1/Diagrams/fig_cycle.png", "blob", "i2"),
            ContentUpdateEngine.RemoteTreeEntry("notes/.trash/fig_cycle.png", "blob", "i3"),
            ContentUpdateEngine.RemoteTreeEntry("notes/NewFolder/Heat Transfer/wall_diagram.webp", "blob", "i4"),
            ContentUpdateEngine.RemoteTreeEntry("bank/icon.png", "blob", "i5"),
        )

        val idx = QBankRepoSyncEngine.extractFiguresIndex(entries)
        val encoded = QBankRepoSyncEngine.encodeFiguresIndexJson(idx)

        val single = QBankRepoSyncEngine.lookupIndexedFigurePaths(encoded, "wall_diagram.webp")
        assertEquals(listOf("notes/NewFolder/Heat Transfer/wall_diagram.webp"), single)

        val hintedMdsp = QBankRepoSyncEngine.lookupIndexedFigurePaths(
            indexJson = encoded,
            fileName = "fig_cycle.png",
            folderHint = "MDSP/Machine Design 1",
        )
        assertEquals(
            listOf(
                "notes/MDSP/Machine Design 1/Diagrams/fig_cycle.png",
                "notes/PIPE/Thermodynamics 1/Images/fig_cycle.PNG",
            ),
            hintedMdsp,
        )
    }

    @Test
    fun rebuildBankIndexAndRegroup_rewritesPrettyJsonToSingleLineCardsAndRegroupsFromOutline() {
        val contentDir = tempFolder.newFolder("native_bank")
        File(contentDir, "topic_outline.md").writeText(sampleOutline, Charsets.UTF_8)
        val bankDir = File(contentDir, "bank").apply { mkdirs() }

        // Pretty-printed JSON (multi-line per card) with outdated sheet groups ("MESL", "MD")
        val prettyThermo = """
            [
              {
                "id": "MESL|Thermo|1",
                "group": "MESL",
                "sheet": "Thermo",
                "no": "1",
                "subjectArea": "Thermodynamics 1",
                "q": "State the First Law of Thermodynamics.",
                "choices": { "A": "dU = dQ - dW", "B": "F = ma" },
                "answer": "A",
                "answers": ["A"],
                "answerText": "dU = dQ - dW",
                "type": "Theory",
                "status": "confirmed"
              }
            ]
        """.trimIndent()
        File(bankDir, "Thermodynamics 1.json").writeText(prettyThermo, Charsets.UTF_8)

        val prettyMd = """
            [
              {
                "id": "MD|Shafts|1",
                "group": "MD",
                "sheet": "Shafts",
                "no": "1",
                "subjectArea": "Machine Design 1",
                "q": "Torsional shear stress formula?",
                "choices": { "A": "Tc/J", "B": "Mc/I" },
                "answer": "A",
                "answers": ["A"],
                "answerText": "Tc/J",
                "type": "Theory",
                "status": "confirmed"
              }
            ]
        """.trimIndent()
        File(bankDir, "Machine Design 1.json").writeText(prettyMd, Charsets.UTF_8)

        val (subjectCount, totalCards) = QBankRepoSyncEngine.rebuildBankIndexAndRegroup(
            contentDir = contentDir,
            forceRegroupAll = true,
        )
        assertEquals(2, subjectCount)
        assertEquals(2, totalCards)

        // Verify bank_index.json
        val indexFile = File(bankDir, "bank_index.json")
        assertTrue(indexFile.isFile)
        val subjects = LocalContentImport.parseBankIndexSubjects(indexFile.readText(Charsets.UTF_8))
        assertEquals("PIPE", subjects.first { it.subject == "Thermodynamics 1" }.group)
        assertEquals("MDSP", subjects.first { it.subject == "Machine Design 1" }.group)

        // Verify AssetBankLoader's one-card-per-line parser reads the rewritten file with updated group + preserved sourceGroup
        val thermoLines = File(bankDir, "Thermodynamics 1.json").readLines(Charsets.UTF_8)
        val rawObjs = thermoLines.mapNotNull { line ->
            val trimmed = line.trim().removeSuffix(",")
            if (trimmed.startsWith("{") && trimmed.endsWith("}")) {
                org.json.JSONObject(trimmed)
            } else {
                null
            }
        }
        assertEquals(1, rawObjs.size)
        assertEquals("MESL", rawObjs[0].optString("sourceGroup"))
        val parsedThermo = rawObjs.mapNotNull { AssetBankLoader.parseCardObject(it) }
        assertEquals(1, parsedThermo.size)
        assertEquals("PIPE", parsedThermo[0].group)
    }

    @Test
    fun rebuildNotesIndex_handlesReorganizedFoldersNeedsOrderAndCycles() {
        val contentDir = tempFolder.newFolder("native_notes")
        File(contentDir, "topic_outline.md").writeText(sampleOutline, Charsets.UTF_8)

        val courseDir = File(contentDir, "notes/Reorg/Thermodynamics 1").apply { mkdirs() }
        File(courseDir, "Course Overview.md").writeText(
            """
            ---
            type: overview
            subject: Thermodynamics 1
            ---
            # Overview
            """.trimIndent(),
            Charsets.UTF_8,
        )
        // Pack B depends on Pack A via `needs:` — even though "Alpha" vs "Zeta" names might differ
        File(courseDir, "Advanced Cycle.md").writeText(
            """
            ---
            type: reading-pack
            subject: Thermodynamics 1
            needs:
              - [[Zeta Basics|Basics]]
            ---
            # Advanced Cycle
            """.trimIndent(),
            Charsets.UTF_8,
        )
        File(courseDir, "Zeta Basics.md").writeText(
            """
            ---
            type: reading-pack
            subject: Thermodynamics 1
            ---
            # Zeta Basics
            """.trimIndent(),
            Charsets.UTF_8,
        )
        File(courseDir, "Week 1 Class Notes.md").writeText(
            """
            ---
            type: lecture
            subject: Thermodynamics 1
            ---
            # Lecture 1
            """.trimIndent(),
            Charsets.UTF_8,
        )

        val (count, courseGroups) = QBankRepoSyncEngine.rebuildNotesIndex(contentDir)
        assertEquals(3, count)
        assertEquals("PIPE", courseGroups["Thermodynamics 1"])

        val indexJson = File(contentDir, "notes/notes_index.json").readText(Charsets.UTF_8)
        val parsed = AssetBankLoader.parseNotesIndex(indexJson)
        assertEquals(3, parsed.size)

        // Obsidian Course Overview is excluded; Zeta Basics (prerequisite) comes before Advanced Cycle
        assertTrue(parsed.none { it.type == "overview" || it.title.contains("Course Overview", ignoreCase = true) })
        val zetaIdx = parsed.indexOfFirst { it.title == "Zeta Basics" }
        val advIdx = parsed.indexOfFirst { it.title == "Advanced Cycle" }
        assertTrue("Expected prerequisite Zeta Basics ($zetaIdx) before Advanced Cycle ($advIdx)", zetaIdx in 0 until advIdx)
        assertEquals("pack", parsed[zetaIdx].type)
        assertEquals("PIPE", parsed[zetaIdx].boardGroup)
        assertEquals("2nd Year - 1st Semester", parsed[zetaIdx].semester)
        assertEquals("lecture", parsed.first { it.title == "Week 1 Class Notes" }.type)

        // Cycle safety test for computeReadingOrder
        val cyclicOrder = QBankRepoSyncEngine.computeReadingOrder(
            titles = listOf("B", "A"),
            needsByTitle = mapOf("A" to listOf("B"), "B" to listOf("A")),
        )
        assertEquals(mapOf("A" to 1, "B" to 2), cyclicOrder)
    }

    @Test
    fun rebuildDrillPacks_normalizesStudyAndDrillbankIntoParseableDrillPacks() {
        val contentDir = tempFolder.newFolder("native_drills")
        File(contentDir, "topic_outline.md").writeText(sampleOutline, Charsets.UTF_8)

        val studyDir = File(contentDir, "drills/_raw/study/Thermodynamics 1").apply { mkdirs() }
        File(studyDir, "p1.drill.json").writeText(
            """
            {
              "id": "thermo-l1",
              "title": "Lesson 1 Warmup",
              "subject": "Thermodynamics 1",
              "lesson": "P1.1",
              "sections": [
                {
                  "title": "Formula Recall",
                  "items": [
                    { "id": "f1", "type": "recall", "ask": "Ideal gas law", "reveal": "PV = mRT" }
                  ]
                },
                {
                  "title": "Calculations",
                  "items": [
                    {
                      "id": "c1",
                      "title": "Find Pressure",
                      "vars": { "m": 2, "R": 0.287, "T": { "min": 300, "max": 400, "step": 50 }, "V": 0.5 },
                      "calc": { "P": "m * R * T / V" },
                      "ask": "Compute P (kPa)",
                      "ans": { "label": "P", "value": "P", "unit": "kPa", "dp": 2, "tol": 0.01 }
                    }
                  ]
                }
              ]
            }
            """.trimIndent(),
            Charsets.UTF_8,
        )

        val bankDir = File(contentDir, "drills/_raw/drillbank").apply { mkdirs() }
        File(bankDir, "shafts.json").writeText(
            """
            {
              "id": "shafts",
              "title": "Shaft Torsion Bank",
              "subject": "Machine Design 1",
              "order": 1,
              "solvingGuide": [
                {
                  "title": "Torsion Method",
                  "spot": "Torque and diameter are given.",
                  "steps": ["Convert power to torque", "Apply tau = 16T / (pi d^3)"]
                }
              ],
              "formulas": [
                { "id": "tau", "name": "Shear Stress", "tex": "\\tau = \\frac{16T}{\\pi d^3}" }
              ],
              "items": [
                {
                  "id": "hard1",
                  "tier": "difficult",
                  "title": "Hard Torsion",
                  "f": ["tau"],
                  "vars": { "T": 100, "J": 20, "c": 2 },
                  "calc": [["tau", "T * c / J"]],
                  "parts": [
                    { "ask": "Shear stress", "answers": [{ "label": "tau", "value": "tau", "unit": "MPa", "dp": 1 }] }
                  ]
                },
                {
                  "id": "easy1",
                  "tier": "easy",
                  "title": "Easy Torsion",
                  "f": ["tau"],
                  "vars": { "T": 50, "J": 10, "c": 1 },
                  "calc": [["tau", "T * c / J"]],
                  "parts": [
                    { "ask": "Shear stress", "answers": [{ "label": "tau", "value": "tau", "unit": "MPa", "dp": 1 }] }
                  ]
                }
              ]
            }
            """.trimIndent(),
            Charsets.UTF_8,
        )

        val packCount = QBankRepoSyncEngine.rebuildDrillPacks(contentDir)
        assertEquals(2, packCount)

        val outJson = File(contentDir, "drills/drill_packs.json").readText(Charsets.UTF_8)
        val parsedPacks = AssetDrillLoader.parsePacks(outJson)
        assertEquals(2, parsedPacks.size)

        val thermoPack = parsedPacks.first { it.id == "thermo-l1" }
        assertEquals("PIPE", thermoPack.boardGroup)
        assertEquals(DrillPackKind.LESSON, thermoPack.kind)
        assertEquals(1, thermoPack.formulas.size)
        val calcSpec = thermoPack.items.first { it.id == "c1" }
        val inst = DrillMathEngine.instantiate(calcSpec, Random(7))
        assertTrue(inst.parts.first().answers.first().expectedValue > 300.0)

        val shaftPack = parsedPacks.first { it.id == "bank-shafts" }
        assertEquals("MDSP", shaftPack.boardGroup)
        assertEquals(DrillPackKind.TOPIC, shaftPack.kind)
        assertTrue(shaftPack.guide.contains("## Torsion Method"))
        // Tier sorting: easy before difficult
        assertEquals("easy1", shaftPack.items[0].id)
        assertEquals("hard1", shaftPack.items[1].id)
        // Formula hint auto-populated from `f: ["tau"]`
        assertTrue(shaftPack.items[0].parts[0].hint.contains("Shear Stress"))
    }

    @Test
    fun uploadSafetyGuard_blocksWhenDisabledAndAllowsLiveQBankWhenEnabledWithToken() {
        assertTrue(QBankRepoSyncEngine.isProtectedMainRepo("qbank"))
        assertTrue(QBankRepoSyncEngine.isProtectedMainRepo("  QBank.git "))
        assertFalse(QBankRepoSyncEngine.isProtectedMainRepo("qbank-aistudio"))

        // Lock OFF -> blocked for any repo
        val lockOff = QBankRepoSyncEngine.validateUploadAllowed(
            uploadEnabled = false,
            owner = "wildampharos9000-create",
            repo = "qbank",
            token = "ghp_valid",
        )
        assertNotNull(lockOff)
        assertTrue(lockOff!!.contains("safety lock", ignoreCase = true))

        // Lock ON + live `qbank` + valid token -> allowed
        val liveAllowed = QBankRepoSyncEngine.validateUploadAllowed(
            uploadEnabled = true,
            owner = "wildampharos9000-create",
            repo = "qbank",
            token = "ghp_valid",
        )
        assertNull(liveAllowed)

        // Lock ON + missing token -> blocked
        val noToken = QBankRepoSyncEngine.validateUploadAllowed(
            uploadEnabled = true,
            owner = "wildampharos9000-create",
            repo = "qbank",
            token = "   ",
        )
        assertNotNull(noToken)

        // Lock ON + missing owner/repo -> blocked
        val noRepo = QBankRepoSyncEngine.validateUploadAllowed(
            uploadEnabled = true,
            owner = "",
            repo = "qbank",
            token = "ghp_valid",
        )
        assertNotNull(noRepo)

        // Lock ON + separate clone repo + token -> allowed
        val cloneAllowed = QBankRepoSyncEngine.validateUploadAllowed(
            uploadEnabled = true,
            owner = "wildampharos9000-create",
            repo = "qbank-aistudio",
            token = "ghp_valid",
        )
        assertNull(cloneAllowed)
    }

    @Test
    fun mapNativeQBankEntries_skipsArchiveExcalidrawDayNightDrillMdAndMapsTopicWebAndReviewers() {
        val entries = listOf(
            ContentUpdateEngine.RemoteTreeEntry("notes/_Archive/Old Pack.md", "blob", "s1"),
            ContentUpdateEngine.RemoteTreeEntry("notes/Excalidraw/Sketch.md", "blob", "s2"),
            ContentUpdateEngine.RemoteTreeEntry("notes/PIPE/Thermodynamics 1/Cycle Day 1.md", "blob", "s3"),
            ContentUpdateEngine.RemoteTreeEntry("notes/PIPE/Thermodynamics 1/Cycle Night 1.md", "blob", "s4"),
            ContentUpdateEngine.RemoteTreeEntry("notes/PIPE/Thermodynamics 1/First Law.md", "blob", "s5"),
            ContentUpdateEngine.RemoteTreeEntry("QBank App/study/_Archive/old.drill.json", "blob", "s6"),
            ContentUpdateEngine.RemoteTreeEntry("QBank App/study/Machine Design 1/Shafts - Drill.md", "blob", "s7"),
            ContentUpdateEngine.RemoteTreeEntry("QBank App/study/Machine Design 1/Shafts - Reviewer.md", "blob", "s8"),
            ContentUpdateEngine.RemoteTreeEntry("QBank App/study/Machine Design 1/shafts.drill.json", "blob", "s9"),
            ContentUpdateEngine.RemoteTreeEntry("QBank App/topic-web/order.json", "blob", "s10"),
            ContentUpdateEngine.RemoteTreeEntry("QBank App/topic-web/renames.json", "blob", "s11"),
        )

        val byLocal = QBankRepoSyncEngine.mapNativeQBankEntries(entries).associate { it.localRelPath to it.remotePath }

        assertEquals(
            mapOf(
                "notes/PIPE/Thermodynamics 1/First Law.md" to "notes/PIPE/Thermodynamics 1/First Law.md",
                "notes/Reviewers/Machine Design 1/Shafts - Reviewer.md" to "QBank App/study/Machine Design 1/Shafts - Reviewer.md",
                "drills/_raw/study/Machine Design 1/shafts.drill.json" to "QBank App/study/Machine Design 1/shafts.drill.json",
                "topic_web/order.json" to "QBank App/topic-web/order.json",
                "topic_web/renames.json" to "QBank App/topic-web/renames.json",
            ),
            byLocal,
        )
    }

    @Test
    fun figuresIndex_stemFallbackMatchesPngWhenPackLinksWebp() {
        val entries = listOf(
            ContentUpdateEngine.RemoteTreeEntry("notes/MDSP/Machine Design 1/Images/shaft_stress.png", "blob", "i1"),
            ContentUpdateEngine.RemoteTreeEntry("notes/_Archive/Images/shaft_stress.webp", "blob", "i2"),
        )
        val idx = QBankRepoSyncEngine.extractFiguresIndex(entries)
        val encoded = QBankRepoSyncEngine.encodeFiguresIndexJson(idx)

        // _Archive image must not be indexed
        assertFalse(encoded.contains("_Archive"))
        // Requesting .webp falls back cleanly to .png by stem!
        val resolved = QBankRepoSyncEngine.lookupIndexedFigurePaths(encoded, "shaft_stress.webp", "MDSP/Machine Design 1")
        assertEquals(listOf("notes/MDSP/Machine Design 1/Images/shaft_stress.png"), resolved)

        // FigureHelper alternate extension candidates also include .png for .webp links
        val altCandidates = FigureHelper.alternateExtensionRepoPaths("MDSP/Machine Design 1", "shaft_stress.webp")
        assertTrue(altCandidates.contains("notes/MDSP/Machine Design 1/Images/shaft_stress.png"))
    }

    @Test
    fun topicWebOrderAndRenames_ordersPacksAndMigratesLegacyPaths() {
        val contentDir = tempFolder.newFolder("topic_web_test")
        File(contentDir, "topic_outline.md").writeText(sampleOutline, Charsets.UTF_8)

        val twDir = File(contentDir, "topic_web").apply { mkdirs() }
        File(twDir, "order.json").writeText(
            """{"order": ["Second Topic", "First Topic"]}""",
            Charsets.UTF_8,
        )
        val renamesJson = """
            {
              "renames": [
                {"old": "M1B.1 Limits and Continuity", "new": "First Topic", "course": "Calculus 1", "date": "2026-12-06"}
              ]
            }
        """.trimIndent()
        File(twDir, "renames.json").writeText(renamesJson, Charsets.UTF_8)

        val courseDir = File(contentDir, "notes/MESL/Calculus 1").apply { mkdirs() }
        File(courseDir, "First Topic.md").writeText("---\ntype: reading-pack\nsubject: Calculus 1\nneeds:\n  - \"[[Second Topic]]\"\n---\n# First\n")
        File(courseDir, "Second Topic.md").writeText("---\ntype: reading-pack\nsubject: Calculus 1\nneeds: []\n---\n# Second\n")
        File(File(contentDir, "notes/MESL"), "MESL ROADMAP.md").writeText("# MESL Roadmap\n")
        val revDir = File(contentDir, "notes/Reviewers/Machine Design 1").apply { mkdirs() }
        File(revDir, "Shafts - Reviewer.md").writeText("---\ntype: reviewer\nsubject: Machine Design 1\n---\n# Reviewer\n")

        QBankRepoSyncEngine.rebuildNotesIndex(contentDir)
        val parsed = AssetBankLoader.parseNotesIndex(File(contentDir, "notes/notes_index.json").readText(Charsets.UTF_8))

        val calcPacks = parsed.filter { it.subject == "Calculus 1" && it.type == "pack" }
        assertEquals(listOf("Second Topic", "First Topic"), calcPacks.map { it.title })
        assertEquals(listOf(1, 2), calcPacks.map { it.topicWebOrder })
        assertEquals(listOf(0, 1), calcPacks.map { it.topicWebLevel })

        val roadmapNote = parsed.firstOrNull { it.title == "MESL ROADMAP" }
        assertNotNull(roadmapNote)
        assertEquals("roadmap", roadmapNote!!.type)
        assertFalse(LibraryGrouping.isLibraryNote(roadmapNote))

        val revNote = parsed.firstOrNull { it.type == "reviewer" }
        assertNotNull(revNote)
        assertEquals("Machine Design 1", revNote!!.subject)
        assertEquals("MDSP", revNote.boardGroup)

        // Rename migration maps legacy coded path to plain-title path
        val renames = QBankRepoSyncEngine.parseTopicWebRenamesJson(renamesJson)
        val migrated = QBankRepoSyncEngine.resolveRenamedNotePath(
            oldPath = "MESL/Calculus 1/M1B.1 Limits and Continuity.md",
            renames = renames,
            currentNotes = parsed,
        )
        assertNotNull(migrated)
        assertEquals("MESL/Calculus 1/First Topic.md", migrated!!.first)
        assertEquals("First Topic", migrated.second)
    }

    @Test
    fun syncAndIndex_skipsReferenceFoldersAndClassifiesGroupTopicWebAsRoadmap() {
        val entries = listOf(
            ContentUpdateEngine.RemoteTreeEntry(
                "notes/Power and Industrial Plant Engineering (PIPE)/Refrigeration Systems/Vapor Compression Refrigeration.md",
                "blob",
                "s1",
            ),
            ContentUpdateEngine.RemoteTreeEntry(
                "notes/Power and Industrial Plant Engineering (PIPE)/Refrigeration Systems/Reference/Sta Maria Book/Problem solving/Chapter 1/Carnot Cycle (TSTS).md",
                "blob",
                "s2",
            ),
            ContentUpdateEngine.RemoteTreeEntry(
                "notes/Power and Industrial Plant Engineering (PIPE)/PIPE Topic Web.md",
                "blob",
                "s3",
            ),
        )
        val mapped = QBankRepoSyncEngine.mapNativeQBankEntries(entries).map { it.localRelPath }
        assertTrue(mapped.any { it.endsWith("Vapor Compression Refrigeration.md") })
        assertTrue(mapped.any { it.endsWith("PIPE Topic Web.md") })
        assertFalse(mapped.any { it.contains("/Reference/") })

        val contentDir = tempFolder.newFolder("refrig_ref_test")
        File(contentDir, "topic_outline.md").writeText(sampleOutline, Charsets.UTF_8)
        val pipeDir = File(contentDir, "notes/Power and Industrial Plant Engineering (PIPE)").apply { mkdirs() }
        File(pipeDir, "PIPE Topic Web.md").writeText("---\ntype: index\ngenerated: topic_web\n---\n# PIPE Topic Web\n")
        val refgDir = File(pipeDir, "Refrigeration Systems").apply { mkdirs() }
        File(refgDir, "Vapor Compression Refrigeration.md").writeText(
            "---\ntype: reading-pack\nsubject: Refrigeration Systems\nboard-subject: PIPE\nneeds: []\n---\n# VCR\n",
        )
        val refBookDir = File(refgDir, "Reference/Sta Maria Book/Chapter 1").apply { mkdirs() }
        File(refBookDir, "Carnot Cycle (TSTS).md").writeText(
            "---\ntype: note\nsubject: Refrigeration Systems\n---\n![[Carnot]]\n",
        )

        QBankRepoSyncEngine.rebuildNotesIndex(contentDir)
        val parsed = AssetBankLoader.parseNotesIndex(File(contentDir, "notes/notes_index.json").readText(Charsets.UTF_8))
        assertFalse(parsed.any { it.title == "Carnot Cycle (TSTS)" })
        val pipeTopicWeb = parsed.firstOrNull { it.title == "PIPE Topic Web" }
        assertNotNull(pipeTopicWeb)
        assertEquals("roadmap", pipeTopicWeb!!.type)
        assertFalse(LibraryGrouping.isLibraryNote(pipeTopicWeb))
        val vcr = parsed.firstOrNull { it.title == "Vapor Compression Refrigeration" }
        assertNotNull(vcr)
        assertEquals("pack", vcr!!.type)
    }

    @Test
    fun mapNativeQBankEntries_andTopicWebJsonFallback_supportAdditionalTopicWebJsonFiles() {
        val entries = listOf(
            ContentUpdateEngine.RemoteTreeEntry("QBank App/topic-web/order.json", "blob", "s1"),
            ContentUpdateEngine.RemoteTreeEntry("QBank App/topic-web/planned.json", "blob", "s2"),
            ContentUpdateEngine.RemoteTreeEntry("QBank App/topic-web/topics.json", "blob", "s3"),
            ContentUpdateEngine.RemoteTreeEntry("QBank App/topic-web/nested/skip.json", "blob", "s4"),
        )
        val byLocal = QBankRepoSyncEngine.mapNativeQBankEntries(entries).associate { it.localRelPath to it.remotePath }
        assertEquals("QBank App/topic-web/order.json", byLocal["topic_web/order.json"])
        assertEquals("QBank App/topic-web/planned.json", byLocal["topic_web/planned.json"])
        assertEquals("QBank App/topic-web/topics.json", byLocal["topic_web/topics.json"])
        assertFalse(byLocal.containsKey("topic_web/nested/skip.json"))

        val wrappedJson = """
            {
              "topics": [
                {
                  "title": "Gas Turbine Cycles",
                  "course": "Power Plant Engineering",
                  "group": "PIPE",
                  "level": 9,
                  "needs": ["[[Brayton Cycle]]", "Air-Standard Cycles"],
                  "status": "planned"
                },
                {
                  "topic": "Nuclear Power Plants (optional)",
                  "subject": "Power Plant Engineering",
                  "boardGroup": "PIPE",
                  "level": 12,
                  "needs": [],
                  "pack": "optional"
                },
                {
                  "title": "Rankine Cycle",
                  "course": "Power Plant Engineering",
                  "group": "PIPE",
                  "level": 8,
                  "written": true
                }
              ]
            }
        """.trimIndent()

        val parsed = QBankRepoSyncEngine.parseTopicWebJsonFallback(wrappedJson)
        assertEquals(3, parsed.size)
        assertEquals("Gas Turbine Cycles", parsed[0].title)
        assertEquals("Power Plant Engineering", parsed[0].subject)
        assertEquals("PIPE", parsed[0].boardGroup)
        assertEquals(9, parsed[0].globalLevel)
        assertEquals(listOf("Brayton Cycle", "Air-Standard Cycles"), parsed[0].needs)
        assertEquals(LibraryGrouping.TopicWebPackStatus.PLANNED, parsed[0].status)

        assertEquals("Nuclear Power Plants", parsed[1].title)
        assertEquals(LibraryGrouping.TopicWebPackStatus.OPTIONAL, parsed[1].status)

        assertEquals("Rankine Cycle", parsed[2].title)
        assertEquals(LibraryGrouping.TopicWebPackStatus.WRITTEN, parsed[2].status)
    }
}


