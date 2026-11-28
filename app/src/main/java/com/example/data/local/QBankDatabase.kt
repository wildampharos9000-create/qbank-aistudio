package com.example.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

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
    version = 1,
    exportSchema = false,
)
abstract class QBankDatabase : RoomDatabase() {
    abstract fun qbankDao(): QBankDao

    companion object {
        @Volatile
        private var INSTANCE: QBankDatabase? = null

        fun getInstance(context: Context): QBankDatabase =
            INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    QBankDatabase::class.java,
                    "qbank_local.db",
                ).build().also { INSTANCE = it }
            }
    }
}
