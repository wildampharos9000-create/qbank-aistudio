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
        DrillProgressEntity::class,
        SavedSetEntity::class,
        RecentItemEntity::class,
        DrillSetEntity::class,
        DrillStatEntity::class,
    ],
    version = 4,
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

        @Volatile
        private var INSTANCE: QBankDatabase? = null

        fun getInstance(context: Context): QBankDatabase =
            INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    QBankDatabase::class.java,
                    "qbank_local.db",
                )
                    .addMigrations(MIGRATION_1_2, MIGRATION_2_3, MIGRATION_3_4)
                    .build()
                    .also { INSTANCE = it }
            }
    }
}
