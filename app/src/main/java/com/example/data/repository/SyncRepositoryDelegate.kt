package com.example.data.repository

import com.example.data.local.QBankDao
import com.example.data.local.SettingsDataStore
import com.example.data.remote.GitHubHttpException
import com.example.data.remote.GitHubSyncClient
import com.example.domain.ContentUpdateEngine
import com.example.domain.QBankRepoSyncEngine
import com.example.domain.SyncMergeEngine
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.withContext
import org.json.JSONObject
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.TimeZone

/**
 * Handles JSON export, file/GitHub import, and dev-guarded GitHub uploads for Masterbank Edits,
 * Card Study State, and legacy phone sync formats. Extracted from [QBankRepository].
 */
internal class SyncRepositoryDelegate(
    private val dao: QBankDao,
    private val settingsStore: SettingsDataStore,
    private val syncClient: GitHubSyncClient,
) {

    suspend fun buildMasterbankEditsJson(): String = withContext(Dispatchers.IO) {
        val edits = dao.getAllCardEditsOnce()
        val tagChanges = dao.getAllTagChangesOnce()
        SyncMergeEngine.buildMasterbankEditsJson(
            edits = edits,
            tagChanges = tagChanges,
        )
    }

    suspend fun buildStudyStateJson(): String = withContext(Dispatchers.IO) {
        val srs = dao.getAllSrsOnce()
        val notes = dao.getAllUserNotesOnce()
        val bookmarks = dao.getAllBookmarksOnce()
        val attempts = dao.getAllAttemptLogsOnce()
        val reviewSets = dao.getAllSavedSetsOnce()
        val drillProgress = dao.getAllDrillProgressOnce()
        val packsDone = settingsStore.packsDoneFlow.first()
        val notesPos = settingsStore.notePositionsFlow.first()
        SyncMergeEngine.buildStudyStateJson(
            srs = srs,
            notes = notes,
            bookmarks = bookmarks,
            attempts = attempts,
            reviewSets = reviewSets,
            drillProgress = drillProgress,
            packsDone = packsDone,
            notesPos = notesPos,
        )
    }

    suspend fun buildPhoneEditsJson(): String = withContext(Dispatchers.IO) {
        val edits = dao.getAllCardEditsOnce()
        val srs = dao.getAllSrsOnce()
        val notes = dao.getAllUserNotesOnce()
        val bookmarks = dao.getAllBookmarksOnce()
        val tagChanges = dao.getAllTagChangesOnce()
        SyncMergeEngine.buildLegacyPhoneEditsJson(
            edits = edits,
            srs = srs,
            notes = notes,
            bookmarks = bookmarks,
            tagChanges = tagChanges,
        )
    }

    suspend fun buildPhoneProgressJson(): String = withContext(Dispatchers.IO) {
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
        JSONObject().apply {
            put("format", SyncMergeEngine.FORMAT_PHONE_PROGRESS)
            put("exportedAt", isoTimestamp(System.currentTimeMillis()))
            put("srs", progressObj)
        }.toString(2)
    }

    suspend fun importPhoneSyncJson(jsonText: String): Result<String> {
        val format = SyncMergeEngine.detectFormat(jsonText)
        if (format.isEmpty()) {
            return Result.failure(IllegalArgumentException("Unrecognized sync JSON. Expected masterbank edits, study state, or phone-progress/edits."))
        }
        return when (format) {
            SyncMergeEngine.FORMAT_PHONE_PROGRESS -> applyPhoneProgressJson(jsonText).map { count ->
                if (count == 0) "Progress JSON was already up to date."
                else "Imported SRS progress for $count card${if (count == 1) "" else "s"}."
            }
            SyncMergeEngine.FORMAT_MASTERBANK_EDITS -> applyPhoneEditsJson(jsonText).map { res ->
                if (res.editsCount == 0 && res.tagChangesCount == 0) {
                    "Masterbank edits JSON had no new changes."
                } else {
                    buildList {
                        if (res.editsCount > 0) add("${res.editsCount} card edit(s)")
                        if (res.tagChangesCount > 0) add("${res.tagChangesCount} tag change(s)")
                    }.joinToString(", ", prefix = "Imported ") + "."
                }
            }
            SyncMergeEngine.FORMAT_STUDY_STATE -> {
                val progCount = applyPhoneProgressJson(jsonText).getOrElse { return Result.failure(it) }
                val editsRes = applyPhoneEditsJson(jsonText).getOrElse { return Result.failure(it) }
                val extrasRes = applyStudyStateExtrasJson(jsonText).getOrElse { return Result.failure(it) }
                val parts = buildList {
                    if (editsRes.cardsFlaggedOrSuspendedCount > 0) add("${editsRes.cardsFlaggedOrSuspendedCount} flag/suspend(s)")
                    if (editsRes.notesCount > 0) add("${editsRes.notesCount} note(s)")
                    if (editsRes.starredCount > 0) add("${editsRes.starredCount} star(s)")
                    if (progCount > 0) add("$progCount SRS card(s)")
                    if (extrasRes.attemptsCount > 0) add("${extrasRes.attemptsCount} attempt(s)")
                    if (extrasRes.reviewSetsCount > 0) add("${extrasRes.reviewSetsCount} review set(s)")
                    if (extrasRes.drillProgressCount > 0) add("${extrasRes.drillProgressCount} drill item(s)")
                    if (extrasRes.packsDoneCount > 0) add("${extrasRes.packsDoneCount} done pack(s)")
                    if (extrasRes.notesPosCount > 0) add("${extrasRes.notesPosCount} reading pos(s)")
                }
                Result.success(
                    if (parts.isEmpty()) "Study state JSON was already up to date."
                    else "Imported ${parts.joinToString(", ")}.",
                )
            }
            SyncMergeEngine.FORMAT_PHONE_EDITS -> applyPhoneEditsJson(jsonText).map { res ->
                if (res.totalApplied == 0) {
                    "Edits JSON had no new changes to apply."
                } else {
                    buildList {
                        if (res.editsCount > 0) add("${res.editsCount} card edit(s)")
                        if (res.tagChangesCount > 0) add("${res.tagChangesCount} tag change(s)")
                        if (res.cardsFlaggedOrSuspendedCount > 0) add("${res.cardsFlaggedOrSuspendedCount} flag/suspend(s)")
                        if (res.notesCount > 0) add("${res.notesCount} note(s)")
                        if (res.starredCount > 0) add("${res.starredCount} star(s)")
                    }.joinToString(", ", prefix = "Imported ") + "."
                }
            }
            else -> Result.failure(IllegalArgumentException("Unsupported sync format: $format"))
        }
    }

    suspend fun importPhoneSyncFromGitHub(): Result<String> = withContext(Dispatchers.IO) {
        val cfg = settingsStore.settingsFlow.first()
        val owner = cfg.contentOwner.trim().ifEmpty { cfg.ghOwner.trim() }
        val repo = cfg.contentRepo.trim().ifEmpty { cfg.ghRepo.trim() }
        val branch = cfg.contentBranch.trim().ifEmpty { ContentUpdateEngine.DEFAULT_CONTENT_BRANCH }
        if (owner.isEmpty() || repo.isEmpty()) {
            return@withContext Result.failure(IllegalStateException("Configure a GitHub content or sync repository first."))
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
            return@withContext Result.failure(IllegalStateException(msg))
        }

        val warnings = ArrayList<String>()
        progResp.exceptionOrNull()?.let { ex ->
            if ((ex as? GitHubHttpException)?.code != 404) {
                warnings.add("phone-progress.json: ${ex.message ?: "download failed"}")
            }
        }
        editsResp.exceptionOrNull()?.let { ex ->
            if ((ex as? GitHubHttpException)?.code != 404) {
                warnings.add("phone-edits.json: ${ex.message ?: "download failed"}")
            }
        }

        val parts = ArrayList<String>()
        if (progResp.isSuccess) {
            val text = progResp.getOrThrow().toString(Charsets.UTF_8)
            val count = applyPhoneProgressJson(text).getOrElse {
                return@withContext Result.failure(it)
            }
            if (count > 0) parts.add("$count SRS card(s)")
        }
        if (editsResp.isSuccess) {
            val text = editsResp.getOrThrow().toString(Charsets.UTF_8)
            val res = applyPhoneEditsJson(text).getOrElse {
                return@withContext Result.failure(it)
            }
            if (res.editsCount > 0) parts.add("${res.editsCount} edit(s)")
            if (res.tagChangesCount > 0) parts.add("${res.tagChangesCount} tag change(s)")
            if (res.cardsFlaggedOrSuspendedCount > 0) parts.add("${res.cardsFlaggedOrSuspendedCount} flag/suspend(s)")
            if (res.notesCount > 0) parts.add("${res.notesCount} note(s)")
            if (res.starredCount > 0) parts.add("${res.starredCount} star(s)")
        }

        if (warnings.isNotEmpty() && parts.isEmpty()) {
            return@withContext Result.failure(IllegalStateException(warnings.joinToString("; ")))
        }

        val baseSummary = if (parts.isEmpty()) {
            "Synced with $owner/$repo: already up to date."
        } else {
            "Merged from $owner/$repo: ${parts.joinToString(", ")}."
        }
        val summary = if (warnings.isEmpty()) {
            baseSummary
        } else {
            "$baseSummary (Warning: ${warnings.joinToString("; ")})"
        }
        Result.success(summary)
    }

    suspend fun uploadToGitHub(): Result<String> {
        val cfg = settingsStore.settingsFlow.first()
        val targetOwner = cfg.ghOwner.trim()
            .ifEmpty { cfg.contentOwner.trim() }
            .ifEmpty { ContentUpdateEngine.DEFAULT_CONTENT_OWNER }
        val targetRepo = cfg.ghRepo.trim()
            .ifEmpty { cfg.contentRepo.trim() }
            .ifEmpty { ContentUpdateEngine.DEFAULT_CONTENT_REPO }
        val blockReason = QBankRepoSyncEngine.validateUploadAllowed(
            uploadEnabled = cfg.ghUploadEnabled,
            owner = targetOwner,
            repo = targetRepo,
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
            owner = targetOwner,
            repo = targetRepo,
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
            owner = targetOwner,
            repo = targetRepo,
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

        val msg = "Uploaded edits & progress to $targetOwner/$targetRepo."
        settingsStore.recordSyncResult(true, msg)
        return Result.success(msg)
    }

    private suspend fun applyPhoneProgressJson(jsonText: String): Result<Int> = withContext(Dispatchers.IO) {
        val existingSrs = dao.getAllSrsOnce().associateBy { it.cardId }
        val merged = SyncMergeEngine.mergePhoneProgress(jsonText, existingSrs)
            .getOrElse { return@withContext Result.failure(it) }
        if (merged.mergedSrs.isNotEmpty()) {
            dao.upsertAllSrs(merged.mergedSrs)
        }
        Result.success(merged.importedCount)
    }

    private suspend fun applyPhoneEditsJson(jsonText: String): Result<SyncMergeEngine.EditsMergeResult> =
        withContext(Dispatchers.IO) {
            val existingSrs = dao.getAllSrsOnce().associateBy { it.cardId }
            val existingEdits = dao.getAllCardEditsOnce().associateBy { it.cardId }
            val existingNotes = dao.getAllUserNotesOnce().associateBy { it.cardId }
            val existingBookmarks = dao.getAllBookmarksOnce().mapTo(HashSet()) { it.cardId }
            val existingTagChanges = dao.getAllTagChangesOnce()
            val merged = SyncMergeEngine.mergePhoneEdits(
                jsonText = jsonText,
                existingSrs = existingSrs,
                existingEdits = existingEdits,
                existingNotes = existingNotes,
                existingBookmarks = existingBookmarks,
                existingTagChanges = existingTagChanges,
            ).getOrElse { return@withContext Result.failure(it) }

            if (merged.totalApplied > 0) {
                dao.applyPhoneEditsBatch(
                    cardEditUpserts = merged.cardEditUpserts,
                    srsUpdates = merged.srsUpdates,
                    newBookmarks = merged.newBookmarks,
                    noteUpserts = merged.noteUpserts,
                    tagChangeUpserts = merged.tagChangeUpserts,
                )
            }
            Result.success(merged)
        }

    private suspend fun applyStudyStateExtrasJson(jsonText: String): Result<SyncMergeEngine.StudyStateExtrasMergeResult> =
        withContext(Dispatchers.IO) {
            val existingAttempts = dao.getAllAttemptLogsOnce()
            val existingSets = dao.getAllSavedSetsOnce().associateBy { it.id }
            val existingDrills = dao.getAllDrillProgressOnce().associateBy { it.drillId to it.itemId }
            val existingPacksDone = settingsStore.packsDoneFlow.first()
            val existingNotesPos = settingsStore.notePositionsFlow.first()

            val merged = SyncMergeEngine.mergeStudyStateExtras(
                jsonText = jsonText,
                existingAttempts = existingAttempts,
                existingReviewSets = existingSets,
                existingDrillProgress = existingDrills,
                existingPacksDone = existingPacksDone,
                existingNotesPos = existingNotesPos,
            ).getOrElse { return@withContext Result.failure(it) }

            if (merged.newAttempts.isNotEmpty() ||
                merged.reviewSetUpserts.isNotEmpty() ||
                merged.drillProgressUpserts.isNotEmpty()
            ) {
                dao.applyStudyStateExtrasBatch(
                    newAttempts = merged.newAttempts,
                    reviewSetUpserts = merged.reviewSetUpserts,
                    drillProgressUpserts = merged.drillProgressUpserts,
                )
            }
            if (merged.newPacksDone.isNotEmpty()) {
                settingsStore.mergePacksDone(merged.newPacksDone)
            }
            if (merged.mergedNotesPos.isNotEmpty()) {
                settingsStore.mergeNotePositions(merged.mergedNotesPos)
            }
            Result.success(merged)
        }

    private fun isoTimestamp(ms: Long): String =
        SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss'Z'", Locale.US).apply {
            timeZone = TimeZone.getTimeZone("UTC")
        }.format(Date(ms))
}
