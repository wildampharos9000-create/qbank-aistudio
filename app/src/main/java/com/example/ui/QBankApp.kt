package com.example.ui

import android.app.Activity
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.calculateEndPadding
import androidx.compose.foundation.layout.calculateStartPadding
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.MenuBook
import androidx.compose.material.icons.automirrored.rounded.MenuBook
import androidx.compose.material.icons.outlined.Calculate
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material.icons.outlined.StarOutline
import androidx.compose.material.icons.outlined.Style
import androidx.compose.material.icons.outlined.ViewList
import androidx.compose.material.icons.rounded.Calculate
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.KeyboardArrowDown
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material.icons.rounded.Style
import androidx.compose.material.icons.rounded.ViewList
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Snackbar
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.VerticalDivider
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import com.example.ui.components.FloatingPillNavBar
import com.example.ui.components.InteractiveTabTourPopup
import com.example.ui.components.SetupProcedurePopups
import com.example.ui.theme.PlusJakartaSansFamily
import com.example.ui.theme.QBankDefaults
import com.example.ui.theme.QBankTheme
import com.example.ui.theme.colorSchemeFor
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.domain.AppSettings
import com.example.domain.CardFilterPreset
import com.example.domain.CustomLectureDrill
import com.example.domain.LectureDrillPref
import com.example.domain.LectureDrillSource
import com.example.domain.LectureDrillVersion
import com.example.domain.QuestionCard
import com.example.domain.StudyMode
import com.example.domain.ThemeMode
import com.example.ui.screens.CardEditorBottomSheet
import com.example.ui.screens.CardsBrowserScreen
import com.example.ui.screens.CardsSetsHomeScreen
import com.example.ui.screens.DrillHubScreen
import com.example.ui.screens.DrillRunnerScreen
import com.example.ui.screens.DrillSetEditorScreen
import com.example.ui.screens.TopicBrowserScreen
import com.example.ui.screens.GlobalSearchScreen
import com.example.ui.screens.LibraryScreen
import com.example.ui.screens.NoteReaderScreen
import com.example.ui.screens.QuestionDetailScreen
import com.example.ui.screens.ReviewHubScreen
import com.example.ui.screens.SetEditorScreen
import com.example.ui.screens.SettingsScreen
import com.example.ui.screens.StudySessionScreen
import com.example.ui.screens.TodayScreen
import com.example.viewmodel.ActiveOverlay
import com.example.viewmodel.LectureDrillAiUiState
import com.example.viewmodel.MainTab
import com.example.viewmodel.QBankViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun QBankApp(viewModel: QBankViewModel) {
    val settings by viewModel.settings.collectAsStateWithLifecycle()
    val activeStudyMode by viewModel.activeStudyMode.collectAsStateWithLifecycle()
    val subjects by viewModel.subjects.collectAsStateWithLifecycle()
    val allNotes by viewModel.allNotes.collectAsStateWithLifecycle()
    val notes by viewModel.notes.collectAsStateWithLifecycle()
    val topicWebEntries by viewModel.topicWebEntries.collectAsStateWithLifecycle()
    val isLoadingBank by viewModel.isLoadingBank.collectAsStateWithLifecycle()
    val todayMetrics by viewModel.todayMetrics.collectAsStateWithLifecycle()
    val srsMap by viewModel.srsMap.collectAsStateWithLifecycle()
    val attemptMap by viewModel.attemptMap.collectAsStateWithLifecycle()
    val bookmarks by viewModel.bookmarks.collectAsStateWithLifecycle()
    val userNotes by viewModel.userNotes.collectAsStateWithLifecycle()
    val drillPacks by viewModel.drillPacks.collectAsStateWithLifecycle()
    val drillProgress by viewModel.drillProgress.collectAsStateWithLifecycle()
    val drillSets by viewModel.drillSets.collectAsStateWithLifecycle()
    val drillSetsExpanded by viewModel.drillSetsExpanded.collectAsStateWithLifecycle()
    val drillTopicTree by viewModel.drillTopicTree.collectAsStateWithLifecycle()
    val usableBankProblemCards by viewModel.usableBankProblemCards.collectAsStateWithLifecycle()
    val lectureDrillSources by viewModel.lectureDrillSources.collectAsStateWithLifecycle()
    val lectureDrillVersions by viewModel.lectureDrillVersions.collectAsStateWithLifecycle()
    val lectureDrillPrefs by viewModel.lectureDrillPrefs.collectAsStateWithLifecycle()
    val customLectureDrills by viewModel.customLectureDrills.collectAsStateWithLifecycle()
    val lectureDrillAiState by viewModel.lectureDrillAiState.collectAsStateWithLifecycle()
    val savedSets by viewModel.savedSets.collectAsStateWithLifecycle()
    val savedSearches by viewModel.savedSearches.collectAsStateWithLifecycle()
    val recents by viewModel.recents.collectAsStateWithLifecycle()
    val modeCards by viewModel.modeCards.collectAsStateWithLifecycle()
    val topicTree by viewModel.topicTree.collectAsStateWithLifecycle()
    val topicOutline by viewModel.topicOutline.collectAsStateWithLifecycle()
    val setMatchCounts by viewModel.setMatchCounts.collectAsStateWithLifecycle()
    val packsDone by viewModel.packsDone.collectAsStateWithLifecycle()
    val lastPackPath by viewModel.lastPackPath.collectAsStateWithLifecycle()
    val notePositions by viewModel.notePositions.collectAsStateWithLifecycle()
    val lastNotePath by viewModel.lastNotePath.collectAsStateWithLifecycle()
    val savedSections by viewModel.savedSections.collectAsStateWithLifecycle()
    val subjectWikiBySubject by viewModel.subjectWikiBySubject.collectAsStateWithLifecycle()
    val subjectFormulaSheet by viewModel.subjectFormulaSheet.collectAsStateWithLifecycle()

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
    val isImportingSync by viewModel.isImportingSync.collectAsStateWithLifecycle()
    val isCheckingContent by viewModel.isCheckingContent.collectAsStateWithLifecycle()
    val contentCheckProgress by viewModel.contentCheckProgress.collectAsStateWithLifecycle()
    val hasDownloadedContent by viewModel.hasDownloadedContent.collectAsStateWithLifecycle()
    val localImportProgress by viewModel.localImportProgress.collectAsStateWithLifecycle()
    val isSetupReady by viewModel.isSetupReady.collectAsStateWithLifecycle()
    val showSetupWizard by viewModel.showSetupWizard.collectAsStateWithLifecycle()
    val setupStep by viewModel.setupStep.collectAsStateWithLifecycle()
    val setupSelectedContent by viewModel.setupSelectedContent.collectAsStateWithLifecycle()
    val setupWantTour by viewModel.setupWantTour.collectAsStateWithLifecycle()
    val setupCanDismiss by viewModel.setupCanDismiss.collectAsStateWithLifecycle()
    val setupImportSummary by viewModel.setupImportSummary.collectAsStateWithLifecycle()
    val activeTourStep by viewModel.activeTourStep.collectAsStateWithLifecycle()

    val context = LocalContext.current
    val layoutDirection = LocalLayoutDirection.current
    val snackbarHostState = remember { SnackbarHostState() }
    var editingCard by remember { mutableStateOf<QuestionCard?>(null) }
    var showLibrarySavedSections by remember { mutableStateOf(false) }

    // Hoisted per-tab scroll state: survives tab switches AND overlay open/close
    val tabListStates = remember(activeStudyMode) {
        MainTab.entries.associateWith { LazyListState() }
    }

    val onRestartForContentUpdate: () -> Unit = remember(viewModel, context) {
        {
            viewModel.applyDownloadedContentAndClearBanner()
            (context as? Activity)?.recreate()
        }
    }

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
        if (isSetupReady) {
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
                                    containerColor = extras.frostedBar,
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
                                            label = {
                                                Text(
                                                    text = tab.label,
                                                    style = MaterialTheme.typography.labelMedium.copy(
                                                        fontFamily = PlusJakartaSansFamily,
                                                        fontWeight = FontWeight.SemiBold,
                                                        fontSize = 11.sp,
                                                    ),
                                                )
                                            },
                                            colors = QBankDefaults.navigationRailItemColors(),
                                            modifier = Modifier.testTag("nav_${tab.route}"),
                                        )
                                    }
                                }
                                VerticalDivider(thickness = 1.dp, color = extras.glassBorder)
                                Scaffold(
                                    topBar = {
                                        MainTopBar(
                                            tab = currentTab,
                                            studyMode = activeStudyMode,
                                            settings = settings,
                                            savedSectionsCount = savedSections.size,
                                            onOpenSavedSections = { showLibrarySavedSections = true },
                                            onSelectStudyMode = viewModel::setStudyMode,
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
                                            studyMode = activeStudyMode,
                                            settings = settings,
                                            contentPadding = innerPadding,
                                            tabListStates = tabListStates,
                                            showLibrarySavedSections = showLibrarySavedSections,
                                            onDismissLibrarySavedSections = { showLibrarySavedSections = false },
                                            viewModel = viewModel,
                                            todayMetrics = todayMetrics,
                                            recents = recents,
                                            isLoadingBank = isLoadingBank,
                                            notes = notes,
                                            allNotes = allNotes,
                                            subjectWikiBySubject = subjectWikiBySubject,
                                            topicWebEntries = topicWebEntries,
                                            topicOutline = topicOutline,
                                            savedSets = savedSets,
                                            setMatchCounts = setMatchCounts,
                                            packsDone = packsDone,
                                            lastPackPath = lastPackPath,
                                            notePositions = notePositions,
                                            lastNotePath = lastNotePath,
                                            savedSections = savedSections,
                                            drillPacks = drillPacks,
                                            drillProgress = drillProgress,
                                            usableBankProblemCards = usableBankProblemCards,
                                            drillSets = drillSets,
                                            drillSetsExpanded = drillSetsExpanded,
                                            lectureDrillSources = lectureDrillSources,
                                            lectureDrillVersions = lectureDrillVersions,
                                            lectureDrillPrefs = lectureDrillPrefs,
                                            customLectureDrills = customLectureDrills,
                                            lectureDrillAiState = lectureDrillAiState,
                                            contentUpdateReady = settings.contentUpdateReady,
                                            contentUpdateMessage = settings.lastContentUpdateMsg,
                                            onRestartForContentUpdate = onRestartForContentUpdate,
                                            modifier = Modifier.widthIn(max = 760.dp),
                                        )
                                    }
                                }
                            }
                        } else {
                            Box(modifier = Modifier.fillMaxSize()) {
                                Scaffold(
                                    topBar = {
                                        MainTopBar(
                                            tab = currentTab,
                                            studyMode = activeStudyMode,
                                            settings = settings,
                                            savedSectionsCount = savedSections.size,
                                            onOpenSavedSections = { showLibrarySavedSections = true },
                                            onSelectStudyMode = viewModel::setStudyMode,
                                            onOpenSearch = viewModel::openGlobalSearch,
                                            onOpenSettings = viewModel::openSettings,
                                        )
                                    },
                                    snackbarHost = {
                                        QBankSnackbarHost(
                                            hostState = snackbarHostState,
                                            modifier = Modifier
                                                .navigationBarsPadding()
                                                .padding(bottom = 86.dp),
                                        )
                                    },
                                    containerColor = Color.Transparent,
                                ) { innerPadding ->
                                    val floatingSafePadding = PaddingValues(
                                        start = innerPadding.calculateStartPadding(layoutDirection),
                                        top = innerPadding.calculateTopPadding(),
                                        end = innerPadding.calculateEndPadding(layoutDirection),
                                        bottom = innerPadding.calculateBottomPadding() + 92.dp,
                                    )
                                    TabContentHost(
                                        tab = currentTab,
                                        studyMode = activeStudyMode,
                                        settings = settings,
                                        contentPadding = floatingSafePadding,
                                        tabListStates = tabListStates,
                                        showLibrarySavedSections = showLibrarySavedSections,
                                        onDismissLibrarySavedSections = { showLibrarySavedSections = false },
                                        viewModel = viewModel,
                                        todayMetrics = todayMetrics,
                                        recents = recents,
                                        isLoadingBank = isLoadingBank,
                                        notes = notes,
                                        allNotes = allNotes,
                                        subjectWikiBySubject = subjectWikiBySubject,
                                        topicWebEntries = topicWebEntries,
                                        topicOutline = topicOutline,
                                        savedSets = savedSets,
                                        setMatchCounts = setMatchCounts,
                                        packsDone = packsDone,
                                        lastPackPath = lastPackPath,
                                        notePositions = notePositions,
                                        lastNotePath = lastNotePath,
                                        savedSections = savedSections,
                                        drillPacks = drillPacks,
                                        drillProgress = drillProgress,
                                        usableBankProblemCards = usableBankProblemCards,
                                        drillSets = drillSets,
                                        drillSetsExpanded = drillSetsExpanded,
                                        lectureDrillSources = lectureDrillSources,
                                        lectureDrillVersions = lectureDrillVersions,
                                        lectureDrillPrefs = lectureDrillPrefs,
                                        customLectureDrills = customLectureDrills,
                                        lectureDrillAiState = lectureDrillAiState,
                                        contentUpdateReady = settings.contentUpdateReady,
                                        contentUpdateMessage = settings.lastContentUpdateMsg,
                                        onRestartForContentUpdate = onRestartForContentUpdate,
                                    )
                                }

                                FloatingPillNavBar(
                                    currentTab = currentTab,
                                    onSelectTab = viewModel::selectTab,
                                    iconForTab = ::tabIcon,
                                    modifier = Modifier.align(Alignment.BottomCenter),
                                )
                            }
                        }
                    }
                }

                ActiveOverlay.StudySession -> {
                    val sess = studySession
                    if (sess != null) {
                        val card = sess.currentCardId?.let { viewModel.getCardById(it) }
                        val readPack = remember(card?.id, allNotes) {
                            card?.let { viewModel.resolveNoteForCard(it) }
                        }
                        StudySessionScreen(
                            session = sess,
                            card = card,
                            srsState = card?.let { srsMap[it.id] },
                            srsMap = srsMap,
                            allCards = modeCards,
                            outline = topicOutline,
                            topicTree = topicTree,
                            isBookmarked = card != null && card.id in bookmarks,
                            userNote = card?.let { userNotes[it.id].orEmpty() }.orEmpty(),
                            settings = settings,
                            onBack = viewModel::closeOverlay,
                            onSelectChoice = viewModel::selectChoiceInSession,
                            onRevealAnswer = viewModel::revealSessionAnswer,
                            onUndoReveal = viewModel::undoRevealInSession,
                            onGradeSrs = viewModel::gradeSessionCard,
                            onGradePractice = viewModel::gradePracticeCard,
                            onNextQuiz = viewModel::nextQuizCard,
                            onUndoLast = viewModel::undoLastSessionGrade,
                            onRetryMissed = viewModel::retryMissedInSession,
                            onToggleBookmark = viewModel::toggleBookmark,
                            onSaveUserNote = viewModel::saveUserNote,
                            onSetFlag = viewModel::setCardFlag,
                            onToggleBury = viewModel::toggleBuryCard,
                            onToggleSuspend = viewModel::toggleSuspendCard,
                            onSetDueDays = viewModel::setCardDueInDays,
                            onResetSrs = viewModel::resetCardSrs,
                            onOpenEditor = { editingCard = it },
                            onQuickUpdateTags = viewModel::quickUpdateCardTags,
                            onRenameOrDeleteTag = viewModel::renameOrDeleteTag,
                            readPackTitle = readPack?.title,
                            onOpenReadPack = if (card != null && readPack != null) {
                                { viewModel.openReadPackForCard(card) }
                            } else {
                                null
                            },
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
                            onSetCursor = viewModel::setDrillCursor,
                            onToggleKeypad = viewModel::toggleDrillKeypad,
                            onToggleHint = viewModel::toggleDrillHint,
                            onToggleGiven = viewModel::toggleDrillGiven,
                            onToggleStemCollapsed = viewModel::toggleDrillStemCollapsed,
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
                            onOpenReadMore = { target -> viewModel.openNote(target.note, target.heading) },
                        )
                    }
                }

                is ActiveOverlay.NoteReader -> {
                    val activePath = noteReader.meta?.path.orEmpty()
                    NoteReaderScreen(
                        state = noteReader,
                        settings = settings,
                        isPackDone = activePath.isNotEmpty() && activePath in packsDone,
                        savedSections = savedSections,
                        resolveWikilink = { target -> viewModel.resolveWikilink(target) != null },
                        onOpenWikilink = viewModel::openWikilink,
                        onSaveNotePosition = viewModel::saveNotePosition,
                        onTogglePackDone = viewModel::togglePackDone,
                        onToggleSavedSection = viewModel::toggleSavedSection,
                        onBack = viewModel::closeOverlay,
                        onSetFontStep = viewModel::setReaderFontStep,
                        onSetSerif = viewModel::setReaderSerif,
                        onStartStudyLoopCards = viewModel::startStudyLoopCards,
                        onStartStudyLoopDrill = viewModel::startStudyLoopDrill,
                        figureLoader = viewModel::loadFigure,
                        figureZoomLoader = viewModel::decodeFigureForZoom,
                    )
                }

                is ActiveOverlay.QuestionDetail -> {
                    val card = viewModel.getCardById(activeOverlay.cardId)
                    if (card != null) {
                        val readPack = remember(card.id, allNotes) {
                            viewModel.resolveNoteForCard(card)
                        }
                        QuestionDetailScreen(
                            card = card,
                            listIds = activeOverlay.listIds,
                            allCards = modeCards,
                            outline = topicOutline,
                            topicTree = topicTree,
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
                            onQuickUpdateTags = viewModel::quickUpdateCardTags,
                            onRenameOrDeleteTag = viewModel::renameOrDeleteTag,
                            readPackTitle = readPack?.title,
                            onOpenReadPack = readPack?.let { { viewModel.openReadPackForCard(card) } },
                        )
                    }
                }

                ActiveOverlay.GlobalSearch -> {
                    GlobalSearchScreen(
                        studyMode = activeStudyMode,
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
                        onRenameNode = viewModel::renameTopicNode,
                    )
                }

                is ActiveOverlay.SetEditor -> {
                    val existing = activeOverlay.setId?.let { id -> savedSets.firstOrNull { it.id == id } }
                    SetEditorScreen(
                        initialSet = existing,
                        allCards = modeCards,
                        topicTree = topicTree,
                        srsMap = srsMap,
                        attemptMap = attemptMap,
                        bookmarks = bookmarks,
                        onBack = viewModel::closeOverlay,
                        onSave = viewModel::saveReviewSetFromEditor,
                        onDelete = viewModel::deleteReviewSet,
                    )
                }

                is ActiveOverlay.DrillSetEditor -> {
                    val existing = activeOverlay.setId?.let { id -> drillSets.firstOrNull { it.id == id } }
                    DrillSetEditorScreen(
                        initialSet = existing,
                        topicTree = drillTopicTree,
                        drillPacks = drillPacks,
                        usableBankCards = usableBankProblemCards,
                        onBack = viewModel::closeOverlay,
                        onSave = viewModel::saveDrillSetFromEditor,
                        onDelete = viewModel::deleteDrillSet,
                    )
                }

                ActiveOverlay.CardBrowser -> {
                    CardsBrowserScreen(
                        studyMode = activeStudyMode,
                        filter = browserFilter,
                        filteredCards = filteredBrowserCards,
                        outline = topicOutline,
                        topicTree = topicTree,
                        metrics = todayMetrics,
                        srsMap = srsMap,
                        attemptMap = attemptMap,
                        bookmarks = bookmarks,
                        savedSearches = savedSearches,
                        queryErrors = browserQueryErrors,
                        onBack = viewModel::closeOverlay,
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
                }

                ActiveOverlay.Settings -> {
                    SettingsScreen(
                        settings = settings,
                        isSyncing = isSyncing,
                        isImportingSync = isImportingSync,
                        isCheckingContent = isCheckingContent,
                        contentCheckProgress = contentCheckProgress,
                        hasDownloadedContent = hasDownloadedContent,
                        localImportProgress = localImportProgress,
                        onBack = viewModel::closeOverlay,
                        onSetThemeMode = viewModel::setThemeMode,
                        onSetPalette = viewModel::setPalette,
                        onSetShuffleOptions = viewModel::setShuffleOptions,
                        onReshuffle = viewModel::reshuffleOptions,
                        onSetNewPerDay = viewModel::setNewPerDay,
                        onSaveGitHub = viewModel::saveGitHubConfig,
                        onSetGitHubUploadEnabled = viewModel::setGitHubUploadEnabled,
                        onClearGitHubToken = viewModel::clearGitHubToken,
                        onUploadToGitHub = viewModel::uploadToGitHub,
                        onSaveAndUploadToGitHub = viewModel::saveAndUploadToGitHub,
                        onSaveContentSource = viewModel::saveContentSourceConfig,
                        onSaveContentConnection = viewModel::saveContentConnection,
                        onCheckContentUpdates = { viewModel.checkForContentUpdates(manual = true) },
                        onSaveAndCheckContentUpdates = viewModel::saveAndCheckContentUpdates,
                        onClearImportedContent = viewModel::clearImportedContent,
                        onRestartForContentUpdate = onRestartForContentUpdate,
                        onImportCardFiles = viewModel::importCardFiles,
                        onImportNoteFiles = viewModel::importNoteFiles,
                        onImportWorkbookFiles = viewModel::importWorkbookFiles,
                        cardEditsCount = viewModel.cardEdits.collectAsStateWithLifecycle().value.size,
                        tagChangesCount = viewModel.tagChangesCount.collectAsStateWithLifecycle().value,
                        suspendedCardsCount = srsMap.values.count { it.suspended },
                        studiedCardsCount = srsMap.values.count { it.reps > 0 || it.lapses > 0 || it.last > 0L },
                        onBuildMasterbankEditsJson = viewModel::buildMasterbankEditsJson,
                        onBuildStudyStateJson = viewModel::buildStudyStateJson,
                        onBuildProgressJson = viewModel::buildProgressJson,
                        onBuildEditsJson = viewModel::buildEditsJson,
                        onImportPhoneSyncFromGitHub = viewModel::importPhoneSyncFromGitHub,
                        onImportPhoneSyncFiles = viewModel::importPhoneSyncFiles,
                        onResetProgress = viewModel::resetAllProgress,
                        onOpenSetupWizard = { viewModel.openSetupWizard() },
                        onStartGuidedTour = viewModel::startGuidedTour,
                        onTriggerFreshStart = viewModel::triggerFullFreshStart,
                    )
                }
            }
        }
        }

        // Interactive post-setup 5-tab tour pop-up
        val tourStep = activeTourStep
        if (isSetupReady && !showSetupWizard && tourStep != null && overlay == ActiveOverlay.None) {
            InteractiveTabTourPopup(
                step = tourStep,
                onNext = viewModel::nextTourStep,
                onBack = viewModel::prevTourStep,
                onJumpTo = viewModel::jumpToTourStep,
                onSkip = viewModel::skipTour,
            )
        }

        // Interactive fresh-start setup procedure pop-ups
        if (isSetupReady && showSetupWizard) {
            SetupProcedurePopups(
                step = setupStep,
                settings = settings,
                selectedContentMode = setupSelectedContent,
                wantTour = setupWantTour,
                canDismiss = setupCanDismiss,
                isCheckingContent = isCheckingContent,
                contentCheckProgress = contentCheckProgress,
                localImportProgress = localImportProgress,
                importSummary = setupImportSummary,
                onSetStep = viewModel::setSetupStep,
                onNext = viewModel::nextSetupStep,
                onBack = viewModel::prevSetupStep,
                onDismiss = viewModel::dismissSetupWizard,
                onSelectContentMode = viewModel::selectSetupContentMode,
                onSelectStudyMode = viewModel::setStudyMode,
                onSetThemeMode = viewModel::setThemeMode,
                onSetPalette = viewModel::setPalette,
                onSetReaderSerif = viewModel::setReaderSerif,
                onSetReaderFontStep = viewModel::setReaderFontStep,
                onSetNewPerDay = viewModel::setNewPerDay,
                onSetShuffleOptions = viewModel::setShuffleOptions,
                onSetWantTour = viewModel::setSetupWantTour,
                onSaveContentSource = viewModel::saveContentSourceConfig,
                onSaveGitHubToken = viewModel::saveGitHubConfig,
                onCheckContentUpdates = { viewModel.checkForContentUpdates(manual = true) },
                onPullFromGitHub = viewModel::saveAndCheckContentUpdates,
                onImportCardFiles = viewModel::importCardFiles,
                onImportNoteFiles = viewModel::importNoteFiles,
                onImportWorkbookFiles = viewModel::importWorkbookFiles,
                onComplete = viewModel::completeSetupWizard,
            )
        }

        // Overlay Snackbar host when full-screen overlays or setup wizard are active
        if (overlay != ActiveOverlay.None || showSetupWizard) {
            QBankSnackbarHost(
                hostState = snackbarHostState,
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .padding(bottom = if (showSetupWizard) 24.dp else 84.dp),
            )
        }
    }

    editingCard?.let { cardToEdit ->
        CardEditorBottomSheet(
            card = cardToEdit,
            outline = topicOutline,
            topicTree = topicTree,
            onDismiss = { editingCard = null },
            onSave = { id, fields -> viewModel.saveCardEdit(id, fields) },
            onRevert = { id -> viewModel.revertCardEdit(id) },
        )
    }

    com.example.ui.components.SubjectFormulaSheetModal(
        state = subjectFormulaSheet,
        onDismiss = viewModel::dismissSubjectFormulaSheet,
        onOpenPackByPath = viewModel::openNoteByPath,
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun MainTopBar(
    tab: MainTab,
    studyMode: StudyMode,
    settings: AppSettings,
    savedSectionsCount: Int = 0,
    onOpenSavedSections: () -> Unit = {},
    onSelectStudyMode: (StudyMode) -> Unit,
    onOpenSearch: () -> Unit,
    onOpenSettings: () -> Unit,
) {
    var modeMenuOpen by remember { mutableStateOf(false) }
    val systemDark = isSystemInDarkTheme()
    val isDark = when (settings.themeMode) {
        ThemeMode.AUTO -> systemDark
        ThemeMode.DARK -> true
        ThemeMode.LIGHT -> false
    }

    TopAppBar(
        title = {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp),
            ) {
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
                Box {
                    Surface(
                        onClick = { modeMenuOpen = true },
                        shape = CircleShape,
                        color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.85f),
                        contentColor = MaterialTheme.colorScheme.onPrimaryContainer,
                        border = BorderStroke(
                            1.dp,
                            MaterialTheme.colorScheme.primary.copy(alpha = 0.30f),
                        ),
                        modifier = Modifier
                            .minimumInteractiveComponentSize()
                            .testTag("topbar_mode_switcher"),
                    ) {
                        Row(
                            modifier = Modifier.padding(start = 10.dp, end = 6.dp, top = 5.dp, bottom = 5.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp),
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(8.dp)
                                    .clip(CircleShape)
                                    .background(MaterialTheme.colorScheme.primary),
                            )
                            Text(
                                text = studyMode.code,
                                style = MaterialTheme.typography.labelMedium.copy(
                                    fontFamily = PlusJakartaSansFamily,
                                    fontWeight = FontWeight.Bold,
                                    letterSpacing = 0.6.sp,
                                ),
                            )
                            Icon(
                                imageVector = Icons.Rounded.KeyboardArrowDown,
                                contentDescription = "Switch study mode",
                                modifier = Modifier.size(16.dp),
                            )
                        }
                    }

                    DropdownMenu(
                        expanded = modeMenuOpen,
                        onDismissRequest = { modeMenuOpen = false },
                    ) {
                        StudyMode.entries.forEach { mode ->
                            val isSelected = mode == studyMode
                            val swatchColor = colorSchemeFor(settings.paletteFor(mode), isDark).primary
                            DropdownMenuItem(
                                text = {
                                    Column {
                                        Text(
                                            text = mode.code,
                                            style = MaterialTheme.typography.labelLarge.copy(
                                                fontFamily = PlusJakartaSansFamily,
                                                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.SemiBold,
                                            ),
                                            color = if (isSelected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurface,
                                        )
                                        Text(
                                            text = mode.fullName,
                                            style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                                        )
                                    }
                                },
                                leadingIcon = {
                                    Box(
                                        modifier = Modifier
                                            .size(12.dp)
                                            .clip(CircleShape)
                                            .background(swatchColor),
                                    )
                                },
                                trailingIcon = if (isSelected) {
                                    {
                                        Icon(
                                            imageVector = Icons.Rounded.Check,
                                            contentDescription = "Active mode",
                                            tint = MaterialTheme.colorScheme.primary,
                                            modifier = Modifier.size(18.dp),
                                        )
                                    }
                                } else {
                                    null
                                },
                                onClick = {
                                    modeMenuOpen = false
                                    onSelectStudyMode(mode)
                                },
                                modifier = Modifier.testTag("topbar_mode_${mode.code.lowercase()}"),
                            )
                        }
                    }
                }
            }
        },
        actions = {
            if (tab == MainTab.LIBRARY) {
                IconButton(
                    onClick = onOpenSavedSections,
                    modifier = Modifier.testTag("topbar_saved_sections_button"),
                ) {
                    if (savedSectionsCount > 0) {
                        BadgedBox(
                            badge = {
                                Badge {
                                    Text(if (savedSectionsCount > 99) "99+" else "$savedSectionsCount")
                                }
                            },
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Star,
                                contentDescription = "Saved sections ($savedSectionsCount)",
                                tint = MaterialTheme.colorScheme.primary,
                            )
                        }
                    } else {
                        Icon(
                            imageVector = Icons.Outlined.StarOutline,
                            contentDescription = "Saved sections",
                        )
                    }
                }
            }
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
    studyMode: StudyMode,
    settings: AppSettings,
    contentPadding: PaddingValues,
    tabListStates: Map<MainTab, LazyListState>,
    showLibrarySavedSections: Boolean,
    onDismissLibrarySavedSections: () -> Unit,
    viewModel: QBankViewModel,
    todayMetrics: com.example.viewmodel.TodayMetrics,
    recents: List<com.example.domain.RecentEntry>,
    isLoadingBank: Boolean,
    notes: List<com.example.domain.PrimerNoteMeta>,
    allNotes: List<com.example.domain.PrimerNoteMeta>,
    subjectWikiBySubject: Map<String, com.example.domain.PrimerNoteMeta>,
    topicWebEntries: List<com.example.domain.LibraryGrouping.TopicWebRoadmapEntry>,
    topicOutline: com.example.domain.Taxonomy.Outline,
    savedSets: List<com.example.domain.SavedReviewSet>,
    setMatchCounts: Map<String, Int>,
    packsDone: Set<String>,
    lastPackPath: String,
    notePositions: Map<String, Float>,
    lastNotePath: String,
    savedSections: List<com.example.domain.SavedNoteSection>,
    drillPacks: List<com.example.domain.DrillPack>,
    drillProgress: Map<String, Map<String, Pair<Boolean, Int>>>,
    usableBankProblemCards: List<QuestionCard>,
    drillSets: List<com.example.domain.SavedDrillSet>,
    drillSetsExpanded: Boolean,
    lectureDrillSources: List<LectureDrillSource>,
    lectureDrillVersions: List<LectureDrillVersion>,
    lectureDrillPrefs: Map<String, LectureDrillPref>,
    customLectureDrills: List<CustomLectureDrill>,
    lectureDrillAiState: LectureDrillAiUiState,
    contentUpdateReady: Boolean = false,
    contentUpdateMessage: String = "",
    onRestartForContentUpdate: () -> Unit = {},
    modifier: Modifier = Modifier,
) {
    val continueNote = remember(notes, lastNotePath, notePositions) {
        val libNotes = com.example.domain.LibraryGrouping.filterLibraryNotes(notes)
        val fromLast = if (lastNotePath.isBlank()) null else libNotes.firstOrNull { it.path == lastNotePath }
        fromLast ?: libNotes.firstOrNull { (notePositions[it.path] ?: 0f) > 0.01f }
    }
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
                studyMode = studyMode,
                settings = settings,
                metrics = todayMetrics,
                recents = recents,
                isLoadingBank = isLoadingBank,
                contentPadding = contentPadding,
                onSelectStudyMode = viewModel::setStudyMode,
                onStartDueReview = viewModel::startDueReview,
                onStartQuick10 = { viewModel.startQuickQuiz(10, studyMode.code, null, "${studyMode.code} Quick 10") },
                onOpenReviewSets = viewModel::openCardSetsOnCardsTab,
                onOpenBookmarks = { viewModel.openBrowserWithPreset(CardFilterPreset.BOOKMARKED) },
                onOpenMistakes = { viewModel.openBrowserWithPreset(CardFilterPreset.MISTAKES) },
                onOpenGroupCards = { grp ->
                    viewModel.updateBrowserFilter { com.example.viewmodel.BrowserFilterState(taxSel = setOf(grp)) }
                    viewModel.openCardBrowser()
                },
                onOpenSubjectCards = viewModel::openSubjectCards,
                onOpenRecent = viewModel::openRecent,
                continueNote = continueNote,
                continueNoteProgress = continueNote?.let { notePositions[it.path] ?: 0f } ?: 0f,
                onOpenContinueNote = { note -> viewModel.openNote(note) },
                contentUpdateReady = contentUpdateReady,
                contentUpdateMessage = contentUpdateMessage,
                onRestartForContentUpdate = onRestartForContentUpdate,
                onOpenAddContent = { viewModel.openSetupWizard(com.example.domain.SetupWizardEngine.SetupStep.CONTENT) },
                onOpenSetupWizard = { viewModel.openSetupWizard() },
                onToggleConfirmedOnly = viewModel::setConfirmedOnlyStudy,
                listState = tabListStates.getValue(MainTab.TODAY),
            )
            MainTab.LIBRARY -> LibraryScreen(
                studyMode = studyMode,
                notes = notes,
                allNotes = allNotes,
                subjectWikiBySubject = subjectWikiBySubject,
                topicWebEntries = topicWebEntries,
                topicOutline = topicOutline,
                packsDone = packsDone,
                lastNotePath = lastNotePath,
                notePositions = notePositions,
                savedSections = savedSections,
                showSavedSectionsSheet = showLibrarySavedSections,
                onDismissSavedSectionsSheet = onDismissLibrarySavedSections,
                contentPadding = contentPadding,
                onOpenNote = { meta, heading -> viewModel.openNote(meta, heading) },
                onRemoveSavedSection = viewModel::removeSavedSection,
                onOpenWikiForTopic = viewModel::openWikiReferenceForTopic,
                onOpenSubjectFormulaSheet = viewModel::openSubjectFormulaSheet,
                findMatchingCardsForPlannedTopic = viewModel::findMatchingCardsForPlannedTopic,
                onStudyPlannedTopicCards = viewModel::studyPlannedTopicCards,
                listState = tabListStates.getValue(MainTab.LIBRARY),
            )
            MainTab.REVIEW -> ReviewHubScreen(
                notes = notes,
                packsDone = packsDone,
                lastPackPath = lastPackPath,
                notePositions = notePositions,
                contentPadding = contentPadding,
                onOpenNote = { meta -> viewModel.openNote(meta) },
                onTogglePackDone = viewModel::togglePackDone,
                findCompanionDrill = viewModel::findCompanionDrillForNote,
                onStartDrill = { pack -> viewModel.startDrillPack(pack) },
                studyMode = studyMode,
                topicOutline = topicOutline,
                onOpenSubjectFormulaSheet = viewModel::openSubjectFormulaSheet,
                listState = tabListStates.getValue(MainTab.REVIEW),
            )
            MainTab.DRILL -> DrillHubScreen(
                studyMode = studyMode,
                packs = drillPacks,
                drillProgress = drillProgress,
                usableBankCards = usableBankProblemCards,
                drillSets = drillSets,
                drillSetsExpanded = drillSetsExpanded,
                lectureDrillSources = lectureDrillSources,
                lectureDrillVersions = lectureDrillVersions,
                lectureDrillPrefs = lectureDrillPrefs,
                customLectureDrills = customLectureDrills,
                lectureDrillAiState = lectureDrillAiState,
                contentPadding = contentPadding,
                onToggleDrillSetsExpanded = viewModel::setDrillSetsExpanded,
                onOpenDrillSetEditor = viewModel::openDrillSetEditor,
                onStartOrContinueDrillSet = viewModel::continueOrStartDrillSet,
                onDeleteDrillSet = viewModel::deleteDrillSet,
                onStartPack = viewModel::startDrillPack,
                onClearPackProgress = viewModel::clearDrillProgress,
                onStartProblemBankDrill = { grp, subj -> viewModel.startProblemSolvingDrill(10, grp, subj) },
                onAttachLectureFiles = viewModel::attachLectureDrillFiles,
                onToggleLectureSource = viewModel::toggleLectureDrillSource,
                onDeleteLectureSource = viewModel::deleteLectureDrillSource,
                onGenerateLectureDrill = viewModel::generateLectureDrill,
                onSaveLectureHistoryPrefs = viewModel::saveLectureDrillHistoryPreferences,
                onActivateLectureVersion = viewModel::activateLectureDrillVersion,
                onRevertLectureToBase = viewModel::revertLectureDrillToBase,
                onRenameCustomLectureDrill = viewModel::renameCustomLectureDrill,
                onDeleteCustomLectureDrill = viewModel::deleteCustomLectureDrill,
                onClearLectureAiError = viewModel::clearLectureDrillAiError,
                onDismissPendingRename = viewModel::dismissPendingCustomDrillRename,
                listState = tabListStates.getValue(MainTab.DRILL),
            )
            MainTab.CARDS -> CardsSetsHomeScreen(
                studyMode = studyMode,
                metrics = todayMetrics,
                savedSets = savedSets,
                setMatchCounts = setMatchCounts,
                contentPadding = contentPadding,
                onStartDueReview = viewModel::startDueReview,
                onOpenCardBrowser = viewModel::openCardBrowser,
                onBrowseSubjects = viewModel::openTopicBrowser,
                onStartQuickQuiz = { n, grp, title -> viewModel.startQuickQuiz(n, grp, null, title) },
                onStartBookmarks = viewModel::startModeBookmarks,
                onStartMistakes = viewModel::startModeMistakes,
                onOpenSetEditor = viewModel::openSetEditor,
                onContinueOrStartSet = viewModel::continueOrStartReviewSet,
                onRestartSet = viewModel::restartReviewSet,
                onRedealRestSet = viewModel::redealRestOfReviewSet,
                onDeleteSavedSet = viewModel::deleteReviewSet,
                confirmedOnlyStudy = settings.confirmedOnlyStudy,
                onToggleConfirmedOnly = viewModel::setConfirmedOnlyStudy,
                listState = tabListStates.getValue(MainTab.CARDS),
            )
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
