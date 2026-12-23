package com.example.viewmodel

import android.app.Application
import android.net.Uri
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.repository.ContentUpdateResult
import com.example.data.repository.FigureLoadResult
import com.example.data.repository.QBankRepository
import com.example.domain.AppSettings
import com.example.domain.AttemptSummary
import com.example.domain.BankDrillItem
import com.example.domain.CardEditOverride
import com.example.domain.CardFilterPreset
import com.example.domain.CardQuery
import com.example.domain.CardSortOption
import com.example.domain.ContentMode
import com.example.domain.ContentUpdateEngine
import com.example.domain.CustomLectureDrill
import com.example.domain.DrillGradeResult
import com.example.domain.DrillItemSpec
import com.example.domain.DrillItemStat
import com.example.domain.DrillMathEngine
import com.example.domain.DrillPack
import com.example.domain.DrillPackKind
import com.example.domain.DrillSetEngine
import com.example.domain.DrillTier
import com.example.domain.FiledUnder
import com.example.domain.InstantiatedDrillItem
import com.example.domain.LectureDrillAiEngine
import com.example.domain.LectureDrillPref
import com.example.domain.LectureDrillSource
import com.example.domain.LectureDrillVersion
import com.example.domain.LibraryGrouping
import com.example.domain.LocalContentImport
import com.example.domain.MathCursor
import com.example.domain.MathExpressionState
import com.example.domain.PaletteOption
import com.example.domain.PrimerNoteMeta
import com.example.domain.QuestionCard
import com.example.domain.ReadMore
import com.example.domain.RecentEntry
import com.example.domain.ReviewSetEngine
import com.example.domain.SavedBrowserSearch
import com.example.domain.SavedDrillSet
import com.example.domain.SavedNoteSection
import com.example.domain.SavedReviewSet
import com.example.domain.SetupWizardEngine
import com.example.domain.SpacedRepetitionEngine
import com.example.domain.SrsState
import com.example.domain.StudyLoopResolver
import com.example.domain.StudyMode
import com.example.domain.StudyModeScope
import com.example.domain.SubjectAliases
import com.example.domain.SubjectBankMeta
import com.example.domain.Taxonomy
import com.example.domain.ThemeMode
import com.example.domain.TopicNode
import com.example.domain.WikiLinks
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.util.UUID
import kotlin.math.min

@OptIn(FlowPreview::class)
class QBankViewModel(application: Application) : AndroidViewModel(application) {

    private val repo = QBankRepository(application.applicationContext)

    val settings: StateFlow<AppSettings> = repo.settingsFlow.stateIn(
        viewModelScope, SharingStarted.WhileSubscribed(5000), AppSettings(),
    )
    val activeStudyMode: StateFlow<StudyMode> = settings
        .map { it.studyMode }
        .distinctUntilChanged()
        .stateIn(viewModelScope, SharingStarted.Eagerly, StudyMode.PIPE)

    val srsMap: StateFlow<Map<String, SrsState>> = repo.srsMapFlow.stateIn(
        viewModelScope, SharingStarted.WhileSubscribed(5000), emptyMap(),
    )
    val attemptMap: StateFlow<Map<String, AttemptSummary>> = repo.attemptSummaryMapFlow.stateIn(
        viewModelScope, SharingStarted.WhileSubscribed(5000), emptyMap(),
    )
    val bookmarks: StateFlow<Set<String>> = repo.bookmarkSetFlow.stateIn(
        viewModelScope, SharingStarted.WhileSubscribed(5000), emptySet(),
    )
    val userNotes: StateFlow<Map<String, String>> = repo.userNotesMapFlow.stateIn(
        viewModelScope, SharingStarted.WhileSubscribed(5000), emptyMap(),
    )
    val cardEdits: StateFlow<Map<String, CardEditOverride>> = repo.cardEditsMapFlow.stateIn(
        viewModelScope, SharingStarted.WhileSubscribed(5000), emptyMap(),
    )
    val drillProgress: StateFlow<Map<String, Map<String, Pair<Boolean, Int>>>> =
        repo.drillProgressFlow.stateIn(
            viewModelScope, SharingStarted.WhileSubscribed(5000), emptyMap(),
        )
    private val allDrillSets: StateFlow<List<SavedDrillSet>> = repo.drillSetsFlow.stateIn(
        viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList(),
    )
    val drillStats: StateFlow<Map<String, DrillItemStat>> = repo.drillStatsFlow.stateIn(
        viewModelScope, SharingStarted.WhileSubscribed(5000), emptyMap(),
    )
    val lectureDrillSources: StateFlow<List<LectureDrillSource>> = repo.lectureDrillSourcesFlow.stateIn(
        viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList(),
    )
    val lectureDrillVersions: StateFlow<List<LectureDrillVersion>> = repo.lectureDrillVersionsFlow.stateIn(
        viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList(),
    )
    val lectureDrillPrefs: StateFlow<Map<String, LectureDrillPref>> = repo.lectureDrillPrefsFlow.stateIn(
        viewModelScope, SharingStarted.WhileSubscribed(5000), emptyMap(),
    )
    val customLectureDrills: StateFlow<List<CustomLectureDrill>> = repo.customLectureDrillsFlow.stateIn(
        viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList(),
    )
    private val _lectureDrillAiState = MutableStateFlow(LectureDrillAiUiState())
    val lectureDrillAiState: StateFlow<LectureDrillAiUiState> = _lectureDrillAiState.asStateFlow()
    private val allSavedSets: StateFlow<List<SavedReviewSet>> = repo.savedSetsFlow.stateIn(
        viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList(),
    )
    val savedSearches: StateFlow<List<SavedBrowserSearch>> = repo.savedSearchesFlow.stateIn(
        viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList(),
    )
    val packsDone: StateFlow<Set<String>> = repo.packsDoneFlow.stateIn(
        viewModelScope, SharingStarted.WhileSubscribed(5000), emptySet(),
    )
    val lastPackPath: StateFlow<String> = repo.lastPackFlow.stateIn(
        viewModelScope, SharingStarted.WhileSubscribed(5000), "",
    )
    val notePositions: StateFlow<Map<String, Float>> = repo.notePositionsFlow.stateIn(
        viewModelScope, SharingStarted.WhileSubscribed(5000), emptyMap(),
    )
    val lastNotePath: StateFlow<String> = repo.lastNotePathFlow.stateIn(
        viewModelScope, SharingStarted.WhileSubscribed(5000), "",
    )
    private val allSavedSections: StateFlow<List<SavedNoteSection>> = repo.savedSectionsFlow.stateIn(
        viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList(),
    )
    private val allRecents: StateFlow<List<RecentEntry>> = repo.recentItemsFlow.stateIn(
        viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList(),
    )

    private val _subjects = MutableStateFlow<List<SubjectBankMeta>>(emptyList())
    val subjects: StateFlow<List<SubjectBankMeta>> = combine(_subjects, activeStudyMode) { list, mode ->
        list.filter { mode.matchesGroup(it.group) }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    private val _notes = MutableStateFlow<List<PrimerNoteMeta>>(emptyList())
    val allNotes: StateFlow<List<PrimerNoteMeta>> = _notes.asStateFlow()
    val notes: StateFlow<List<PrimerNoteMeta>> = combine(_notes, activeStudyMode) { list, mode ->
        StudyModeScope.filterNotes(list, mode)
    }.flowOn(Dispatchers.Default).stateIn(viewModelScope, SharingStarted.Eagerly, emptyList())

    private val _topicWebEntries = MutableStateFlow<List<LibraryGrouping.TopicWebRoadmapEntry>>(emptyList())
    val topicWebEntries: StateFlow<List<LibraryGrouping.TopicWebRoadmapEntry>> = _topicWebEntries.asStateFlow()

    val savedSections: StateFlow<List<SavedNoteSection>> = combine(allSavedSections, notes) { sections, modeNotes ->
        val paths = modeNotes.mapTo(HashSet()) { it.path }
        StudyModeScope.filterSavedSections(sections, paths)
    }.flowOn(Dispatchers.Default).stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val noteLinkIndex: StateFlow<WikiLinks.NoteLinkIndex> = _notes
        .map { WikiLinks.NoteLinkIndex(it) }
        .flowOn(Dispatchers.Default)
        .stateIn(viewModelScope, SharingStarted.Eagerly, WikiLinks.NoteLinkIndex(emptyList()))

    /** Lowercase subject name -> synced Subject Wiki Reference article (`type == "article"`). */
    val subjectWikiBySubject: StateFlow<Map<String, PrimerNoteMeta>> = _notes
        .map { LibraryGrouping.subjectWikiArticles(it) }
        .flowOn(Dispatchers.Default)
        .stateIn(viewModelScope, SharingStarted.Eagerly, emptyMap())

    private val _topicOutline = MutableStateFlow(Taxonomy.Outline())
    val topicOutline: StateFlow<Taxonomy.Outline> = _topicOutline.asStateFlow()

    private val _subjectFormulaSheet = MutableStateFlow(SubjectFormulaSheetUiState())
    val subjectFormulaSheet: StateFlow<SubjectFormulaSheetUiState> = _subjectFormulaSheet.asStateFlow()
    private val subjectFormulaCache = java.util.concurrent.ConcurrentHashMap<String, List<com.example.domain.SubjectFormulaSheetEngine.SubjectFormulaItem>>()
    @Volatile private var subjectFormulaCacheNotesVersion: Int = -1

    private val _rawCards = MutableStateFlow<List<QuestionCard>>(emptyList())
    private val _isLoadingBank = MutableStateFlow(true)
    val isLoadingBank: StateFlow<Boolean> = _isLoadingBank.asStateFlow()

    val allCards: StateFlow<List<QuestionCard>> = combine(_rawCards, cardEdits) { raw, edits ->
        if (edits.isEmpty()) raw else raw.map { repo.applyEditOverlay(it, edits[it.id]) }
    }.flowOn(Dispatchers.Default).stateIn(viewModelScope, SharingStarted.Eagerly, emptyList())

    /** Cards belonging strictly to the active StudyMode (PIPE, MESL, or MDSP). */
    val modeCards: StateFlow<List<QuestionCard>> = combine(allCards, activeStudyMode) { cards, mode ->
        StudyModeScope.filterCards(cards, mode)
    }.flowOn(Dispatchers.Default).stateIn(viewModelScope, SharingStarted.Eagerly, emptyList())

    private val cardsById: StateFlow<Map<String, QuestionCard>> = allCards
        .map { list -> list.associateBy { it.id } }
        .flowOn(Dispatchers.Default)
        .stateIn(viewModelScope, SharingStarted.Eagerly, emptyMap())

    private val modeCardsById: StateFlow<Map<String, QuestionCard>> = modeCards
        .map { list -> list.associateBy { it.id } }
        .flowOn(Dispatchers.Default)
        .stateIn(viewModelScope, SharingStarted.Eagerly, emptyMap())

    private val _drillPacks = MutableStateFlow<List<DrillPack>>(emptyList())

    /**
     * All drill packs with active Gemini Lecture Drill modifications overlaid onto base packs
     * plus standalone Custom Lecture Drills appended.
     */
    private val effectiveDrillPacks: StateFlow<List<DrillPack>> = combine(
        _drillPacks,
        lectureDrillVersions,
        lectureDrillPrefs,
        customLectureDrills,
    ) { basePacks, versions, prefs, customs ->
        val versionsById = versions.associateBy { it.versionId }
        val activeVersionByBase = versions.filter { it.isActive }.associateBy { it.baseDrillId }

        val overlaidBase = basePacks.map { base ->
            val pref = prefs[base.id]
            val activeVer = when {
                pref != null -> pref.activeVersionId?.let { versionsById[it] }
                else -> activeVersionByBase[base.id]
            }
            if (activeVer != null && activeVer.drillJson.isNotBlank()) {
                runCatching {
                    val parsed = LectureDrillAiEngine.parseDrillPackJson(
                        rawJson = activeVer.drillJson,
                        fallbackId = base.id,
                        fallbackSubject = base.subject,
                        fallbackBoardGroup = base.boardGroup,
                        isCustom = false,
                        isModified = true,
                    )
                    parsed.copy(
                        id = base.id,
                        subject = parsed.subject.ifBlank { base.subject },
                        boardGroup = parsed.boardGroup.ifBlank { base.boardGroup },
                        reviewer = base.reviewer,
                        guide = parsed.guide.ifBlank { base.guide },
                        kind = base.kind,
                        isModifiedLecture = true,
                        isCustomLecture = false,
                    )
                }.getOrDefault(base)
            } else {
                base
            }
        }

        val parsedCustoms = customs.mapNotNull { custom ->
            runCatching {
                LectureDrillAiEngine.parseDrillPackJson(
                    rawJson = custom.drillJson,
                    fallbackId = custom.id,
                    fallbackSubject = custom.subject,
                    fallbackBoardGroup = custom.boardGroup,
                    isCustom = true,
                    isModified = false,
                ).copy(
                    id = custom.id,
                    title = custom.title.ifBlank { "Custom Lecture Drill" },
                    subject = custom.subject,
                    boardGroup = custom.boardGroup,
                    kind = DrillPackKind.LESSON,
                    isCustomLecture = true,
                    isModifiedLecture = false,
                )
            }.getOrNull()
        }

        overlaidBase + parsedCustoms
    }.flowOn(Dispatchers.Default).stateIn(viewModelScope, SharingStarted.Eagerly, emptyList())

    /** Lecture drills (base + modified + custom) and QBank problems drills scoped to the active StudyMode. */
    val drillPacks: StateFlow<List<DrillPack>> = combine(effectiveDrillPacks, _topicOutline, activeStudyMode) { packs, outline, mode ->
        StudyModeScope.filterDrillPacks(packs, outline, mode)
    }.flowOn(Dispatchers.Default).stateIn(viewModelScope, SharingStarted.Eagerly, emptyList())

    /** Confirmed problem-solving cards usable in Phase 10a/10c keypad drills, scoped to active mode. */
    val usableBankProblemCards: StateFlow<List<QuestionCard>> = modeCards
        .map { cards -> cards.filter(BankDrillItem::isUsable) }
        .flowOn(Dispatchers.Default)
        .stateIn(viewModelScope, SharingStarted.Eagerly, emptyList())

    /** Outline-ordered Board group › Subject › Topic (› Subtopic) tree for custom drill sets in active mode. */
    val drillTopicTree: StateFlow<List<DrillSetEngine.DrillBoardGroup>> = combine(
        drillPacks,
        usableBankProblemCards,
        _topicOutline,
    ) { packs, bankCards, outline ->
        DrillSetEngine.buildTopicTree(packs, bankCards, outline)
    }.flowOn(Dispatchers.Default).stateIn(viewModelScope, SharingStarted.Eagerly, emptyList())

    val drillSets: StateFlow<List<SavedDrillSet>> = combine(
        allDrillSets,
        effectiveDrillPacks,
        _topicOutline,
        activeStudyMode,
    ) { sets, packs, outline, mode ->
        StudyModeScope.filterDrillSets(sets, mode, packs, outline)
    }.flowOn(Dispatchers.Default).stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val savedSets: StateFlow<List<SavedReviewSet>> = combine(
        allSavedSets,
        activeStudyMode,
        cardsById,
        _topicOutline,
    ) { sets, mode, byId, outline ->
        StudyModeScope.filterReviewSets(sets, mode, byId, outline)
    }.flowOn(Dispatchers.Default).stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val recents: StateFlow<List<RecentEntry>> = combine(
        combine(allRecents, activeStudyMode, cardsById, ::Triple),
        combine(_notes, effectiveDrillPacks, _topicOutline, ::Triple),
        combine(savedSets, drillSets, ::Pair),
    ) { (recentList, mode, byId), (allNotes, allPacks, outline), (visibleReviewSets, visibleDrillSets) ->
        StudyModeScope.filterRecents(
            recents = recentList,
            mode = mode,
            cardsById = byId,
            notesByPath = allNotes.associateBy { it.path },
            packsById = allPacks.associateBy { it.id },
            outline = outline,
            visibleReviewSetIds = visibleReviewSets.mapTo(HashSet()) { it.id },
            visibleDrillSetIds = visibleDrillSets.mapTo(HashSet()) { it.id },
        )
    }.flowOn(Dispatchers.Default).stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val todayMetrics: StateFlow<TodayMetrics> = combine(
        combine(modeCards, activeStudyMode, _topicOutline, settings) { cards, mode, outline, cfg ->
            listOf(cards, mode, outline, cfg)
        },
        srsMap,
        attemptMap,
        bookmarks,
        cardEdits,
    ) { tuple, srs, attempts, bms, edits ->
        @Suppress("UNCHECKED_CAST")
        val cards = tuple[0] as List<QuestionCard>
        val mode = tuple[1] as StudyMode
        val outline = tuple[2] as Taxonomy.Outline
        val cfg = tuple[3] as AppSettings
        val now = System.currentTimeMillis()
        val modeIds = HashSet<String>(cards.size * 2)
        val confirmedIds = HashSet<String>(cards.size * 2)
        for (c in cards) {
            modeIds.add(c.id)
            if (c.isConfirmed) confirmedIds.add(c.id)
        }

        var due = 0
        var inRotation = 0
        var flagged = 0
        for (id in modeIds) {
            val st = srs[id] ?: continue
            if (st.flagColor > 0) flagged++
            if (!SpacedRepetitionEngine.isNew(st) && !SpacedRepetitionEngine.isHidden(st, now)) {
                inRotation++
                if (st.due <= now && (!cfg.confirmedOnlyStudy || id in confirmedIds)) due++
            }
        }
        val modeBookmarkCount = bms.count { it in modeIds }
        val modeMistakes = attempts.values.count { it.cardId in modeIds && !it.lastCorrect }
        val modeEditedCount = edits.keys.count { it in modeIds }

        var groupTried = 0
        var groupAtt = 0
        var groupCorr = 0
        for (c in cards) {
            val a = attempts[c.id]
            if (a != null && a.totalAttempts > 0) {
                groupTried++
                groupAtt += a.totalAttempts
                groupCorr += a.correctAttempts
            }
        }
        val activeStat = BoardGroupStat(
            group = mode.code,
            label = mode.fullName,
            total = cards.size,
            tried = groupTried,
            accuracyPct = if (groupAtt > 0) ((groupCorr * 100.0) / groupAtt).toInt() else null,
        )

        val bySubject = cards.groupBy { it.subjectArea.ifBlank { "General" } }
        val orderedSubjects = bySubject.keys.sortedWith(
            compareBy<String> { outline.subjectPosition[it.lowercase()] ?: Int.MAX_VALUE }
                .thenBy { it.lowercase() },
        )
        val subjectStats = orderedSubjects.map { subj ->
            val subjCards = bySubject[subj].orEmpty()
            var tried = 0
            var totalAtt = 0
            var totalCorr = 0
            for (c in subjCards) {
                val a = attempts[c.id]
                if (a != null && a.totalAttempts > 0) {
                    tried++
                    totalAtt += a.totalAttempts
                    totalCorr += a.correctAttempts
                }
            }
            SubjectProgressStat(
                group = mode.code,
                subject = subj,
                total = subjCards.size,
                tried = tried,
                accuracyPct = if (totalAtt > 0) ((totalCorr * 100.0) / totalAtt).toInt() else null,
            )
        }

        TodayMetrics(
            dueCount = due,
            inRotationCount = inRotation,
            bookmarkCount = modeBookmarkCount,
            mistakeCount = modeMistakes,
            flaggedCount = flagged,
            editedCount = modeEditedCount,
            totalCards = cards.size,
            groupStats = listOf(activeStat),
            activeGroupStat = activeStat,
            subjectStats = subjectStats,
        )
    }.flowOn(Dispatchers.Default).stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), TodayMetrics())

    /** Five-level filing tree scoped to the active StudyMode. */
    val topicTree: StateFlow<List<TopicNode>> = combine(modeCards, _topicOutline) { cards, outline ->
        Taxonomy.buildTree(cards, outline)
    }.flowOn(Dispatchers.Default).stateIn(viewModelScope, SharingStarted.Eagerly, emptyList())

    /** Matching card counts per saved card set within the active StudyMode, computed off the main thread. */
    val setMatchCounts: StateFlow<Map<String, Int>> = combine(
        combine(savedSets, modeCards, modeCardsById, ::Triple),
        combine(topicTree, srsMap, attemptMap, ::Triple),
        bookmarks,
    ) { (sets, cards, byId), (tree, srs, attempts), bms ->
        if (sets.isEmpty() || cards.isEmpty()) return@combine emptyMap()
        val now = System.currentTimeMillis()
        sets.associate { set ->
            set.id to ReviewSetEngine.matchingCards(
                set = set,
                allCards = cards,
                cardsById = byId,
                topicTree = tree,
                srsMap = srs,
                attemptMap = attempts,
                bookmarks = bms,
                now = now,
                excludeHidden = false,
            ).size
        }
    }.flowOn(Dispatchers.Default).stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyMap())

    // Navigation & overlays
    private val _currentTab = MutableStateFlow(MainTab.TODAY)
    val currentTab: StateFlow<MainTab> = _currentTab.asStateFlow()

    private val _cardsSetsExpanded = MutableStateFlow(false)
    val cardsSetsExpanded: StateFlow<Boolean> = _cardsSetsExpanded.asStateFlow()

    private val _drillSetsExpanded = MutableStateFlow(false)
    val drillSetsExpanded: StateFlow<Boolean> = _drillSetsExpanded.asStateFlow()

    // Overlay back-stack so Drill -> Read more -> Back returns to the exact in-progress drill.
    private val _overlayStack = MutableStateFlow<List<ActiveOverlay>>(emptyList())
    val overlay: StateFlow<ActiveOverlay> = _overlayStack
        .map { it.lastOrNull() ?: ActiveOverlay.None }
        .stateIn(viewModelScope, SharingStarted.Eagerly, ActiveOverlay.None)

    private var readMoreJob: Job? = null
    private val noteHeadingsCache = HashMap<String, List<ReadMore.HeadingInfo>>()
    private var lastBankDrillCount: Int = 10
    private var lastBankBoardGroup: String? = null
    private var lastBankSubject: String? = null

    // Study session
    private val _studySession = MutableStateFlow<StudySessionState?>(null)
    val studySession: StateFlow<StudySessionState?> = _studySession.asStateFlow()

    // Drill session
    private val _drillSession = MutableStateFlow<DrillSessionState?>(null)
    val drillSession: StateFlow<DrillSessionState?> = _drillSession.asStateFlow()

    // Note reader
    private val _noteReader = MutableStateFlow(NoteReaderState())
    val noteReader: StateFlow<NoteReaderState> = _noteReader.asStateFlow()

    // Card browser filter & results (offloaded to Dispatchers.Default)
    private val _browserFilter = MutableStateFlow(BrowserFilterState())
    val browserFilter: StateFlow<BrowserFilterState> = _browserFilter.asStateFlow()

    val browserQueryErrors: StateFlow<List<String>> = _browserFilter
        .map { CardQuery.parseQuery(it.query).errors }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val filteredBrowserCards: StateFlow<List<QuestionCard>> = combine(
        combine(modeCards, topicTree, ::Pair),
        _browserFilter.debounce(120),
        srsMap,
        attemptMap,
        bookmarks,
    ) { (cards, tree), filter, srs, attempts, bms ->
        val now = System.currentTimeMillis()
        val parsed = CardQuery.parseQuery(filter.query)
        val evalCtx = CardQuery.CardEvalContext(
            srsMap = srs,
            attemptMap = attempts,
            bookmarks = bms,
            now = now,
        )
        val taxIds = if (filter.taxSel.isEmpty()) {
            null
        } else {
            val upgraded = Taxonomy.upgradeKeys(tree, filter.taxSel)
            Taxonomy.cascadeCardIds(tree, upgraded)
        }
        val baseMatched = cards.asSequence().filter { card ->
            if (taxIds != null && card.id !in taxIds) return@filter false
            if (filter.boardGroup != null && !card.group.equals(filter.boardGroup, ignoreCase = true)) return@filter false
            if (filter.subjectArea != null && !card.subjectArea.equals(filter.subjectArea, ignoreCase = true)) return@filter false
            val st = srs[card.id]
            val att = attempts[card.id]
            if (filter.flagFilter != null && (st?.flagColor ?: 0) != filter.flagFilter) return@filter false
            val presetOk = when (filter.preset) {
                CardFilterPreset.ALL -> true
                CardFilterPreset.DUE -> SpacedRepetitionEngine.isDue(st, now)
                CardFilterPreset.ROTATION -> st != null && !SpacedRepetitionEngine.isNew(st) && !SpacedRepetitionEngine.isHidden(st, now)
                CardFilterPreset.NEW -> SpacedRepetitionEngine.isNew(st) && !SpacedRepetitionEngine.isHidden(st, now)
                CardFilterPreset.BOOKMARKED -> card.id in bms
                CardFilterPreset.MISTAKES -> att != null && !att.lastCorrect
                CardFilterPreset.FLAGGED -> (st?.flagColor ?: 0) > 0
                CardFilterPreset.EDITED -> card.edited
                CardFilterPreset.SUSPENDED -> st?.suspended == true
                CardFilterPreset.BURIED -> st != null && st.buriedUntil > now
            }
            if (!presetOk) return@filter false
            parsed.matches(card, evalCtx)
        }.toList()

        val matched = if (filter.duplicatesOnly) {
            val dupKeys = CardQuery.duplicateKeys(baseMatched)
            baseMatched.filter { CardQuery.dupKey(it) in dupKeys }
        } else {
            baseMatched
        }

        if (filter.duplicatesOnly && filter.sort == CardSortOption.BANK) {
            matched.sortedBy { CardQuery.dupKey(it) }
        } else {
            when (filter.sort) {
                CardSortOption.BANK -> matched
                CardSortOption.AZ -> matched.sortedBy { it.q.lowercase() }
                CardSortOption.WRONG -> matched.sortedByDescending { c ->
                    val a = attempts[c.id]
                    when {
                        a != null && !a.lastCorrect -> 2
                        a != null -> 1
                        else -> 0
                    }
                }
                CardSortOption.UNTRIED -> matched.sortedBy { c -> attempts[c.id]?.totalAttempts ?: 0 }
                CardSortOption.DUE -> matched.sortedBy { c ->
                    val st = srs[c.id]
                    if (st == null || SpacedRepetitionEngine.isNew(st)) Long.MAX_VALUE else st.due
                }
                CardSortOption.AREA -> matched.sortedBy { "${it.group}|${it.subjectArea}|${it.topic}" }
            }
        }
    }.flowOn(Dispatchers.Default).stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    // Global Search
    private val _globalQuery = MutableStateFlow("")
    val globalQuery: StateFlow<String> = _globalQuery.asStateFlow()

    val globalSearchResult: StateFlow<GlobalSearchResult> = combine(
        _globalQuery.debounce(150),
        modeCards,
        notes,
    ) { query, cards, noteList ->
        val q = query.trim().lowercase()
        if (q.length < 2) {
            GlobalSearchResult(query = query)
        } else {
            val matchedNotes = noteList.filter {
                com.example.domain.LibraryGrouping.isLibraryNote(it) && (
                    it.title.lowercase().contains(q) ||
                        it.subject.lowercase().contains(q) ||
                        it.boardGroup.lowercase().contains(q)
                    )
            }.take(30)
            var totalQ = 0
            val topQ = ArrayList<QuestionCard>(80)
            for (c in cards) {
                if (c.q.lowercase().contains(q) ||
                    c.subjectArea.lowercase().contains(q) ||
                    c.topic.lowercase().contains(q) ||
                    c.answerText.lowercase().contains(q)
                ) {
                    totalQ++
                    if (topQ.size < 80) topQ.add(c)
                }
            }
            GlobalSearchResult(
                query = query,
                questions = topQ,
                totalQuestionMatches = totalQ,
                notes = matchedNotes,
            )
        }
    }.flowOn(Dispatchers.Default).stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), GlobalSearchResult())

    // Sync busy state & messages
    private val _isSyncing = MutableStateFlow(false)
    val isSyncing: StateFlow<Boolean> = _isSyncing.asStateFlow()

    private val _isImportingSync = MutableStateFlow(false)
    val isImportingSync: StateFlow<Boolean> = _isImportingSync.asStateFlow()

    private val _isCheckingContent = MutableStateFlow(false)
    val isCheckingContent: StateFlow<Boolean> = _isCheckingContent.asStateFlow()

    private val _contentCheckProgress = MutableStateFlow<String?>(null)
    val contentCheckProgress: StateFlow<String?> = _contentCheckProgress.asStateFlow()

    private val _hasDownloadedContent = MutableStateFlow(repo.hasDownloadedContent())
    val hasDownloadedContent: StateFlow<Boolean> = _hasDownloadedContent.asStateFlow()

    private val _localImportProgress = MutableStateFlow<String?>(null)
    val localImportProgress: StateFlow<String?> = _localImportProgress.asStateFlow()

    // Interactive Fresh-Start Setup & Guided Tour state
    private val _isSetupReady = MutableStateFlow(false)
    val isSetupReady: StateFlow<Boolean> = _isSetupReady.asStateFlow()

    private val _showSetupWizard = MutableStateFlow(false)
    val showSetupWizard: StateFlow<Boolean> = _showSetupWizard.asStateFlow()

    private val _setupStep = MutableStateFlow(SetupWizardEngine.SetupStep.WELCOME)
    val setupStep: StateFlow<SetupWizardEngine.SetupStep> = _setupStep.asStateFlow()

    private val _setupSelectedContent = MutableStateFlow(ContentMode.EMPTY)
    val setupSelectedContent: StateFlow<ContentMode> = _setupSelectedContent.asStateFlow()

    private val _setupWantTour = MutableStateFlow(true)
    val setupWantTour: StateFlow<Boolean> = _setupWantTour.asStateFlow()

    private val _setupCanDismiss = MutableStateFlow(false)
    val setupCanDismiss: StateFlow<Boolean> = _setupCanDismiss.asStateFlow()

    private val _setupImportSummary = MutableStateFlow<String?>(null)
    val setupImportSummary: StateFlow<String?> = _setupImportSummary.asStateFlow()

    private val _activeTourStep = MutableStateFlow<SetupWizardEngine.TourStep?>(null)
    val activeTourStep: StateFlow<SetupWizardEngine.TourStep?> = _activeTourStep.asStateFlow()

    private val _snackbarMessages = MutableSharedFlow<String>(extraBufferCapacity = 4)
    val snackbarMessages: SharedFlow<String> = _snackbarMessages.asSharedFlow()

    init {
        bootstrapFreshStartAndContent()
        startDrillTimerLoop()
    }

    private fun bootstrapFreshStartAndContent() {
        viewModelScope.launch {
            val cfg = repo.settingsFlow.first()
            if (SetupWizardEngine.needsFreshStartReset(cfg.freshStartEpoch)) {
                val preserveExisting = cfg.setupCompleted || repo.hasAnyUserStudyData()
                if (preserveExisting) {
                    repo.setFreshStartEpoch(SetupWizardEngine.CURRENT_FRESH_START_EPOCH)
                    loadContentForMode(cfg.contentMode)
                    _isSetupReady.value = true
                    if (cfg.contentMode == ContentMode.IMPORTED &&
                        ContentUpdateEngine.hasConfiguredSource(cfg.contentOwner, cfg.contentRepo)
                    ) {
                        scheduleDailyContentCheck()
                    }
                } else {
                    repo.performFreshStartReset(
                        options = SetupWizardEngine.FreshStartOptions(),
                        epoch = SetupWizardEngine.CURRENT_FRESH_START_EPOCH,
                    )
                    clearLoadedContentInMemory()
                    _hasDownloadedContent.value = repo.hasDownloadedContent()
                    _setupSelectedContent.value = ContentMode.EMPTY
                    _setupStep.value = SetupWizardEngine.SetupStep.WELCOME
                    _setupWantTour.value = true
                    _setupCanDismiss.value = false
                    _setupImportSummary.value = null
                    _showSetupWizard.value = true
                    _isSetupReady.value = true
                }
            } else if (!cfg.setupCompleted) {
                loadContentForMode(cfg.contentMode)
                _setupSelectedContent.value = if (cfg.contentMode == ContentMode.IMPORTED && repo.hasDownloadedContent()) {
                    ContentMode.IMPORTED
                } else {
                    ContentMode.EMPTY
                }
                _setupStep.value = SetupWizardEngine.SetupStep.WELCOME
                _setupWantTour.value = !cfg.tourCompleted
                _setupCanDismiss.value = false
                _showSetupWizard.value = true
                _isSetupReady.value = true
            } else {
                loadContentForMode(cfg.contentMode)
                _isSetupReady.value = true
                if (cfg.contentMode == ContentMode.IMPORTED &&
                    ContentUpdateEngine.hasConfiguredSource(cfg.contentOwner, cfg.contentRepo)
                ) {
                    scheduleDailyContentCheck()
                }
            }
        }
    }

    private fun clearLoadedContentInMemory() {
        synchronized(noteHeadingsCache) { noteHeadingsCache.clear() }
        _subjects.value = emptyList()
        _notes.value = emptyList()
        _topicWebEntries.value = emptyList()
        _drillPacks.value = emptyList()
        _topicOutline.value = Taxonomy.Outline()
        _rawCards.value = emptyList()
        _isLoadingBank.value = false
    }

    private fun startDrillTimerLoop() {
        viewModelScope.launch {
            combine(overlay, _drillSession) { ov, st ->
                ov == ActiveOverlay.DrillRunner && st != null && !st.completed && !st.itemTimerStopped
            }.distinctUntilChanged().collectLatest { running ->
                if (running) {
                    while (true) {
                        delay(1000L)
                        _drillSession.update { cur ->
                            if (cur != null && !cur.completed && !cur.itemTimerStopped) {
                                cur.copy(itemElapsedSec = cur.itemElapsedSec + 1)
                            } else cur
                        }
                    }
                }
            }
        }
    }

    private fun loadContentForMode(mode: ContentMode) {
        viewModelScope.launch {
            if (mode == ContentMode.EMPTY || !repo.hasDownloadedContent()) {
                clearLoadedContentInMemory()
                _hasDownloadedContent.value = repo.hasDownloadedContent()
                return@launch
            }
            _isLoadingBank.value = true
            synchronized(noteHeadingsCache) { noteHeadingsCache.clear() }
            runCatching { repo.ensureNativeIndexesUpToDate() }
            val (_, subjList) = runCatching { repo.loadBankIndex(downloadedOnly = true) }
                .getOrDefault(0 to emptyList())
            _subjects.value = subjList
            val loadedNotes = runCatching { repo.loadNotesIndex(downloadedOnly = true) }
                .getOrDefault(emptyList())
            _notes.value = loadedNotes
            _topicWebEntries.value = runCatching {
                repo.loadTopicWebEntries(loadedNotes, downloadedOnly = true)
            }.getOrDefault(emptyList())
            _drillPacks.value = runCatching { repo.loadDrillPacks(downloadedOnly = true) }
                .getOrDefault(emptyList())
            val outlineText = runCatching { repo.loadTopicOutline(downloadedOnly = true) }.getOrDefault("")
            _topicOutline.value = withContext(Dispatchers.Default) { Taxonomy.parseOutline(outlineText) }
            val questions = runCatching { repo.loadAllQuestions(subjList, downloadedOnly = true) }
                .getOrDefault(emptyList())
            _rawCards.value = questions
            _hasDownloadedContent.value = repo.hasDownloadedContent()
            _isLoadingBank.value = false
        }
    }

    private fun scheduleDailyContentCheck() {
        viewModelScope.launch {
            val cfg = repo.settingsFlow.first()
            if (cfg.contentMode == ContentMode.EMPTY || !cfg.setupCompleted) return@launch
            if (!ContentUpdateEngine.hasConfiguredSource(cfg.contentOwner, cfg.contentRepo)) return@launch
            if (cfg.contentUpdateReady) return@launch
            if (!ContentUpdateEngine.shouldAutoCheck(cfg.lastContentCheckAt, System.currentTimeMillis())) {
                return@launch
            }
            checkForContentUpdates(manual = false)
        }
    }

    fun getCardById(cardId: String): QuestionCard? = cardsById.value[cardId]

    fun getRawCardById(cardId: String): QuestionCard? = _rawCards.value.firstOrNull { it.id == cardId }

    private fun setRootOverlay(o: ActiveOverlay) {
        _overlayStack.value = if (o == ActiveOverlay.None) emptyList() else listOf(o)
    }

    fun selectTab(tab: MainTab) {
        _currentTab.value = tab
        setRootOverlay(ActiveOverlay.None)
    }

    fun setCardsSetsExpanded(expanded: Boolean) {
        _cardsSetsExpanded.value = expanded
    }

    fun setDrillSetsExpanded(expanded: Boolean) {
        _drillSetsExpanded.value = expanded
    }

    fun openCardSetsOnCardsTab() {
        _cardsSetsExpanded.value = true
        _currentTab.value = MainTab.CARDS
        setRootOverlay(ActiveOverlay.None)
    }

    fun closeOverlay() {
        _overlayStack.update { stack ->
            if (stack.isEmpty()) emptyList() else stack.dropLast(1)
        }
    }

    fun openGlobalSearch() {
        setRootOverlay(ActiveOverlay.GlobalSearch)
    }

    fun openSettings() {
        setRootOverlay(ActiveOverlay.Settings)
    }

    fun openTopicBrowser() {
        setRootOverlay(ActiveOverlay.TopicBrowser)
    }

    fun openSetEditor(setId: String? = null) {
        setRootOverlay(ActiveOverlay.SetEditor(setId))
    }

    fun openDrillSetEditor(setId: String? = null) {
        setRootOverlay(ActiveOverlay.DrillSetEditor(setId))
    }

    fun openCardBrowser() {
        setRootOverlay(ActiveOverlay.CardBrowser)
    }

    /** Study the cards under one outline node: due cards first, then cards never tried, then the rest. */
    fun studyTopic(node: TopicNode) {
        val now = System.currentTimeMillis()
        val srs = srsMap.value
        val attempts = attemptMap.value
        val visible = node.cardIds.filter { !SpacedRepetitionEngine.isHidden(srs[it], now) }
        val due = visible.filter { srs[it] != null && SpacedRepetitionEngine.isDue(srs[it], now) }
        val untried = visible.filter { it !in due && attempts[it] == null }.shuffled()
        val rest = visible.filter { it !in due && attempts[it] != null }.shuffled()
        viewModelScope.launch { repo.touchRecent("Topic", node.path.joinToString(" › "), "topic", node.path.joinToString("|")) }
        startPracticeIds(node.name, due + untried + rest)
    }

    fun openQuestionDetail(cardId: String, contextIds: List<String> = listOf(cardId)) {
        val card = getCardById(cardId)
        if (card != null) {
            viewModelScope.launch {
                repo.touchRecent("Card", card.q.take(64), "question", card.id)
            }
        }
        setRootOverlay(ActiveOverlay.QuestionDetail(cardId, contextIds.ifEmpty { listOf(cardId) }))
    }

    fun openNote(meta: PrimerNoteMeta, heading: String? = null) {
        val savedFraction = if (heading == null) (notePositions.value[meta.path] ?: 0f) else 0f
        val readerOverlay = ActiveOverlay.NoteReader(meta, heading)
        _overlayStack.update { stack ->
            when (stack.lastOrNull()) {
                is ActiveOverlay.DrillRunner,
                is ActiveOverlay.StudySession,
                is ActiveOverlay.QuestionDetail,
                is ActiveOverlay.GlobalSearch -> stack + readerOverlay
                is ActiveOverlay.NoteReader -> stack.dropLast(1) + readerOverlay
                else -> listOf(readerOverlay)
            }
        }
        _noteReader.value = NoteReaderState(
            meta = meta,
            isLoading = true,
            targetHeading = heading,
            initialScrollFraction = savedFraction,
        )
        viewModelScope.launch {
            repo.touchRecent("Note", meta.title, "note", meta.path)
            repo.setLastNotePath(meta.path)
            if (meta.type == "pack") {
                repo.setLastPack(meta.path)
            }
            val downloadedOnly = settings.value.contentMode == ContentMode.IMPORTED
            val body = repo.loadNoteBody(meta.path, downloadedOnly)
            val headings = parseNoteHeadings(body)
            _noteReader.value = NoteReaderState(
                meta = meta,
                body = body,
                headings = headings,
                isLoading = false,
                targetHeading = heading,
                initialScrollFraction = savedFraction,
            )
            // Resolve 360° Study Loop context asynchronously so Reader opens instantaneously
            val cardsSnapshot = allCards.value
            val drillsSnapshot = effectiveDrillPacks.value
            val srsSnapshot = srsMap.value
            val attemptsSnapshot = attemptMap.value
            val wikiMaps = repo.loadWikiMaps(meta.subject.ifBlank { meta.title })
            val loopCtx = kotlinx.coroutines.withContext(Dispatchers.Default) {
                StudyLoopResolver.resolveForNote(
                    note = meta,
                    markdown = body,
                    allCards = cardsSnapshot,
                    drillPacks = drillsSnapshot,
                    srsMap = srsSnapshot,
                    attemptMap = attemptsSnapshot,
                    wikiSectionToBankTopics = wikiMaps,
                )
            }
            _noteReader.update { cur ->
                if (cur.meta?.path == meta.path) cur.copy(studyLoop = loopCtx) else cur
            }
        }
    }

    /** Launches an Anki study session for the current Reader note's matched cards, pushing on top of Reader. */
    fun startStudyLoopCards() {
        val reader = _noteReader.value
        val meta = reader.meta ?: return
        val ids = reader.studyLoop.matchedCardIds
        if (ids.isEmpty()) {
            emitToast("No matching cards for this topic yet.")
            return
        }
        launchStudySession(
            title = meta.title,
            mode = "srs",
            ids = ids.take(50),
            pushOnTop = true,
        )
    }

    /** Launches the companion Drill pack for the current Reader note, pushing on top of Reader. */
    fun startStudyLoopDrill() {
        val pack = _noteReader.value.studyLoop.companionDrill ?: return
        startDrillPack(pack = pack, pushOnTop = true)
    }

    /** Finds a companion DrillPack for a Reviewer or Reading Pack (used on Review tab badges). */
    fun findCompanionDrillForNote(note: PrimerNoteMeta): DrillPack? =
        StudyLoopResolver.findCompanionDrill(note, effectiveDrillPacks.value)

    /** Opens a note by its relative path (used by Subject Formula Sheet "Open pack"). */
    fun openNoteByPath(path: String) {
        val meta = _notes.value.firstOrNull { it.path == path } ?: return
        openNote(meta)
    }

    /** Dismisses the Subject-Wide Formula Sheet modal. */
    fun dismissSubjectFormulaSheet() {
        _subjectFormulaSheet.value = _subjectFormulaSheet.value.copy(visible = false)
    }

    /** Aggregates all formulas across reading packs and fallback reviewers for one canonical subject. */
    fun openSubjectFormulaSheet(subject: String) {
        val canon = SubjectAliases.canonicalSubject(subject, _topicOutline.value)
        val notesSnapshot = _notes.value
        val drillsSnapshot = effectiveDrillPacks.value
        val version = 31 * notesSnapshot.hashCode() + drillsSnapshot.hashCode()
        if (subjectFormulaCacheNotesVersion != version) {
            subjectFormulaCache.clear()
            subjectFormulaCacheNotesVersion = version
        }
        val cached = subjectFormulaCache[canon.lowercase()]
        if (cached != null) {
            _subjectFormulaSheet.value = SubjectFormulaSheetUiState(
                visible = true,
                loading = false,
                subject = canon,
                items = cached,
            )
            return
        }
        _subjectFormulaSheet.value = SubjectFormulaSheetUiState(
            visible = true,
            loading = true,
            subject = canon,
            items = emptyList(),
        )
        viewModelScope.launch(Dispatchers.IO) {
            val downloadedOnly = settings.value.contentMode == ContentMode.IMPORTED
            val targets = notesSnapshot.filter { meta ->
                (meta.type == "pack" || meta.type == "reviewer" || meta.type == "formula-sheet") &&
                    SubjectAliases.canonicalSubject(meta.subject, _topicOutline.value)
                        .equals(canon, ignoreCase = true)
            }
            val loaded = targets.map { meta ->
                val body = runCatching { repo.loadNoteBody(meta.path, downloadedOnly) }.getOrDefault("")
                val drill = StudyLoopResolver.findCompanionDrill(meta, drillsSnapshot)
                Triple(meta, body, drill)
            }
            val items = com.example.domain.SubjectFormulaSheetEngine.buildSubjectFormulas(canon, loaded)
            subjectFormulaCache[canon.lowercase()] = items
            if (_subjectFormulaSheet.value.visible && _subjectFormulaSheet.value.subject == canon) {
                _subjectFormulaSheet.value = SubjectFormulaSheetUiState(
                    visible = true,
                    loading = false,
                    subject = canon,
                    items = items,
                )
            }
        }
    }

    /** Resolves the best teaching Reading Pack, Reviewer, or Subject Wiki Reference for a card. */
    fun resolveNoteForCard(card: QuestionCard): PrimerNoteMeta? =
        StudyLoopResolver.findNoteForCard(card, _notes.value, noteLinkIndex.value)?.first

    /** Opens the best matching teaching note & heading for a Question Bank card (completes 360° loop). */
    fun openReadPackForCard(card: QuestionCard) {
        val resolved = StudyLoopResolver.findNoteForCard(card, _notes.value, noteLinkIndex.value)
        if (resolved == null) {
            emitToast("No matching reading pack yet.")
            return
        }
        val (note, explicitHeading) = resolved
        if (!explicitHeading.isNullOrBlank()) {
            openNote(note, heading = explicitHeading)
            return
        }
        viewModelScope.launch {
            val downloadedOnly = settings.value.contentMode == ContentMode.IMPORTED
            val body = repo.loadNoteBody(note.path, downloadedOnly)
            val headings = ReadMore.parseHeadings(body)
            val headingQuery = card.subsubtopic.ifBlank { card.subtopic.ifBlank { card.topic } }
            val picked = if (headingQuery.isNotBlank()) ReadMore.pickHeading(headingQuery, headings) else null
            openNote(note, heading = picked)
        }
    }

    /**
     * Opens the Subject Wiki Reference article for [subject], jumping directly to the heading
     * that best matches [topicTitle] when available (used when tapping an unwritten Topic Web topic).
     */
    fun openWikiReferenceForTopic(subject: String, topicTitle: String) {
        val wiki = SubjectAliases.resolveWikiArticle(
            subject = subject,
            wikiBySubject = subjectWikiBySubject.value,
            outline = _topicOutline.value,
        )
        if (wiki == null) {
            emitToast("No Subject Reference available yet.")
            return
        }
        viewModelScope.launch {
            val downloadedOnly = settings.value.contentMode == ContentMode.IMPORTED
            val body = repo.loadNoteBody(wiki.path, downloadedOnly)
            val headings = ReadMore.parseHeadings(body)
            val picked = if (topicTitle.isNotBlank()) ReadMore.pickHeading(topicTitle, headings) else null
            openNote(wiki, heading = picked)
        }
    }

    /** Returns Question Bank card IDs matching an unwritten/planned Topic Web topic (Due -> New -> Rest). */
    fun findMatchingCardsForPlannedTopic(meta: PrimerNoteMeta): List<String> =
        StudyLoopResolver.matchCardsForNote(
            note = meta,
            allCards = allCards.value,
            srsMap = srsMap.value,
            attemptMap = attemptMap.value,
        )

    /** Starts an Anki review session for cards matching an unwritten/planned Topic Web topic. */
    fun studyPlannedTopicCards(topicTitle: String, cardIds: List<String>) {
        if (cardIds.isEmpty()) {
            emitToast("No matching cards for this topic yet.")
            return
        }
        launchStudySession(
            title = topicTitle,
            mode = "srs",
            ids = cardIds.take(50),
            pushOnTop = false,
        )
    }

    fun resolveWikilink(target: String): PrimerNoteMeta? {
        val parsed = WikiLinks.parseTarget(target)
        if (parsed.noteName.isEmpty()) {
            return if (parsed.heading != null) _noteReader.value.meta else null
        }
        return noteLinkIndex.value.resolve(target)
    }

    fun openWikilink(target: String) {
        val parsed = WikiLinks.parseTarget(target)
        if (parsed.noteName.isEmpty() && parsed.heading != null) {
            val current = _noteReader.value.meta ?: return
            _noteReader.update { it.copy(targetHeading = parsed.heading) }
            val readerOverlay = ActiveOverlay.NoteReader(current, parsed.heading)
            _overlayStack.update { stack ->
                if (stack.lastOrNull() is ActiveOverlay.NoteReader) stack.dropLast(1) + readerOverlay
                else stack + readerOverlay
            }
            return
        }
        val meta = noteLinkIndex.value.resolve(target) ?: return
        openNote(meta, heading = parsed.heading)
    }

    fun saveNotePosition(path: String, fraction: Float) {
        viewModelScope.launch {
            repo.saveNotePosition(path, fraction)
        }
    }

    fun togglePackDone(path: String) {
        viewModelScope.launch {
            val done = repo.togglePackDone(path)
            emitToast(if (done) "Marked done" else "Marked not done")
        }
    }

    fun toggleSavedSection(path: String, heading: String, noteTitle: String) {
        val cleanHeading = heading.trim()
        val key = if (cleanHeading.isNotEmpty()) "$path#$cleanHeading" else path
        viewModelScope.launch {
            val added = repo.toggleSavedSection(
                SavedNoteSection(
                    key = key,
                    path = path,
                    heading = cleanHeading,
                    noteTitle = noteTitle,
                ),
            )
            emitToast(if (added) "Saved section" else "Removed saved section")
        }
    }

    fun removeSavedSection(key: String) {
        viewModelScope.launch {
            repo.removeSavedSection(key)
            emitToast("Removed saved section")
        }
    }

    fun renameTopicNode(nodePath: List<String>, newName: String) {
        val cleanName = newName.trim()
        if (cleanName.isEmpty() || nodePath.size !in 3..5) return
        viewModelScope.launch {
            val edits = withContext(Dispatchers.Default) {
                val planned = FiledUnder.buildRenameEdits(allCards.value, nodePath, cleanName)
                if (planned.isEmpty()) return@withContext emptyList()
                val rawById = _rawCards.value.associateBy { it.id }
                planned.mapNotNull { (id, fields) -> rawById[id]?.let { raw -> raw to fields } }
            }
            if (edits.isEmpty()) {
                emitToast("No cards needed renaming.")
                return@launch
            }
            repo.saveCardEditsBulk(edits)
            val area = nodePath.getOrNull(1).orEmpty()
            val level = when (nodePath.size) {
                3 -> "topic"
                4 -> "subtopic"
                5 -> "subsubtopic"
                else -> "topic"
            }
            val parentTopic = if (nodePath.size >= 4) nodePath.getOrNull(2).orEmpty() else ""
            val oldName = nodePath.lastOrNull().orEmpty()
            repo.recordTagChange(
                area = area,
                level = level,
                topic = parentTopic,
                fromValue = oldName,
                toValue = cleanName,
            )
            emitToast("Renamed to \"$cleanName\" on ${edits.size} cards")
        }
    }

    private fun parseNoteHeadings(markdown: String): List<NoteHeading> {
        val result = mutableListOf<NoteHeading>()
        markdown.lines().forEachIndexed { idx, line ->
            val trimmed = line.trim()
            val match = Regex("^(#{1,3})\\s+(.+)$").find(trimmed)
            if (match != null) {
                result.add(
                    NoteHeading(
                        level = match.groupValues[1].length,
                        title = match.groupValues[2].replace(Regex("[*_`]"), "").trim(),
                        lineIndex = idx,
                    ),
                )
            }
        }
        return result
    }

    // ---- Browser & Search filters ----
    fun updateBrowserFilter(transform: (BrowserFilterState) -> BrowserFilterState) {
        _browserFilter.update(transform)
    }

    fun openBrowserWithPreset(preset: CardFilterPreset) {
        _browserFilter.value = BrowserFilterState(preset = preset)
        _currentTab.value = MainTab.CARDS
        setRootOverlay(ActiveOverlay.CardBrowser)
    }

    fun updateGlobalQuery(q: String) {
        _globalQuery.value = q
    }

    fun openSubjectCards(subject: String) {
        val mode = activeStudyMode.value
        _browserFilter.value = BrowserFilterState(
            taxSel = setOf("${mode.code}|$subject"),
        )
        _currentTab.value = MainTab.CARDS
        setRootOverlay(ActiveOverlay.CardBrowser)
    }

    fun startModeBookmarks() {
        val modeIds = modeCardsById.value
        val bmIds = bookmarks.value.filter { it in modeIds }
        startPracticeIds("${activeStudyMode.value.code} Bookmarks", bmIds)
    }

    fun startModeMistakes() {
        val modeIds = modeCardsById.value
        val missIds = attemptMap.value.values
            .filter { !it.lastCorrect && it.cardId in modeIds }
            .map { it.cardId }
        startPracticeIds("${activeStudyMode.value.code} Mistakes", missIds)
    }

    // ---- Study Sessions (SRS, Quick 10, Custom Sets, Mistakes, Bookmarks) ----
    fun startDueReview() {
        val now = System.currentTimeMillis()
        val srs = srsMap.value
        val mode = activeStudyMode.value
        val confirmedOnly = settings.value.confirmedOnlyStudy
        val baseCards = modeCards.value
        if (allCards.value.isEmpty()) {
            emitToast("Bank still loading…")
            return
        }
        val cards = if (confirmedOnly) baseCards.filter { it.isConfirmed } else baseCards
        val dueIds = cards.filter { SpacedRepetitionEngine.isDue(srs[it.id], now) }
            .sortedBy { srs[it.id]?.due ?: 0L }
            .map { it.id }
        val newCap = settings.value.newPerDay.coerceIn(5, 100)
        val queue = if (dueIds.isNotEmpty()) {
            dueIds.take(60)
        } else {
            // Pull fresh unseen cards matching Anki daily new-cards limit
            cards.asSequence()
                .filter { SpacedRepetitionEngine.isNew(srs[it.id]) && !SpacedRepetitionEngine.isHidden(srs[it.id], now) }
                .filter { it.isMcq && it.acceptedKeys.isNotEmpty() }
                .shuffled()
                .take(newCap)
                .map { it.id }
                .toList()
        }
        if (queue.isEmpty()) {
            emitToast(if (confirmedOnly) "All caught up in ${mode.code} (Confirmed)." else "All caught up in ${mode.code}.")
            return
        }
        val suffix = if (confirmedOnly) " · Confirmed" else ""
        val title = if (dueIds.isNotEmpty()) "${mode.code} Due Review$suffix" else "${mode.code} New Cards$suffix"
        launchStudySession(title, "srs", queue)
    }

    fun startQuickQuiz(count: Int = 10, boardGroup: String? = null, subjectArea: String? = null, title: String = "Quick $count") {
        val now = System.currentTimeMillis()
        val srs = srsMap.value
        val mode = activeStudyMode.value
        val confirmedOnly = settings.value.confirmedOnlyStudy
        val effectiveGroup = boardGroup ?: mode.code
        val pool = modeCards.value.filter { card ->
            !SpacedRepetitionEngine.isHidden(srs[card.id], now) &&
                card.isMcq && card.acceptedKeys.isNotEmpty() &&
                (!confirmedOnly || card.isConfirmed) &&
                card.group.equals(effectiveGroup, ignoreCase = true) &&
                (subjectArea == null || card.subjectArea.equals(subjectArea, ignoreCase = true))
        }
        if (pool.isEmpty()) {
            emitToast(
                if (confirmedOnly) "No confirmed ${mode.code} cards match."
                else "No matching ${mode.code} cards found.",
            )
            return
        }
        val picked = pool.shuffled().take(count).map { it.id }
        val sessionTitle = if (confirmedOnly && !title.contains("Confirmed", ignoreCase = true)) "$title · Confirmed" else title
        launchStudySession(sessionTitle, "quiz", picked)
    }

    /**
     * Phase 10a: runs confirmed problem-solving cards from the bank as keypad-graded drill items
     * (never modifying card SRS state).
     */
    fun startProblemSolvingDrill(
        count: Int = 10,
        boardGroup: String? = null,
        subject: String? = null,
    ) {
        val effectiveGroup = boardGroup ?: activeStudyMode.value.code
        lastBankDrillCount = count
        lastBankBoardGroup = effectiveGroup
        lastBankSubject = subject
        viewModelScope.launch {
            val pickedSpecs = withContext(Dispatchers.Default) {
                val eligible = usableBankProblemCards.value.filter { card ->
                    card.group.equals(effectiveGroup, ignoreCase = true) &&
                        (subject == null || card.subjectArea.equals(subject, ignoreCase = true))
                }
                if (eligible.isEmpty()) return@withContext emptyList()
                eligible.shuffled().take(count).map(BankDrillItem::toDrillItem)
            }
            if (pickedSpecs.isEmpty()) {
                emitToast("No verified $effectiveGroup problem cards match.")
                return@launch
            }
            val title = when {
                subject != null -> "$subject · Problem Bank"
                else -> "$effectiveGroup · Problem Bank"
            }
            val pack = DrillPack(
                id = BankDrillItem.BANK_DRILL_ID,
                title = title,
                subject = subject ?: effectiveGroup,
                boardGroup = effectiveGroup,
                lesson = "Confirmed problem cards",
                formulas = emptyList(),
                items = pickedSpecs,
                kind = DrillPackKind.BANK,
            )
            startDrillPack(pack)
        }
    }

    fun startReviewSet(set: SavedReviewSet) = continueOrStartReviewSet(set)

    fun continueOrStartReviewSet(set: SavedReviewSet) {
        if (set.hasActiveRun) {
            val byId = cardsById.value
            val doneIds = set.runQueue.take(set.runIndex).filter { it in byId }
            val restIds = set.runQueue.drop(set.runIndex).filter { it in byId }
            val fullQueue = doneIds + restIds
            if (restIds.isNotEmpty()) {
                val now = System.currentTimeMillis()
                val keptResults = set.runResults.filterKeys { it in fullQueue }
                val updated = set.copy(
                    runQueue = fullQueue,
                    runIndex = doneIds.size,
                    runResults = keptResults,
                    lastUsedAt = now,
                )
                viewModelScope.launch {
                    repo.saveReviewSet(updated)
                    repo.touchRecent("Card set", set.name, "set", set.id)
                }
                _studySession.value = StudySessionState(
                    title = set.name,
                    mode = "srs",
                    cardIds = fullQueue,
                    currentIndex = doneIds.size,
                    correctCount = keptResults.values.count { it },
                    answeredCount = keptResults.size,
                    setId = set.id,
                    results = keptResults,
                )
                setRootOverlay(ActiveOverlay.StudySession)
                return
            }
        }
        restartReviewSet(set)
    }

    fun restartReviewSet(set: SavedReviewSet) {
        val now = System.currentTimeMillis()
        val matching = cardsMatchingSet(set, excludeHidden = false)
        val queue = ReviewSetEngine.dealQueue(
            set = set,
            matching = matching,
            srsMap = srsMap.value,
            now = now,
        )
        if (queue.isEmpty()) {
            emitToast("No cards match \"${set.name}\".")
            return
        }
        val resetSet = set.copy(
            runQueue = queue,
            runIndex = 0,
            runResults = emptyMap(),
            lastUsedAt = now,
        )
        viewModelScope.launch {
            repo.saveReviewSet(resetSet)
            repo.touchRecent("Card set", set.name, "set", set.id)
        }
        _studySession.value = StudySessionState(
            title = set.name,
            mode = "srs",
            cardIds = queue,
            currentIndex = 0,
            setId = set.id,
            results = emptyMap(),
        )
        setRootOverlay(ActiveOverlay.StudySession)
    }

    fun redealRestOfReviewSet(set: SavedReviewSet) {
        val now = System.currentTimeMillis()
        val matching = cardsMatchingSet(set, excludeHidden = false)
        val updated = ReviewSetEngine.redealRest(
            set = set,
            matching = matching,
            srsMap = srsMap.value,
            now = now,
        )
        viewModelScope.launch {
            repo.saveReviewSet(updated)
            emitToast("Redeal complete — ${updated.runDoneCount}/${updated.runQueue.size} done")
        }
    }

    fun cardsMatchingSet(set: SavedReviewSet, excludeHidden: Boolean = false): List<QuestionCard> =
        ReviewSetEngine.matchingCards(
            set = set,
            allCards = modeCards.value,
            cardsById = modeCardsById.value,
            topicTree = topicTree.value,
            srsMap = srsMap.value,
            attemptMap = attemptMap.value,
            bookmarks = bookmarks.value,
            now = System.currentTimeMillis(),
            excludeHidden = excludeHidden,
        )

    fun startPracticeIds(title: String, ids: List<String>, mode: String = "srs") {
        if (ids.isEmpty()) {
            emitToast("No cards in this list yet.")
            return
        }
        launchStudySession(title, mode, ids.take(50))
    }

    private fun launchStudySession(
        title: String,
        mode: String,
        ids: List<String>,
        setId: String? = null,
        pushOnTop: Boolean = false,
    ) {
        _studySession.value = StudySessionState(
            title = title,
            mode = mode,
            cardIds = ids,
            currentIndex = 0,
            setId = setId,
            results = emptyMap(),
        )
        if (pushOnTop) {
            _overlayStack.update { stack -> stack + ActiveOverlay.StudySession }
        } else {
            setRootOverlay(ActiveOverlay.StudySession)
        }
    }

    fun selectChoiceInSession(sourceLetter: String) {
        val sess = _studySession.value ?: return
        if (sess.isRevealed || sess.completed) return
        val cardId = sess.currentCardId ?: return
        val card = getCardById(cardId) ?: return
        val isCorrect = sourceLetter in card.acceptedKeys
        _studySession.value = sess.copy(
            selectedSourceLetter = sourceLetter,
            isRevealed = true,
            answeredCount = sess.answeredCount + 1,
            correctCount = sess.correctCount + if (isCorrect) 1 else 0,
            results = sess.results + (cardId to isCorrect),
            attemptRecordedForCurrent = true,
        )
        viewModelScope.launch {
            repo.recordAttempt(cardId, isCorrect, sess.mode)
        }
    }

    fun revealSessionAnswer() {
        val sess = _studySession.value ?: return
        if (sess.isRevealed || sess.completed) return
        _studySession.value = sess.copy(isRevealed = true)
    }

    /** Flips the current revealed card back to its front before grading, rolling back an MCQ tap if needed. */
    fun undoRevealInSession() {
        val sess = _studySession.value ?: return
        if (!sess.isRevealed || sess.completed) return
        val cardId = sess.currentCardId ?: return
        if (sess.attemptRecordedForCurrent) {
            val wasCorrect = sess.results[cardId] == true
            _studySession.value = sess.copy(
                selectedSourceLetter = null,
                isRevealed = false,
                answeredCount = (sess.answeredCount - 1).coerceAtLeast(0),
                correctCount = (sess.correctCount - if (wasCorrect) 1 else 0).coerceAtLeast(0),
                results = sess.results - cardId,
                attemptRecordedForCurrent = false,
            )
            viewModelScope.launch {
                repo.deleteLatestAttempt(cardId)
            }
        } else {
            _studySession.value = sess.copy(
                selectedSourceLetter = null,
                isRevealed = false,
            )
        }
    }

    fun gradeSessionCard(grade: Int) {
        val sess = _studySession.value ?: return
        val cardId = sess.currentCardId ?: return
        val previousSrs = srsMap.value[cardId]
        val currentState = previousSrs ?: SpacedRepetitionEngine.newState(cardId)
        val nextState = SpacedRepetitionEngine.grade(currentState, grade)
        val wasMcqAnswered = sess.attemptRecordedForCurrent
        val addAnswered = if (!wasMcqAnswered) 1 else 0
        val addCorrect = if (!wasMcqAnswered && grade >= 2) 1 else 0
        val nextResults = if (!wasMcqAnswered) sess.results + (cardId to (grade >= 2)) else sess.results

        val nextCardIds = if (grade == 0) {
            val mutable = sess.cardIds.toMutableList()
            val insertAt = minOf(sess.currentIndex + 5, mutable.size)
            mutable.add(insertAt, cardId)
            mutable
        } else {
            sess.cardIds
        }
        val nextRelearn = if (grade == 0) sess.relearnIds + cardId else sess.relearnIds - cardId
        val nextAgainCount = sess.againCount + if (grade == 0) 1 else 0
        val nextIdx = sess.currentIndex + 1

        val historyEntry = SessionHistoryEntry(
            index = sess.currentIndex,
            cardId = cardId,
            previousSrs = previousSrs,
            srsWasSaved = true,
            attemptRecorded = true,
            prevRelearnIds = sess.relearnIds,
            prevAgainCount = sess.againCount,
            prevAnsweredCount = if (wasMcqAnswered) (sess.answeredCount - 1).coerceAtLeast(0) else sess.answeredCount,
            prevCorrectCount = if (wasMcqAnswered && sess.results[cardId] == true) (sess.correctCount - 1).coerceAtLeast(0) else sess.correctCount,
            prevResults = if (wasMcqAnswered) sess.results - cardId else sess.results,
            prevCardIds = sess.cardIds,
        )
        val nextHistory = (sess.history + historyEntry).takeLast(50)

        viewModelScope.launch {
            repo.saveSrs(nextState)
            if (!wasMcqAnswered) {
                repo.recordAttempt(cardId, grade >= 2, sess.mode)
            }
            persistSetRunProgress(sess.setId, nextCardIds, nextIdx, nextResults)
        }
        _studySession.value = if (nextIdx >= nextCardIds.size) {
            sess.copy(
                cardIds = nextCardIds,
                currentIndex = nextIdx,
                selectedSourceLetter = null,
                isRevealed = false,
                answeredCount = sess.answeredCount + addAnswered,
                correctCount = sess.correctCount + addCorrect,
                results = nextResults,
                relearnIds = nextRelearn,
                againCount = nextAgainCount,
                history = nextHistory,
                attemptRecordedForCurrent = false,
                completed = true,
            )
        } else {
            sess.copy(
                cardIds = nextCardIds,
                currentIndex = nextIdx,
                selectedSourceLetter = null,
                isRevealed = false,
                answeredCount = sess.answeredCount + addAnswered,
                correctCount = sess.correctCount + addCorrect,
                results = nextResults,
                relearnIds = nextRelearn,
                againCount = nextAgainCount,
                history = nextHistory,
                attemptRecordedForCurrent = false,
            )
        }
    }

    /** Self-grades an open / problem card in practice or quiz mode and advances. */
    fun gradePracticeCard(correct: Boolean) {
        val sess = _studySession.value ?: return
        val cardId = sess.currentCardId ?: return
        val nextResults = sess.results + (cardId to correct)
        val nextIdx = sess.currentIndex + 1
        val historyEntry = SessionHistoryEntry(
            index = sess.currentIndex,
            cardId = cardId,
            previousSrs = null,
            srsWasSaved = false,
            attemptRecorded = true,
            prevRelearnIds = sess.relearnIds,
            prevAgainCount = sess.againCount,
            prevAnsweredCount = sess.answeredCount,
            prevCorrectCount = sess.correctCount,
            prevResults = sess.results,
            prevCardIds = sess.cardIds,
        )
        val nextHistory = (sess.history + historyEntry).takeLast(50)
        viewModelScope.launch {
            repo.recordAttempt(cardId, correct, sess.mode)
        }
        _studySession.value = sess.copy(
            currentIndex = nextIdx,
            selectedSourceLetter = null,
            isRevealed = false,
            answeredCount = sess.answeredCount + 1,
            correctCount = sess.correctCount + if (correct) 1 else 0,
            results = nextResults,
            history = nextHistory,
            attemptRecordedForCurrent = false,
            completed = nextIdx >= sess.cardIds.size,
        )
    }

    fun nextQuizCard() {
        val sess = _studySession.value ?: return
        val cardId = sess.currentCardId ?: return
        val nextIdx = sess.currentIndex + 1
        val wasRecorded = sess.attemptRecordedForCurrent
        val historyEntry = SessionHistoryEntry(
            index = sess.currentIndex,
            cardId = cardId,
            previousSrs = null,
            srsWasSaved = false,
            attemptRecorded = wasRecorded,
            prevRelearnIds = sess.relearnIds,
            prevAgainCount = sess.againCount,
            prevAnsweredCount = if (wasRecorded) (sess.answeredCount - 1).coerceAtLeast(0) else sess.answeredCount,
            prevCorrectCount = if (wasRecorded && sess.results[cardId] == true) (sess.correctCount - 1).coerceAtLeast(0) else sess.correctCount,
            prevResults = if (wasRecorded) sess.results - cardId else sess.results,
            prevCardIds = sess.cardIds,
        )
        val nextHistory = (sess.history + historyEntry).takeLast(50)
        _studySession.value = sess.copy(
            currentIndex = nextIdx,
            selectedSourceLetter = null,
            isRevealed = false,
            history = nextHistory,
            attemptRecordedForCurrent = false,
            completed = nextIdx >= sess.cardIds.size,
        )
    }

    fun undoLastSessionGrade() {
        val sess = _studySession.value ?: return
        val last = sess.history.lastOrNull() ?: return
        val remainingHistory = sess.history.dropLast(1)
        _studySession.value = sess.copy(
            cardIds = last.prevCardIds,
            currentIndex = last.index,
            selectedSourceLetter = null,
            isRevealed = false,
            answeredCount = last.prevAnsweredCount,
            correctCount = last.prevCorrectCount,
            results = last.prevResults,
            relearnIds = last.prevRelearnIds,
            againCount = last.prevAgainCount,
            history = remainingHistory,
            attemptRecordedForCurrent = false,
            completed = false,
        )
        viewModelScope.launch {
            if (last.srsWasSaved) {
                repo.restoreSrs(last.cardId, last.previousSrs)
            }
            if (last.attemptRecorded) {
                repo.deleteLatestAttempt(last.cardId)
            }
            persistSetRunProgress(sess.setId, last.prevCardIds, last.index, last.prevResults)
            emitToast("Undid last card")
        }
    }

    private suspend fun persistSetRunProgress(
        setId: String?,
        queue: List<String>,
        index: Int,
        results: Map<String, Boolean>,
    ) {
        val sid = setId ?: return
        val existing = allSavedSets.value.firstOrNull { it.id == sid } ?: return
        repo.saveReviewSet(
            existing.copy(
                runQueue = queue,
                runIndex = index.coerceIn(0, queue.size),
                runResults = results,
                lastUsedAt = System.currentTimeMillis(),
            ),
        )
    }

    private fun removeCardFromActiveSession(cardId: String, toastIfRemoved: String? = null) {
        val sess = _studySession.value ?: return
        if (sess.completed) return
        val currentIdx = sess.currentIndex
        val before = sess.cardIds.take(currentIdx)
        val after = sess.cardIds.drop(currentIdx).filter { it != cardId }
        if (after.size == sess.cardIds.size - currentIdx) return
        val newQueue = before + after
        val completed = currentIdx >= newQueue.size
        _studySession.value = sess.copy(
            cardIds = newQueue,
            selectedSourceLetter = null,
            isRevealed = false,
            relearnIds = sess.relearnIds - cardId,
            attemptRecordedForCurrent = false,
            completed = completed,
        )
        viewModelScope.launch {
            persistSetRunProgress(sess.setId, newQueue, currentIdx, sess.results)
            if (!toastIfRemoved.isNullOrBlank()) emitToast(toastIfRemoved)
        }
    }

    fun retryMissedInSession() {
        val sess = _studySession.value ?: return
        val missed = sess.missedCardIds
        if (missed.isEmpty()) return
        launchStudySession(
            title = "Missed — ${sess.title}",
            mode = sess.mode,
            ids = missed,
            setId = null,
        )
    }

    // ---- Card Actions (Bookmark, Note, Anki Flag, Bury, Suspend, Due, Reset, Edit) ----
    fun toggleBookmark(cardId: String) {
        val currently = cardId in bookmarks.value
        viewModelScope.launch {
            repo.toggleBookmark(cardId, currently)
            emitToast(if (currently) "Bookmark removed" else "Bookmarked")
        }
    }

    fun saveUserNote(cardId: String, text: String) {
        viewModelScope.launch {
            repo.saveUserNote(cardId, text)
            emitToast("Note saved")
        }
    }

    fun setCardFlag(cardId: String, flagColor: Int) {
        val base = srsMap.value[cardId] ?: SpacedRepetitionEngine.newState(cardId)
        val nextFlag = if (base.flagColor == flagColor) 0 else flagColor
        viewModelScope.launch {
            repo.saveSrs(base.copy(flagColor = nextFlag))
            emitToast(if (nextFlag == 0) "Flag cleared" else "Flag set")
        }
    }

    fun toggleBuryCard(cardId: String) {
        val now = System.currentTimeMillis()
        val base = srsMap.value[cardId] ?: SpacedRepetitionEngine.newState(cardId)
        val buried = base.buriedUntil > now
        viewModelScope.launch {
            repo.saveSrs(base.copy(buriedUntil = if (buried) 0L else SpacedRepetitionEngine.nextDayStart(now)))
            if (!buried) {
                removeCardFromActiveSession(cardId)
                emitToast("Buried until tomorrow")
            } else {
                emitToast("Unburied")
            }
        }
    }

    fun toggleSuspendCard(cardId: String) {
        val base = srsMap.value[cardId] ?: SpacedRepetitionEngine.newState(cardId)
        val next = !base.suspended
        viewModelScope.launch {
            repo.saveSrs(base.copy(suspended = next))
            if (next) {
                removeCardFromActiveSession(cardId)
                emitToast("Suspended")
            } else {
                emitToast("Unsuspended")
            }
        }
    }

    fun setCardDueInDays(cardId: String, days: Int) {
        val now = System.currentTimeMillis()
        val base = srsMap.value[cardId] ?: SpacedRepetitionEngine.newState(cardId)
        val safeDays = days.coerceAtLeast(0)
        viewModelScope.launch {
            repo.saveSrs(
                base.copy(
                    reps = maxOf(1, base.reps),
                    ivl = maxOf(1, safeDays),
                    due = now + safeDays * SpacedRepetitionEngine.DAY_MS,
                    last = if (base.last == 0L) now else base.last,
                    buriedUntil = 0L,
                    suspended = false,
                ),
            )
            if (safeDays > 0) {
                removeCardFromActiveSession(cardId)
            }
            emitToast(if (safeDays == 0) "Due today" else "Due in ${safeDays}d")
        }
    }

    fun resetCardSrs(cardId: String) {
        val base = srsMap.value[cardId] ?: return
        viewModelScope.launch {
            repo.saveSrs(
                base.copy(
                    ef = 2.5, ivl = 0, reps = 0, lapses = 0,
                    due = 0L, last = 0L, buriedUntil = 0L, suspended = false,
                ),
            )
            emitToast("Reset to New")
        }
    }

    fun saveCardEdit(cardId: String, updatedFields: Map<String, String>) {
        val raw = getRawCardById(cardId) ?: return
        viewModelScope.launch {
            repo.saveCardEdit(raw, updatedFields)
            emitToast("Saved")
        }
    }

    /**
     * Real-time inline tag update from the card screen. Saves immediately and prunes the card
     * from an active saved-set session if it no longer matches the set's filters.
     */
    fun quickUpdateCardTags(
        cardId: String,
        updatedFields: Map<String, String>,
        toastMessage: String? = null,
    ) {
        val raw = getRawCardById(cardId) ?: return
        val currentMerged = getCardById(cardId) ?: raw
        viewModelScope.launch {
            repo.saveCardEdit(raw, updatedFields)
            val sess = _studySession.value
            val setId = sess?.setId
            var pruned = false
            if (sess != null && !sess.completed && setId != null) {
                val set = allSavedSets.value.firstOrNull { it.id == setId }
                if (set != null && set.cardIds == null) {
                    val updatedCard = currentMerged.copy(
                        subjectArea = updatedFields["subjectArea"] ?: currentMerged.subjectArea,
                        topic = updatedFields["topic"] ?: currentMerged.topic,
                        subtopic = updatedFields["subtopic"] ?: currentMerged.subtopic,
                        subsubtopic = updatedFields["subsubtopic"] ?: currentMerged.subsubtopic,
                        type = updatedFields["type"] ?: currentMerged.type,
                    )
                    val tempCards = modeCards.value.map { if (it.id == cardId) updatedCard else it }
                    val tempTree = Taxonomy.buildTree(tempCards, topicOutline.value)
                    val stillMatches = ReviewSetEngine.matchingCards(
                        set = set,
                        allCards = tempCards,
                        cardsById = tempCards.associateBy { it.id },
                        topicTree = tempTree,
                        srsMap = srsMap.value,
                        attemptMap = attemptMap.value,
                        bookmarks = bookmarks.value,
                        now = System.currentTimeMillis(),
                        excludeHidden = false,
                    ).any { it.id == cardId }
                    if (!stillMatches) {
                        removeCardFromActiveSession(cardId, "Moved out of this set")
                        pruned = true
                    }
                }
            }
            if (!pruned && !toastMessage.isNullOrBlank()) {
                emitToast(toastMessage)
            }
        }
    }

    /** Renames or deletes ([newName] blank) a tag across every card that carries it. */
    fun renameOrDeleteTag(
        level: FiledUnder.TagLevel,
        subject: String,
        topic: String,
        subtopic: String,
        oldName: String,
        newName: String,
    ) {
        viewModelScope.launch {
            val cleanNew = newName.replace(";", ",").trim()
            val edits = withContext(Dispatchers.Default) {
                val planned = FiledUnder.buildTagRenameOrDeleteEdits(
                    cards = allCards.value,
                    level = level,
                    subject = subject,
                    topic = topic,
                    subtopic = subtopic,
                    oldName = oldName,
                    newNameRaw = cleanNew,
                )
                if (planned.isEmpty()) return@withContext emptyList()
                val rawById = _rawCards.value.associateBy { it.id }
                planned.mapNotNull { (id, fields) -> rawById[id]?.let { raw -> raw to fields } }
            }
            if (edits.isEmpty()) return@launch
            repo.saveCardEditsBulk(edits)
            val levelName = when (level) {
                FiledUnder.TagLevel.SUBJECT -> "subjectArea"
                FiledUnder.TagLevel.TOPIC -> "topic"
                FiledUnder.TagLevel.SUBTOPIC -> "subtopic"
                FiledUnder.TagLevel.SUBSUBTOPIC -> "subsubtopic"
            }
            val parentTopic = if (level == FiledUnder.TagLevel.SUBTOPIC || level == FiledUnder.TagLevel.SUBSUBTOPIC) {
                topic
            } else {
                ""
            }
            repo.recordTagChange(
                area = subject,
                level = levelName,
                topic = parentTopic,
                fromValue = oldName,
                toValue = cleanNew,
            )
            val n = edits.size
            val noun = if (n == 1) "1 card" else "$n cards"
            emitToast(
                if (cleanNew.isEmpty()) "Removed from $noun"
                else "Renamed on $noun",
            )
        }
    }

    fun revertCardEdit(cardId: String) {
        viewModelScope.launch {
            repo.revertCardEdit(cardId)
            emitToast("Reverted edits")
        }
    }

    // ---- Saved Review Sets ----
    fun createReviewSet(
        name: String,
        boardGroup: String?,
        subjectArea: String?,
        topic: String?,
        includeMcq: Boolean,
        includeOpen: Boolean,
        includeVerified: Boolean,
        includeSourceOnly: Boolean,
        includeWarned: Boolean,
        bookmarksOnly: Boolean,
    ) {
        val cleanName = name.trim().ifEmpty { "Custom Set" }
        val set = SavedReviewSet(
            id = UUID.randomUUID().toString().take(8),
            name = cleanName,
            boardGroup = boardGroup,
            subjectArea = subjectArea,
            topic = topic?.trim()?.ifEmpty { null },
            includeMcq = includeMcq,
            includeOpen = includeOpen,
            includeVerified = includeVerified,
            includeSourceOnly = includeSourceOnly,
            includeWarned = includeWarned,
            bookmarksOnly = bookmarksOnly,
        )
        viewModelScope.launch {
            repo.saveReviewSet(set)
            emitToast("Saved \"$cleanName\"")
        }
    }

    fun createReviewSetFromCards(name: String, cardIds: List<String>) {
        val distinctIds = cardIds.distinct()
        if (distinctIds.isEmpty()) {
            emitToast("No cards to save in a card set.")
            return
        }
        val cleanName = name.trim().ifEmpty { "Picked cards (${distinctIds.size})" }
        val set = SavedReviewSet(
            id = UUID.randomUUID().toString().take(8),
            name = cleanName,
            includeMcq = true,
            includeOpen = true,
            includeVerified = true,
            includeSourceOnly = true,
            includeWarned = true,
            bookmarksOnly = false,
            mistakesOnly = false,
            cardIds = distinctIds,
            maxNew = maxOf(20, distinctIds.size),
            maxRev = maxOf(100, distinctIds.size),
        )
        viewModelScope.launch {
            repo.saveReviewSet(set)
            emitToast("Saved \"$cleanName\" (${distinctIds.size} cards)")
        }
    }

    fun saveReviewSetFromEditor(edited: SavedReviewSet, startImmediately: Boolean) {
        val cleanName = edited.name.trim().ifEmpty { "Custom Card Set" }
        val existing = allSavedSets.value.firstOrNull { it.id == edited.id }
        val base = edited.copy(name = cleanName)
        viewModelScope.launch {
            val finalSet = if (existing != null && existing.hasActiveRun) {
                val withRun = base.copy(
                    runQueue = existing.runQueue,
                    runIndex = existing.runIndex,
                    runResults = existing.runResults,
                    createdAt = existing.createdAt,
                    lastUsedAt = existing.lastUsedAt,
                )
                withContext(Dispatchers.Default) {
                    val matching = cardsMatchingSet(withRun, excludeHidden = false)
                    ReviewSetEngine.redealRest(withRun, matching, srsMap.value, System.currentTimeMillis())
                }
            } else {
                base
            }
            repo.saveReviewSet(finalSet)
            if (startImmediately) {
                continueOrStartReviewSet(finalSet)
            } else {
                closeOverlay()
                emitToast("Saved \"${finalSet.name}\"")
            }
        }
    }

    fun deleteReviewSet(id: String) {
        viewModelScope.launch {
            repo.deleteReviewSet(id)
            emitToast("Card set deleted")
        }
    }

    // ---- Saved Browser Searches & Bulk Actions (Phase 4) ----
    fun saveCurrentBrowserSearch(name: String) {
        val cleanName = name.trim()
        if (cleanName.isEmpty()) {
            emitToast("Give this search a name first.")
            return
        }
        val f = _browserFilter.value
        val entry = SavedBrowserSearch(
            id = UUID.randomUUID().toString().take(8),
            name = cleanName,
            query = f.query,
            boardGroup = f.boardGroup,
            subjectArea = f.subjectArea,
            preset = f.preset,
            sort = f.sort,
            flagFilter = f.flagFilter,
            duplicatesOnly = f.duplicatesOnly,
            taxSel = f.taxSel,
        )
        viewModelScope.launch {
            repo.saveBrowserSearch(entry)
            emitToast("Saved search \"$cleanName\"")
        }
    }

    fun applySavedBrowserSearch(entry: SavedBrowserSearch) {
        _browserFilter.value = BrowserFilterState(
            query = entry.query,
            boardGroup = entry.boardGroup,
            subjectArea = entry.subjectArea,
            taxSel = entry.taxSel,
            preset = entry.preset,
            sort = entry.sort,
            flagFilter = entry.flagFilter,
            duplicatesOnly = entry.duplicatesOnly,
        )
        emitToast("Loaded \"${entry.name}\"")
    }

    fun deleteSavedBrowserSearch(id: String) {
        viewModelScope.launch {
            repo.deleteBrowserSearch(id)
            emitToast("Removed saved search")
        }
    }

    fun bulkSetFlag(cardIds: List<String>, flagColor: Int) {
        if (cardIds.isEmpty()) return
        val srs = srsMap.value
        val updates = cardIds.distinct().map { id ->
            val base = srs[id] ?: SpacedRepetitionEngine.newState(id)
            base.copy(flagColor = flagColor)
        }
        viewModelScope.launch {
            repo.saveAllSrs(updates)
            val msg = if (flagColor == 0) "Cleared flag on ${updates.size} cards"
            else "Flagged ${updates.size} cards"
            emitToast(msg)
        }
    }

    fun bulkSetSuspended(cardIds: List<String>, suspended: Boolean) {
        if (cardIds.isEmpty()) return
        val srs = srsMap.value
        val updates = cardIds.distinct().map { id ->
            val base = srs[id] ?: SpacedRepetitionEngine.newState(id)
            base.copy(suspended = suspended)
        }
        viewModelScope.launch {
            repo.saveAllSrs(updates)
            emitToast(if (suspended) "Suspended ${updates.size} cards" else "Unsuspended ${updates.size} cards")
        }
    }

    fun bulkSetBuried(cardIds: List<String>, buried: Boolean) {
        if (cardIds.isEmpty()) return
        val now = System.currentTimeMillis()
        val until = if (buried) SpacedRepetitionEngine.nextDayStart(now) else 0L
        val srs = srsMap.value
        val updates = cardIds.distinct().map { id ->
            val base = srs[id] ?: SpacedRepetitionEngine.newState(id)
            base.copy(buriedUntil = until)
        }
        viewModelScope.launch {
            repo.saveAllSrs(updates)
            emitToast(if (buried) "Buried ${updates.size} cards until tomorrow" else "Unburied ${updates.size} cards")
        }
    }

    fun bulkSetDueRange(cardIds: List<String>, range: IntRange) {
        if (cardIds.isEmpty()) return
        val now = System.currentTimeMillis()
        val srs = srsMap.value
        val updates = cardIds.distinct().map { id ->
            val days = CardQuery.pickDayInRange(range).coerceAtLeast(0)
            val base = srs[id] ?: SpacedRepetitionEngine.newState(id)
            base.copy(
                reps = maxOf(1, base.reps),
                ivl = maxOf(1, days),
                due = now + days * SpacedRepetitionEngine.DAY_MS,
                last = if (base.last == 0L) now else base.last,
                buriedUntil = 0L,
                suspended = false,
            )
        }
        viewModelScope.launch {
            repo.saveAllSrs(updates)
            val span = if (range.first == range.last) {
                if (range.first == 0) "today" else "in ${range.first}d"
            } else "in ${range.first}–${range.last}d"
            emitToast("Scheduled ${updates.size} cards due $span")
        }
    }

    fun bulkForgetSrs(cardIds: List<String>) {
        if (cardIds.isEmpty()) return
        val srs = srsMap.value
        val updates = cardIds.distinct().map { id ->
            val base = srs[id] ?: SpacedRepetitionEngine.newState(id)
            // Keep flag colour and suspended state; reset scheduling back to New.
            base.copy(
                ef = 2.5,
                ivl = 0,
                reps = 0,
                lapses = 0,
                due = 0L,
                last = 0L,
                buriedUntil = 0L,
            )
        }
        viewModelScope.launch {
            repo.saveAllSrs(updates)
            emitToast("Reset ${updates.size} cards to New")
        }
    }

    fun bulkSetBookmarks(cardIds: List<String>, bookmarked: Boolean) {
        if (cardIds.isEmpty()) return
        val distinct = cardIds.distinct()
        viewModelScope.launch {
            repo.setBookmarksBulk(distinct, bookmarked)
            emitToast(if (bookmarked) "Bookmarked ${distinct.size} cards" else "Removed bookmarks from ${distinct.size} cards")
        }
    }

    fun bulkChangeCardType(cardIds: List<String>, newType: String) {
        if (cardIds.isEmpty()) return
        val rawById = _rawCards.value.associateBy { it.id }
        val edits = cardIds.distinct().mapNotNull { id ->
            rawById[id]?.let { raw -> raw to mapOf("type" to newType) }
        }
        if (edits.isEmpty()) return
        viewModelScope.launch {
            repo.saveCardEditsBulk(edits)
            emitToast("Changed type on ${edits.size} cards")
        }
    }

    fun bulkMoveToTopic(
        cardIds: List<String>,
        subjectArea: String,
        topic: String,
        subtopic: String,
        subsubtopic: String,
    ) {
        if (cardIds.isEmpty()) return
        val cleanArea = subjectArea.trim()
        if (cleanArea.isEmpty()) {
            emitToast("Choose a subject first.")
            return
        }
        val fields = mapOf(
            "subjectArea" to cleanArea,
            "topic" to topic.trim(),
            "subtopic" to subtopic.trim(),
            "subsubtopic" to subsubtopic.trim(),
        )
        val rawById = _rawCards.value.associateBy { it.id }
        val edits = cardIds.distinct().mapNotNull { id ->
            rawById[id]?.let { raw -> raw to fields }
        }
        if (edits.isEmpty()) return
        viewModelScope.launch {
            repo.saveCardEditsBulk(edits)
            emitToast("Moved ${edits.size} cards to $cleanArea")
        }
    }

    fun bulkFindAndReplace(
        cardIds: List<String>,
        find: String,
        replaceWith: String,
        scope: CardQuery.ReplaceScope,
        matchCase: Boolean,
    ) {
        if (cardIds.isEmpty() || find.isEmpty()) return
        val currentById = cardsById.value
        val selectedCards = cardIds.distinct().mapNotNull { currentById[it] }
        val plan = CardQuery.buildFindReplacePlan(selectedCards, find, replaceWith, scope, matchCase)
        if (plan.isEmpty()) {
            emitToast("Nothing matched \"$find\".")
            return
        }
        val rawById = _rawCards.value.associateBy { it.id }
        val edits = plan.entries.mapNotNull { (id, changes) ->
            rawById[id]?.let { raw -> raw to changes }
        }
        viewModelScope.launch {
            repo.saveCardEditsBulk(edits)
            emitToast("Updated ${edits.size} cards")
        }
    }

    // ---- Numeric Drill Runner & Custom Drill Sets (Phase 10a–10c) ----
    /**
     * Starts a pack, optionally narrowed to one difficulty tier (topic bank) or one section
     * (lesson drill). Numeric items get fresh numbers on every start.
     */
    fun startDrillPack(
        pack: DrillPack,
        tier: DrillTier? = null,
        section: String? = null,
        pushOnTop: Boolean = false,
    ) {
        val chosen = pack.items.filter { item ->
            (tier == null || item.tier == tier) && (section == null || item.section == section)
        }
        if (chosen.isEmpty()) {
            emitToast("No drills in this pack section.")
            return
        }
        val instantiated = chosen.map { DrillMathEngine.instantiate(it).copy(sourcePackId = pack.id) }
        val first = instantiated.first()
        viewModelScope.launch {
            repo.touchRecent("Drill", pack.title, "drill", pack.id)
        }
        val session = DrillSessionState(
            pack = pack,
            items = instantiated,
            itemIndex = 0,
            partIndex = 0,
            fields = drillFieldsFor(first, 0),
            keypadVisible = !first.isRecall,
            scopeTier = tier,
            scopeSection = section,
            plannedCount = instantiated.size,
            itemReps = List(instantiated.size) { 0 },
        )
        _drillSession.value = session
        if (pushOnTop) {
            _overlayStack.update { stack -> stack + ActiveOverlay.DrillRunner }
        } else {
            setRootOverlay(ActiveOverlay.DrillRunner)
        }
        resolveReadMoreForCurrentItem(session)
    }

    fun saveDrillSetFromEditor(edited: SavedDrillSet, startImmediately: Boolean) {
        val existing = allDrillSets.value.firstOrNull { it.id == edited.id }
        val cleanedTopics = DrillSetEngine.cleanTopicIds(edited.topicIds)
        val scopeChanged = existing != null && (
            existing.tier != edited.tier ||
                existing.topicIds.map { it.lowercase() }.toSet() != cleanedTopics.map { it.lowercase() }.toSet()
            )
        val toSave = edited.copy(
            topicIds = cleanedTopics,
            runQueue = if (scopeChanged) emptyList() else edited.runQueue,
            runIndex = if (scopeChanged) 0 else edited.runIndex,
            updatedAt = System.currentTimeMillis(),
        )
        viewModelScope.launch {
            repo.saveDrillSet(toSave)
            if (startImmediately) {
                startCustomDrillSet(toSave, forceNew = true)
            } else {
                closeOverlay()
                emitToast("Saved \"${toSave.name}\"")
            }
        }
    }

    fun deleteDrillSet(setId: String) {
        viewModelScope.launch {
            repo.deleteDrillSet(setId)
            emitToast("Drill set deleted")
        }
    }

    fun continueOrStartDrillSet(set: SavedDrillSet) = startCustomDrillSet(set, forceNew = false)

    fun startCustomDrillSet(set: SavedDrillSet, forceNew: Boolean = false) {
        viewModelScope.launch {
            val packsSnapshot = drillPacks.value
            val allPacksSnapshot = effectiveDrillPacks.value
            val bankSnapshot = usableBankProblemCards.value
            val cardsMap = cardsById.value
            val statsSnapshot = drillStats.value

            val built = withContext(Dispatchers.Default) {
                if (!forceNew && set.hasActiveRun) {
                    val reconstructed = mutableListOf<InstantiatedDrillItem>()
                    var resumeIdx = 0
                    set.runQueue.forEachIndexed { idx, statKey ->
                        val resolved = resolveItemSpecByStatKey(statKey, allPacksSnapshot, cardsMap)
                        if (resolved != null) {
                            val (spec, packId) = resolved
                            if (idx < set.runIndex) resumeIdx++
                            reconstructed.add(DrillMathEngine.instantiate(spec).copy(sourcePackId = packId))
                        }
                    }
                    if (resumeIdx < reconstructed.size) {
                        return@withContext Triple(reconstructed, resumeIdx, true)
                    }
                }
                val pool = DrillSetEngine.pool(set.topicIds, set.tier, packsSnapshot, bankSnapshot)
                if (pool.isEmpty()) return@withContext null
                val queue = DrillSetEngine.buildQueue(pool, statsSnapshot, set.tier, set.count)
                val instantiated = queue.map { entry ->
                    DrillMathEngine.instantiate(entry.item).copy(sourcePackId = entry.packId)
                }
                Triple(instantiated, 0, false)
            }

            if (built == null || built.first.isEmpty()) {
                emitToast("No ${set.tier.label} problems match \"${set.name}\".")
                return@launch
            }

            val (items, startIdx, resumed) = built
            val now = System.currentTimeMillis()
            val updatedSet = set.copy(
                runQueue = items.map { it.id },
                runIndex = startIdx,
                updatedAt = now,
            )
            repo.saveDrillSet(updatedSet)
            repo.touchRecent("Drill set", set.name, "drill_set", set.id)

            val first = items[startIdx]
            val wrapperPack = DrillPack(
                id = "set:${set.id}",
                title = set.name,
                subject = "${set.topicIds.size} topic${if (set.topicIds.size == 1) "" else "s"}",
                boardGroup = "",
                lesson = set.tier.label,
                formulas = emptyList(),
                items = emptyList(),
                kind = DrillPackKind.TOPIC,
            )
            val session = DrillSessionState(
                pack = wrapperPack,
                items = items,
                itemIndex = startIdx,
                partIndex = 0,
                fields = drillFieldsFor(first, 0),
                keypadVisible = !first.isRecall,
                scopeTier = set.tier,
                customSetId = set.id,
                customSetTier = set.tier,
                plannedCount = items.size,
                itemReps = List(items.size) { 0 },
                completedOriginalCount = if (resumed) startIdx else 0,
            )
            _drillSession.value = session
            setRootOverlay(ActiveOverlay.DrillRunner)
            resolveReadMoreForCurrentItem(session)
        }
    }

    /** Same pack, bank filter, or custom drill set again, with fresh numbers. */
    fun restartDrill() {
        val st = _drillSession.value ?: return
        val customId = st.customSetId
        if (customId != null) {
            val saved = allDrillSets.value.firstOrNull { it.id == customId }
            if (saved != null) {
                startCustomDrillSet(saved, forceNew = true)
                return
            }
        }
        if (st.pack.kind == DrillPackKind.BANK) {
            startProblemSolvingDrill(
                count = lastBankDrillCount,
                boardGroup = lastBankBoardGroup,
                subject = lastBankSubject,
            )
            return
        }
        startDrillPack(st.pack, st.scopeTier, st.scopeSection)
    }

    private fun resolveItemSpecByStatKey(
        statKey: String,
        packs: List<DrillPack>,
        cardsMap: Map<String, QuestionCard>,
    ): Pair<DrillItemSpec, String?>? {
        val bankCardId = BankDrillItem.cardIdFromItemId(statKey)
        if (bankCardId != null) {
            val card = cardsMap[bankCardId] ?: return null
            return BankDrillItem.toDrillItem(card) to null
        }
        for (pack in packs) {
            if (pack.kind == DrillPackKind.BANK) continue
            val spec = pack.items.firstOrNull { it.id == statKey }
            if (spec != null) return spec to pack.id
        }
        return null
    }

    private fun resolveReadMoreForCurrentItem(st: DrillSessionState) {
        readMoreJob?.cancel()
        if (st.completed) return
        val item = st.currentItem ?: return
        val expectedIdx = st.itemIndex
        val expectedId = item.id
        val notesSnapshot = _notes.value
        val linkIdx = noteLinkIndex.value
        val packsSnapshot = effectiveDrillPacks.value
        val cardsMap = cardsById.value

        readMoreJob = viewModelScope.launch {
            val target = withContext(Dispatchers.Default) {
                val originPack = item.sourcePackId?.let { pid -> packsSnapshot.firstOrNull { it.id == pid } } ?: st.pack
                val bankCard = BankDrillItem.cardIdFromItemId(item.id)?.let { cardsMap[it] }
                val query = ReadMore.Query(
                    itemTitle = item.title,
                    itemSection = item.section,
                    itemStem = item.stem,
                    packSubject = bankCard?.subjectArea?.ifBlank { originPack.subject } ?: originPack.subject,
                    packLesson = if (bankCard != null) "" else originPack.lesson,
                    packTitle = if (bankCard != null) "" else originPack.title,
                    wikilink = if (bankCard != null) "" else originPack.reviewer,
                    cardTopic = bankCard?.topic.orEmpty(),
                    cardSubtopic = bankCard?.subtopic.orEmpty(),
                )
                val (note, explicitHeading) = ReadMore.findNote(query, notesSnapshot, linkIdx) ?: return@withContext null
                if (!explicitHeading.isNullOrBlank()) {
                    return@withContext ReadMore.Target(note = note, heading = explicitHeading)
                }
                val downloadedOnly = settings.value.contentMode == ContentMode.IMPORTED
                val headings = synchronized(noteHeadingsCache) { noteHeadingsCache[note.path] } ?: run {
                    val body = repo.loadNoteBody(note.path, downloadedOnly)
                    val parsed = ReadMore.parseHeadings(body)
                    synchronized(noteHeadingsCache) { noteHeadingsCache[note.path] = parsed }
                    parsed
                }
                val titleForHeading = query.itemTitle.ifBlank { query.cardSubtopic.ifBlank { query.cardTopic } }
                val heading = if (titleForHeading.isNotBlank()) ReadMore.pickHeading(titleForHeading, headings) else null
                ReadMore.Target(note = note, heading = heading)
            }
            _drillSession.update { cur ->
                if (cur != null && !cur.completed && cur.itemIndex == expectedIdx && cur.currentItem?.id == expectedId) {
                    cur.copy(readMoreTarget = target)
                } else cur
            }
        }
    }

    private fun buildReinsertedQueue(
        st: DrillSessionState,
        item: InstantiatedDrillItem,
    ): Pair<List<InstantiatedDrillItem>, List<Int>> {
        if (!st.isCustomSet) return st.items to st.itemReps
        val tier = st.customSetTier
        if (tier != DrillTier.EASY && tier != DrillTier.AVERAGE) return st.items to st.itemReps
        val rep = st.currentRep
        if (rep >= 2) return st.items to st.itemReps
        val resolved = resolveItemSpecByStatKey(item.id, effectiveDrillPacks.value, cardsById.value)
            ?: return st.items to st.itemReps
        val (spec, packId) = resolved
        val fresh = DrillMathEngine.instantiate(spec).copy(sourcePackId = packId)
        val insertAt = (st.itemIndex + 3).coerceAtMost(st.items.size)
        val nextItems = st.items.toMutableList().apply { add(insertAt, fresh) }
        val nextReps = st.itemReps.toMutableList().apply {
            while (size < st.items.size) add(0)
            add(insertAt, rep + 1)
        }
        return nextItems to nextReps
    }

    private fun missedPackIdFor(st: DrillSessionState, item: InstantiatedDrillItem): String? {
        if (BankDrillItem.cardIdFromItemId(item.id) != null) return null
        val src = item.sourcePackId
        if (!src.isNullOrBlank() && src != BankDrillItem.BANK_DRILL_ID) return src
        return if (!st.isCustomSet && st.pack.kind != DrillPackKind.BANK) st.pack.id else null
    }

    private fun persistCustomSetRunProgress(setId: String, queue: List<String>, runIndex: Int) {
        val existing = allDrillSets.value.firstOrNull { it.id == setId } ?: return
        viewModelScope.launch {
            repo.saveDrillSet(
                existing.copy(
                    runQueue = queue,
                    runIndex = runIndex,
                    updatedAt = System.currentTimeMillis(),
                ),
            )
        }
    }

    private fun drillFieldsFor(item: InstantiatedDrillItem, partIndex: Int): List<DrillFieldState> =
        item.parts.getOrNull(partIndex)?.answers?.map { ans ->
            DrillFieldState(
                label = ans.label,
                unit = ans.unit,
                expectedDisplay = "${DrillMathEngine.formatNumber(ans.expectedValue, ans.dp)} ${ans.unit}".trim(),
            )
        }.orEmpty()

    /** Moves to item [index], or finishes the run when it is past the end. */
    private fun advanceDrillTo(st: DrillSessionState, index: Int, solvedDelta: Int) {
        val newTotalSec = st.totalElapsedSec + st.itemElapsedSec
        val newCompletedOrig = st.completedOriginalCount + (if (st.currentRep == 0) 1 else 0)
        if (index >= st.items.size) {
            val formulas = if (st.isCustomSet) {
                DrillSetEngine.missedFormulas(st.missedPackIds, effectiveDrillPacks.value.associateBy { it.id })
            } else {
                emptyList()
            }
            _drillSession.value = st.copy(
                completed = true,
                keypadVisible = false,
                itemTimerStopped = true,
                itemElapsedSec = 0,
                totalElapsedSec = newTotalSec,
                completedOriginalCount = newCompletedOrig,
                solvedItemsCount = st.solvedItemsCount + solvedDelta,
                missedFormulas = formulas,
                readMoreTarget = null,
            )
            st.customSetId?.let { persistCustomSetRunProgress(it, emptyList(), 0) }
            return
        }
        val nextItem = st.items[index]
        val nextState = st.copy(
            itemIndex = index,
            partIndex = 0,
            fields = drillFieldsFor(nextItem, 0),
            scratchPads = emptyList(),
            activeTarget = DrillTarget.Answer(0),
            triesOnPart = 0,
            showHint = false,
            stemCollapsed = false,
            feedback = null,
            partSolved = false,
            recallRevealed = false,
            keypadVisible = if (nextItem.isRecall) false else st.keypadVisible || st.currentItem?.isRecall == true,
            solvedItemsCount = st.solvedItemsCount + solvedDelta,
            itemElapsedSec = 0,
            itemTimerStopped = false,
            itemHadWrongTry = false,
            itemPeekedHint = false,
            totalElapsedSec = newTotalSec,
            completedOriginalCount = newCompletedOrig,
            readMoreTarget = null,
        )
        _drillSession.value = nextState
        resolveReadMoreForCurrentItem(nextState)
        st.customSetId?.let { persistCustomSetRunProgress(it, nextState.items.map { item -> item.id }, index) }
    }

    fun revealRecallItem() {
        _drillSession.update { it?.copy(recallRevealed = true, itemTimerStopped = true) }
    }

    /** Self-grade on a recall item: "I knew it" or "Not yet". */
    fun gradeRecallItem(knewIt: Boolean) {
        val st = _drillSession.value ?: return
        val item = st.currentItem ?: return
        if (!item.isRecall) return
        viewModelScope.launch {
            repo.recordDrillStat(item.id, ok = knewIt)
            if (!st.isCustomSet) {
                repo.recordDrillItem(st.pack.id, item.id, ok = knewIt, tries = if (knewIt) 0 else 1)
            }
        }
        val nextMissedPacks = if (!knewIt) {
            missedPackIdFor(st, item)?.let { st.missedPackIds + it } ?: st.missedPackIds
        } else {
            st.missedPackIds
        }
        val (nextItems, nextReps) = if (!knewIt) buildReinsertedQueue(st, item) else (st.items to st.itemReps)
        val solvedInc = if (!st.isCustomSet) {
            if (knewIt) 1 else 0
        } else if (st.currentRep == 0 && knewIt) {
            1
        } else {
            0
        }
        advanceDrillTo(
            st.copy(items = nextItems, itemReps = nextReps, missedPackIds = nextMissedPacks),
            st.itemIndex + 1,
            solvedInc,
        )
    }

    fun selectDrillTarget(target: DrillTarget) {
        _drillSession.update { it?.copy(activeTarget = target, keypadVisible = true) }
    }

    fun setDrillCursor(target: DrillTarget, cursor: MathCursor) {
        _drillSession.update { st ->
            if (st == null || st.completed) return@update st
            when (target) {
                is DrillTarget.Answer -> {
                    val field = st.fields.getOrNull(target.index) ?: return@update st
                    if (field.locked) return@update st.copy(activeTarget = target)
                    val updatedMath = field.math.setCursor(cursor)
                    val updatedFields = st.fields.mapIndexed { idx, f ->
                        if (idx == target.index) f.copy(math = updatedMath) else f
                    }
                    st.copy(fields = updatedFields, activeTarget = target, keypadVisible = true)
                }
                is DrillTarget.Scratch -> {
                    val updatedPads = st.scratchPads.map { p ->
                        if (p.id == target.id) p.copy(math = p.math.setCursor(cursor)) else p
                    }
                    st.copy(scratchPads = updatedPads, activeTarget = target, keypadVisible = true)
                }
            }
        }
    }

    fun toggleDrillKeypad(visible: Boolean) {
        _drillSession.update { it?.copy(keypadVisible = visible) }
    }

    fun toggleDrillHint() {
        _drillSession.update { cur ->
            cur?.copy(showHint = !cur.showHint, itemPeekedHint = true)
        }
    }

    fun toggleDrillGiven() {
        _drillSession.update { it?.copy(showGiven = !it.showGiven) }
    }

    fun toggleDrillStemCollapsed() {
        _drillSession.update { it?.copy(stemCollapsed = !it.stemCollapsed) }
    }

    fun addScratchPad() {
        _drillSession.update { st ->
            if (st == null || st.scratchPads.size >= 4) return@update st
            val id = st.nextScratchId
            st.copy(
                scratchPads = st.scratchPads + ScratchPadState(id = id),
                nextScratchId = id + 1,
                activeTarget = DrillTarget.Scratch(id),
                keypadVisible = true,
            )
        }
    }

    fun removeScratchPad(id: Int) {
        _drillSession.update { st ->
            if (st == null) return@update null
            val remaining = st.scratchPads.filterNot { it.id == id }
            val nextTarget = if (st.activeTarget == DrillTarget.Scratch(id)) {
                DrillTarget.Answer(0)
            } else st.activeTarget
            st.copy(scratchPads = remaining, activeTarget = nextTarget)
        }
    }

    fun pressDrillKey(token: String) {
        _drillSession.update { st ->
            if (st == null || st.completed) return@update st
            when (val target = st.activeTarget) {
                is DrillTarget.Answer -> {
                    val field = st.fields.getOrNull(target.index) ?: return@update st
                    if (field.locked) return@update st
                    val nextMath = applyMathKeyEdit(field.math, token, st.ansMemory)
                    val evalExpr = nextMath.toEvalString()
                    val updatedFields = st.fields.mapIndexed { idx, f ->
                        if (idx == target.index) {
                            f.copy(
                                expr = evalExpr,
                                caretPos = evalExpr.length,
                                math = nextMath,
                                gradeResult = null,
                            )
                        } else f
                    }
                    st.copy(fields = updatedFields)
                }
                is DrillTarget.Scratch -> {
                    val pad = st.scratchPads.firstOrNull { it.id == target.id } ?: return@update st
                    val nextMath = applyMathKeyEdit(pad.math, token, st.ansMemory)
                    val evalExpr = nextMath.toEvalString()
                    val updatedPads = st.scratchPads.map { p ->
                        if (p.id == target.id) {
                            p.copy(expr = evalExpr, caretPos = evalExpr.length, math = nextMath)
                        } else p
                    }
                    st.copy(scratchPads = updatedPads)
                }
            }
        }
    }

    fun moveDrillCaret(delta: Int) {
        _drillSession.update { st ->
            if (st == null) return@update null
            when (val target = st.activeTarget) {
                is DrillTarget.Answer -> {
                    val updated = st.fields.mapIndexed { idx, f ->
                        if (idx == target.index) {
                            val nextMath = if (delta < 0) f.math.moveLeft() else f.math.moveRight()
                            f.copy(math = nextMath)
                        } else f
                    }
                    st.copy(fields = updated)
                }
                is DrillTarget.Scratch -> {
                    val updated = st.scratchPads.map { p ->
                        if (p.id == target.id) {
                            val nextMath = if (delta < 0) p.math.moveLeft() else p.math.moveRight()
                            p.copy(math = nextMath)
                        } else p
                    }
                    st.copy(scratchPads = updated)
                }
            }
        }
    }

    fun nextDrillBox() {
        _drillSession.update { st ->
            if (st == null) return@update null
            val unlocked = st.fields.indices.filter { !st.fields[it].locked }
            if (unlocked.isEmpty()) return@update st
            val cur = (st.activeTarget as? DrillTarget.Answer)?.index ?: -1
            val next = unlocked.firstOrNull { it > cur } ?: unlocked.first()
            st.copy(activeTarget = DrillTarget.Answer(next))
        }
    }

    private fun applyMathKeyEdit(
        state: MathExpressionState,
        token: String,
        ansMemory: Double?,
    ): MathExpressionState = when (token) {
        "AC" -> state.clear()
        "BKSP" -> state.backspace()
        "FRAC" -> state.insertFraction()
        "ANS" -> {
            val ins = if (ansMemory != null && ansMemory.isFinite()) {
                DrillMathEngine.formatNumber(ansMemory).replace(",", "")
            } else ""
            if (ins.isEmpty()) state else state.insertRawDigits(ins)
        }
        else -> state.insertToken(token)
    }

    fun checkDrillPart() {
        val st = _drillSession.value ?: return
        val part = st.currentPart ?: return
        val item = st.currentItem ?: return
        if (st.partSolved) return

        var allOk = true
        var anyWrongUnit = false
        var lastEval: Double? = st.ansMemory
        val gradedFields = st.fields.mapIndexed { idx, field ->
            val expected = part.answers.getOrNull(idx) ?: return@mapIndexed field
            if (field.locked) return@mapIndexed field
            val exprToEval = field.math.toEvalString().ifBlank { field.expr }
            val value = DrillMathEngine.evaluateKeypad(exprToEval)
            if (value.isFinite()) lastEval = value
            val res = DrillMathEngine.gradeAnswer(value, expected)
            if (res != DrillGradeResult.OK) allOk = false
            if (res == DrillGradeResult.WRONG_UNIT) anyWrongUnit = true
            field.copy(gradeResult = res, locked = res == DrillGradeResult.OK)
        }

        val tries = st.triesOnPart + 1
        if (allOk) {
            val isLastPart = st.partIndex >= item.parts.lastIndex
            val firstTryRight = !st.itemHadWrongTry
            var nextItems = st.items
            var nextReps = st.itemReps
            var nextMissedPacks = st.missedPackIds
            var solvedInc = 0
            if (isLastPart) {
                viewModelScope.launch {
                    repo.recordDrillStat(item.id, ok = firstTryRight)
                    if (!st.isCustomSet) {
                        repo.recordDrillItem(st.pack.id, item.id, ok = true, tries = tries)
                    }
                }
                if (!firstTryRight) {
                    missedPackIdFor(st, item)?.let { nextMissedPacks = nextMissedPacks + it }
                    val reinserted = buildReinsertedQueue(st, item)
                    nextItems = reinserted.first
                    nextReps = reinserted.second
                }
                solvedInc = if (!st.isCustomSet) 1 else if (st.currentRep == 0 && firstTryRight) 1 else 0
            }
            _drillSession.value = st.copy(
                items = nextItems,
                itemReps = nextReps,
                missedPackIds = nextMissedPacks,
                fields = gradedFields,
                ansMemory = lastEval,
                triesOnPart = tries,
                partSolved = true,
                itemTimerStopped = isLastPart || st.itemTimerStopped,
                solvedItemsCount = st.solvedItemsCount + solvedInc,
                feedback = DrillFeedback(
                    tone = "good",
                    title = "Correct!",
                    detail = "Within board-exam tolerance.",
                    work = part.work,
                ),
            )
        } else {
            val msg = if (anyWrongUnit) {
                "Close — off by a factor of 1,000. Check your units (kW vs W, mm vs m)."
            } else {
                "Not quite yet. Check signs, unit conversions, or tap Hint."
            }
            _drillSession.value = st.copy(
                fields = gradedFields,
                ansMemory = lastEval,
                triesOnPart = tries,
                itemHadWrongTry = true,
                feedback = DrillFeedback(
                    tone = if (anyWrongUnit) "warn" else "bad",
                    title = if (anyWrongUnit) "Unit conversion check" else "Try again",
                    detail = msg,
                ),
            )
        }
    }

    fun revealDrillPart() {
        val st = _drillSession.value ?: return
        val part = st.currentPart ?: return
        val item = st.currentItem ?: return
        val lockedFields = st.fields.mapIndexed { idx, f ->
            val ans = part.answers.getOrNull(idx)
            val valStr = if (ans != null) DrillMathEngine.formatNumber(ans.expectedValue, ans.dp) else f.expr
            val cleanForMath = valStr.replace(",", "")
            f.copy(
                expr = valStr,
                caretPos = valStr.length,
                math = MathExpressionState.fromPlainString(cleanForMath),
                locked = true,
                gradeResult = DrillGradeResult.OK,
            )
        }
        val isLastPart = st.partIndex >= item.parts.lastIndex
        var nextItems = st.items
        var nextReps = st.itemReps
        var nextMissedPacks = st.missedPackIds
        if (isLastPart) {
            viewModelScope.launch {
                repo.recordDrillStat(item.id, ok = false)
                if (!st.isCustomSet) {
                    repo.recordDrillItem(st.pack.id, item.id, ok = false, tries = maxOf(1, st.triesOnPart))
                }
            }
            missedPackIdFor(st, item)?.let { nextMissedPacks = nextMissedPacks + it }
            val reinserted = buildReinsertedQueue(st, item)
            nextItems = reinserted.first
            nextReps = reinserted.second
        }
        _drillSession.value = st.copy(
            items = nextItems,
            itemReps = nextReps,
            missedPackIds = nextMissedPacks,
            fields = lockedFields,
            partSolved = true,
            itemHadWrongTry = true,
            itemTimerStopped = isLastPart || st.itemTimerStopped,
            feedback = DrillFeedback(
                tone = "warn",
                title = "Worked solution revealed",
                work = part.work,
            ),
        )
    }

    fun nextDrillStep() {
        val st = _drillSession.value ?: return
        val item = st.currentItem ?: return
        val nextPartIdx = st.partIndex + 1
        if (nextPartIdx < item.parts.size) {
            _drillSession.value = st.copy(
                partIndex = nextPartIdx,
                fields = drillFieldsFor(item, nextPartIdx),
                activeTarget = DrillTarget.Answer(0),
                triesOnPart = 0,
                showHint = false,
                feedback = null,
                partSolved = false,
            )
        } else {
            advanceDrillTo(st, st.itemIndex + 1, 0)
        }
    }

    fun clearDrillProgress(packId: String) {
        viewModelScope.launch {
            repo.clearDrillProgress(packId)
            emitToast("Drill progress cleared")
        }
    }

    // ---- Lecture Drill AI Studio & Version History ----
    fun attachLectureDrillFiles(drillKey: String, uris: List<Uri>) {
        if (uris.isEmpty()) return
        viewModelScope.launch {
            val added = repo.attachLectureDrillFiles(drillKey, uris)
            if (added.isNotEmpty()) {
                emitToast("Attached ${added.size} file${if (added.size == 1) "" else "s"}")
            } else {
                emitToast("Could not read selected file(s)")
            }
        }
    }

    fun toggleLectureDrillSource(sourceId: String, enabled: Boolean) {
        viewModelScope.launch {
            repo.setLectureDrillSourceEnabled(sourceId, enabled)
        }
    }

    fun deleteLectureDrillSource(source: LectureDrillSource) {
        viewModelScope.launch {
            repo.deleteLectureDrillSource(source)
            emitToast("Removed ${source.displayName}")
        }
    }

    fun clearLectureDrillAiError() {
        _lectureDrillAiState.update { it.copy(errorMessage = null) }
    }

    fun dismissPendingCustomDrillRename() {
        _lectureDrillAiState.update {
            it.copy(pendingRenameCustomDrillId = null, pendingRenameDefaultTitle = "")
        }
    }

    fun generateLectureDrill(
        basePack: DrillPack?,
        drillKey: String,
        subjectHint: String,
        useBasePack: Boolean,
        prompt: String,
        onComplete: () -> Unit = {},
    ) {
        if (_lectureDrillAiState.value.isGenerating) return
        viewModelScope.launch {
            val enabledSources = lectureDrillSources.value.filter { it.drillKey == drillKey && it.enabled }
            val effectiveUseBase = useBasePack && basePack != null
            if (!effectiveUseBase && enabledSources.isEmpty()) {
                _lectureDrillAiState.update {
                    it.copy(errorMessage = "Enable the base reading pack or attach at least one lecture file first.")
                }
                return@launch
            }
            if (effectiveUseBase && enabledSources.isEmpty()) {
                _lectureDrillAiState.update {
                    it.copy(errorMessage = "Attach and enable at least one file to modify this lecture drill.")
                }
                return@launch
            }
            val rawBasePack = basePack?.let { bp -> _drillPacks.value.firstOrNull { it.id == bp.id } ?: bp }
            runLectureDrillGeneration(
                basePack = rawBasePack,
                useBasePack = effectiveUseBase,
                enabledSources = enabledSources,
                subjectHint = subjectHint.ifBlank { rawBasePack?.subject.orEmpty() },
                prompt = prompt,
                onComplete = onComplete,
            )
        }
    }

    fun saveLectureDrillHistoryPreferences(
        basePack: DrillPack,
        useBasePack: Boolean,
        sourceToggles: Map<String, Boolean>,
        prompt: String,
        onComplete: () -> Unit = {},
    ) {
        if (_lectureDrillAiState.value.isGenerating) return
        viewModelScope.launch {
            val rawBasePack = _drillPacks.value.firstOrNull { it.id == basePack.id } ?: basePack
            sourceToggles.forEach { (id, enabled) ->
                repo.setLectureDrillSourceEnabled(id, enabled)
            }
            val drillSources = lectureDrillSources.value.filter { it.drillKey == rawBasePack.id }
            val enabledSources = drillSources.filter { sourceToggles[it.id] ?: it.enabled }
            val enabledIds = enabledSources.map { it.id }
            val versions = repo.getLectureDrillVersionsForBase(rawBasePack.id)

            when (val action = LectureDrillAiEngine.resolveHistoryPreferenceAction(useBasePack, enabledIds, versions)) {
                is LectureDrillAiEngine.HistoryPreferenceAction.NoSourcesEnabled -> {
                    _lectureDrillAiState.update {
                        it.copy(errorMessage = "Enable at least one source.")
                    }
                }
                is LectureDrillAiEngine.HistoryPreferenceAction.RevertToBase -> {
                    repo.revertLectureDrillToBase(rawBasePack.id)
                    emitToast("Reverted to base drill")
                    onComplete()
                }
                is LectureDrillAiEngine.HistoryPreferenceAction.RestoreCachedVersion -> {
                    repo.activateExistingLectureDrillVersion(
                        baseDrillId = rawBasePack.id,
                        versionId = action.version.versionId,
                        useBasePack = true,
                    )
                    emitToast("Restored modified drill")
                    onComplete()
                }
                is LectureDrillAiEngine.HistoryPreferenceAction.GenerateModified -> {
                    val effectivePrompt = prompt.ifBlank {
                        LectureDrillAiEngine.defaultModifyPrompt(rawBasePack.title, rawBasePack.subject, true)
                    }
                    runLectureDrillGeneration(
                        basePack = rawBasePack,
                        useBasePack = true,
                        enabledSources = enabledSources,
                        subjectHint = rawBasePack.subject,
                        prompt = effectivePrompt,
                        onComplete = onComplete,
                    )
                }
                is LectureDrillAiEngine.HistoryPreferenceAction.GenerateCustomStandalone -> {
                    val effectivePrompt = prompt.ifBlank {
                        LectureDrillAiEngine.defaultCustomPrompt(rawBasePack.subject)
                    }
                    runLectureDrillGeneration(
                        basePack = rawBasePack,
                        useBasePack = false,
                        enabledSources = enabledSources,
                        subjectHint = rawBasePack.subject,
                        prompt = effectivePrompt,
                        onComplete = onComplete,
                    )
                }
            }
        }
    }

    private suspend fun runLectureDrillGeneration(
        basePack: DrillPack?,
        useBasePack: Boolean,
        enabledSources: List<LectureDrillSource>,
        subjectHint: String,
        prompt: String,
        onComplete: () -> Unit,
    ) {
        _lectureDrillAiState.value = LectureDrillAiUiState(
            isGenerating = true,
            statusMessage = "Starting Gemini…",
            errorMessage = null,
        )
        val isCustomStandalone = !useBasePack || basePack == null
        val boardGroup = basePack?.boardGroup?.ifBlank { activeStudyMode.value.code } ?: activeStudyMode.value.code
        val baseMarkdown = if (useBasePack && basePack != null) {
            resolveBaseReadingPackMarkdown(basePack)
        } else {
            null
        }
        val targetId = if (isCustomStandalone) {
            "custom_lecture_${UUID.randomUUID().toString().take(10)}"
        } else {
            basePack!!.id
        }

        val result = LectureDrillAiEngine.generateLectureDrill(
            basePack = if (useBasePack) basePack else null,
            baseMarkdown = baseMarkdown,
            useBasePack = useBasePack,
            uploadedSources = enabledSources,
            userPrompt = prompt,
            fallbackId = targetId,
            fallbackSubject = subjectHint.ifBlank { basePack?.subject.orEmpty() },
            fallbackBoardGroup = boardGroup,
            isCustomStandalone = isCustomStandalone,
            onStatus = { status ->
                _lectureDrillAiState.update { it.copy(statusMessage = status) }
            },
        )

        result.fold(
            onSuccess = { (generatedPack, canonicalJson) ->
                val now = System.currentTimeMillis()
                if (isCustomStandalone) {
                    val customTitle = generatedPack.title.ifBlank { "Custom Lecture Drill" }
                    val custom = CustomLectureDrill(
                        id = targetId,
                        title = customTitle,
                        subject = generatedPack.subject.ifBlank { subjectHint },
                        boardGroup = generatedPack.boardGroup.ifBlank { boardGroup },
                        drillJson = canonicalJson,
                        sourceUploadIds = enabledSources.map { it.id },
                        originBaseDrillId = basePack?.id,
                        promptUsed = prompt,
                        createdAt = now,
                        updatedAt = now,
                    )
                    repo.saveCustomLectureDrill(custom)
                    _lectureDrillAiState.value = LectureDrillAiUiState(
                        isGenerating = false,
                        pendingRenameCustomDrillId = custom.id,
                        pendingRenameDefaultTitle = custom.title,
                    )
                    emitToast("Saved custom lecture drill")
                } else {
                    val bp = basePack!!
                    val enabledIds = enabledSources.map { it.id }
                    val version = LectureDrillVersion(
                        versionId = "ver_${UUID.randomUUID().toString().take(12)}",
                        baseDrillId = bp.id,
                        sourceSignature = LectureDrillAiEngine.sourceSignature(true, enabledIds),
                        useBasePack = true,
                        enabledSourceIds = enabledIds,
                        drillJson = canonicalJson,
                        promptUsed = prompt,
                        title = generatedPack.title.ifBlank { bp.title },
                        createdAt = now,
                        isActive = true,
                    )
                    repo.saveAndActivateLectureDrillVersion(version)
                    _lectureDrillAiState.value = LectureDrillAiUiState(isGenerating = false)
                    emitToast("Updated \"${bp.title}\" with ${enabledSources.size} source${if (enabledSources.size == 1) "" else "s"}")
                }
                onComplete()
            },
            onFailure = { err ->
                val msg = err.message?.takeIf { it.isNotBlank() } ?: "Could not generate lecture drill."
                _lectureDrillAiState.value = LectureDrillAiUiState(
                    isGenerating = false,
                    errorMessage = msg,
                )
            },
        )
    }

    private suspend fun resolveBaseReadingPackMarkdown(basePack: DrillPack): String? = withContext(Dispatchers.IO) {
        val query = ReadMore.Query(
            itemTitle = basePack.title,
            itemSection = "",
            itemStem = "",
            packSubject = basePack.subject,
            packLesson = basePack.lesson,
            packTitle = basePack.title,
            wikilink = basePack.reviewer,
        )
        val match = ReadMore.findNote(query, _notes.value, noteLinkIndex.value) ?: return@withContext null
        val downloadedOnly = settings.value.contentMode == ContentMode.IMPORTED
        runCatching { repo.loadNoteBody(match.first.path, downloadedOnly) }.getOrNull()
    }

    fun activateLectureDrillVersion(baseDrillId: String, versionId: String) {
        viewModelScope.launch {
            repo.activateExistingLectureDrillVersion(baseDrillId, versionId, useBasePack = true)
            emitToast("Switched lecture drill version")
        }
    }

    fun revertLectureDrillToBase(baseDrillId: String) {
        viewModelScope.launch {
            repo.revertLectureDrillToBase(baseDrillId)
            emitToast("Reverted to base drill")
        }
    }

    fun renameCustomLectureDrill(id: String, newTitle: String) {
        val trimmed = newTitle.trim()
        if (trimmed.isEmpty()) return
        viewModelScope.launch {
            repo.renameCustomLectureDrill(id, trimmed)
            _lectureDrillAiState.update {
                if (it.pendingRenameCustomDrillId == id) {
                    it.copy(pendingRenameCustomDrillId = null, pendingRenameDefaultTitle = "")
                } else it
            }
            emitToast("Renamed to \"$trimmed\"")
        }
    }

    fun deleteCustomLectureDrill(id: String) {
        viewModelScope.launch {
            repo.deleteCustomLectureDrill(id)
            emitToast("Custom lecture drill deleted")
        }
    }

    // ---- Settings & Export / Sync ----
    fun setStudyMode(mode: StudyMode) {
        if (activeStudyMode.value == mode) return
        _browserFilter.update { cur ->
            cur.copy(boardGroup = null, subjectArea = null, taxSel = emptySet())
        }
        lastBankBoardGroup = null
        lastBankSubject = null
        viewModelScope.launch { repo.setStudyMode(mode) }
    }

    fun setThemeMode(mode: ThemeMode) = viewModelScope.launch { repo.setThemeMode(mode) }
    fun setPalette(palette: PaletteOption) = viewModelScope.launch { repo.setPalette(palette) }
    fun setShuffleOptions(enabled: Boolean) = viewModelScope.launch { repo.setShuffleOptions(enabled) }
    fun reshuffleOptions() = viewModelScope.launch {
        repo.reshuffleSeed()
        emitToast("Option order reshuffled")
    }
    fun setNewPerDay(count: Int) = viewModelScope.launch { repo.setNewPerDay(count) }
    fun setConfirmedOnlyStudy(enabled: Boolean) = viewModelScope.launch { repo.setConfirmedOnlyStudy(enabled) }
    fun setReaderFontStep(step: Int) = viewModelScope.launch { repo.setReaderFontStep(step) }
    fun setReaderSerif(serif: Boolean) = viewModelScope.launch { repo.setReaderSerif(serif) }

    fun saveGitHubConfig(owner: String, repoName: String, token: String) = viewModelScope.launch {
        repo.saveGitHubConfig(owner, repoName, token)
        emitToast("GitHub upload settings saved")
    }

    fun setGitHubUploadEnabled(enabled: Boolean) = viewModelScope.launch {
        repo.setGitHubUploadEnabled(enabled)
        emitToast(
            if (enabled) "GitHub uploads enabled"
            else "Read-only safety lock enabled",
        )
    }

    fun clearGitHubToken() = viewModelScope.launch {
        repo.clearGitHubToken()
        emitToast("GitHub token cleared")
    }

    fun uploadToGitHub() {
        if (_isSyncing.value || _isImportingSync.value) return
        viewModelScope.launch {
            _isSyncing.value = true
            val res = try {
                repo.uploadToGitHub()
            } finally {
                _isSyncing.value = false
            }
            emitToast(res.getOrElse { it.message ?: "Sync failed" })
        }
    }

    fun saveAndUploadToGitHub(owner: String, repoName: String, token: String) {
        if (_isSyncing.value || _isImportingSync.value) return
        viewModelScope.launch {
            _isSyncing.value = true
            val res = try {
                repo.saveGitHubConfig(owner, repoName, token)
                repo.uploadToGitHub()
            } finally {
                _isSyncing.value = false
            }
            emitToast(res.getOrElse { it.message ?: "Sync failed" })
        }
    }

    fun importPhoneSyncFromGitHub() {
        if (_isImportingSync.value || _isSyncing.value) return
        viewModelScope.launch {
            _isImportingSync.value = true
            val res = try {
                repo.importPhoneSyncFromGitHub()
            } finally {
                _isImportingSync.value = false
            }
            emitToast(res.getOrElse { it.message ?: "Import failed" })
        }
    }

    fun importPhoneSyncFiles(uris: List<Uri>) {
        if (uris.isEmpty() || _isImportingSync.value || _isSyncing.value) return
        viewModelScope.launch {
            _isImportingSync.value = true
            val app = getApplication<Application>()
            val messages = ArrayList<String>()
            var lastError: String? = null
            try {
                withContext(Dispatchers.IO) {
                    for (uri in uris) {
                        val text = runCatching {
                            app.contentResolver.openInputStream(uri)?.bufferedReader(Charsets.UTF_8)?.use { it.readText() }
                        }.getOrNull()
                        if (text.isNullOrBlank()) {
                            lastError = "Could not read selected file."
                            continue
                        }
                        val res = repo.importPhoneSyncJson(text)
                        res.onSuccess { messages.add(it) }
                            .onFailure { lastError = it.message ?: "Import failed" }
                    }
                }
            } finally {
                _isImportingSync.value = false
            }
            val toast = when {
                messages.isNotEmpty() && lastError == null -> messages.joinToString(" ")
                messages.isNotEmpty() -> "${messages.joinToString(" ")} ($lastError)"
                else -> lastError ?: "Nothing imported."
            }
            emitToast(toast)
        }
    }

    fun saveContentSourceConfig(owner: String, repoName: String, branch: String) = viewModelScope.launch {
        repo.saveContentSourceConfig(owner, repoName, branch)
        emitToast("GitHub content source saved")
    }

    fun saveContentConnection(owner: String, repoName: String, branch: String, token: String) = viewModelScope.launch {
        repo.saveContentConnection(owner, repoName, branch, token)
        emitToast("GitHub connection saved")
    }

    fun saveAndCheckContentUpdates(
        owner: String,
        repoName: String,
        branch: String,
        token: String,
    ) {
        if (_isCheckingContent.value) return
        viewModelScope.launch {
            repo.saveContentConnection(owner, repoName, branch, token)
            runContentUpdateCheck(manual = true)
        }
    }

    fun checkForContentUpdates(manual: Boolean = true) {
        if (_isCheckingContent.value) return
        viewModelScope.launch {
            runContentUpdateCheck(manual = manual)
        }
    }

    private suspend fun runContentUpdateCheck(manual: Boolean) {
        _isCheckingContent.value = true
        _contentCheckProgress.value = "Connecting to GitHub…"
        val result = repo.checkForContentUpdates { progress ->
            _contentCheckProgress.value = progress
        }
        _hasDownloadedContent.value = repo.hasDownloadedContent()
        _contentCheckProgress.value = null
        _isCheckingContent.value = false

        when (result) {
            is ContentUpdateResult.Updated -> {
                val summary = result.detailMessage.ifBlank {
                    "Downloaded ${result.downloadedCount} file${if (result.downloadedCount == 1) "" else "s"} from GitHub"
                }
                if (_showSetupWizard.value) {
                    _setupSelectedContent.value = ContentMode.IMPORTED
                    _setupImportSummary.value = summary
                    repo.setContentUpdateReady(false)
                } else if (manual) {
                    // Apply manual downloads immediately so cards, notes, and drills appear right away.
                    repo.setContentMode(ContentMode.IMPORTED)
                    repo.setContentUpdateReady(false)
                    loadContentForMode(ContentMode.IMPORTED)
                }
                if (manual) {
                    emitToast(summary)
                }
            }
            is ContentUpdateResult.UpToDate -> {
                if (_showSetupWizard.value && _hasDownloadedContent.value) {
                    _setupSelectedContent.value = ContentMode.IMPORTED
                    _setupImportSummary.value = "Content repository is up to date"
                }
                if (manual) {
                    emitToast("Already up to date.")
                }
            }
            is ContentUpdateResult.Failed -> {
                if (manual) {
                    emitToast(result.message)
                }
            }
        }
    }

    fun applyDownloadedContentAndClearBanner() {
        viewModelScope.launch {
            repo.setContentUpdateReady(false)
            val targetMode = if (settings.value.contentMode == ContentMode.EMPTY && repo.hasDownloadedContent()) {
                ContentMode.IMPORTED
            } else {
                settings.value.contentMode
            }
            if (targetMode != settings.value.contentMode) {
                repo.setContentMode(targetMode)
            }
            loadContentForMode(targetMode)
        }
    }

    fun clearImportedContent() {
        viewModelScope.launch {
            repo.clearImportedContent()
            repo.setContentMode(ContentMode.EMPTY)
            repo.setSetupCompleted(true)
            clearLoadedContentInMemory()
            _hasDownloadedContent.value = repo.hasDownloadedContent()
            emitToast("Imported content cleared.")
        }
    }

    fun importCardFiles(uris: List<Uri>) {
        if (uris.isEmpty() || _localImportProgress.value != null) return
        viewModelScope.launch {
            _localImportProgress.value = "Reading card files…"
            val outcome = repo.importLocalCardFiles(uris, { msg ->
                _localImportProgress.value = msg
            }, downloadedOnly = true)
            finishLocalImport(outcome)
        }
    }

    fun importNoteFiles(uris: List<Uri>) {
        if (uris.isEmpty() || _localImportProgress.value != null) return
        viewModelScope.launch {
            _localImportProgress.value = "Reading note files…"
            val outcome = repo.importLocalNoteFiles(uris, { msg ->
                _localImportProgress.value = msg
            }, downloadedOnly = true)
            finishLocalImport(outcome)
        }
    }

    fun importWorkbookFiles(uris: List<Uri>) {
        if (uris.isEmpty() || _localImportProgress.value != null) return
        viewModelScope.launch {
            _localImportProgress.value = "Opening workbook…"
            val outcome = repo.importLocalWorkbookFiles(uris, { msg ->
                _localImportProgress.value = msg
            }, downloadedOnly = true)
            finishLocalImport(outcome)
        }
    }

    private fun finishLocalImport(outcome: LocalContentImport.Outcome) {
        _localImportProgress.value = null
        _hasDownloadedContent.value = repo.hasDownloadedContent()
        when (outcome) {
            is LocalContentImport.Outcome.Success -> {
                if (_showSetupWizard.value) {
                    _setupSelectedContent.value = ContentMode.IMPORTED
                    _setupImportSummary.value = outcome.summaryMessage.substringBefore(". Restart")
                    viewModelScope.launch { repo.setContentUpdateReady(false) }
                } else {
                    viewModelScope.launch {
                        repo.setContentMode(ContentMode.IMPORTED)
                        repo.setContentUpdateReady(false)
                        loadContentForMode(ContentMode.IMPORTED)
                    }
                }
                emitToast(
                    if (_showSetupWizard.value) {
                        outcome.summaryMessage.substringBefore(". Restart")
                    } else {
                        outcome.summaryMessage.substringBefore(". Restart")
                    },
                )
            }
            is LocalContentImport.Outcome.Failure -> emitToast(outcome.message)
        }
    }

    // ---- Fresh Start & Interactive Setup Wizard ----

    fun openSetupWizard(startStep: SetupWizardEngine.SetupStep = SetupWizardEngine.SetupStep.WELCOME) {
        val cfg = settings.value
        _setupStep.value = startStep
        _setupSelectedContent.value = if (cfg.contentMode == ContentMode.IMPORTED && repo.hasDownloadedContent()) {
            ContentMode.IMPORTED
        } else {
            ContentMode.EMPTY
        }
        _setupWantTour.value = !cfg.tourCompleted
        _setupCanDismiss.value = cfg.setupCompleted
        _setupImportSummary.value = null
        _activeTourStep.value = null
        _showSetupWizard.value = true
    }

    fun dismissSetupWizard() {
        if (!_setupCanDismiss.value) return
        _showSetupWizard.value = false
    }

    fun setSetupStep(step: SetupWizardEngine.SetupStep) {
        _setupStep.value = step
    }

    fun nextSetupStep() {
        val next = SetupWizardEngine.nextStep(_setupStep.value)
        if (next != null) {
            _setupStep.value = next
        } else {
            completeSetupWizard()
        }
    }

    fun prevSetupStep() {
        val prev = SetupWizardEngine.previousStep(_setupStep.value)
        if (prev != null) {
            _setupStep.value = prev
        }
    }

    fun selectSetupContentMode(mode: ContentMode) {
        _setupSelectedContent.value = mode
    }

    fun setSetupWantTour(enabled: Boolean) {
        _setupWantTour.value = enabled
    }

    fun completeSetupWizard() {
        val chosenMode = if (_setupSelectedContent.value == ContentMode.IMPORTED && repo.hasDownloadedContent()) {
            ContentMode.IMPORTED
        } else {
            ContentMode.EMPTY
        }
        val startTour = _setupWantTour.value
        viewModelScope.launch {
            repo.setContentMode(chosenMode)
            repo.setSetupCompleted(true)
            repo.setContentUpdateReady(false)
            if (!startTour) {
                repo.setTourCompleted(true)
            }
            _showSetupWizard.value = false
            _setupCanDismiss.value = true
            setRootOverlay(ActiveOverlay.None)
            _currentTab.value = MainTab.TODAY
            loadContentForMode(chosenMode)
            if (startTour) {
                _activeTourStep.value = SetupWizardEngine.TourStep.TODAY
            }
            val msg = when (chosenMode) {
                ContentMode.IMPORTED -> "Setup complete — imported content ready"
                ContentMode.EMPTY -> "Setup complete — fresh empty workspace ready"
            }
            emitToast(msg)
        }
    }

    fun triggerFullFreshStart(options: SetupWizardEngine.FreshStartOptions = SetupWizardEngine.FreshStartOptions()) {
        viewModelScope.launch {
            repo.performFreshStartReset(
                options = options,
                epoch = SetupWizardEngine.CURRENT_FRESH_START_EPOCH,
            )
            clearLoadedContentInMemory()
            _studySession.value = null
            _drillSession.value = null
            _noteReader.value = NoteReaderState()
            _browserFilter.value = BrowserFilterState()
            _globalQuery.value = ""
            _cardsSetsExpanded.value = false
            _drillSetsExpanded.value = false
            _overlayStack.value = emptyList()
            _currentTab.value = MainTab.TODAY
            _activeTourStep.value = null
            _hasDownloadedContent.value = repo.hasDownloadedContent()
            _setupImportSummary.value = null
            _setupSelectedContent.value = ContentMode.EMPTY
            _setupStep.value = SetupWizardEngine.SetupStep.WELCOME
            _setupWantTour.value = true
            _setupCanDismiss.value = false
            _showSetupWizard.value = true
            emitToast("App reset for a fresh start")
        }
    }

    fun startGuidedTour() {
        setRootOverlay(ActiveOverlay.None)
        _currentTab.value = MainTab.TODAY
        _activeTourStep.value = SetupWizardEngine.TourStep.TODAY
    }

    fun nextTourStep() {
        val current = _activeTourStep.value ?: return
        val next = SetupWizardEngine.nextTourStep(current)
        if (next != null) {
            _activeTourStep.value = next
            syncTabForTourStep(next)
        } else {
            finishTour()
        }
    }

    fun prevTourStep() {
        val current = _activeTourStep.value ?: return
        val prev = SetupWizardEngine.previousTourStep(current) ?: return
        _activeTourStep.value = prev
        syncTabForTourStep(prev)
    }

    fun jumpToTourStep(step: SetupWizardEngine.TourStep) {
        _activeTourStep.value = step
        syncTabForTourStep(step)
    }

    fun skipTour() {
        finishTour()
    }

    private fun finishTour() {
        _activeTourStep.value = null
        _currentTab.value = MainTab.TODAY
        viewModelScope.launch { repo.setTourCompleted(true) }
    }

    private fun syncTabForTourStep(step: SetupWizardEngine.TourStep) {
        val target = MainTab.entries.firstOrNull { it.route == step.tabRoute } ?: MainTab.TODAY
        _currentTab.value = target
    }

    suspend fun loadFigure(folder: String, file: String, reqWidthPx: Int): FigureLoadResult =
        repo.loadFigure(folder = folder, file = file, reqWidthPx = reqWidthPx)

    suspend fun decodeFigureForZoom(file: java.io.File, maxWidthPx: Int): android.graphics.Bitmap? =
        repo.decodeFigureForZoom(file, maxWidthPx)

    val tagChangesCount: StateFlow<Int> = repo.tagChangesCountFlow
        .stateIn(viewModelScope, SharingStarted.Eagerly, 0)

    suspend fun buildMasterbankEditsJson(): String = repo.buildMasterbankEditsJson()
    suspend fun buildStudyStateJson(): String = repo.buildStudyStateJson()
    suspend fun buildProgressJson(): String = repo.buildPhoneProgressJson()
    suspend fun buildEditsJson(): String = repo.buildPhoneEditsJson()

    fun resetAllProgress() = viewModelScope.launch {
        repo.resetAllProgress()
        emitToast("All study progress reset")
    }

    fun openRecent(entry: RecentEntry) {
        when (entry.targetType) {
            "question" -> openQuestionDetail(entry.targetId)
            "note" -> _notes.value.firstOrNull { it.path == entry.targetId }?.let { openNote(it) }
            "drill" -> {
                if (entry.targetId == BankDrillItem.BANK_DRILL_ID) {
                    startProblemSolvingDrill(10)
                } else {
                    effectiveDrillPacks.value.firstOrNull { it.id == entry.targetId }?.let { startDrillPack(it) }
                }
            }
            "drill_set" -> drillSets.value.firstOrNull { it.id == entry.targetId }?.let { continueOrStartDrillSet(it) }
            "set" -> savedSets.value.firstOrNull { it.id == entry.targetId }?.let { startReviewSet(it) }
            "topic" -> {
                val path = entry.targetId.split("|").filter { it.isNotBlank() }
                val node = Taxonomy.findNodeByPath(topicTree.value, path)
                if (node != null) studyTopic(node) else openTopicBrowser()
            }
        }
    }

    private fun emitToast(message: String) {
        _snackbarMessages.tryEmit(message)
    }

    fun minInt(a: Int, b: Int): Int = min(a, b)
}
