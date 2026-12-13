package com.example.ui.screens

import android.graphics.Bitmap
import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.clickable
import androidx.compose.foundation.combinedClickable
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
import androidx.compose.material.icons.outlined.Delete
import androidx.compose.material.icons.outlined.FormatSize
import androidx.compose.material.icons.outlined.StarOutline
import androidx.compose.material.icons.outlined.Toc
import androidx.compose.material.icons.rounded.Calculate
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.ExpandLess
import androidx.compose.material.icons.rounded.ExpandMore
import androidx.compose.material.icons.rounded.Functions
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material.icons.rounded.Style
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.data.repository.FigureLoadResult
import com.example.domain.AppSettings
import com.example.domain.LibraryGrouping
import com.example.domain.PrimerNoteMeta
import com.example.domain.QBankRepoSyncEngine
import com.example.domain.SavedNoteSection
import com.example.domain.StudyMode
import com.example.domain.Taxonomy
import com.example.domain.WikiLinks
import com.example.ui.components.CompactContinueReadingBar
import com.example.ui.components.EmptyStateBlock
import com.example.ui.components.FigureFullscreenViewer
import com.example.ui.components.KaTeXArticleReaderView
import com.example.ui.components.KaTeXFormulaBlock
import com.example.ui.components.rememberKaTeXReaderController
import com.example.ui.theme.QBankDefaults
import com.example.ui.theme.QBankTheme
import com.example.viewmodel.NoteReaderState
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import java.io.File

@OptIn(ExperimentalMaterial3Api::class, ExperimentalFoundationApi::class, ExperimentalLayoutApi::class)
@Composable
fun LibraryScreen(
    studyMode: StudyMode,
    notes: List<PrimerNoteMeta>,
    allNotes: List<PrimerNoteMeta> = notes,
    subjectWikiBySubject: Map<String, PrimerNoteMeta> = emptyMap(),
    topicWebEntries: List<LibraryGrouping.TopicWebRoadmapEntry> = emptyList(),
    topicOutline: Taxonomy.Outline,
    packsDone: Set<String>,
    lastNotePath: String,
    notePositions: Map<String, Float>,
    savedSections: List<SavedNoteSection>,
    showSavedSectionsSheet: Boolean,
    onDismissSavedSectionsSheet: () -> Unit,
    contentPadding: PaddingValues,
    onOpenNote: (PrimerNoteMeta, String?) -> Unit,
    onRemoveSavedSection: (String) -> Unit,
    onOpenWikiForTopic: (subject: String, topicTitle: String) -> Unit = { _, _ -> },
    findMatchingCardsForPlannedTopic: (PrimerNoteMeta) -> List<String> = { emptyList() },
    onStudyPlannedTopicCards: (topicTitle: String, cardIds: List<String>) -> Unit = { _, _ -> },
    listState: LazyListState = rememberLazyListState(),
    modifier: Modifier = Modifier,
) {
    val libraryNotes = remember(notes) {
        LibraryGrouping.filterLibraryNotes(notes)
    }

    val continueNote = remember(libraryNotes, lastNotePath, notePositions) {
        if (lastNotePath.isNotBlank()) {
            libraryNotes.firstOrNull { it.path == lastNotePath }
        } else {
            null
        } ?: libraryNotes.firstOrNull { (notePositions[it.path] ?: 0f) > 0.01f }
    }

    val subjectGroups = remember(libraryNotes, topicOutline, studyMode, topicWebEntries, subjectWikiBySubject) {
        LibraryGrouping.groupBySubjectTopicWeb(
            notes = libraryNotes,
            outline = topicOutline,
            mode = studyMode,
            roadmapEntries = topicWebEntries,
            subjectWikiBySubject = subjectWikiBySubject,
        )
    }

    val topicWebRoadmap = remember(allNotes, studyMode, packsDone, notePositions, topicWebEntries) {
        LibraryGrouping.buildTopicWebRoadmap(
            allNotes = allNotes,
            mode = studyMode,
            packsDone = packsDone,
            notePositions = notePositions,
            roadmapEntries = topicWebEntries,
        )
    }

    val roadmapMarkdownNote = remember(allNotes, studyMode) {
        LibraryGrouping.findRoadmapMarkdownNote(allNotes, studyMode)
    }

    var showTopicWebRoadmap by rememberSaveable(studyMode.code) {
        mutableStateOf(false)
    }
    var activePlannedTopic by remember { mutableStateOf<LibraryGrouping.SubjectTopicItem?>(null) }
    val roadmapListState = remember(studyMode.code) { LazyListState() }

    val defaultExpanded = remember(subjectGroups, continueNote) {
        val target = continueNote?.subject?.takeIf { it.isNotBlank() }
            ?: subjectGroups.firstOrNull { it.items.isNotEmpty() }?.subject
        if (target != null) setOf(target) else emptySet()
    }
    var expandedSubjects by rememberSaveable(studyMode.code) {
        mutableStateOf(defaultExpanded)
    }

    if (showTopicWebRoadmap && topicWebRoadmap.hasAnyTopics) {
        TopicWebRoadmapView(
            roadmap = topicWebRoadmap,
            roadmapMarkdownNote = roadmapMarkdownNote,
            contentPadding = contentPadding,
            onBack = { showTopicWebRoadmap = false },
            onOpenNote = { meta -> onOpenNote(meta, null) },
            onSelectPlannedTopic = { node ->
                activePlannedTopic = LibraryGrouping.SubjectTopicItem(
                    note = node.note,
                    status = node.status,
                    globalLevel = node.globalLevel,
                    needs = node.note.needs,
                )
            },
            listState = roadmapListState,
            modifier = modifier,
        )
    } else {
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
            if (continueNote != null) {
                item(key = "library_continue_reading") {
                    CompactContinueReadingBar(
                        subject = continueNote.subject,
                        topic = continueNote.title,
                        progressFraction = notePositions[continueNote.path] ?: 0f,
                        onClick = { onOpenNote(continueNote, null) },
                        testTagName = "library_continue_reading_card",
                    )
                }
            }

            if (topicWebRoadmap.hasAnyTopics) {
                item(key = "library_topic_web_roadmap") {
                    TopicWebRoadmapTopCard(
                        roadmap = topicWebRoadmap,
                        onOpenRoadmap = { showTopicWebRoadmap = true },
                        onOpenNote = { meta -> onOpenNote(meta, null) },
                    )
                }
            }

            if (subjectGroups.isEmpty()) {
                item(key = "empty") {
                    EmptyStateBlock(
                        icon = Icons.AutoMirrored.Rounded.MenuBook,
                        title = "No reading packs",
                        subtitle = "Import .md packs or sync in Settings.",
                    )
                }
            } else {
                items(
                    items = subjectGroups,
                    key = { "subj_${it.subject}" },
                    contentType = { "subject_topic_web" },
                ) { group ->
                    val isExpanded = group.subject in expandedSubjects
                    val wikiArticle = subjectWikiBySubject[group.subject.trim().lowercase()]
                    SubjectTopicWebCard(
                        group = group,
                        expanded = isExpanded,
                        packsDone = packsDone,
                        notePositions = notePositions,
                        wikiArticle = wikiArticle,
                        onOpenWiki = { article -> onOpenNote(article, null) },
                        onToggle = {
                            if (group.items.isEmpty() && wikiArticle != null) {
                                onOpenNote(wikiArticle, null)
                            } else {
                                expandedSubjects = if (isExpanded) {
                                    expandedSubjects - group.subject
                                } else {
                                    expandedSubjects + group.subject
                                }
                            }
                        },
                        onOpenNote = { meta -> onOpenNote(meta, null) },
                        onSelectPlannedTopic = { item -> activePlannedTopic = item },
                    )
                }
            }
        }
    }

    activePlannedTopic?.let { planned ->
        PlannedTopicBottomSheet(
            item = planned,
            allNotes = allNotes,
            packsDone = packsDone,
            hasSubjectWiki = subjectWikiBySubject[planned.note.subject.trim().lowercase()] != null,
            matchedCardIds = remember(planned.note.path) {
                findMatchingCardsForPlannedTopic(planned.note)
            },
            onDismiss = { activePlannedTopic = null },
            onOpenPrerequisite = { prereqNote ->
                activePlannedTopic = null
                onOpenNote(prereqNote, null)
            },
            onOpenWikiReference = {
                val subj = planned.note.subject
                val title = planned.note.title
                activePlannedTopic = null
                onOpenWikiForTopic(subj, title)
            },
            onStudyCards = { ids ->
                val title = planned.note.title
                activePlannedTopic = null
                onStudyPlannedTopicCards(title, ids)
            },
        )
    }

    if (showSavedSectionsSheet) {
        val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
        ModalBottomSheet(
            onDismissRequest = onDismissSavedSectionsSheet,
            sheetState = sheetState,
            containerColor = MaterialTheme.colorScheme.surfaceContainerLow,
            shape = QBankTheme.shapes.bottomSheet,
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp)
                    .padding(bottom = 28.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                Text("Saved sections", style = MaterialTheme.typography.titleLarge)
                if (savedSections.isEmpty()) {
                    Text(
                        text = "Tap ★ while reading to save a section.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                } else {
                    LazyColumn(
                        modifier = Modifier
                            .fillMaxWidth()
                            .heightIn(max = 420.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp),
                    ) {
                        items(savedSections, key = { it.key }) { sec ->
                            val targetMeta = remember(notes, sec.path) {
                                notes.firstOrNull { it.path == sec.path }
                            }
                            Surface(
                                shape = MaterialTheme.shapes.medium,
                                color = MaterialTheme.colorScheme.surfaceContainer,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clip(MaterialTheme.shapes.medium),
                            ) {
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .combinedClickable(
                                            onClick = {
                                                onDismissSavedSectionsSheet()
                                                if (targetMeta != null) {
                                                    onOpenNote(targetMeta, sec.heading.ifBlank { null })
                                                }
                                            },
                                            onLongClick = { onRemoveSavedSection(sec.key) },
                                        )
                                        .heightIn(min = 52.dp)
                                        .padding(start = 14.dp, end = 6.dp, top = 8.dp, bottom = 8.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                                ) {
                                    Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                                        Text(
                                            text = sec.heading.ifBlank { sec.noteTitle },
                                            style = MaterialTheme.typography.titleSmall,
                                            maxLines = 2,
                                            overflow = TextOverflow.Ellipsis,
                                        )
                                        if (sec.heading.isNotBlank()) {
                                            Text(
                                                text = sec.noteTitle,
                                                style = MaterialTheme.typography.bodySmall,
                                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                                maxLines = 1,
                                                overflow = TextOverflow.Ellipsis,
                                            )
                                        }
                                    }
                                    IconButton(onClick = { onRemoveSavedSection(sec.key) }) {
                                        Icon(
                                            imageVector = Icons.Outlined.Delete,
                                            contentDescription = "Remove saved section",
                                            tint = MaterialTheme.colorScheme.onSurfaceVariant,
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

@Composable
private fun SubjectTopicWebCard(
    group: LibraryGrouping.SubjectTopicWebGroup,
    expanded: Boolean,
    packsDone: Set<String>,
    notePositions: Map<String, Float>,
    wikiArticle: PrimerNoteMeta? = null,
    onOpenWiki: ((PrimerNoteMeta) -> Unit)? = null,
    onToggle: () -> Unit,
    onOpenNote: (PrimerNoteMeta) -> Unit,
    onSelectPlannedTopic: (LibraryGrouping.SubjectTopicItem) -> Unit = {},
) {
    val extras = QBankTheme.extras
    val totalCount = group.writtenCount
    val doneCount = remember(group.notes, packsDone) {
        group.notes.count { it.path in packsDone }
    }
    val progressFrac = if (totalCount > 0) doneCount.toFloat() / totalCount.toFloat() else 0f
    val subjectSlug = remember(group.subject) {
        group.subject.lowercase().replace(Regex("[^a-z0-9]+"), "_").trim('_')
    }
    val subtitleText = remember(totalCount, doneCount, group.unwrittenCount) {
        buildString {
            when {
                totalCount > 0 && doneCount > 0 -> append("$doneCount / $totalCount done")
                totalCount > 0 -> append("$totalCount ${if (totalCount == 1) "topic" else "topics"}")
                group.unwrittenCount > 0 -> append("${group.unwrittenCount} planned · no packs yet")
                else -> append("Reference only")
            }
            if (totalCount > 0 && group.unwrittenCount > 0) {
                append(" · ${group.unwrittenCount} planned")
            }
        }
    }

    Surface(
        shape = MaterialTheme.shapes.large,
        color = MaterialTheme.colorScheme.surfaceContainerLow,
        border = BorderStroke(1.dp, extras.glassBorder),
        modifier = Modifier.fillMaxWidth(),
    ) {
        Column(modifier = Modifier.fillMaxWidth()) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable(onClick = onToggle)
                    .heightIn(min = 60.dp)
                    .padding(horizontal = 16.dp, vertical = 12.dp)
                    .testTag("library_subject_$subjectSlug"),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(5.dp)) {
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
                            text = subtitleText,
                            style = MaterialTheme.typography.labelSmall,
                            color = if (doneCount == totalCount && totalCount > 0) {
                                extras.good
                            } else {
                                MaterialTheme.colorScheme.onSurfaceVariant
                            },
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                        )
                        if (doneCount > 0 && totalCount > 0) {
                            LinearProgressIndicator(
                                progress = { progressFrac.coerceIn(0f, 1f) },
                                modifier = Modifier
                                    .width(64.dp)
                                    .height(4.dp)
                                    .clip(CircleShape),
                                color = if (doneCount == totalCount) extras.good else MaterialTheme.colorScheme.primary,
                                trackColor = MaterialTheme.colorScheme.surfaceContainerHighest,
                            )
                        }
                    }
                }
                if (wikiArticle != null && onOpenWiki != null) {
                    Surface(
                        onClick = { onOpenWiki(wikiArticle) },
                        shape = CircleShape,
                        color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.72f),
                        contentColor = MaterialTheme.colorScheme.onSecondaryContainer,
                        border = BorderStroke(
                            1.dp,
                            MaterialTheme.colorScheme.secondary.copy(alpha = 0.22f),
                        ),
                        modifier = Modifier
                            .minimumInteractiveComponentSize()
                            .testTag("library_subject_ref_$subjectSlug"),
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(5.dp),
                        ) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Rounded.MenuBook,
                                contentDescription = "Open ${group.subject} reference",
                                modifier = Modifier.size(14.dp),
                            )
                            Text(
                                text = "Reference",
                                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.SemiBold),
                                maxLines = 1,
                            )
                        }
                    }
                }
                if (group.items.isNotEmpty()) {
                    Icon(
                        imageVector = if (expanded) Icons.Rounded.ExpandLess else Icons.Rounded.ExpandMore,
                        contentDescription = if (expanded) "Collapse ${group.subject}" else "Expand ${group.subject}",
                        tint = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
            }

            AnimatedVisibility(visible = expanded && group.items.isNotEmpty()) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 8.dp),
                ) {
                    HorizontalDivider(
                        modifier = Modifier.padding(horizontal = 16.dp),
                        color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.45f),
                    )
                    Spacer(Modifier.height(4.dp))
                    group.items.forEachIndexed { idx, item ->
                        val isDone = item.isWritten && item.note.path in packsDone
                        val frac = if (item.isWritten) (notePositions[item.note.path] ?: 0f).coerceIn(0f, 1f) else 0f
                        val isInProgress = item.isWritten && !isDone && frac > 0.01f
                        TopicWebPathRow(
                            item = item,
                            isFirst = idx == 0,
                            isLast = idx == group.items.lastIndex,
                            isDone = isDone,
                            isInProgress = isInProgress,
                            progressFraction = frac,
                            onClick = {
                                if (item.isWritten) {
                                    onOpenNote(item.note)
                                } else {
                                    onSelectPlannedTopic(item)
                                }
                            },
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun TopicWebPathRow(
    item: LibraryGrouping.SubjectTopicItem,
    isFirst: Boolean,
    isLast: Boolean,
    isDone: Boolean,
    isInProgress: Boolean,
    progressFraction: Float,
    onClick: () -> Unit,
) {
    val note = item.note
    val isPlannedOrOptional = !item.isWritten
    val extras = QBankTheme.extras
    val railColor = MaterialTheme.colorScheme.outlineVariant
    val primaryColor = MaterialTheme.colorScheme.primary
    val goodColor = extras.good
    val dotColor = MaterialTheme.colorScheme.outline

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .drawBehind {
                // Draw continuous vertical timeline rail against exact post-layout Row height
                val cx = 14.dp.toPx() + 11.dp.toPx()
                val cy = size.height / 2f
                val stroke = 2.dp.toPx()
                val gap = 9.dp.toPx()
                val lineColor = if (isDone) goodColor.copy(alpha = 0.55f) else railColor
                if (!isFirst && cy - gap > 0f) {
                    drawLine(
                        color = lineColor,
                        start = Offset(cx, 0f),
                        end = Offset(cx, cy - gap),
                        strokeWidth = stroke,
                    )
                }
                if (!isLast && cy + gap < size.height) {
                    drawLine(
                        color = lineColor,
                        start = Offset(cx, cy + gap),
                        end = Offset(cx, size.height),
                        strokeWidth = stroke,
                    )
                }
                if (!isDone) {
                    when {
                        isPlannedOrOptional -> {
                            drawCircle(
                                color = dotColor.copy(alpha = 0.55f),
                                radius = 3.8.dp.toPx(),
                                center = Offset(cx, cy),
                                style = Stroke(width = 1.5.dp.toPx()),
                            )
                        }
                        isInProgress -> {
                            drawCircle(
                                color = primaryColor.copy(alpha = 0.16f),
                                radius = 7.5.dp.toPx(),
                                center = Offset(cx, cy),
                            )
                            drawCircle(
                                color = primaryColor,
                                radius = 4.5.dp.toPx(),
                                center = Offset(cx, cy),
                                style = Stroke(width = 2.dp.toPx()),
                            )
                        }
                        else -> {
                            drawCircle(
                                color = dotColor.copy(alpha = 0.7f),
                                radius = 3.5.dp.toPx(),
                                center = Offset(cx, cy),
                            )
                        }
                    }
                }
            }
            .heightIn(min = 54.dp)
            .padding(start = 14.dp, end = 14.dp)
            .testTag(
                if (item.isWritten) {
                    "library_note_${note.path.hashCode()}"
                } else {
                    "library_planned_${note.path.hashCode()}"
                },
            ),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(10.dp),
    ) {
        // Reserve rail lane and render done icon centered over the drawn rail
        Box(
            modifier = Modifier.size(22.dp),
            contentAlignment = Alignment.Center,
        ) {
            if (isDone) {
                Icon(
                    imageVector = Icons.Rounded.CheckCircle,
                    contentDescription = "Done",
                    tint = goodColor,
                    modifier = Modifier.size(16.dp),
                )
            }
        }

        Column(
            modifier = Modifier
                .weight(1f)
                .padding(vertical = 10.dp),
            verticalArrangement = Arrangement.spacedBy(3.dp),
        ) {
            Text(
                text = note.title,
                style = MaterialTheme.typography.titleSmall,
                color = when {
                    isPlannedOrOptional -> MaterialTheme.colorScheme.onSurfaceVariant
                    isDone -> MaterialTheme.colorScheme.onSurfaceVariant
                    else -> MaterialTheme.colorScheme.onSurface
                },
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
            )
            val metaLine = buildString {
                if (item.globalLevel >= 0) {
                    append("L${item.globalLevel}")
                }
                if (isInProgress) {
                    if (isNotEmpty()) append(" · ")
                    append("${(progressFraction * 100f).toInt().coerceIn(1, 99)}% read")
                }
                if (item.needs.isNotEmpty()) {
                    if (isNotEmpty()) append(" · ")
                    append("Needs: ${item.needs.joinToString(", ")}")
                }
            }
            if (metaLine.isNotBlank()) {
                Text(
                    text = metaLine,
                    style = MaterialTheme.typography.labelSmall,
                    color = if (isInProgress && item.needs.isEmpty() && item.globalLevel < 0) {
                        MaterialTheme.colorScheme.primary
                    } else {
                        MaterialTheme.colorScheme.onSurfaceVariant
                    },
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
            }
        }

        if (isPlannedOrOptional) {
            Surface(
                shape = CircleShape,
                color = MaterialTheme.colorScheme.surfaceContainerHigh,
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.6f)),
            ) {
                Text(
                    text = if (item.status == LibraryGrouping.TopicWebPackStatus.OPTIONAL) "Optional" else "Planned",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp),
                )
            }
        } else {
            Icon(
                imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                contentDescription = "Read ${note.title}",
                tint = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.7f),
                modifier = Modifier.size(16.dp),
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
private fun PlannedTopicBottomSheet(
    item: LibraryGrouping.SubjectTopicItem,
    allNotes: List<PrimerNoteMeta>,
    packsDone: Set<String>,
    hasSubjectWiki: Boolean,
    matchedCardIds: List<String>,
    onDismiss: () -> Unit,
    onOpenPrerequisite: (PrimerNoteMeta) -> Unit,
    onOpenWikiReference: () -> Unit,
    onStudyCards: (List<String>) -> Unit,
) {
    val extras = QBankTheme.extras
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    val resolvedPrereqs = remember(item.needs, allNotes) {
        val byNorm = HashMap<String, PrimerNoteMeta>(allNotes.size)
        for (n in allNotes) {
            if (!LibraryGrouping.isLibraryNote(n)) continue
            val k = QBankRepoSyncEngine.normalizeTopicKey(n.title)
            if (k.isNotEmpty() && k !in byNorm) byNorm[k] = n
        }
        item.needs.map { raw ->
            val resolved = byNorm[QBankRepoSyncEngine.normalizeTopicKey(raw)]
            raw to resolved
        }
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
                .padding(horizontal = 20.dp)
                .padding(bottom = 28.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                if (item.globalLevel >= 0) {
                    Surface(
                        shape = CircleShape,
                        color = MaterialTheme.colorScheme.surfaceContainerHigh,
                    ) {
                        Text(
                            text = "L${item.globalLevel}",
                            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.SemiBold),
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp),
                        )
                    }
                }
                Surface(
                    shape = CircleShape,
                    color = MaterialTheme.colorScheme.surfaceContainerHigh,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.65f)),
                ) {
                    Text(
                        text = if (item.status == LibraryGrouping.TopicWebPackStatus.OPTIONAL) "Optional" else "Planned",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp),
                    )
                }
                if (item.note.subject.isNotBlank()) {
                    Text(
                        text = item.note.subject,
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                }
            }

            Text(
                text = item.note.title,
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.onSurface,
            )

            Text(
                text = "No reading pack written yet.",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )

            if (resolvedPrereqs.isNotEmpty()) {
                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text(
                        text = "BUILDS ON",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp),
                    ) {
                        resolvedPrereqs.forEach { (title, resolved) ->
                            val isDone = resolved != null && resolved.path in packsDone
                            Surface(
                                shape = RoundedCornerShape(10.dp),
                                color = if (isDone) {
                                    extras.good.copy(alpha = 0.12f)
                                } else {
                                    MaterialTheme.colorScheme.surfaceContainerHigh
                                },
                                modifier = Modifier
                                    .clip(RoundedCornerShape(10.dp))
                                    .let { base ->
                                        if (resolved != null) {
                                            base.clickable { onOpenPrerequisite(resolved) }
                                        } else {
                                            base
                                        }
                                    },
                            ) {
                                Text(
                                    text = resolved?.title ?: title,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = if (isDone) extras.good else MaterialTheme.colorScheme.onSurfaceVariant,
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                                )
                            }
                        }
                    }
                }
            }

            if (hasSubjectWiki || matchedCardIds.isNotEmpty()) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    if (hasSubjectWiki) {
                        StudyLoopActionPill(
                            label = "Open Reference",
                            icon = Icons.AutoMirrored.Rounded.MenuBook,
                            containerColor = MaterialTheme.colorScheme.secondaryContainer,
                            contentColor = MaterialTheme.colorScheme.onSecondaryContainer,
                            borderColor = MaterialTheme.colorScheme.secondary.copy(alpha = 0.25f),
                            onClick = onOpenWikiReference,
                            modifier = Modifier
                                .weight(1f)
                                .testTag("planned_topic_open_reference"),
                        )
                    }
                    if (matchedCardIds.isNotEmpty()) {
                        StudyLoopActionPill(
                            label = "Cards (${matchedCardIds.size})",
                            icon = Icons.Rounded.Style,
                            containerColor = MaterialTheme.colorScheme.primaryContainer,
                            contentColor = MaterialTheme.colorScheme.onPrimaryContainer,
                            borderColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.28f),
                            onClick = { onStudyCards(matchedCardIds) },
                            modifier = Modifier
                                .weight(1f)
                                .testTag("planned_topic_study_cards"),
                        )
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NoteReaderScreen(
    state: NoteReaderState,
    settings: AppSettings,
    isPackDone: Boolean,
    savedSections: List<SavedNoteSection>,
    resolveWikilink: (String) -> Boolean,
    onOpenWikilink: (String) -> Unit,
    onSaveNotePosition: (String, Float) -> Unit,
    onTogglePackDone: (String) -> Unit,
    onToggleSavedSection: (path: String, heading: String, noteTitle: String) -> Unit,
    onBack: () -> Unit,
    onSetFontStep: (Int) -> Unit,
    onSetSerif: (Boolean) -> Unit,
    onStartStudyLoopCards: () -> Unit = {},
    onStartStudyLoopDrill: () -> Unit = {},
    figureLoader: (suspend (folder: String, file: String, reqWidthPx: Int) -> FigureLoadResult)? = null,
    figureZoomLoader: (suspend (file: File, maxWidthPx: Int) -> Bitmap?)? = null,
) {
    BackHandler(onBack = onBack)
    val extras = QBankTheme.extras
    val scope = rememberCoroutineScope()
    val readerController = rememberKaTeXReaderController()
    var showToc by remember { mutableStateOf(false) }
    var showTextPrefs by remember { mutableStateOf(false) }
    var showFormulaSheet by remember(state.meta?.path) { mutableStateOf(false) }
    var progress by remember(state.meta?.path) { mutableFloatStateOf(state.initialScrollFraction.coerceIn(0f, 1f)) }
    var currentHeading by remember(state.meta?.path) {
        mutableStateOf(state.headings.firstOrNull()?.title.orEmpty())
    }
    var savePositionJob by remember { mutableStateOf<Job?>(null) }
    var activeZoomFigure by remember { mutableStateOf<Triple<Bitmap, File, String>?>(null) }

    val fontSizes = listOf(14.5f, 15.5f, 17f, 19f, 21f)
    val activeFontSp = fontSizes.getOrElse(settings.readerFontStep) { 17f }

    val currentPath = state.meta?.path.orEmpty()
    val currentSectionKey = remember(currentPath, currentHeading) {
        if (currentHeading.isNotBlank()) "$currentPath#$currentHeading" else currentPath
    }
    val isSectionSaved = remember(savedSections, currentSectionKey) {
        currentPath.isNotEmpty() && savedSections.any { it.key == currentSectionKey }
    }

    DisposableEffect(state.meta?.path) {
        val meta = state.meta
        onDispose {
            savePositionJob?.cancel()
            if (meta != null && !state.isLoading) {
                onSaveNotePosition(meta.path, progress)
            }
        }
    }

    Scaffold(
        topBar = {
            Column {
                TopAppBar(
                    title = {
                        Column {
                            Text(
                                text = state.meta?.title ?: "Note",
                                style = MaterialTheme.typography.titleMedium,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                            )
                            state.meta?.let {
                                val sub = it.subject.ifBlank { it.boardGroup }
                                if (sub.isNotBlank()) {
                                    Text(
                                        text = sub,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis,
                                    )
                                }
                            }
                        }
                    },
                    navigationIcon = {
                        IconButton(onClick = onBack, modifier = Modifier.testTag("reader_back_button")) {
                            Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Back")
                        }
                    },
                    actions = {
                        state.meta?.let { meta ->
                            IconButton(
                                onClick = { onToggleSavedSection(meta.path, currentHeading, meta.title) },
                                modifier = Modifier.testTag("reader_save_section_button"),
                            ) {
                                Icon(
                                    imageVector = if (isSectionSaved) Icons.Rounded.Star else Icons.Outlined.StarOutline,
                                    contentDescription = if (isSectionSaved) "Remove saved section" else "Save this section",
                                    tint = if (isSectionSaved) extras.warn else MaterialTheme.colorScheme.onSurface,
                                )
                            }
                        }
                        if (state.headings.isNotEmpty()) {
                            IconButton(
                                onClick = { showToc = true },
                                modifier = Modifier.testTag("reader_toc_button"),
                            ) {
                                Icon(Icons.Outlined.Toc, contentDescription = "Table of contents")
                            }
                        }
                        IconButton(
                            onClick = { showTextPrefs = true },
                            modifier = Modifier.testTag("reader_text_settings_button"),
                        ) {
                            Icon(Icons.Outlined.FormatSize, contentDescription = "Reading settings")
                        }
                    },
                    colors = QBankDefaults.topAppBarColors(),
                )
                LinearProgressIndicator(
                    progress = { progress },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(3.dp),
                    color = MaterialTheme.colorScheme.primary,
                    trackColor = MaterialTheme.colorScheme.surfaceContainerHigh,
                )
            }
        },
        bottomBar = {
            val loop = state.studyLoop
            if (!state.isLoading && loop.hasAnyAction) {
                Surface(
                    color = extras.frostedBar,
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Column(modifier = Modifier.fillMaxWidth()) {
                        HorizontalDivider(color = extras.glassBorder)
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .navigationBarsPadding()
                                .padding(horizontal = 12.dp, vertical = 8.dp),
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            if (loop.totalMatchedCards > 0) {
                                StudyLoopActionPill(
                                    label = "Cards (${loop.totalMatchedCards})",
                                    icon = Icons.Rounded.Style,
                                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                                    contentColor = MaterialTheme.colorScheme.onPrimaryContainer,
                                    borderColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.28f),
                                    onClick = onStartStudyLoopCards,
                                    modifier = Modifier
                                        .weight(1f)
                                        .testTag("reader_study_loop_cards"),
                                )
                            }
                            if (loop.companionDrill != null) {
                                StudyLoopActionPill(
                                    label = "Drill",
                                    icon = Icons.Rounded.Calculate,
                                    containerColor = MaterialTheme.colorScheme.secondaryContainer,
                                    contentColor = MaterialTheme.colorScheme.onSecondaryContainer,
                                    borderColor = MaterialTheme.colorScheme.secondary.copy(alpha = 0.25f),
                                    onClick = onStartStudyLoopDrill,
                                    modifier = Modifier
                                        .weight(1f)
                                        .testTag("reader_study_loop_drill"),
                                )
                            }
                            if (loop.formulas.isNotEmpty()) {
                                StudyLoopActionPill(
                                    label = "Formulas (${loop.formulas.size})",
                                    icon = Icons.Rounded.Functions,
                                    containerColor = MaterialTheme.colorScheme.surfaceContainerHigh,
                                    contentColor = MaterialTheme.colorScheme.onSurface,
                                    borderColor = extras.glassBorder,
                                    onClick = { showFormulaSheet = true },
                                    modifier = Modifier
                                        .weight(1f)
                                        .testTag("reader_study_loop_formulas"),
                                )
                            }
                        }
                    }
                }
            }
        },
        containerColor = MaterialTheme.colorScheme.surface,
    ) { innerPadding ->
        if (state.isLoading) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding),
                contentAlignment = Alignment.Center,
            ) {
                CircularProgressIndicator()
            }
        } else {
            val meta = state.meta
            val showDone = meta != null && (meta.type == "pack" || meta.type == "lecture" || meta.type == "reviewer")
            KaTeXArticleReaderView(
                notePath = currentPath,
                markdown = state.body,
                fontSizeSp = activeFontSp,
                useSerif = settings.readerSerif,
                boardGroup = "",
                yearLabel = "",
                showDoneCard = showDone,
                isPackDone = isPackDone,
                initialScrollFraction = state.initialScrollFraction,
                targetHeading = state.targetHeading,
                noteFolder = meta?.folder.orEmpty(),
                resolveLink = resolveWikilink,
                onLinkClick = onOpenWikilink,
                onOpenFigure = { file, caption ->
                    val loader = figureLoader ?: return@KaTeXArticleReaderView
                    val folder = meta?.folder.orEmpty()
                    scope.launch {
                        val res = loader(folder, file, 1400)
                        if (res is FigureLoadResult.Loaded) {
                            activeZoomFigure = Triple(res.bitmap, res.cachedFile, caption)
                        }
                    }
                },
                onScrollChanged = { frac, heading ->
                    progress = frac
                    if (heading.isNotBlank()) currentHeading = heading
                    if (meta != null) {
                        savePositionJob?.cancel()
                        savePositionJob = scope.launch {
                            delay(400L)
                            onSaveNotePosition(meta.path, frac)
                        }
                    }
                },
                onTogglePackDone = {
                    if (meta != null) onTogglePackDone(meta.path)
                },
                controller = readerController,
                figureLoader = figureLoader,
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding),
            )
        }
    }

    activeZoomFigure?.let { (bmp, cachedFile, caption) ->
        FigureFullscreenViewer(
            initialBitmap = bmp,
            cachedFile = cachedFile,
            caption = caption,
            figureZoomLoader = figureZoomLoader,
            onDismiss = { activeZoomFigure = null },
        )
    }

    if (showToc) {
        ModalBottomSheet(
            onDismissRequest = { showToc = false },
            containerColor = MaterialTheme.colorScheme.surfaceContainerLow,
            shape = QBankTheme.shapes.bottomSheet,
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 20.dp)
                    .padding(bottom = 28.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                Text("Table of Contents", style = MaterialTheme.typography.titleLarge)
                Spacer(Modifier.height(4.dp))
                state.headings.forEachIndexed { idx, h ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable {
                                showToc = false
                                readerController.scrollToHeading(idx, WikiLinks.normalizeHeadingKey(h.title))
                            }
                            .heightIn(min = 48.dp)
                            .padding(start = ((h.level - 1) * 14).dp, top = 8.dp, bottom = 8.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Text(
                            text = h.title,
                            style = if (h.level == 1) MaterialTheme.typography.titleSmall else MaterialTheme.typography.bodyMedium,
                            color = if (h.level == 1) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurface,
                        )
                    }
                }
            }
        }
    }

    if (showTextPrefs) {
        ModalBottomSheet(
            onDismissRequest = { showTextPrefs = false },
            containerColor = MaterialTheme.colorScheme.surfaceContainerLow,
            shape = QBankTheme.shapes.bottomSheet,
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp)
                    .padding(bottom = 28.dp),
                verticalArrangement = Arrangement.spacedBy(18.dp),
            ) {
                Text("Display", style = MaterialTheme.typography.titleLarge)
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("TEXT SIZE", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    SingleChoiceSegmentedButtonRow(modifier = Modifier.fillMaxWidth()) {
                        listOf("XS", "S", "M", "L", "XL").forEachIndexed { idx, label ->
                            SegmentedButton(
                                selected = settings.readerFontStep == idx,
                                onClick = { onSetFontStep(idx) },
                                shape = SegmentedButtonDefaults.itemShape(index = idx, count = 5),
                            ) {
                                Text(label)
                            }
                        }
                    }
                }
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("TYPEFACE", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    SingleChoiceSegmentedButtonRow(modifier = Modifier.fillMaxWidth()) {
                        SegmentedButton(
                            selected = !settings.readerSerif,
                            onClick = { onSetSerif(false) },
                            shape = SegmentedButtonDefaults.itemShape(index = 0, count = 2),
                        ) { Text("Sans") }
                        SegmentedButton(
                            selected = settings.readerSerif,
                            onClick = { onSetSerif(true) },
                            shape = SegmentedButtonDefaults.itemShape(index = 1, count = 2),
                        ) { Text("Serif") }
                    }
                }
            }
        }
    }

    if (showFormulaSheet) {
        val formulas = state.studyLoop.formulas
        val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
        ModalBottomSheet(
            onDismissRequest = { showFormulaSheet = false },
            sheetState = sheetState,
            containerColor = MaterialTheme.colorScheme.surfaceContainerLow,
            shape = QBankTheme.shapes.bottomSheet,
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp)
                    .padding(bottom = 28.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween,
                ) {
                    Text("Formulas", style = MaterialTheme.typography.titleLarge)
                    Text(
                        text = "${formulas.size} ${if (formulas.size == 1) "equation" else "equations"}",
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
                if (formulas.isEmpty()) {
                    Text(
                        text = "No equations extracted from this note.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                } else {
                    LazyColumn(
                        modifier = Modifier
                            .fillMaxWidth()
                            .heightIn(max = 480.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp),
                    ) {
                        items(
                            items = formulas,
                            key = { "${it.name}|${it.tex.hashCode()}" },
                        ) { entry ->
                            Surface(
                                shape = MaterialTheme.shapes.medium,
                                color = MaterialTheme.colorScheme.surfaceContainer,
                                border = BorderStroke(1.dp, extras.glassBorder),
                                modifier = Modifier.fillMaxWidth(),
                            ) {
                                Column(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(horizontal = 14.dp, vertical = 12.dp),
                                    verticalArrangement = Arrangement.spacedBy(4.dp),
                                ) {
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                    ) {
                                        Text(
                                            text = entry.name.ifBlank { "Equation" },
                                            style = MaterialTheme.typography.labelLarge,
                                            color = MaterialTheme.colorScheme.primary,
                                            maxLines = 2,
                                            overflow = TextOverflow.Ellipsis,
                                            modifier = Modifier.weight(1f),
                                        )
                                        if (entry.source.isNotBlank()) {
                                            Spacer(Modifier.width(8.dp))
                                            Text(
                                                text = entry.source,
                                                style = MaterialTheme.typography.labelSmall,
                                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                                maxLines = 1,
                                            )
                                        }
                                    }
                                    KaTeXFormulaBlock(
                                        tex = entry.tex,
                                        fontSizeSp = 15.5f,
                                        containerColor = MaterialTheme.colorScheme.surfaceContainer,
                                        contentColor = MaterialTheme.colorScheme.onSurface,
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

@Composable
private fun StudyLoopActionPill(
    label: String,
    icon: ImageVector,
    containerColor: Color,
    contentColor: Color,
    borderColor: Color,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Surface(
        onClick = onClick,
        shape = CircleShape,
        color = containerColor,
        contentColor = contentColor,
        border = BorderStroke(1.dp, borderColor),
        modifier = modifier
            .heightIn(min = 44.dp)
            .minimumInteractiveComponentSize(),
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 9.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center,
        ) {
            Icon(
                imageVector = icon,
                contentDescription = label,
                modifier = Modifier.size(16.dp),
            )
            Spacer(Modifier.width(6.dp))
            Text(
                text = label,
                style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.SemiBold),
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
        }
    }
}
