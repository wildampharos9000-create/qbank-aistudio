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
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.automirrored.rounded.MenuBook
import androidx.compose.material.icons.outlined.CheckCircle
import androidx.compose.material.icons.outlined.Delete
import androidx.compose.material.icons.outlined.Description
import androidx.compose.material.icons.outlined.FormatSize
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material.icons.outlined.StarOutline
import androidx.compose.material.icons.outlined.Toc
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.ExpandLess
import androidx.compose.material.icons.rounded.ExpandMore
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.data.repository.FigureLoadResult
import com.example.domain.AppSettings
import com.example.domain.LibraryGrouping
import com.example.domain.PrimerNoteMeta
import com.example.domain.SavedNoteSection
import com.example.domain.StudyMode
import com.example.domain.WikiLinks
import com.example.ui.components.ContinueReadingCard
import com.example.ui.components.EmptyStateBlock
import com.example.ui.components.MarkdownArticleView
import com.example.ui.components.QBankButton
import com.example.ui.components.QBankButtonVariant
import com.example.ui.components.StatusPill
import com.example.ui.theme.QBankDefaults
import com.example.ui.theme.QBankTheme
import com.example.viewmodel.NoteReaderState
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.drop
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import kotlinx.coroutines.withTimeoutOrNull
import java.io.File

@OptIn(ExperimentalMaterial3Api::class, ExperimentalFoundationApi::class)
@Composable
fun LibraryScreen(
    studyMode: StudyMode,
    notes: List<PrimerNoteMeta>,
    lastNotePath: String,
    notePositions: Map<String, Float>,
    savedSections: List<SavedNoteSection>,
    contentPadding: PaddingValues,
    onOpenNote: (PrimerNoteMeta, String?) -> Unit,
    onRemoveSavedSection: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    var query by remember(studyMode) { mutableStateOf("") }
    var selectedGroup by remember(studyMode) { mutableStateOf<String?>(null) }
    var showSavedSectionsSheet by remember { mutableStateOf(false) }

    val libraryNotes = remember(notes) {
        LibraryGrouping.filterLibraryNotes(LibraryGrouping.backfillMissingSemesters(notes))
    }

    val continueNote = remember(libraryNotes, lastNotePath, notePositions) {
        if (lastNotePath.isNotBlank()) {
            libraryNotes.firstOrNull { it.path == lastNotePath }
        } else {
            null
        } ?: libraryNotes.firstOrNull { (notePositions[it.path] ?: 0f) > 0.01f }
    }

    val extras = QBankTheme.extras
    val groups = listOf("MESL", "PIPE", "MDSP", "Other")
    val availableGroups = remember(libraryNotes) {
        groups.filter { grp -> libraryNotes.any { it.boardGroup.equals(grp, ignoreCase = true) } }
    }
    val filtered = remember(libraryNotes, query, selectedGroup) {
        val q = query.trim().lowercase()
        libraryNotes.filter { n ->
            val grpOk = selectedGroup == null || n.boardGroup.equals(selectedGroup, ignoreCase = true)
            val yearLabel = LibraryGrouping.extractYearLabel(n.semester)
            val qOk = q.isEmpty() || n.title.lowercase().contains(q) || n.subject.lowercase().contains(q) ||
                yearLabel.lowercase().contains(q)
            grpOk && qOk
        }
    }
    // Group by 1st–4th Year, then by subject folder (with Course Overviews in their subject folder).
    val yearGroups = remember(libraryNotes, filtered) {
        LibraryGrouping.groupByYear(allNotes = libraryNotes, filteredNotes = filtered)
    }
    val autoExpandAll = query.isNotBlank() || selectedGroup != null
    var expandedYears by rememberSaveable { mutableStateOf(setOf("1st Year")) }
    var expandedCourses by rememberSaveable { mutableStateOf(setOf<String>()) }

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
        if (query.isBlank() && selectedGroup == null && continueNote != null) {
            item(key = "library_continue_reading") {
                val frac = notePositions[continueNote.path] ?: 0f
                val pct = (frac * 100f).toInt().coerceIn(0, 100)
                ContinueReadingCard(
                    kicker = "Continue reading",
                    title = continueNote.title,
                    subtitle = listOf(continueNote.boardGroup, continueNote.subject)
                        .filter { it.isNotBlank() }
                        .joinToString(" · "),
                    progressFraction = if (frac > 0.01f) frac else null,
                    progressLabel = if (pct > 0) "$pct% read" else null,
                    onClick = { onOpenNote(continueNote, null) },
                    testTagName = "library_continue_reading_card",
                )
            }
        }

        item(key = "library_search") {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                OutlinedTextField(
                    value = query,
                    onValueChange = { query = it },
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("library_search_input"),
                    placeholder = { Text("Filter ${libraryNotes.size} ${studyMode.code} reading packs & notes…") },
                    leadingIcon = { Icon(Icons.Outlined.Search, contentDescription = "Filter notes") },
                    trailingIcon = {
                        if (query.isNotEmpty()) {
                            IconButton(onClick = { query = "" }) {
                                Icon(Icons.Rounded.Close, contentDescription = "Clear filter")
                            }
                        }
                    },
                    singleLine = true,
                    shape = QBankTheme.shapes.pill,
                    colors = QBankDefaults.searchFieldColors(),
                )
                if (availableGroups.size > 1) {
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        item {
                            val isAll = selectedGroup == null
                            FilterChip(
                                selected = isAll,
                                onClick = { selectedGroup = null },
                                label = { Text("All (${libraryNotes.size})") },
                                shape = QBankTheme.shapes.pill,
                                colors = QBankDefaults.filterChipColors(),
                                border = QBankDefaults.filterChipBorder(isAll),
                            )
                        }
                        items(availableGroups) { grp ->
                            val count = libraryNotes.count { it.boardGroup.equals(grp, ignoreCase = true) }
                            val isSel = selectedGroup == grp
                            FilterChip(
                                selected = isSel,
                                onClick = { selectedGroup = if (isSel) null else grp },
                                label = { Text("$grp ($count)") },
                                shape = QBankTheme.shapes.pill,
                                colors = QBankDefaults.filterChipColors(),
                                border = QBankDefaults.filterChipBorder(isSel),
                            )
                        }
                    }
                }
            }
        }

        // Saved sections row (Phase 6)
        item(key = "library_saved_sections") {
            Surface(
                onClick = { showSavedSectionsSheet = true },
                shape = MaterialTheme.shapes.large,
                color = MaterialTheme.colorScheme.surfaceContainerLow,
                border = BorderStroke(1.dp, extras.glassBorder),
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("library_saved_sections_row"),
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(min = 56.dp)
                        .padding(horizontal = 16.dp, vertical = 12.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Star,
                        contentDescription = "Saved sections",
                        tint = QBankTheme.extras.warn,
                        modifier = Modifier.size(22.dp),
                    )
                    Column(modifier = Modifier.weight(1f)) {
                        Text("Saved sections", style = MaterialTheme.typography.titleSmall)
                        Text(
                            text = if (savedSections.isEmpty()) {
                                "Tap the star inside any note to save a section"
                            } else {
                                "${savedSections.size} starred section${if (savedSections.size == 1) "" else "s"}"
                            },
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                        )
                    }
                    if (savedSections.isNotEmpty()) {
                        StatusPill(
                            text = "${savedSections.size}",
                            containerColor = MaterialTheme.colorScheme.primaryContainer,
                            contentColor = MaterialTheme.colorScheme.onPrimaryContainer,
                        )
                    }
                    Icon(
                        imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                        contentDescription = "Open saved sections",
                        tint = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.size(18.dp),
                    )
                }
            }
        }

        if (yearGroups.isEmpty()) {
            item(key = "empty") {
                EmptyStateBlock(
                    icon = Icons.AutoMirrored.Rounded.MenuBook,
                    title = "No matching notes",
                    subtitle = "Try clearing the filter or searching another Mechanical Engineering subject.",
                )
            }
        } else {
            yearGroups.forEach { group ->
                item(key = "year_${group.yearLabel}") {
                    val isYearOpen = autoExpandAll || group.yearLabel in expandedYears
                    LibraryYearAccordion(
                        year = group.yearLabel,
                        courses = group.courses,
                        expanded = isYearOpen,
                        autoExpandCourses = autoExpandAll,
                        expandedCourses = expandedCourses,
                        notePositions = notePositions,
                        onToggleYear = {
                            expandedYears = if (group.yearLabel in expandedYears) {
                                expandedYears - group.yearLabel
                            } else {
                                expandedYears + group.yearLabel
                            }
                        },
                        onToggleCourse = { key ->
                            expandedCourses = if (key in expandedCourses) {
                                expandedCourses - key
                            } else {
                                expandedCourses + key
                            }
                        },
                        onOpenNote = { meta -> onOpenNote(meta, null) },
                    )
                }
            }
        }
    }

    if (showSavedSectionsSheet) {
        val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
        ModalBottomSheet(
            onDismissRequest = { showSavedSectionsSheet = false },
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
                        text = "No saved sections yet. While reading any note, tap the star icon in the top bar to save the section you are on.",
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
                                                showSavedSectionsSheet = false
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
private fun LibraryYearAccordion(
    year: String,
    courses: List<LibraryGrouping.CourseGroup>,
    expanded: Boolean,
    autoExpandCourses: Boolean,
    expandedCourses: Set<String>,
    notePositions: Map<String, Float>,
    onToggleYear: () -> Unit,
    onToggleCourse: (String) -> Unit,
    onOpenNote: (PrimerNoteMeta) -> Unit,
) {
    val extras = QBankTheme.extras
    val packCount = remember(courses) { courses.sumOf { c -> c.notes.count { it.type == "pack" } } }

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
                    .clickable(onClick = onToggleYear)
                    .heightIn(min = 58.dp)
                    .padding(horizontal = 16.dp, vertical = 14.dp)
                    .testTag("library_year_${year.lowercase().replace(Regex("[^a-z0-9]+"), "_")}"),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                    Text(
                        text = year,
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onSurface,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                    Text(
                        text = "${courses.size} course${if (courses.size == 1) "" else "s"}" +
                            if (packCount > 0) " · $packCount reading pack${if (packCount == 1) "" else "s"}" else "",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
                Icon(
                    imageVector = if (expanded) Icons.Rounded.ExpandLess else Icons.Rounded.ExpandMore,
                    contentDescription = if (expanded) "Collapse $year" else "Expand $year",
                    tint = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }

            AnimatedVisibility(visible = expanded) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(start = 10.dp, end = 10.dp, bottom = 12.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    courses.forEach { courseGroup ->
                        val course = courseGroup.subject
                        val courseNotes = courseGroup.notes
                        val courseKey = "$year|$course"
                        val isCourseOpen = autoExpandCourses || courseKey in expandedCourses
                        val grp = courseNotes.firstOrNull { it.boardGroup.isNotBlank() }?.boardGroup.orEmpty()
                        val cPacks = courseNotes.count { it.type == "pack" }

                        Surface(
                            shape = RoundedCornerShape(16.dp),
                            color = MaterialTheme.colorScheme.surfaceContainerHigh,
                            border = BorderStroke(1.dp, extras.glassBorder),
                            modifier = Modifier.fillMaxWidth(),
                        ) {
                            Column(modifier = Modifier.fillMaxWidth()) {
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .clickable { onToggleCourse(courseKey) }
                                        .heightIn(min = 52.dp)
                                        .padding(horizontal = 14.dp, vertical = 10.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                                ) {
                                    Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                                        Text(
                                            text = course,
                                            style = MaterialTheme.typography.titleSmall,
                                            color = MaterialTheme.colorScheme.onSurface,
                                            maxLines = 2,
                                            overflow = TextOverflow.Ellipsis,
                                        )
                                        Text(
                                            text = if (cPacks > 0) "$cPacks pack${if (cPacks == 1) "" else "s"} · ${courseNotes.size} notes"
                                            else "${courseNotes.size} note${if (courseNotes.size == 1) "" else "s"}",
                                            style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                                        )
                                    }
                                    if (grp.isNotBlank()) {
                                        StatusPill(
                                            text = grp,
                                            containerColor = MaterialTheme.colorScheme.primaryContainer,
                                            contentColor = MaterialTheme.colorScheme.onPrimaryContainer,
                                        )
                                    }
                                    Icon(
                                        imageVector = if (isCourseOpen) Icons.Rounded.ExpandLess else Icons.Rounded.ExpandMore,
                                        contentDescription = if (isCourseOpen) "Collapse $course" else "Expand $course",
                                        tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                        modifier = Modifier.size(20.dp),
                                    )
                                }

                                AnimatedVisibility(visible = isCourseOpen) {
                                    Column(modifier = Modifier.fillMaxWidth()) {
                                        HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f))
                                        LibraryNotesBlock(
                                            notes = courseNotes,
                                            notePositions = notePositions,
                                            onOpenNote = onOpenNote,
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
private fun LibraryNotesBlock(
    notes: List<PrimerNoteMeta>,
    notePositions: Map<String, Float>,
    onOpenNote: (PrimerNoteMeta) -> Unit,
) {
    Column(modifier = Modifier.fillMaxWidth()) {
        notes.forEachIndexed { idx, note ->
            val progressFrac = notePositions[note.path]?.coerceIn(0f, 1f)
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { onOpenNote(note) }
                    .heightIn(min = 54.dp)
                    .padding(horizontal = 14.dp, vertical = 10.dp)
                    .testTag("library_note_${note.path.hashCode()}"),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                Icon(
                    imageVector = if (note.type == "pack") Icons.AutoMirrored.Rounded.MenuBook else Icons.Outlined.Description,
                    contentDescription = null,
                    tint = if (note.type == "pack") MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.size(20.dp),
                )
                Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text(
                        text = note.title,
                        style = MaterialTheme.typography.titleSmall,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis,
                    )
                    val sub = when (note.type) {
                        "pack" -> {
                            val pct = progressFrac?.let { (it * 100f).toInt() } ?: 0
                            if (pct > 0) "Reading pack · $pct% read" else "Reading pack"
                        }
                        "overview" -> "Course overview"
                        else -> ""
                    }
                    if (sub.isNotBlank()) {
                        Text(
                            text = sub,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                        )
                    }
                    if (progressFrac != null && progressFrac > 0.01f) {
                        LinearProgressIndicator(
                            progress = { progressFrac },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(4.dp)
                                .clip(CircleShape),
                            color = MaterialTheme.colorScheme.primary,
                            trackColor = MaterialTheme.colorScheme.surfaceContainerHighest,
                        )
                    }
                }
                Icon(
                    imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                    contentDescription = "Read note",
                    tint = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.size(18.dp),
                )
            }
            if (idx < notes.lastIndex) {
                HorizontalDivider(
                    modifier = Modifier.padding(horizontal = 14.dp),
                    color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.45f),
                )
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
    figureLoader: (suspend (folder: String, file: String, reqWidthPx: Int) -> FigureLoadResult)? = null,
    figureZoomLoader: (suspend (file: File, maxWidthPx: Int) -> Bitmap?)? = null,
) {
    BackHandler(onBack = onBack)
    val extras = QBankTheme.extras
    val scrollState = rememberScrollState()
    val scope = rememberCoroutineScope()
    var showToc by remember { mutableStateOf(false) }
    var showTextPrefs by remember { mutableStateOf(false) }

    val fontSizes = listOf(14.5f, 15.5f, 17f, 19f, 21f)
    val activeFontSp = fontSizes.getOrElse(settings.readerFontStep) { 17f }
    val progress = if (scrollState.maxValue > 0) {
        (scrollState.value.toFloat() / scrollState.maxValue.toFloat()).coerceIn(0f, 1f)
    } else 0f

    val totalLines = remember(state.body) { maxOf(1, state.body.lines().size) }
    val currentHeading by remember(state.headings, totalLines) {
        derivedStateOf {
            if (state.headings.isEmpty()) ""
            else {
                val frac = if (scrollState.maxValue > 0) {
                    (scrollState.value.toFloat() / scrollState.maxValue.toFloat()).coerceIn(0f, 1f)
                } else 0f
                state.headings.lastOrNull { h ->
                    (h.lineIndex.toFloat() / totalLines.toFloat()) <= frac + 0.03f
                }?.title ?: state.headings.first().title
            }
        }
    }

    val currentPath = state.meta?.path.orEmpty()
    val currentSectionKey = remember(currentPath, currentHeading) {
        if (currentHeading.isNotBlank()) "$currentPath#$currentHeading" else currentPath
    }
    val isSectionSaved = remember(savedSections, currentSectionKey) {
        currentPath.isNotEmpty() && savedSections.any { it.key == currentSectionKey }
    }

    // Restore scroll position or jump to a targeted #Heading once content is measured.
    LaunchedEffect(state.meta?.path, state.isLoading, state.targetHeading) {
        if (state.isLoading || state.meta == null) return@LaunchedEffect
        val maxVal = withTimeoutOrNull(1500L) {
            snapshotFlow { scrollState.maxValue }.first { it > 0 }
        } ?: scrollState.maxValue
        if (maxVal <= 0) return@LaunchedEffect

        val target = state.targetHeading?.trim().orEmpty()
        if (target.isNotEmpty()) {
            val targetKey = WikiLinks.normalizeHeadingKey(target)
            val matchedHeading = state.headings.firstOrNull {
                WikiLinks.normalizeHeadingKey(it.title) == targetKey
            } ?: state.headings.firstOrNull {
                val hKey = WikiLinks.normalizeHeadingKey(it.title)
                hKey.contains(targetKey) || targetKey.contains(hKey)
            }
            if (matchedHeading != null) {
                val ratio = (matchedHeading.lineIndex.toFloat() / totalLines.toFloat()).coerceIn(0f, 1f)
                scrollState.scrollTo((maxVal * ratio).toInt())
            } else {
                scrollState.scrollTo(0)
            }
        } else if (state.initialScrollFraction > 0.01f) {
            scrollState.scrollTo((maxVal * state.initialScrollFraction).toInt())
        } else {
            scrollState.scrollTo(0)
        }
    }

    // Debounced save of reading position per note path.
    LaunchedEffect(state.meta?.path, state.isLoading) {
        val meta = state.meta ?: return@LaunchedEffect
        if (state.isLoading) return@LaunchedEffect
        snapshotFlow {
            if (scrollState.maxValue > 0) {
                (scrollState.value.toFloat() / scrollState.maxValue.toFloat()).coerceIn(0f, 1f)
            } else -1f
        }.drop(1).collectLatest { frac ->
            if (frac >= 0f) {
                delay(400L)
                onSaveNotePosition(meta.path, frac)
            }
        }
    }

    DisposableEffect(state.meta?.path) {
        val meta = state.meta
        onDispose {
            if (meta != null && !state.isLoading && scrollState.maxValue > 0) {
                val frac = (scrollState.value.toFloat() / scrollState.maxValue.toFloat()).coerceIn(0f, 1f)
                onSaveNotePosition(meta.path, frac)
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
                                Text(
                                    text = "${it.boardGroup} · ${it.subject}",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis,
                                )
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
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(scrollState)
                    .padding(innerPadding)
                    .padding(horizontal = 20.dp, vertical = 18.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                state.meta?.let { meta ->
                    val yearLabel = LibraryGrouping.extractYearLabel(meta.semester)
                    if (meta.boardGroup.isNotBlank() || yearLabel.isNotBlank()) {
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            if (meta.boardGroup.isNotBlank()) {
                                StatusPill(
                                    text = meta.boardGroup,
                                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                                    contentColor = MaterialTheme.colorScheme.onPrimaryContainer,
                                )
                            }
                            if (yearLabel.isNotBlank()) {
                                StatusPill(
                                    text = yearLabel,
                                    containerColor = MaterialTheme.colorScheme.surfaceContainerHigh,
                                    contentColor = MaterialTheme.colorScheme.onSurfaceVariant,
                                )
                            }
                        }
                    }
                }
                MarkdownArticleView(
                    markdown = state.body,
                    fontSizeSp = activeFontSp,
                    useSerif = settings.readerSerif,
                    resolveLink = resolveWikilink,
                    onLinkClick = onOpenWikilink,
                    noteFolder = state.meta?.folder.orEmpty(),
                    figureLoader = figureLoader,
                    figureZoomLoader = figureZoomLoader,
                )

                // Reading pack completion toggle at the end of a pack (Fix 5)
                state.meta?.takeIf { it.type == "pack" || it.type == "lecture" }?.let { meta ->
                    Spacer(Modifier.height(12.dp))
                    Surface(
                        shape = MaterialTheme.shapes.large,
                        color = MaterialTheme.colorScheme.surfaceContainerLow,
                        border = BorderStroke(1.dp, extras.glassBorder),
                        modifier = Modifier.fillMaxWidth(),
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(10.dp),
                        ) {
                            Text(
                                text = if (isPackDone) "You finished this reading pack." else "Finished reading?",
                                style = MaterialTheme.typography.titleSmall,
                            )
                            QBankButton(
                                text = if (isPackDone) "Marked as done" else "Mark as done",
                                leadingIcon = if (isPackDone) Icons.Rounded.CheckCircle else Icons.Outlined.CheckCircle,
                                onClick = { onTogglePackDone(meta.path) },
                                variant = if (isPackDone) QBankButtonVariant.Secondary else QBankButtonVariant.Primary,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("reader_pack_done_button"),
                            )
                        }
                    }
                }

                Spacer(Modifier.height(48.dp))
            }
        }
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
                state.headings.forEach { h ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable {
                                showToc = false
                                val ratio = h.lineIndex.toFloat() / totalLines.toFloat()
                                scope.launch {
                                    scrollState.animateScrollTo((scrollState.maxValue * ratio).toInt())
                                }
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
                Text("Reading Display", style = MaterialTheme.typography.titleLarge)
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
                        ) { Text("Sans (DM Sans)") }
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
}
