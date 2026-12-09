package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.outlined.Delete
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.ExpandLess
import androidx.compose.material.icons.rounded.ExpandMore
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Remove
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.FilledTonalIconButton
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TriStateCheckbox
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.produceState
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.state.ToggleableState
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.domain.DrillPack
import com.example.domain.DrillSetEngine
import com.example.domain.DrillTier
import com.example.domain.QuestionCard
import com.example.domain.SavedDrillSet
import com.example.ui.theme.QBankDefaults
import com.example.ui.theme.QBankTheme
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.text.NumberFormat
import java.util.UUID

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun DrillSetEditorScreen(
    initialSet: SavedDrillSet?,
    topicTree: List<DrillSetEngine.DrillBoardGroup>,
    drillPacks: List<DrillPack>,
    usableBankCards: List<QuestionCard>,
    onBack: () -> Unit,
    onSave: (SavedDrillSet, Boolean) -> Unit,
    onDelete: ((String) -> Unit)? = null,
) {
    BackHandler(onBack = onBack)
    val nf = remember { NumberFormat.getIntegerInstance() }
    val extras = QBankTheme.extras
    val isEditing = initialSet != null
    val setId = remember(initialSet?.id) { initialSet?.id ?: UUID.randomUUID().toString().take(8) }

    var name by remember(setId) { mutableStateOf(initialSet?.name.orEmpty()) }
    var tier by remember(setId) { mutableStateOf(initialSet?.tier ?: DrillTier.AVERAGE) }
    var countText by remember(setId) { mutableStateOf((initialSet?.count ?: 20).toString()) }
    var selectedIds by remember(setId) { mutableStateOf(initialSet?.topicIds.orEmpty().toSet()) }

    var searchQuery by remember { mutableStateOf("") }
    var expandedKeys by remember { mutableStateOf(setOf<String>()) }
    var showDeleteConfirm by remember { mutableStateOf(false) }

    val cleanedTopicIds = remember(selectedIds) { DrillSetEngine.cleanTopicIds(selectedIds) }
    val clampedCount = (countText.toIntOrNull() ?: 20).coerceIn(DrillSetEngine.MIN_COUNT, DrillSetEngine.MAX_COUNT)

    // Compute exact pool size off the main thread; keyed only on topics + tier + source data.
    val poolCount by produceState<Int?>(
        initialValue = null,
        cleanedTopicIds,
        tier,
        drillPacks,
        usableBankCards,
    ) {
        value = null
        value = withContext(Dispatchers.Default) {
            DrillSetEngine.pool(cleanedTopicIds, tier, drillPacks, usableBankCards).size
        }
    }

    val draftSet = remember(setId, name, tier, clampedCount, cleanedTopicIds, initialSet) {
        val resolvedName = name.trim().ifEmpty { DrillSetEngine.autoName(cleanedTopicIds, tier) }
        SavedDrillSet(
            id = setId,
            name = resolvedName,
            tier = tier,
            count = clampedCount,
            topicIds = cleanedTopicIds,
            createdAt = initialSet?.createdAt ?: System.currentTimeMillis(),
            updatedAt = System.currentTimeMillis(),
            runQueue = initialSet?.runQueue.orEmpty(),
            runIndex = initialSet?.runIndex ?: 0,
        )
    }

    // Filter topic tree by chosen tier (hide topics with 0 items at this tier unless selected) and search query.
    val visibleTree = remember(topicTree, tier, searchQuery, selectedIds) {
        val q = searchQuery.trim().lowercase()
        val showSubtopics = tier == DrillTier.DIFFICULT
        topicTree.mapNotNull { grp ->
            val groupMatches = q.isEmpty() || grp.group.lowercase().contains(q)
            val subjects = grp.subjects.mapNotNull { subj ->
                val subjMatches = groupMatches || subj.subject.lowercase().contains(q)
                val topics = subj.topics.mapNotNull { topic ->
                    val count = topic.countFor(tier)
                    val topicSelected = topic.id in selectedIds || topic.children.any { it.id in selectedIds }
                    if (count <= 0 && !topicSelected) return@mapNotNull null
                    val kids = if (showSubtopics) {
                        topic.children.filter { sub ->
                            (sub.countFor(tier) > 0 || sub.id in selectedIds) &&
                                (subjMatches || topic.title.lowercase().contains(q) || sub.title.lowercase().contains(q))
                        }
                    } else {
                        emptyList()
                    }
                    val topicMatches = subjMatches || topic.title.lowercase().contains(q) || kids.isNotEmpty()
                    if (!topicMatches) null else topic.copy(children = kids)
                }
                if (topics.isEmpty()) null else subj.copy(topics = topics)
            }
            if (subjects.isEmpty()) null else grp.copy(subjects = subjects)
        }
    }

    fun toggleTopic(topic: DrillSetEngine.DrillTopicOption, checked: Boolean) {
        val childIds = topic.children.map { it.id }.toSet()
        selectedIds = if (checked) {
            (selectedIds - childIds) + topic.id
        } else {
            selectedIds - topic.id - childIds
        }
    }

    fun toggleSubtopic(topic: DrillSetEngine.DrillTopicOption, sub: DrillSetEngine.DrillTopicOption, checked: Boolean) {
        val childIds = topic.children.map { it.id }.toSet()
        selectedIds = if (checked) {
            val next = selectedIds + sub.id
            if (childIds.isNotEmpty() && childIds.all { it in next }) (next - childIds) + topic.id else next
        } else {
            if (topic.id in selectedIds) {
                (selectedIds - topic.id) + (childIds - sub.id)
            } else {
                selectedIds - sub.id
            }
        }
    }

    fun toggleSubject(subj: DrillSetEngine.DrillSubjectGroup, checked: Boolean) {
        val topicIds = subj.topics.map { it.id }.toSet()
        val childIds = subj.topics.flatMap { t -> t.children.map { it.id } }.toSet()
        selectedIds = if (checked) {
            (selectedIds - childIds) + topicIds
        } else {
            selectedIds - topicIds - childIds
        }
    }

    fun toggleBoardGroup(grp: DrillSetEngine.DrillBoardGroup, checked: Boolean) {
        val topicIds = grp.subjects.flatMap { s -> s.topics.map { it.id } }.toSet()
        val childIds = grp.subjects.flatMap { s -> s.topics.flatMap { t -> t.children.map { it.id } } }.toSet()
        selectedIds = if (checked) {
            (selectedIds - childIds) + topicIds
        } else {
            selectedIds - topicIds - childIds
        }
    }

    val canSave = cleanedTopicIds.isNotEmpty()
    val canStart = canSave && (poolCount ?: 0) > 0

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = if (isEditing) "Edit drill set" else "New drill set",
                        style = MaterialTheme.typography.titleLarge,
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onBack, modifier = Modifier.testTag("drill_set_editor_back_button")) {
                        Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Back")
                    }
                },
                colors = QBankDefaults.topAppBarColors(),
            )
        },
        bottomBar = {
            Surface(
                color = MaterialTheme.colorScheme.surfaceContainer,
                shape = QBankTheme.shapes.dockTop,
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .navigationBarsPadding()
                        .padding(horizontal = 16.dp, vertical = 12.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    Text(
                        text = when {
                            cleanedTopicIds.isEmpty() -> "Pick at least one topic to build a drill set"
                            poolCount == null -> "Counting…"
                            else -> "${cleanedTopicIds.size} topic${if (cleanedTopicIds.size == 1) "" else "s"} · ${nf.format(poolCount)} problem${if (poolCount == 1) "" else "s"} at ${tier.label} level"
                        },
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                    ) {
                        OutlinedButton(
                            onClick = { onSave(draftSet, false) },
                            enabled = canSave,
                            shape = CircleShape,
                            modifier = Modifier
                                .weight(1f)
                                .heightIn(min = 50.dp)
                                .testTag("drill_set_editor_save_button"),
                        ) {
                            Text(if (isEditing) "Save" else "Create")
                        }
                        Button(
                            onClick = { onSave(draftSet, true) },
                            enabled = canStart,
                            shape = CircleShape,
                            modifier = Modifier
                                .weight(1.2f)
                                .heightIn(min = 50.dp)
                                .testTag("drill_set_editor_save_start_button"),
                        ) {
                            Icon(Icons.Rounded.PlayArrow, contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(Modifier.width(4.dp))
                            Text("Save & start")
                        }
                    }
                }
            }
        },
        containerColor = MaterialTheme.colorScheme.surface,
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(
                start = 16.dp,
                end = 16.dp,
                top = innerPadding.calculateTopPadding() + 8.dp,
                bottom = innerPadding.calculateBottomPadding() + 24.dp,
            ),
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            if (initialSet != null && initialSet.hasActiveRun) {
                item(key = "active_run_notice") {
                    Surface(
                        shape = MaterialTheme.shapes.medium,
                        color = extras.infoContainer,
                        modifier = Modifier.fillMaxWidth(),
                    ) {
                        Row(
                            modifier = Modifier.padding(14.dp),
                            horizontalArrangement = Arrangement.spacedBy(10.dp),
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            Icon(Icons.Outlined.Info, contentDescription = null, tint = extras.info, modifier = Modifier.size(20.dp))
                            Text(
                                text = "Run in progress (${initialSet.runDoneCount}/${initialSet.runQueue.size} done). Changing topics or level starts a fresh round.",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurface,
                            )
                        }
                    }
                }
            }

            item(key = "name_field") {
                OutlinedTextField(
                    value = name,
                    onValueChange = { name = it },
                    label = { Text("Drill set name") },
                    placeholder = { Text(DrillSetEngine.autoName(cleanedTopicIds, tier)) },
                    singleLine = true,
                    shape = MaterialTheme.shapes.medium,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("drill_set_editor_name_input"),
                )
            }

            item(key = "tier_picker") {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(
                        text = "LEVEL",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                    SingleChoiceSegmentedButtonRow(modifier = Modifier.fillMaxWidth()) {
                        DrillTier.entries.forEachIndexed { idx, t ->
                            SegmentedButton(
                                selected = tier == t,
                                onClick = { tier = t },
                                shape = SegmentedButtonDefaults.itemShape(idx, DrillTier.entries.size),
                                modifier = Modifier.testTag("drill_set_tier_${t.key}"),
                            ) {
                                Text(t.label, maxLines = 1, overflow = TextOverflow.Ellipsis)
                            }
                        }
                    }
                    val tierHint = when (tier) {
                        DrillTier.EASY -> "${tier.blurb}. Missed items return later with fresh numbers."
                        DrillTier.AVERAGE -> "${tier.blurb}. Includes lesson problems; missed items repeat with fresh numbers."
                        DrillTier.DIFFICULT -> "${tier.blurb}. Confirmed Problem-Solving Bank cards join this level; timed per problem."
                        DrillTier.EXAM -> "${tier.blurb}. Timed per problem, no repeats."
                    }
                    Text(
                        text = tierHint,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
            }

            item(key = "count_picker") {
                Surface(
                    shape = MaterialTheme.shapes.large,
                    color = MaterialTheme.colorScheme.surfaceContainerLow,
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Column(
                        modifier = Modifier.padding(14.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp),
                    ) {
                        Text(
                            text = "PROBLEMS PER ROUND (${DrillSetEngine.MIN_COUNT}–${DrillSetEngine.MAX_COUNT})",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp),
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            FilledTonalIconButton(
                                onClick = {
                                    val next = (clampedCount - 5).coerceIn(DrillSetEngine.MIN_COUNT, DrillSetEngine.MAX_COUNT)
                                    countText = next.toString()
                                },
                                modifier = Modifier.size(48.dp),
                            ) {
                                Icon(Icons.Rounded.Remove, contentDescription = "Fewer problems")
                            }
                            OutlinedTextField(
                                value = countText,
                                onValueChange = { countText = it.filter(Char::isDigit).take(3) },
                                singleLine = true,
                                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                                shape = MaterialTheme.shapes.medium,
                                modifier = Modifier
                                    .weight(1f)
                                    .testTag("drill_set_editor_count_input"),
                            )
                            FilledTonalIconButton(
                                onClick = {
                                    val next = (clampedCount + 5).coerceIn(DrillSetEngine.MIN_COUNT, DrillSetEngine.MAX_COUNT)
                                    countText = next.toString()
                                },
                                modifier = Modifier.size(48.dp),
                            ) {
                                Icon(Icons.Rounded.Add, contentDescription = "More problems")
                            }
                        }
                        FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            listOf(10, 20, 30, 50).forEach { preset ->
                                FilterChip(
                                    selected = clampedCount == preset,
                                    onClick = { countText = preset.toString() },
                                    label = { Text("$preset") },
                                    shape = QBankTheme.shapes.pill,
                                    colors = QBankDefaults.filterChipColors(),
                                    border = QBankDefaults.filterChipBorder(clampedCount == preset),
                                )
                            }
                        }
                    }
                }
            }

            item(key = "topic_picker") {
                Surface(
                    shape = MaterialTheme.shapes.large,
                    color = MaterialTheme.colorScheme.surfaceContainerLow,
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Column(
                        modifier = Modifier.padding(14.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp),
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text("Subjects & topics", style = MaterialTheme.typography.titleSmall)
                                Text(
                                    text = if (cleanedTopicIds.isEmpty()) {
                                        "Pick topics with problems at ${tier.label} level"
                                    } else {
                                        "${cleanedTopicIds.size} selected"
                                    },
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                )
                            }
                            if (selectedIds.isNotEmpty()) {
                                TextButton(onClick = { selectedIds = emptySet() }) { Text("Clear") }
                            }
                        }

                        OutlinedTextField(
                            value = searchQuery,
                            onValueChange = { searchQuery = it },
                            placeholder = { Text("Filter subjects and topics…") },
                            leadingIcon = { Icon(Icons.Outlined.Search, contentDescription = null) },
                            trailingIcon = {
                                if (searchQuery.isNotEmpty()) {
                                    IconButton(onClick = { searchQuery = "" }) {
                                        Icon(Icons.Rounded.Close, contentDescription = "Clear search")
                                    }
                                }
                            },
                            singleLine = true,
                            shape = QBankTheme.shapes.pill,
                            colors = QBankDefaults.searchFieldColors(),
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("drill_set_editor_search"),
                        )

                        if (visibleTree.isEmpty()) {
                            Text(
                                text = "No topics have problems at ${tier.label} level matching this search.",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.padding(vertical = 8.dp),
                            )
                        } else {
                            val forceExpand = searchQuery.isNotBlank()
                            Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                                visibleTree.forEach { grp ->
                                    DrillBoardGroupBranch(
                                        group = grp,
                                        tier = tier,
                                        selectedIds = selectedIds,
                                        expandedKeys = expandedKeys,
                                        forceExpand = forceExpand,
                                        onToggleExpand = { k ->
                                            expandedKeys = if (k in expandedKeys) expandedKeys - k else expandedKeys + k
                                        },
                                        onToggleGroup = { checked -> toggleBoardGroup(grp, checked) },
                                        onToggleSubject = { s, checked -> toggleSubject(s, checked) },
                                        onToggleTopic = { t, checked -> toggleTopic(t, checked) },
                                        onToggleSubtopic = { t, sub, checked -> toggleSubtopic(t, sub, checked) },
                                    )
                                }
                            }
                        }
                    }
                }
            }

            if (isEditing && onDelete != null) {
                item(key = "delete_drill_set") {
                    FilledTonalButton(
                        onClick = { showDeleteConfirm = true },
                        shape = CircleShape,
                        colors = ButtonDefaults.filledTonalButtonColors(
                            containerColor = extras.badContainer,
                            contentColor = extras.bad,
                        ),
                        modifier = Modifier
                            .fillMaxWidth()
                            .heightIn(min = 48.dp)
                            .testTag("drill_set_editor_delete_button"),
                    ) {
                        Icon(Icons.Outlined.Delete, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(Modifier.width(6.dp))
                        Text("Delete this drill set")
                    }
                }
            }
        }
    }

    if (showDeleteConfirm && initialSet != null && onDelete != null) {
        AlertDialog(
            onDismissRequest = { showDeleteConfirm = false },
            title = { Text("Delete \"${initialSet.name}\"?") },
            text = { Text("Your drill history stays safe — only this custom drill set will be removed.") },
            confirmButton = {
                TextButton(
                    onClick = {
                        showDeleteConfirm = false
                        onDelete(initialSet.id)
                        onBack()
                    },
                ) { Text("Delete", color = extras.bad) }
            },
            dismissButton = {
                TextButton(onClick = { showDeleteConfirm = false }) { Text("Cancel") }
            },
        )
    }
}

@Composable
private fun DrillBoardGroupBranch(
    group: DrillSetEngine.DrillBoardGroup,
    tier: DrillTier,
    selectedIds: Set<String>,
    expandedKeys: Set<String>,
    forceExpand: Boolean,
    onToggleExpand: (String) -> Unit,
    onToggleGroup: (Boolean) -> Unit,
    onToggleSubject: (DrillSetEngine.DrillSubjectGroup, Boolean) -> Unit,
    onToggleTopic: (DrillSetEngine.DrillTopicOption, Boolean) -> Unit,
    onToggleSubtopic: (DrillSetEngine.DrillTopicOption, DrillSetEngine.DrillTopicOption, Boolean) -> Unit,
) {
    val gKey = "grp:${group.group}"
    val expanded = forceExpand || gKey in expandedKeys
    val allTopics = group.subjects.flatMap { it.topics }
    val groupState = topicsToggleState(allTopics, selectedIds)
    val groupCount = allTopics.sumOf { it.countFor(tier) }

    TreeTriRow(
        label = group.group,
        count = groupCount,
        depth = 0,
        hasChildren = true,
        expanded = expanded,
        toggleState = groupState,
        onToggleExpand = { onToggleExpand(gKey) },
        onToggleCheck = { onToggleGroup(groupState != ToggleableState.On) },
    )

    if (expanded) {
        group.subjects.forEach { subj ->
            val sKey = "subj:${group.group}|${subj.subject}"
            val sExpanded = forceExpand || sKey in expandedKeys
            val sState = topicsToggleState(subj.topics, selectedIds)
            val sCount = subj.topics.sumOf { it.countFor(tier) }

            TreeTriRow(
                label = subj.subject,
                count = sCount,
                depth = 1,
                hasChildren = true,
                expanded = sExpanded,
                toggleState = sState,
                onToggleExpand = { onToggleExpand(sKey) },
                onToggleCheck = { onToggleSubject(subj, sState != ToggleableState.On) },
            )

            if (sExpanded) {
                subj.topics.forEach { topic ->
                    val tKey = "top:${topic.id}"
                    val hasKids = topic.children.isNotEmpty()
                    val tExpanded = hasKids && (forceExpand || tKey in expandedKeys)
                    val tState = topicToggleState(topic, selectedIds)

                    TreeTriRow(
                        label = topic.title,
                        count = topic.countFor(tier),
                        depth = 2,
                        hasChildren = hasKids,
                        expanded = tExpanded,
                        toggleState = tState,
                        onToggleExpand = { onToggleExpand(tKey) },
                        onToggleCheck = { onToggleTopic(topic, tState != ToggleableState.On) },
                    )

                    if (tExpanded) {
                        topic.children.forEach { sub ->
                            val checked = topic.id in selectedIds || sub.id in selectedIds
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable { onToggleSubtopic(topic, sub, !checked) }
                                    .padding(start = 54.dp)
                                    .heightIn(min = 48.dp),
                                verticalAlignment = Alignment.CenterVertically,
                            ) {
                                Spacer(Modifier.width(40.dp))
                                Checkbox(
                                    checked = checked,
                                    onCheckedChange = { onToggleSubtopic(topic, sub, it) },
                                )
                                Text(
                                    text = sub.title,
                                    style = MaterialTheme.typography.bodySmall,
                                    maxLines = 2,
                                    overflow = TextOverflow.Ellipsis,
                                    modifier = Modifier.weight(1f).padding(horizontal = 4.dp),
                                )
                                Text(
                                    text = sub.countFor(tier).toString(),
                                    style = MaterialTheme.typography.labelSmall,
                                    color = if (checked) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant,
                                    modifier = Modifier.padding(end = 6.dp),
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun TreeTriRow(
    label: String,
    count: Int,
    depth: Int,
    hasChildren: Boolean,
    expanded: Boolean,
    toggleState: ToggleableState,
    onToggleExpand: () -> Unit,
    onToggleCheck: () -> Unit,
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onToggleCheck)
            .padding(start = (depth * 18).dp)
            .heightIn(min = 48.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        if (hasChildren) {
            IconButton(onClick = onToggleExpand, modifier = Modifier.size(40.dp)) {
                Icon(
                    imageVector = if (expanded) Icons.Rounded.ExpandLess else Icons.Rounded.ExpandMore,
                    contentDescription = if (expanded) "Collapse $label" else "Expand $label",
                    tint = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.size(20.dp),
                )
            }
        } else {
            Spacer(Modifier.width(40.dp))
        }
        TriStateCheckbox(state = toggleState, onClick = onToggleCheck)
        Text(
            text = label,
            style = if (depth == 0) MaterialTheme.typography.titleSmall else MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurface,
            maxLines = 2,
            overflow = TextOverflow.Ellipsis,
            modifier = Modifier.weight(1f).padding(horizontal = 4.dp),
        )
        Text(
            text = count.toString(),
            style = MaterialTheme.typography.labelSmall,
            color = if (toggleState != ToggleableState.Off) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(end = 6.dp),
        )
    }
}

private fun topicToggleState(topic: DrillSetEngine.DrillTopicOption, selectedIds: Set<String>): ToggleableState {
    if (topic.id in selectedIds) return ToggleableState.On
    val pickedKids = topic.children.count { it.id in selectedIds }
    return when {
        pickedKids == 0 -> ToggleableState.Off
        pickedKids == topic.children.size -> ToggleableState.On
        else -> ToggleableState.Indeterminate
    }
}

private fun topicsToggleState(topics: List<DrillSetEngine.DrillTopicOption>, selectedIds: Set<String>): ToggleableState {
    if (topics.isEmpty()) return ToggleableState.Off
    var anyOn = false
    var anyOff = false
    for (t in topics) {
        when (topicToggleState(t, selectedIds)) {
            ToggleableState.On -> anyOn = true
            ToggleableState.Off -> anyOff = true
            ToggleableState.Indeterminate -> return ToggleableState.Indeterminate
        }
    }
    return when {
        anyOn && anyOff -> ToggleableState.Indeterminate
        anyOn -> ToggleableState.On
        else -> ToggleableState.Off
    }
}
