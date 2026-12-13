package com.example.domain

import com.example.data.local.AttemptLogEntity
import com.example.data.local.BookmarkEntity
import com.example.data.local.DrillProgressEntity
import com.example.data.local.SavedSetEntity
import com.example.data.local.SrsEntity
import com.example.data.local.UserNoteEntity
import com.example.data.repository.QBankRepository
import org.json.JSONObject
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class DailyDriverSyncAndEditorParityTest {

    private fun sampleCard(
        id: String = "PIPE-101",
        type: String = "",
        status: String = "unchecked",
        basis: String = "",
        correction: String = "",
        flag: String = "",
        source: String = "PSME Board 2022",
    ) = QuestionCard(
        id = id,
        group = "PIPE",
        sheet = "Thermodynamics 1",
        no = "101",
        subjectArea = "Thermodynamics 1",
        q = "Compute the Rankine cycle efficiency.",
        choices = mapOf("A" to "35%", "B" to "40%"),
        answer = "A",
        answers = listOf("A"),
        answerText = "35%",
        type = type,
        flag = flag,
        myNotes = "",
        correction = correction,
        source = source,
        topic = "Vapor Power Cycles",
        subtopic = "Rankine",
        subsubtopic = "",
        status = status,
        basis = basis,
        edited = false,
    )

    @Test
    fun cardTypeOptionStoredValuesMatchMasterWorkbookAndRecognizeLegacyShortStrings() {
        assertEquals("Theory", FiledUnder.CardTypeOption.MCQ.storedValue)
        assertEquals("Problem solving", FiledUnder.CardTypeOption.PROBLEM.storedValue)
        assertEquals("Direct answer", FiledUnder.CardTypeOption.IDENTIFICATION.storedValue)

        // Canonical strings
        assertEquals(FiledUnder.CardTypeOption.MCQ, FiledUnder.CardTypeOption.fromRawType("Theory"))
        assertEquals(FiledUnder.CardTypeOption.PROBLEM, FiledUnder.CardTypeOption.fromRawType("Problem solving"))
        assertEquals(FiledUnder.CardTypeOption.IDENTIFICATION, FiledUnder.CardTypeOption.fromRawType("Direct answer"))

        // Legacy short strings
        assertEquals(FiledUnder.CardTypeOption.PROBLEM, FiledUnder.CardTypeOption.fromRawType("Problem"))
        assertEquals(FiledUnder.CardTypeOption.IDENTIFICATION, FiledUnder.CardTypeOption.fromRawType("Direct"))

        // Blank ("Not set") remains null
        assertNull(FiledUnder.CardTypeOption.fromRawType(""))
        assertNull(FiledUnder.CardTypeOption.fromRawType("   "))
    }

    @Test
    fun cardEditMergeHandlesFiveWorkbookFieldsStrictStatusAndPreservesBlankType() {
        val base = sampleCard(type = "", status = "confirmed")

        // Editing only myNotes with untouched blank type and equivalent CONFIRMED status must not churn type or status
        val notesOnly = QBankRepository.buildMergedEditEntity(
            baseCard = base,
            updatedFields = mapOf(
                "type" to "",
                "status" to "CONFIRMED",
                "myNotes" to "Check steam table interpolation",
            ),
            existing = null,
            nowMs = 1_760_000_000_000L,
        )
        assertNotNull(notesOnly)
        val notesFields = JSONObject(notesOnly!!.fieldsJson)
        assertEquals("Check steam table interpolation", notesFields.getString("myNotes"))
        assertFalse("Untouched blank type must not be written", notesFields.has("type"))
        assertFalse("Case-only equivalent status must not be written", notesFields.has("status"))

        // Editing all 5 workbook fields + type stores canonical values
        val merged = QBankRepository.buildMergedEditEntity(
            baseCard = sampleCard(type = "", status = "unchecked"),
            updatedFields = mapOf(
                "type" to FiledUnder.CardTypeOption.PROBLEM.storedValue,
                "status" to "confirmed", // lowercase input must still normalize strictly to CONFIRMED
                "basis" to "Cengel Thermodynamics 9th ed., Ch. 10",
                "correction" to "Answer should be 38.4% using superheated steam tables",
                "flag" to "Source rounded enthalpy early",
                "source" to "ME Board Oct 2023",
            ),
            existing = null,
            nowMs = 1_760_000_100_000L,
        )
        assertNotNull(merged)
        val fieldsObj = JSONObject(merged!!.fieldsJson)
        val origObj = JSONObject(merged.originalJson)
        assertEquals("Problem solving", fieldsObj.getString("type"))
        assertEquals("CONFIRMED", fieldsObj.getString("status"))
        assertEquals("unchecked", origObj.getString("status"))
        assertEquals("Cengel Thermodynamics 9th ed., Ch. 10", fieldsObj.getString("basis"))
        assertEquals("Answer should be 38.4% using superheated steam tables", fieldsObj.getString("correction"))
        assertEquals("Source rounded enthalpy early", fieldsObj.getString("flag"))
        assertEquals("ME Board Oct 2023", fieldsObj.getString("source"))

        // Invalid status string normalizes strictly to UNKNOWN
        val invalidStatus = QBankRepository.buildMergedEditEntity(
            baseCard = sampleCard(status = "confirmed"),
            updatedFields = mapOf("status" to "maybe"),
            existing = null,
        )
        assertEquals("UNKNOWN", JSONObject(invalidStatus!!.fieldsJson).getString("status"))

        // Overlay updates all 5 fields cleanly and uppercase CONFIRMED works across isConfirmed/statusLabel/ReviewSetEngine/BankDrillItem
        val overlaid = QBankRepository.applyEditOverlay(
            sampleCard(type = "", status = "unchecked"),
            CardEditOverride(
                cardId = merged.cardId,
                fieldsJson = merged.fieldsJson,
                originalJson = merged.originalJson,
                updatedAt = merged.updatedAt,
            ),
        )
        assertEquals("Problem solving", overlaid.type)
        assertEquals("CONFIRMED", overlaid.status)
        assertEquals("Fact verified", overlaid.statusLabel)
        assertTrue(overlaid.isConfirmed)
        assertEquals("Cengel Thermodynamics 9th ed., Ch. 10", overlaid.basis)
        assertEquals("Answer should be 38.4% using superheated steam tables", overlaid.correction)
        assertEquals("Source rounded enthalpy early", overlaid.flag)
        assertEquals("ME Board Oct 2023", overlaid.source)
        assertTrue(BankDrillItem.isUsable(overlaid))

        val verifiedOnlySet = SavedReviewSet(
            id = "s1",
            name = "Verified only",
            includeMcq = true,
            includeOpen = true,
            includeVerified = true,
            includeSourceOnly = false,
            includeWarned = false,
        )
        assertEquals(
            listOf(overlaid.id),
            ReviewSetEngine.matchingCards(
                set = verifiedOnlySet,
                allCards = listOf(overlaid),
                cardsById = mapOf(overlaid.id to overlaid),
                topicTree = emptyList(),
                srsMap = emptyMap(),
                attemptMap = emptyMap(),
                bookmarks = emptySet(),
            ).map { it.id },
        )
    }

    @Test
    fun studyStateExportsAndNonDestructivelyMergesAllPersonalProgressWithBackwardsCompat() {
        val srs = listOf(
            SrsEntity(cardId = "M-1", reps = 4, ivl = 12, last = 2_000L, suspended = true, flagColor = 3),
        )
        val notes = listOf(UserNoteEntity(cardId = "M-1", noteText = "Watch units"))
        val bookmarks = listOf(BookmarkEntity(cardId = "M-1"))
        val attempts = listOf(
            AttemptLogEntity(id = 1, cardId = "M-1", correct = true, mode = "mcq", timestamp = 1_500L),
            AttemptLogEntity(id = 2, cardId = "M-2", correct = false, mode = "problem", timestamp = 2_500L),
        )
        val reviewSets = listOf(
            SavedSetEntity(
                id = "set-1",
                name = "Thermo Verified",
                boardGroup = "PIPE",
                subjectArea = "Thermodynamics 1",
                topic = null,
                includeMcq = true,
                includeOpen = true,
                includeVerified = true,
                includeSourceOnly = false,
                includeWarned = false,
                bookmarksOnly = false,
                createdAt = 1_000L,
                lastUsedAt = 5_000L,
                cardIdsJson = """["M-1","M-2"]""",
                taxSelJson = """["PIPE|Thermodynamics 1"]""",
                mistakesOnly = false,
                maxNew = 15,
                maxRev = 80,
                runQueueJson = """["M-1","M-2"]""",
                runIndex = 1,
                runResultsJson = """{"M-1":true}""",
            ),
        )
        val drillProgress = listOf(
            DrillProgressEntity(drillId = "d-thermo", itemId = "q1", ok = true, tries = 2, updatedAt = 4_000L),
            DrillProgressEntity(drillId = "d-thermo", itemId = "q2", ok = false, tries = 1, updatedAt = 4_100L),
        )
        val packsDone = setOf("PIPE/Thermodynamics 1/First Law.md", "MESL/Calculus 1/Limits.md")
        val notesPos = mapOf(
            "PIPE/Thermodynamics 1/First Law.md" to 0.85f,
            "MESL/Calculus 1/Limits.md" to 0.40f,
        )

        val json = SyncMergeEngine.buildStudyStateJson(
            srs = srs,
            notes = notes,
            bookmarks = bookmarks,
            attempts = attempts,
            reviewSets = reviewSets,
            drillProgress = drillProgress,
            packsDone = packsDone,
            notesPos = notesPos,
            nowMs = 1_760_000_000_000L,
        )
        assertEquals(SyncMergeEngine.FORMAT_STUDY_STATE, SyncMergeEngine.detectFormat(json))
        val root = JSONObject(json)
        assertEquals(2, root.getJSONArray("attempts").length())
        assertEquals(1, root.getJSONArray("reviewSets").length())
        assertTrue(root.getJSONObject("drillProgress").getJSONObject("d-thermo").has("q1"))
        assertEquals(2, root.getJSONArray("packsDone").length())
        assertEquals(0.85, root.getJSONObject("notesPos").getDouble("PIPE/Thermodynamics 1/First Law.md"), 0.001)
        assertFalse("Study state must exclude masterbank edits", root.has("edits"))
        assertFalse("Study state must exclude masterbank tagChanges", root.has("tagChanges"))

        // Non-destructive merge onto existing local state
        val localAttempts = listOf(
            AttemptLogEntity(id = 10, cardId = "M-1", correct = true, mode = "mcq", timestamp = 1_500L), // duplicate
        )
        val localSets = mapOf(
            "set-1" to reviewSets.first().copy(lastUsedAt = 3_000L, runIndex = 0), // older -> should update
            "set-local-only" to reviewSets.first().copy(id = "set-local-only", name = "Local Only"),
        )
        val localDrills = mapOf(
            ("d-thermo" to "q1") to DrillProgressEntity("d-thermo", "q1", ok = false, tries = 3, updatedAt = 3_000L),
            ("d-thermo" to "q2") to DrillProgressEntity("d-thermo", "q2", ok = true, tries = 4, updatedAt = 5_000L),
        )
        val localPacks = setOf("MESL/Calculus 1/Limits.md")
        val localPos = mapOf(
            "PIPE/Thermodynamics 1/First Law.md" to 0.50f, // incoming 0.85 > 0.50 -> update
            "MESL/Calculus 1/Limits.md" to 0.90f, // incoming 0.40 < 0.90 -> keep local
        )

        val merged = SyncMergeEngine.mergeStudyStateExtras(
            jsonText = json,
            existingAttempts = localAttempts,
            existingReviewSets = localSets,
            existingDrillProgress = localDrills,
            existingPacksDone = localPacks,
            existingNotesPos = localPos,
        ).getOrThrow()

        // Only the new attempt (M-2) is inserted
        assertEquals(1, merged.attemptsCount)
        assertEquals("M-2", merged.newAttempts.single().cardId)

        // Newer set-1 is upserted with cardIds/runResults preserved; set-local-only untouched
        assertEquals(1, merged.reviewSetsCount)
        val mergedSet = merged.reviewSetUpserts.single()
        assertEquals("set-1", mergedSet.id)
        assertEquals(1, mergedSet.runIndex)
        assertEquals("""["M-1","M-2"]""", mergedSet.cardIdsJson)
        assertEquals("""{"M-1":true}""", mergedSet.runResultsJson)

        // q1 gets ok=true and updatedAt=4000 while preserving local tries=3; q2 already ahead locally so skipped
        assertEquals(1, merged.drillProgressCount)
        val q1 = merged.drillProgressUpserts.single()
        assertEquals("q1", q1.itemId)
        assertTrue(q1.ok)
        assertEquals(3, q1.tries)
        assertEquals(4_000L, q1.updatedAt)

        // Only First Law.md is newly added to packsDone
        assertEquals(setOf("PIPE/Thermodynamics 1/First Law.md"), merged.newPacksDone)

        // Only First Law.md advances to 0.85; Limits.md stays at 0.90
        assertEquals(1, merged.notesPosCount)
        assertEquals(0.85f, merged.mergedNotesPos["PIPE/Thermodynamics 1/First Law.md"]!!, 0.001f)

        // Backwards compatibility: older qbank-study-state/1 without the 5 new keys merges cleanly with 0 extras
        val legacyStudyState = """
            {
              "format": "qbank-study-state/1",
              "cards": {"M-1": {"suspended": true}},
              "notes": {},
              "starred": [],
              "srs": {"M-1": {"ef": 2.5, "ivl": 4, "reps": 2, "lapses": 0, "due": 5000, "last": 2000}}
            }
        """.trimIndent()
        assertEquals(SyncMergeEngine.FORMAT_STUDY_STATE, SyncMergeEngine.detectFormat(legacyStudyState))
        val legacyExtras = SyncMergeEngine.mergeStudyStateExtras(legacyStudyState).getOrThrow()
        assertEquals(0, legacyExtras.totalApplied)
    }
}
