package com.example.domain

import com.example.data.local.BookmarkEntity
import com.example.data.local.CardEditEntity
import com.example.data.local.SrsEntity
import com.example.data.local.TagChangeEntity
import com.example.data.local.UserNoteEntity
import org.json.JSONObject
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class MasterbankSplitSyncTest {

    @Test
    fun masterbankEditsExportContainsOnlyEditsAndTagChangesWithoutSuspensionsOrSrs() {
        val edits = listOf(
            CardEditEntity(
                cardId = "MESL-001",
                fieldsJson = """{"type":"Problem solving","topic":"First-Order ODEs"}""",
                originalJson = """{"type":"MCQ","topic":"ODE"}""",
                updatedAt = 1_760_000_000_000L,
            ),
        )
        val tagChanges = listOf(
            TagChangeEntity(
                id = "tc1",
                area = "Differential Equations",
                level = "topic",
                topic = "",
                fromValue = "ODE",
                toValue = "First-Order ODEs",
                createdAt = 1_760_000_000_000L,
            ),
        )

        val json = SyncMergeEngine.buildMasterbankEditsJson(edits, tagChanges, nowMs = 1_760_000_100_000L)
        assertEquals(SyncMergeEngine.FORMAT_MASTERBANK_EDITS, SyncMergeEngine.detectFormat(json))

        val root = JSONObject(json)
        assertTrue(root.has("edits"))
        assertTrue(root.has("tagChanges"))
        assertFalse("Must exclude personal suspensions/flags", root.has("cards"))
        assertFalse("Must exclude personal notes", root.has("notes"))
        assertFalse("Must exclude personal stars", root.has("starred"))
        assertFalse("Must exclude SRS schedules", root.has("srs"))
        assertEquals(1, root.getJSONArray("tagChanges").length())
        assertEquals("ODE", root.getJSONArray("tagChanges").getJSONObject(0).getString("from"))
    }

    @Test
    fun studyStateExportContainsSuspensionsFlagsNotesStarsSrsWithoutMasterbankEdits() {
        val srs = listOf(
            SrsEntity(cardId = "PIPE-010", reps = 3, ivl = 6, last = 1_760_000_000_000L, suspended = true, flagColor = 2),
        )
        val notes = listOf(UserNoteEntity(cardId = "PIPE-010", noteText = "Check steam table units"))
        val bookmarks = listOf(BookmarkEntity(cardId = "PIPE-010"))

        val json = SyncMergeEngine.buildStudyStateJson(srs, notes, bookmarks, nowMs = 1_760_000_100_000L)
        assertEquals(SyncMergeEngine.FORMAT_STUDY_STATE, SyncMergeEngine.detectFormat(json))

        val root = JSONObject(json)
        assertTrue(root.getJSONObject("cards").getJSONObject("PIPE-010").getBoolean("suspended"))
        assertEquals(2, root.getJSONObject("cards").getJSONObject("PIPE-010").getInt("flag"))
        assertEquals("Check steam table units", root.getJSONObject("notes").getString("PIPE-010"))
        assertEquals(1, root.getJSONArray("starred").length())
        assertTrue(root.getJSONObject("srs").has("PIPE-010"))
        assertFalse("Must exclude permanent masterbank edits", root.has("edits"))
        assertFalse("Must exclude masterbank tagChanges", root.has("tagChanges"))
    }

    @Test
    fun mergePhoneEditsPreservesAndDeduplicatesUpstreamTagChanges() {
        val upstreamJson = """
            {
              "format": "qbank-phone-edits/1",
              "edits": {},
              "cards": {
                "MDSP-005": { "suspended": true }
              },
              "notes": {},
              "starred": [],
              "tagChanges": [
                {
                  "area": "Machine Design 1",
                  "level": "topic",
                  "from": "Old Shafts",
                  "to": "Shafts and Axles",
                  "at": "2026-12-10T08:00:00Z"
                }
              ]
            }
        """.trimIndent()

        val first = SyncMergeEngine.mergePhoneEdits(
            jsonText = upstreamJson,
            existingSrs = emptyMap(),
            existingEdits = emptyMap(),
            existingNotes = emptyMap(),
            existingBookmarks = emptySet(),
            existingTagChanges = emptyList(),
        ).getOrThrow()

        assertEquals(1, first.cardsFlaggedOrSuspendedCount)
        assertEquals(1, first.tagChangesCount)
        assertEquals("Old Shafts", first.tagChangeUpserts.first().fromValue)
        assertEquals("Shafts and Axles", first.tagChangeUpserts.first().toValue)

        // Second pull with same tagChange must deduplicate to 0 new tagChanges
        val second = SyncMergeEngine.mergePhoneEdits(
            jsonText = upstreamJson,
            existingSrs = first.srsUpdates.associateBy { it.cardId },
            existingEdits = emptyMap(),
            existingNotes = emptyMap(),
            existingBookmarks = emptySet(),
            existingTagChanges = first.tagChangeUpserts,
        ).getOrThrow()

        assertEquals(0, second.tagChangesCount)
        assertEquals(0, second.totalApplied)

        // Legacy export must preserve imported tagChanges instead of writing an empty array
        val legacyOut = SyncMergeEngine.buildLegacyPhoneEditsJson(
            edits = emptyList(),
            srs = first.srsUpdates,
            notes = emptyList(),
            bookmarks = emptyList(),
            tagChanges = first.tagChangeUpserts,
        )
        assertEquals(1, JSONObject(legacyOut).getJSONArray("tagChanges").length())
    }
}
