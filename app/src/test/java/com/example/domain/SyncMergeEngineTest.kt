package com.example.domain

import com.example.data.local.CardEditEntity
import com.example.data.local.SrsEntity
import com.example.data.local.UserNoteEntity
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class SyncMergeEngineTest {

    @Test
    fun mergePhoneProgress_keepsNewerStudyStateAndPreservesFlags() {
        val existing = mapOf(
            "c1" to SrsEntity(
                cardId = "c1",
                ef = 2.5,
                ivl = 3,
                reps = 2,
                lapses = 0,
                due = 2000L,
                last = 1000L,
                flagColor = 2,
                suspended = true,
            ),
            "c2" to SrsEntity(
                cardId = "c2",
                ef = 2.6,
                ivl = 10,
                reps = 5,
                lapses = 0,
                due = 9000L,
                last = 5000L,
            ),
        )
        val json = """
            {
              "format": "qbank-phone-progress/1",
              "srs": {
                "c1": {"ef": 2.35, "ivl": 6, "reps": 3, "lapses": 0, "due": 8000, "last": 2000},
                "c2": {"ef": 2.1, "ivl": 1, "reps": 1, "lapses": 1, "due": 3000, "last": 1000},
                "c3": {"ef": 2.5, "ivl": 1, "reps": 1, "lapses": 0, "due": 4000, "last": 1500}
              }
            }
        """.trimIndent()

        val result = SyncMergeEngine.mergePhoneProgress(json, existing).getOrThrow()
        assertEquals(2, result.importedCount)

        val byId = result.mergedSrs.associateBy { it.cardId }
        // c1 updated because incoming last=2000 > 1000, and flag/suspended preserved
        val c1 = byId.getValue("c1")
        assertEquals(3, c1.reps)
        assertEquals(6, c1.ivl)
        assertEquals(2, c1.flagColor)
        assertTrue(c1.suspended)

        // c2 skipped because local last=5000 > incoming 1000
        assertFalse("c2" in byId)

        // c3 added as new
        val c3 = byId.getValue("c3")
        assertEquals(1, c3.reps)
        assertEquals(1500L, c3.last)
    }

    @Test
    fun mergePhoneEdits_appliesSuspendedFlagsNotesStarredAndFieldEdits() {
        val existingSrs = mapOf(
            "c1" to SrsEntity(cardId = "c1", reps = 4, last = 1234L),
        )
        val existingEdits = emptyMap<String, CardEditEntity>()
        val existingNotes = mapOf(
            "c2" to UserNoteEntity(cardId = "c2", noteText = "Existing local note", updatedAt = 100L),
        )
        val existingBookmarks = setOf("c1")

        val json = """
            {
              "format": "qbank-phone-edits/1",
              "edits": {
                "c1": {
                  "fields": {"answer": "42 kPa"},
                  "original": {"answer": "40 kPa"},
                  "at": "2026-12-12T10:00:00Z"
                }
              },
              "cards": {
                "c1": {"suspended": true, "flag": 3},
                "c4": {"suspended": true}
              },
              "notes": {
                "c1": "Check steam tables",
                "c2": "Should not overwrite local note"
              },
              "starred": ["c1", "c5"],
              "tagChanges": []
            }
        """.trimIndent()

        val res = SyncMergeEngine.mergePhoneEdits(
            jsonText = json,
            existingSrs = existingSrs,
            existingEdits = existingEdits,
            existingNotes = existingNotes,
            existingBookmarks = existingBookmarks,
            nowMs = 9999L,
        ).getOrThrow()

        assertEquals(1, res.editsCount)
        assertEquals("c1", res.cardEditUpserts.single().cardId)
        assertEquals(2, res.cardsFlaggedOrSuspendedCount)
        val srsById = res.srsUpdates.associateBy { it.cardId }
        assertTrue(srsById.getValue("c1").suspended)
        assertEquals(3, srsById.getValue("c1").flagColor)
        assertEquals(4, srsById.getValue("c1").reps)
        assertTrue(srsById.getValue("c4").suspended)

        assertEquals(1, res.notesCount)
        assertEquals("c1", res.noteUpserts.single().cardId)

        assertEquals(1, res.starredCount)
        assertEquals("c5", res.newBookmarks.single().cardId)
    }

    @Test
    fun detectFormat_recognizesProgressAndEdits() {
        assertEquals("qbank-phone-progress/1", SyncMergeEngine.detectFormat("""{"srs":{}}"""))
        assertEquals("qbank-phone-edits/1", SyncMergeEngine.detectFormat("""{"edits":{},"starred":[]}"""))
        assertEquals("", SyncMergeEngine.detectFormat("not json"))
    }
}
