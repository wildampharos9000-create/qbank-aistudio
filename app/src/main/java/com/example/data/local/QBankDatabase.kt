package com.example.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase

@Database(
    entities = [
        SrsEntity::class,
        AttemptLogEntity::class,
        BookmarkEntity::class,
        UserNoteEntity::class,
        CardEditEntity::class,
        TagChangeEntity::class,
        DrillProgressEntity::class,
        SavedSetEntity::class,
        RecentItemEntity::class,
        DrillSetEntity::class,
        DrillStatEntity::class,
        LectureDrillSourceEntity::class,
        LectureDrillVersionEntity::class,
        LectureDrillPrefEntity::class,
        CustomLectureDrillEntity::class,
    ],
    version = 6,
    exportSchema = false,
)
abstract class QBankDatabase : RoomDatabase() {
    abstract fun qbankDao(): QBankDao

    companion object {
        val MIGRATION_1_2: Migration = object : Migration(1, 2) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL("ALTER TABLE saved_sets ADD COLUMN cardIdsJson TEXT")
            }
        }

        val MIGRATION_2_3: Migration = object : Migration(2, 3) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL("ALTER TABLE saved_sets ADD COLUMN taxSelJson TEXT")
                db.execSQL("ALTER TABLE saved_sets ADD COLUMN mistakesOnly INTEGER NOT NULL DEFAULT 0")
                db.execSQL("ALTER TABLE saved_sets ADD COLUMN maxNew INTEGER NOT NULL DEFAULT 20")
                db.execSQL("ALTER TABLE saved_sets ADD COLUMN maxRev INTEGER NOT NULL DEFAULT 100")
                db.execSQL("ALTER TABLE saved_sets ADD COLUMN runQueueJson TEXT")
                db.execSQL("ALTER TABLE saved_sets ADD COLUMN runIndex INTEGER NOT NULL DEFAULT 0")
                db.execSQL("ALTER TABLE saved_sets ADD COLUMN runResultsJson TEXT")
            }
        }

        val MIGRATION_3_4: Migration = object : Migration(3, 4) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL(
                    """
                    CREATE TABLE IF NOT EXISTS `drill_sets` (
                        `id` TEXT NOT NULL,
                        `name` TEXT NOT NULL,
                        `tier` TEXT NOT NULL,
                        `count` INTEGER NOT NULL,
                        `topicIdsJson` TEXT NOT NULL,
                        `createdAt` INTEGER NOT NULL,
                        `updatedAt` INTEGER NOT NULL,
                        `runQueueJson` TEXT,
                        `runIndex` INTEGER NOT NULL,
                        PRIMARY KEY(`id`)
                    )
                    """.trimIndent(),
                )
                db.execSQL(
                    """
                    CREATE TABLE IF NOT EXISTS `drill_stats` (
                        `statKey` TEXT NOT NULL,
                        `seen` INTEGER NOT NULL,
                        `right` INTEGER NOT NULL,
                        `lastOk` INTEGER NOT NULL,
                        `lastAt` INTEGER NOT NULL,
                        PRIMARY KEY(`statKey`)
                    )
                    """.trimIndent(),
                )
            }
        }

        val MIGRATION_4_5: Migration = object : Migration(4, 5) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL(
                    """
                    CREATE TABLE IF NOT EXISTS `lecture_drill_sources` (
                        `id` TEXT NOT NULL,
                        `drillKey` TEXT NOT NULL,
                        `displayName` TEXT NOT NULL,
                        `mimeType` TEXT NOT NULL,
                        `localPath` TEXT NOT NULL,
                        `sizeBytes` INTEGER NOT NULL,
                        `enabled` INTEGER NOT NULL,
                        `createdAt` INTEGER NOT NULL,
                        PRIMARY KEY(`id`)
                    )
                    """.trimIndent(),
                )
                db.execSQL(
                    """
                    CREATE TABLE IF NOT EXISTS `lecture_drill_versions` (
                        `versionId` TEXT NOT NULL,
                        `baseDrillId` TEXT NOT NULL,
                        `sourceSignature` TEXT NOT NULL,
                        `useBasePack` INTEGER NOT NULL,
                        `enabledSourceIdsJson` TEXT NOT NULL,
                        `drillJson` TEXT NOT NULL,
                        `promptUsed` TEXT NOT NULL,
                        `title` TEXT NOT NULL,
                        `createdAt` INTEGER NOT NULL,
                        `isActive` INTEGER NOT NULL,
                        PRIMARY KEY(`versionId`)
                    )
                    """.trimIndent(),
                )
                db.execSQL(
                    """
                    CREATE TABLE IF NOT EXISTS `lecture_drill_prefs` (
                        `baseDrillId` TEXT NOT NULL,
                        `useBasePack` INTEGER NOT NULL,
                        `activeVersionId` TEXT,
                        `updatedAt` INTEGER NOT NULL,
                        PRIMARY KEY(`baseDrillId`)
                    )
                    """.trimIndent(),
                )
                db.execSQL(
                    """
                    CREATE TABLE IF NOT EXISTS `custom_lecture_drills` (
                        `id` TEXT NOT NULL,
                        `title` TEXT NOT NULL,
                        `subject` TEXT NOT NULL,
                        `boardGroup` TEXT NOT NULL,
                        `drillJson` TEXT NOT NULL,
                        `sourceUploadIdsJson` TEXT NOT NULL,
                        `originBaseDrillId` TEXT,
                        `promptUsed` TEXT NOT NULL,
                        `createdAt` INTEGER NOT NULL,
                        `updatedAt` INTEGER NOT NULL,
                        PRIMARY KEY(`id`)
                    )
                    """.trimIndent(),
                )
            }
        }

        val MIGRATION_5_6: Migration = object : Migration(5, 6) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL(
                    """
                    CREATE TABLE IF NOT EXISTS `tag_changes` (
                        `id` TEXT NOT NULL,
                        `area` TEXT NOT NULL,
                        `level` TEXT NOT NULL,
                        `topic` TEXT NOT NULL,
                        `fromValue` TEXT NOT NULL,
                        `toValue` TEXT NOT NULL,
                        `createdAt` INTEGER NOT NULL,
                        PRIMARY KEY(`id`)
                    )
                    """.trimIndent(),
                )
            }
        }

        @Volatile
        private var INSTANCE: QBankDatabase? = null

        fun getInstance(context: Context): QBankDatabase =
            INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    QBankDatabase::class.java,
                    "qbank_local.db",
                )
                    .addMigrations(MIGRATION_1_2, MIGRATION_2_3, MIGRATION_3_4, MIGRATION_4_5, MIGRATION_5_6)
                    .build()
                    .also { INSTANCE = it }
            }
    }
}
