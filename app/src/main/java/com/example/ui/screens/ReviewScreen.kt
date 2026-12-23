package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.spring
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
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
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.automirrored.rounded.MenuBook
import androidx.compose.material.icons.automirrored.rounded.Undo
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material.icons.outlined.Close
import androidx.compose.material.icons.outlined.Delete
import androidx.compose.material.icons.outlined.Edit
import androidx.compose.material.icons.outlined.EditNote
import androidx.compose.material.icons.outlined.RadioButtonUnchecked
import androidx.compose.material.icons.outlined.Replay
import androidx.compose.material.icons.outlined.School
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material.icons.outlined.Shuffle
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.Bookmark
import androidx.compose.material.icons.rounded.Calculate
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.ExpandLess
import androidx.compose.material.icons.rounded.ExpandMore
import androidx.compose.material.icons.rounded.Flag
import androidx.compose.material.icons.rounded.Functions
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
import androidx.compose.material3.minimumInteractiveComponentSize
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.domain.AppSettings
import com.example.domain.DrillPack
import com.example.domain.FiledUnder
import com.example.domain.OptionShuffler
import com.example.domain.PrimerNoteMeta
import com.example.domain.QuestionCard
import com.example.domain.ReviewSetEngine
import com.example.domain.SavedReviewSet
import com.example.domain.SpacedRepetitionEngine
import com.example.domain.SrsState
import com.example.domain.Taxonomy
import com.example.domain.TopicNode
import com.example.ui.components.CardTagRow
import com.example.ui.components.ChoiceRow
import com.example.ui.components.ChoiceRowState
import com.example.ui.components.GoogleLookupFab
import com.example.ui.components.PrintedOptionsSection
import com.example.ui.components.QBankButton
import com.example.ui.components.QBankButtonVariant
import com.example.ui.components.formatRevealedAnswerLine
import com.example.ui.components.CardActionBottomSheet
import com.example.ui.components.CompactContinueReadingBar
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
    findCompanionDrill: (PrimerNoteMeta) -> DrillPack? = { null },
    onStartDrill: (DrillPack) -> Unit = {},
    studyMode: com.example.domain.StudyMode = com.example.domain.StudyMode.PIPE,
    topicOutline: Taxonomy.Outline = Taxonomy.Outline(),
    onOpenSubjectFormulaSheet: (String) -> Unit = {},
    listState: LazyListState = rememberLazyListState(),
    modifier: Modifier = Modifier,
) {
    val extras = QBankTheme.extras
    val reviewers = remember(notes) {
        notes.filter { it.type == "reviewer" || it.type == "formula-sheet" }
    }
    val lectures = remember(notes) {
        notes.filter { it.type == "lecture" }
    }
    val reviewItems = remember(reviewers, lectures) { reviewers + lectures }
    val continueItem = remember(reviewItems, lastPackPath, notePositions, packsDone) {
        reviewItems.firstOrNull { it.path == lastPackPath && it.path !in packsDone }
            ?: reviewItems.firstOrNull { (notePositions[it.path] ?: 0f) > 0.01f && it.path !in packsDone }
    }

    var searchQuery by androidx.compose.runtime.saveable.rememberSaveable(studyMode.code) { mutableStateOf("") }
    var activeFilter by androidx.compose.runtime.saveable.rememberSaveable(studyMode.code) {
        mutableStateOf(com.example.domain.ReviewGrouping.ReviewFilter.ALL)
    }

    val companionDrills = remember(reviewers, findCompanionDrill) {
        reviewers.associate { it.path to findCompanionDrill(it) }
    }
    val subjectGroups = remember(reviewers, topicOutline, studyMode, packsDone, searchQuery, activeFilter, companionDrills) {
        com.example.domain.ReviewGrouping.groupReviewers(
            reviewers = reviewers,
            outline = topicOutline,
            mode = studyMode,
            packsDone = packsDone,
            query = searchQuery,
            filter = activeFilter,
            hasCompanionDrill = { companionDrills[it.path] != null },
        )
    }

    val defaultExpanded = remember(subjectGroups, continueItem, packsDone) {
        val contSubj = continueItem?.let {
            com.example.domain.SubjectAliases.canonicalSubject(it.subject, topicOutline)
        }?.takeIf { s -> subjectGroups.any { it.subject == s } }
        val firstUnread = subjectGroups.firstOrNull { g -> g.doneCount(packsDone) < g.totalCount }?.subject
        val pick = contSubj ?: firstUnread ?: subjectGroups.firstOrNull()?.subject
        if (pick != null) setOf(pick) else emptySet()
    }
    var expandedSubjects by androidx.compose.runtime.saveable.rememberSaveable(studyMode.code) {
        mutableStateOf(defaultExpanded)
    }

    LazyColumn(
        state = listState,
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(
            start = 16.dp,
            end = 16.dp,
            top = contentPadding.calculateTopPadding() + 8.dp,
            bottom = contentPadding.calculateBottomPadding() + 28.dp,
        ),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        if (continueItem != null) {
            item(key = "review_continue_bar") {
                CompactContinueReadingBar(
                    subject = continueItem.subject.ifBlank {
                        if (continueItem.type == "lecture") "Class lecture" else "Exam reviewer"
                    },
                    topic = continueItem.title,
                    progressFraction = notePositions[continueItem.path] ?: 0f,
                    onClick = { onOpenNote(continueItem) },
                    testTagName = "review_continue_pack_card",
                )
            }
        }

        if (reviewers.isEmpty() && lectures.isEmpty()) {
            item(key = "review_empty_all") {
                EmptyStateBlock(
                    icon = Icons.Outlined.School,
                    title = "No reviewers yet",
                    subtitle = "Reading packs are in Library.",
                    modifier = Modifier.testTag("review_lectures_empty"),
                )
            }
        } else {
            if (reviewers.isNotEmpty()) {
                val revDone = reviewers.count { it.path in packsDone }
                item(key = "review_reviewers_header") {
                    SectionHeader(title = "Exam reviewers · $revDone/${reviewers.size}")
                }
                item(key = "review_search_and_filters") {
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        OutlinedTextField(
                            value = searchQuery,
                            onValueChange = { searchQuery = it },
                            placeholder = { Text("Search reviewers or subjects...") },
                            leadingIcon = {
                                Icon(
                                    imageVector = androidx.compose.material.icons.Icons.Outlined.Search,
                                    contentDescription = null,
                                )
                            },
                            trailingIcon = if (searchQuery.isNotEmpty()) {
                                {
                                    IconButton(onClick = { searchQuery = "" }) {
                                        Icon(
                                            imageVector = androidx.compose.material.icons.Icons.Outlined.Close,
                                            contentDescription = "Clear search",
                                        )
                                    }
                                }
                            } else {
                                null
                            },
                            singleLine = true,
                            shape = RoundedCornerShape(16.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("review_search_input"),
                        )
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            com.example.domain.ReviewGrouping.ReviewFilter.entries.forEach { f ->
                                androidx.compose.material3.FilterChip(
                                    selected = activeFilter == f,
                                    onClick = { activeFilter = f },
                                    label = { Text(f.label) },
                                    modifier = Modifier.testTag("review_filter_${f.name.lowercase()}"),
                                )
                            }
                        }
                    }
                }
                if (subjectGroups.isEmpty()) {
                    item(key = "review_no_matches") {
                        EmptyStateBlock(
                            icon = Icons.Outlined.School,
                            title = "No matching reviewers",
                            subtitle = "Clear search or change filter.",
                        )
                    }
                } else {
                    items(
                        items = subjectGroups,
                        key = { "review_subj_${it.subject}" },
                        contentType = { "review_subject_group" },
                    ) { group ->
                        val isExpanded = searchQuery.isNotBlank() || group.subject in expandedSubjects
                        val doneCount = group.doneCount(packsDone)
                        val progressFrac = if (group.totalCount > 0) doneCount.toFloat() / group.totalCount else 0f
                        val subjectSlug = remember(group.subject) {
                            group.subject.lowercase().replace(Regex("[^a-z0-9]+"), "_").trim('_')
                        }
                        Surface(
                            shape = MaterialTheme.shapes.large,
                            color = MaterialTheme.colorScheme.surfaceContainerLow,
                            border = BorderStroke(1.dp, extras.glassBorder),
                            modifier = Modifier.fillMaxWidth(),
                        ) {
                            Column(modifier = Modifier.fillMaxWidth()) {
                                Column(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .clickable {
                                            expandedSubjects = if (group.subject in expandedSubjects) {
                                                expandedSubjects - group.subject
                                            } else {
                                                expandedSubjects + group.subject
                                            }
                                        }
                                        .heightIn(min = 60.dp)
                                        .padding(horizontal = 16.dp, vertical = 12.dp)
                                        .testTag("review_subject_$subjectSlug"),
                                    verticalArrangement = Arrangement.spacedBy(8.dp),
                                ) {
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                                    ) {
                                        Column(
                                            modifier = Modifier.weight(1f),
                                            verticalArrangement = Arrangement.spacedBy(4.dp),
                                        ) {
                                            Text(
                                                text = group.subject,
                                                style = MaterialTheme.typography.titleMedium,
                                                color = MaterialTheme.colorScheme.onSurface,
                                                maxLines = 2,
                                                overflow = TextOverflow.Ellipsis,
                                            )
                                            Row(
                                                verticalAlignment = Alignment.CenterVertically,
                                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                            ) {
                                                Text(
                                                    text = if (doneCount > 0) "$doneCount / ${group.totalCount} done" else "${group.totalCount} ${if (group.totalCount == 1) "reviewer" else "reviewers"}",
                                                    style = MaterialTheme.typography.labelSmall,
                                                    color = if (doneCount == group.totalCount && group.totalCount > 0) {
                                                        extras.good
                                                    } else {
                                                        MaterialTheme.colorScheme.onSurfaceVariant
                                                    },
                                                )
                                                if (doneCount > 0 && group.totalCount > 0) {
                                                    LinearProgressIndicator(
                                                        progress = { progressFrac.coerceIn(0f, 1f) },
                                                        modifier = Modifier
                                                            .width(64.dp)
                                                            .height(4.dp)
                                                            .clip(CircleShape),
                                                        color = if (doneCount == group.totalCount) extras.good else MaterialTheme.colorScheme.primary,
                                                        trackColor = MaterialTheme.colorScheme.surfaceContainerHighest,
                                                    )
                                                }
                                            }
                                        }
                                        Surface(
                                            onClick = { onOpenSubjectFormulaSheet(group.subject) },
                                            shape = CircleShape,
                                            color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.72f),
                                            contentColor = MaterialTheme.colorScheme.onPrimaryContainer,
                                            border = BorderStroke(
                                                1.dp,
                                                MaterialTheme.colorScheme.primary.copy(alpha = 0.22f),
                                            ),
                                            modifier = Modifier
                                                .minimumInteractiveComponentSize()
                                                .testTag("review_subject_formulas_$subjectSlug"),
                                        ) {
                                            Row(
                                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                                                verticalAlignment = Alignment.CenterVertically,
                                                horizontalArrangement = Arrangement.spacedBy(4.dp),
                                            ) {
                                                Icon(
                                                    imageVector = androidx.compose.material.icons.Icons.Rounded.Functions,
                                                    contentDescription = "Open ${group.subject} formulas",
                                                    modifier = Modifier.size(14.dp),
                                                )
                                                Text(
                                                    text = "Formulas",
                                                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.SemiBold),
                                                    maxLines = 1,
                                                )
                                            }
                                        }
                                        Icon(
                                            imageVector = if (isExpanded) Icons.Rounded.ExpandLess else Icons.Rounded.ExpandMore,
                                            contentDescription = if (isExpanded) "Collapse ${group.subject}" else "Expand ${group.subject}",
                                            tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                        )
                                    }
                                }
                                AnimatedVisibility(visible = isExpanded) {
                                    Column(modifier = Modifier.fillMaxWidth()) {
                                        HorizontalDivider(
                                            modifier = Modifier.padding(horizontal = 16.dp),
                                            color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.45f),
                                        )
                                        group.reviewers.forEachIndexed { idx, rev ->
                                            val isDone = rev.path in packsDone
                                            val savedFrac = notePositions[rev.path] ?: 0f
                                            val companionDrill = companionDrills[rev.path]
                                            Row(
                                                modifier = Modifier
                                                    .fillMaxWidth()
                                                    .clickable { onOpenNote(rev) }
                                                    .heightIn(min = 56.dp)
                                                    .padding(start = 6.dp, end = 16.dp, top = 8.dp, bottom = 8.dp)
                                                    .testTag("review_reviewer_${rev.path.hashCode()}"),
                                                verticalAlignment = Alignment.CenterVertically,
                                                horizontalArrangement = Arrangement.spacedBy(6.dp),
                                            ) {
                                                IconButton(onClick = { onTogglePackDone(rev.path) }) {
                                                    Icon(
                                                        imageVector = if (isDone) Icons.Rounded.CheckCircle else Icons.Outlined.RadioButtonUnchecked,
                                                        contentDescription = if (isDone) "Mark reviewer not done" else "Mark reviewer done",
                                                        tint = if (isDone) extras.good else MaterialTheme.colorScheme.onSurfaceVariant,
                                                    )
                                                }
                                                Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                                                    Text(
                                                        text = rev.title,
                                                        style = MaterialTheme.typography.titleSmall,
                                                        color = if (isDone) MaterialTheme.colorScheme.onSurfaceVariant else MaterialTheme.colorScheme.onSurface,
                                                        maxLines = 2,
                                                        overflow = TextOverflow.Ellipsis,
                                                    )
                                                    if (savedFrac > 0.01f && !isDone) {
                                                        Text(
                                                            text = "${(savedFrac * 100f).toInt()}% read",
                                                            style = MaterialTheme.typography.bodySmall,
                                                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                                                            maxLines = 1,
                                                        )
                                                    }
                                                }
                                                if (companionDrill != null) {
                                                    Surface(
                                                        onClick = { onStartDrill(companionDrill) },
                                                        shape = CircleShape,
                                                        color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.8f),
                                                        contentColor = MaterialTheme.colorScheme.onSecondaryContainer,
                                                        border = BorderStroke(
                                                            1.dp,
                                                            MaterialTheme.colorScheme.secondary.copy(alpha = 0.24f),
                                                        ),
                                                        modifier = Modifier
                                                            .minimumInteractiveComponentSize()
                                                            .testTag("review_reviewer_drill_${rev.path.hashCode()}"),
                                                    ) {
                                                        Row(
                                                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                                                            verticalAlignment = Alignment.CenterVertically,
                                                            horizontalArrangement = Arrangement.spacedBy(4.dp),
                                                        ) {
                                                            Icon(
                                                                imageVector = Icons.Rounded.Calculate,
                                                                contentDescription = "Start ${companionDrill.title} drill",
                                                                modifier = Modifier.size(14.dp),
                                                            )
                                                            Text(
                                                                text = "Drill",
                                                                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.SemiBold),
                                                                maxLines = 1,
                                                            )
                                                        }
                                                    }
                                                }
                                                Icon(
                                                    imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                                                    contentDescription = "Open reviewer",
                                                    tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                                    modifier = Modifier.size(18.dp),
                                                )
                                            }
                                            if (idx < group.reviewers.lastIndex) {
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

            if (lectures.isNotEmpty()) {
                val lecDone = lectures.count { it.path in packsDone }
                item(key = "review_lectures_header") {
                    SectionHeader(title = "Class lectures · $lecDone/${lectures.size}")
                }
                item(key = "review_lectures_list") {
                    Surface(
                        shape = MaterialTheme.shapes.large,
                        color = MaterialTheme.colorScheme.surfaceContainerLow,
                        border = BorderStroke(1.dp, extras.glassBorder),
                        modifier = Modifier.fillMaxWidth(),
                    ) {
                        Column(modifier = Modifier.fillMaxWidth()) {
                            lectures.forEachIndexed { idx, lec ->
                                val isDone = lec.path in packsDone
                                val savedFrac = notePositions[lec.path] ?: 0f
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .clickable { onOpenNote(lec) }
                                        .heightIn(min = 56.dp)
                                        .padding(start = 6.dp, end = 16.dp, top = 8.dp, bottom = 8.dp)
                                        .testTag("review_lecture_${lec.path.hashCode()}"),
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
                                    Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                                        Text(
                                            text = lec.title,
                                            style = MaterialTheme.typography.titleSmall,
                                            color = if (isDone) MaterialTheme.colorScheme.onSurfaceVariant else MaterialTheme.colorScheme.onSurface,
                                            maxLines = 2,
                                            overflow = TextOverflow.Ellipsis,
                                        )
                                        val subLine = buildString {
                                            if (lec.subject.isNotBlank()) append(lec.subject)
                                            if (savedFrac > 0.01f && !isDone) {
                                                if (isNotEmpty()) append(" · ")
                                                append("${(savedFrac * 100f).toInt()}% read")
                                            }
                                        }
                                        if (subLine.isNotBlank()) {
                                            Text(
                                                text = subLine,
                                                style = MaterialTheme.typography.bodySmall,
                                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                                maxLines = 1,
                                                overflow = TextOverflow.Ellipsis,
                                            )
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
}

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun StudySessionScreen(
    session: StudySessionState,
    card: QuestionCard?,
    srsState: SrsState?,
    srsMap: Map<String, SrsState>,
    allCards: List<QuestionCard>,
    outline: Taxonomy.Outline,
    topicTree: List<TopicNode>,
    isBookmarked: Boolean,
    userNote: String,
    settings: AppSettings,
    onBack: () -> Unit,
    onSelectChoice: (String) -> Unit,
    onRevealAnswer: () -> Unit,
    onUndoReveal: () -> Unit,
    onGradeSrs: (Int) -> Unit,
    onGradePractice: (Boolean) -> Unit,
    onNextQuiz: () -> Unit,
    onUndoLast: () -> Unit,
    onRetryMissed: () -> Unit,
    onToggleBookmark: (String) -> Unit,
    onSaveUserNote: (String, String) -> Unit,
    onSetFlag: (String, Int) -> Unit,
    onToggleBury: (String) -> Unit,
    onToggleSuspend: (String) -> Unit,
    onSetDueDays: (String, Int) -> Unit,
    onResetSrs: (String) -> Unit,
    onOpenEditor: (QuestionCard) -> Unit,
    onQuickUpdateTags: (String, Map<String, String>, String?) -> Unit,
    onRenameOrDeleteTag: (
        level: FiledUnder.TagLevel,
        subject: String,
        topic: String,
        subtopic: String,
        oldName: String,
        newName: String,
    ) -> Unit,
    readPackTitle: String? = null,
    onOpenReadPack: (() -> Unit)? = null,
) {
    BackHandler(onBack = onBack)
    val extras = QBankTheme.extras
    var showCardSheet by remember { mutableStateOf(false) }
    var showNoteBox by remember(card?.id) { mutableStateOf(false) }
    var showVerificationNote by remember(card?.id) { mutableStateOf(false) }
    var noteDraft by remember(card?.id, userNote) { mutableStateOf(userNote) }

    // AnkiDroid-style queue counts (New / Relearn / Review)
    val queueCounts = remember(session.cardIds, session.currentIndex, session.relearnIds, srsMap, session.completed) {
        if (session.completed) Triple(0, 0, 0)
        else {
            var nNew = 0
            var nRelearn = 0
            var nReview = 0
            for (i in session.currentIndex until session.cardIds.size) {
                val id = session.cardIds[i]
                when {
                    id in session.relearnIds -> nRelearn++
                    SpacedRepetitionEngine.isNew(srsMap[id]) -> nNew++
                    else -> nReview++
                }
            }
            Triple(nNew, nRelearn, nReview)
        }
    }
    val currentCardBucket = remember(card?.id, session.relearnIds, srsState) {
        when {
            card == null -> -1
            card.id in session.relearnIds -> 1
            SpacedRepetitionEngine.isNew(srsState) -> 0
            else -> 2
        }
    }

    Scaffold(
        topBar = {
            Column(modifier = Modifier.background(MaterialTheme.colorScheme.surface)) {
                TopAppBar(
                    title = {
                        Text(
                            text = session.title,
                            style = MaterialTheme.typography.titleMedium,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                        )
                    },
                    navigationIcon = {
                        IconButton(onClick = onBack, modifier = Modifier.testTag("session_back_button")) {
                            Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Save & leave")
                        }
                    },
                    actions = {
                        if (!session.completed) {
                            IconButton(
                                onClick = onUndoLast,
                                enabled = session.canUndo,
                                modifier = Modifier.testTag("session_undo_button"),
                            ) {
                                Icon(
                                    imageVector = Icons.AutoMirrored.Rounded.Undo,
                                    contentDescription = "Undo last card",
                                    tint = if (session.canUndo) MaterialTheme.colorScheme.onSurface
                                    else MaterialTheme.colorScheme.onSurface.copy(alpha = 0.3f),
                                )
                            }
                        }
                        if (card != null && !session.completed) {
                            IconButton(
                                onClick = { onOpenEditor(card) },
                                modifier = Modifier.testTag("session_edit_button"),
                            ) {
                                Icon(
                                    imageVector = Icons.Outlined.Edit,
                                    contentDescription = "Edit card",
                                    tint = MaterialTheme.colorScheme.onSurface,
                                )
                            }
                            IconButton(
                                onClick = { onToggleBookmark(card.id) },
                                modifier = Modifier.testTag("session_bookmark_button"),
                            ) {
                                Icon(
                                    imageVector = if (isBookmarked) Icons.Rounded.Bookmark else Icons.Outlined.BookmarkBorder,
                                    contentDescription = if (isBookmarked) "Remove bookmark" else "Bookmark",
                                    tint = if (isBookmarked) extras.warn else MaterialTheme.colorScheme.onSurface,
                                )
                            }
                            IconButton(
                                onClick = { showCardSheet = true },
                                modifier = Modifier.testTag("session_card_menu_button"),
                            ) {
                                Icon(Icons.Rounded.MoreVert, contentDescription = "Card menu")
                            }
                        }
                    },
                    colors = QBankDefaults.topAppBarColors(),
                )

                // Slim Anki counter strip
                if (!session.completed) {
                    val remaining = (session.total - session.currentIndex).coerceAtLeast(0)
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 18.dp, vertical = 4.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween,
                    ) {
                        if (session.mode == "srs") {
                            Row(
                                horizontalArrangement = Arrangement.spacedBy(12.dp),
                                verticalAlignment = Alignment.CenterVertically,
                            ) {
                                AnkiCounterText(
                                    count = queueCounts.first,
                                    color = extras.info,
                                    active = currentCardBucket == 0,
                                )
                                AnkiCounterText(
                                    count = queueCounts.second,
                                    color = extras.bad,
                                    active = currentCardBucket == 1,
                                )
                                AnkiCounterText(
                                    count = queueCounts.third,
                                    color = extras.good,
                                    active = currentCardBucket == 2,
                                )
                            }
                            Text(
                                text = "$remaining left",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                            )
                        } else {
                            Text(
                                text = "${session.currentIndex + 1} / ${session.total}",
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                            )
                            Text(
                                text = "${session.correctCount} right",
                                style = MaterialTheme.typography.labelSmall,
                                color = extras.good,
                            )
                        }
                    }
                }

                val progress = if (session.total > 0) {
                    (if (session.completed) 1f else (session.currentIndex.toFloat() / session.total.toFloat())).coerceIn(0f, 1f)
                } else 0f
                LinearProgressIndicator(
                    progress = { progress },
                    modifier = Modifier.fillMaxWidth().height(2.5.dp),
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
                    val barShape = RoundedCornerShape(26.dp)
                    Surface(
                        color = extras.frostedBar,
                        shape = barShape,
                        border = BorderStroke(1.dp, extras.glassBorder),
                        modifier = Modifier
                            .widthIn(max = 500.dp)
                            .fillMaxWidth()
                            .shadow(
                                elevation = 12.dp,
                                shape = barShape,
                                ambientColor = Color.Black.copy(alpha = 0.20f),
                                spotColor = Color.Black.copy(alpha = 0.24f),
                            ),
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 10.dp, vertical = 8.dp),
                        ) {
                            if (!session.isRevealed) {
                                QBankButton(
                                    text = "Show answer",
                                    onClick = onRevealAnswer,
                                    variant = QBankButtonVariant.Primary,
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .testTag("session_reveal_button"),
                                )
                            } else if (session.mode != "srs") {
                                if (!card.isMcq) {
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                                    ) {
                                        Surface(
                                            onClick = { onGradePractice(false) },
                                            shape = QBankTheme.shapes.gradeButton,
                                            color = extras.badContainer,
                                            contentColor = extras.bad,
                                            modifier = Modifier
                                                .weight(1f)
                                                .heightIn(min = 50.dp)
                                                .testTag("session_practice_wrong"),
                                        ) {
                                            Box(contentAlignment = Alignment.Center) {
                                                Text("Wrong", style = MaterialTheme.typography.titleSmall)
                                            }
                                        }
                                        Surface(
                                            onClick = { onGradePractice(true) },
                                            shape = QBankTheme.shapes.gradeButton,
                                            color = extras.goodContainer,
                                            contentColor = extras.good,
                                            modifier = Modifier
                                                .weight(1f)
                                                .heightIn(min = 50.dp)
                                                .testTag("session_practice_right"),
                                        ) {
                                            Box(contentAlignment = Alignment.Center) {
                                                Text("Right", style = MaterialTheme.typography.titleSmall)
                                            }
                                        }
                                    }
                                } else {
                                    QBankButton(
                                        text = if (session.currentIndex >= session.total - 1) "See score" else "Next",
                                        onClick = onNextQuiz,
                                        variant = QBankButtonVariant.Primary,
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .testTag("session_next_button"),
                                    )
                                }
                            } else {
                                val base = srsState ?: SpacedRepetitionEngine.newState(card.id)
                                val previews = remember(base.cardId, base.reps, base.ivl, base.ef) {
                                    SpacedRepetitionEngine.previewIntervals(base)
                                }
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.spacedBy(6.dp),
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
                        contentDescription = "Done",
                        tint = extras.good,
                        modifier = Modifier.size(44.dp),
                    )
                    Spacer(Modifier.height(10.dp))
                    Text("${session.correctCount} / ${session.answeredCount}", style = MaterialTheme.typography.displaySmall)
                    Spacer(Modifier.height(4.dp))
                    Text(
                        text = buildString {
                            append("$pct% right")
                            if (session.againCount > 0) append(" · ${session.againCount} relearned")
                        },
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                    Spacer(Modifier.height(20.dp))
                    if (missedCount > 0) {
                        QBankButton(
                            text = "Review missed ($missedCount)",
                            leadingIcon = Icons.Outlined.Replay,
                            onClick = onRetryMissed,
                            variant = QBankButtonVariant.Primary,
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("session_retry_missed_button"),
                        )
                        Spacer(Modifier.height(10.dp))
                        QBankButton(
                            text = "Done",
                            onClick = onBack,
                            variant = QBankButtonVariant.Secondary,
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("session_done_button"),
                        )
                    } else {
                        QBankButton(
                            text = "Done",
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
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding),
            ) {
                AnimatedContent(
                    targetState = Triple(session.currentIndex, card.id, card),
                    contentKey = { "${it.first}_${it.second}" },
                    transitionSpec = {
                        val forward = targetState.first >= initialState.first
                        (slideInHorizontally(spring(dampingRatio = 0.85f, stiffness = 420f)) { w -> if (forward) w / 4 else -w / 4 } +
                            fadeIn(spring(stiffness = 460f)))
                            .togetherWith(
                                slideOutHorizontally(spring(dampingRatio = 0.9f, stiffness = 460f)) { w -> if (forward) -w / 5 else w / 5 } +
                                    fadeOut(spring(stiffness = 500f)),
                            )
                    },
                    label = "study_card_transition",
                ) { (_, _, activeCard) ->
                    val order = remember(activeCard.id, settings.shuffleOptions, settings.shuffleSeed) {
                        OptionShuffler.optionOrder(activeCard, settings.shuffleOptions, settings.shuffleSeed)
                    }
                    val displayLetters = "ABCDEFGH"
                    val flagIdx = (srsState?.flagColor ?: 0) - 1
                    val flagColor = AnkiFlagColors.getOrNull(flagIdx)?.second
                    val cardScroll = rememberScrollState()

                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .verticalScroll(cardScroll)
                            .padding(horizontal = 14.dp, vertical = 10.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                    ) {
                        // Unified AnkiDroid-style flashcard surface
                        Surface(
                            shape = RoundedCornerShape(26.dp),
                            color = MaterialTheme.colorScheme.surfaceContainerLow,
                            border = BorderStroke(1.dp, extras.glassBorder),
                            modifier = Modifier
                                .widthIn(max = 600.dp)
                                .fillMaxWidth()
                                .heightIn(min = 420.dp)
                                .then(
                                    if (!activeCard.isMcq && !session.isRevealed) {
                                        Modifier.clickable { onRevealAnswer() }
                                    } else {
                                        Modifier
                                    },
                                ),
                        ) {
                            Column(modifier = Modifier.fillMaxWidth()) {
                                // Top Anki flag bar when flagged
                                if (flagColor != null) {
                                    Box(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .height(4.dp)
                                            .background(flagColor),
                                    )
                                }

                                // Front: Question stem + MCQ choices
                                Column(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(horizontal = 20.dp, vertical = 22.dp),
                                    verticalArrangement = Arrangement.spacedBy(18.dp),
                                ) {
                                    val isShortStem = activeCard.q.length < 110 && '\n' !in activeCard.q
                                    Text(
                                        text = activeCard.q,
                                        style = MaterialTheme.typography.bodyLarge.copy(
                                            fontSize = if (isShortStem) 20.sp else 18.sp,
                                            lineHeight = if (isShortStem) 29.sp else 27.sp,
                                            fontWeight = FontWeight.Medium,
                                        ),
                                        textAlign = if (isShortStem) TextAlign.Center else TextAlign.Start,
                                        color = MaterialTheme.colorScheme.onSurface,
                                        modifier = Modifier.fillMaxWidth(),
                                    )

                                    if (activeCard.isMcq) {
                                        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                            order.forEachIndexed { idx, srcLetter ->
                                                val text = activeCard.choices[srcLetter].orEmpty()
                                                val dispLetter = displayLetters.getOrNull(idx)?.toString() ?: srcLetter
                                                val isSelected = session.selectedSourceLetter == srcLetter
                                                val isCorrectChoice = srcLetter in activeCard.acceptedKeys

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
                                }

                                // Back side inside the same unified card, separated by a crisp divider
                                AnimatedVisibility(
                                    visible = session.isRevealed,
                                    enter = expandVertically(spring(dampingRatio = 0.85f, stiffness = 400f)) + fadeIn(),
                                    exit = shrinkVertically(spring(dampingRatio = 0.9f, stiffness = 450f)) + fadeOut(),
                                ) {
                                    val answerLine = remember(activeCard, settings.shuffleOptions, settings.shuffleSeed) {
                                        formatRevealedAnswerLine(
                                            card = activeCard,
                                            shuffleOptions = settings.shuffleOptions,
                                            shuffleSeed = settings.shuffleSeed,
                                            choicesShown = activeCard.isMcq,
                                        )
                                    }
                                    val hint = remember(activeCard, settings.shuffleOptions, settings.shuffleSeed) {
                                        printedHintText(activeCard, settings.shuffleOptions, settings.shuffleSeed)
                                    }

                                    Column(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(horizontal = 20.dp),
                                        verticalArrangement = Arrangement.spacedBy(10.dp),
                                    ) {
                                        HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.65f))

                                        Text(
                                            text = answerLine,
                                            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.SemiBold),
                                            color = extras.good,
                                        )

                                        if (hint != null) {
                                            PrintedHintBanner(
                                                hint = hint,
                                                modifier = Modifier.testTag("session_printed_hint"),
                                            )
                                        }

                                        if (activeCard.isProblemType && activeCard.choices.isNotEmpty()) {
                                            PrintedOptionsSection(
                                                card = activeCard,
                                                shuffleOptions = settings.shuffleOptions,
                                                shuffleSeed = settings.shuffleSeed,
                                                modifier = Modifier.testTag("session_printed_options"),
                                            )
                                        }

                                        if (activeCard.warningHeadline != null || activeCard.correction.isNotBlank()) {
                                            Surface(
                                                shape = MaterialTheme.shapes.medium,
                                                color = extras.warnContainer,
                                                modifier = Modifier.fillMaxWidth(),
                                            ) {
                                                Row(
                                                    modifier = Modifier.padding(12.dp),
                                                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                                                ) {
                                                    Icon(
                                                        Icons.Rounded.Warning,
                                                        contentDescription = "Warning",
                                                        tint = extras.warn,
                                                        modifier = Modifier.size(18.dp),
                                                    )
                                                    Column(verticalArrangement = Arrangement.spacedBy(3.dp)) {
                                                        Text(
                                                            text = activeCard.warningHeadline ?: "Key note",
                                                            style = MaterialTheme.typography.labelLarge,
                                                            color = extras.warn,
                                                        )
                                                        if (activeCard.correction.isNotBlank()) {
                                                            Text(
                                                                activeCard.correction,
                                                                style = MaterialTheme.typography.bodySmall,
                                                                color = MaterialTheme.colorScheme.onSurface,
                                                            )
                                                        }
                                                    }
                                                }
                                            }
                                        }

                                        if (activeCard.basis.isNotBlank()) {
                                            Text(
                                                text = activeCard.basis,
                                                style = MaterialTheme.typography.bodyMedium,
                                                color = MaterialTheme.colorScheme.onSurface,
                                            )
                                        }

                                        if (activeCard.myNotes.isNotBlank()) {
                                            Text(
                                                text = activeCard.myNotes,
                                                style = MaterialTheme.typography.bodySmall,
                                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                            )
                                        }

                                        if (userNote.isNotBlank() && !showNoteBox) {
                                            Surface(
                                                onClick = { showNoteBox = true },
                                                shape = MaterialTheme.shapes.small,
                                                color = MaterialTheme.colorScheme.surfaceContainerHigh.copy(alpha = 0.7f),
                                                modifier = Modifier.fillMaxWidth(),
                                            ) {
                                                Text(
                                                    text = userNote,
                                                    style = MaterialTheme.typography.bodySmall,
                                                    color = MaterialTheme.colorScheme.onSurface,
                                                    modifier = Modifier.padding(10.dp),
                                                )
                                            }
                                        }

                                        // Compact inline tools row (Undo answer · Note · Verification)
                                        FlowRow(
                                            horizontalArrangement = Arrangement.spacedBy(4.dp),
                                            verticalArrangement = Arrangement.spacedBy(2.dp),
                                        ) {
                                            TextButton(
                                                onClick = onUndoReveal,
                                                contentPadding = PaddingValues(horizontal = 10.dp, vertical = 4.dp),
                                                modifier = Modifier.testTag("session_undo_reveal_btn"),
                                            ) {
                                                Icon(
                                                    Icons.AutoMirrored.Rounded.Undo,
                                                    contentDescription = null,
                                                    modifier = Modifier.size(16.dp),
                                                )
                                                Spacer(Modifier.width(4.dp))
                                                Text("Undo answer", style = MaterialTheme.typography.labelMedium)
                                            }
                                            TextButton(
                                                onClick = { showNoteBox = !showNoteBox },
                                                contentPadding = PaddingValues(horizontal = 10.dp, vertical = 4.dp),
                                                modifier = Modifier.testTag("session_personal_note_toggle"),
                                            ) {
                                                Icon(
                                                    Icons.Outlined.EditNote,
                                                    contentDescription = null,
                                                    modifier = Modifier.size(16.dp),
                                                )
                                                Spacer(Modifier.width(4.dp))
                                                Text(
                                                    if (userNote.isBlank()) "Note" else "Edit note",
                                                    style = MaterialTheme.typography.labelMedium,
                                                )
                                            }
                                            if (readPackTitle != null && onOpenReadPack != null) {
                                                TextButton(
                                                    onClick = onOpenReadPack,
                                                    contentPadding = PaddingValues(horizontal = 10.dp, vertical = 4.dp),
                                                    modifier = Modifier.testTag("session_read_pack_button"),
                                                ) {
                                                    Icon(
                                                        Icons.AutoMirrored.Rounded.MenuBook,
                                                        contentDescription = "Read $readPackTitle",
                                                        modifier = Modifier.size(16.dp),
                                                    )
                                                    Spacer(Modifier.width(4.dp))
                                                    Text(
                                                        "Read pack",
                                                        style = MaterialTheme.typography.labelMedium,
                                                    )
                                                }
                                            }
                                            if (activeCard.flag.isNotBlank()) {
                                                VerificationNoteToggle(
                                                    expanded = showVerificationNote,
                                                    onToggle = { showVerificationNote = !showVerificationNote },
                                                    modifier = Modifier.testTag("session_verification_note_toggle"),
                                                )
                                            }
                                        }

                                        if (activeCard.flag.isNotBlank()) {
                                            VerificationNoteBody(
                                                flag = activeCard.flag,
                                                expanded = showVerificationNote,
                                                modifier = Modifier.testTag("session_verification_note_body"),
                                            )
                                        }

                                        AnimatedVisibility(visible = showNoteBox) {
                                            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                                OutlinedTextField(
                                                    value = noteDraft,
                                                    onValueChange = { noteDraft = it },
                                                    placeholder = { Text("Personal note…") },
                                                    modifier = Modifier.fillMaxWidth(),
                                                    minLines = 2,
                                                    shape = MaterialTheme.shapes.medium,
                                                )
                                                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                                    FilledTonalButton(
                                                        onClick = {
                                                            onSaveUserNote(activeCard.id, noteDraft)
                                                            showNoteBox = false
                                                        },
                                                        shape = CircleShape,
                                                    ) { Text("Save") }
                                                    TextButton(onClick = { showNoteBox = false }) { Text("Cancel") }
                                                }
                                            }
                                        }
                                        Spacer(Modifier.height(4.dp))
                                    }
                                }

                                // Real-time editable tag bar pinned at the bottom of the card
                                HorizontalDivider(
                                    modifier = Modifier.padding(horizontal = 16.dp),
                                    color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.4f),
                                )
                                Column(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(horizontal = 14.dp, vertical = 12.dp),
                                    verticalArrangement = Arrangement.spacedBy(4.dp),
                                ) {
                                    CardTagRow(
                                        card = activeCard,
                                        allCards = allCards,
                                        outline = outline,
                                        topicTree = topicTree,
                                        onQuickUpdateTags = { fields, msg ->
                                            onQuickUpdateTags(activeCard.id, fields, msg)
                                        },
                                        onRenameOrDeleteTag = onRenameOrDeleteTag,
                                    )
                                    if (activeCard.edited) {
                                        Text(
                                            text = "Edited",
                                            style = MaterialTheme.typography.labelSmall,
                                            color = extras.info,
                                            modifier = Modifier.padding(start = 4.dp),
                                        )
                                    }
                                }
                            }
                        }

                        // Room so floating Google FAB never covers the bottom tag row
                        Spacer(Modifier.height(64.dp))
                    }
                }

                // Floating Google Look-up FAB bottom-right when answer is revealed
                GoogleLookupFab(
                    card = card,
                    visible = session.isRevealed,
                    modifier = Modifier
                        .align(Alignment.BottomEnd)
                        .padding(end = 16.dp, bottom = 10.dp)
                        .testTag("session_lookup_button"),
                )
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

@Composable
private fun AnkiCounterText(
    count: Int,
    color: Color,
    active: Boolean,
) {
    Text(
        text = count.toString(),
        style = MaterialTheme.typography.labelLarge.copy(
            fontWeight = if (active) FontWeight.Bold else FontWeight.Medium,
            textDecoration = if (active && count > 0) TextDecoration.Underline else TextDecoration.None,
        ),
        color = if (count > 0) color else color.copy(alpha = 0.4f),
    )
}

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
        modifier = modifier.heightIn(min = 52.dp),
        shape = QBankTheme.shapes.gradeButton,
        color = bg,
        contentColor = fg,
    ) {
        Column(
            modifier = Modifier.padding(vertical = 7.dp, horizontal = 4.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
        ) {
            Text(label, style = MaterialTheme.typography.labelLarge)
            Text(interval, style = MaterialTheme.typography.labelSmall, color = fg.copy(alpha = 0.85f))
        }
    }
}
