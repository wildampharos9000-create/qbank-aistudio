package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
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
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.automirrored.rounded.MenuBook
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material.icons.outlined.Delete
import androidx.compose.material.icons.outlined.Edit
import androidx.compose.material.icons.outlined.EditNote
import androidx.compose.material.icons.outlined.RadioButtonUnchecked
import androidx.compose.material.icons.outlined.Replay
import androidx.compose.material.icons.outlined.School
import androidx.compose.material.icons.outlined.Shuffle
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.Bookmark
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.ExpandLess
import androidx.compose.material.icons.rounded.ExpandMore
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
import androidx.compose.ui.draw.shadow
import com.example.ui.components.ChoiceRow
import com.example.ui.components.ChoiceRowState
import com.example.ui.components.QBankButton
import com.example.ui.components.QBankButtonVariant
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.domain.AppSettings
import com.example.domain.OptionShuffler
import com.example.domain.PrimerNoteMeta
import com.example.domain.QuestionCard
import com.example.domain.ReviewSetEngine
import com.example.domain.SavedReviewSet
import com.example.domain.SpacedRepetitionEngine
import com.example.domain.SrsState
import com.example.domain.Taxonomy
import com.example.ui.components.CardActionBottomSheet
import com.example.ui.components.ContinueReadingCard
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

@Composable
fun ReviewHubScreen(
    notes: List<PrimerNoteMeta>,
    packsDone: Set<String>,
    lastPackPath: String,
    notePositions: Map<String, Float>,
    contentPadding: PaddingValues,
    onOpenNote: (PrimerNoteMeta) -> Unit,
    onTogglePackDone: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    val extras = QBankTheme.extras
    val packs = remember(notes) { notes.filter { it.type == "pack" } }
    val lectures = remember(notes) { notes.filter { it.type == "lecture" } }

    val doneCount = remember(packs, packsDone) { packs.count { it.path in packsDone } }
    val continuePack = remember(packs, lastPackPath, packsDone) {
        packs.firstOrNull { it.path == lastPackPath }
            ?: packs.firstOrNull { it.path !in packsDone }
            ?: packs.firstOrNull()
    }

    val groupedPacks = remember(packs) {
        packs.groupBy { it.boardGroup.ifBlank { "Other" } }
            .toList()
            .sortedBy { (g, _) ->
                val idx = Taxonomy.BOARD_GROUPS.indexOf(g)
                if (idx >= 0) idx else Taxonomy.BOARD_GROUPS.size
            }
            .map { (group, list) ->
                group to list.groupBy { it.subject.ifBlank { "General" } }.toList()
            }
    }

    // Track collapsed/expanded subjects; start with the active pack's subject expanded (or first subject).
    val initialExpandedSubject = remember(continuePack, groupedPacks) {
        continuePack?.let { "${it.boardGroup}|${it.subject}" }
            ?: groupedPacks.firstOrNull()?.let { (g, subs) -> subs.firstOrNull()?.let { (s, _) -> "$g|$s" } }
    }
    var expandedSubjects by remember(initialExpandedSubject) {
        mutableStateOf(if (initialExpandedSubject != null) setOf(initialExpandedSubject) else emptySet())
    }

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(
            start = 16.dp,
            end = 16.dp,
            top = contentPadding.calculateTopPadding() + 8.dp,
            bottom = contentPadding.calculateBottomPadding() + 28.dp,
        ),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        if (continuePack != null) {
            item(key = "review_continue_pack") {
                val frac = if (packs.isNotEmpty()) doneCount.toFloat() / packs.size.toFloat() else 0f
                val savedPos = notePositions[continuePack.path] ?: 0f
                val posSuffix = if (savedPos > 0.01f) " · ${(savedPos * 100f).toInt()}% read" else ""
                ContinueReadingCard(
                    kicker = "Continue reading pack",
                    title = continuePack.title,
                    subtitle = "${continuePack.boardGroup} · ${continuePack.subject}$posSuffix",
                    progressFraction = frac,
                    progressLabel = "$doneCount of ${packs.size} reading packs done",
                    onClick = { onOpenNote(continuePack) },
                    testTagName = "review_continue_pack_card",
                )
            }
        }

        if (packs.isEmpty()) {
            item(key = "review_packs_empty") {
                EmptyStateBlock(
                    icon = Icons.AutoMirrored.Rounded.MenuBook,
                    title = "No reading packs loaded yet",
                    subtitle = "Reading packs will appear here in lesson order as soon as the library finishes loading.",
                )
            }
        } else {
            groupedPacks.forEach { (group, subjects) ->
                val groupTotal = subjects.sumOf { it.second.size }
                val groupDone = subjects.sumOf { (_, list) -> list.count { it.path in packsDone } }
                item(key = "review_grp_$group") {
                    SectionHeader(title = "$group · $groupDone/$groupTotal packs done")
                }
                subjects.forEach { (subject, subjectPacks) ->
                    val subjKey = "$group|$subject"
                    val isExpanded = subjKey in expandedSubjects
                    val subjDone = subjectPacks.count { it.path in packsDone }
                    item(key = "review_subj_$subjKey") {
                        Surface(
                            shape = MaterialTheme.shapes.large,
                            color = MaterialTheme.colorScheme.surfaceContainerLow,
                            modifier = Modifier.fillMaxWidth(),
                        ) {
                            Column(modifier = Modifier.fillMaxWidth()) {
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .clickable {
                                            expandedSubjects = if (isExpanded) {
                                                expandedSubjects - subjKey
                                            } else {
                                                expandedSubjects + subjKey
                                            }
                                        }
                                        .heightIn(min = 56.dp)
                                        .padding(horizontal = 16.dp, vertical = 12.dp)
                                        .testTag("review_subject_${subjKey.hashCode()}"),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                                ) {
                                    Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                                        Text(
                                            text = subject,
                                            style = MaterialTheme.typography.titleMedium,
                                            maxLines = 2,
                                            overflow = TextOverflow.Ellipsis,
                                        )
                                        Text(
                                            text = "$subjDone/${subjectPacks.size} done",
                                            style = MaterialTheme.typography.bodySmall,
                                            color = if (subjDone == subjectPacks.size && subjectPacks.isNotEmpty()) {
                                                extras.good
                                            } else {
                                                MaterialTheme.colorScheme.onSurfaceVariant
                                            },
                                        )
                                    }
                                    Icon(
                                        imageVector = if (isExpanded) Icons.Rounded.ExpandLess else Icons.Rounded.ExpandMore,
                                        contentDescription = if (isExpanded) "Collapse $subject" else "Expand $subject",
                                        tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                    )
                                }

                                AnimatedVisibility(visible = isExpanded) {
                                    Column(modifier = Modifier.fillMaxWidth()) {
                                        HorizontalDivider(
                                            modifier = Modifier.padding(horizontal = 16.dp),
                                            color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f),
                                        )
                                        subjectPacks.forEachIndexed { idx, pack ->
                                            val isDone = pack.path in packsDone
                                            val savedFrac = notePositions[pack.path] ?: 0f
                                            Row(
                                                modifier = Modifier
                                                    .fillMaxWidth()
                                                    .clickable { onOpenNote(pack) }
                                                    .heightIn(min = 54.dp)
                                                    .padding(start = 6.dp, end = 16.dp, top = 8.dp, bottom = 8.dp)
                                                    .testTag("review_pack_${pack.path.hashCode()}"),
                                                verticalAlignment = Alignment.CenterVertically,
                                                horizontalArrangement = Arrangement.spacedBy(6.dp),
                                            ) {
                                                IconButton(
                                                    onClick = { onTogglePackDone(pack.path) },
                                                    modifier = Modifier.testTag("review_pack_done_${pack.path.hashCode()}"),
                                                ) {
                                                    Icon(
                                                        imageVector = if (isDone) Icons.Rounded.CheckCircle else Icons.Outlined.RadioButtonUnchecked,
                                                        contentDescription = if (isDone) "Mark ${pack.title} not done" else "Mark ${pack.title} done",
                                                        tint = if (isDone) extras.good else MaterialTheme.colorScheme.onSurfaceVariant,
                                                    )
                                                }
                                                Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                                                    Text(
                                                        text = pack.title,
                                                        style = MaterialTheme.typography.titleSmall,
                                                        color = if (isDone) MaterialTheme.colorScheme.onSurfaceVariant else MaterialTheme.colorScheme.onSurface,
                                                        maxLines = 2,
                                                        overflow = TextOverflow.Ellipsis,
                                                    )
                                                    if (savedFrac > 0.01f && !isDone) {
                                                        Text(
                                                            text = "${(savedFrac * 100f).toInt()}% read",
                                                            style = MaterialTheme.typography.labelSmall,
                                                            color = MaterialTheme.colorScheme.primary,
                                                        )
                                                    }
                                                }
                                                Icon(
                                                    imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                                                    contentDescription = "Open ${pack.title}",
                                                    tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                                    modifier = Modifier.size(18.dp),
                                                )
                                            }
                                            if (idx < subjectPacks.lastIndex) {
                                                HorizontalDivider(
                                                    modifier = Modifier.padding(horizontal = 16.dp),
                                                    color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.4f),
                                                )
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }

        // Class lectures section (for semester lessons)
        item(key = "review_lectures_header") {
            SectionHeader(title = "Class lectures")
        }
        if (lectures.isEmpty()) {
            item(key = "review_lectures_empty") {
                EmptyStateBlock(
                    icon = Icons.Outlined.School,
                    title = "Class lectures",
                    subtitle = "Lectures and lessons for the new semester will show up here when classes start.",
                    modifier = Modifier.testTag("review_lectures_empty"),
                )
            }
        } else {
            item(key = "review_lectures_list") {
                Surface(
                    shape = MaterialTheme.shapes.large,
                    color = MaterialTheme.colorScheme.surfaceContainerLow,
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Column(modifier = Modifier.fillMaxWidth()) {
                        lectures.forEachIndexed { idx, lec ->
                            val isDone = lec.path in packsDone
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable { onOpenNote(lec) }
                                    .heightIn(min = 54.dp)
                                    .padding(start = 6.dp, end = 16.dp, top = 8.dp, bottom = 8.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(6.dp),
                            ) {
                                IconButton(onClick = { onTogglePackDone(lec.path) }) {
                                    Icon(
                                        imageVector = if (isDone) Icons.Rounded.CheckCircle else Icons.Outlined.RadioButtonUnchecked,
                                        contentDescription = if (isDone) "Mark lecture not done" else "Mark lecture done",
                                        tint = if (isDone) extras.good else MaterialTheme.colorScheme.onSurfaceVariant,
                                    )
                                }
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(lec.title, style = MaterialTheme.typography.titleSmall, maxLines = 2, overflow = TextOverflow.Ellipsis)
                                    if (lec.subject.isNotBlank()) {
                                        Text(lec.subject, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                    }
                                }
                                Icon(
                                    imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                                    contentDescription = "Open lecture",
                                    tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                    modifier = Modifier.size(18.dp),
                                )
                            }
                            if (idx < lectures.lastIndex) {
                                HorizontalDivider(
                                    modifier = Modifier.padding(horizontal = 16.dp),
                                    color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.4f),
                                )
                            }
                        }
                    }
                }
            }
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
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .navigationBarsPadding()
                        .padding(horizontal = 12.dp, vertical = 10.dp),
                    contentAlignment = Alignment.Center,
                ) {
                    val barShape = RoundedCornerShape(28.dp)
                    Surface(
                        color = extras.frostedBar,
                        shape = barShape,
                        border = BorderStroke(1.dp, extras.glassBorder),
                        modifier = Modifier
                            .widthIn(max = 480.dp)
                            .fillMaxWidth()
                            .shadow(
                                elevation = 14.dp,
                                shape = barShape,
                                ambientColor = Color.Black.copy(alpha = 0.22f),
                                spotColor = Color.Black.copy(alpha = 0.28f),
                            ),
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 12.dp, vertical = 10.dp),
                        ) {
                            if (!session.isRevealed) {
                                QBankButton(
                                    text = "Show Answer",
                                    onClick = onRevealAnswer,
                                    variant = QBankButtonVariant.Primary,
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .testTag("session_reveal_button"),
                                )
                            } else if (session.mode == "quiz") {
                                QBankButton(
                                    text = if (session.currentIndex >= session.total - 1) "Finish Quiz" else "Next Question",
                                    onClick = onNextQuiz,
                                    variant = QBankButtonVariant.Primary,
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .testTag("session_next_button"),
                                )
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
                        QBankButton(
                            text = "Go over the $missedCount I missed",
                            leadingIcon = Icons.Outlined.Replay,
                            onClick = onRetryMissed,
                            variant = QBankButtonVariant.Primary,
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("session_retry_missed_button"),
                        )
                        Spacer(Modifier.height(10.dp))
                        QBankButton(
                            text = "Back to QBank",
                            onClick = onBack,
                            variant = QBankButtonVariant.Secondary,
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("session_done_button"),
                        )
                    } else {
                        QBankButton(
                            text = "Back to QBank",
                            onClick = onBack,
                            variant = QBankButtonVariant.Primary,
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("session_done_button"),
                        )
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

                // MCQ Options (Phase 7d ChoiceRow)
                if (card.isMcq) {
                    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        order.forEachIndexed { idx, srcLetter ->
                            val text = card.choices[srcLetter].orEmpty()
                            val dispLetter = displayLetters.getOrNull(idx)?.toString() ?: srcLetter
                            val isSelected = session.selectedSourceLetter == srcLetter
                            val isCorrectChoice = srcLetter in card.acceptedKeys

                            val choiceState = when {
                                !session.isRevealed -> ChoiceRowState.Neutral
                                isCorrectChoice -> ChoiceRowState.Correct
                                isSelected && !isCorrectChoice -> ChoiceRowState.Wrong
                                else -> ChoiceRowState.Dimmed
                            }
                            val textColor = when (choiceState) {
                                ChoiceRowState.Correct -> extras.good
                                ChoiceRowState.Wrong -> extras.bad
                                ChoiceRowState.Dimmed -> MaterialTheme.colorScheme.onSurfaceVariant
                                else -> MaterialTheme.colorScheme.onSurface
                            }

                            ChoiceRow(
                                letter = dispLetter,
                                state = choiceState,
                                onClick = { if (!session.isRevealed) onSelectChoice(srcLetter) },
                                enabled = !session.isRevealed,
                                animateFeedback = session.isRevealed && (isCorrectChoice || isSelected),
                                modifier = Modifier.testTag("choice_$dispLetter"),
                            ) {
                                Text(
                                    text = text,
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = textColor,
                                )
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
