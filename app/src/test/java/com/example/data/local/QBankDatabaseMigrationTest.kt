package com.example.data.local

import androidx.sqlite.db.SupportSQLiteDatabase
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import java.lang.reflect.Proxy

/**
 * Pure JVM verification of Room migrations 1 -> 2 and 2 -> 3 (avoiding Robolectric's
 * runtime Maven artifact download in offline build environments).
 */
class QBankDatabaseMigrationTest {

    private fun recordingDb(): Pair<SupportSQLiteDatabase, MutableList<String>> {
        val sqlLog = mutableListOf<String>()
        val db = Proxy.newProxyInstance(
            SupportSQLiteDatabase::class.java.classLoader,
            arrayOf(SupportSQLiteDatabase::class.java),
        ) { _, method, args ->
            if (method.name == "execSQL" && args != null && args.isNotEmpty()) {
                sqlLog.add(args[0] as String)
                return@newProxyInstance Unit
            }
            when (method.returnType) {
                Boolean::class.javaPrimitiveType -> false
                Int::class.javaPrimitiveType -> 0
                Long::class.javaPrimitiveType -> 0L
                else -> null
            }
        } as SupportSQLiteDatabase
        return db to sqlLog
    }

    @Test
    fun `migration 1 to 2 adds cardIdsJson column non-destructively`() {
        assertEquals(1, QBankDatabase.MIGRATION_1_2.startVersion)
        assertEquals(2, QBankDatabase.MIGRATION_1_2.endVersion)

        val (db, sql) = recordingDb()
        QBankDatabase.MIGRATION_1_2.migrate(db)

        assertEquals(listOf("ALTER TABLE saved_sets ADD COLUMN cardIdsJson TEXT"), sql)
    }

    @Test
    fun `migration 2 to 3 adds all Phase 3 set editor and run progress columns with defaults`() {
        assertEquals(2, QBankDatabase.MIGRATION_2_3.startVersion)
        assertEquals(3, QBankDatabase.MIGRATION_2_3.endVersion)

        val (db, sql) = recordingDb()
        QBankDatabase.MIGRATION_2_3.migrate(db)

        assertEquals(
            listOf(
                "ALTER TABLE saved_sets ADD COLUMN taxSelJson TEXT",
                "ALTER TABLE saved_sets ADD COLUMN mistakesOnly INTEGER NOT NULL DEFAULT 0",
                "ALTER TABLE saved_sets ADD COLUMN maxNew INTEGER NOT NULL DEFAULT 20",
                "ALTER TABLE saved_sets ADD COLUMN maxRev INTEGER NOT NULL DEFAULT 100",
                "ALTER TABLE saved_sets ADD COLUMN runQueueJson TEXT",
                "ALTER TABLE saved_sets ADD COLUMN runIndex INTEGER NOT NULL DEFAULT 0",
                "ALTER TABLE saved_sets ADD COLUMN runResultsJson TEXT",
            ),
            sql,
        )
        assertTrue(sql.none { it.contains("DROP TABLE", ignoreCase = true) })
    }

    @Test
    fun `migration 3 to 4 creates drill_sets and drill_stats tables non-destructively`() {
        assertEquals(3, QBankDatabase.MIGRATION_3_4.startVersion)
        assertEquals(4, QBankDatabase.MIGRATION_3_4.endVersion)

        val (db, sql) = recordingDb()
        QBankDatabase.MIGRATION_3_4.migrate(db)

        assertEquals(2, sql.size)
        assertTrue(sql[0].contains("CREATE TABLE IF NOT EXISTS `drill_sets`"))
        assertTrue(sql[0].contains("`topicIdsJson` TEXT NOT NULL"))
        assertTrue(sql[0].contains("`runQueueJson` TEXT"))
        assertTrue(sql[0].contains("`runIndex` INTEGER NOT NULL"))
        assertTrue(sql[1].contains("CREATE TABLE IF NOT EXISTS `drill_stats`"))
        assertTrue(sql[1].contains("`statKey` TEXT NOT NULL"))
        assertTrue(sql[1].contains("`lastOk` INTEGER NOT NULL"))
        assertTrue(sql.none { it.contains("DROP TABLE", ignoreCase = true) })
        assertTrue(sql.none { it.contains("drill_progress", ignoreCase = true) })
    }
}
