package com.example.ui.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.ChevronRight
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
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
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.domain.FiledUnder
import com.example.domain.Taxonomy
import com.example.domain.TopicNode
import com.example.ui.theme.QBankTheme

private enum class FilingLevel { SUBJECT, TOPIC, SUBTOPIC, SUBSUBTOPIC }

/**
 * Reusable 4-level "Filed under" picker used by both `CardEditorBottomSheet` and
 * `BulkMoveTopicSheet` (Phase 5).
 *
 * - Subject shows every subject grouped under MESL, PIPE, MDSP in `topic_outline.md` order.
 * - Topic, Subtopic, and Sub-subtopics show existing options under the chosen parent.
 * - Sub-subtopics allow multi-select up to 5 (joined by `"; "` when saved).
 * - Every picker sheet includes a search box and an "Add new…" action at the bottom.
 * - Changing Subject / Topic / Subtopic clears lower levels unless still valid under the new parent.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FiledUnderPicker(
    value: FiledUnder.FilingValue,
    outline: Taxonomy.Outline,
    topicTree: List<TopicNode>,
    onValueChange: (FiledUnder.FilingValue) -> Unit,
    modifier: Modifier = Modifier,
) {
    var activeLevel by remember { mutableStateOf<FilingLevel?>(null) }

    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        Text(
            text = "FILED UNDER",
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )

        FiledUnderRow(
            label = "Subject",
            value = value.subjectArea.ifBlank { "None" },
            enabled = true,
            onClick = { activeLevel = FilingLevel.SUBJECT },
            testTagName = "filed_under_subject_row",
        )
        FiledUnderRow(
            label = "Topic",
            value = value.topic.ifBlank { "None" },
            enabled = value.subjectArea.isNotBlank(),
            onClick = { activeLevel = FilingLevel.TOPIC },
            testTagName = "filed_under_topic_row",
        )
        FiledUnderRow(
            label = "Subtopic",
            value = value.subtopic.ifBlank { "None" },
            enabled = value.subjectArea.isNotBlank() && value.topic.isNotBlank(),
            onClick = { activeLevel = FilingLevel.SUBTOPIC },
            testTagName = "filed_under_subtopic_row",
        )
        FiledUnderRow(
            label = "Sub-subtopics",
            value = if (value.subsubtopics.isEmpty()) "None" else value.subsubtopicJoined,
            enabled = value.subjectArea.isNotBlank() && value.topic.isNotBlank() && value.subtopic.isNotBlank(),
            onClick = { activeLevel = FilingLevel.SUBSUBTOPIC },
            testTagName = "filed_under_subsubtopic_row",
        )
    }

    when (activeLevel) {
        FilingLevel.SUBJECT -> {
            SubjectPickerSheet(
                currentSubject = value.subjectArea,
                outline = outline,
                topicTree = topicTree,
                onDismiss = { activeLevel = null },
                onSelect = { chosen ->
                    onValueChange(FiledUnder.selectSubject(value, chosen, outline, topicTree))
                    activeLevel = null
                },
            )
        }
        FilingLevel.TOPIC -> {
            SingleLevelPickerSheet(
                title = "Topic",
                subtitle = value.subjectArea,
                currentValue = value.topic,
                options = remember(value.subjectArea, outline, topicTree) {
                    FiledUnder.topicsFor(value.subjectArea, outline, topicTree)
                },
                allowClear = true,
                onDismiss = { activeLevel = null },
                onSelect = { chosen ->
                    onValueChange(FiledUnder.selectTopic(value, chosen, outline, topicTree))
                    activeLevel = null
                },
            )
        }
        FilingLevel.SUBTOPIC -> {
            SingleLevelPickerSheet(
                title = "Subtopic",
                subtitle = "${value.subjectArea} › ${value.topic}",
                currentValue = value.subtopic,
                options = remember(value.subjectArea, value.topic, outline, topicTree) {
                    FiledUnder.subtopicsFor(value.subjectArea, value.topic, outline, topicTree)
                },
                allowClear = true,
                onDismiss = { activeLevel = null },
                onSelect = { chosen ->
                    onValueChange(FiledUnder.selectSubtopic(value, chosen, outline, topicTree))
                    activeLevel = null
                },
            )
        }
        FilingLevel.SUBSUBTOPIC -> {
            SubsubtopicMultiPickerSheet(
                subtitle = "${value.topic} › ${value.subtopic}",
                initialSelected = value.subsubtopics,
                options = remember(value.subjectArea, value.topic, value.subtopic, outline, topicTree) {
                    FiledUnder.subsubtopicsFor(value.subjectArea, value.topic, value.subtopic, outline, topicTree)
                },
                onDismiss = { activeLevel = null },
                onConfirm = { chosenList ->
                    onValueChange(value.copy(subsubtopics = chosenList.take(FiledUnder.MAX_SUBSUBTOPICS)))
                    activeLevel = null
                },
            )
        }
        null -> Unit
    }
}

@Composable
private fun FiledUnderRow(
    label: String,
    value: String,
    enabled: Boolean,
    onClick: () -> Unit,
    testTagName: String,
) {
    Surface(
        onClick = onClick,
        enabled = enabled,
        shape = MaterialTheme.shapes.medium,
        color = if (enabled) MaterialTheme.colorScheme.surfaceContainer else MaterialTheme.colorScheme.surfaceContainerLowest,
        modifier = Modifier
            .fillMaxWidth()
            .testTag(testTagName),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(min = 50.dp)
                .padding(horizontal = 14.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                Text(
                    text = label,
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
                Text(
                    text = value,
                    style = MaterialTheme.typography.bodyMedium,
                    color = if (!enabled || value == "None") {
                        MaterialTheme.colorScheme.onSurfaceVariant
                    } else {
                        MaterialTheme.colorScheme.onSurface
                    },
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                )
            }
            if (enabled) {
                Icon(
                    imageVector = Icons.Rounded.ChevronRight,
                    contentDescription = "Choose $label",
                    tint = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.size(20.dp),
                )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun SubjectPickerSheet(
    currentSubject: String,
    outline: Taxonomy.Outline,
    topicTree: List<TopicNode>,
    onDismiss: () -> Unit,
    onSelect: (String) -> Unit,
) {
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    var search by remember { mutableStateOf("") }
    var showAddDialog by remember { mutableStateOf(false) }

    val sections = remember(outline, topicTree) {
        FiledUnder.subjectSections(outline, topicTree)
    }
    val filteredSections = remember(sections, search) {
        val q = search.trim().lowercase()
        if (q.isEmpty()) sections
        else sections.mapNotNull { sec ->
            val matched = sec.subjects.filter { it.lowercase().contains(q) }
            if (matched.isEmpty()) null else sec.copy(subjects = matched)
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
                .padding(bottom = 24.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            Text("Choose Subject", style = MaterialTheme.typography.titleLarge)
            PickerSearchField(value = search, onValueChange = { search = it }, placeholder = "Search subjects…")

            LazyColumn(
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(max = 380.dp),
                verticalArrangement = Arrangement.spacedBy(4.dp),
            ) {
                filteredSections.forEach { section ->
                    item(key = "hdr_${section.group}") {
                        Text(
                            text = section.group,
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.padding(top = 8.dp, bottom = 2.dp),
                        )
                    }
                    items(section.subjects, key = { "${section.group}_$it" }) { subj ->
                        val selected = subj.equals(currentSubject.trim(), ignoreCase = true)
                        PickerOptionRow(
                            label = subj,
                            selected = selected,
                            onClick = { onSelect(subj) },
                        )
                    }
                }
                item(key = "add_new_subject") {
                    HorizontalDivider(modifier = Modifier.padding(vertical = 6.dp), color = MaterialTheme.colorScheme.outlineVariant)
                    AddNewRow(label = "Add new…", onClick = { showAddDialog = true })
                }
            }
        }
    }

    if (showAddDialog) {
        AddNewFilingDialog(
            title = "New subject",
            initialText = search.trim(),
            onDismiss = { showAddDialog = false },
            onConfirm = { created ->
                showAddDialog = false
                onSelect(created)
            },
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun SingleLevelPickerSheet(
    title: String,
    subtitle: String,
    currentValue: String,
    options: List<String>,
    allowClear: Boolean,
    onDismiss: () -> Unit,
    onSelect: (String) -> Unit,
) {
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    var search by remember { mutableStateOf("") }
    var showAddDialog by remember { mutableStateOf(false) }

    val filtered = remember(options, search) {
        val q = search.trim().lowercase()
        if (q.isEmpty()) options else options.filter { it.lowercase().contains(q) }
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
                .padding(bottom = 24.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                Text("Choose $title", style = MaterialTheme.typography.titleLarge)
                if (subtitle.isNotBlank()) {
                    Text(
                        text = subtitle,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                }
            }
            PickerSearchField(value = search, onValueChange = { search = it }, placeholder = "Search ${title.lowercase()}s…")

            LazyColumn(
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(max = 360.dp),
                verticalArrangement = Arrangement.spacedBy(4.dp),
            ) {
                if (allowClear) {
                    item(key = "clear_none") {
                        PickerOptionRow(
                            label = "None (clear)",
                            selected = currentValue.isBlank(),
                            onClick = { onSelect("") },
                        )
                    }
                }
                items(filtered, key = { it }) { opt ->
                    PickerOptionRow(
                        label = opt,
                        selected = opt.equals(currentValue.trim(), ignoreCase = true),
                        onClick = { onSelect(opt) },
                    )
                }
                item(key = "add_new_item") {
                    HorizontalDivider(modifier = Modifier.padding(vertical = 6.dp), color = MaterialTheme.colorScheme.outlineVariant)
                    AddNewRow(label = "Add new…", onClick = { showAddDialog = true })
                }
            }
        }
    }

    if (showAddDialog) {
        AddNewFilingDialog(
            title = "New ${title.lowercase()}",
            initialText = search.trim(),
            onDismiss = { showAddDialog = false },
            onConfirm = { created ->
                showAddDialog = false
                onSelect(created)
            },
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun SubsubtopicMultiPickerSheet(
    subtitle: String,
    initialSelected: List<String>,
    options: List<String>,
    onDismiss: () -> Unit,
    onConfirm: (List<String>) -> Unit,
) {
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    var search by remember { mutableStateOf("") }
    var selected by remember(initialSelected) { mutableStateOf(initialSelected.take(FiledUnder.MAX_SUBSUBTOPICS)) }
    var customAdded by remember { mutableStateOf<List<String>>(emptyList()) }
    var showAddDialog by remember { mutableStateOf(false) }

    val allOptions = remember(options, selected, customAdded) {
        val seen = LinkedHashSet<String>()
        val out = mutableListOf<String>()
        for (item in options + selected + customAdded) {
            if (item.isNotBlank() && seen.add(item.lowercase())) out.add(item)
        }
        out
    }
    val filtered = remember(allOptions, search) {
        val q = search.trim().lowercase()
        if (q.isEmpty()) allOptions else allOptions.filter { it.lowercase().contains(q) }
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
                .padding(bottom = 24.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                    Text("Sub-subtopics", style = MaterialTheme.typography.titleLarge)
                    Text(
                        text = "Pick up to ${FiledUnder.MAX_SUBSUBTOPICS} (${selected.size}/${FiledUnder.MAX_SUBSUBTOPICS}) · $subtitle",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                }
                if (selected.isNotEmpty()) {
                    TextButton(onClick = { selected = emptyList() }) {
                        Text("Clear")
                    }
                }
            }
            PickerSearchField(value = search, onValueChange = { search = it }, placeholder = "Search sub-subtopics…")

            LazyColumn(
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(max = 320.dp),
                verticalArrangement = Arrangement.spacedBy(4.dp),
            ) {
                items(filtered, key = { it }) { opt ->
                    val checked = selected.any { it.equals(opt, ignoreCase = true) }
                    val canAddMore = selected.size < FiledUnder.MAX_SUBSUBTOPICS
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(MaterialTheme.shapes.small)
                            .clickable(enabled = checked || canAddMore) {
                                selected = if (checked) {
                                    selected.filterNot { it.equals(opt, ignoreCase = true) }
                                } else {
                                    selected + opt
                                }
                            }
                            .heightIn(min = 48.dp)
                            .padding(horizontal = 8.dp, vertical = 4.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        Checkbox(
                            checked = checked,
                            enabled = checked || canAddMore,
                            onCheckedChange = null,
                        )
                        Text(
                            text = opt,
                            style = MaterialTheme.typography.bodyMedium,
                            color = if (checked || canAddMore) MaterialTheme.colorScheme.onSurface else MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.weight(1f),
                        )
                    }
                }
                item(key = "add_new_subsub") {
                    HorizontalDivider(modifier = Modifier.padding(vertical = 6.dp), color = MaterialTheme.colorScheme.outlineVariant)
                    AddNewRow(
                        label = "Add new…",
                        enabled = selected.size < FiledUnder.MAX_SUBSUBTOPICS,
                        onClick = { showAddDialog = true },
                    )
                }
            }

            Button(
                onClick = { onConfirm(selected) },
                shape = CircleShape,
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = 48.dp),
            ) {
                Text("Done (${selected.size})")
            }
        }
    }

    if (showAddDialog) {
        AddNewFilingDialog(
            title = "New sub-subtopic",
            initialText = search.trim(),
            onDismiss = { showAddDialog = false },
            onConfirm = { raw ->
                val clean = raw.replace(";", ",").trim()
                if (clean.isNotEmpty() && selected.none { it.equals(clean, ignoreCase = true) }) {
                    customAdded = customAdded + clean
                    if (selected.size < FiledUnder.MAX_SUBSUBTOPICS) {
                        selected = selected + clean
                    }
                }
                showAddDialog = false
            },
        )
    }
}

@Composable
private fun PickerSearchField(
    value: String,
    onValueChange: (String) -> Unit,
    placeholder: String,
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        placeholder = { Text(placeholder) },
        leadingIcon = { Icon(Icons.Rounded.Search, contentDescription = null, modifier = Modifier.size(18.dp)) },
        trailingIcon = {
            if (value.isNotEmpty()) {
                IconButton(onClick = { onValueChange("") }) {
                    Icon(Icons.Rounded.Close, contentDescription = "Clear search", modifier = Modifier.size(18.dp))
                }
            }
        },
        singleLine = true,
        shape = QBankTheme.shapes.pill,
        modifier = Modifier.fillMaxWidth(),
    )
}

@Composable
private fun PickerOptionRow(
    label: String,
    selected: Boolean,
    onClick: () -> Unit,
) {
    Surface(
        onClick = onClick,
        shape = MaterialTheme.shapes.small,
        color = if (selected) MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.6f) else MaterialTheme.colorScheme.surfaceContainer,
        modifier = Modifier.fillMaxWidth(),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(min = 48.dp)
                .padding(horizontal = 14.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            Text(
                text = label,
                style = MaterialTheme.typography.bodyMedium,
                color = if (selected) MaterialTheme.colorScheme.onPrimaryContainer else MaterialTheme.colorScheme.onSurface,
                modifier = Modifier.weight(1f),
            )
            if (selected) {
                Icon(
                    imageVector = Icons.Rounded.Check,
                    contentDescription = "Selected",
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(18.dp),
                )
            }
        }
    }
}

@Composable
private fun AddNewRow(
    label: String,
    enabled: Boolean = true,
    onClick: () -> Unit,
) {
    Surface(
        onClick = onClick,
        enabled = enabled,
        shape = MaterialTheme.shapes.small,
        color = MaterialTheme.colorScheme.surfaceContainerHigh,
        modifier = Modifier.fillMaxWidth(),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(min = 48.dp)
                .padding(horizontal = 14.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            Icon(
                imageVector = Icons.Rounded.Add,
                contentDescription = label,
                tint = if (enabled) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.size(18.dp),
            )
            Text(
                text = label,
                style = MaterialTheme.typography.titleSmall,
                color = if (enabled) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
    }
}

@Composable
private fun AddNewFilingDialog(
    title: String,
    initialText: String,
    onDismiss: () -> Unit,
    onConfirm: (String) -> Unit,
) {
    var draft by remember(initialText) { mutableStateOf(initialText) }
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(title) },
        text = {
            OutlinedTextField(
                value = draft,
                onValueChange = { draft = it },
                placeholder = { Text("Enter name…") },
                singleLine = true,
                shape = MaterialTheme.shapes.medium,
                modifier = Modifier.fillMaxWidth(),
            )
        },
        confirmButton = {
            Button(
                onClick = {
                    val clean = draft.trim()
                    if (clean.isNotEmpty()) onConfirm(clean)
                },
                enabled = draft.trim().isNotEmpty(),
                shape = CircleShape,
            ) {
                Text("Add")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text("Cancel") }
        },
    )
}
