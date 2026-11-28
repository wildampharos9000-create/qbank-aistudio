package com.example.data.repository

import android.content.Context
import com.example.data.local.AttemptLogEntity
import com.example.data.local.BookmarkEntity
import com.example.data.local.CardEditEntity
import com.example.data.local.DrillProgressEntity
import com.example.data.local.QBankDao
import com.example.data.local.QBankDatabase
import com.example.data.local.RecentItemEntity
import com.example.data.local.SavedSetEntity
import com.example.data.local.SettingsDataStore
import com.example.data.local.SrsEntity
import com.example.data.local.UserNoteEntity
import com.example.data.remote.GitHubSyncClient
import com.example.domain.AppSettings
import com.example.domain.AttemptSummary
import com.example.domain.CardEditOverride
import com.example.domain.DrillPack
import com.example.domain.PaletteOption
import com.example.domain.PrimerNoteMeta
import com.example.domain.QuestionCard
import com.example.domain.RecentEntry
import com.example.domain.SavedReviewSet
import com.example.domain.SpacedRepetitionEngine
import com.example.domain.SrsState
import com.example.domain.SubjectBankMeta
import com.example.domain.ThemeMode
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import org.json.JSONArray
import org.json.JSONObject
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.TimeZone

class QBankRepository(context: Context) {
    private val db: QBankDatabase = QBankDatabase.getInstance(context)
    private val dao: QBankDao = db.qbankDao()
    private val settingsStore = SettingsDataStore(context)
    private val assetLoader = AssetBankLoader(context)
    private val drillLoader = AssetDrillLoader(context)
    private val syncClient = GitHubSyncClient()

    val settingsFlow: Flow<AppSettings> = settingsStore.settingsFlow

    val srsMapFlow: Flow<Map<String, SrsState>> = dao.observeAllSrs().map { list ->
        list.associate { it.cardId to it.toDomain() }
    }

    val attemptSummaryMapFlow: Flow<Map<String, AttemptSummary>> = dao.observeAttemptLogs().map { logs ->
        val map = LinkedHashMap<String, AttemptSummary>()
        for (log in logs) {
            val prev = map[log.cardId]
            map[log.cardId] = if (prev == null) {
                AttemptSummary(
                    cardId = log.cardId,
                    totalAttempts = 1,
                    correctAttempts = if (log.correct) 1 else 0,
                    lastCorrect = log.correct,
                    lastTimestamp = log.timestamp,
                )
            } else {
                prev.copy(
                    totalAttempts = prev.totalAttempts + 1,
                    correctAttempts = prev.correctAttempts + if (log.correct) 1 else 0,
                    lastCorrect = log.correct,
                    lastTimestamp = log.timestamp,
                )
            }
        }
        map
    }

    val bookmarkSetFlow: Flow<Set<String>> = dao.observeBookmarks().map { list ->
        list.map { it.cardId }.toSet()
    }

    val userNotesMapFlow: Flow<Map<String, String>> = dao.observeUserNotes().map { list ->
        list.associate { it.cardId to it.noteText }
    }

    val cardEditsMapFlow: Flow<Map<String, CardEditOverride>> = dao.observeCardEdits().map { list ->
        list.associate {
            it.cardId to CardEditOverride(
                cardId = it.cardId,
                fieldsJson = it.fieldsJson,
                originalJson = it.originalJson,
                updatedAt = it.updatedAt,
            )
        }
    }

    val drillProgressFlow: Flow<Map<String, Map<String, Pair<Boolean, Int>>>> =
        dao.observeDrillProgress().map { list ->
            val outer = LinkedHashMap<String, MutableMap<String, Pair<Boolean, Int>>>()
            for (item in list) {
                outer.getOrPut(item.drillId) { LinkedHashMap() }[item.itemId] = item.ok to item.tries
            }
            outer
        }

    val savedSetsFlow: Flow<List<SavedReviewSet>> = dao.observeSavedSets().map { list ->
        list.map { it.toDomain() }
    }

    val recentItemsFlow: Flow<List<RecentEntry>> = dao.observeRecentItems().map { list ->
        list.map {
            RecentEntry(
                key = it.key,
                kind = it.kind,
                title = it.title,
                targetType = it.targetType,
                targetId = it.targetId,
                timestamp = it.timestamp,
            )
        }
    }

    suspend fun loadBankIndex(): Pair<Int, List<SubjectBankMeta>> = assetLoader.loadBankIndex()
    suspend fun loadAllQuestions(subjects: List<SubjectBankMeta>): List<QuestionCard> = assetLoader.loadAllQuestions(subjects)
    suspend fun loadNotesIndex(): List<PrimerNoteMeta> = assetLoader.loadNotesIndex()
    suspend fun loadNoteBody(relativePath: String): String = assetLoader.loadNoteBody(relativePath)
    suspend fun loadDrillPacks(): List<DrillPack> = drillLoader.loadPacks()

    fun applyEditOverlay(card: QuestionCard, edit: CardEditOverride?): QuestionCard {
        if (edit == null) return card
        return try {
            val fields = JSONObject(edit.fieldsJson)
            val newChoices = card.choices.toMutableMap()
            for (letter in listOf("A", "B", "C", "D")) {
                if (fields.has(letter)) {
                    val v = fields.optString(letter, "").trim()
                    if (v.isNotEmpty()) newChoices[letter] = v else newChoices.remove(letter)
                }
            }
            val newAns = if (fields.has("answer")) fields.optString("answer", card.answer) else card.answer
            card.copy(
                q = if (fields.has("q")) fields.optString("q", card.q) else card.q,
                choices = newChoices,
                answer = newAns,
                answers = if (fields.has("answer") && newAns.isNotBlank()) listOf(newAns) else card.answers,
                answerText = if (fields.has("answerText")) fields.optString("answerText", card.answerText) else card.answerText,
                topic = if (fields.has("topic")) fields.optString("topic", card.topic) else card.topic,
                subtopic = if (fields.has("subtopic")) fields.optString("subtopic", card.subtopic) else card.subtopic,
                type = if (fields.has("type")) fields.optString("type", card.type) else card.type,
                myNotes = if (fields.has("myNotes")) fields.optString("myNotes", card.myNotes) else card.myNotes,
                edited = true,
            )
        } catch (_: Exception) {
            card
        }
    }

    suspend fun saveSrs(state: SrsState) {
        dao.upsertSrs(state.toEntity())
    }

    suspend fun recordAttempt(cardId: String, correct: Boolean, mode: String) {
        dao.insertAttempt(
            AttemptLogEntity(
                cardId = cardId,
                correct = correct,
                mode = mode,
                timestamp = System.currentTimeMillis(),
            ),
        )
    }

    suspend fun toggleBookmark(cardId: String, currentlyBookmarked: Boolean) {
        if (currentlyBookmarked) dao.deleteBookmark(cardId)
        else dao.insertBookmark(BookmarkEntity(cardId = cardId))
    }

    suspend fun saveUserNote(cardId: String, text: String) {
        val trimmed = text.trim()
        if (trimmed.isEmpty()) dao.deleteUserNote(cardId)
        else dao.upsertUserNote(UserNoteEntity(cardId = cardId, noteText = trimmed))
    }

    suspend fun saveCardEdit(baseCard: QuestionCard, updatedFields: Map<String, String>) {
        val fieldsJson = JSONObject()
        val originalJson = JSONObject()
        for ((k, newVal) in updatedFields) {
            val orig = when (k) {
                "q" -> baseCard.q
                "A", "B", "C", "D" -> baseCard.choices[k].orEmpty()
                "answer" -> baseCard.answer
                "answerText" -> baseCard.answerText
                "topic" -> baseCard.topic
                "subtopic" -> baseCard.subtopic
                "type" -> baseCard.type
                "myNotes" -> baseCard.myNotes
                else -> ""
            }
            if (newVal != orig) {
                fieldsJson.put(k, newVal)
                originalJson.put(k, orig)
            }
        }
        if (fieldsJson.length() == 0) {
            dao.deleteCardEdit(baseCard.id)
        } else {
            dao.upsertCardEdit(
                CardEditEntity(
                    cardId = baseCard.id,
                    fieldsJson = fieldsJson.toString(),
                    originalJson = originalJson.toString(),
                ),
            )
        }
    }

    suspend fun revertCardEdit(cardId: String) {
        dao.deleteCardEdit(cardId)
    }

    suspend fun recordDrillItem(drillId: String, itemId: String, ok: Boolean, tries: Int) {
        dao.upsertDrillProgress(DrillProgressEntity(drillId = drillId, itemId = itemId, ok = ok, tries = tries))
    }

    suspend fun clearDrillProgress(drillId: String) {
        dao.clearDrillProgress(drillId)
    }

    suspend fun saveReviewSet(set: SavedReviewSet) {
        dao.upsertSavedSet(set.toEntity())
    }

    suspend fun deleteReviewSet(id: String) {
        dao.deleteSavedSet(id)
    }

    suspend fun touchRecent(kind: String, title: String, targetType: String, targetId: String) {
        dao.upsertRecentItem(
            RecentItemEntity(
                key = "$targetType:$targetId",
                kind = kind,
                title = title,
                targetType = targetType,
                targetId = targetId,
                timestamp = System.currentTimeMillis(),
            ),
        )
    }

    suspend fun resetAllProgress() {
        dao.clearAllSrs()
        dao.clearAttemptLogs()
        dao.clearBookmarks()
        dao.clearUserNotes()
        dao.clearAllDrillProgress()
        dao.clearRecentItems()
    }

    // Settings
    suspend fun setThemeMode(mode: ThemeMode) = settingsStore.setThemeMode(mode)
    suspend fun setPalette(palette: PaletteOption) = settingsStore.setPalette(palette)
    suspend fun setShuffleOptions(enabled: Boolean) = settingsStore.setShuffleOptions(enabled)
    suspend fun reshuffleSeed() = settingsStore.reshuffleSeed()
    suspend fun setNewPerDay(count: Int) = settingsStore.setNewPerDay(count)
    suspend fun setReaderFontStep(step: Int) = settingsStore.setReaderFontStep(step)
    suspend fun setReaderSerif(serif: Boolean) = settingsStore.setReaderSerif(serif)
    suspend fun saveGitHubConfig(owner: String, repo: String, token: String) =
        settingsStore.saveGitHubConfig(owner, repo, token)
    suspend fun clearGitHubToken() = settingsStore.clearGitHubToken()

    suspend fun buildPhoneEditsJson(): String {
        val edits = dao.getAllCardEditsOnce()
        val srs = dao.getAllSrsOnce()
        val notes = dao.getAllUserNotesOnce()
        val bookmarks = dao.getAllBookmarksOnce()
        val now = System.currentTimeMillis()

        val editsObj = JSONObject()
        for (e in edits) {
            editsObj.put(
                e.cardId,
                JSONObject().apply {
                    put("fields", JSONObject(e.fieldsJson))
                    put("original", JSONObject(e.originalJson))
                    put("at", isoTimestamp(e.updatedAt))
                },
            )
        }
        val cardsObj = JSONObject()
        for (s in srs) {
            val m = JSONObject()
            if (s.flagColor > 0) m.put("flag", s.flagColor)
            if (s.suspended) m.put("suspended", true)
            if (s.buriedUntil > now) m.put("buriedUntil", isoTimestamp(s.buriedUntil))
            if (m.length() > 0) cardsObj.put(s.cardId, m)
        }
        val notesObj = JSONObject()
        for (n in notes) notesObj.put(n.cardId, n.noteText)

        val starredArr = JSONArray()
        bookmarks.map { it.cardId }.sorted().forEach { starredArr.put(it) }

        return JSONObject().apply {
            put("format", "qbank-phone-edits/1")
            put("note", "Written by the native QBank Android app.")
            put("exportedAt", isoTimestamp(now))
            put("edits", editsObj)
            put("cards", cardsObj)
            put("notes", notesObj)
            put("starred", starredArr)
        }.toString(2)
    }

    suspend fun buildPhoneProgressJson(): String {
        val srs = dao.getAllSrsOnce()
        val progressObj = JSONObject()
        for (s in srs) {
            if (s.reps > 0 || s.lapses > 0 || s.last > 0L) {
                progressObj.put(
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
            put("format", "qbank-phone-progress/1")
            put("exportedAt", isoTimestamp(System.currentTimeMillis()))
            put("srs", progressObj)
        }.toString(2)
    }

    suspend fun uploadToGitHub(): Result<String> {
        val cfg = settingsStore.settingsFlow.first()
        if (cfg.ghToken.isBlank()) {
            return Result.failure(IllegalStateException("Add a GitHub token with Contents: Read & Write first."))
        }
        val stamp = SimpleDateFormat("yyyy-MM-dd HH:mm", Locale.US).apply {
            timeZone = TimeZone.getTimeZone("UTC")
        }.format(Date())

        val editsJson = buildPhoneEditsJson()
        val progJson = buildPhoneProgressJson()

        val r1 = syncClient.uploadJsonFile(
            owner = cfg.ghOwner,
            repo = cfg.ghRepo,
            token = cfg.ghToken,
            path = "sync/phone-edits.json",
            jsonText = editsJson,
            commitMessage = "Phone: phone-edits $stamp",
        )
        if (r1.isFailure) {
            val msg = r1.exceptionOrNull()?.message ?: "Upload failed."
            settingsStore.recordSyncResult(false, msg)
            return Result.failure(IllegalStateException(msg))
        }

        val r2 = syncClient.uploadJsonFile(
            owner = cfg.ghOwner,
            repo = cfg.ghRepo,
            token = cfg.ghToken,
            path = "sync/phone-progress.json",
            jsonText = progJson,
            commitMessage = "Phone: phone-progress $stamp",
        )
        if (r2.isFailure) {
            val msg = r2.exceptionOrNull()?.message ?: "Progress upload failed."
            settingsStore.recordSyncResult(false, msg)
            return Result.failure(IllegalStateException(msg))
        }

        val msg = "Uploaded edits & progress to ${cfg.ghOwner}/${cfg.ghRepo}."
        settingsStore.recordSyncResult(true, msg)
        return Result.success(msg)
    }

    private fun isoTimestamp(ms: Long): String =
        SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss'Z'", Locale.US).apply {
            timeZone = TimeZone.getTimeZone("UTC")
        }.format(Date(ms))

    private fun SrsEntity.toDomain() = SrsState(
        cardId = cardId, ef = ef, ivl = ivl, reps = reps, lapses = lapses,
        due = due, last = last, flagColor = flagColor, suspended = suspended, buriedUntil = buriedUntil,
    )

    private fun SrsState.toEntity() = SrsEntity(
        cardId = cardId, ef = ef, ivl = ivl, reps = reps, lapses = lapses,
        due = due, last = last, flagColor = flagColor, suspended = suspended, buriedUntil = buriedUntil,
    )

    private fun SavedSetEntity.toDomain() = SavedReviewSet(
        id = id, name = name, boardGroup = boardGroup, subjectArea = subjectArea, topic = topic,
        includeMcq = includeMcq, includeOpen = includeOpen, includeVerified = includeVerified,
        includeSourceOnly = includeSourceOnly, includeWarned = includeWarned, bookmarksOnly = bookmarksOnly,
        createdAt = createdAt, lastUsedAt = lastUsedAt,
    )

    private fun SavedReviewSet.toEntity() = SavedSetEntity(
        id = id, name = name, boardGroup = boardGroup, subjectArea = subjectArea, topic = topic,
        includeMcq = includeMcq, includeOpen = includeOpen, includeVerified = includeVerified,
        includeSourceOnly = includeSourceOnly, includeWarned = includeWarned, bookmarksOnly = bookmarksOnly,
        createdAt = createdAt, lastUsedAt = lastUsedAt,
    )
}
