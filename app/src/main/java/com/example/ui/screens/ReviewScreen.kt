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
import androidx.compose.material.icons.outlined.Edit
import androidx.compose.material.icons.outlined.EditNote
import androidx.compose.material.icons.outlined.Replay
import androidx.compose.material.icons.outlined.Shuffle
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.Bookmark
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Flag
import androidx.compose.material.icons.rounded.MoreVert
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Style
import androidx.compose.material.icons.rounded.Warning
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilledTonalButton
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
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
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
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.domain.AppSettings
import com.example.domain.OptionShuffler
import com.example.domain.QuestionCard
import com.example.domain.ReviewSetEngine
import com.example.domain.SavedReviewSet
import com.example.domain.SpacedRepetitionEngine
import com.example.domain.SrsState
import com.example.ui.components.CardActionBottomSheet
import com.example.ui.components.EmptyStateBlock
import com.example.ui.components.HeroCardContainer
import com.example.ui.components.LookupAnswerButton
import com.example.ui.components.PrintedHintBanner
import com.example.ui.components.SectionHeader
import com.example.ui.components.StatusPill
import com.example.ui.components.VerificationNoteBody
import com.example.ui.components.VerificationNoteToggle
import com.example.ui.components.printedHintText
import com.example.ui.theme.AnkiFlagColors
import com.example.ui.theme.QBankDefaults
import com.example.ui.theme.QBankTheme
import com.example.viewmodel.StudySessionState
import com.example.viewmodel.TodayMetrics
import java.text.NumberFormat

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun ReviewHubScreen(
    metrics: TodayMetrics,
    savedSets: List<SavedReviewSet>,
    matchingCountForSet: (SavedReviewSet) -> Int,
    contentPadding: PaddingValues,
    onStartDueReview: () -> Unit,
    onStartQuickQuiz: (Int, String?, String) -> Unit,
    onStartBookmarks: () -> Unit,
    onStartMistakes: () -> Unit,
    onBrowseTopics: () -> Unit,
    onOpenSetEditor: (String?) -> Unit,
    onContinueOrStartSet: (SavedReviewSet) -> Unit,
    onRestartSet: (SavedReviewSet) -> Unit,
    onRedealRestSet: (SavedReviewSet) -> Unit,
    onDeleteSavedSet: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    val nf = remember { NumberFormat.getIntegerInstance() }
    var menuSet by remember { mutableStateOf<SavedReviewSet?>(null) }
    var deleteConfirmSet by remember { mutableStateOf<SavedReviewSet?>(null) }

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
                onAction = { onOpenSetEditor(null) },
            )
        }

        if (savedSets.isEmpty()) {
            item(key = "empty_sets") {
                EmptyStateBlock(
                    icon = Icons.Rounded.Style,
                    title = "No custom review sets yet",
                    subtitle = "Pick topics from the outline, filter by verification or bookmarks, or save any filtered list from the Cards tab.",
                ) {
                    FilledTonalButton(
                        onClick = { onOpenSetEditor(null) },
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
                val matchCount = matchingCountForSet(set)
                val extras = QBankTheme.extras
                Surface(
                    onClick = { onContinueOrStartSet(set) },
                    shape = MaterialTheme.shapes.large,
                    color = MaterialTheme.colorScheme.surfaceContainerLow,
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp),
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.Top,
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                        ) {
                            Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                Text(set.name, style = MaterialTheme.typography.titleMedium)
                                Text(
                                    text = "${nf.format(matchCount)} cards · ${ReviewSetEngine.describeSet(set)}",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    maxLines = 2,
                                    overflow = TextOverflow.Ellipsis,
                                )
                            }
                            IconButton(
                                onClick = { menuSet = set },
                                modifier = Modifier.testTag("set_menu_${set.id}"),
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.MoreVert,
                                    contentDescription = "Options for ${set.name}",
                                    tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                )
                            }
                        }

                        if (set.hasActiveRun) {
                            val totalInRun = set.runQueue.size.coerceAtLeast(1)
                            val done = set.runDoneCount
                            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                ) {
                                    Text(
                                        text = "$done/$totalInRun done",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MaterialTheme.colorScheme.primary,
                                    )
                                    if (set.runResults.isNotEmpty()) {
                                        Text(
                                            text = "${set.runRightCount} right",
                                            style = MaterialTheme.typography.labelSmall,
                                            color = extras.good,
                                        )
                                    }
                                }
                                LinearProgressIndicator(
                                    progress = { (done.toFloat() / totalInRun.toFloat()).coerceIn(0f, 1f) },
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(4.dp)
                                        .clip(CircleShape),
                                    color = MaterialTheme.colorScheme.primary,
                                    trackColor = MaterialTheme.colorScheme.surfaceContainerHighest,
                                )
                            }
                        }

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            Button(
                                onClick = { onContinueOrStartSet(set) },
                                enabled = matchCount > 0 || set.hasActiveRun,
                                shape = CircleShape,
                                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
                                modifier = Modifier
                                    .heightIn(min = 44.dp)
                                    .testTag("set_primary_${set.id}"),
                            ) {
                                Icon(Icons.Rounded.PlayArrow, contentDescription = null, modifier = Modifier.size(18.dp))
                                Spacer(Modifier.width(4.dp))
                                Text(if (set.hasActiveRun) "Continue" else "Start")
                            }
                            if (set.hasActiveRun) {
                                OutlinedButton(
                                    onClick = { onRestartSet(set) },
                                    shape = CircleShape,
                                    contentPadding = PaddingValues(horizontal = 14.dp, vertical = 8.dp),
                                    modifier = Modifier.heightIn(min = 44.dp),
                                ) {
                                    Text("Restart")
                                }
                            }
                            Spacer(Modifier.weight(1f))
                            TextButton(
                                onClick = { onOpenSetEditor(set.id) },
                                modifier = Modifier.testTag("set_edit_${set.id}"),
                            ) {
                                Text("Edit")
                            }
                        }
                    }
                }
            }
        }
    }

    menuSet?.let { activeSet ->
        SetOptionsSheet(
            set = activeSet,
            onDismiss = { menuSet = null },
            onContinue = {
                menuSet = null
                onContinueOrStartSet(activeSet)
            },
            onEdit = {
                menuSet = null
                onOpenSetEditor(activeSet.id)
            },
            onRedealRest = {
                menuSet = null
                onRedealRestSet(activeSet)
            },
            onRestart = {
                menuSet = null
                onRestartSet(activeSet)
            },
            onDelete = {
                menuSet = null
                deleteConfirmSet = activeSet
            },
        )
    }

    deleteConfirmSet?.let { target ->
        AlertDialog(
            onDismissRequest = { deleteConfirmSet = null },
            title = { Text("Delete \"${target.name}\"?") },
            text = { Text("Your card study history stays safe — only this saved review set will be removed.") },
            confirmButton = {
                TextButton(
                    onClick = {
                        onDeleteSavedSet(target.id)
                        deleteConfirmSet = null
                    },
                ) { Text("Delete", color = QBankTheme.extras.bad) }
            },
            dismissButton = {
                TextButton(onClick = { deleteConfirmSet = null }) { Text("Cancel") }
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

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun SetOptionsSheet(
    set: SavedReviewSet,
    onDismiss: () -> Unit,
    onContinue: () -> Unit,
    onEdit: () -> Unit,
    onRedealRest: () -> Unit,
    onRestart: () -> Unit,
    onDelete: () -> Unit,
) {
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState,
        containerColor = MaterialTheme.colorScheme.surfaceContainerLow,
        shape = QBankTheme.shapes.bottomSheet,
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp)
                .padding(bottom = 28.dp),
            verticalArrangement = Arrangement.spacedBy(4.dp),
        ) {
            Text(set.name, style = MaterialTheme.typography.titleLarge, maxLines = 2, overflow = TextOverflow.Ellipsis)
            Text(
                text = ReviewSetEngine.describeSet(set),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
            Spacer(Modifier.height(8.dp))

            if (set.hasActiveRun) {
                SetSheetActionRow(
                    icon = Icons.Rounded.PlayArrow,
                    title = "Continue (${set.runDoneCount}/${set.runQueue.size} done)",
                    subtitle = "Pick up at card ${set.runDoneCount + 1}",
                    onClick = onContinue,
                )
            }
            SetSheetActionRow(
                icon = Icons.Outlined.Edit,
                title = "Edit set",
                subtitle = if (set.hasActiveRun) "Change topics or filters — keeps your run progress" else "Pick topics, card types, quality, and limits",
                onClick = onEdit,
            )
            if (set.hasActiveRun && set.runDoneCount > 0) {
                SetSheetActionRow(
                    icon = Icons.Outlined.Shuffle,
                    title = "Redeal the rest",
                    subtitle = "Keep your ${set.runDoneCount} answered cards and reshuffle the rest",
                    onClick = onRedealRest,
                )
            }
            SetSheetActionRow(
                icon = Icons.Outlined.Replay,
                title = if (set.hasActiveRun) "Restart from scratch" else "Start fresh run",
                subtitle = "Deal a new queue from matching cards",
                onClick = onRestart,
            )
            HorizontalDivider(modifier = Modifier.padding(vertical = 6.dp), color = MaterialTheme.colorScheme.outlineVariant)
            SetSheetActionRow(
                icon = Icons.Outlined.Delete,
                title = "Delete review set",
                subtitle = "Removes this saved set (keeps card progress)",
                tint = QBankTheme.extras.bad,
                onClick = onDelete,
            )
        }
    }
}

@Composable
private fun SetSheetActionRow(
    icon: ImageVector,
    title: String,
    subtitle: String,
    tint: Color = MaterialTheme.colorScheme.primary,
    onClick: () -> Unit,
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(MaterialTheme.shapes.small)
            .clickable(onClick = onClick)
            .heightIn(min = 54.dp)
            .padding(horizontal = 8.dp, vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(14.dp),
    ) {
        Icon(imageVector = icon, contentDescription = title, tint = tint, modifier = Modifier.size(22.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(title, style = MaterialTheme.typography.titleSmall, color = if (tint == QBankTheme.extras.bad) tint else MaterialTheme.colorScheme.onSurface)
            Text(subtitle, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant, maxLines = 2, overflow = TextOverflow.Ellipsis)
        }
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
    onRetryMissed: () -> Unit,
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
    var showVerificationNote by remember(card?.id) { mutableStateOf(false) }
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
            val missedCount = session.missedCardIds.size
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
                    if (missedCount > 0) {
                        Button(
                            onClick = onRetryMissed,
                            modifier = Modifier
                                .fillMaxWidth()
                                .heightIn(min = 52.dp)
                                .testTag("session_retry_missed_button"),
                            shape = CircleShape,
                        ) {
                            Icon(Icons.Outlined.Replay, contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(Modifier.width(6.dp))
                            Text("Go over the $missedCount I missed")
                        }
                        Spacer(Modifier.height(10.dp))
                        FilledTonalButton(
                            onClick = onBack,
                            modifier = Modifier
                                .fillMaxWidth()
                                .heightIn(min = 50.dp)
                                .testTag("session_done_button"),
                            shape = CircleShape,
                        ) {
                            Text("Back to QBank")
                        }
                    } else {
                        Button(
                            onClick = onBack,
                            modifier = Modifier
                                .fillMaxWidth()
                                .heightIn(min = 52.dp)
                                .testTag("session_done_button"),
                            shape = CircleShape,
                        ) {
                            Text("Back to QBank")
                        }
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
                                val hint = remember(card, settings.shuffleOptions, settings.shuffleSeed) {
                                    printedHintText(card, settings.shuffleOptions, settings.shuffleSeed)
                                }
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
                                if (hint != null) {
                                    PrintedHintBanner(
                                        hint = hint,
                                        modifier = Modifier.testTag("session_printed_hint"),
                                    )
                                }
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

                        // Session tools: personal note, compact Look up, folded Verification note
                        FlowRow(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalArrangement = Arrangement.spacedBy(4.dp),
                        ) {
                            OutlinedButton(
                                onClick = { showNoteBox = !showNoteBox },
                                shape = CircleShape,
                                modifier = Modifier
                                    .heightIn(min = 48.dp)
                                    .testTag("session_personal_note_toggle"),
                            ) {
                                Icon(Icons.Outlined.EditNote, contentDescription = null, modifier = Modifier.size(18.dp))
                                Spacer(Modifier.width(6.dp))
                                Text(if (userNote.isBlank()) "Add personal note" else "Edit personal note")
                            }
                            LookupAnswerButton(
                                card = card,
                                compact = true,
                                modifier = Modifier.testTag("session_lookup_button"),
                            )
                            if (card.flag.isNotBlank()) {
                                VerificationNoteToggle(
                                    expanded = showVerificationNote,
                                    onToggle = { showVerificationNote = !showVerificationNote },
                                    modifier = Modifier.testTag("session_verification_note_toggle"),
                                )
                            }
                        }

                        if (card.flag.isNotBlank()) {
                            VerificationNoteBody(
                                flag = card.flag,
                                expanded = showVerificationNote,
                                modifier = Modifier.testTag("session_verification_note_body"),
                            )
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
