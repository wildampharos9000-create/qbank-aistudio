package com.example.data.local

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.longPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.core.stringSetPreferencesKey
import com.example.domain.ReadingProgress
import androidx.datastore.preferences.preferencesDataStore
import com.example.domain.AppSettings
import com.example.domain.CardFilterPreset
import com.example.domain.CardSortOption
import com.example.domain.PaletteOption
import com.example.domain.SavedBrowserSearch
import com.example.domain.ThemeMode
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import org.json.JSONArray
import org.json.JSONObject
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
        val SAVED_SEARCHES_JSON = stringPreferencesKey("saved_searches_json")
        val PACKS_DONE = stringSetPreferencesKey("packs_done")
        val LAST_PACK = stringPreferencesKey("last_pack")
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

    val savedSearchesFlow: Flow<List<SavedBrowserSearch>> = context.settingsDataStore.data.map { prefs ->
        parseSavedSearches(prefs[Keys.SAVED_SEARCHES_JSON])
    }

    /** Reading packs marked done, and the pack last opened (for "Continue" on Review). */
    val readingFlow: Flow<ReadingProgress> = context.settingsDataStore.data.map { prefs ->
        ReadingProgress(done = prefs[Keys.PACKS_DONE].orEmpty(), lastPath = prefs[Keys.LAST_PACK].orEmpty())
    }

    suspend fun setPackDone(path: String, done: Boolean) {
        context.settingsDataStore.edit { prefs ->
            val cur = prefs[Keys.PACKS_DONE].orEmpty()
            prefs[Keys.PACKS_DONE] = if (done) cur + path else cur - path
        }
    }

    suspend fun setLastPack(path: String) {
        context.settingsDataStore.edit { it[Keys.LAST_PACK] = path }
    }

    suspend fun saveBrowserSearch(entry: SavedBrowserSearch) {
        context.settingsDataStore.edit { prefs ->
            val current = parseSavedSearches(prefs[Keys.SAVED_SEARCHES_JSON])
                .filterNot { it.name.equals(entry.name, ignoreCase = true) || it.id == entry.id }
            val updated = listOf(entry) + current
            prefs[Keys.SAVED_SEARCHES_JSON] = encodeSavedSearches(updated)
        }
    }

    suspend fun deleteBrowserSearch(id: String) {
        context.settingsDataStore.edit { prefs ->
            val updated = parseSavedSearches(prefs[Keys.SAVED_SEARCHES_JSON]).filterNot { it.id == id }
            prefs[Keys.SAVED_SEARCHES_JSON] = encodeSavedSearches(updated)
        }
    }

    private fun parseSavedSearches(raw: String?): List<SavedBrowserSearch> {
        if (raw.isNullOrBlank()) return emptyList()
        return try {
            val arr = JSONArray(raw)
            buildList(arr.length()) {
                for (i in 0 until arr.length()) {
                    val o = arr.optJSONObject(i) ?: continue
                    val presetName = o.optString("preset", CardFilterPreset.ALL.name)
                    val preset = CardFilterPreset.entries.firstOrNull { it.name == presetName } ?: CardFilterPreset.ALL
                    val sortKey = o.optString("sort", CardSortOption.BANK.key)
                    val sort = CardSortOption.entries.firstOrNull { it.key == sortKey } ?: CardSortOption.BANK
                    add(
                        SavedBrowserSearch(
                            id = o.optString("id"),
                            name = o.optString("name"),
                            query = o.optString("query"),
                            boardGroup = o.optString("boardGroup").ifBlank { null },
                            subjectArea = o.optString("subjectArea").ifBlank { null },
                            preset = preset,
                            sort = sort,
                            flagFilter = if (o.has("flagFilter") && !o.isNull("flagFilter")) o.optInt("flagFilter") else null,
                            duplicatesOnly = o.optBoolean("duplicatesOnly", false),
                            createdAt = o.optLong("createdAt", 0L),
                            taxSel = o.optJSONArray("taxSel")?.let { a -> List(a.length()) { a.optString(it) } }.orEmpty(),
                        ),
                    )
                }
            }
        } catch (_: Exception) {
            emptyList()
        }
    }

    private fun encodeSavedSearches(list: List<SavedBrowserSearch>): String {
        val arr = JSONArray()
        for (s in list) {
            arr.put(
                JSONObject().apply {
                    put("id", s.id)
                    put("name", s.name)
                    put("query", s.query)
                    if (s.boardGroup != null) put("boardGroup", s.boardGroup)
                    if (s.subjectArea != null) put("subjectArea", s.subjectArea)
                    put("preset", s.preset.name)
                    put("sort", s.sort.key)
                    if (s.flagFilter != null) put("flagFilter", s.flagFilter)
                    put("duplicatesOnly", s.duplicatesOnly)
                    put("createdAt", s.createdAt)
                    if (s.taxSel.isNotEmpty()) put("taxSel", JSONArray(s.taxSel))
                },
            )
        }
        return arr.toString()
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
