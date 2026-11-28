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
    ],
    version = 3,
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

        @Volatile
        private var INSTANCE: QBankDatabase? = null

        fun getInstance(context: Context): QBankDatabase =
            INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    QBankDatabase::class.java,
                    "qbank_local.db",
                )
                    .addMigrations(MIGRATION_1_2, MIGRATION_2_3)
                    .build()
                    .also { INSTANCE = it }
            }
    }
}
