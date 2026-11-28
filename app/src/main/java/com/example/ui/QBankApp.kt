package com.example.ui

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.calculateEndPadding
import androidx.compose.foundation.layout.calculateStartPadding
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.MenuBook
import androidx.compose.material.icons.automirrored.rounded.MenuBook
import androidx.compose.material.icons.outlined.Calculate
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material.icons.outlined.Style
import androidx.compose.material.icons.outlined.ViewList
import androidx.compose.material.icons.rounded.Calculate
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.Style
import androidx.compose.material.icons.rounded.ViewList
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Snackbar
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import com.example.ui.theme.QBankDefaults
import com.example.ui.theme.QBankTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.domain.CardFilterPreset
import com.example.domain.QuestionCard
import com.example.ui.screens.CardEditorBottomSheet
import com.example.ui.screens.CardsBrowserScreen
import com.example.ui.screens.DrillHubScreen
import com.example.ui.screens.DrillRunnerScreen
import com.example.ui.screens.TopicBrowserScreen
import com.example.ui.screens.GlobalSearchScreen
import com.example.ui.screens.LibraryScreen
import com.example.ui.screens.NoteReaderScreen
import com.example.ui.screens.QuestionDetailScreen
import com.example.ui.screens.CardSetsScreen
import com.example.ui.screens.ReviewPathScreen
import com.example.ui.screens.SetEditorScreen
import com.example.ui.screens.SettingsScreen
import com.example.ui.screens.StudySessionScreen
import com.example.ui.screens.TodayScreen
import com.example.viewmodel.ActiveOverlay
import com.example.viewmodel.CardsPane
import com.example.viewmodel.MainTab
import com.example.viewmodel.QBankViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun QBankApp(viewModel: QBankViewModel) {
    val settings by viewModel.settings.collectAsStateWithLifecycle()
    val subjects by viewModel.subjects.collectAsStateWithLifecycle()
    val notes by viewModel.notes.collectAsStateWithLifecycle()
    val isLoadingBank by viewModel.isLoadingBank.collectAsStateWithLifecycle()
    val todayMetrics by viewModel.todayMetrics.collectAsStateWithLifecycle()
    val srsMap by viewModel.srsMap.collectAsStateWithLifecycle()
    val attemptMap by viewModel.attemptMap.collectAsStateWithLifecycle()
    val bookmarks by viewModel.bookmarks.collectAsStateWithLifecycle()
    val userNotes by viewModel.userNotes.collectAsStateWithLifecycle()
    val drillProgress by viewModel.drillProgress.collectAsStateWithLifecycle()
    val savedSets by viewModel.savedSets.collectAsStateWithLifecycle()
    val savedSearches by viewModel.savedSearches.collectAsStateWithLifecycle()
    val recents by viewModel.recents.collectAsStateWithLifecycle()
    val allCards by viewModel.allCards.collectAsStateWithLifecycle()
    val topicTree by viewModel.topicTree.collectAsStateWithLifecycle()
    val readingProgress by viewModel.readingProgress.collectAsStateWithLifecycle()

    val currentTab by viewModel.currentTab.collectAsStateWithLifecycle()
    val overlay by viewModel.overlay.collectAsStateWithLifecycle()
    val studySession by viewModel.studySession.collectAsStateWithLifecycle()
    val drillSession by viewModel.drillSession.collectAsStateWithLifecycle()
    val noteReader by viewModel.noteReader.collectAsStateWithLifecycle()
    val browserFilter by viewModel.browserFilter.collectAsStateWithLifecycle()
    val browserQueryErrors by viewModel.browserQueryErrors.collectAsStateWithLifecycle()
    val filteredBrowserCards by viewModel.filteredBrowserCards.collectAsStateWithLifecycle()
    val globalQuery by viewModel.globalQuery.collectAsStateWithLifecycle()
    val globalSearchResult by viewModel.globalSearchResult.collectAsStateWithLifecycle()
    val isSyncing by viewModel.isSyncing.collectAsStateWithLifecycle()

    val snackbarHostState = remember { SnackbarHostState() }
    var editingCard by remember { mutableStateOf<QuestionCard?>(null) }

    LaunchedEffect(Unit) {
        viewModel.snackbarMessages.collect { msg ->
            snackbarHostState.showSnackbar(msg)
        }
    }

    val extras = QBankTheme.extras
    val surfaceBg = MaterialTheme.colorScheme.surface

    Box(
        modifier = Modifier
            .fillMaxSize()
            .drawBehind {
                drawRect(color = surfaceBg)
                drawRect(
                    brush = Brush.radialGradient(
                        colors = listOf(extras.glowPrimary, Color.Transparent),
                        center = Offset(size.width * 0.18f, size.height * 0.04f),
                        radius = size.maxDimension * 0.55f,
                    ),
                )
                drawRect(
                    brush = Brush.radialGradient(
                        colors = listOf(extras.glowSecondary, Color.Transparent),
                        center = Offset(size.width * 0.86f, size.height * 0.02f),
                        radius = size.maxDimension * 0.48f,
                    ),
                )
            },
    ) {
        AnimatedContent(
            targetState = overlay,
            transitionSpec = {
                fadeIn(spring(dampingRatio = Spring.DampingRatioNoBouncy, stiffness = Spring.StiffnessMediumLow)) togetherWith
                    fadeOut(spring(dampingRatio = Spring.DampingRatioNoBouncy, stiffness = Spring.StiffnessMedium))
            },
            label = "overlay_transition",
        ) { activeOverlay ->
            when (activeOverlay) {
                ActiveOverlay.None -> {
                    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
                        val useRail = maxWidth >= 600.dp
                        if (useRail) {
                            Row(modifier = Modifier.fillMaxSize()) {
                                NavigationRail(
                                    containerColor = MaterialTheme.colorScheme.surfaceContainer,
                                    contentColor = MaterialTheme.colorScheme.onSurface,
                                    modifier = Modifier.fillMaxHeight(),
                                ) {
                                    MainTab.entries.forEach { tab ->
                                        val selected = currentTab == tab
                                        NavigationRailItem(
                                            selected = selected,
                                            onClick = { viewModel.selectTab(tab) },
                                            icon = {
                                                Icon(
                                                    imageVector = tabIcon(tab, selected),
                                                    contentDescription = tab.label,
                                                )
                                            },
                                            label = { Text(tab.label, style = MaterialTheme.typography.labelMedium) },
                                            colors = QBankDefaults.navigationRailItemColors(),
                                            modifier = Modifier.testTag("nav_${tab.route}"),
                                        )
                                    }
                                }
                                Scaffold(
                                    topBar = {
                                        MainTopBar(
                                            tab = currentTab,
                                            onOpenSearch = viewModel::openGlobalSearch,
                                            onOpenSettings = viewModel::openSettings,
                                        )
                                    },
                                    snackbarHost = { QBankSnackbarHost(snackbarHostState) },
                                    containerColor = Color.Transparent,
                                    modifier = Modifier.weight(1f),
                                ) { innerPadding ->
                                    Box(
                                        modifier = Modifier.fillMaxSize(),
                                        contentAlignment = Alignment.TopCenter,
                                    ) {
                                        TabContentHost(
                                            tab = currentTab,
                                            contentPadding = innerPadding,
                                            viewModel = viewModel,
                                            todayMetrics = todayMetrics,
                                            recents = recents,
                                            isLoadingBank = isLoadingBank,
                                            notes = notes,
                                            subjects = subjects,
                                            topicTree = topicTree,
                                            savedSets = savedSets,
                                            savedSearches = savedSearches,
                                            drillProgress = drillProgress,
                                            browserFilter = browserFilter,
                                            browserQueryErrors = browserQueryErrors,
                                            filteredBrowserCards = filteredBrowserCards,
                                            srsMap = srsMap,
                                            attemptMap = attemptMap,
                                            bookmarks = bookmarks,
                                            modifier = Modifier.widthIn(max = 760.dp),
                                        )
                                    }
                                }
                            }
                        } else {
                            Scaffold(
                                topBar = {
                                    MainTopBar(
                                        tab = currentTab,
                                        onOpenSearch = viewModel::openGlobalSearch,
                                        onOpenSettings = viewModel::openSettings,
                                    )
                                },
                                bottomBar = {
                                    NavigationBar(
                                        containerColor = MaterialTheme.colorScheme.surfaceContainer,
                                        contentColor = MaterialTheme.colorScheme.onSurface,
                                    ) {
                                        MainTab.entries.forEach { tab ->
                                            val selected = currentTab == tab
                                            NavigationBarItem(
                                                selected = selected,
                                                onClick = { viewModel.selectTab(tab) },
                                                icon = {
                                                    Icon(
                                                        imageVector = tabIcon(tab, selected),
                                                        contentDescription = tab.label,
                                                    )
                                                },
                                                label = { Text(tab.label, style = MaterialTheme.typography.labelMedium) },
                                                colors = QBankDefaults.navigationBarItemColors(),
                                                modifier = Modifier.testTag("nav_${tab.route}"),
                                            )
                                        }
                                    }
                                },
                                snackbarHost = { QBankSnackbarHost(snackbarHostState) },
                                containerColor = Color.Transparent,
                            ) { innerPadding ->
                                TabContentHost(
                                    tab = currentTab,
                                    contentPadding = innerPadding,
                                    viewModel = viewModel,
                                    todayMetrics = todayMetrics,
                                    recents = recents,
                                    isLoadingBank = isLoadingBank,
                                    notes = notes,
                                    subjects = subjects,
                                    topicTree = topicTree,
                                    savedSets = savedSets,
                                    savedSearches = savedSearches,
                                    drillProgress = drillProgress,
                                    browserFilter = browserFilter,
                                    browserQueryErrors = browserQueryErrors,
                                    filteredBrowserCards = filteredBrowserCards,
                                    srsMap = srsMap,
                                    attemptMap = attemptMap,
                                    bookmarks = bookmarks,
                                )
                            }
                        }
                    }
                }

                ActiveOverlay.StudySession -> {
                    val sess = studySession
                    if (sess != null) {
                        val card = sess.currentCardId?.let { viewModel.getCardById(it) }
                        StudySessionScreen(
                            session = sess,
                            card = card,
                            srsState = card?.let { srsMap[it.id] },
                            isBookmarked = card != null && card.id in bookmarks,
                            userNote = card?.let { userNotes[it.id].orEmpty() }.orEmpty(),
                            settings = settings,
                            onBack = viewModel::closeOverlay,
                            onSelectChoice = viewModel::selectChoiceInSession,
                            onRevealAnswer = viewModel::revealSessionAnswer,
                            onGradeSrs = viewModel::gradeSessionCard,
                            onNextQuiz = viewModel::nextQuizCard,
                            onRetryMissed = viewModel::retryMissedInSession,
                            onToggleBookmark = viewModel::toggleBookmark,
                            onSaveUserNote = viewModel::saveUserNote,
                            onSetFlag = viewModel::setCardFlag,
                            onToggleBury = viewModel::toggleBuryCard,
                            onToggleSuspend = viewModel::toggleSuspendCard,
                            onSetDueDays = viewModel::setCardDueInDays,
                            onResetSrs = viewModel::resetCardSrs,
                            onOpenEditor = { editingCard = it },
                        )
                    }
                }

                ActiveOverlay.DrillRunner -> {
                    val drill = drillSession
                    if (drill != null) {
                        DrillRunnerScreen(
                            state = drill,
                            onBack = viewModel::closeOverlay,
                            onRestartFresh = viewModel::restartDrill,
                            onSelectTarget = viewModel::selectDrillTarget,
                            onToggleKeypad = viewModel::toggleDrillKeypad,
                            onToggleHint = viewModel::toggleDrillHint,
                            onToggleGiven = viewModel::toggleDrillGiven,
                            onAddScratch = viewModel::addScratchPad,
                            onRemoveScratch = viewModel::removeScratchPad,
                            onKey = viewModel::pressDrillKey,
                            onMoveCaret = viewModel::moveDrillCaret,
                            onNextBox = viewModel::nextDrillBox,
                            onCheck = viewModel::checkDrillPart,
                            onReveal = viewModel::revealDrillPart,
                            onNextStep = viewModel::nextDrillStep,
                            onRevealRecall = viewModel::revealRecallItem,
                            onGradeRecall = viewModel::gradeRecallItem,
                        )
                    }
                }

                is ActiveOverlay.NoteReader -> {
                    val readerPath = noteReader.meta?.takeIf { it.type == "pack" || it.type == "lecture" }?.path
                    NoteReaderScreen(
                        state = noteReader,
                        settings = settings,
                        onBack = viewModel::closeOverlay,
                        onSetFontStep = viewModel::setReaderFontStep,
                        onSetSerif = viewModel::setReaderSerif,
                        isDone = readerPath?.let { it in readingProgress.done },
                        onSetDone = { done -> readerPath?.let { viewModel.setPackDone(it, done) } },
                    )
                }

                is ActiveOverlay.QuestionDetail -> {
                    val card = viewModel.getCardById(activeOverlay.cardId)
                    if (card != null) {
                        QuestionDetailScreen(
                            card = card,
                            listIds = activeOverlay.listIds,
                            srsState = srsMap[card.id],
                            isBookmarked = card.id in bookmarks,
                            userNote = userNotes[card.id].orEmpty(),
                            settings = settings,
                            onBack = viewModel::closeOverlay,
                            onNavigateCard = { nextId -> viewModel.openQuestionDetail(nextId, activeOverlay.listIds) },
                            onToggleBookmark = viewModel::toggleBookmark,
                            onSaveUserNote = viewModel::saveUserNote,
                            onSetFlag = viewModel::setCardFlag,
                            onToggleBury = viewModel::toggleBuryCard,
                            onToggleSuspend = viewModel::toggleSuspendCard,
                            onSetDueDays = viewModel::setCardDueInDays,
                            onResetSrs = viewModel::resetCardSrs,
                            onOpenEditor = { editingCard = it },
                        )
                    }
                }

                ActiveOverlay.GlobalSearch -> {
                    GlobalSearchScreen(
                        query = globalQuery,
                        result = globalSearchResult,
                        onQueryChange = viewModel::updateGlobalQuery,
                        onBack = viewModel::closeOverlay,
                        onOpenQuestion = { id, ctx -> viewModel.openQuestionDetail(id, ctx) },
                        onOpenNote = viewModel::openNote,
                    )
                }

                ActiveOverlay.TopicBrowser -> {
                    TopicBrowserScreen(
                        tree = topicTree,
                        attempts = attemptMap,
                        onBack = viewModel::closeOverlay,
                        onStudy = viewModel::studyTopic,
                        onMakeReviewSet = viewModel::createReviewSetFromCards,
                    )
                }

                is ActiveOverlay.SetEditor -> {
                    val existing = activeOverlay.setId?.let { id -> savedSets.firstOrNull { it.id == id } }
                    SetEditorScreen(
                        initialSet = existing,
                        allCards = allCards,
                        topicTree = topicTree,
                        srsMap = srsMap,
                        attemptMap = attemptMap,
                        bookmarks = bookmarks,
                        onBack = viewModel::closeOverlay,
                        onSave = viewModel::saveReviewSetFromEditor,
                        onDelete = viewModel::deleteReviewSet,
                    )
                }

                ActiveOverlay.Settings -> {
                    SettingsScreen(
                        settings = settings,
                        isSyncing = isSyncing,
                        onBack = viewModel::closeOverlay,
                        onSetThemeMode = viewModel::setThemeMode,
                        onSetPalette = viewModel::setPalette,
                        onSetShuffleOptions = viewModel::setShuffleOptions,
                        onReshuffle = viewModel::reshuffleOptions,
                        onSetNewPerDay = viewModel::setNewPerDay,
                        onSaveGitHub = viewModel::saveGitHubConfig,
                        onClearGitHubToken = viewModel::clearGitHubToken,
                        onUploadToGitHub = viewModel::uploadToGitHub,
                        onBuildProgressJson = viewModel::buildProgressJson,
                        onBuildEditsJson = viewModel::buildEditsJson,
                        onResetProgress = viewModel::resetAllProgress,
                    )
                }
            }
        }

        // Overlay Snackbar host when full-screen overlays are active
        if (overlay != ActiveOverlay.None) {
            QBankSnackbarHost(
                hostState = snackbarHostState,
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .padding(bottom = 84.dp),
            )
        }
    }

    editingCard?.let { cardToEdit ->
        CardEditorBottomSheet(
            card = cardToEdit,
            onDismiss = { editingCard = null },
            onSave = { id, fields -> viewModel.saveCardEdit(id, fields) },
            onRevert = { id -> viewModel.revertCardEdit(id) },
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun MainTopBar(
    tab: MainTab,
    onOpenSearch: () -> Unit,
    onOpenSettings: () -> Unit,
) {
    TopAppBar(
        title = {
            Text(
                text = when (tab) {
                    MainTab.TODAY -> "QBank"
                    MainTab.LIBRARY -> "Library"
                    MainTab.REVIEW -> "Review"
                    MainTab.DRILL -> "Drill"
                    MainTab.CARDS -> "Cards"
                },
                style = MaterialTheme.typography.titleLarge,
            )
        },
        actions = {
            IconButton(
                onClick = onOpenSearch,
                modifier = Modifier.testTag("topbar_search_button"),
            ) {
                Icon(Icons.Outlined.Search, contentDescription = "Global search")
            }
            IconButton(
                onClick = onOpenSettings,
                modifier = Modifier.testTag("topbar_settings_button"),
            ) {
                Icon(Icons.Outlined.Settings, contentDescription = "Settings")
            }
        },
        colors = QBankDefaults.topAppBarColors().copy(
            containerColor = Color.Transparent,
        ),
    )
}

@Composable
private fun QBankSnackbarHost(
    hostState: SnackbarHostState,
    modifier: Modifier = Modifier,
) {
    SnackbarHost(
        hostState = hostState,
        modifier = modifier,
    ) { data ->
        Snackbar(
            snackbarData = data,
            shape = MaterialTheme.shapes.medium,
            containerColor = MaterialTheme.colorScheme.inverseSurface,
            contentColor = MaterialTheme.colorScheme.inverseOnSurface,
            actionColor = MaterialTheme.colorScheme.inversePrimary,
        )
    }
}

@Composable
private fun TabContentHost(
    tab: MainTab,
    contentPadding: PaddingValues,
    viewModel: QBankViewModel,
    todayMetrics: com.example.viewmodel.TodayMetrics,
    recents: List<com.example.domain.RecentEntry>,
    isLoadingBank: Boolean,
    notes: List<com.example.domain.PrimerNoteMeta>,
    subjects: List<com.example.domain.SubjectBankMeta>,
    topicTree: List<com.example.domain.TopicNode>,
    savedSets: List<com.example.domain.SavedReviewSet>,
    savedSearches: List<com.example.domain.SavedBrowserSearch>,
    drillProgress: Map<String, Map<String, Pair<Boolean, Int>>>,
    browserFilter: com.example.viewmodel.BrowserFilterState,
    browserQueryErrors: List<String>,
    filteredBrowserCards: List<QuestionCard>,
    srsMap: Map<String, com.example.domain.SrsState>,
    attemptMap: Map<String, com.example.domain.AttemptSummary>,
    bookmarks: Set<String>,
    modifier: Modifier = Modifier,
) {
    AnimatedContent(
        targetState = tab,
        transitionSpec = {
            fadeIn(spring(dampingRatio = Spring.DampingRatioNoBouncy, stiffness = Spring.StiffnessMediumLow)) togetherWith
                fadeOut(spring(dampingRatio = Spring.DampingRatioNoBouncy, stiffness = Spring.StiffnessMedium))
        },
        label = "tab_content",
        modifier = modifier,
    ) { activeTab ->
        when (activeTab) {
            MainTab.TODAY -> TodayScreen(
                metrics = todayMetrics,
                recents = recents,
                isLoadingBank = isLoadingBank,
                contentPadding = contentPadding,
                onStartDueReview = viewModel::startDueReview,
                onStartQuick10 = { viewModel.startQuickQuiz(10) },
                onOpenReviewSets = { viewModel.showCardsPane(CardsPane.SETS) },
                onOpenBookmarks = { viewModel.openBrowserWithPreset(CardFilterPreset.BOOKMARKED) },
                onOpenMistakes = { viewModel.openBrowserWithPreset(CardFilterPreset.MISTAKES) },
                onOpenGroupCards = { grp ->
                    viewModel.updateBrowserFilter { com.example.viewmodel.BrowserFilterState(taxSel = setOf(grp)) }
                    viewModel.selectTab(MainTab.CARDS)
                },
                onOpenRecent = viewModel::openRecent,
            )
            MainTab.LIBRARY -> LibraryScreen(
                notes = notes,
                contentPadding = contentPadding,
                onOpenNote = viewModel::openNote,
            )
            MainTab.REVIEW -> ReviewPathScreen(
                notes = notes,
                reading = viewModel.readingProgress.collectAsStateWithLifecycle().value,
                contentPadding = contentPadding,
                onOpenNote = viewModel::openNote,
                onSetDone = { path, done -> viewModel.setPackDone(path, done) },
            )
            MainTab.DRILL -> DrillHubScreen(
                packs = viewModel.drillPacks.collectAsStateWithLifecycle().value,
                drillProgress = drillProgress,
                contentPadding = contentPadding,
                onStartPack = viewModel::startDrillPack,
                onClearPackProgress = viewModel::clearDrillProgress,
                onStartProblemBankDrill = { viewModel.startProblemSolvingDrill(10) },
            )
            MainTab.CARDS -> {
                val pane by viewModel.cardsPane.collectAsStateWithLifecycle()
                val layoutDir = androidx.compose.ui.platform.LocalLayoutDirection.current
                val paneP = PaddingValues(
                    start = contentPadding.calculateStartPadding(layoutDir),
                    end = contentPadding.calculateEndPadding(layoutDir),
                    top = 0.dp,
                    bottom = contentPadding.calculateBottomPadding(),
                )
                Column(modifier = Modifier.fillMaxSize().padding(top = contentPadding.calculateTopPadding())) {
                    androidx.compose.material3.SingleChoiceSegmentedButtonRow(
                        modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 4.dp),
                    ) {
                        CardsPane.entries.forEachIndexed { i, p ->
                            SegmentedButton(
                                selected = pane == p,
                                onClick = { viewModel.showCardsPane(p) },
                                shape = androidx.compose.material3.SegmentedButtonDefaults.itemShape(i, CardsPane.entries.size),
                                modifier = Modifier.testTag("cards_pane_${p.name.lowercase()}"),
                            ) { Text(p.label) }
                        }
                    }
                    when (pane) {
                        CardsPane.BROWSE -> CardsBrowserScreen(
                        filter = browserFilter,
                        filteredCards = filteredBrowserCards,
                        subjects = subjects,
                        topicTree = topicTree,
                        srsMap = srsMap,
                        attemptMap = attemptMap,
                        bookmarks = bookmarks,
                        savedSearches = savedSearches,
                        queryErrors = browserQueryErrors,
                        contentPadding = paneP,
                        onUpdateFilter = viewModel::updateBrowserFilter,
                        onOpenDetail = viewModel::openQuestionDetail,
                        onPracticeFiltered = { title, ids -> viewModel.startPracticeIds(title, ids) },
                        onMakeReviewSet = viewModel::createReviewSetFromCards,
                        onSaveBrowserSearch = viewModel::saveCurrentBrowserSearch,
                        onApplyBrowserSearch = viewModel::applySavedBrowserSearch,
                        onDeleteBrowserSearch = viewModel::deleteSavedBrowserSearch,
                        onBulkSetFlag = viewModel::bulkSetFlag,
                        onBulkSetSuspended = viewModel::bulkSetSuspended,
                        onBulkSetBuried = viewModel::bulkSetBuried,
                        onBulkSetDueRange = viewModel::bulkSetDueRange,
                        onBulkForgetSrs = viewModel::bulkForgetSrs,
                        onBulkSetBookmarks = viewModel::bulkSetBookmarks,
                        onBulkChangeCardType = viewModel::bulkChangeCardType,
                        onBulkMoveToTopic = viewModel::bulkMoveToTopic,
                        onBulkFindAndReplace = viewModel::bulkFindAndReplace,
                    )
                        CardsPane.SETS -> CardSetsScreen(
                            metrics = todayMetrics,
                            savedSets = savedSets,
                            matchingCountForSet = { set -> viewModel.cardsMatchingSet(set).size },
                            contentPadding = paneP,
                            onStartDueReview = viewModel::startDueReview,
                            onStartQuickQuiz = { n, grp, title -> viewModel.startQuickQuiz(n, grp, null, title) },
                            onStartBookmarks = { viewModel.startPracticeIds("Bookmarked Cards", bookmarks.toList()) },
                            onStartMistakes = {
                                val missIds = attemptMap.values.filter { !it.lastCorrect }.map { it.cardId }
                                viewModel.startPracticeIds("Recent Mistakes", missIds)
                            },
                            onBrowseTopics = viewModel::openTopicBrowser,
                            onOpenSetEditor = viewModel::openSetEditor,
                            onContinueOrStartSet = viewModel::continueOrStartReviewSet,
                            onRestartSet = viewModel::restartReviewSet,
                            onRedealRestSet = viewModel::redealRestOfReviewSet,
                            onDeleteSavedSet = viewModel::deleteReviewSet,
                        )
                    }
                }
            }
        }
    }
}

private fun tabIcon(tab: MainTab, selected: Boolean): ImageVector = when (tab) {
    MainTab.TODAY -> if (selected) Icons.Rounded.Home else Icons.Outlined.Home
    MainTab.LIBRARY -> if (selected) Icons.AutoMirrored.Rounded.MenuBook else Icons.AutoMirrored.Outlined.MenuBook
    MainTab.REVIEW -> if (selected) Icons.Rounded.Style else Icons.Outlined.Style
    MainTab.DRILL -> if (selected) Icons.Rounded.Calculate else Icons.Outlined.Calculate
    MainTab.CARDS -> if (selected) Icons.Rounded.ViewList else Icons.Outlined.ViewList
}
