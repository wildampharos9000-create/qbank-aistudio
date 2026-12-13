package com.example.domain

import com.example.data.local.BookmarkEntity
import com.example.data.local.CardEditEntity
import com.example.data.local.SrsEntity
import com.example.data.local.TagChangeEntity
import com.example.data.local.UserNoteEntity
import org.json.JSONArray
import org.json.JSONObject
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.GregorianCalendar
import java.util.Locale
import java.util.TimeZone

/**
 * Pure-Kotlin parser, builder, and non-destructive merger for:
 * - `qbank-masterbank-edits/1` (permanent bank content `edits` + `tagChanges` for `MASTER Question Bank.xlsx`)
 * - `qbank-study-state/1` (personal card study state: `cards` suspensions/flags/buried, `notes`, `starred`, `srs`)
 * - `qbank-phone-progress/1` (`sync/phone-progress.json` SRS schedule backup)
 * - `qbank-phone-edits/1` (legacy combined `sync/phone-edits.json` format, preserving `tagChanges`)
 */
object SyncMergeEngine {

    const val FORMAT_PHONE_PROGRESS = "qbank-phone-progress/1"
    const val FORMAT_PHONE_EDITS = "qbank-phone-edits/1"
    const val FORMAT_MASTERBANK_EDITS = "qbank-masterbank-edits/1"
    const val FORMAT_STUDY_STATE = "qbank-study-state/1"

    private val ISO_TIMESTAMP_REGEX = Regex(
        """^(\d{4})-(\d{2})-(\d{2})[Tt ](\d{2}):(\d{2}):(\d{2})(?:\.(\d+))?(Z|z|[+-]\d{2}:?\d{2})$""",
    )

    data class ProgressMergeResult(
        val mergedSrs: List<SrsEntity>,
        val importedCount: Int,
    )

    data class EditsMergeResult(
        val srsUpdates: List<SrsEntity>,
        val cardEditUpserts: List<CardEditEntity>,
        val newBookmarks: List<BookmarkEntity>,
        val noteUpserts: List<UserNoteEntity>,
        val tagChangeUpserts: List<TagChangeEntity> = emptyList(),
        val editsCount: Int,
        val cardsFlaggedOrSuspendedCount: Int,
        val notesCount: Int,
        val starredCount: Int,
        val tagChangesCount: Int = tagChangeUpserts.size,
    ) {
        val totalApplied: Int
            get() = editsCount + cardsFlaggedOrSuspendedCount + notesCount + starredCount + tagChangesCount
    }

    fun detectFormat(jsonText: String): String {
        val root = runCatching { JSONObject(jsonText) }.getOrNull() ?: return ""
        val fmt = root.optString("format", "").trim()
        if (fmt.isNotEmpty()) return fmt
        val hasBankEdits = root.has("edits") || root.has("tagChanges")
        val hasStudyState = root.has("cards") || root.has("starred") || root.has("notes")
        val hasSrs = root.has("srs")
        return when {
            hasSrs && hasStudyState && !hasBankEdits -> FORMAT_STUDY_STATE
            hasSrs && !hasBankEdits && !hasStudyState -> FORMAT_PHONE_PROGRESS
            hasBankEdits && !hasStudyState && !hasSrs -> FORMAT_MASTERBANK_EDITS
            hasBankEdits || hasStudyState -> FORMAT_PHONE_EDITS
            else -> ""
        }
    }

    fun formatIsoTimestamp(ms: Long): String =
        SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss'Z'", Locale.US).apply {
            timeZone = TimeZone.getTimeZone("UTC")
        }.format(Date(ms))

    fun tagChangeId(
        area: String,
        level: String,
        topic: String,
        fromValue: String,
        toValue: String,
        createdAt: Long,
    ): String {
        val bucketSec = (createdAt / 1000L).coerceAtLeast(0L)
        return listOf(
            area.trim().lowercase(),
            level.trim().lowercase(),
            topic.trim().lowercase(),
            fromValue.trim().lowercase(),
            toValue.trim().lowercase(),
            bucketSec.toString(),
        ).joinToString("|")
    }

    /**
     * Builds a pure Masterbank Edits JSON containing ONLY permanent bank content edits (`edits`)
     * and global taxonomy rename/delete history (`tagChanges`) — zero personal suspensions, flags,
     * bookmarks, notes, or SRS progress. Directly compatible with `apply_card_edits.py` on PC.
     */
    fun buildMasterbankEditsJson(
        edits: List<CardEditEntity>,
        tagChanges: List<TagChangeEntity>,
        nowMs: Long = System.currentTimeMillis(),
    ): String {
        return JSONObject().apply {
            put("format", FORMAT_MASTERBANK_EDITS)
            put("note", "Permanent question bank edits and tag changes for MASTER Question Bank.xlsx. Personal card suspensions and study progress are excluded.")
            put("exportedAt", formatIsoTimestamp(nowMs))
            put("edits", encodeEditsObject(edits))
            put("tagChanges", encodeTagChangesArray(tagChanges))
        }.toString(2)
    }

    /**
     * Builds a pure personal Card Study State JSON containing ONLY card suspensions, flags,
     * buried state (`cards`), personal `notes`, `starred` bookmarks, and `srs` schedules —
     * zero masterbank content edits or `tagChanges`.
     */
    fun buildStudyStateJson(
        srs: List<SrsEntity>,
        notes: List<UserNoteEntity>,
        bookmarks: List<BookmarkEntity>,
        nowMs: Long = System.currentTimeMillis(),
    ): String {
        val srsObj = JSONObject()
        for (s in srs) {
            if (s.reps > 0 || s.lapses > 0 || s.last > 0L) {
                srsObj.put(
                    s.cardId,
                    JSONObject().apply {
                        put("ef", s.ef)
                        put("ivl", s.ivl)
                        put("reps", s.reps)
                        put("lapses", s.lapses)
                        put("due", s.due)
                        put("last", s.last)
                    },
                )
            }
        }
        return JSONObject().apply {
            put("format", FORMAT_STUDY_STATE)
            put("note", "Personal card study state (suspensions, flags, personal notes, stars, and SRS progress). Permanent masterbank edits are excluded.")
            put("exportedAt", formatIsoTimestamp(nowMs))
            put("cards", encodeCardsStateObject(srs, nowMs))
            put("notes", encodeNotesObject(notes))
            put("starred", encodeStarredArray(bookmarks))
            put("srs", srsObj)
        }.toString(2)
    }

    /**
     * Builds the backward-compatible `sync/phone-edits.json` (`qbank-phone-edits/1`) payload while
     * preserving recorded `tagChanges` instead of writing an empty array.
     */
    fun buildLegacyPhoneEditsJson(
        edits: List<CardEditEntity>,
        srs: List<SrsEntity>,
        notes: List<UserNoteEntity>,
        bookmarks: List<BookmarkEntity>,
        tagChanges: List<TagChangeEntity>,
        nowMs: Long = System.currentTimeMillis(),
    ): String {
        return JSONObject().apply {
            put("format", FORMAT_PHONE_EDITS)
            put("note", "Written by the native QBank Android app.")
            put("exportedAt", formatIsoTimestamp(nowMs))
            put("edits", encodeEditsObject(edits))
            put("cards", encodeCardsStateObject(srs, nowMs))
            put("notes", encodeNotesObject(notes))
            put("starred", encodeStarredArray(bookmarks))
            put("tagChanges", encodeTagChangesArray(tagChanges))
        }.toString(2)
    }

    private fun encodeEditsObject(edits: List<CardEditEntity>): JSONObject {
        val editsObj = JSONObject()
        for (e in edits.sortedBy { it.cardId }) {
            editsObj.put(
                e.cardId,
                JSONObject().apply {
                    put("fields", JSONObject(e.fieldsJson))
                    put("original", JSONObject(e.originalJson))
                    put("at", formatIsoTimestamp(e.updatedAt))
                },
            )
        }
        return editsObj
    }

    private fun encodeCardsStateObject(srs: List<SrsEntity>, nowMs: Long): JSONObject {
        val cardsObj = JSONObject()
        for (s in srs.sortedBy { it.cardId }) {
            val m = JSONObject()
            if (s.flagColor > 0) m.put("flag", s.flagColor)
            if (s.suspended) m.put("suspended", true)
            if (s.buriedUntil > nowMs) m.put("buriedUntil", formatIsoTimestamp(s.buriedUntil))
            if (m.length() > 0) cardsObj.put(s.cardId, m)
        }
        return cardsObj
    }

    private fun encodeNotesObject(notes: List<UserNoteEntity>): JSONObject {
        val notesObj = JSONObject()
        for (n in notes.sortedBy { it.cardId }) {
            notesObj.put(n.cardId, n.noteText)
        }
        return notesObj
    }

    private fun encodeStarredArray(bookmarks: List<BookmarkEntity>): JSONArray {
        val starredArr = JSONArray()
        bookmarks.map { it.cardId }.sorted().forEach { starredArr.put(it) }
        return starredArr
    }

    private fun encodeTagChangesArray(tagChanges: List<TagChangeEntity>): JSONArray {
        val arr = JSONArray()
        for (tc in tagChanges.sortedBy { it.createdAt }) {
            arr.put(
                JSONObject().apply {
                    put("area", tc.area)
                    put("level", tc.level)
                    if (tc.topic.isNotBlank()) put("topic", tc.topic)
                    put("from", tc.fromValue)
                    put("to", tc.toValue)
                    put("at", formatIsoTimestamp(tc.createdAt))
                },
            )
        }
        return arr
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
            val rawEf = o.optDouble("ef", 2.5)
            val incEf = if (rawEf.isFinite()) rawEf.coerceIn(1.3, 5.0) else 2.5
            val incIvl = o.optInt("ivl", 0).coerceAtLeast(0)
            val incReps = o.optInt("reps", 0).coerceAtLeast(0)
            val incLapses = o.optInt("lapses", 0).coerceAtLeast(0)
            val incDue = o.optLong("due", 0L).coerceAtLeast(0L)
            val incLast = o.optLong("last", 0L).coerceAtLeast(0L)

            if (incReps == 0 && incLapses == 0 && incLast == 0L) continue

            val cur = existingSrs[cardId]
            val shouldTakeIncoming = cur == null ||
                incLast > cur.last ||
                (incLast == cur.last && incReps > cur.reps) ||
                (incLast == cur.last && incReps == cur.reps && incLapses > cur.lapses)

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
        existingTagChanges: List<TagChangeEntity> = emptyList(),
        nowMs: Long = System.currentTimeMillis(),
    ): Result<EditsMergeResult> = runCatching {
        val root = JSONObject(jsonText)

        // 1. Field edits (permanent masterbank edits)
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
                val parsedAt = parseIsoTimestamp(rec.optString("at", ""))
                val cur = existingEdits[cardId]
                val shouldApply = when {
                    cur == null -> true
                    parsedAt > 0L -> parsedAt > cur.updatedAt
                    else -> false
                }
                if (shouldApply) {
                    val atMs = parsedAt.takeIf { it > 0L } ?: nowMs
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

        // 2. Card flags / suspended / buriedUntil (personal card study state)
        val cardsObj = root.optJSONObject("cards")
        val srsUpdates = ArrayList<SrsEntity>()
        if (cardsObj != null) {
            val keys = cardsObj.keys()
            while (keys.hasNext()) {
                val cardId = keys.next().trim()
                if (cardId.isEmpty()) continue
                val m = cardsObj.optJSONObject(cardId) ?: continue
                val incFlag = m.optInt("flag", 0).coerceIn(0, 7)
                val incSusp = m.optBoolean("suspended", false)
                val incBury = parseIsoTimestamp(m.optString("buriedUntil", ""))
                val cur = existingSrs[cardId] ?: SrsEntity(cardId = cardId)
                val nextFlag = if (incFlag > 0) incFlag else cur.flagColor
                val nextSusp = cur.suspended || incSusp
                val nextBury = maxOf(cur.buriedUntil, if (incBury > nowMs) incBury else 0L)
                if (nextFlag != cur.flagColor || nextSusp != cur.suspended || nextBury != cur.buriedUntil) {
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
        val seenBookmarks = existingBookmarks.toMutableSet()
        if (starredArr != null) {
            for (i in 0 until starredArr.length()) {
                val cardId = starredArr.optString(i, "").trim()
                if (cardId.isNotEmpty() && seenBookmarks.add(cardId)) {
                    newBookmarks.add(BookmarkEntity(cardId = cardId, createdAt = nowMs))
                }
            }
        }

        // 5. Global taxonomy tagChanges (permanent masterbank rename/delete history)
        val tagChangesArr = root.optJSONArray("tagChanges")
        val tagChangeUpserts = ArrayList<TagChangeEntity>()
        val existingTagIds = existingTagChanges.mapTo(HashSet()) { it.id }
        val existingSemanticKeys = existingTagChanges.mapTo(HashSet()) {
            "${it.area.lowercase()}|${it.level.lowercase()}|${it.topic.lowercase()}|${it.fromValue.lowercase()}|${it.toValue.lowercase()}"
        }
        if (tagChangesArr != null) {
            for (i in 0 until tagChangesArr.length()) {
                val obj = tagChangesArr.optJSONObject(i) ?: continue
                val area = obj.optString("area", "").trim()
                val level = obj.optString("level", "").trim()
                val topic = obj.optString("topic", "").trim()
                val fromVal = obj.optString("from", "").trim()
                val toVal = obj.optString("to", "").trim()
                if (level.isEmpty() || fromVal.isEmpty()) continue
                val parsedAt = parseIsoTimestamp(obj.optString("at", ""))
                val atMs = parsedAt.takeIf { it > 0L } ?: nowMs
                val id = tagChangeId(area, level, topic, fromVal, toVal, atMs)
                val semanticKey = "${area.lowercase()}|${level.lowercase()}|${topic.lowercase()}|${fromVal.lowercase()}|${toVal.lowercase()}"
                if (id !in existingTagIds && semanticKey !in existingSemanticKeys) {
                    existingTagIds.add(id)
                    existingSemanticKeys.add(semanticKey)
                    tagChangeUpserts.add(
                        TagChangeEntity(
                            id = id,
                            area = area,
                            level = level,
                            topic = topic,
                            fromValue = fromVal,
                            toValue = toVal,
                            createdAt = atMs,
                        ),
                    )
                }
            }
        }

        EditsMergeResult(
            srsUpdates = srsUpdates,
            cardEditUpserts = editUpserts,
            newBookmarks = newBookmarks,
            noteUpserts = noteUpserts,
            tagChangeUpserts = tagChangeUpserts,
            editsCount = editUpserts.size,
            cardsFlaggedOrSuspendedCount = srsUpdates.size,
            notesCount = noteUpserts.size,
            starredCount = newBookmarks.size,
            tagChangesCount = tagChangeUpserts.size,
        )
    }

    fun parseIsoTimestamp(iso: String): Long {
        val clean = iso.trim()
        if (clean.isEmpty()) return 0L
        val m = ISO_TIMESTAMP_REGEX.matchEntire(clean) ?: return 0L
        val year = m.groupValues[1].toIntOrNull() ?: return 0L
        val month = m.groupValues[2].toIntOrNull() ?: return 0L
        val day = m.groupValues[3].toIntOrNull() ?: return 0L
        val hour = m.groupValues[4].toIntOrNull() ?: return 0L
        val minute = m.groupValues[5].toIntOrNull() ?: return 0L
        val second = m.groupValues[6].toIntOrNull() ?: return 0L
        val fracRaw = m.groupValues[7]
        val millis = if (fracRaw.isEmpty()) 0 else fracRaw.take(3).padEnd(3, '0').toIntOrNull() ?: return 0L
        val tzRaw = m.groupValues[8]

        if (month !in 1..12 || day !in 1..31 || hour !in 0..23 || minute !in 0..59 || second !in 0..59) {
            return 0L
        }

        val offsetMs = if (tzRaw.equals("Z", ignoreCase = true)) {
            0L
        } else {
            val sign = if (tzRaw[0] == '-') -1L else 1L
            val digits = tzRaw.substring(1).replace(":", "")
            if (digits.length != 4) return 0L
            val tzH = digits.substring(0, 2).toIntOrNull() ?: return 0L
            val tzM = digits.substring(2, 4).toIntOrNull() ?: return 0L
            if (tzH !in 0..23 || tzM !in 0..59) return 0L
            sign * (tzH * 60L + tzM) * 60_000L
        }

        return try {
            val cal = GregorianCalendar(TimeZone.getTimeZone("UTC")).apply {
                isLenient = false
                clear()
                set(year, month - 1, day, hour, minute, second)
                set(Calendar.MILLISECOND, millis)
            }
            cal.timeInMillis - offsetMs
        } catch (_: Exception) {
            0L
        }
    }
}
