package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material.icons.outlined.Delete
import androidx.compose.material.icons.outlined.EditNote
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.Bookmark
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Flag
import androidx.compose.material.icons.rounded.MoreVert
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Style
import androidx.compose.material.icons.rounded.Warning
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.domain.AppSettings
import com.example.domain.OptionShuffler
import com.example.domain.QuestionCard
import com.example.domain.SavedReviewSet
import com.example.domain.SpacedRepetitionEngine
import com.example.domain.SrsState
import com.example.domain.SubjectBankMeta
import com.example.ui.components.CardActionBottomSheet
import com.example.ui.components.EmptyStateBlock
import com.example.ui.components.HeroCardContainer
import com.example.ui.components.SectionHeader
import com.example.ui.components.StatusPill
import com.example.ui.theme.AnkiFlagColors
import com.example.ui.theme.QBankDefaults
import com.example.ui.theme.QBankTheme
import com.example.viewmodel.StudySessionState
import com.example.viewmodel.TodayMetrics

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun ReviewHubScreen(
    metrics: TodayMetrics,
    subjects: List<SubjectBankMeta>,
    savedSets: List<SavedReviewSet>,
    contentPadding: PaddingValues,
    onStartDueReview: () -> Unit,
    onStartQuickQuiz: (Int, String?, String) -> Unit,
    onStartBookmarks: () -> Unit,
    onStartMistakes: () -> Unit,
    onBrowseTopics: () -> Unit,
    onRunSavedSet: (SavedReviewSet) -> Unit,
    onDeleteSavedSet: (String) -> Unit,
    onCreateSavedSet: (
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
    ) -> Unit,
    modifier: Modifier = Modifier,
) {
    var showCreateSheet by remember { mutableStateOf(false) }

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(
            start = 16.dp,
            end = 16.dp,
            top = contentPadding.calculateTopPadding() + 8.dp,
            bottom = contentPadding.calculateBottomPadding() + 28.dp,
        ),
        verticalArrangement = Arrangement.spacedBy(18.dp),
    ) {
        item(key = "review_hero") {
            HeroCardContainer {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Text(
                            text = "SPACED REPETITION",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.primary,
                        )
                        Text(
                            text = if (metrics.dueCount > 0) "${metrics.dueCount} due for review" else "Daily review queue",
                            style = MaterialTheme.typography.headlineSmall,
                        )
                        Text(
                            text = "SM-2 scheduling · Again / Hard / Good / Easy",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }
                    Button(
                        onClick = onStartDueReview,
                        shape = CircleShape,
                        modifier = Modifier.testTag("review_start_due_button"),
                    ) {
                        Icon(Icons.Rounded.PlayArrow, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(Modifier.width(4.dp))
                        Text("Study")
                    }
                }
            }
        }

        // Built-in Board Exam Decks
        item(key = "quick_decks") {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                SectionHeader(title = "Board Exam Decks")
                Surface(
                    shape = MaterialTheme.shapes.large,
                    color = MaterialTheme.colorScheme.surfaceContainerLow,
                ) {
                    Column(modifier = Modifier.fillMaxWidth()) {
                        QuickDeckRow("Browse by topic", "Subject area, topic and subtopic, with what you have tried", "Outline") {
                            onBrowseTopics()
                        }
                        HorizontalDivider(Modifier.padding(horizontal = 16.dp), color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f))
                        QuickDeckRow("MESL Sprint (15)", "Math, Engineering Econ & Laws", "MESL") {
                            onStartQuickQuiz(15, "MESL", "MESL Sprint")
                        }
                        HorizontalDivider(Modifier.padding(horizontal = 16.dp), color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f))
                        QuickDeckRow("PIPE Sprint (15)", "Power & Industrial Plant Engineering", "PIPE") {
                            onStartQuickQuiz(15, "PIPE", "PIPE Sprint")
                        }
                        HorizontalDivider(Modifier.padding(horizontal = 16.dp), color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f))
                        QuickDeckRow("MDSP Sprint (15)", "Machine Design, Materials & Shop Practice", "MDSP") {
                            onStartQuickQuiz(15, "MDSP", "MDSP Sprint")
                        }
                        HorizontalDivider(Modifier.padding(horizontal = 16.dp), color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f))
                        QuickDeckRow("Bookmarked Cards", "${metrics.bookmarkCount} starred questions", "Saved") {
                            onStartBookmarks()
                        }
                        HorizontalDivider(Modifier.padding(horizontal = 16.dp), color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f))
                        QuickDeckRow("Recent Mistakes", "${metrics.mistakeCount} missed on last attempt", "Retry") {
                            onStartMistakes()
                        }
                    }
                }
            }
        }

        // Custom Saved Review Sets
        item(key = "custom_sets_header") {
            SectionHeader(
                title = "Your Custom Sets (${savedSets.size})",
                actionLabel = "+ New set",
                onAction = { showCreateSheet = true },
            )
        }

        if (savedSets.isEmpty()) {
            item(key = "empty_sets") {
                EmptyStateBlock(
                    icon = Icons.Rounded.Style,
                    title = "No custom review sets yet",
                    subtitle = "Filter by board group, subject area, verification status, or bookmarks to build focused exam sets.",
                ) {
                    FilledTonalButton(
                        onClick = { showCreateSheet = true },
                        shape = CircleShape,
                        modifier = Modifier.testTag("review_new_set_button"),
                    ) {
                        Icon(Icons.Rounded.Add, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(Modifier.width(6.dp))
                        Text("Create a review set")
                    }
                }
            }
        } else {
            items(savedSets, key = { it.id }) { set ->
                Surface(
                    onClick = { onRunSavedSet(set) },
                    shape = MaterialTheme.shapes.large,
                    color = MaterialTheme.colorScheme.surfaceContainerLow,
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                    ) {
                        Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                            Text(set.name, style = MaterialTheme.typography.titleMedium)
                            val desc = buildList {
                                set.boardGroup?.let { add(it) }
                                set.subjectArea?.let { add(it) }
                                if (set.bookmarksOnly) add("Bookmarks only")
                                if (set.includeVerified && !set.includeSourceOnly) add("Fact-verified")
                            }.ifEmpty { listOf("All subjects") }.joinToString(" · ")
                            Text(
                                text = desc,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                maxLines = 2,
                                overflow = TextOverflow.Ellipsis,
                            )
                        }
                        IconButton(onClick = { onDeleteSavedSet(set.id) }) {
                            Icon(
                                imageVector = Icons.Outlined.Delete,
                                contentDescription = "Delete ${set.name}",
                                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                            )
                        }
                    }
                }
            }
        }
    }

    if (showCreateSheet) {
        CreateReviewSetSheet(
            subjects = subjects,
            onDismiss = { showCreateSheet = false },
            onSave = { name, grp, area, topic, mcq, open, ver, src, warn, bms ->
                onCreateSavedSet(name, grp, area, topic, mcq, open, ver, src, warn, bms)
                showCreateSheet = false
            },
        )
    }
}

@Composable
private fun QuickDeckRow(title: String, subtitle: String, badge: String, onClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .heightIn(min = 60.dp)
            .padding(horizontal = 16.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(title, style = MaterialTheme.typography.titleSmall)
            Text(
                text = subtitle,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
        }
        StatusPill(
            text = badge,
            containerColor = MaterialTheme.colorScheme.primaryContainer,
            contentColor = MaterialTheme.colorScheme.onPrimaryContainer,
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
private fun CreateReviewSetSheet(
    subjects: List<SubjectBankMeta>,
    onDismiss: () -> Unit,
    onSave: (String, String?, String?, String?, Boolean, Boolean, Boolean, Boolean, Boolean, Boolean) -> Unit,
) {
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    var name by remember { mutableStateOf("") }
    var boardGroup by remember { mutableStateOf<String?>(null) }
    var subjectArea by remember { mutableStateOf<String?>(null) }
    var includeMcq by remember { mutableStateOf(true) }
    var includeOpen by remember { mutableStateOf(true) }
    var includeVerified by remember { mutableStateOf(true) }
    var includeSourceOnly by remember { mutableStateOf(true) }
    var includeWarned by remember { mutableStateOf(false) }
    var bookmarksOnly by remember { mutableStateOf(false) }

    val availableSubjects = remember(subjects, boardGroup) {
        subjects.filter { boardGroup == null || it.group.equals(boardGroup, ignoreCase = true) }
    }

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState,
        containerColor = MaterialTheme.colorScheme.surfaceContainerLow,
        shape = QBankTheme.shapes.bottomSheet,
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp)
                .padding(bottom = 28.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp),
        ) {
            Text("New Review Set", style = MaterialTheme.typography.titleLarge)
            OutlinedTextField(
                value = name,
                onValueChange = { name = it },
                label = { Text("Set name") },
                placeholder = { Text("e.g. Thermo Fact-Verified") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth().testTag("new_set_name_input"),
                shape = MaterialTheme.shapes.medium,
            )

            Text("BOARD GROUP", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                FilterChip(
                    selected = boardGroup == null,
                    onClick = { boardGroup = null; subjectArea = null },
                    label = { Text("All") },
                    shape = QBankTheme.shapes.pill,
                    colors = QBankDefaults.filterChipColors(),
                )
                listOf("MESL", "PIPE", "MDSP").forEach { g ->
                    FilterChip(
                        selected = boardGroup == g,
                        onClick = { boardGroup = g; subjectArea = null },
                        label = { Text(g) },
                        shape = QBankTheme.shapes.pill,
                        colors = QBankDefaults.filterChipColors(),
                    )
                }
            }

            Text("SUBJECT AREA (OPTIONAL)", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp),
            ) {
                FilterChip(
                    selected = subjectArea == null,
                    onClick = { subjectArea = null },
                    label = { Text("Any subject") },
                    shape = QBankTheme.shapes.pill,
                    colors = QBankDefaults.filterChipColors(),
                )
                availableSubjects.take(12).forEach { s ->
                    FilterChip(
                        selected = subjectArea == s.subject,
                        onClick = { subjectArea = if (subjectArea == s.subject) null else s.subject },
                        label = { Text(s.subject, maxLines = 1, overflow = TextOverflow.Ellipsis) },
                        shape = QBankTheme.shapes.pill,
                        colors = QBankDefaults.filterChipColors(),
                    )
                }
            }

            ToggleRow("Multiple choice (MCQ)", includeMcq) { includeMcq = it }
            ToggleRow("Problem solving / Open", includeOpen) { includeOpen = it }
            ToggleRow("Fact-verified answers", includeVerified) { includeVerified = it }
            ToggleRow("Source-only answers", includeSourceOnly) { includeSourceOnly = it }
            ToggleRow("Include flagged/warned keys", includeWarned) { includeWarned = it }
            ToggleRow("Bookmarked cards only", bookmarksOnly) { bookmarksOnly = it }

            Button(
                onClick = {
                    val autoName = name.ifBlank { subjectArea ?: boardGroup ?: "Custom ME Set" }
                    onSave(autoName, boardGroup, subjectArea, null, includeMcq, includeOpen, includeVerified, includeSourceOnly, includeWarned, bookmarksOnly)
                },
                modifier = Modifier.fillMaxWidth().heightIn(min = 52.dp).testTag("save_review_set_button"),
                shape = CircleShape,
            ) {
                Text("Save Review Set")
            }
        }
    }
}

@Composable
private fun ToggleRow(label: String, checked: Boolean, onCheckedChange: (Boolean) -> Unit) {
    Row(
        modifier = Modifier.fillMaxWidth().heightIn(min = 48.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text(label, style = MaterialTheme.typography.bodyMedium)
        Switch(checked = checked, onCheckedChange = onCheckedChange)
    }
}

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun StudySessionScreen(
    session: StudySessionState,
    card: QuestionCard?,
    srsState: SrsState?,
    isBookmarked: Boolean,
    userNote: String,
    settings: AppSettings,
    onBack: () -> Unit,
    onSelectChoice: (String) -> Unit,
    onRevealAnswer: () -> Unit,
    onGradeSrs: (Int) -> Unit,
    onNextQuiz: () -> Unit,
    onToggleBookmark: (String) -> Unit,
    onSaveUserNote: (String, String) -> Unit,
    onSetFlag: (String, Int) -> Unit,
    onToggleBury: (String) -> Unit,
    onToggleSuspend: (String) -> Unit,
    onSetDueDays: (String, Int) -> Unit,
    onResetSrs: (String) -> Unit,
    onOpenEditor: (QuestionCard) -> Unit,
) {
    BackHandler(onBack = onBack)
    val extras = QBankTheme.extras
    var showCardSheet by remember { mutableStateOf(false) }
    var showNoteBox by remember(card?.id) { mutableStateOf(false) }
    var noteDraft by remember(card?.id, userNote) { mutableStateOf(userNote) }

    Scaffold(
        topBar = {
            Column {
                TopAppBar(
                    title = {
                        Column {
                            Text(session.title, style = MaterialTheme.typography.titleMedium, maxLines = 1, overflow = TextOverflow.Ellipsis)
                            Text(
                                text = if (session.completed) "Session complete" else "${session.currentIndex + 1} of ${session.total}",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                            )
                        }
                    },
                    navigationIcon = {
                        IconButton(onClick = onBack, modifier = Modifier.testTag("session_back_button")) {
                            Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Close session")
                        }
                    },
                    actions = {
                        if (card != null && !session.completed) {
                            IconButton(
                                onClick = { onToggleBookmark(card.id) },
                                modifier = Modifier.testTag("session_bookmark_button"),
                            ) {
                                Icon(
                                    imageVector = if (isBookmarked) Icons.Rounded.Bookmark else Icons.Outlined.BookmarkBorder,
                                    contentDescription = if (isBookmarked) "Remove bookmark" else "Bookmark card",
                                    tint = if (isBookmarked) extras.warn else MaterialTheme.colorScheme.onSurface,
                                )
                            }
                            IconButton(
                                onClick = { showCardSheet = true },
                                modifier = Modifier.testTag("session_card_menu_button"),
                            ) {
                                Icon(Icons.Rounded.MoreVert, contentDescription = "Card actions")
                            }
                        }
                    },
                    colors = QBankDefaults.topAppBarColors(),
                )
                val progress = if (session.total > 0) {
                    (if (session.completed) 1f else (session.currentIndex.toFloat() / session.total.toFloat())).coerceIn(0f, 1f)
                } else 0f
                LinearProgressIndicator(
                    progress = { progress },
                    modifier = Modifier.fillMaxWidth().height(3.dp),
                    color = MaterialTheme.colorScheme.primary,
                    trackColor = MaterialTheme.colorScheme.surfaceContainerHigh,
                )
            }
        },
        bottomBar = {
            if (!session.completed && card != null) {
                Surface(
                    color = MaterialTheme.colorScheme.surfaceContainer,
                    shape = QBankTheme.shapes.dockTop,
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .navigationBarsPadding()
                            .padding(horizontal = 16.dp, vertical = 12.dp),
                    ) {
                        if (!session.isRevealed) {
                            Button(
                                onClick = onRevealAnswer,
                                modifier = Modifier.fillMaxWidth().heightIn(min = 52.dp).testTag("session_reveal_button"),
                                shape = CircleShape,
                            ) {
                                Text("Show Answer")
                            }
                        } else if (session.mode == "quiz") {
                            Button(
                                onClick = onNextQuiz,
                                modifier = Modifier.fillMaxWidth().heightIn(min = 52.dp).testTag("session_next_button"),
                                shape = CircleShape,
                            ) {
                                Text(if (session.currentIndex >= session.total - 1) "Finish Quiz" else "Next Question")
                            }
                        } else {
                            val base = srsState ?: SpacedRepetitionEngine.newState(card.id)
                            val previews = remember(base.cardId, base.reps, base.ivl, base.ef) {
                                SpacedRepetitionEngine.previewIntervals(base)
                            }
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                            ) {
                                SrsGradeButton("Again", previews[0], extras.badContainer, extras.bad, Modifier.weight(1f).testTag("srs_grade_again")) { onGradeSrs(0) }
                                SrsGradeButton("Hard", previews[1], extras.warnContainer, extras.warn, Modifier.weight(1f).testTag("srs_grade_hard")) { onGradeSrs(1) }
                                SrsGradeButton("Good", previews[2], extras.goodContainer, extras.good, Modifier.weight(1f).testTag("srs_grade_good")) { onGradeSrs(2) }
                                SrsGradeButton("Easy", previews[3], MaterialTheme.colorScheme.primaryContainer, MaterialTheme.colorScheme.onPrimaryContainer, Modifier.weight(1f).testTag("srs_grade_easy")) { onGradeSrs(3) }
                            }
                        }
                    }
                }
            }
        },
        containerColor = MaterialTheme.colorScheme.surface,
    ) { innerPadding ->
        if (session.completed) {
            val pct = if (session.answeredCount > 0) (session.correctCount * 100) / session.answeredCount else 100
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .padding(20.dp),
                contentAlignment = Alignment.Center,
            ) {
                HeroCardContainer {
                    Icon(
                        imageVector = Icons.Rounded.CheckCircle,
                        contentDescription = "Completed",
                        tint = extras.good,
                        modifier = Modifier.size(48.dp),
                    )
                    Spacer(Modifier.height(12.dp))
                    Text("Session Complete", style = MaterialTheme.typography.headlineMedium)
                    Spacer(Modifier.height(6.dp))
                    Text(
                        text = "${session.correctCount} / ${session.answeredCount} correct ($pct%) across ${session.total} cards.",
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                    Spacer(Modifier.height(20.dp))
                    Button(
                        onClick = onBack,
                        modifier = Modifier.fillMaxWidth().heightIn(min = 52.dp).testTag("session_done_button"),
                        shape = CircleShape,
                    ) {
                        Text("Back to QBank")
                    }
                }
            }
        } else if (card != null) {
            val order = remember(card.id, settings.shuffleOptions, settings.shuffleSeed) {
                OptionShuffler.optionOrder(card, settings.shuffleOptions, settings.shuffleSeed)
            }
            val displayLetters = "ABCDEFGH"

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(innerPadding)
                    .padding(horizontal = 16.dp, vertical = 14.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp),
            ) {
                // Metadata chips
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp),
                ) {
                    StatusPill(card.group, MaterialTheme.colorScheme.primaryContainer, MaterialTheme.colorScheme.onPrimaryContainer)
                    StatusPill(card.subjectArea, MaterialTheme.colorScheme.surfaceContainerHigh, MaterialTheme.colorScheme.onSurfaceVariant)
                    val (stBg, stFg) = when (card.status) {
                        "confirmed" -> extras.goodContainer to extras.good
                        "unchecked" -> extras.warnContainer to extras.warn
                        else -> extras.badContainer to extras.bad
                    }
                    StatusPill(card.statusLabel, stBg, stFg)
                    if (card.edited) {
                        StatusPill("Edited", extras.infoContainer, extras.info)
                    }
                    val flagIdx = (srsState?.flagColor ?: 0) - 1
                    if (flagIdx in AnkiFlagColors.indices) {
                        val (fName, fColor) = AnkiFlagColors[flagIdx]
                        Surface(color = fColor.copy(alpha = 0.2f), shape = CircleShape) {
                            Row(
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(4.dp),
                            ) {
                                Icon(Icons.Rounded.Flag, contentDescription = fName, tint = fColor, modifier = Modifier.size(13.dp))
                                Text(fName, style = MaterialTheme.typography.labelSmall, color = fColor)
                            }
                        }
                    }
                }

                // Question Stem Card
                Surface(
                    shape = MaterialTheme.shapes.large,
                    color = MaterialTheme.colorScheme.surfaceContainerLow,
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Column(
                        modifier = Modifier.padding(20.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        if (card.topic.isNotBlank()) {
                            Text(
                                text = card.topic,
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.primary,
                            )
                        }
                        Text(
                            text = card.q,
                            style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.Medium),
                            color = MaterialTheme.colorScheme.onSurface,
                        )
                    }
                }

                // MCQ Options
                if (card.isMcq) {
                    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        order.forEachIndexed { idx, srcLetter ->
                            val text = card.choices[srcLetter].orEmpty()
                            val dispLetter = displayLetters.getOrNull(idx)?.toString() ?: srcLetter
                            val isSelected = session.selectedSourceLetter == srcLetter
                            val isCorrectChoice = srcLetter in card.acceptedKeys

                            val (bg, fg, badgeBg, badgeFg) = when {
                                !session.isRevealed -> Quad(
                                    MaterialTheme.colorScheme.surfaceContainerLow,
                                    MaterialTheme.colorScheme.onSurface,
                                    MaterialTheme.colorScheme.surfaceContainerHigh,
                                    MaterialTheme.colorScheme.primary,
                                )
                                isCorrectChoice -> Quad(
                                    extras.goodContainer,
                                    extras.good,
                                    extras.good,
                                    extras.onGood,
                                )
                                isSelected && !isCorrectChoice -> Quad(
                                    extras.badContainer,
                                    extras.bad,
                                    extras.bad,
                                    extras.onBad,
                                )
                                else -> Quad(
                                    MaterialTheme.colorScheme.surfaceContainerLow.copy(alpha = 0.65f),
                                    MaterialTheme.colorScheme.onSurfaceVariant,
                                    MaterialTheme.colorScheme.surfaceContainerHigh,
                                    MaterialTheme.colorScheme.onSurfaceVariant,
                                )
                            }

                            Surface(
                                onClick = { if (!session.isRevealed) onSelectChoice(srcLetter) },
                                shape = MaterialTheme.shapes.medium,
                                color = bg,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .heightIn(min = 56.dp)
                                    .testTag("choice_$dispLetter"),
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 14.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                                ) {
                                    Box(
                                        modifier = Modifier
                                            .size(30.dp)
                                            .clip(CircleShape)
                                            .background(badgeBg),
                                        contentAlignment = Alignment.Center,
                                    ) {
                                        Text(
                                            text = dispLetter,
                                            style = MaterialTheme.typography.labelLarge,
                                            color = badgeFg,
                                        )
                                    }
                                    Text(
                                        text = text,
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = fg,
                                        modifier = Modifier.weight(1f),
                                    )
                                }
                            }
                        }
                    }
                }

                // Revealed Answer, Key Warning & Worked Solution
                AnimatedVisibility(visible = session.isRevealed) {
                    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        if (card.warningHeadline != null || card.correction.isNotBlank()) {
                            Surface(
                                shape = MaterialTheme.shapes.medium,
                                color = extras.warnContainer,
                                modifier = Modifier.fillMaxWidth(),
                            ) {
                                Row(
                                    modifier = Modifier.padding(14.dp),
                                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                                ) {
                                    Icon(Icons.Rounded.Warning, contentDescription = "Warning", tint = extras.warn)
                                    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                        Text(
                                            text = card.warningHeadline ?: "Answer Key Note",
                                            style = MaterialTheme.typography.titleSmall,
                                            color = extras.warn,
                                        )
                                        if (card.correction.isNotBlank()) {
                                            Text(card.correction, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurface)
                                        }
                                    }
                                }
                            }
                        }

                        Surface(
                            shape = MaterialTheme.shapes.large,
                            color = MaterialTheme.colorScheme.surfaceContainer,
                            modifier = Modifier.fillMaxWidth(),
                        ) {
                            Column(
                                modifier = Modifier.padding(16.dp),
                                verticalArrangement = Arrangement.spacedBy(8.dp),
                            ) {
                                val ansDisp = card.acceptedKeys.mapNotNull {
                                    OptionShuffler.displayLetter(card, it, settings.shuffleOptions, settings.shuffleSeed) ?: it
                                }.joinToString(", ")
                                Text(
                                    text = buildString {
                                        append("Answer: ")
                                        if (ansDisp.isNotBlank()) append(ansDisp)
                                        if (card.answerText.isNotBlank()) {
                                            if (ansDisp.isNotBlank()) append(" — ")
                                            append(card.answerText)
                                        }
                                    },
                                    style = MaterialTheme.typography.titleSmall,
                                    color = extras.good,
                                )
                                if (card.basis.isNotBlank()) {
                                    Text(
                                        text = card.basis,
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = MaterialTheme.colorScheme.onSurface,
                                    )
                                }
                                if (card.myNotes.isNotBlank()) {
                                    HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f))
                                    Text(
                                        text = card.myNotes,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    )
                                }
                            }
                        }

                        // Personal Note Toggle
                        OutlinedButton(
                            onClick = { showNoteBox = !showNoteBox },
                            shape = CircleShape,
                            modifier = Modifier.testTag("session_personal_note_toggle"),
                        ) {
                            Icon(Icons.Outlined.EditNote, contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(Modifier.width(6.dp))
                            Text(if (userNote.isBlank()) "Add personal note" else "Edit personal note")
                        }

                        AnimatedVisibility(visible = showNoteBox) {
                            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                OutlinedTextField(
                                    value = noteDraft,
                                    onValueChange = { noteDraft = it },
                                    label = { Text("Your study note for this card") },
                                    modifier = Modifier.fillMaxWidth(),
                                    minLines = 2,
                                    shape = MaterialTheme.shapes.medium,
                                )
                                FilledTonalButton(
                                    onClick = {
                                        onSaveUserNote(card.id, noteDraft)
                                        showNoteBox = false
                                    },
                                    shape = CircleShape,
                                ) {
                                    Text("Save note")
                                }
                            }
                        }
                    }
                }
                Spacer(Modifier.height(24.dp))
            }
        }
    }

    if (showCardSheet && card != null) {
        CardActionBottomSheet(
            card = card,
            srsState = srsState,
            onDismiss = { showCardSheet = false },
            onSetFlag = { onSetFlag(card.id, it) },
            onToggleBury = { onToggleBury(card.id) },
            onToggleSuspend = { onToggleSuspend(card.id) },
            onSetDueDays = { onSetDueDays(card.id, it) },
            onResetSrs = { onResetSrs(card.id) },
            onEditCard = { onOpenEditor(card) },
        )
    }
}

private data class Quad<A, B, C, D>(val a: A, val b: B, val c: C, val d: D)

@Composable
private fun SrsGradeButton(
    label: String,
    interval: String,
    bg: Color,
    fg: Color,
    modifier: Modifier = Modifier,
    onClick: () -> Unit,
) {
    Surface(
        onClick = onClick,
        modifier = modifier.heightIn(min = 56.dp),
        shape = QBankTheme.shapes.gradeButton,
        color = bg,
        contentColor = fg,
    ) {
        Column(
            modifier = Modifier.padding(vertical = 8.dp, horizontal = 4.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
        ) {
            Text(label, style = MaterialTheme.typography.labelLarge)
            Text(interval, style = MaterialTheme.typography.labelSmall, color = fg.copy(alpha = 0.85f))
        }
    }
}
