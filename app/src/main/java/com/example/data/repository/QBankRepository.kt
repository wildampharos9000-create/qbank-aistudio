package com.example.data.repository

import android.content.Context
import android.net.Uri
import android.provider.OpenableColumns
import com.example.data.local.AttemptLogEntity
import com.example.data.local.BookmarkEntity
import com.example.data.local.CardEditEntity
import com.example.data.local.CustomLectureDrillEntity
import com.example.data.local.DrillProgressEntity
import com.example.data.local.DrillSetEntity
import com.example.data.local.DrillStatEntity
import com.example.data.local.LectureDrillPrefEntity
import com.example.data.local.LectureDrillSourceEntity
import com.example.data.local.LectureDrillVersionEntity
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
import com.example.domain.ContentMode
import com.example.domain.CustomLectureDrill
import com.example.domain.DrillItemStat
import com.example.domain.DrillPack
import com.example.domain.DrillTier
import com.example.domain.LectureDrillPref
import com.example.domain.LectureDrillSource
import com.example.domain.LectureDrillVersion
import com.example.domain.LibraryGrouping
import com.example.domain.LocalContentImport
import com.example.domain.PaletteOption
import com.example.domain.PrimerNoteMeta
import com.example.domain.QBankRepoSyncEngine
import com.example.domain.QuestionCard
import com.example.domain.RecentEntry
import com.example.domain.SavedBrowserSearch
import com.example.domain.SavedDrillSet
import com.example.domain.SavedNoteSection
import com.example.domain.SavedReviewSet
import com.example.domain.SetupWizardEngine
import com.example.domain.SpacedRepetitionEngine
import com.example.domain.SrsState
import com.example.domain.StudyLoopResolver
import com.example.domain.StudyMode
import com.example.domain.SubjectBankMeta
import com.example.domain.ThemeMode
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.withContext
import org.json.JSONArray
import org.json.JSONObject
import java.io.File
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.TimeZone
import java.util.UUID

class QBankRepository(context: Context) {
    private val appContext: Context = context.applicationContext
    private val db: QBankDatabase = QBankDatabase.getInstance(context)
    private val dao: QBankDao = db.qbankDao()
    private val settingsStore = SettingsDataStore(context)
    private val contentSource = ContentSource(context)
    private val assetLoader = AssetBankLoader(context, contentSource)
    private val drillLoader = AssetDrillLoader(context, contentSource)
    private val syncClient = GitHubSyncClient()
    private val contentUpdater = ContentUpdater(context, syncClient)
    private val localImporter = LocalContentImporter(context, contentSource)
    private val figureRepository = FigureRepository(context, syncClient)

    val settingsFlow: Flow<AppSettings> = settingsStore.settingsFlow
    val savedSearchesFlow: Flow<List<SavedBrowserSearch>> = settingsStore.savedSearchesFlow
    val packsDoneFlow: Flow<Set<String>> = settingsStore.packsDoneFlow
    val lastPackFlow: Flow<String> = settingsStore.lastPackFlow
    val notePositionsFlow: Flow<Map<String, Float>> = settingsStore.notePositionsFlow
    val lastNotePathFlow: Flow<String> = settingsStore.lastNotePathFlow
    val savedSectionsFlow: Flow<List<SavedNoteSection>> = settingsStore.savedSectionsFlow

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

    val drillSetsFlow: Flow<List<SavedDrillSet>> = dao.observeDrillSets().map { list ->
        list.map { it.toDomain() }
    }

    val drillStatsFlow: Flow<Map<String, DrillItemStat>> = dao.observeDrillStats().map { list ->
        list.associate { it.statKey to it.toDomain() }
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

    suspend fun loadBankIndex(downloadedOnly: Boolean = false): Pair<Int, List<SubjectBankMeta>> =
        assetLoader.loadBankIndex(downloadedOnly)

    suspend fun loadAllQuestions(
        subjects: List<SubjectBankMeta>,
        downloadedOnly: Boolean = false,
    ): List<QuestionCard> = assetLoader.loadAllQuestions(subjects, downloadedOnly)

    suspend fun loadNotesIndex(downloadedOnly: Boolean = false): List<PrimerNoteMeta> {
        val rawNotes = assetLoader.loadNotesIndex(downloadedOnly)
        if (rawNotes.isEmpty()) return rawNotes
        val orderRaw = contentSource.readDownloadedText(QBankRepoSyncEngine.TOPIC_WEB_ORDER_REL_PATH)
        val topicWebOrder = QBankRepoSyncEngine.parseTopicWebOrderJson(orderRaw)
        val notes = LibraryGrouping.enrichNotesWithTopicWeb(rawNotes, topicWebOrder)
        val renamesRaw = contentSource.readDownloadedText(QBankRepoSyncEngine.TOPIC_WEB_RENAMES_REL_PATH)
        val renames = QBankRepoSyncEngine.parseTopicWebRenamesJson(renamesRaw)
        if (renames.isNotEmpty()) {
            runCatching { settingsStore.migrateRenamedNotePaths(renames, notes) }
        }
        return notes
    }

    /**
     * Parses `Topic Web Roadmap.md` (preferred) or per-group `<MODE> Topic Web.md` files
     * from downloaded content so the visual Topic Web Roadmap reflects the exact upstream
     * levels and planned/optional topics from `qbank` main.
     */
    suspend fun loadTopicWebEntries(
        notes: List<PrimerNoteMeta>,
        downloadedOnly: Boolean = false,
    ): List<LibraryGrouping.TopicWebRoadmapEntry> {
        val masterNote = notes.firstOrNull { n ->
            n.title.trim().equals("Topic Web Roadmap", ignoreCase = true) ||
                n.path.substringAfterLast('/').trim().equals("Topic Web Roadmap.md", ignoreCase = true)
        }
        if (masterNote != null) {
            val body = runCatching { assetLoader.loadNoteBody(masterNote.path, downloadedOnly) }.getOrDefault("")
            val parsed = LibraryGrouping.parseTopicWebRoadmapMarkdown(body)
            if (parsed.isNotEmpty()) return parsed
        }
        // Fallback: check downloaded notes/Topic Web Roadmap.md directly even if absent from index
        val directMaster = contentSource.readDownloadedText("notes/Topic Web Roadmap.md")
        if (!directMaster.isNullOrBlank()) {
            val parsed = LibraryGrouping.parseTopicWebRoadmapMarkdown(directMaster)
            if (parsed.isNotEmpty()) return parsed
        }
        // Fallback: merge per-group `<GROUP> Topic Web.md` files (indexed or direct downloaded)
        val combined = ArrayList<LibraryGrouping.TopicWebRoadmapEntry>()
        for (mode in listOf(StudyMode.MESL, StudyMode.PIPE, StudyMode.MDSP)) {
            val groupNote = notes.firstOrNull { n ->
                n.title.trim().equals("${mode.code} Topic Web", ignoreCase = true) ||
                    n.path.substringAfterLast('/').trim().equals("${mode.code} Topic Web.md", ignoreCase = true)
            }
            val body = if (groupNote != null) {
                runCatching { assetLoader.loadNoteBody(groupNote.path, downloadedOnly) }.getOrDefault("")
            } else {
                contentSource.readDownloadedText("notes/${mode.code} Topic Web.md")
                    ?: contentSource.readDownloadedText("notes/${mode.code}/${mode.code} Topic Web.md")
                    ?: ""
            }
            if (body.isNotBlank()) {
                combined.addAll(LibraryGrouping.parseTopicWebRoadmapMarkdown(body, defaultBoardGroup = mode.code))
            }
        }
        if (combined.isNotEmpty()) return combined

        // Final fallback: structured JSON under `topic_web/` if present
        for (candidate in listOf("topic_web/topics.json", "topic_web/roadmap.json", "topic_web/planned.json", "topic_web/web.json")) {
            val raw = contentSource.readDownloadedText(candidate)
            if (!raw.isNullOrBlank()) {
                val parsed = QBankRepoSyncEngine.parseTopicWebJsonFallback(raw)
                if (parsed.isNotEmpty()) return parsed
            }
        }
        return emptyList()
    }

    suspend fun loadNoteBody(relativePath: String, downloadedOnly: Boolean = false): String =
        assetLoader.loadNoteBody(relativePath, downloadedOnly)

    suspend fun loadTopicOutline(downloadedOnly: Boolean = false): String =
        assetLoader.loadTopicOutline(downloadedOnly)

    suspend fun loadDrillPacks(downloadedOnly: Boolean = false): List<DrillPack> =
        drillLoader.loadPacks(downloadedOnly)

    suspend fun loadWikiMaps(subjectHint: String = ""): Map<String, List<String>> = withContext(Dispatchers.IO) {
        val contentDir = File(appContext.filesDir, ContentSource.CONTENT_DIR_NAME)
        StudyLoopResolver.loadWikiMapsFromDir(contentDir, subjectHint)
    }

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
                answers = if (fields.has("answer")) {
                    if (newAns.isNotBlank()) listOf(newAns) else emptyList()
                } else card.answers,
                answerText = if (fields.has("answerText")) fields.optString("answerText", card.answerText) else card.answerText,
                subjectArea = if (fields.has("subjectArea")) fields.optString("subjectArea", card.subjectArea) else card.subjectArea,
                topic = if (fields.has("topic")) fields.optString("topic", card.topic) else card.topic,
                subtopic = if (fields.has("subtopic")) fields.optString("subtopic", card.subtopic) else card.subtopic,
                subsubtopic = if (fields.has("subsubtopic")) fields.optString("subsubtopic", card.subsubtopic) else card.subsubtopic,
                type = if (fields.has("type")) fields.optString("type", card.type) else card.type,
                myNotes = if (fields.has("myNotes")) fields.optString("myNotes", card.myNotes) else card.myNotes,
                correction = if (fields.has("correction")) fields.optString("correction", card.correction) else card.correction,
                basis = if (fields.has("basis")) fields.optString("basis", card.basis) else card.basis,
                flag = if (fields.has("flag")) fields.optString("flag", card.flag) else card.flag,
                status = if (fields.has("status")) fields.optString("status", card.status) else card.status,
                source = if (fields.has("source")) fields.optString("source", card.source) else card.source,
                edited = true,
            )
        } catch (_: Exception) {
            card
        }
    }

    private fun baseFieldValue(baseCard: QuestionCard, key: String): String = when (key) {
        "q" -> baseCard.q
        "A", "B", "C", "D" -> baseCard.choices[key].orEmpty()
        "answer" -> baseCard.answer
        "answerText" -> baseCard.answerText
        "subjectArea" -> baseCard.subjectArea
        "topic" -> baseCard.topic
        "subtopic" -> baseCard.subtopic
        "subsubtopic" -> baseCard.subsubtopic
        "type" -> baseCard.type
        "myNotes" -> baseCard.myNotes
        "correction" -> baseCard.correction
        "basis" -> baseCard.basis
        "flag" -> baseCard.flag
        "status" -> baseCard.status
        "source" -> baseCard.source
        else -> ""
    }

    private fun buildMergedEditEntity(
        baseCard: QuestionCard,
        updatedFields: Map<String, String>,
        existing: CardEditEntity?,
    ): CardEditEntity? {
        val fieldsJson = existing?.let { runCatching { JSONObject(it.fieldsJson) }.getOrNull() } ?: JSONObject()
        val originalJson = existing?.let { runCatching { JSONObject(it.originalJson) }.getOrNull() } ?: JSONObject()
        for ((k, newVal) in updatedFields) {
            val orig = baseFieldValue(baseCard, k)
            if (newVal == orig) {
                fieldsJson.remove(k)
                originalJson.remove(k)
            } else {
                fieldsJson.put(k, newVal)
                originalJson.put(k, orig)
            }
        }
        return if (fieldsJson.length() == 0) {
            null
        } else {
            CardEditEntity(
                cardId = baseCard.id,
                fieldsJson = fieldsJson.toString(),
                originalJson = originalJson.toString(),
                updatedAt = System.currentTimeMillis(),
            )
        }
    }

    suspend fun saveSrs(state: SrsState) {
        dao.upsertSrs(state.toEntity())
    }

    suspend fun restoreSrs(cardId: String, previous: SrsState?) {
        if (previous == null) dao.deleteSrs(cardId)
        else dao.upsertSrs(previous.toEntity())
    }

    suspend fun saveAllSrs(states: List<SrsState>) {
        if (states.isEmpty()) return
        dao.upsertAllSrs(states.map { it.toEntity() })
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

    suspend fun deleteLatestAttempt(cardId: String) {
        dao.deleteLatestAttempt(cardId)
    }

    suspend fun toggleBookmark(cardId: String, currentlyBookmarked: Boolean) {
        if (currentlyBookmarked) dao.deleteBookmark(cardId)
        else dao.insertBookmark(BookmarkEntity(cardId = cardId))
    }

    suspend fun setBookmarksBulk(cardIds: List<String>, bookmarked: Boolean) {
        if (cardIds.isEmpty()) return
        if (bookmarked) {
            val now = System.currentTimeMillis()
            dao.insertBookmarks(cardIds.map { BookmarkEntity(cardId = it, createdAt = now) })
        } else {
            cardIds.chunked(400).forEach { dao.deleteBookmarks(it) }
        }
    }

    suspend fun saveUserNote(cardId: String, text: String) {
        val trimmed = text.trim()
        if (trimmed.isEmpty()) dao.deleteUserNote(cardId)
        else dao.upsertUserNote(UserNoteEntity(cardId = cardId, noteText = trimmed))
    }

    suspend fun saveCardEdit(baseCard: QuestionCard, updatedFields: Map<String, String>) {
        val existing = dao.getCardEditById(baseCard.id)
        val merged = buildMergedEditEntity(baseCard, updatedFields, existing)
        if (merged == null) {
            dao.deleteCardEdit(baseCard.id)
        } else {
            dao.upsertCardEdit(merged)
        }
    }

    /** Applies partial field updates across many cards via the card-edit overlay in one batch. */
    suspend fun saveCardEditsBulk(edits: List<Pair<QuestionCard, Map<String, String>>>): Int {
        if (edits.isEmpty()) return 0
        val existingMap = dao.getAllCardEditsOnce().associateBy { it.cardId }
        val toUpsert = mutableListOf<CardEditEntity>()
        val toDelete = mutableListOf<String>()
        for ((baseCard, updatedFields) in edits) {
            if (updatedFields.isEmpty()) continue
            val merged = buildMergedEditEntity(baseCard, updatedFields, existingMap[baseCard.id])
            if (merged == null) toDelete.add(baseCard.id) else toUpsert.add(merged)
        }
        dao.applyCardEditsBatch(toUpsert, toDelete)
        return toUpsert.size + toDelete.size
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

    suspend fun saveDrillSet(set: SavedDrillSet) {
        dao.upsertDrillSet(set.toEntity())
    }

    suspend fun deleteDrillSet(id: String) {
        dao.deleteDrillSet(id)
    }

    suspend fun recordDrillStat(statKey: String, ok: Boolean) {
        val prev = dao.getDrillStat(statKey)
        val updated = DrillStatEntity(
            statKey = statKey,
            seen = (prev?.seen ?: 0) + 1,
            right = (prev?.right ?: 0) + if (ok) 1 else 0,
            lastOk = ok,
            lastAt = System.currentTimeMillis(),
        )
        dao.upsertDrillStat(updated)
    }

    suspend fun saveBrowserSearch(entry: SavedBrowserSearch) = settingsStore.saveBrowserSearch(entry)
    suspend fun deleteBrowserSearch(id: String) = settingsStore.deleteBrowserSearch(id)
    suspend fun togglePackDone(path: String): Boolean = settingsStore.togglePackDone(path)
    suspend fun setLastPack(path: String) = settingsStore.setLastPack(path)
    suspend fun setLastNotePath(path: String) = settingsStore.setLastNotePath(path)
    suspend fun saveNotePosition(path: String, fraction: Float) = settingsStore.saveNotePosition(path, fraction)
    suspend fun toggleSavedSection(section: SavedNoteSection): Boolean = settingsStore.toggleSavedSection(section)
    suspend fun removeSavedSection(key: String) = settingsStore.removeSavedSection(key)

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
        dao.clearAllDrillStats()
        dao.clearRecentItems()
    }

    suspend fun performFreshStartReset(
        options: SetupWizardEngine.FreshStartOptions = SetupWizardEngine.FreshStartOptions(),
        epoch: Int = SetupWizardEngine.CURRENT_FRESH_START_EPOCH,
    ) {
        if (options.clearProgress) {
            resetAllProgress()
        }
        if (options.clearSavedSets) {
            dao.clearSavedSets()
            dao.clearDrillSets()
        }
        if (options.clearCardEdits) {
            dao.clearCardEdits()
        }
        if (options.clearDownloadedContent) {
            contentUpdater.clearDownloadedContent()
            figureRepository.clearCache()
        }
        settingsStore.resetForFreshStart(
            epoch = epoch,
            clearPreferences = options.clearPreferences,
            clearProgressState = options.clearProgress,
        )
    }

    suspend fun hasAnyUserStudyData(): Boolean =
        dao.getAllSrsOnce().isNotEmpty() ||
            dao.getAllBookmarksOnce().isNotEmpty() ||
            dao.getAllCardEditsOnce().isNotEmpty() ||
            dao.getAllUserNotesOnce().isNotEmpty() ||
            dao.getAllSavedSetsOnce().isNotEmpty() ||
            dao.getAllDrillSetsOnce().isNotEmpty()

    suspend fun setFreshStartEpoch(epoch: Int) = settingsStore.setFreshStartEpoch(epoch)

    // Settings
    suspend fun setThemeMode(mode: ThemeMode) = settingsStore.setThemeMode(mode)
    suspend fun setStudyMode(mode: StudyMode) = settingsStore.setStudyMode(mode)
    suspend fun setPalette(palette: PaletteOption) = settingsStore.setPalette(palette)
    suspend fun setPaletteForMode(mode: StudyMode, palette: PaletteOption) =
        settingsStore.setPaletteForMode(mode, palette)
    suspend fun setShuffleOptions(enabled: Boolean) = settingsStore.setShuffleOptions(enabled)
    suspend fun reshuffleSeed() = settingsStore.reshuffleSeed()
    suspend fun setNewPerDay(count: Int) = settingsStore.setNewPerDay(count)
    suspend fun setReaderFontStep(step: Int) = settingsStore.setReaderFontStep(step)
    suspend fun setReaderSerif(serif: Boolean) = settingsStore.setReaderSerif(serif)
    suspend fun setSetupCompleted(completed: Boolean) = settingsStore.setSetupCompleted(completed)
    suspend fun setContentMode(mode: ContentMode) = settingsStore.setContentMode(mode)
    suspend fun setTourCompleted(completed: Boolean) = settingsStore.setTourCompleted(completed)
    suspend fun saveGitHubConfig(owner: String, repo: String, token: String) =
        settingsStore.saveGitHubConfig(owner, repo, token)
    suspend fun setGitHubUploadEnabled(enabled: Boolean) =
        settingsStore.setGitHubUploadEnabled(enabled)
    suspend fun clearGitHubToken() = settingsStore.clearGitHubToken()
    suspend fun saveContentSourceConfig(owner: String, repo: String, branch: String) =
        settingsStore.saveContentSourceConfig(owner, repo, branch)
    suspend fun saveContentConnection(owner: String, repo: String, branch: String, token: String?) =
        settingsStore.saveContentConnection(owner, repo, branch, token)
    suspend fun setContentUpdateReady(ready: Boolean) = settingsStore.setContentUpdateReady(ready)
    fun hasDownloadedContent(): Boolean = contentSource.hasDownloadedContent()

    suspend fun checkForContentUpdates(
        onProgress: (String) -> Unit = {},
    ): ContentUpdateResult {
        val cfg = settingsStore.settingsFlow.first()
        val result = contentUpdater.checkAndDownload(
            owner = cfg.contentOwner,
            repo = cfg.contentRepo,
            branch = cfg.contentBranch,
            token = cfg.ghToken,
            onProgress = onProgress,
        )
        when (result) {
            is ContentUpdateResult.UpToDate ->
                settingsStore.recordContentCheck("Up to date", updateReady = null)
            is ContentUpdateResult.Updated -> {
                val base = result.detailMessage.ifBlank {
                    "Downloaded ${result.downloadedCount} updated file${if (result.downloadedCount == 1) "" else "s"}"
                }
                settingsStore.recordContentCheck("$base — ready to apply", updateReady = true)
            }
            is ContentUpdateResult.Failed ->
                settingsStore.recordContentCheck(result.message, updateReady = null)
        }
        return result
    }

    suspend fun clearImportedContent(): Boolean {
        val ok = contentUpdater.clearDownloadedContent()
        if (ok) {
            figureRepository.clearCache()
            settingsStore.recordContentCheck("Content cleared — empty slate active", updateReady = false)
        }
        return ok
    }

    suspend fun importLocalCardFiles(
        uris: List<Uri>,
        onProgress: (String) -> Unit,
        downloadedOnly: Boolean = false,
    ): LocalContentImport.Outcome {
        val outcome = localImporter.importCardJsonUris(uris, onProgress, downloadedOnly)
        if (outcome is LocalContentImport.Outcome.Success) {
            settingsStore.recordContentCheck(outcome.summaryMessage, updateReady = true)
        }
        return outcome
    }

    suspend fun importLocalNoteFiles(
        uris: List<Uri>,
        onProgress: (String) -> Unit,
        downloadedOnly: Boolean = false,
    ): LocalContentImport.Outcome {
        val outcome = localImporter.importNoteUris(uris, onProgress, downloadedOnly)
        if (outcome is LocalContentImport.Outcome.Success) {
            settingsStore.recordContentCheck(outcome.summaryMessage, updateReady = true)
        }
        return outcome
    }

    suspend fun importLocalWorkbookFiles(
        uris: List<Uri>,
        onProgress: (String) -> Unit,
        downloadedOnly: Boolean = false,
    ): LocalContentImport.Outcome {
        val outcome = localImporter.importWorkbookUris(uris, onProgress, downloadedOnly)
        if (outcome is LocalContentImport.Outcome.Success) {
            settingsStore.recordContentCheck(outcome.summaryMessage, updateReady = true)
        }
        return outcome
    }

    suspend fun loadFigure(folder: String, file: String, reqWidthPx: Int): FigureLoadResult {
        val cfg = settingsStore.settingsFlow.first()
        val useContentSource = cfg.contentOwner.isNotBlank() && cfg.contentRepo.isNotBlank()
        val targetOwner = if (useContentSource) cfg.contentOwner else cfg.ghOwner
        val targetRepo = if (useContentSource) cfg.contentRepo else cfg.ghRepo
        val targetBranch = if (useContentSource) cfg.contentBranch else "main"
        return figureRepository.loadFigure(
            folder = folder,
            file = file,
            owner = targetOwner,
            repo = targetRepo,
            branch = targetBranch,
            token = cfg.ghToken,
            reqWidthPx = reqWidthPx,
        )
    }

    suspend fun decodeFigureForZoom(file: java.io.File, maxWidthPx: Int): android.graphics.Bitmap? =
        figureRepository.decodeFullForZoom(file, maxWidthPx)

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
            put("tagChanges", JSONArray())
        }.toString(2)
    }

    suspend fun importPhoneSyncJson(jsonText: String): Result<String> {
        val format = com.example.domain.SyncMergeEngine.detectFormat(jsonText)
        if (format.isEmpty()) {
            return Result.failure(IllegalArgumentException("Unrecognized sync JSON. Expected phone-progress or phone-edits."))
        }
        return when (format) {
            "qbank-phone-progress/1" -> applyPhoneProgressJson(jsonText).map { count ->
                if (count == 0) "Progress JSON was already up to date."
                else "Imported SRS progress for $count card${if (count == 1) "" else "s"}."
            }
            "qbank-phone-edits/1" -> applyPhoneEditsJson(jsonText).map { res ->
                if (res.totalApplied == 0) {
                    "Edits JSON had no new changes to apply."
                } else {
                    buildList {
                        if (res.editsCount > 0) add("${res.editsCount} card edit(s)")
                        if (res.cardsFlaggedOrSuspendedCount > 0) add("${res.cardsFlaggedOrSuspendedCount} flag/suspend(s)")
                        if (res.notesCount > 0) add("${res.notesCount} note(s)")
                        if (res.starredCount > 0) add("${res.starredCount} star(s)")
                    }.joinToString(", ", prefix = "Imported ") + "."
                }
            }
            else -> Result.failure(IllegalArgumentException("Unsupported sync format: $format"))
        }
    }

    suspend fun importPhoneSyncFromGitHub(): Result<String> {
        val cfg = settingsStore.settingsFlow.first()
        val owner = cfg.contentOwner.trim().ifEmpty { cfg.ghOwner.trim() }
        val repo = cfg.contentRepo.trim().ifEmpty { cfg.ghRepo.trim() }
        val branch = cfg.contentBranch.trim().ifEmpty { com.example.domain.ContentUpdateEngine.DEFAULT_CONTENT_BRANCH }
        if (owner.isEmpty() || repo.isEmpty()) {
            return Result.failure(IllegalStateException("Configure a GitHub content or sync repository first."))
        }

        val progResp = syncClient.downloadRawFile(
            owner = owner,
            repo = repo,
            branch = branch,
            path = "sync/phone-progress.json",
            token = cfg.ghToken,
        )
        val editsResp = syncClient.downloadRawFile(
            owner = owner,
            repo = repo,
            branch = branch,
            path = "sync/phone-edits.json",
            token = cfg.ghToken,
        )

        if (progResp.isFailure && editsResp.isFailure) {
            val msg = progResp.exceptionOrNull()?.message ?: editsResp.exceptionOrNull()?.message ?: "Could not fetch sync files."
            return Result.failure(IllegalStateException(msg))
        }

        val parts = ArrayList<String>()
        if (progResp.isSuccess) {
            val text = progResp.getOrThrow().toString(Charsets.UTF_8)
            val count = applyPhoneProgressJson(text).getOrElse {
                return Result.failure(it)
            }
            parts.add("$count SRS card(s)")
        }
        if (editsResp.isSuccess) {
            val text = editsResp.getOrThrow().toString(Charsets.UTF_8)
            val res = applyPhoneEditsJson(text).getOrElse {
                return Result.failure(it)
            }
            if (res.editsCount > 0) parts.add("${res.editsCount} edit(s)")
            if (res.cardsFlaggedOrSuspendedCount > 0) parts.add("${res.cardsFlaggedOrSuspendedCount} flag/suspend(s)")
            if (res.notesCount > 0) parts.add("${res.notesCount} note(s)")
            if (res.starredCount > 0) parts.add("${res.starredCount} star(s)")
        }

        val summary = if (parts.isEmpty()) {
            "Synced with $owner/$repo: already up to date."
        } else {
            "Merged from $owner/$repo: ${parts.joinToString(", ")}."
        }
        return Result.success(summary)
    }

    private suspend fun applyPhoneProgressJson(jsonText: String): Result<Int> {
        val existingSrs = dao.getAllSrsOnce().associateBy { it.cardId }
        val merged = com.example.domain.SyncMergeEngine.mergePhoneProgress(jsonText, existingSrs)
            .getOrElse { return Result.failure(it) }
        if (merged.mergedSrs.isNotEmpty()) {
            dao.upsertAllSrs(merged.mergedSrs)
        }
        return Result.success(merged.importedCount)
    }

    private suspend fun applyPhoneEditsJson(jsonText: String): Result<com.example.domain.SyncMergeEngine.EditsMergeResult> {
        val existingSrs = dao.getAllSrsOnce().associateBy { it.cardId }
        val existingEdits = dao.getAllCardEditsOnce().associateBy { it.cardId }
        val existingNotes = dao.getAllUserNotesOnce().associateBy { it.cardId }
        val existingBookmarks = dao.getAllBookmarksOnce().mapTo(HashSet()) { it.cardId }
        val merged = com.example.domain.SyncMergeEngine.mergePhoneEdits(
            jsonText = jsonText,
            existingSrs = existingSrs,
            existingEdits = existingEdits,
            existingNotes = existingNotes,
            existingBookmarks = existingBookmarks,
        ).getOrElse { return Result.failure(it) }

        if (merged.cardEditUpserts.isNotEmpty()) {
            dao.upsertAllCardEdits(merged.cardEditUpserts)
        }
        if (merged.srsUpdates.isNotEmpty()) {
            dao.upsertAllSrs(merged.srsUpdates)
        }
        if (merged.newBookmarks.isNotEmpty()) {
            dao.insertBookmarks(merged.newBookmarks)
        }
        for (note in merged.noteUpserts) {
            dao.upsertUserNote(note)
        }
        return Result.success(merged)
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
        val blockReason = QBankRepoSyncEngine.validateUploadAllowed(
            uploadEnabled = cfg.ghUploadEnabled,
            owner = cfg.ghOwner,
            repo = cfg.ghRepo,
            token = cfg.ghToken,
        )
        if (blockReason != null) {
            settingsStore.recordSyncResult(false, blockReason)
            return Result.failure(IllegalStateException(blockReason))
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

    private fun decodeStringList(json: String?): List<String>? {
        if (json.isNullOrBlank()) return null
        return try {
            val arr = JSONArray(json)
            buildList(arr.length()) {
                for (i in 0 until arr.length()) add(arr.optString(i))
            }
        } catch (_: Exception) {
            null
        }
    }

    private fun encodeStringList(list: List<String>?): String? {
        if (list == null) return null
        val arr = JSONArray()
        for (item in list) arr.put(item)
        return arr.toString()
    }

    private fun decodeBooleanMap(json: String?): Map<String, Boolean> {
        if (json.isNullOrBlank()) return emptyMap()
        return try {
            val obj = JSONObject(json)
            val out = LinkedHashMap<String, Boolean>()
            val keys = obj.keys()
            while (keys.hasNext()) {
                val k = keys.next()
                out[k] = obj.optBoolean(k, false)
            }
            out
        } catch (_: Exception) {
            emptyMap()
        }
    }

    private fun encodeBooleanMap(map: Map<String, Boolean>): String? {
        if (map.isEmpty()) return null
        val obj = JSONObject()
        for ((k, v) in map) obj.put(k, v)
        return obj.toString()
    }

    private fun SavedSetEntity.toDomain() = SavedReviewSet(
        id = id,
        name = name,
        boardGroup = boardGroup,
        subjectArea = subjectArea,
        topic = topic,
        includeMcq = includeMcq,
        includeOpen = includeOpen,
        includeVerified = includeVerified,
        includeSourceOnly = includeSourceOnly,
        includeWarned = includeWarned,
        bookmarksOnly = bookmarksOnly,
        createdAt = createdAt,
        lastUsedAt = lastUsedAt,
        cardIds = decodeStringList(cardIdsJson),
        taxSel = decodeStringList(taxSelJson).orEmpty(),
        mistakesOnly = mistakesOnly,
        maxNew = maxNew,
        maxRev = maxRev,
        runQueue = decodeStringList(runQueueJson).orEmpty(),
        runIndex = runIndex,
        runResults = decodeBooleanMap(runResultsJson),
    )

    private fun SavedReviewSet.toEntity() = SavedSetEntity(
        id = id,
        name = name,
        boardGroup = boardGroup,
        subjectArea = subjectArea,
        topic = topic,
        includeMcq = includeMcq,
        includeOpen = includeOpen,
        includeVerified = includeVerified,
        includeSourceOnly = includeSourceOnly,
        includeWarned = includeWarned,
        bookmarksOnly = bookmarksOnly,
        createdAt = createdAt,
        lastUsedAt = lastUsedAt,
        cardIdsJson = encodeStringList(cardIds),
        taxSelJson = if (taxSel.isEmpty()) null else encodeStringList(taxSel),
        mistakesOnly = mistakesOnly,
        maxNew = maxNew,
        maxRev = maxRev,
        runQueueJson = if (runQueue.isEmpty()) null else encodeStringList(runQueue),
        runIndex = runIndex,
        runResultsJson = encodeBooleanMap(runResults),
    )

    private fun DrillSetEntity.toDomain() = SavedDrillSet(
        id = id,
        name = name,
        tier = DrillTier.fromKey(tier) ?: DrillTier.EASY,
        count = count,
        topicIds = decodeStringList(topicIdsJson).orEmpty(),
        createdAt = createdAt,
        updatedAt = updatedAt,
        runQueue = decodeStringList(runQueueJson).orEmpty(),
        runIndex = runIndex,
    )

    private fun SavedDrillSet.toEntity() = DrillSetEntity(
        id = id,
        name = name,
        tier = tier.key,
        count = count,
        topicIdsJson = encodeStringList(topicIds) ?: "[]",
        createdAt = createdAt,
        updatedAt = updatedAt,
        runQueueJson = if (runQueue.isEmpty()) null else encodeStringList(runQueue),
        runIndex = runIndex,
    )

    private fun DrillStatEntity.toDomain() = DrillItemStat(
        statKey = statKey,
        seen = seen,
        right = right,
        lastOk = lastOk,
        lastAt = lastAt,
    )

    // --- Lecture Drill Customization, Sources, Version History & Custom Lecture Drills ---

    val lectureDrillSourcesFlow: Flow<List<LectureDrillSource>> =
        dao.observeAllLectureDrillSources().map { list -> list.map { it.toDomain() } }

    val lectureDrillVersionsFlow: Flow<List<LectureDrillVersion>> =
        dao.observeAllLectureDrillVersions().map { list -> list.map { it.toDomain() } }

    val lectureDrillPrefsFlow: Flow<Map<String, LectureDrillPref>> =
        dao.observeAllLectureDrillPrefs().map { list -> list.associate { it.baseDrillId to it.toDomain() } }

    val customLectureDrillsFlow: Flow<List<CustomLectureDrill>> =
        dao.observeCustomLectureDrills().map { list -> list.map { it.toDomain() } }

    suspend fun attachLectureDrillFiles(
        drillKey: String,
        uris: List<Uri>,
    ): List<LectureDrillSource> = withContext(Dispatchers.IO) {
        val safeFolder = drillKey.replace(Regex("[^A-Za-z0-9._-]"), "_").take(48).ifBlank { "custom" }
        val targetDir = File(appContext.filesDir, "lecture_drill_uploads/$safeFolder").apply { mkdirs() }
        val resolver = appContext.contentResolver
        val added = mutableListOf<LectureDrillSource>()

        for (uri in uris) {
            val (displayName, reportedSize) = queryUriMeta(uri)
            val mime = resolver.getType(uri)?.takeIf { it.isNotBlank() }
                ?: guessMimeFromName(displayName)
            val id = "src_${UUID.randomUUID().toString().take(12)}"
            val safeName = displayName.replace(Regex("[^A-Za-z0-9._ -]"), "_").take(80).ifBlank { "attachment" }
            val destFile = File(targetDir, "${id}_$safeName")

            try {
                resolver.openInputStream(uri)?.use { input ->
                    destFile.outputStream().use { output ->
                        input.copyTo(output)
                    }
                } ?: continue
                val actualSize = destFile.length().takeIf { it > 0L } ?: reportedSize
                val src = LectureDrillSource(
                    id = id,
                    drillKey = drillKey,
                    displayName = displayName,
                    mimeType = mime,
                    localPath = destFile.absolutePath,
                    sizeBytes = actualSize,
                    enabled = true,
                    createdAt = System.currentTimeMillis(),
                )
                dao.upsertLectureDrillSource(src.toEntity())
                added += src
            } catch (_: Exception) {
                runCatching { destFile.delete() }
            }
        }
        added
    }

    suspend fun setLectureDrillSourceEnabled(sourceId: String, enabled: Boolean) {
        dao.setLectureDrillSourceEnabled(sourceId, enabled)
    }

    suspend fun deleteLectureDrillSource(source: LectureDrillSource) {
        dao.deleteLectureDrillSource(source.id)
        withContext(Dispatchers.IO) {
            runCatching { File(source.localPath).delete() }
        }
    }

    suspend fun getLectureDrillVersionsForBase(baseDrillId: String): List<LectureDrillVersion> =
        dao.getLectureDrillVersionsForBase(baseDrillId).map { it.toDomain() }

    suspend fun saveAndActivateLectureDrillVersion(version: LectureDrillVersion) {
        val pref = LectureDrillPrefEntity(
            baseDrillId = version.baseDrillId,
            useBasePack = version.useBasePack,
            activeVersionId = version.versionId,
            updatedAt = System.currentTimeMillis(),
        )
        dao.saveAndActivateLectureDrillVersion(version.toEntity(), pref)
    }

    suspend fun revertLectureDrillToBase(baseDrillId: String) {
        dao.deactivateAllVersionsForBase(baseDrillId)
        dao.upsertLectureDrillPref(
            LectureDrillPrefEntity(
                baseDrillId = baseDrillId,
                useBasePack = true,
                activeVersionId = null,
                updatedAt = System.currentTimeMillis(),
            ),
        )
    }

    suspend fun activateExistingLectureDrillVersion(baseDrillId: String, versionId: String, useBasePack: Boolean = true) {
        dao.activateVersionForBase(baseDrillId, versionId)
        dao.upsertLectureDrillPref(
            LectureDrillPrefEntity(
                baseDrillId = baseDrillId,
                useBasePack = useBasePack,
                activeVersionId = versionId,
                updatedAt = System.currentTimeMillis(),
            ),
        )
    }

    suspend fun saveLectureDrillPref(pref: LectureDrillPref) {
        dao.upsertLectureDrillPref(
            LectureDrillPrefEntity(
                baseDrillId = pref.baseDrillId,
                useBasePack = pref.useBasePack,
                activeVersionId = pref.activeVersionId,
                updatedAt = pref.updatedAt,
            ),
        )
    }

    suspend fun saveCustomLectureDrill(drill: CustomLectureDrill) {
        dao.upsertCustomLectureDrill(drill.toEntity())
    }

    suspend fun renameCustomLectureDrill(id: String, newTitle: String) {
        dao.renameCustomLectureDrill(id, newTitle.trim(), System.currentTimeMillis())
    }

    suspend fun deleteCustomLectureDrill(id: String) {
        dao.deleteCustomLectureDrill(id)
    }

    private fun queryUriMeta(uri: Uri): Pair<String, Long> {
        var name = uri.lastPathSegment?.substringAfterLast('/')?.ifBlank { null } ?: "file"
        var size = 0L
        runCatching {
            appContext.contentResolver.query(uri, null, null, null, null)?.use { cursor ->
                if (cursor.moveToFirst()) {
                    val nameIdx = cursor.getColumnIndex(OpenableColumns.DISPLAY_NAME)
                    if (nameIdx >= 0) {
                        val queried = cursor.getString(nameIdx)
                        if (!queried.isNullOrBlank()) name = queried
                    }
                    val sizeIdx = cursor.getColumnIndex(OpenableColumns.SIZE)
                    if (sizeIdx >= 0 && !cursor.isNull(sizeIdx)) {
                        size = cursor.getLong(sizeIdx)
                    }
                }
            }
        }
        return name to size
    }

    private fun guessMimeFromName(name: String): String {
        val ext = name.substringAfterLast('.', "").lowercase(Locale.ROOT)
        return when (ext) {
            "pdf" -> "application/pdf"
            "png" -> "image/png"
            "jpg", "jpeg" -> "image/jpeg"
            "webp" -> "image/webp"
            "md", "markdown" -> "text/markdown"
            "txt" -> "text/plain"
            "csv" -> "text/csv"
            "json" -> "application/json"
            "pptx" -> "application/vnd.openxmlformats-officedocument.presentationml.presentation"
            "ppt" -> "application/vnd.ms-powerpoint"
            "docx" -> "application/vnd.openxmlformats-officedocument.wordprocessingml.document"
            "doc" -> "application/msword"
            else -> "application/octet-stream"
        }
    }

    private fun LectureDrillSourceEntity.toDomain() = LectureDrillSource(
        id = id,
        drillKey = drillKey,
        displayName = displayName,
        mimeType = mimeType,
        localPath = localPath,
        sizeBytes = sizeBytes,
        enabled = enabled,
        createdAt = createdAt,
    )

    private fun LectureDrillSource.toEntity() = LectureDrillSourceEntity(
        id = id,
        drillKey = drillKey,
        displayName = displayName,
        mimeType = mimeType,
        localPath = localPath,
        sizeBytes = sizeBytes,
        enabled = enabled,
        createdAt = createdAt,
    )

    private fun LectureDrillVersionEntity.toDomain() = LectureDrillVersion(
        versionId = versionId,
        baseDrillId = baseDrillId,
        sourceSignature = sourceSignature,
        useBasePack = useBasePack,
        enabledSourceIds = decodeStringList(enabledSourceIdsJson).orEmpty(),
        drillJson = drillJson,
        promptUsed = promptUsed,
        title = title,
        createdAt = createdAt,
        isActive = isActive,
    )

    private fun LectureDrillVersion.toEntity() = LectureDrillVersionEntity(
        versionId = versionId,
        baseDrillId = baseDrillId,
        sourceSignature = sourceSignature,
        useBasePack = useBasePack,
        enabledSourceIdsJson = encodeStringList(enabledSourceIds) ?: "[]",
        drillJson = drillJson,
        promptUsed = promptUsed,
        title = title,
        createdAt = createdAt,
        isActive = isActive,
    )

    private fun LectureDrillPrefEntity.toDomain() = LectureDrillPref(
        baseDrillId = baseDrillId,
        useBasePack = useBasePack,
        activeVersionId = activeVersionId,
        updatedAt = updatedAt,
    )

    private fun CustomLectureDrillEntity.toDomain() = CustomLectureDrill(
        id = id,
        title = title,
        subject = subject,
        boardGroup = boardGroup,
        drillJson = drillJson,
        sourceUploadIds = decodeStringList(sourceUploadIdsJson).orEmpty(),
        originBaseDrillId = originBaseDrillId,
        promptUsed = promptUsed,
        createdAt = createdAt,
        updatedAt = updatedAt,
    )

    private fun CustomLectureDrill.toEntity() = CustomLectureDrillEntity(
        id = id,
        title = title,
        subject = subject,
        boardGroup = boardGroup,
        drillJson = drillJson,
        sourceUploadIdsJson = encodeStringList(sourceUploadIds) ?: "[]",
        originBaseDrillId = originBaseDrillId,
        promptUsed = promptUsed,
        createdAt = createdAt,
        updatedAt = updatedAt,
    )
}

