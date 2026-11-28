package com.example.data.local

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.longPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.domain.AppSettings
import com.example.domain.PaletteOption
import com.example.domain.ThemeMode
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlin.random.Random

private val Context.settingsDataStore: DataStore<Preferences> by preferencesDataStore(name = "qbank_settings")

class SettingsDataStore(private val context: Context) {
    private object Keys {
        val THEME_MODE = stringPreferencesKey("theme_mode")
        val PALETTE = stringPreferencesKey("palette")
        val SHUFFLE_OPTIONS = booleanPreferencesKey("shuffle_options")
        val SHUFFLE_SEED = intPreferencesKey("shuffle_seed")
        val NEW_PER_DAY = intPreferencesKey("new_per_day")
        val READER_FONT_STEP = intPreferencesKey("reader_font_step")
        val READER_SERIF = booleanPreferencesKey("reader_serif")
        val GH_OWNER = stringPreferencesKey("gh_owner")
        val GH_REPO = stringPreferencesKey("gh_repo")
        val GH_TOKEN = stringPreferencesKey("gh_token")
        val LAST_SYNC_AT = longPreferencesKey("last_sync_at")
        val LAST_SYNC_OK = booleanPreferencesKey("last_sync_ok")
        val LAST_SYNC_MSG = stringPreferencesKey("last_sync_msg")
    }

    val settingsFlow: Flow<AppSettings> = context.settingsDataStore.data.map { prefs ->
        AppSettings(
            themeMode = ThemeMode.fromKey(prefs[Keys.THEME_MODE]),
            palette = PaletteOption.fromKey(prefs[Keys.PALETTE]),
            shuffleOptions = prefs[Keys.SHUFFLE_OPTIONS] ?: true,
            shuffleSeed = prefs[Keys.SHUFFLE_SEED] ?: 1,
            newPerDay = prefs[Keys.NEW_PER_DAY] ?: 20,
            readerFontStep = (prefs[Keys.READER_FONT_STEP] ?: 2).coerceIn(0, 4),
            readerSerif = prefs[Keys.READER_SERIF] ?: false,
            ghOwner = prefs[Keys.GH_OWNER] ?: "wildampharos9000-create",
            ghRepo = prefs[Keys.GH_REPO] ?: "qbank",
            ghToken = prefs[Keys.GH_TOKEN] ?: "",
            lastSyncAt = prefs[Keys.LAST_SYNC_AT] ?: 0L,
            lastSyncOk = prefs[Keys.LAST_SYNC_OK] ?: true,
            lastSyncMsg = prefs[Keys.LAST_SYNC_MSG] ?: "",
        )
    }

    suspend fun setThemeMode(mode: ThemeMode) {
        context.settingsDataStore.edit { it[Keys.THEME_MODE] = mode.key }
    }

    suspend fun setPalette(palette: PaletteOption) {
        context.settingsDataStore.edit { it[Keys.PALETTE] = palette.key }
    }

    suspend fun setShuffleOptions(enabled: Boolean) {
        context.settingsDataStore.edit { it[Keys.SHUFFLE_OPTIONS] = enabled }
    }

    suspend fun reshuffleSeed() {
        context.settingsDataStore.edit { it[Keys.SHUFFLE_SEED] = Random.nextInt(1, 999_999_999) }
    }

    suspend fun setNewPerDay(count: Int) {
        context.settingsDataStore.edit { it[Keys.NEW_PER_DAY] = count.coerceIn(5, 200) }
    }

    suspend fun setReaderFontStep(step: Int) {
        context.settingsDataStore.edit { it[Keys.READER_FONT_STEP] = step.coerceIn(0, 4) }
    }

    suspend fun setReaderSerif(serif: Boolean) {
        context.settingsDataStore.edit { it[Keys.READER_SERIF] = serif }
    }

    suspend fun saveGitHubConfig(owner: String, repo: String, token: String) {
        context.settingsDataStore.edit {
            it[Keys.GH_OWNER] = owner.trim().ifEmpty { "wildampharos9000-create" }
            it[Keys.GH_REPO] = repo.trim().ifEmpty { "qbank" }
            it[Keys.GH_TOKEN] = token.trim()
        }
    }

    suspend fun clearGitHubToken() {
        context.settingsDataStore.edit {
            it[Keys.GH_TOKEN] = ""
            it[Keys.LAST_SYNC_MSG] = ""
        }
    }

    suspend fun recordSyncResult(ok: Boolean, message: String) {
        context.settingsDataStore.edit {
            it[Keys.LAST_SYNC_AT] = System.currentTimeMillis()
            it[Keys.LAST_SYNC_OK] = ok
            it[Keys.LAST_SYNC_MSG] = message
        }
    }
}
