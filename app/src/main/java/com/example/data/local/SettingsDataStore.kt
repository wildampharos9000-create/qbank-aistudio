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
import androidx.datastore.preferences.preferencesDataStore
import com.example.domain.AppSettings
import com.example.domain.CardFilterPreset
import com.example.domain.CardSortOption
import com.example.domain.ContentMode
import com.example.domain.ContentUpdateEngine
import com.example.domain.PaletteOption
import com.example.domain.PrimerNoteMeta
import com.example.domain.QBankRepoSyncEngine
import com.example.domain.SavedBrowserSearch
import com.example.domain.SavedNoteSection
import com.example.domain.StudyMode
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
        val STUDY_MODE = stringPreferencesKey("study_mode")
        val PALETTE = stringPreferencesKey("palette")
        val PALETTE_PIPE = stringPreferencesKey("palette_pipe")
        val PALETTE_MESL = stringPreferencesKey("palette_mesl")
        val PALETTE_MDSP = stringPreferencesKey("palette_mdsp")
        val SHUFFLE_OPTIONS = booleanPreferencesKey("shuffle_options")
        val SHUFFLE_SEED = intPreferencesKey("shuffle_seed")
        val NEW_PER_DAY = intPreferencesKey("new_per_day")
        val READER_FONT_STEP = intPreferencesKey("reader_font_step")
        val READER_SERIF = booleanPreferencesKey("reader_serif")
        val GH_OWNER = stringPreferencesKey("gh_owner")
        val GH_REPO = stringPreferencesKey("gh_repo")
        val GH_TOKEN = stringPreferencesKey("gh_token")
        val GH_UPLOAD_ENABLED = booleanPreferencesKey("gh_upload_enabled")
        val LAST_SYNC_AT = longPreferencesKey("last_sync_at")
        val LAST_SYNC_OK = booleanPreferencesKey("last_sync_ok")
        val LAST_SYNC_MSG = stringPreferencesKey("last_sync_msg")
        val SAVED_SEARCHES_JSON = stringPreferencesKey("saved_searches_json")
        val PACKS_DONE = stringSetPreferencesKey("packs_done")
        val LAST_PACK = stringPreferencesKey("last_pack")
        val NOTE_POSITIONS_JSON = stringPreferencesKey("note_positions_json")
        val LAST_NOTE_PATH = stringPreferencesKey("last_note_path")
        val SAVED_SECTIONS_JSON = stringPreferencesKey("saved_sections_json")
        val CONTENT_OWNER = stringPreferencesKey("content_owner")
        val CONTENT_REPO = stringPreferencesKey("content_repo")
        val CONTENT_BRANCH = stringPreferencesKey("content_branch")
        val LAST_CONTENT_CHECK_AT = longPreferencesKey("last_content_check_at")
        val LAST_CONTENT_UPDATE_MSG = stringPreferencesKey("last_content_update_msg")
        val CONTENT_UPDATE_READY = booleanPreferencesKey("content_update_ready")
        val SETUP_COMPLETED = booleanPreferencesKey("setup_completed")
        val CONTENT_MODE = stringPreferencesKey("content_mode")
        val FRESH_START_EPOCH = intPreferencesKey("fresh_start_epoch")
        val TOUR_COMPLETED = booleanPreferencesKey("tour_completed")
        val CONFIRMED_ONLY_STUDY = booleanPreferencesKey("confirmed_only_study")
    }

    val settingsFlow: Flow<AppSettings> = context.settingsDataStore.data.map { prefs ->
        val studyMode = StudyMode.fromCode(prefs[Keys.STUDY_MODE])
        val pipePal = prefs[Keys.PALETTE_PIPE]?.let { PaletteOption.fromKey(it) } ?: StudyMode.PIPE.defaultPalette
        val meslPal = prefs[Keys.PALETTE_MESL]?.let { PaletteOption.fromKey(it) } ?: StudyMode.MESL.defaultPalette
        val mdspPal = prefs[Keys.PALETTE_MDSP]?.let { PaletteOption.fromKey(it) } ?: StudyMode.MDSP.defaultPalette
        val activePal = when (studyMode) {
            StudyMode.PIPE -> pipePal
            StudyMode.MESL -> meslPal
            StudyMode.MDSP -> mdspPal
        }
        AppSettings(
            themeMode = ThemeMode.fromKey(prefs[Keys.THEME_MODE]),
            studyMode = studyMode,
            pipePalette = pipePal,
            meslPalette = meslPal,
            mdspPalette = mdspPal,
            palette = activePal,
            shuffleOptions = prefs[Keys.SHUFFLE_OPTIONS] ?: true,
            shuffleSeed = prefs[Keys.SHUFFLE_SEED] ?: 1,
            newPerDay = prefs[Keys.NEW_PER_DAY] ?: 20,
            readerFontStep = (prefs[Keys.READER_FONT_STEP] ?: 2).coerceIn(0, 4),
            readerSerif = prefs[Keys.READER_SERIF] ?: false,
            ghOwner = prefs[Keys.GH_OWNER]?.trim()?.ifEmpty { ContentUpdateEngine.DEFAULT_CONTENT_OWNER }
                ?: ContentUpdateEngine.DEFAULT_CONTENT_OWNER,
            ghRepo = prefs[Keys.GH_REPO]?.trim()?.ifEmpty { ContentUpdateEngine.DEFAULT_CONTENT_REPO }
                ?: ContentUpdateEngine.DEFAULT_CONTENT_REPO,
            ghToken = prefs[Keys.GH_TOKEN] ?: "",
            ghUploadEnabled = prefs[Keys.GH_UPLOAD_ENABLED] ?: false,
            lastSyncAt = prefs[Keys.LAST_SYNC_AT] ?: 0L,
            lastSyncOk = prefs[Keys.LAST_SYNC_OK] ?: true,
            lastSyncMsg = prefs[Keys.LAST_SYNC_MSG] ?: "",
            contentOwner = prefs[Keys.CONTENT_OWNER]?.trim()?.ifEmpty { ContentUpdateEngine.DEFAULT_CONTENT_OWNER }
                ?: ContentUpdateEngine.DEFAULT_CONTENT_OWNER,
            contentRepo = prefs[Keys.CONTENT_REPO]?.trim()?.ifEmpty { ContentUpdateEngine.DEFAULT_CONTENT_REPO }
                ?: ContentUpdateEngine.DEFAULT_CONTENT_REPO,
            contentBranch = prefs[Keys.CONTENT_BRANCH]?.trim()?.ifEmpty { ContentUpdateEngine.DEFAULT_CONTENT_BRANCH }
                ?: ContentUpdateEngine.DEFAULT_CONTENT_BRANCH,
            lastContentCheckAt = prefs[Keys.LAST_CONTENT_CHECK_AT] ?: 0L,
            lastContentUpdateMsg = prefs[Keys.LAST_CONTENT_UPDATE_MSG] ?: "",
            contentUpdateReady = prefs[Keys.CONTENT_UPDATE_READY] ?: false,
            setupCompleted = prefs[Keys.SETUP_COMPLETED] ?: false,
            contentMode = ContentMode.fromKey(prefs[Keys.CONTENT_MODE]),
            freshStartEpoch = prefs[Keys.FRESH_START_EPOCH] ?: 0,
            tourCompleted = prefs[Keys.TOUR_COMPLETED] ?: false,
            confirmedOnlyStudy = prefs[Keys.CONFIRMED_ONLY_STUDY] ?: false,
        )
    }

    val savedSearchesFlow: Flow<List<SavedBrowserSearch>> = context.settingsDataStore.data.map { prefs ->
        parseSavedSearches(prefs[Keys.SAVED_SEARCHES_JSON])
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
                    val taxArr = o.optJSONArray("taxSel")
                    val taxSel = if (taxArr != null) {
                        buildSet(taxArr.length()) {
                            for (j in 0 until taxArr.length()) {
                                val v = taxArr.optString(j)
                                if (v.isNotBlank()) add(v)
                            }
                        }
                    } else {
                        emptySet()
                    }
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
                            taxSel = taxSel,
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
                    if (s.taxSel.isNotEmpty()) {
                        val ta = JSONArray()
                        for (k in s.taxSel) ta.put(k)
                        put("taxSel", ta)
                    }
                },
            )
        }
        return arr.toString()
    }

    val packsDoneFlow: Flow<Set<String>> = context.settingsDataStore.data.map { prefs ->
        prefs[Keys.PACKS_DONE] ?: emptySet()
    }

    val lastPackFlow: Flow<String> = context.settingsDataStore.data.map { prefs ->
        prefs[Keys.LAST_PACK] ?: ""
    }

    val notePositionsFlow: Flow<Map<String, Float>> = context.settingsDataStore.data.map { prefs ->
        parseNotePositions(prefs[Keys.NOTE_POSITIONS_JSON])
    }

    val lastNotePathFlow: Flow<String> = context.settingsDataStore.data.map { prefs ->
        prefs[Keys.LAST_NOTE_PATH] ?: ""
    }

    val savedSectionsFlow: Flow<List<SavedNoteSection>> = context.settingsDataStore.data.map { prefs ->
        parseSavedSections(prefs[Keys.SAVED_SECTIONS_JSON])
    }

    suspend fun togglePackDone(path: String): Boolean {
        var nowDone = false
        context.settingsDataStore.edit { prefs ->
            val current = (prefs[Keys.PACKS_DONE] ?: emptySet()).toMutableSet()
            nowDone = if (path in current) {
                current.remove(path)
                false
            } else {
                current.add(path)
                true
            }
            prefs[Keys.PACKS_DONE] = current
        }
        return nowDone
    }

    suspend fun setLastPack(path: String) {
        context.settingsDataStore.edit { it[Keys.LAST_PACK] = path }
    }

    suspend fun setLastNotePath(path: String) {
        context.settingsDataStore.edit { it[Keys.LAST_NOTE_PATH] = path }
    }

    suspend fun saveNotePosition(path: String, fraction: Float) {
        val clamped = fraction.coerceIn(0f, 1f)
        context.settingsDataStore.edit { prefs ->
            val current = parseNotePositions(prefs[Keys.NOTE_POSITIONS_JSON]).toMutableMap()
            current[path] = clamped
            prefs[Keys.NOTE_POSITIONS_JSON] = encodeNotePositions(current)
        }
    }

    /** Non-destructively merges imported completed reading packs into DataStore. Returns newly added count. */
    suspend fun mergePacksDone(incoming: Set<String>): Int {
        if (incoming.isEmpty()) return 0
        var added = 0
        context.settingsDataStore.edit { prefs ->
            val current = (prefs[Keys.PACKS_DONE] ?: emptySet()).toMutableSet()
            for (raw in incoming) {
                val clean = raw.trim()
                if (clean.isNotEmpty() && current.add(clean)) {
                    added++
                }
            }
            if (added > 0) {
                prefs[Keys.PACKS_DONE] = current
            }
        }
        return added
    }

    /** Non-destructively merges imported reading positions, keeping the furthest progress per note. */
    suspend fun mergeNotePositions(incoming: Map<String, Float>): Int {
        if (incoming.isEmpty()) return 0
        var updated = 0
        context.settingsDataStore.edit { prefs ->
            val current = parseNotePositions(prefs[Keys.NOTE_POSITIONS_JSON]).toMutableMap()
            for ((rawPath, rawFrac) in incoming) {
                val path = rawPath.trim()
                if (path.isEmpty() || !rawFrac.isFinite()) continue
                val clamped = rawFrac.coerceIn(0f, 1f)
                val prev = current[path]
                if (prev == null || clamped > prev) {
                    current[path] = clamped
                    updated++
                }
            }
            if (updated > 0) {
                prefs[Keys.NOTE_POSITIONS_JSON] = encodeNotePositions(current)
            }
        }
        return updated
    }

    suspend fun toggleSavedSection(section: SavedNoteSection): Boolean {
        var added = false
        context.settingsDataStore.edit { prefs ->
            val current = parseSavedSections(prefs[Keys.SAVED_SECTIONS_JSON])
            val exists = current.any { it.key == section.key }
            val updated = if (exists) {
                added = false
                current.filterNot { it.key == section.key }
            } else {
                added = true
                listOf(section) + current
            }
            prefs[Keys.SAVED_SECTIONS_JSON] = encodeSavedSections(updated)
        }
        return added
    }

    suspend fun removeSavedSection(key: String) {
        context.settingsDataStore.edit { prefs ->
            val updated = parseSavedSections(prefs[Keys.SAVED_SECTIONS_JSON]).filterNot { it.key == key }
            prefs[Keys.SAVED_SECTIONS_JSON] = encodeSavedSections(updated)
        }
    }

    /**
     * Migrates saved reading progress, done marks, last-opened paths, and starred sections
     * using `topic_web/renames.json` so user progress survives pack renames (e.g., dropping
     * legacy M/P/D ladder codes).
     */
    suspend fun migrateRenamedNotePaths(
        renames: List<QBankRepoSyncEngine.TopicWebRename>,
        currentNotes: List<PrimerNoteMeta>,
    ): Int {
        if (renames.isEmpty() || currentNotes.isEmpty()) return 0
        var migratedCount = 0
        context.settingsDataStore.edit { prefs ->
            fun remap(oldPath: String): Pair<String, String>? =
                QBankRepoSyncEngine.resolveRenamedNotePath(oldPath, renames, currentNotes)

            // 1. Done pack paths
            val oldDone = prefs[Keys.PACKS_DONE] ?: emptySet()
            if (oldDone.isNotEmpty()) {
                var doneChanged = false
                val newDone = LinkedHashSet<String>(oldDone.size)
                for (p in oldDone) {
                    val mapped = remap(p)
                    if (mapped != null) {
                        newDone.add(mapped.first)
                        doneChanged = true
                        migratedCount++
                    } else {
                        newDone.add(p)
                    }
                }
                if (doneChanged) prefs[Keys.PACKS_DONE] = newDone
            }

            // 2. Last pack & last note paths
            prefs[Keys.LAST_PACK]?.takeIf { it.isNotBlank() }?.let { lp ->
                remap(lp)?.let { (newPath, _) ->
                    prefs[Keys.LAST_PACK] = newPath
                    migratedCount++
                }
            }
            prefs[Keys.LAST_NOTE_PATH]?.takeIf { it.isNotBlank() }?.let { ln ->
                remap(ln)?.let { (newPath, _) ->
                    prefs[Keys.LAST_NOTE_PATH] = newPath
                    migratedCount++
                }
            }

            // 3. Saved scroll positions
            val oldPositions = parseNotePositions(prefs[Keys.NOTE_POSITIONS_JSON])
            if (oldPositions.isNotEmpty()) {
                var posChanged = false
                val newPositions = LinkedHashMap<String, Float>(oldPositions.size)
                for ((p, frac) in oldPositions) {
                    val mapped = remap(p)
                    if (mapped != null) {
                        val existing = newPositions[mapped.first] ?: 0f
                        newPositions[mapped.first] = maxOf(existing, frac)
                        posChanged = true
                        migratedCount++
                    } else {
                        val existing = newPositions[p] ?: 0f
                        newPositions[p] = maxOf(existing, frac)
                    }
                }
                if (posChanged) prefs[Keys.NOTE_POSITIONS_JSON] = encodeNotePositions(newPositions)
            }

            // 4. Starred note sections
            val oldSections = parseSavedSections(prefs[Keys.SAVED_SECTIONS_JSON])
            if (oldSections.isNotEmpty()) {
                var secChanged = false
                val seenKeys = HashSet<String>(oldSections.size)
                val newSections = ArrayList<SavedNoteSection>(oldSections.size)
                for (sec in oldSections) {
                    val mapped = remap(sec.path)
                    val updated = if (mapped != null) {
                        secChanged = true
                        migratedCount++
                        val newKey = if (sec.heading.isNotBlank()) "${mapped.first}#${sec.heading}" else mapped.first
                        sec.copy(key = newKey, path = mapped.first, noteTitle = mapped.second)
                    } else {
                        sec
                    }
                    if (seenKeys.add(updated.key)) {
                        newSections.add(updated)
                    }
                }
                if (secChanged) prefs[Keys.SAVED_SECTIONS_JSON] = encodeSavedSections(newSections)
            }
        }
        return migratedCount
    }

    private fun parseNotePositions(raw: String?): Map<String, Float> {
        if (raw.isNullOrBlank()) return emptyMap()
        return try {
            val obj = JSONObject(raw)
            val out = LinkedHashMap<String, Float>()
            val keys = obj.keys()
            while (keys.hasNext()) {
                val k = keys.next()
                out[k] = obj.optDouble(k, 0.0).toFloat().coerceIn(0f, 1f)
            }
            out
        } catch (_: Exception) {
            emptyMap()
        }
    }

    private fun encodeNotePositions(map: Map<String, Float>): String {
        val obj = JSONObject()
        for ((k, v) in map) obj.put(k, v.toDouble())
        return obj.toString()
    }

    private fun parseSavedSections(raw: String?): List<SavedNoteSection> {
        if (raw.isNullOrBlank()) return emptyList()
        return try {
            val arr = JSONArray(raw)
            buildList(arr.length()) {
                for (i in 0 until arr.length()) {
                    val o = arr.optJSONObject(i) ?: continue
                    val key = o.optString("key")
                    val path = o.optString("path")
                    if (key.isBlank() || path.isBlank()) continue
                    add(
                        SavedNoteSection(
                            key = key,
                            path = path,
                            heading = o.optString("heading"),
                            noteTitle = o.optString("noteTitle"),
                            savedAt = o.optLong("savedAt", 0L),
                        ),
                    )
                }
            }
        } catch (_: Exception) {
            emptyList()
        }
    }

    private fun encodeSavedSections(list: List<SavedNoteSection>): String {
        val arr = JSONArray()
        for (s in list) {
            arr.put(
                JSONObject().apply {
                    put("key", s.key)
                    put("path", s.path)
                    put("heading", s.heading)
                    put("noteTitle", s.noteTitle)
                    put("savedAt", s.savedAt)
                },
            )
        }
        return arr.toString()
    }

    suspend fun setThemeMode(mode: ThemeMode) {
        context.settingsDataStore.edit { it[Keys.THEME_MODE] = mode.key }
    }

    suspend fun setStudyMode(mode: StudyMode) {
        context.settingsDataStore.edit { it[Keys.STUDY_MODE] = mode.code }
    }

    suspend fun setPalette(palette: PaletteOption) {
        context.settingsDataStore.edit { prefs ->
            val currentMode = StudyMode.fromCode(prefs[Keys.STUDY_MODE])
            prefs[paletteKeyFor(currentMode)] = palette.key
            prefs[Keys.PALETTE] = palette.key
        }
    }

    suspend fun setPaletteForMode(mode: StudyMode, palette: PaletteOption) {
        context.settingsDataStore.edit { prefs ->
            prefs[paletteKeyFor(mode)] = palette.key
            if (StudyMode.fromCode(prefs[Keys.STUDY_MODE]) == mode) {
                prefs[Keys.PALETTE] = palette.key
            }
        }
    }

    private fun paletteKeyFor(mode: StudyMode): Preferences.Key<String> = when (mode) {
        StudyMode.PIPE -> Keys.PALETTE_PIPE
        StudyMode.MESL -> Keys.PALETTE_MESL
        StudyMode.MDSP -> Keys.PALETTE_MDSP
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
            it[Keys.GH_OWNER] = owner.trim()
            it[Keys.GH_REPO] = repo.trim()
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

    suspend fun setGitHubUploadEnabled(enabled: Boolean) {
        context.settingsDataStore.edit {
            it[Keys.GH_UPLOAD_ENABLED] = enabled
        }
    }

    suspend fun saveContentSourceConfig(owner: String, repo: String, branch: String) {
        context.settingsDataStore.edit {
            it[Keys.CONTENT_OWNER] = owner.trim()
            it[Keys.CONTENT_REPO] = repo.trim()
            it[Keys.CONTENT_BRANCH] = branch.trim().ifEmpty { ContentUpdateEngine.DEFAULT_CONTENT_BRANCH }
        }
    }

    /**
     * Atomically saves the unified read-only content repository (owner, repo, branch) and token
     * in a single DataStore transaction so an immediate pull never reads stale values.
     */
    suspend fun saveContentConnection(owner: String, repo: String, branch: String, token: String?) {
        context.settingsDataStore.edit {
            it[Keys.CONTENT_OWNER] = owner.trim()
            it[Keys.CONTENT_REPO] = repo.trim()
            it[Keys.CONTENT_BRANCH] = branch.trim().ifEmpty { ContentUpdateEngine.DEFAULT_CONTENT_BRANCH }
            if (token != null) {
                it[Keys.GH_TOKEN] = token.trim()
            }
        }
    }

    suspend fun recordContentCheck(message: String, updateReady: Boolean? = null) {
        context.settingsDataStore.edit {
            it[Keys.LAST_CONTENT_CHECK_AT] = System.currentTimeMillis()
            it[Keys.LAST_CONTENT_UPDATE_MSG] = message
            if (updateReady != null) {
                it[Keys.CONTENT_UPDATE_READY] = updateReady
            }
        }
    }

    suspend fun setContentUpdateReady(ready: Boolean) {
        context.settingsDataStore.edit {
            it[Keys.CONTENT_UPDATE_READY] = ready
        }
    }

    suspend fun setSetupCompleted(completed: Boolean) {
        context.settingsDataStore.edit {
            it[Keys.SETUP_COMPLETED] = completed
        }
    }

    suspend fun setContentMode(mode: ContentMode) {
        context.settingsDataStore.edit {
            it[Keys.CONTENT_MODE] = mode.key
        }
    }

    suspend fun setFreshStartEpoch(epoch: Int) {
        context.settingsDataStore.edit {
            it[Keys.FRESH_START_EPOCH] = epoch
        }
    }

    suspend fun setTourCompleted(completed: Boolean) {
        context.settingsDataStore.edit {
            it[Keys.TOUR_COMPLETED] = completed
        }
    }

    suspend fun setConfirmedOnlyStudy(enabled: Boolean) {
        context.settingsDataStore.edit {
            it[Keys.CONFIRMED_ONLY_STUDY] = enabled
        }
    }

    suspend fun resetForFreshStart(
        epoch: Int,
        clearPreferences: Boolean,
        clearProgressState: Boolean,
    ) {
        context.settingsDataStore.edit { prefs ->
            if (clearPreferences) {
                val savedSearches = prefs[Keys.SAVED_SEARCHES_JSON]
                val packsDone = prefs[Keys.PACKS_DONE]
                val lastPack = prefs[Keys.LAST_PACK]
                val notePositions = prefs[Keys.NOTE_POSITIONS_JSON]
                val lastNotePath = prefs[Keys.LAST_NOTE_PATH]
                val savedSections = prefs[Keys.SAVED_SECTIONS_JSON]
                prefs.clear()
                if (!clearProgressState) {
                    if (savedSearches != null) prefs[Keys.SAVED_SEARCHES_JSON] = savedSearches
                    if (packsDone != null) prefs[Keys.PACKS_DONE] = packsDone
                    if (lastPack != null) prefs[Keys.LAST_PACK] = lastPack
                    if (notePositions != null) prefs[Keys.NOTE_POSITIONS_JSON] = notePositions
                    if (lastNotePath != null) prefs[Keys.LAST_NOTE_PATH] = lastNotePath
                    if (savedSections != null) prefs[Keys.SAVED_SECTIONS_JSON] = savedSections
                }
            } else if (clearProgressState) {
                prefs.remove(Keys.SAVED_SEARCHES_JSON)
                prefs.remove(Keys.PACKS_DONE)
                prefs.remove(Keys.LAST_PACK)
                prefs.remove(Keys.NOTE_POSITIONS_JSON)
                prefs.remove(Keys.LAST_NOTE_PATH)
                prefs.remove(Keys.SAVED_SECTIONS_JSON)
                prefs.remove(Keys.LAST_CONTENT_UPDATE_MSG)
                prefs.remove(Keys.CONTENT_UPDATE_READY)
            }
            prefs[Keys.FRESH_START_EPOCH] = epoch
            prefs[Keys.SETUP_COMPLETED] = false
            prefs[Keys.CONTENT_MODE] = ContentMode.EMPTY.key
            prefs[Keys.TOUR_COMPLETED] = false
            prefs[Keys.CONTENT_UPDATE_READY] = false
        }
    }
}
