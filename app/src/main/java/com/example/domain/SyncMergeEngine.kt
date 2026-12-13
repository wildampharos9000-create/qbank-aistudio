package com.example.domain

import com.example.data.local.BookmarkEntity
import com.example.data.local.CardEditEntity
import com.example.data.local.SrsEntity
import com.example.data.local.UserNoteEntity
import org.json.JSONObject
import java.text.SimpleDateFormat
import java.util.Locale
import java.util.TimeZone

/**
 * Pure-Kotlin parser and non-destructive merger for `sync/phone-progress.json`
 * (`qbank-phone-progress/1`) and `sync/phone-edits.json` (`qbank-phone-edits/1`).
 */
object SyncMergeEngine {

    data class ProgressMergeResult(
        val mergedSrs: List<SrsEntity>,
        val importedCount: Int,
    )

    data class EditsMergeResult(
        val srsUpdates: List<SrsEntity>,
        val cardEditUpserts: List<CardEditEntity>,
        val newBookmarks: List<BookmarkEntity>,
        val noteUpserts: List<UserNoteEntity>,
        val editsCount: Int,
        val cardsFlaggedOrSuspendedCount: Int,
        val notesCount: Int,
        val starredCount: Int,
    ) {
        val totalApplied: Int
            get() = editsCount + cardsFlaggedOrSuspendedCount + notesCount + starredCount
    }

    fun detectFormat(jsonText: String): String {
        val root = runCatching { JSONObject(jsonText) }.getOrNull() ?: return ""
        val fmt = root.optString("format", "").trim()
        if (fmt.isNotEmpty()) return fmt
        if (root.has("srs")) return "qbank-phone-progress/1"
        if (root.has("edits") || root.has("cards") || root.has("starred") || root.has("notes")) {
            return "qbank-phone-edits/1"
        }
        return ""
    }

    fun mergePhoneProgress(
        jsonText: String,
        existingSrs: Map<String, SrsEntity>,
    ): Result<ProgressMergeResult> = runCatching {
        val root = JSONObject(jsonText)
        val srsObj = root.optJSONObject("srs") ?: JSONObject()
        val toUpsert = ArrayList<SrsEntity>()
        val keys = srsObj.keys()
        while (keys.hasNext()) {
            val cardId = keys.next().trim()
            if (cardId.isEmpty()) continue
            val o = srsObj.optJSONObject(cardId) ?: continue
            val incEf = o.optDouble("ef", 2.5).coerceIn(1.3, 5.0)
            val incIvl = o.optInt("ivl", 0).coerceAtLeast(0)
            val incReps = o.optInt("reps", 0).coerceAtLeast(0)
            val incLapses = o.optInt("lapses", 0).coerceAtLeast(0)
            val incDue = o.optLong("due", 0L).coerceAtLeast(0L)
            val incLast = o.optLong("last", 0L).coerceAtLeast(0L)

            val cur = existingSrs[cardId]
            val shouldTakeIncoming = cur == null ||
                incLast > cur.last ||
                (incLast == cur.last && incReps > cur.reps)

            if (shouldTakeIncoming) {
                toUpsert.add(
                    SrsEntity(
                        cardId = cardId,
                        ef = incEf,
                        ivl = incIvl,
                        reps = incReps,
                        lapses = incLapses,
                        due = incDue,
                        last = incLast,
                        flagColor = cur?.flagColor ?: 0,
                        suspended = cur?.suspended ?: false,
                        buriedUntil = cur?.buriedUntil ?: 0L,
                    ),
                )
            }
        }
        ProgressMergeResult(
            mergedSrs = toUpsert,
            importedCount = toUpsert.size,
        )
    }

    fun mergePhoneEdits(
        jsonText: String,
        existingSrs: Map<String, SrsEntity>,
        existingEdits: Map<String, CardEditEntity>,
        existingNotes: Map<String, UserNoteEntity>,
        existingBookmarks: Set<String>,
        nowMs: Long = System.currentTimeMillis(),
    ): Result<EditsMergeResult> = runCatching {
        val root = JSONObject(jsonText)

        // 1. Field edits
        val editsObj = root.optJSONObject("edits")
        val editUpserts = ArrayList<CardEditEntity>()
        if (editsObj != null) {
            val keys = editsObj.keys()
            while (keys.hasNext()) {
                val cardId = keys.next().trim()
                if (cardId.isEmpty()) continue
                val rec = editsObj.optJSONObject(cardId) ?: continue
                val fields = rec.optJSONObject("fields") ?: continue
                if (fields.length() == 0) continue
                val original = rec.optJSONObject("original") ?: JSONObject()
                val atMs = parseIsoTimestamp(rec.optString("at", "")).takeIf { it > 0L } ?: nowMs
                val cur = existingEdits[cardId]
                if (cur == null || atMs > cur.updatedAt) {
                    editUpserts.add(
                        CardEditEntity(
                            cardId = cardId,
                            fieldsJson = fields.toString(),
                            originalJson = original.toString(),
                            updatedAt = atMs,
                        ),
                    )
                }
            }
        }

        // 2. Card flags / suspended / buriedUntil
        val cardsObj = root.optJSONObject("cards")
        val srsUpdates = ArrayList<SrsEntity>()
        if (cardsObj != null) {
            val keys = cardsObj.keys()
            while (keys.hasNext()) {
                val cardId = keys.next().trim()
                if (cardId.isEmpty()) continue
                val m = cardsObj.optJSONObject(cardId) ?: continue
                val incFlag = m.optInt("flag", 0).coerceAtLeast(0)
                val incSusp = m.optBoolean("suspended", false)
                val incBury = parseIsoTimestamp(m.optString("buriedUntil", ""))
                val cur = existingSrs[cardId] ?: SrsEntity(cardId = cardId)
                val nextFlag = if (incFlag > 0) incFlag else cur.flagColor
                val nextSusp = cur.suspended || incSusp
                val nextBury = maxOf(cur.buriedUntil, if (incBury > nowMs) incBury else 0L)
                if (nextFlag != cur.flagColor || nextSusp != cur.suspended || nextBury != cur.buriedUntil || cardId !in existingSrs) {
                    srsUpdates.add(
                        cur.copy(
                            flagColor = nextFlag,
                            suspended = nextSusp,
                            buriedUntil = nextBury,
                        ),
                    )
                }
            }
        }

        // 3. Personal notes
        val notesObj = root.optJSONObject("notes")
        val noteUpserts = ArrayList<UserNoteEntity>()
        if (notesObj != null) {
            val keys = notesObj.keys()
            while (keys.hasNext()) {
                val cardId = keys.next().trim()
                if (cardId.isEmpty()) continue
                val text = notesObj.optString(cardId, "").trim()
                if (text.isEmpty()) continue
                val cur = existingNotes[cardId]
                if (cur == null || cur.noteText.isBlank()) {
                    noteUpserts.add(
                        UserNoteEntity(
                            cardId = cardId,
                            noteText = text,
                            updatedAt = nowMs,
                        ),
                    )
                }
            }
        }

        // 4. Starred / bookmarked cards
        val starredArr = root.optJSONArray("starred")
        val newBookmarks = ArrayList<BookmarkEntity>()
        if (starredArr != null) {
            for (i in 0 until starredArr.length()) {
                val cardId = starredArr.optString(i, "").trim()
                if (cardId.isNotEmpty() && cardId !in existingBookmarks) {
                    newBookmarks.add(BookmarkEntity(cardId = cardId, createdAt = nowMs))
                }
            }
        }

        EditsMergeResult(
            srsUpdates = srsUpdates,
            cardEditUpserts = editUpserts,
            newBookmarks = newBookmarks,
            noteUpserts = noteUpserts,
            editsCount = editUpserts.size,
            cardsFlaggedOrSuspendedCount = srsUpdates.size,
            notesCount = noteUpserts.size,
            starredCount = newBookmarks.size,
        )
    }

    fun parseIsoTimestamp(iso: String): Long {
        val clean = iso.trim()
        if (clean.isEmpty()) return 0L
        val patterns = listOf(
            "yyyy-MM-dd'T'HH:mm:ss.SSS'Z'",
            "yyyy-MM-dd'T'HH:mm:ss'Z'",
        )
        for (pattern in patterns) {
            try {
                val fmt = SimpleDateFormat(pattern, Locale.US).apply {
                    timeZone = TimeZone.getTimeZone("UTC")
                }
                val parsed = fmt.parse(clean)?.time
                if (parsed != null) return parsed
            } catch (_: Exception) {
                // try next pattern
            }
        }
        return 0L
    }
}
