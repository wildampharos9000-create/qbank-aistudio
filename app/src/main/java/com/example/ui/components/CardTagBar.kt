package com.example.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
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
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.DeleteOutline
import androidx.compose.material.icons.rounded.Edit
import androidx.compose.material.icons.rounded.KeyboardArrowDown
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.domain.FiledUnder
import com.example.domain.QuestionCard
import com.example.domain.Taxonomy
import com.example.domain.TopicNode

private enum class TagSortMode(val label: String) {
    OUTLINE("Outline"),
    AZ("A–Z"),
    COUNT("Most cards"),
}

/**
 * Live inline tag bar pinned at the bottom of a flashcard or question detail card,
 * matching the real QBank app's real-time tag editing (`Card type ▾`, `Subject ▾`,
 * `Topic ▾`, `Subtopic ▾`, `Sub-subtopic ▾`). Every pick saves immediately.
 */
@OptIn(ExperimentalLayoutApi::class)
@Composable
fun CardTagRow(
    card: QuestionCard,
    allCards: List<QuestionCard>,
    outline: Taxonomy.Outline,
    topicTree: List<TopicNode>,
    onQuickUpdateTags: (Map<String, String>, String?) -> Unit,
    onRenameOrDeleteTag: (
        level: FiledUnder.TagLevel,
        subject: String,
        topic: String,
        subtopic: String,
        oldName: String,
        newName: String,
    ) -> Unit,
    modifier: Modifier = Modifier,
) {
    var showTypeSheet by remember(card.id) { mutableStateOf(false) }
    var activeLevel by remember(card.id) { mutableStateOf<FiledUnder.TagLevel?>(null) }

    val rawTypeOption = remember(card.type) { FiledUnder.CardTypeOption.fromRawType(card.type) }
    val typeLabel = when {
        rawTypeOption != null -> rawTypeOption.shortLabel
        card.type.isNotBlank() -> card.type
        else -> "Card type"
    }
    val typeSet = rawTypeOption != null || card.type.isNotBlank()

    val subtopics = remember(card.subtopic) { FiledUnder.splitTagList(card.subtopic) }
    val subsubtopics = remember(card.subsubtopic) { FiledUnder.splitTagList(card.subsubtopic) }

    val subtopicLabel = when (subtopics.size) {
        0 -> "Subtopic"
        1 -> subtopics.first()
        else -> "${subtopics.first()} +${subtopics.size - 1}"
    }
    val subsubLabel = when (subsubtopics.size) {
        0 -> "Sub-subtopic"
        1 -> subsubtopics.first()
        else -> "${subsubtopics.first()} +${subsubtopics.size - 1}"
    }

    val currentFiling = remember(card.subjectArea, card.topic, card.subtopic, card.subsubtopic) {
        FiledUnder.FilingValue(
            subjectArea = card.subjectArea.trim(),
            topic = card.topic.trim(),
            subtopic = card.subtopic.trim(),
            subsubtopics = subsubtopics,
        )
    }

    FlowRow(
        modifier = modifier
            .fillMaxWidth()
            .testTag("card_tag_row"),
        horizontalArrangement = Arrangement.spacedBy(6.dp),
        verticalArrangement = Arrangement.spacedBy(6.dp),
    ) {
        TagPill(
            text = typeLabel,
            isSet = typeSet,
            isAccent = true,
            onClick = { showTypeSheet = true },
            testTag = "tag_pill_type",
        )
        TagPill(
            text = card.subjectArea.trim().ifBlank { "Subject" },
            isSet = card.subjectArea.isNotBlank(),
            isAccent = false,
            onClick = { activeLevel = FiledUnder.TagLevel.SUBJECT },
            testTag = "tag_pill_subject",
        )
        TagPill(
            text = card.topic.trim().ifBlank { "Topic" },
            isSet = card.topic.isNotBlank(),
            isAccent = false,
            onClick = {
                activeLevel = if (card.subjectArea.isBlank()) {
                    FiledUnder.TagLevel.SUBJECT
                } else {
                    FiledUnder.TagLevel.TOPIC
                }
            },
            testTag = "tag_pill_topic",
        )
        TagPill(
            text = subtopicLabel,
            isSet = subtopics.isNotEmpty(),
            isAccent = false,
            onClick = {
                activeLevel = when {
                    card.subjectArea.isBlank() -> FiledUnder.TagLevel.SUBJECT
                    card.topic.isBlank() -> FiledUnder.TagLevel.TOPIC
                    else -> FiledUnder.TagLevel.SUBTOPIC
                }
            },
            testTag = "tag_pill_subtopic",
        )
        TagPill(
            text = subsubLabel,
            isSet = subsubtopics.isNotEmpty(),
            isAccent = false,
            onClick = {
                activeLevel = when {
                    card.subjectArea.isBlank() -> FiledUnder.TagLevel.SUBJECT
                    card.topic.isBlank() -> FiledUnder.TagLevel.TOPIC
                    card.subtopic.isBlank() -> FiledUnder.TagLevel.SUBTOPIC
                    else -> FiledUnder.TagLevel.SUBSUBTOPIC
                }
            },
            testTag = "tag_pill_subsubtopic",
        )
    }

    if (showTypeSheet) {
        CardTypePickerSheet(
            currentRawType = card.type,
            onSelect = { stored ->
                showTypeSheet = false
                if (stored != card.type) {
                    onQuickUpdateTags(mapOf("type" to stored), null)
                }
            },
            onDismiss = { showTypeSheet = false },
        )
    }

    activeLevel?.let { level ->
        LiveTagPickerSheet(
            level = level,
            card = card,
            allCards = allCards,
            outline = outline,
            topicTree = topicTree,
            onPickSingle = { picked ->
                activeLevel = null
                when (level) {
                    FiledUnder.TagLevel.SUBJECT -> {
                        val next = FiledUnder.selectSubject(currentFiling, picked, outline, topicTree)
                        val clearedChild = currentFiling.topic.isNotBlank() && next.topic.isBlank()
                        onQuickUpdateTags(
                            mapOf(
                                "subjectArea" to next.subjectArea,
                                "topic" to next.topic,
                                "subtopic" to next.subtopic,
                                "subsubtopic" to next.subsubtopicJoined,
                            ),
                            if (clearedChild) "Topic cleared" else null,
                        )
                    }
                    FiledUnder.TagLevel.TOPIC -> {
                        val next = FiledUnder.selectTopic(currentFiling, picked, outline, topicTree)
                        val clearedChild = currentFiling.subtopic.isNotBlank() && next.subtopic.isBlank()
                        onQuickUpdateTags(
                            mapOf(
                                "topic" to next.topic,
                                "subtopic" to next.subtopic,
                                "subsubtopic" to next.subsubtopicJoined,
                            ),
                            if (clearedChild) "Subtopic cleared" else null,
                        )
                    }
                    FiledUnder.TagLevel.SUBTOPIC -> {
                        val next = FiledUnder.selectSubtopic(currentFiling, picked, outline, topicTree)
                        onQuickUpdateTags(
                            mapOf(
                                "subtopic" to next.subtopic,
                                "subsubtopic" to next.subsubtopicJoined,
                            ),
                            null,
                        )
                    }
                    FiledUnder.TagLevel.SUBSUBTOPIC -> Unit
                }
            },
            onSaveSubsubtopics = { pickedList ->
                activeLevel = null
                val joined = pickedList.take(FiledUnder.MAX_SUBSUBTOPICS).joinToString("; ")
                if (joined != card.subsubtopic.trim()) {
                    onQuickUpdateTags(mapOf("subsubtopic" to joined), null)
                }
            },
            onRenameOrDelete = { oldName, newName ->
                onRenameOrDeleteTag(
                    level,
                    card.subjectArea.trim(),
                    card.topic.trim(),
                    card.subtopic.trim(),
                    oldName,
                    newName,
                )
            },
            onDismiss = { activeLevel = null },
        )
    }
}

@Composable
private fun TagPill(
    text: String,
    isSet: Boolean,
    isAccent: Boolean,
    onClick: () -> Unit,
    testTag: String,
) {
    val bg = when {
        isAccent && isSet -> MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.7f)
        isSet -> MaterialTheme.colorScheme.surfaceContainerHigh
        else -> Color.Transparent
    }
    val fg = when {
        isAccent && isSet -> MaterialTheme.colorScheme.onPrimaryContainer
        isSet -> MaterialTheme.colorScheme.onSurface
        else -> MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.72f)
    }
    val borderColor = when {
        isAccent && isSet -> MaterialTheme.colorScheme.primary.copy(alpha = 0.25f)
        isSet -> MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.55f)
        else -> MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.45f)
    }
    Surface(
        onClick = onClick,
        shape = CircleShape,
        color = bg,
        border = BorderStroke(1.dp, borderColor),
        modifier = Modifier
            .heightIn(min = 34.dp)
            .testTag(testTag),
    ) {
        Row(
            modifier = Modifier.padding(start = 10.dp, end = 6.dp, top = 5.dp, bottom = 5.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(2.dp),
        ) {
            Text(
                text = text,
                style = MaterialTheme.typography.labelMedium.copy(
                    fontSize = 12.sp,
                    fontWeight = if (isSet) FontWeight.Medium else FontWeight.Normal,
                ),
                color = fg,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
            Icon(
                imageVector = Icons.Rounded.KeyboardArrowDown,
                contentDescription = "Change $text",
                tint = fg.copy(alpha = 0.7f),
                modifier = Modifier.size(15.dp),
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun CardTypePickerSheet(
    currentRawType: String,
    onSelect: (String) -> Unit,
    onDismiss: () -> Unit,
) {
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    val currentOpt = FiledUnder.CardTypeOption.fromRawType(currentRawType)
    val options = listOf(
        Triple("MCQ", "Show answer choices", FiledUnder.CardTypeOption.MCQ.storedValue),
        Triple("Problem solving", "Hide choices while solving", FiledUnder.CardTypeOption.PROBLEM.storedValue),
        Triple("Direct answer", "Recall without choices", FiledUnder.CardTypeOption.IDENTIFICATION.storedValue),
        Triple("Not set", "Default from card choices", ""),
    )

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState,
        containerColor = MaterialTheme.colorScheme.surface,
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .navigationBarsPadding()
                .padding(horizontal = 20.dp)
                .padding(bottom = 24.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp),
        ) {
            Text(
                text = "Card type",
                style = MaterialTheme.typography.titleMedium,
                modifier = Modifier.padding(bottom = 6.dp),
            )
            options.forEach { (title, sub, stored) ->
                val selected = when {
                    stored.isEmpty() -> currentRawType.isBlank()
                    else -> currentOpt?.storedValue == stored
                }
                Surface(
                    onClick = { onSelect(stored) },
                    shape = RoundedCornerShape(14.dp),
                    color = if (selected) MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.55f)
                    else MaterialTheme.colorScheme.surfaceContainerLow,
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(min = 52.dp)
                        .testTag("type_opt_${stored.ifBlank { "none" }}"),
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = title,
                                style = MaterialTheme.typography.titleSmall,
                                color = if (selected) MaterialTheme.colorScheme.onPrimaryContainer
                                else MaterialTheme.colorScheme.onSurface,
                            )
                            Text(
                                text = sub,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                            )
                        }
                        if (selected) {
                            Icon(
                                imageVector = Icons.Rounded.Check,
                                contentDescription = "Selected",
                                tint = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(20.dp),
                            )
                        }
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun LiveTagPickerSheet(
    level: FiledUnder.TagLevel,
    card: QuestionCard,
    allCards: List<QuestionCard>,
    outline: Taxonomy.Outline,
    topicTree: List<TopicNode>,
    onPickSingle: (String) -> Unit,
    onSaveSubsubtopics: (List<String>) -> Unit,
    onRenameOrDelete: (oldName: String, newName: String) -> Unit,
    onDismiss: () -> Unit,
) {
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    val isMulti = level == FiledUnder.TagLevel.SUBSUBTOPIC

    var searchQuery by remember { mutableStateOf("") }
    var sortMode by remember { mutableStateOf(TagSortMode.OUTLINE) }
    var editNamesMode by remember { mutableStateOf(false) }
    var expandedEditItem by remember { mutableStateOf<String?>(null) }
    var renameDraft by remember { mutableStateOf("") }
    var armedDeleteItem by remember { mutableStateOf<String?>(null) }
    var newTagDraft by remember { mutableStateOf("") }

    val selectedMulti = remember(card.id, card.subsubtopic) {
        mutableStateListOf<String>().apply {
            addAll(FiledUnder.splitTagList(card.subsubtopic))
        }
    }

    val currentSingle = when (level) {
        FiledUnder.TagLevel.SUBJECT -> card.subjectArea.trim()
        FiledUnder.TagLevel.TOPIC -> card.topic.trim()
        FiledUnder.TagLevel.SUBTOPIC -> card.subtopic.trim()
        FiledUnder.TagLevel.SUBSUBTOPIC -> ""
    }

    val counts = remember(allCards, level, card.subjectArea, card.topic, card.subtopic) {
        FiledUnder.tagCounts(
            cards = allCards,
            level = level,
            subject = card.subjectArea,
            topic = card.topic,
            subtopic = card.subtopic,
        )
    }

    val subjectSections = remember(level, outline, topicTree) {
        if (level == FiledUnder.TagLevel.SUBJECT) FiledUnder.subjectSections(outline, topicTree)
        else emptyList()
    }

    val rawCandidates = remember(level, card.subjectArea, card.topic, card.subtopic, outline, topicTree, counts) {
        val base = when (level) {
            FiledUnder.TagLevel.SUBJECT -> subjectSections.flatMap { it.subjects }
            FiledUnder.TagLevel.TOPIC -> FiledUnder.topicsFor(card.subjectArea, outline, topicTree)
            FiledUnder.TagLevel.SUBTOPIC -> FiledUnder.subtopicsFor(card.subjectArea, card.topic, outline, topicTree)
            FiledUnder.TagLevel.SUBSUBTOPIC -> FiledUnder.subsubtopicsFor(card.subjectArea, card.topic, card.subtopic, outline, topicTree)
        }
        val seen = LinkedHashSet(base.map { it.lowercase() })
        val merged = base.toMutableList()
        if (currentSingle.isNotBlank() && seen.add(currentSingle.lowercase())) {
            merged.add(currentSingle)
        }
        if (isMulti) {
            selectedMulti.forEach { s ->
                if (seen.add(s.lowercase())) merged.add(s)
            }
        }
        merged
    }

    val q = searchQuery.trim().lowercase()
    val filteredList = remember(rawCandidates, q, sortMode, counts) {
        val matching = if (q.isEmpty()) rawCandidates else rawCandidates.filter { it.lowercase().contains(q) }
        when (sortMode) {
            TagSortMode.OUTLINE -> matching
            TagSortMode.AZ -> matching.sortedBy { it.lowercase() }
            TagSortMode.COUNT -> matching.sortedWith(
                compareByDescending<String> { counts[it.lowercase()] ?: 0 }.thenBy { it.lowercase() },
            )
        }
    }

    fun submitNewTag() {
        val clean = newTagDraft.replace(";", ",").trim()
        if (clean.isEmpty()) return
        newTagDraft = ""
        if (isMulti) {
            if (selectedMulti.none { it.equals(clean, ignoreCase = true) } &&
                selectedMulti.size < FiledUnder.MAX_SUBSUBTOPICS
            ) {
                selectedMulti.add(clean)
            }
        } else {
            onPickSingle(clean)
        }
    }

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState,
        containerColor = MaterialTheme.colorScheme.surface,
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .imePadding()
                .navigationBarsPadding()
                .padding(horizontal = 18.dp)
                .padding(bottom = 16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            // Header: title + Edit names toggle + Done (for multi)
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = level.label,
                        style = MaterialTheme.typography.titleMedium,
                    )
                    if (isMulti) {
                        Text(
                            text = "${selectedMulti.size} / ${FiledUnder.MAX_SUBSUBTOPICS} selected",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }
                }
                Surface(
                    onClick = {
                        editNamesMode = !editNamesMode
                        expandedEditItem = null
                        armedDeleteItem = null
                    },
                    shape = CircleShape,
                    color = if (editNamesMode) MaterialTheme.colorScheme.primary
                    else MaterialTheme.colorScheme.surfaceContainerHigh,
                    modifier = Modifier
                        .heightIn(min = 38.dp)
                        .testTag("tag_picker_edit_names"),
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(5.dp),
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Edit,
                            contentDescription = "Edit tag names",
                            tint = if (editNamesMode) MaterialTheme.colorScheme.onPrimary
                            else MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.size(15.dp),
                        )
                        Text(
                            text = if (editNamesMode) "Done editing" else "Edit names",
                            style = MaterialTheme.typography.labelMedium,
                            color = if (editNamesMode) MaterialTheme.colorScheme.onPrimary
                            else MaterialTheme.colorScheme.onSurface,
                        )
                    }
                }
                if (isMulti && !editNamesMode) {
                    Button(
                        onClick = { onSaveSubsubtopics(selectedMulti.toList()) },
                        shape = CircleShape,
                        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
                        modifier = Modifier
                            .heightIn(min = 38.dp)
                            .testTag("tag_picker_done_multi"),
                    ) {
                        Text("Done", style = MaterialTheme.typography.labelLarge)
                    }
                }
            }

            // Search + Sort chips
            OutlinedTextField(
                value = searchQuery,
                onValueChange = { searchQuery = it },
                singleLine = true,
                placeholder = { Text("Filter ${level.label.lowercase()}…") },
                leadingIcon = {
                    Icon(
                        imageVector = Icons.Rounded.Search,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp),
                    )
                },
                trailingIcon = {
                    if (searchQuery.isNotEmpty()) {
                        IconButton(onClick = { searchQuery = "" }) {
                            Icon(Icons.Rounded.Close, contentDescription = "Clear filter", modifier = Modifier.size(18.dp))
                        }
                    }
                },
                shape = CircleShape,
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("tag_picker_search"),
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                TagSortMode.entries.forEach { mode ->
                    val active = sortMode == mode
                    Surface(
                        onClick = { sortMode = mode },
                        shape = CircleShape,
                        color = if (active) MaterialTheme.colorScheme.secondaryContainer
                        else MaterialTheme.colorScheme.surfaceContainerLow,
                        modifier = Modifier.heightIn(min = 32.dp),
                    ) {
                        Box(
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                            contentAlignment = Alignment.Center,
                        ) {
                            Text(
                                text = mode.label,
                                style = MaterialTheme.typography.labelSmall,
                                color = if (active) MaterialTheme.colorScheme.onSecondaryContainer
                                else MaterialTheme.colorScheme.onSurfaceVariant,
                            )
                        }
                    }
                }
                Spacer(Modifier.weight(1f))
                if (!editNamesMode && !isMulti && currentSingle.isNotBlank()) {
                    TextButton(
                        onClick = { onPickSingle("") },
                        contentPadding = PaddingValues(horizontal = 10.dp, vertical = 4.dp),
                        modifier = Modifier.testTag("tag_picker_clear"),
                    ) {
                        Text("Remove", color = MaterialTheme.colorScheme.error)
                    }
                }
            }

            // Scrollable tag list
            LazyColumn(
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = 120.dp, max = 340.dp),
                verticalArrangement = Arrangement.spacedBy(4.dp),
            ) {
                val showSubjectHeaders = level == FiledUnder.TagLevel.SUBJECT &&
                    sortMode == TagSortMode.OUTLINE &&
                    q.isEmpty()

                if (showSubjectHeaders) {
                    subjectSections.forEach { sec ->
                        item(key = "hdr_${sec.group}") {
                            Text(
                                text = sec.group,
                                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.SemiBold),
                                color = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.padding(start = 8.dp, top = 8.dp, bottom = 2.dp),
                            )
                        }
                        items(sec.subjects, key = { "subj_$it" }) { itemName ->
                            TagPickerItemRow(
                                name = itemName,
                                count = counts[itemName.lowercase()] ?: 0,
                                selected = currentSingle.equals(itemName, ignoreCase = true),
                                isMulti = false,
                                editMode = editNamesMode,
                                isExpanded = expandedEditItem == itemName,
                                renameDraft = renameDraft,
                                onRenameDraftChange = { renameDraft = it },
                                isDeleteArmed = armedDeleteItem == itemName,
                                onTap = {
                                    if (editNamesMode) {
                                        if (expandedEditItem == itemName) {
                                            expandedEditItem = null
                                            armedDeleteItem = null
                                        } else {
                                            expandedEditItem = itemName
                                            renameDraft = itemName
                                            armedDeleteItem = null
                                        }
                                    } else {
                                        onPickSingle(itemName)
                                    }
                                },
                                onSaveRename = {
                                    val target = renameDraft.trim()
                                    if (target.isNotEmpty() && target != itemName) {
                                        onRenameOrDelete(itemName, target)
                                    }
                                    expandedEditItem = null
                                    armedDeleteItem = null
                                },
                                onDeleteClick = {
                                    if (armedDeleteItem == itemName) {
                                        onRenameOrDelete(itemName, "")
                                        expandedEditItem = null
                                        armedDeleteItem = null
                                    } else {
                                        armedDeleteItem = itemName
                                    }
                                },
                            )
                        }
                    }
                } else {
                    items(filteredList, key = { "tag_$it" }) { itemName ->
                        val isSel = if (isMulti) {
                            selectedMulti.any { it.equals(itemName, ignoreCase = true) }
                        } else {
                            currentSingle.equals(itemName, ignoreCase = true)
                        }
                        TagPickerItemRow(
                            name = itemName,
                            count = counts[itemName.lowercase()] ?: 0,
                            selected = isSel,
                            isMulti = isMulti,
                            editMode = editNamesMode,
                            isExpanded = expandedEditItem == itemName,
                            renameDraft = renameDraft,
                            onRenameDraftChange = { renameDraft = it },
                            isDeleteArmed = armedDeleteItem == itemName,
                            onTap = {
                                if (editNamesMode) {
                                    if (expandedEditItem == itemName) {
                                        expandedEditItem = null
                                        armedDeleteItem = null
                                    } else {
                                        expandedEditItem = itemName
                                        renameDraft = itemName
                                        armedDeleteItem = null
                                    }
                                } else if (isMulti) {
                                    val idx = selectedMulti.indexOfFirst { it.equals(itemName, ignoreCase = true) }
                                    if (idx >= 0) {
                                        selectedMulti.removeAt(idx)
                                    } else if (selectedMulti.size < FiledUnder.MAX_SUBSUBTOPICS) {
                                        selectedMulti.add(itemName)
                                    }
                                } else {
                                    onPickSingle(itemName)
                                }
                            },
                            onSaveRename = {
                                val target = renameDraft.trim()
                                if (target.isNotEmpty() && target != itemName) {
                                    onRenameOrDelete(itemName, target)
                                }
                                expandedEditItem = null
                                armedDeleteItem = null
                            },
                            onDeleteClick = {
                                if (armedDeleteItem == itemName) {
                                    onRenameOrDelete(itemName, "")
                                    expandedEditItem = null
                                    armedDeleteItem = null
                                } else {
                                    armedDeleteItem = itemName
                                }
                            },
                        )
                    }
                }

                if (filteredList.isEmpty()) {
                    item(key = "empty") {
                        Text(
                            text = if (q.isNotEmpty()) "No match — add it below" else "None yet — add one below",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 16.dp),
                        )
                    }
                }
            }

            // Bottom quick inline "+ Add" bar (when not in editNames mode)
            if (!editNamesMode) {
                HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    OutlinedTextField(
                        value = newTagDraft,
                        onValueChange = { newTagDraft = it },
                        singleLine = true,
                        placeholder = { Text("New ${level.label.lowercase()}") },
                        keyboardOptions = KeyboardOptions(imeAction = ImeAction.Done),
                        keyboardActions = KeyboardActions(onDone = { submitNewTag() }),
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier
                            .weight(1f)
                            .testTag("tag_picker_new_input"),
                    )
                    Button(
                        onClick = { submitNewTag() },
                        enabled = newTagDraft.trim().isNotEmpty(),
                        shape = RoundedCornerShape(14.dp),
                        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
                        modifier = Modifier
                            .heightIn(min = 52.dp)
                            .testTag("tag_picker_add_btn"),
                    ) {
                        Icon(Icons.Rounded.Add, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(Modifier.width(4.dp))
                        Text("Add")
                    }
                }
            }
        }
    }
}

@Composable
private fun TagPickerItemRow(
    name: String,
    count: Int,
    selected: Boolean,
    isMulti: Boolean,
    editMode: Boolean,
    isExpanded: Boolean,
    renameDraft: String,
    onRenameDraftChange: (String) -> Unit,
    isDeleteArmed: Boolean,
    onTap: () -> Unit,
    onSaveRename: () -> Unit,
    onDeleteClick: () -> Unit,
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .background(
                when {
                    isExpanded -> MaterialTheme.colorScheme.surfaceContainerHigh
                    selected && !editMode -> MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.45f)
                    else -> Color.Transparent
                },
            ),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clickable(onClick = onTap)
                .heightIn(min = 48.dp)
                .padding(horizontal = 12.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            if (isMulti && !editMode) {
                Checkbox(
                    checked = selected,
                    onCheckedChange = { onTap() },
                    modifier = Modifier.size(22.dp),
                )
            }
            Text(
                text = name,
                style = MaterialTheme.typography.bodyLarge.copy(
                    fontWeight = if (selected && !editMode) FontWeight.SemiBold else FontWeight.Normal,
                ),
                color = if (selected && !editMode) MaterialTheme.colorScheme.onPrimaryContainer
                else MaterialTheme.colorScheme.onSurface,
                modifier = Modifier.weight(1f),
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
            )
            if (count > 0) {
                Text(
                    text = count.toString(),
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
            if (editMode) {
                Icon(
                    imageVector = Icons.Rounded.Edit,
                    contentDescription = "Edit $name",
                    tint = if (isExpanded) MaterialTheme.colorScheme.primary
                    else MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.size(16.dp),
                )
            } else if (!isMulti && selected) {
                Icon(
                    imageVector = Icons.Rounded.Check,
                    contentDescription = "Selected",
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(18.dp),
                )
            }
        }

        AnimatedVisibility(
            visible = editMode && isExpanded,
            enter = expandVertically() + fadeIn(),
            exit = shrinkVertically() + fadeOut(),
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = 12.dp, end = 12.dp, bottom = 12.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                Text(
                    text = if (count == 1) "On 1 card" else "On $count cards",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
                OutlinedTextField(
                    value = renameDraft,
                    onValueChange = onRenameDraftChange,
                    singleLine = true,
                    shape = RoundedCornerShape(12.dp),
                    keyboardOptions = KeyboardOptions(imeAction = ImeAction.Done),
                    keyboardActions = KeyboardActions(onDone = { onSaveRename() }),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("tag_rename_input"),
                )
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    OutlinedButton(
                        onClick = onDeleteClick,
                        colors = ButtonDefaults.outlinedButtonColors(
                            contentColor = MaterialTheme.colorScheme.error,
                        ),
                        border = BorderStroke(
                            1.dp,
                            if (isDeleteArmed) MaterialTheme.colorScheme.error
                            else MaterialTheme.colorScheme.error.copy(alpha = 0.45f),
                        ),
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier
                            .heightIn(min = 42.dp)
                            .testTag("tag_delete_btn"),
                    ) {
                        Icon(Icons.Rounded.DeleteOutline, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(Modifier.width(4.dp))
                        Text(
                            text = if (isDeleteArmed) {
                                if (count == 1) "Remove from 1 card?" else "Remove from $count cards?"
                            } else {
                                "Delete"
                            },
                            style = MaterialTheme.typography.labelMedium,
                        )
                    }
                    Spacer(Modifier.weight(1f))
                    Button(
                        onClick = onSaveRename,
                        enabled = renameDraft.trim().isNotEmpty() && renameDraft.trim() != name,
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier
                            .heightIn(min = 42.dp)
                            .testTag("tag_rename_save_btn"),
                    ) {
                        Text("Save", style = MaterialTheme.typography.labelMedium)
                    }
                }
            }
        }
    }
}
