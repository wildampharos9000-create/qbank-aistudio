package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.automirrored.rounded.MenuBook
import androidx.compose.material.icons.outlined.Description
import androidx.compose.material.icons.outlined.FormatSize
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material.icons.outlined.Toc
import androidx.compose.material.icons.rounded.Close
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
import com.example.ui.theme.QBankDefaults
import com.example.ui.theme.QBankTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.domain.AppSettings
import com.example.domain.PrimerNoteMeta
import com.example.ui.components.EmptyStateBlock
import com.example.ui.components.MarkdownArticleView
import com.example.ui.components.SectionHeader
import com.example.ui.components.StatusPill
import com.example.viewmodel.NoteReaderState
import kotlinx.coroutines.launch

@Composable
fun LibraryScreen(
    notes: List<PrimerNoteMeta>,
    contentPadding: PaddingValues,
    onOpenNote: (PrimerNoteMeta) -> Unit,
    modifier: Modifier = Modifier,
) {
    var query by remember { mutableStateOf("") }
    var selectedGroup by remember { mutableStateOf<String?>(null) }

    val groups = listOf("MESL", "PIPE", "MDSP", "Other")
    val filtered = remember(notes, query, selectedGroup) {
        val q = query.trim().lowercase()
        notes.filter { n ->
            val grpOk = selectedGroup == null || n.boardGroup.equals(selectedGroup, ignoreCase = true)
            val qOk = q.isEmpty() || n.title.lowercase().contains(q) || n.subject.lowercase().contains(q)
            grpOk && qOk
        }
    }
    // Board group -> course -> notes. The index arrives sorted (overview first, then
    // reading packs by lesson number), and groupBy keeps that order.
    val grouped = remember(filtered) {
        filtered.groupBy { if (it.folder.isBlank()) "Start here" else it.boardGroup.ifBlank { "Other" } }
            .toList()
            .sortedBy { (g, _) ->
                when (g) {
                    "Start here" -> -1
                    "MESL" -> 0
                    "PIPE" -> 1
                    "MDSP" -> 2
                    else -> 3
                }
            }
            .map { (g, list) -> g to list.groupBy { it.subject.ifBlank { "General" } }.toList() }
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
        item(key = "library_search") {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                OutlinedTextField(
                    value = query,
                    onValueChange = { query = it },
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("library_search_input"),
                    placeholder = { Text("Filter ${notes.size} reading packs & course notes…") },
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
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    item {
                        FilterChip(
                            selected = selectedGroup == null,
                            onClick = { selectedGroup = null },
                            label = { Text("All (${notes.size})") },
                            shape = QBankTheme.shapes.pill,
                            colors = QBankDefaults.filterChipColors(),
                        )
                    }
                    items(groups) { grp ->
                        val count = notes.count { it.boardGroup.equals(grp, ignoreCase = true) }
                        if (count > 0) {
                            FilterChip(
                                selected = selectedGroup == grp,
                                onClick = { selectedGroup = if (selectedGroup == grp) null else grp },
                                label = { Text("$grp ($count)") },
                                shape = QBankTheme.shapes.pill,
                                colors = QBankDefaults.filterChipColors(),
                            )
                        }
                    }
                }
            }
        }

        if (grouped.isEmpty()) {
            item(key = "empty") {
                EmptyStateBlock(
                    icon = Icons.AutoMirrored.Rounded.MenuBook,
                    title = "No matching notes",
                    subtitle = "Try clearing the filter or searching another Mechanical Engineering subject.",
                )
            }
        } else {
            grouped.forEach { (grp, courses) ->
                item(key = "grp_$grp") {
                    val packs = courses.sumOf { (_, l) -> l.count { it.type == "pack" } }
                    SectionHeader(
                        title = if (grp == "Start here") grp
                        else "$grp · ${courses.size} courses · $packs reading packs",
                    )
                }
                courses.forEach { (course, list) ->
                    item(key = "course_${grp}_$course") {
                        LibraryCourseCard(
                            course = course,
                            notes = list,
                            showHeader = grp != "Start here",
                            onOpenNote = onOpenNote,
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun LibraryCourseCard(
    course: String,
    notes: List<PrimerNoteMeta>,
    showHeader: Boolean,
    onOpenNote: (PrimerNoteMeta) -> Unit,
) {
    Surface(
        shape = MaterialTheme.shapes.large,
        color = MaterialTheme.colorScheme.surfaceContainerLow,
    ) {
        Column(modifier = Modifier.fillMaxWidth()) {
            if (showHeader) {
                Row(
                    modifier = Modifier.fillMaxWidth().padding(start = 16.dp, end = 16.dp, top = 14.dp, bottom = 4.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween,
                ) {
                    Text(course, style = MaterialTheme.typography.titleMedium, modifier = Modifier.weight(1f))
                    val packCount = notes.count { it.type == "pack" }
                    if (packCount > 0) {
                        StatusPill(
                            text = "$packCount packs",
                            containerColor = MaterialTheme.colorScheme.primaryContainer,
                            contentColor = MaterialTheme.colorScheme.onPrimaryContainer,
                        )
                    }
                }
            }
            notes.forEachIndexed { idx, note ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { onOpenNote(note) }
                        .heightIn(min = 56.dp)
                        .padding(horizontal = 16.dp, vertical = 10.dp)
                        .testTag("library_note_${note.path.hashCode()}"),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                    Icon(
                        imageVector = if (note.type == "pack") Icons.AutoMirrored.Rounded.MenuBook else Icons.Outlined.Description,
                        contentDescription = null,
                        tint = if (note.type == "pack") MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.size(22.dp),
                    )
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = note.title,
                            style = MaterialTheme.typography.titleSmall,
                            maxLines = 2,
                            overflow = TextOverflow.Ellipsis,
                        )
                        val sub = when (note.type) {
                            "pack" -> "Reading pack"
                            "overview" -> listOf("Course overview", note.semester).filter { it.isNotBlank() }.joinToString(" · ")
                            else -> note.semester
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
                        modifier = Modifier.padding(horizontal = 16.dp),
                        color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f),
                    )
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
    onBack: () -> Unit,
    onSetFontStep: (Int) -> Unit,
    onSetSerif: (Boolean) -> Unit,
    isDone: Boolean? = null,
    onSetDone: (Boolean) -> Unit = {},
) {
    BackHandler(onBack = onBack)
    val scrollState = rememberScrollState()
    val scope = rememberCoroutineScope()
    var showToc by remember { mutableStateOf(false) }
    var showTextPrefs by remember { mutableStateOf(false) }

    val fontSizes = listOf(14.5f, 15.5f, 17f, 19f, 21f)
    val activeFontSp = fontSizes.getOrElse(settings.readerFontStep) { 17f }
    val progress = if (scrollState.maxValue > 0) {
        (scrollState.value.toFloat() / scrollState.maxValue.toFloat()).coerceIn(0f, 1f)
    } else 0f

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
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        StatusPill(
                            text = meta.boardGroup,
                            containerColor = MaterialTheme.colorScheme.primaryContainer,
                            contentColor = MaterialTheme.colorScheme.onPrimaryContainer,
                        )
                        if (meta.semester.isNotBlank()) {
                            StatusPill(
                                text = meta.semester,
                                containerColor = MaterialTheme.colorScheme.surfaceContainerHigh,
                                contentColor = MaterialTheme.colorScheme.onSurfaceVariant,
                            )
                        }
                    }
                }
                MarkdownArticleView(
                    markdown = state.body,
                    fontSizeSp = activeFontSp,
                    useSerif = settings.readerSerif,
                )
                if (isDone != null) {
                    androidx.compose.material3.FilledTonalButton(
                        onClick = { onSetDone(!isDone) },
                        modifier = Modifier.fillMaxWidth().padding(top = 12.dp).testTag("reader_mark_done_button"),
                    ) {
                        Text(if (isDone) "Done ✓  (tap to undo)" else "Mark as done")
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
                    .padding(horizontal = 20.dp)
                    .padding(bottom = 28.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                Text("Table of Contents", style = MaterialTheme.typography.titleLarge)
                Spacer(Modifier.height(4.dp))
                val totalLines = maxOf(1, state.body.lines().size)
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
