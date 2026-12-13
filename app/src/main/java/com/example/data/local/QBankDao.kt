package com.example.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction
import kotlinx.coroutines.flow.Flow

@Dao
interface QBankDao {
    // SRS
    @Query("SELECT * FROM srs_states")
    fun observeAllSrs(): Flow<List<SrsEntity>>

    @Query("SELECT * FROM srs_states")
    suspend fun getAllSrsOnce(): List<SrsEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertSrs(entity: SrsEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertAllSrs(entities: List<SrsEntity>)

    @Query("DELETE FROM srs_states WHERE cardId = :cardId")
    suspend fun deleteSrs(cardId: String)

    @Query("DELETE FROM srs_states")
    suspend fun clearAllSrs()

    // Attempt logs
    @Query("SELECT * FROM attempt_logs ORDER BY timestamp ASC")
    fun observeAttemptLogs(): Flow<List<AttemptLogEntity>>

    @Query("SELECT * FROM attempt_logs ORDER BY timestamp ASC")
    suspend fun getAllAttemptLogsOnce(): List<AttemptLogEntity>

    @Insert
    suspend fun insertAttempt(entity: AttemptLogEntity)

    @Insert
    suspend fun insertAttempts(entities: List<AttemptLogEntity>)

    @Query("DELETE FROM attempt_logs WHERE id = (SELECT MAX(id) FROM attempt_logs WHERE cardId = :cardId)")
    suspend fun deleteLatestAttempt(cardId: String)

    @Query("DELETE FROM attempt_logs")
    suspend fun clearAttemptLogs()

    // Bookmarks
    @Query("SELECT * FROM bookmarks ORDER BY createdAt DESC")
    fun observeBookmarks(): Flow<List<BookmarkEntity>>

    @Query("SELECT * FROM bookmarks")
    suspend fun getAllBookmarksOnce(): List<BookmarkEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertBookmark(entity: BookmarkEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertBookmarks(entities: List<BookmarkEntity>)

    @Query("DELETE FROM bookmarks WHERE cardId = :cardId")
    suspend fun deleteBookmark(cardId: String)

    @Query("DELETE FROM bookmarks WHERE cardId IN (:cardIds)")
    suspend fun deleteBookmarks(cardIds: List<String>)

    @Query("DELETE FROM bookmarks")
    suspend fun clearBookmarks()

    // User notes
    @Query("SELECT * FROM user_notes")
    fun observeUserNotes(): Flow<List<UserNoteEntity>>

    @Query("SELECT * FROM user_notes")
    suspend fun getAllUserNotesOnce(): List<UserNoteEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertUserNote(entity: UserNoteEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertAllUserNotes(entities: List<UserNoteEntity>)

    @Query("DELETE FROM user_notes WHERE cardId = :cardId")
    suspend fun deleteUserNote(cardId: String)

    @Query("DELETE FROM user_notes")
    suspend fun clearUserNotes()

    // Card edits
    @Query("SELECT * FROM card_edits")
    fun observeCardEdits(): Flow<List<CardEditEntity>>

    @Query("SELECT * FROM card_edits")
    suspend fun getAllCardEditsOnce(): List<CardEditEntity>

    @Query("SELECT * FROM card_edits WHERE cardId = :cardId LIMIT 1")
    suspend fun getCardEditById(cardId: String): CardEditEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertCardEdit(entity: CardEditEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertAllCardEdits(entities: List<CardEditEntity>)

    @Query("DELETE FROM card_edits WHERE cardId = :cardId")
    suspend fun deleteCardEdit(cardId: String)

    @Query("DELETE FROM card_edits WHERE cardId IN (:cardIds)")
    suspend fun deleteCardEdits(cardIds: List<String>)

    @Query("DELETE FROM card_edits")
    suspend fun clearCardEdits()

    @Transaction
    suspend fun applyCardEditsBatch(upserts: List<CardEditEntity>, deleteIds: List<String>) {
        if (upserts.isNotEmpty()) upsertAllCardEdits(upserts)
        if (deleteIds.isNotEmpty()) deleteIds.chunked(400).forEach { deleteCardEdits(it) }
    }

    // Tag changes (global taxonomy rename/delete history for masterbank sync)
    @Query("SELECT * FROM tag_changes ORDER BY createdAt ASC")
    fun observeTagChanges(): Flow<List<TagChangeEntity>>

    @Query("SELECT * FROM tag_changes ORDER BY createdAt ASC")
    suspend fun getAllTagChangesOnce(): List<TagChangeEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertTagChange(entity: TagChangeEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertAllTagChanges(entities: List<TagChangeEntity>)

    @Query("DELETE FROM tag_changes")
    suspend fun clearTagChanges()

    // Drill progress
    @Query("SELECT * FROM drill_progress")
    fun observeDrillProgress(): Flow<List<DrillProgressEntity>>

    @Query("SELECT * FROM drill_progress")
    suspend fun getAllDrillProgressOnce(): List<DrillProgressEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertDrillProgress(entity: DrillProgressEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertAllDrillProgress(entities: List<DrillProgressEntity>)

    @Query("DELETE FROM drill_progress WHERE drillId = :drillId")
    suspend fun clearDrillProgress(drillId: String)

    @Query("DELETE FROM drill_progress")
    suspend fun clearAllDrillProgress()

    // Saved review sets
    @Query("SELECT * FROM saved_sets ORDER BY lastUsedAt DESC, createdAt DESC")
    fun observeSavedSets(): Flow<List<SavedSetEntity>>

    @Query("SELECT * FROM saved_sets")
    suspend fun getAllSavedSetsOnce(): List<SavedSetEntity>

    @Query("SELECT * FROM saved_sets WHERE id = :id LIMIT 1")
    suspend fun getSavedSetById(id: String): SavedSetEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertSavedSet(entity: SavedSetEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertAllSavedSets(entities: List<SavedSetEntity>)

    @Query("DELETE FROM saved_sets WHERE id = :id")
    suspend fun deleteSavedSet(id: String)

    @Query("DELETE FROM saved_sets")
    suspend fun clearSavedSets()

    // Recent items
    @Query("SELECT * FROM recent_items ORDER BY timestamp DESC LIMIT 12")
    fun observeRecentItems(): Flow<List<RecentItemEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertRecentItem(entity: RecentItemEntity)

    @Query("DELETE FROM recent_items")
    suspend fun clearRecentItems()

    // Custom drill sets (Phase 10c)
    @Query("SELECT * FROM drill_sets ORDER BY updatedAt DESC, createdAt DESC")
    fun observeDrillSets(): Flow<List<DrillSetEntity>>

    @Query("SELECT * FROM drill_sets")
    suspend fun getAllDrillSetsOnce(): List<DrillSetEntity>

    @Query("SELECT * FROM drill_sets WHERE id = :id LIMIT 1")
    suspend fun getDrillSetById(id: String): DrillSetEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertDrillSet(entity: DrillSetEntity)

    @Query("DELETE FROM drill_sets WHERE id = :id")
    suspend fun deleteDrillSet(id: String)

    @Query("DELETE FROM drill_sets")
    suspend fun clearDrillSets()

    // Per-item drill stats (Phase 10c)
    @Query("SELECT * FROM drill_stats")
    fun observeDrillStats(): Flow<List<DrillStatEntity>>

    @Query("SELECT * FROM drill_stats WHERE statKey = :statKey LIMIT 1")
    suspend fun getDrillStat(statKey: String): DrillStatEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertDrillStat(entity: DrillStatEntity)

    @Query("DELETE FROM drill_stats")
    suspend fun clearAllDrillStats()

    // Lecture drill uploaded sources
    @Query("SELECT * FROM lecture_drill_sources ORDER BY createdAt ASC")
    fun observeAllLectureDrillSources(): Flow<List<LectureDrillSourceEntity>>

    @Query("SELECT * FROM lecture_drill_sources WHERE drillKey = :drillKey ORDER BY createdAt ASC")
    suspend fun getLectureDrillSourcesForDrill(drillKey: String): List<LectureDrillSourceEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertLectureDrillSource(entity: LectureDrillSourceEntity)

    @Query("UPDATE lecture_drill_sources SET enabled = :enabled WHERE id = :id")
    suspend fun setLectureDrillSourceEnabled(id: String, enabled: Boolean)

    @Query("DELETE FROM lecture_drill_sources WHERE id = :id")
    suspend fun deleteLectureDrillSource(id: String)

    // Lecture drill version history
    @Query("SELECT * FROM lecture_drill_versions ORDER BY createdAt DESC")
    fun observeAllLectureDrillVersions(): Flow<List<LectureDrillVersionEntity>>

    @Query("SELECT * FROM lecture_drill_versions WHERE baseDrillId = :baseDrillId ORDER BY createdAt DESC")
    suspend fun getLectureDrillVersionsForBase(baseDrillId: String): List<LectureDrillVersionEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertLectureDrillVersion(entity: LectureDrillVersionEntity)

    @Query("UPDATE lecture_drill_versions SET isActive = 0 WHERE baseDrillId = :baseDrillId")
    suspend fun deactivateAllVersionsForBase(baseDrillId: String)

    @Query("UPDATE lecture_drill_versions SET isActive = CASE WHEN versionId = :versionId THEN 1 ELSE 0 END WHERE baseDrillId = :baseDrillId")
    suspend fun activateVersionForBase(baseDrillId: String, versionId: String)

    @Query("DELETE FROM lecture_drill_versions WHERE versionId = :versionId")
    suspend fun deleteLectureDrillVersion(versionId: String)

    @Transaction
    suspend fun saveAndActivateLectureDrillVersion(
        version: LectureDrillVersionEntity,
        pref: LectureDrillPrefEntity,
    ) {
        deactivateAllVersionsForBase(version.baseDrillId)
        upsertLectureDrillVersion(version.copy(isActive = true))
        upsertLectureDrillPref(pref)
    }

    // Lecture drill source preferences
    @Query("SELECT * FROM lecture_drill_prefs")
    fun observeAllLectureDrillPrefs(): Flow<List<LectureDrillPrefEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertLectureDrillPref(entity: LectureDrillPrefEntity)

    // Standalone custom lecture drills
    @Query("SELECT * FROM custom_lecture_drills ORDER BY updatedAt DESC, createdAt DESC")
    fun observeCustomLectureDrills(): Flow<List<CustomLectureDrillEntity>>

    @Query("SELECT * FROM custom_lecture_drills WHERE id = :id LIMIT 1")
    suspend fun getCustomLectureDrillById(id: String): CustomLectureDrillEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertCustomLectureDrill(entity: CustomLectureDrillEntity)

    @Query("UPDATE custom_lecture_drills SET title = :title, updatedAt = :updatedAt WHERE id = :id")
    suspend fun renameCustomLectureDrill(id: String, title: String, updatedAt: Long)

    @Query("DELETE FROM custom_lecture_drills WHERE id = :id")
    suspend fun deleteCustomLectureDrill(id: String)

    @Transaction
    suspend fun applyPhoneEditsBatch(
        cardEditUpserts: List<CardEditEntity>,
        srsUpdates: List<SrsEntity>,
        newBookmarks: List<BookmarkEntity>,
        noteUpserts: List<UserNoteEntity>,
        tagChangeUpserts: List<TagChangeEntity> = emptyList(),
    ) {
        if (cardEditUpserts.isNotEmpty()) upsertAllCardEdits(cardEditUpserts)
        if (srsUpdates.isNotEmpty()) upsertAllSrs(srsUpdates)
        if (newBookmarks.isNotEmpty()) insertBookmarks(newBookmarks)
        if (noteUpserts.isNotEmpty()) upsertAllUserNotes(noteUpserts)
        if (tagChangeUpserts.isNotEmpty()) upsertAllTagChanges(tagChangeUpserts)
    }

    @Transaction
    suspend fun applyStudyStateExtrasBatch(
        newAttempts: List<AttemptLogEntity>,
        reviewSetUpserts: List<SavedSetEntity>,
        drillProgressUpserts: List<DrillProgressEntity>,
    ) {
        if (newAttempts.isNotEmpty()) insertAttempts(newAttempts)
        if (reviewSetUpserts.isNotEmpty()) upsertAllSavedSets(reviewSetUpserts)
        if (drillProgressUpserts.isNotEmpty()) upsertAllDrillProgress(drillProgressUpserts)
    }

    @Query(
        """
        SELECT EXISTS(SELECT 1 FROM srs_states)
            OR EXISTS(SELECT 1 FROM attempt_logs)
            OR EXISTS(SELECT 1 FROM bookmarks)
            OR EXISTS(SELECT 1 FROM card_edits)
            OR EXISTS(SELECT 1 FROM tag_changes)
            OR EXISTS(SELECT 1 FROM user_notes)
            OR EXISTS(SELECT 1 FROM saved_sets)
            OR EXISTS(SELECT 1 FROM drill_sets)
            OR EXISTS(SELECT 1 FROM drill_progress)
            OR EXISTS(SELECT 1 FROM drill_stats)
            OR EXISTS(SELECT 1 FROM custom_lecture_drills)
            OR EXISTS(SELECT 1 FROM lecture_drill_sources)
            OR EXISTS(SELECT 1 FROM lecture_drill_versions)
        """,
    )
    suspend fun hasAnyUserStudyData(): Boolean
}

