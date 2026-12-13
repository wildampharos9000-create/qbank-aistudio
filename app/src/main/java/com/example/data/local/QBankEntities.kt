package com.example.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "srs_states")
data class SrsEntity(
    @PrimaryKey val cardId: String,
    val ef: Double = 2.5,
    val ivl: Int = 0,
    val reps: Int = 0,
    val lapses: Int = 0,
    val due: Long = 0L,
    val last: Long = 0L,
    val flagColor: Int = 0,
    val suspended: Boolean = false,
    val buriedUntil: Long = 0L,
)

@Entity(tableName = "attempt_logs")
data class AttemptLogEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0L,
    val cardId: String,
    val correct: Boolean,
    val mode: String,
    val timestamp: Long,
)

@Entity(tableName = "bookmarks")
data class BookmarkEntity(
    @PrimaryKey val cardId: String,
    val createdAt: Long = System.currentTimeMillis(),
)

@Entity(tableName = "user_notes")
data class UserNoteEntity(
    @PrimaryKey val cardId: String,
    val noteText: String,
    val updatedAt: Long = System.currentTimeMillis(),
)

@Entity(tableName = "card_edits")
data class CardEditEntity(
    @PrimaryKey val cardId: String,
    val fieldsJson: String,
    val originalJson: String,
    val updatedAt: Long = System.currentTimeMillis(),
)

@Entity(tableName = "tag_changes")
data class TagChangeEntity(
    @PrimaryKey val id: String,
    val area: String,
    val level: String,
    val topic: String,
    val fromValue: String,
    val toValue: String,
    val createdAt: Long = System.currentTimeMillis(),
)

@Entity(tableName = "drill_progress", primaryKeys = ["drillId", "itemId"])
data class DrillProgressEntity(
    val drillId: String,
    val itemId: String,
    val ok: Boolean,
    val tries: Int,
    val updatedAt: Long = System.currentTimeMillis(),
)

@Entity(tableName = "saved_sets")
data class SavedSetEntity(
    @PrimaryKey val id: String,
    val name: String,
    val boardGroup: String?,
    val subjectArea: String?,
    val topic: String?,
    val includeMcq: Boolean,
    val includeOpen: Boolean,
    val includeVerified: Boolean,
    val includeSourceOnly: Boolean,
    val includeWarned: Boolean,
    val bookmarksOnly: Boolean,
    val createdAt: Long,
    val lastUsedAt: Long,
    val cardIdsJson: String? = null,
    val taxSelJson: String? = null,
    val mistakesOnly: Boolean = false,
    val maxNew: Int = 20,
    val maxRev: Int = 100,
    val runQueueJson: String? = null,
    val runIndex: Int = 0,
    val runResultsJson: String? = null,
)

@Entity(tableName = "recent_items")
data class RecentItemEntity(
    @PrimaryKey val key: String,
    val kind: String,
    val title: String,
    val targetType: String,
    val targetId: String,
    val timestamp: Long,
)

@Entity(tableName = "drill_sets")
data class DrillSetEntity(
    @PrimaryKey val id: String,
    val name: String,
    val tier: String,
    val count: Int,
    val topicIdsJson: String,
    val createdAt: Long,
    val updatedAt: Long,
    val runQueueJson: String? = null,
    val runIndex: Int = 0,
)

@Entity(tableName = "drill_stats")
data class DrillStatEntity(
    @PrimaryKey val statKey: String,
    val seen: Int = 0,
    val right: Int = 0,
    val lastOk: Boolean = false,
    val lastAt: Long = 0L,
)

@Entity(tableName = "lecture_drill_sources")
data class LectureDrillSourceEntity(
    @PrimaryKey val id: String,
    val drillKey: String,
    val displayName: String,
    val mimeType: String,
    val localPath: String,
    val sizeBytes: Long,
    val enabled: Boolean,
    val createdAt: Long,
)

@Entity(tableName = "lecture_drill_versions")
data class LectureDrillVersionEntity(
    @PrimaryKey val versionId: String,
    val baseDrillId: String,
    val sourceSignature: String,
    val useBasePack: Boolean,
    val enabledSourceIdsJson: String,
    val drillJson: String,
    val promptUsed: String,
    val title: String,
    val createdAt: Long,
    val isActive: Boolean,
)

@Entity(tableName = "lecture_drill_prefs")
data class LectureDrillPrefEntity(
    @PrimaryKey val baseDrillId: String,
    val useBasePack: Boolean,
    val activeVersionId: String?,
    val updatedAt: Long,
)

@Entity(tableName = "custom_lecture_drills")
data class CustomLectureDrillEntity(
    @PrimaryKey val id: String,
    val title: String,
    val subject: String,
    val boardGroup: String,
    val drillJson: String,
    val sourceUploadIdsJson: String,
    val originBaseDrillId: String?,
    val promptUsed: String,
    val createdAt: Long,
    val updatedAt: Long,
)

