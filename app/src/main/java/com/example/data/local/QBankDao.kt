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

    @Query("DELETE FROM srs_states")
    suspend fun clearAllSrs()

    // Attempt logs
    @Query("SELECT * FROM attempt_logs ORDER BY timestamp ASC")
    fun observeAttemptLogs(): Flow<List<AttemptLogEntity>>

    @Query("SELECT * FROM attempt_logs ORDER BY timestamp ASC")
    suspend fun getAllAttemptLogsOnce(): List<AttemptLogEntity>

    @Insert
    suspend fun insertAttempt(entity: AttemptLogEntity)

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

    // Drill progress
    @Query("SELECT * FROM drill_progress")
    fun observeDrillProgress(): Flow<List<DrillProgressEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertDrillProgress(entity: DrillProgressEntity)

    @Query("DELETE FROM drill_progress WHERE drillId = :drillId")
    suspend fun clearDrillProgress(drillId: String)

    @Query("DELETE FROM drill_progress")
    suspend fun clearAllDrillProgress()

    // Saved review sets
    @Query("SELECT * FROM saved_sets ORDER BY lastUsedAt DESC, createdAt DESC")
    fun observeSavedSets(): Flow<List<SavedSetEntity>>

    @Query("SELECT * FROM saved_sets WHERE id = :id LIMIT 1")
    suspend fun getSavedSetById(id: String): SavedSetEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertSavedSet(entity: SavedSetEntity)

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
}
