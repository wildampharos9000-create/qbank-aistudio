package com.example.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.BookmarkAdd
import androidx.compose.material.icons.outlined.BookmarkRemove
import androidx.compose.material.icons.outlined.Bookmarks
import androidx.compose.material.icons.outlined.Category
import androidx.compose.material.icons.outlined.ContentCopy
import androidx.compose.material.icons.outlined.Delete
import androidx.compose.material.icons.outlined.Deselect
import androidx.compose.material.icons.outlined.FindReplace
import androidx.compose.material.icons.outlined.HelpOutline
import androidx.compose.material.icons.outlined.RestartAlt
import androidx.compose.material.icons.outlined.Schedule
import androidx.compose.material.icons.outlined.SelectAll
import androidx.compose.material.icons.outlined.Visibility
import androidx.compose.material.icons.outlined.VisibilityOff
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.Flag
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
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
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.domain.CardQuery
import com.example.domain.QuestionCard
import com.example.domain.SavedBrowserSearch
import com.example.domain.SubjectBankMeta
import com.example.domain.TopicNode
import com.example.ui.theme.AnkiFlagColors
import com.example.ui.theme.QBankDefaults
import com.example.ui.theme.QBankTheme
import com.example.viewmodel.BrowserFilterState
import java.text.NumberFormat

/**
 * Shared dialog used by CardsBrowserScreen and TopicBrowserScreen to save a fixed list of cards
 * into a custom review set (Phase 2).
 */
@Composable
fun MakeReviewSetDialog(
    cardCount: Int,
    defaultName: String,
    onDismiss: () -> Unit,
    onConfirm: (String) -> Unit,
) {
    val nf = remember { NumberFormat.getIntegerInstance() }
    var name by remember(defaultName) { mutableStateOf(defaultName) }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Make a review set") },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Text(
                    text = "Saves ${nf.format(cardCount)} cards as a review set under Review › Your Custom Sets.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
                OutlinedTextField(
                    value = name,
                    onValueChange = { name = it },
                    label = { Text("Review set name") },
                    singleLine = true,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("make_set_name_input"),
                    shape = MaterialTheme.shapes.medium,
                )
            }
        },
        confirmButton = {
            Button(
                onClick = { onConfirm(name.trim().ifEmpty { defaultName }) },
                shape = CircleShape,
                modifier = Modifier.testTag("make_set_confirm_button"),
            ) {
                Text("Save set")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text("Cancel") }
        },
    )
}

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun BrowserOptionsSheet(
    filter: BrowserFilterState,
    savedSearchCount: Int,
    onDismiss: () -> Unit,
    onOpenSavedSearches: () -> Unit,
    onOpenSearchTips: () -> Unit,
    onSetFlagFilter: (Int?) -> Unit,
    onToggleDuplicates: (Boolean) -> Unit,
    onResetAll: () -> Unit,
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
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp)
                .padding(bottom = 28.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp),
        ) {
            Text("Card Browser Options", style = MaterialTheme.typography.titleLarge)

            OptionRow(
                icon = Icons.Outlined.Bookmarks,
                title = "Saved searches",
                subtitle = if (savedSearchCount == 0) "Save filter combinations for quick reuse" else "$savedSearchCount saved",
                onClick = {
                    onDismiss()
                    onOpenSavedSearches()
                },
                testTag = "browser_opt_saved_searches",
            )

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = 54.dp)
                    .clip(MaterialTheme.shapes.small)
                    .clickable { onToggleDuplicates(!filter.duplicatesOnly) }
                    .padding(horizontal = 8.dp)
                    .testTag("browser_opt_duplicates"),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(14.dp),
            ) {
                Icon(
                    imageVector = Icons.Outlined.ContentCopy,
                    contentDescription = "Find duplicates",
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(22.dp),
                )
                Column(modifier = Modifier.weight(1f)) {
                    Text("Find duplicate questions", style = MaterialTheme.typography.titleSmall)
                    Text(
                        text = "Show cards with matching question wording side-by-side",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
                Switch(
                    checked = filter.duplicatesOnly,
                    onCheckedChange = onToggleDuplicates,
                )
            }

            OptionRow(
                icon = Icons.Outlined.HelpOutline,
                title = "Search tips & operators",
                subtitle = "Try is:due, area:\"Machine Design 1\", flag:red, prop:ivl>10",
                onClick = {
                    onDismiss()
                    onOpenSearchTips()
                },
                testTag = "browser_opt_search_tips",
            )

            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)

            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(
                    text = "FILTER BY FLAG COLOUR",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    FilterChip(
                        selected = filter.flagFilter == null,
                        onClick = { onSetFlagFilter(null) },
                        label = { Text("Any") },
                        shape = QBankTheme.shapes.pill,
                        colors = QBankDefaults.filterChipColors(),
                    )
                    FilterChip(
                        selected = filter.flagFilter == 0,
                        onClick = { onSetFlagFilter(if (filter.flagFilter == 0) null else 0) },
                        label = { Text("No flag") },
                        shape = QBankTheme.shapes.pill,
                        colors = QBankDefaults.filterChipColors(),
                    )
                    AnkiFlagColors.forEachIndexed { idx, (name, color) ->
                        val code = idx + 1
                        FilterChip(
                            selected = filter.flagFilter == code,
                            onClick = { onSetFlagFilter(if (filter.flagFilter == code) null else code) },
                            leadingIcon = {
                                Icon(
                                    imageVector = Icons.Rounded.Flag,
                                    contentDescription = null,
                                    tint = color,
                                    modifier = Modifier.size(16.dp),
                                )
                            },
                            label = { Text(name) },
                            shape = QBankTheme.shapes.pill,
                            colors = QBankDefaults.filterChipColors(),
                            modifier = Modifier.testTag("browser_flag_filter_$code"),
                        )
                    }
                }
            }

            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)

            OutlinedButton(
                onClick = {
                    onResetAll()
                    onDismiss()
                },
                shape = CircleShape,
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = 48.dp),
            ) {
                Text("Clear all filters")
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SavedSearchesSheet(
    savedSearches: List<SavedBrowserSearch>,
    currentFilter: BrowserFilterState,
    onDismiss: () -> Unit,
    onSaveCurrent: (String) -> Unit,
    onApply: (SavedBrowserSearch) -> Unit,
    onDelete: (String) -> Unit,
) {
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    var draftName by remember { mutableStateOf("") }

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
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Text("Saved Searches", style = MaterialTheme.typography.titleLarge)

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                OutlinedTextField(
                    value = draftName,
                    onValueChange = { draftName = it },
                    placeholder = { Text("Name current filter…") },
                    singleLine = true,
                    shape = MaterialTheme.shapes.medium,
                    modifier = Modifier
                        .weight(1f)
                        .testTag("saved_search_name_input"),
                )
                Button(
                    onClick = {
                        val fallback = currentFilter.query.trim().ifEmpty {
                            currentFilter.subjectArea ?: currentFilter.boardGroup ?: currentFilter.preset.label
                        }
                        onSaveCurrent(draftName.trim().ifEmpty { fallback })
                        draftName = ""
                    },
                    shape = CircleShape,
                    modifier = Modifier
                        .heightIn(min = 52.dp)
                        .testTag("saved_search_save_button"),
                ) {
                    Text("Save")
                }
            }

            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)

            if (savedSearches.isEmpty()) {
                Text(
                    text = "No saved searches yet. Set up your search box or filters, then give it a name above.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(vertical = 8.dp),
                )
            } else {
                savedSearches.forEach { entry ->
                    Surface(
                        onClick = {
                            onApply(entry)
                            onDismiss()
                        },
                        shape = MaterialTheme.shapes.medium,
                        color = MaterialTheme.colorScheme.surfaceContainer,
                        modifier = Modifier.fillMaxWidth(),
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 14.dp, vertical = 10.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                        ) {
                            Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                                Text(entry.name, style = MaterialTheme.typography.titleSmall)
                                val desc = buildList {
                                    if (entry.query.isNotBlank()) add(entry.query)
                                    if (entry.preset.name != "ALL") add(entry.preset.label)
                                    entry.subjectArea?.let { add(it) } ?: entry.boardGroup?.let { add(it) }
                                    if (entry.flagFilter != null) {
                                        val lbl = if (entry.flagFilter == 0) "No flag"
                                        else AnkiFlagColors.getOrNull(entry.flagFilter - 1)?.first ?: "Flag ${entry.flagFilter}"
                                        add(lbl)
                                    }
                                    if (entry.duplicatesOnly) add("Duplicates")
                                }.ifEmpty { listOf("All cards") }.joinToString(" · ")
                                Text(
                                    text = desc,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    maxLines = 2,
                                    overflow = TextOverflow.Ellipsis,
                                )
                            }
                            IconButton(onClick = { onDelete(entry.id) }) {
                                Icon(
                                    imageVector = Icons.Outlined.Delete,
                                    contentDescription = "Delete ${entry.name}",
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

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SearchTipsSheet(
    onDismiss: () -> Unit,
    onInsertToken: (String) -> Unit,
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
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp)
                .padding(bottom = 28.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            Text("Search Tips", style = MaterialTheme.typography.titleLarge)
            Text(
                text = "Tap any example to add it to your search. Combine terms with spaces, or prefix with - to exclude.",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
            Spacer(Modifier.height(4.dp))
            CardQuery.searchTips.forEach { tip ->
                Surface(
                    onClick = {
                        onInsertToken(tip.insertToken)
                        onDismiss()
                    },
                    shape = MaterialTheme.shapes.medium,
                    color = MaterialTheme.colorScheme.surfaceContainer,
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Column(
                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
                        verticalArrangement = Arrangement.spacedBy(2.dp),
                    ) {
                        Text(
                            text = tip.syntax,
                            style = QBankTheme.mono.codeBlock,
                            color = MaterialTheme.colorScheme.primary,
                        )
                        Text(
                            text = tip.description,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BulkFlagSheet(
    selectedCount: Int,
    onDismiss: () -> Unit,
    onSelectFlag: (Int) -> Unit,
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
            verticalArrangement = Arrangement.spacedBy(14.dp),
        ) {
            Text("Flag $selectedCount cards", style = MaterialTheme.typography.titleLarge)
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
            ) {
                AnkiFlagColors.forEachIndexed { idx, (name, color) ->
                    val code = idx + 1
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(4.dp),
                    ) {
                        Box(
                            modifier = Modifier
                                .size(44.dp)
                                .clip(CircleShape)
                                .background(color.copy(alpha = 0.22f))
                                .clickable {
                                    onSelectFlag(code)
                                    onDismiss()
                                }
                                .testTag("bulk_flag_$code"),
                            contentAlignment = Alignment.Center,
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Flag,
                                contentDescription = "$name flag",
                                tint = color,
                                modifier = Modifier.size(20.dp),
                            )
                        }
                        Text(
                            text = name.take(4),
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }
                }
            }
            OutlinedButton(
                onClick = {
                    onSelectFlag(0)
                    onDismiss()
                },
                shape = CircleShape,
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = 48.dp)
                    .testTag("bulk_flag_clear"),
            ) {
                Text("Clear flag on selected cards")
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun BulkDueDateSheet(
    selectedCount: Int,
    onDismiss: () -> Unit,
    onApply: (IntRange) -> Unit,
) {
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    var input by remember { mutableStateOf("0") }
    val parsedRange = remember(input) { CardQuery.parseDueDaysRange(input) }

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
            Text("Set due date ($selectedCount cards)", style = MaterialTheme.typography.titleLarge)
            Text(
                text = "Enter days from today (0 = today), or a range like 1-7 to spread cards evenly across those days.",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
            OutlinedTextField(
                value = input,
                onValueChange = { input = it },
                label = { Text("Days or range (e.g. 3 or 1-7)") },
                isError = input.isNotBlank() && parsedRange == null,
                singleLine = true,
                shape = MaterialTheme.shapes.medium,
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("bulk_due_input"),
            )
            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                listOf("0" to "Today", "1" to "Tomorrow", "3" to "3 days", "1-7" to "1–7 days", "30" to "30 days")
                    .forEach { (value, label) ->
                        FilterChip(
                            selected = input.trim() == value,
                            onClick = { input = value },
                            label = { Text(label) },
                            shape = QBankTheme.shapes.pill,
                            colors = QBankDefaults.filterChipColors(),
                        )
                    }
            }
            Button(
                onClick = {
                    parsedRange?.let {
                        onApply(it)
                        onDismiss()
                    }
                },
                enabled = parsedRange != null,
                shape = CircleShape,
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = 50.dp)
                    .testTag("bulk_due_confirm"),
            ) {
                Text("Schedule cards")
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BulkCardTypeSheet(
    selectedCount: Int,
    onDismiss: () -> Unit,
    onApply: (String) -> Unit,
) {
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    val options = listOf(
        "MCQ" to "Multiple choice / theory",
        "Problem Solving" to "Problem solving / computation",
        "Direct Answer" to "Direct answer / open recall",
        "" to "Not set (clear type)",
    )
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
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            Text("Change card type ($selectedCount cards)", style = MaterialTheme.typography.titleLarge)
            Text(
                text = "Saved as local card edits so you can sync or revert anytime.",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
            options.forEach { (value, label) ->
                Surface(
                    onClick = {
                        onApply(value)
                        onDismiss()
                    },
                    shape = MaterialTheme.shapes.medium,
                    color = MaterialTheme.colorScheme.surfaceContainer,
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .heightIn(min = 52.dp)
                            .padding(horizontal = 16.dp, vertical = 12.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Text(label, style = MaterialTheme.typography.titleSmall)
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun BulkMoveTopicSheet(
    selectedCount: Int,
    subjects: List<SubjectBankMeta>,
    topicTree: List<TopicNode>,
    initialArea: String,
    initialTopic: String,
    onDismiss: () -> Unit,
    onApply: (subjectArea: String, topic: String, subtopic: String, subsubtopic: String) -> Unit,
) {
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    var area by remember { mutableStateOf(initialArea) }
    var topic by remember { mutableStateOf(initialTopic) }
    var subtopic by remember { mutableStateOf("") }
    var subsubtopic by remember { mutableStateOf("") }

    val areaNode = remember(topicTree, area) {
        topicTree.firstOrNull { it.name.equals(area.trim(), ignoreCase = true) }
    }
    val topicSuggestions = remember(areaNode) {
        areaNode?.children?.map { it.name }?.take(12).orEmpty()
    }
    val subSuggestions = remember(areaNode, topic) {
        areaNode?.children?.firstOrNull { it.name.equals(topic.trim(), ignoreCase = true) }
            ?.children?.map { it.name }?.take(10).orEmpty()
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
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Text("Move $selectedCount cards", style = MaterialTheme.typography.titleLarge)
            Text(
                text = "Changes are saved in your local card edits overlay so they sync and can be reverted.",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )

            OutlinedTextField(
                value = area,
                onValueChange = { area = it },
                label = { Text("Subject area") },
                singleLine = true,
                shape = MaterialTheme.shapes.medium,
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("bulk_move_area_input"),
            )

            if (subjects.isNotEmpty()) {
                val filteredSubjects = remember(subjects, area) {
                    val q = area.trim().lowercase()
                    if (q.isEmpty()) subjects.take(8)
                    else subjects.filter { it.subject.lowercase().contains(q) }.take(8)
                }
                if (filteredSubjects.isNotEmpty()) {
                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp),
                    ) {
                        filteredSubjects.forEach { s ->
                            FilterChip(
                                selected = area.equals(s.subject, ignoreCase = true),
                                onClick = { area = s.subject },
                                label = { Text(s.subject, maxLines = 1, overflow = TextOverflow.Ellipsis) },
                                shape = QBankTheme.shapes.pill,
                                colors = QBankDefaults.filterChipColors(),
                            )
                        }
                    }
                }
            }

            OutlinedTextField(
                value = topic,
                onValueChange = { topic = it },
                label = { Text("Topic") },
                singleLine = true,
                shape = MaterialTheme.shapes.medium,
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("bulk_move_topic_input"),
            )
            if (topicSuggestions.isNotEmpty()) {
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp),
                ) {
                    topicSuggestions.forEach { t ->
                        FilterChip(
                            selected = topic.equals(t, ignoreCase = true),
                            onClick = { topic = t },
                            label = { Text(t, maxLines = 1, overflow = TextOverflow.Ellipsis) },
                            shape = QBankTheme.shapes.pill,
                            colors = QBankDefaults.filterChipColors(),
                        )
                    }
                }
            }

            OutlinedTextField(
                value = subtopic,
                onValueChange = { subtopic = it },
                label = { Text("Subtopic (optional)") },
                singleLine = true,
                shape = MaterialTheme.shapes.medium,
                modifier = Modifier.fillMaxWidth(),
            )
            if (subSuggestions.isNotEmpty()) {
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp),
                ) {
                    subSuggestions.forEach { st ->
                        FilterChip(
                            selected = subtopic.equals(st, ignoreCase = true),
                            onClick = { subtopic = st },
                            label = { Text(st, maxLines = 1, overflow = TextOverflow.Ellipsis) },
                            shape = QBankTheme.shapes.pill,
                            colors = QBankDefaults.filterChipColors(),
                        )
                    }
                }
            }

            OutlinedTextField(
                value = subsubtopic,
                onValueChange = { subsubtopic = it },
                label = { Text("Sub-subtopic (optional)") },
                singleLine = true,
                shape = MaterialTheme.shapes.medium,
                modifier = Modifier.fillMaxWidth(),
            )

            Button(
                onClick = {
                    onApply(area.trim(), topic.trim(), subtopic.trim(), subsubtopic.trim())
                    onDismiss()
                },
                enabled = area.trim().isNotEmpty(),
                shape = CircleShape,
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = 50.dp)
                    .testTag("bulk_move_confirm"),
            ) {
                Text("Move cards")
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun BulkFindReplaceSheet(
    selectedCards: List<QuestionCard>,
    onDismiss: () -> Unit,
    onApply: (find: String, replaceWith: String, scope: CardQuery.ReplaceScope, matchCase: Boolean) -> Unit,
) {
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    var find by remember { mutableStateOf("") }
    var replaceWith by remember { mutableStateOf("") }
    var scope by remember { mutableStateOf(CardQuery.ReplaceScope.ALL) }
    var matchCase by remember { mutableStateOf(false) }

    val previewCount = remember(selectedCards, find, replaceWith, scope, matchCase) {
        if (find.isEmpty()) 0
        else CardQuery.buildFindReplacePlan(selectedCards, find, replaceWith, scope, matchCase).size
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
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Text("Find and replace (${selectedCards.size} cards)", style = MaterialTheme.typography.titleLarge)
            Text(
                text = "Every replacement is saved in your local card edits overlay so you can revert it later.",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )

            OutlinedTextField(
                value = find,
                onValueChange = { find = it },
                label = { Text("Find") },
                singleLine = true,
                shape = MaterialTheme.shapes.medium,
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("bulk_find_input"),
            )
            OutlinedTextField(
                value = replaceWith,
                onValueChange = { replaceWith = it },
                label = { Text("Replace with") },
                singleLine = true,
                shape = MaterialTheme.shapes.medium,
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("bulk_replace_input"),
            )

            Text(
                text = "WHERE TO SEARCH",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                CardQuery.ReplaceScope.entries.forEach { sc ->
                    FilterChip(
                        selected = scope == sc,
                        onClick = { scope = sc },
                        label = { Text(sc.label) },
                        shape = QBankTheme.shapes.pill,
                        colors = QBankDefaults.filterChipColors(),
                    )
                }
            }

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = 48.dp)
                    .clickable { matchCase = !matchCase },
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text("Match capital letters", style = MaterialTheme.typography.bodyMedium)
                Switch(checked = matchCase, onCheckedChange = { matchCase = it })
            }

            if (find.isNotEmpty()) {
                Text(
                    text = if (previewCount == 0) "No matches in the selected cards."
                    else "Will update $previewCount of ${selectedCards.size} selected cards.",
                    style = MaterialTheme.typography.labelMedium,
                    color = if (previewCount > 0) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }

            Button(
                onClick = {
                    onApply(find, replaceWith, scope, matchCase)
                    onDismiss()
                },
                enabled = find.isNotEmpty() && previewCount > 0,
                shape = CircleShape,
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = 50.dp)
                    .testTag("bulk_replace_confirm"),
            ) {
                Text("Replace in $previewCount cards")
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BulkMoreActionsSheet(
    selectedCount: Int,
    totalVisibleCount: Int,
    onDismiss: () -> Unit,
    onSelectAllVisible: () -> Unit,
    onClearSelection: () -> Unit,
    onBury: () -> Unit,
    onUnbury: () -> Unit,
    onOpenSetDue: () -> Unit,
    onForget: () -> Unit,
    onOpenChangeType: () -> Unit,
    onOpenFindReplace: () -> Unit,
    onBookmarkAll: () -> Unit,
    onUnbookmarkAll: () -> Unit,
) {
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    var showForgetConfirm by remember { mutableStateOf(false) }
    val extras = QBankTheme.extras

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
            verticalArrangement = Arrangement.spacedBy(4.dp),
        ) {
            Text("More Actions ($selectedCount selected)", style = MaterialTheme.typography.titleLarge)
            Spacer(Modifier.height(6.dp))

            OptionRow(
                icon = Icons.Outlined.SelectAll,
                title = "Select all shown ($totalVisibleCount)",
                subtitle = "Select every card matching the current filter",
                onClick = {
                    onSelectAllVisible()
                    onDismiss()
                },
            )
            OptionRow(
                icon = Icons.Outlined.Deselect,
                title = "Clear selection",
                subtitle = "Exit multi-select mode",
                onClick = {
                    onClearSelection()
                    onDismiss()
                },
            )

            HorizontalDivider(modifier = Modifier.padding(vertical = 6.dp), color = MaterialTheme.colorScheme.outlineVariant)

            OptionRow(
                icon = Icons.Outlined.Schedule,
                title = "Set due date…",
                subtitle = "Schedule cards due on one day or spread across a range",
                onClick = {
                    onDismiss()
                    onOpenSetDue()
                },
                testTag = "bulk_action_set_due",
            )
            OptionRow(
                icon = Icons.Outlined.VisibilityOff,
                title = "Bury until tomorrow",
                subtitle = "Hide from today's review until 4:00 AM",
                onClick = {
                    onBury()
                    onDismiss()
                },
                testTag = "bulk_action_bury",
            )
            OptionRow(
                icon = Icons.Outlined.Visibility,
                title = "Unbury selected",
                subtitle = "Bring buried cards back into review today",
                onClick = {
                    onUnbury()
                    onDismiss()
                },
            )
            OptionRow(
                icon = Icons.Outlined.RestartAlt,
                title = "Forget (reset to New)…",
                subtitle = "Clear review schedule while keeping flags and edits",
                onClick = { showForgetConfirm = true },
                testTag = "bulk_action_forget",
            )

            HorizontalDivider(modifier = Modifier.padding(vertical = 6.dp), color = MaterialTheme.colorScheme.outlineVariant)

            OptionRow(
                icon = Icons.Outlined.Category,
                title = "Change card type…",
                subtitle = "Switch between MCQ, problem solving, or direct answer",
                onClick = {
                    onDismiss()
                    onOpenChangeType()
                },
                testTag = "bulk_action_change_type",
            )
            OptionRow(
                icon = Icons.Outlined.FindReplace,
                title = "Find and replace text…",
                subtitle = "Edit wording in questions, options, answers, or notes",
                onClick = {
                    onDismiss()
                    onOpenFindReplace()
                },
                testTag = "bulk_action_find_replace",
            )
            OptionRow(
                icon = Icons.Outlined.BookmarkAdd,
                title = "Bookmark selected",
                subtitle = "Add all selected cards to Bookmarks",
                onClick = {
                    onBookmarkAll()
                    onDismiss()
                },
            )
            OptionRow(
                icon = Icons.Outlined.BookmarkRemove,
                title = "Remove bookmarks",
                subtitle = "Unstar all selected cards",
                onClick = {
                    onUnbookmarkAll()
                    onDismiss()
                },
            )
        }
    }

    if (showForgetConfirm) {
        AlertDialog(
            onDismissRequest = { showForgetConfirm = false },
            title = { Text("Reset $selectedCount cards to New?") },
            text = { Text("Their review interval and due dates will be cleared. Flag colours and card edits are kept.") },
            confirmButton = {
                TextButton(
                    onClick = {
                        showForgetConfirm = false
                        onForget()
                        onDismiss()
                    },
                ) { Text("Reset", color = extras.bad) }
            },
            dismissButton = {
                TextButton(onClick = { showForgetConfirm = false }) { Text("Cancel") }
            },
        )
    }
}

@Composable
private fun OptionRow(
    icon: ImageVector,
    title: String,
    subtitle: String,
    onClick: () -> Unit,
    testTag: String = "",
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(MaterialTheme.shapes.small)
            .clickable(onClick = onClick)
            .heightIn(min = 54.dp)
            .padding(horizontal = 8.dp, vertical = 10.dp)
            .then(if (testTag.isNotEmpty()) Modifier.testTag(testTag) else Modifier),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(14.dp),
    ) {
        Icon(
            imageVector = icon,
            contentDescription = title,
            tint = MaterialTheme.colorScheme.primary,
            modifier = Modifier.size(22.dp),
        )
        Column(modifier = Modifier.weight(1f)) {
            Text(text = title, style = MaterialTheme.typography.titleSmall)
            Text(
                text = subtitle,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
            )
        }
    }
}
