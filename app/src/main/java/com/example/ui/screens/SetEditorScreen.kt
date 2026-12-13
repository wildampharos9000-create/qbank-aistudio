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
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.ExpandLess
import androidx.compose.material.icons.rounded.ExpandMore
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Verified
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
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
import com.example.domain.AttemptSummary
import com.example.domain.QuestionCard
import com.example.domain.ReviewSetEngine
import com.example.domain.SavedReviewSet
import com.example.domain.SrsState
import com.example.domain.Taxonomy
import com.example.domain.TopicNode
import com.example.ui.theme.QBankDefaults
import com.example.ui.theme.QBankTheme
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.text.NumberFormat
import java.util.UUID

private data class SetEditorStats(
    val nodeCounts: Map<String, Int>,
    val counts: ReviewSetEngine.SetCounts,
)

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun SetEditorScreen(
    initialSet: SavedReviewSet?,
    allCards: List<QuestionCard>,
    topicTree: List<TopicNode>,
    srsMap: Map<String, SrsState>,
    attemptMap: Map<String, AttemptSummary>,
    bookmarks: Set<String>,
    onBack: () -> Unit,
    onSave: (SavedReviewSet, Boolean) -> Unit,
    onDelete: ((String) -> Unit)? = null,
) {
    BackHandler(onBack = onBack)
    val nf = remember { NumberFormat.getIntegerInstance() }
    val extras = QBankTheme.extras
    val isEditing = initialSet != null
    val setId = remember(initialSet?.id) { initialSet?.id ?: UUID.randomUUID().toString().take(8) }

    var name by remember(setId) { mutableStateOf(initialSet?.name.orEmpty()) }
    var boardGroup by remember(setId) { mutableStateOf(initialSet?.boardGroup) }
    var cardIds by remember(setId) { mutableStateOf(initialSet?.cardIds) }
    var taxSel by remember(setId, topicTree) {
        val raw = initialSet?.taxSel.orEmpty().toMutableSet()
        // Upgrade legacy single subjectArea/topic sets into the 5-level tree picker.
        if (raw.isEmpty() && initialSet?.subjectArea != null) {
            val allSubjects = topicTree.flatMap { it.children }
            val match = allSubjects.firstOrNull { it.name.equals(initialSet.subjectArea, ignoreCase = true) }
            if (match != null) {
                if (!initialSet.topic.isNullOrBlank()) {
                    val tMatch = match.children.firstOrNull { it.name.equals(initialSet.topic, ignoreCase = true) }
                    if (tMatch != null) raw.add(ReviewSetEngine.nodeKey(tMatch))
                    else raw.add(ReviewSetEngine.nodeKey(match))
                } else {
                    raw.add(ReviewSetEngine.nodeKey(match))
                }
            }
        }
        mutableStateOf(ReviewSetEngine.normalizeSelection(topicTree, raw))
    }
    var includeMcq by remember(setId) { mutableStateOf(initialSet?.includeMcq ?: true) }
    var includeOpen by remember(setId) { mutableStateOf(initialSet?.includeOpen ?: true) }
    var includeVerified by remember(setId) { mutableStateOf(initialSet?.includeVerified ?: true) }
    var includeSourceOnly by remember(setId) { mutableStateOf(initialSet?.includeSourceOnly ?: true) }
    var includeWarned by remember(setId) { mutableStateOf(initialSet?.includeWarned ?: false) }
    var bookmarksOnly by remember(setId) { mutableStateOf(initialSet?.bookmarksOnly ?: false) }
    var mistakesOnly by remember(setId) { mutableStateOf(initialSet?.mistakesOnly ?: false) }
    var maxNewText by remember(setId) { mutableStateOf((initialSet?.maxNew ?: 20).toString()) }
    var maxRevText by remember(setId) { mutableStateOf((initialSet?.maxRev ?: 100).toString()) }

    var treeQuery by remember { mutableStateOf("") }
    var expandedKeys by remember { mutableStateOf(setOf<String>()) }
    var showDeleteConfirm by remember { mutableStateOf(false) }

    val parentMap = remember(topicTree) { ReviewSetEngine.buildParentMap(topicTree) }

    // Picker starts at the chosen board group's subjects, or the three board groups when none is chosen.
    val pickerRoots = remember(topicTree, boardGroup) {
        if (boardGroup != null) {
            topicTree.firstOrNull { it.name.equals(boardGroup, ignoreCase = true) }?.children.orEmpty()
        } else {
            topicTree
        }
    }

    val draftSet = remember(
        setId, name, boardGroup, cardIds, taxSel, includeMcq, includeOpen,
        includeVerified, includeSourceOnly, includeWarned, bookmarksOnly, mistakesOnly,
        maxNewText, maxRevText, initialSet,
    ) {
        val autoName = name.trim().ifEmpty {
            val taxSummary = ReviewSetEngine.summarizeTaxSelection(taxSel)
            when {
                taxSummary.isNotEmpty() -> taxSummary
                boardGroup != null -> "$boardGroup Card Set"
                cardIds != null -> "Picked cards (${cardIds!!.size})"
                else -> "Custom ME Set"
            }
        }
        SavedReviewSet(
            id = setId,
            name = autoName,
            boardGroup = boardGroup,
            subjectArea = null,
            topic = null,
            includeMcq = includeMcq,
            includeOpen = includeOpen,
            includeVerified = includeVerified,
            includeSourceOnly = includeSourceOnly,
            includeWarned = includeWarned,
            bookmarksOnly = bookmarksOnly,
            createdAt = initialSet?.createdAt ?: System.currentTimeMillis(),
            lastUsedAt = initialSet?.lastUsedAt ?: 0L,
            cardIds = cardIds,
            taxSel = taxSel.toList(),
            mistakesOnly = mistakesOnly,
            maxNew = maxNewText.toIntOrNull()?.coerceIn(0, 5000) ?: 20,
            maxRev = maxRevText.toIntOrNull()?.coerceIn(0, 5000) ?: 100,
            runQueue = initialSet?.runQueue.orEmpty(),
            runIndex = initialSet?.runIndex ?: 0,
            runResults = initialSet?.runResults.orEmpty(),
        )
    }

    val now = remember { System.currentTimeMillis() }

    // Heavy counting runs off the main thread and is keyed ONLY on filter fields —
    // typing a set name or session limits never triggers a recount.
    val stats by produceState<SetEditorStats?>(
        initialValue = null,
        allCards,
        topicTree,
        srsMap,
        attemptMap,
        bookmarks,
        boardGroup,
        cardIds,
        taxSel,
        includeMcq,
        includeOpen,
        includeVerified,
        includeSourceOnly,
        includeWarned,
        bookmarksOnly,
        mistakesOnly,
    ) {
        value = null
        val filterSnapshot = SavedReviewSet(
            id = setId,
            name = "",
            boardGroup = boardGroup,
            subjectArea = null,
            topic = null,
            includeMcq = includeMcq,
            includeOpen = includeOpen,
            includeVerified = includeVerified,
            includeSourceOnly = includeSourceOnly,
            includeWarned = includeWarned,
            bookmarksOnly = bookmarksOnly,
            cardIds = cardIds,
            taxSel = taxSel.toList(),
            mistakesOnly = mistakesOnly,
        )
        value = withContext(Dispatchers.Default) {
            val byId = allCards.associateBy { it.id }
            val eligibleBeforeTree = ReviewSetEngine.matchingCards(
                set = filterSnapshot,
                allCards = allCards,
                cardsById = byId,
                topicTree = topicTree,
                srsMap = srsMap,
                attemptMap = attemptMap,
                bookmarks = bookmarks,
                now = now,
                excludeHidden = false,
                ignoreTaxSelection = true,
            )
            val nodeCounts = ReviewSetEngine.countEligibleByNode(
                topicTree,
                eligibleBeforeTree.mapTo(HashSet()) { it.id },
            )
            val matching = ReviewSetEngine.matchingCards(
                set = filterSnapshot,
                allCards = allCards,
                cardsById = byId,
                topicTree = topicTree,
                srsMap = srsMap,
                attemptMap = attemptMap,
                bookmarks = bookmarks,
                now = now,
                excludeHidden = false,
                ignoreTaxSelection = false,
            )
            val counts = ReviewSetEngine.countSet(matching, srsMap, now)
            SetEditorStats(nodeCounts = nodeCounts, counts = counts)
        }
    }

    val nodeCounts = stats?.nodeCounts
    val counts = stats?.counts

    val visibleTree = remember(pickerRoots, treeQuery, nodeCounts) {
        val q = treeQuery.trim().lowercase()
        fun filterNode(node: TopicNode): TopicNode? {
            val selfMatch = q.isEmpty() || node.name.lowercase().contains(q)
            val filteredChildren = node.children.mapNotNull { filterNode(it) }
            val eligible = nodeCounts?.get(ReviewSetEngine.nodeKey(node)) ?: node.cardIds.size
            if (q.isEmpty() && nodeCounts != null && eligible <= 0) return null
            return when {
                selfMatch -> node.copy(children = if (q.isEmpty()) filteredChildren else node.children)
                filteredChildren.isNotEmpty() -> node.copy(children = filteredChildren)
                else -> null
            }
        }
        pickerRoots.mapNotNull { filterNode(it) }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = if (isEditing) "Edit card set" else "New card set",
                        style = MaterialTheme.typography.titleLarge,
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onBack, modifier = Modifier.testTag("set_editor_back_button")) {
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
                        text = if (counts == null) {
                            "Counting…"
                        } else {
                            "${nf.format(counts.total)} cards · ${nf.format(counts.due)} due · ${nf.format(counts.fresh)} new"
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
                            shape = CircleShape,
                            modifier = Modifier
                                .weight(1f)
                                .heightIn(min = 50.dp)
                                .testTag("set_editor_save_button"),
                        ) {
                            Text(if (isEditing) "Save" else "Create")
                        }
                        Button(
                            onClick = { onSave(draftSet, true) },
                            enabled = (counts?.total ?: 0) > 0,
                            shape = CircleShape,
                            modifier = Modifier
                                .weight(1f)
                                .heightIn(min = 50.dp)
                                .testTag("set_editor_save_study_button"),
                        ) {
                            Icon(Icons.Rounded.PlayArrow, contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(Modifier.width(4.dp))
                            Text("Save & study")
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
                                text = "In progress (${initialSet.runDoneCount}/${initialSet.runQueue.size}). Answered cards stay; rest redeal.",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurface,
                            )
                        }
                    }
                }
            }

            item(key = "name_field") {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedTextField(
                        value = name,
                        onValueChange = { name = it },
                        label = { Text("Set name") },
                        placeholder = { Text("e.g. Thermo Fact-Verified") },
                        singleLine = true,
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("set_editor_name_input"),
                        shape = MaterialTheme.shapes.medium,
                    )
                }
            }

            if (cardIds != null) {
                item(key = "fixed_scope_banner") {
                    Surface(
                        shape = MaterialTheme.shapes.large,
                        color = MaterialTheme.colorScheme.surfaceContainerLow,
                        modifier = Modifier.fillMaxWidth(),
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 16.dp, vertical = 12.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                                Text("Picked card list", style = MaterialTheme.typography.titleSmall)
                                Text(
                                    text = "${nf.format(cardIds!!.size)} cards from browser",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                )
                            }
                            TextButton(onClick = { cardIds = null }) {
                                Text("Clear")
                            }
                        }
                    }
                }
            }

            item(key = "board_group") {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(
                        text = "BOARD GROUP",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                    FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        FilterChip(
                            selected = boardGroup == null,
                            onClick = { boardGroup = null },
                            label = { Text("All") },
                            shape = QBankTheme.shapes.pill,
                            colors = QBankDefaults.filterChipColors(),
                        )
                        Taxonomy.BOARD_GROUPS.forEach { g ->
                            FilterChip(
                                selected = boardGroup == g,
                                onClick = {
                                    val next = if (boardGroup == g) null else g
                                    boardGroup = next
                                    if (next != null) {
                                        taxSel = taxSel.filterTo(LinkedHashSet()) { k ->
                                            k == next || k.startsWith("$next|")
                                        }
                                    }
                                },
                                label = { Text(g) },
                                shape = QBankTheme.shapes.pill,
                                colors = QBankDefaults.filterChipColors(),
                            )
                        }
                    }
                }
            }

            // Collapsible 5-level filing tree picker
            item(key = "topic_tree_picker") {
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
                                val summary = ReviewSetEngine.summarizeTaxSelection(taxSel)
                                Text(
                                    text = if (summary.isEmpty()) "All subjects" else summary,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    maxLines = 2,
                                    overflow = TextOverflow.Ellipsis,
                                )
                            }
                            if (taxSel.isNotEmpty()) {
                                TextButton(onClick = { taxSel = emptySet() }) {
                                    Text("Clear")
                                }
                            }
                        }

                        OutlinedTextField(
                            value = treeQuery,
                            onValueChange = { treeQuery = it },
                            placeholder = { Text("Filter topics…") },
                            leadingIcon = { Icon(Icons.Outlined.Search, contentDescription = null) },
                            trailingIcon = {
                                if (treeQuery.isNotEmpty()) {
                                    IconButton(onClick = { treeQuery = "" }) {
                                        Icon(Icons.Rounded.Close, contentDescription = "Clear topic filter")
                                    }
                                }
                            },
                            singleLine = true,
                            shape = QBankTheme.shapes.pill,
                            colors = QBankDefaults.searchFieldColors(),
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("set_editor_tree_search"),
                        )

                        if (visibleTree.isEmpty()) {
                            Text(
                                text = "No matching topics.",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.padding(vertical = 8.dp),
                            )
                        } else {
                            Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                                visibleTree.forEach { rootNode ->
                                    TopicPickerBranch(
                                        node = rootNode,
                                        depth = 0,
                                        selected = taxSel,
                                        expandedKeys = expandedKeys,
                                        forceExpand = treeQuery.isNotBlank(),
                                        nodeCounts = nodeCounts,
                                        onToggleCheck = { n, checked ->
                                            taxSel = ReviewSetEngine.toggleSubtree(n, checked, taxSel, parentMap)
                                        },
                                        onToggleExpand = { k ->
                                            expandedKeys = if (k in expandedKeys) expandedKeys - k else expandedKeys + k
                                        },
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // Card types & answer quality
            item(key = "types_and_quality") {
                Surface(
                    shape = MaterialTheme.shapes.large,
                    color = MaterialTheme.colorScheme.surfaceContainerLow,
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Column(
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp),
                        verticalArrangement = Arrangement.spacedBy(4.dp),
                    ) {
                        Text(
                            text = "CARD TYPES",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                        EditorSwitchRow("MCQ", includeMcq) { includeMcq = it }
                        EditorSwitchRow("Problem solving", includeOpen) { includeOpen = it }

                        HorizontalDivider(
                            modifier = Modifier.padding(vertical = 6.dp),
                            color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f),
                        )

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            Text(
                                text = "ANSWER QUALITY",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                            )
                            val isConfirmedOnly = includeVerified && !includeSourceOnly && !includeWarned
                            FilterChip(
                                selected = isConfirmedOnly,
                                onClick = {
                                    if (isConfirmedOnly) {
                                        includeVerified = true
                                        includeSourceOnly = true
                                        includeWarned = false
                                    } else {
                                        includeVerified = true
                                        includeSourceOnly = false
                                        includeWarned = false
                                    }
                                },
                                label = { Text("Confirmed only", style = MaterialTheme.typography.labelSmall) },
                                leadingIcon = {
                                    Icon(
                                        imageVector = Icons.Rounded.Verified,
                                        contentDescription = null,
                                        modifier = Modifier.size(16.dp),
                                    )
                                },
                                shape = QBankTheme.shapes.pill,
                                colors = QBankDefaults.filterChipColors(),
                                modifier = Modifier.testTag("set_editor_confirmed_only_chip"),
                            )
                        }
                        EditorSwitchRow("Verified", includeVerified) { includeVerified = it }
                        EditorSwitchRow("Source-only", includeSourceOnly) { includeSourceOnly = it }
                        EditorSwitchRow("Warned / disputed", includeWarned) { includeWarned = it }

                        HorizontalDivider(
                            modifier = Modifier.padding(vertical = 6.dp),
                            color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f),
                        )

                        Text(
                            text = "FILTERS",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                        EditorSwitchRow("Bookmarked only", bookmarksOnly) { bookmarksOnly = it }
                        EditorSwitchRow("Missed last attempt", mistakesOnly) { mistakesOnly = it }
                    }
                }
            }

            // Session limits
            item(key = "session_limits") {
                Surface(
                    shape = MaterialTheme.shapes.large,
                    color = MaterialTheme.colorScheme.surfaceContainerLow,
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp),
                    ) {
                        Text(
                            text = "SESSION LIMITS",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(12.dp),
                        ) {
                            OutlinedTextField(
                                value = maxNewText,
                                onValueChange = { maxNewText = it.filter(Char::isDigit).take(4) },
                                label = { Text("Max new") },
                                singleLine = true,
                                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                                modifier = Modifier.weight(1f),
                                shape = MaterialTheme.shapes.medium,
                            )
                            OutlinedTextField(
                                value = maxRevText,
                                onValueChange = { maxRevText = it.filter(Char::isDigit).take(4) },
                                label = { Text("Max due reviews") },
                                singleLine = true,
                                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                                modifier = Modifier.weight(1f),
                                shape = MaterialTheme.shapes.medium,
                            )
                        }
                    }
                }
            }

            if (isEditing && onDelete != null) {
                item(key = "delete_set_action") {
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
                            .testTag("set_editor_delete_button"),
                    ) {
                        Icon(Icons.Outlined.Delete, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(Modifier.width(6.dp))
                        Text("Delete set")
                    }
                }
            }
        }
    }

    if (showDeleteConfirm && initialSet != null && onDelete != null) {
        AlertDialog(
            onDismissRequest = { showDeleteConfirm = false },
            title = { Text("Delete \"${initialSet.name}\"?") },
            text = { Text("Card progress is kept.") },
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
private fun TopicPickerBranch(
    node: TopicNode,
    depth: Int,
    selected: Set<String>,
    expandedKeys: Set<String>,
    forceExpand: Boolean,
    nodeCounts: Map<String, Int>?,
    onToggleCheck: (TopicNode, Boolean) -> Unit,
    onToggleExpand: (String) -> Unit,
) {
    val key = ReviewSetEngine.nodeKey(node)
    val checkState = ReviewSetEngine.nodeCheckState(node, selected)
    val toggleState = when (checkState) {
        ReviewSetEngine.CheckState.ON -> ToggleableState.On
        ReviewSetEngine.CheckState.MIXED -> ToggleableState.Indeterminate
        ReviewSetEngine.CheckState.OFF -> ToggleableState.Off
    }
    val hasChildren = node.children.isNotEmpty()
    val expanded = hasChildren && (forceExpand || key in expandedKeys)
    val eligibleCount = nodeCounts?.get(key)

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable {
                val nextChecked = checkState != ReviewSetEngine.CheckState.ON
                onToggleCheck(node, nextChecked)
            }
            .padding(start = (depth * 18).dp)
            .heightIn(min = 48.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        if (hasChildren) {
            IconButton(
                onClick = { onToggleExpand(key) },
                modifier = Modifier.size(40.dp),
            ) {
                Icon(
                    imageVector = if (expanded) Icons.Rounded.ExpandLess else Icons.Rounded.ExpandMore,
                    contentDescription = if (expanded) "Collapse ${node.name}" else "Expand ${node.name}",
                    tint = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.size(20.dp),
                )
            }
        } else {
            Spacer(Modifier.width(40.dp))
        }

        TriStateCheckbox(
            state = toggleState,
            onClick = {
                val nextChecked = checkState != ReviewSetEngine.CheckState.ON
                onToggleCheck(node, nextChecked)
            },
        )

        Text(
            text = node.name,
            style = if (depth == 0) MaterialTheme.typography.titleSmall else MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurface,
            maxLines = 2,
            overflow = TextOverflow.Ellipsis,
            modifier = Modifier
                .weight(1f)
                .padding(horizontal = 4.dp),
        )

        Text(
            text = eligibleCount?.toString() ?: "…",
            style = MaterialTheme.typography.labelSmall,
            color = if (checkState != ReviewSetEngine.CheckState.OFF) {
                MaterialTheme.colorScheme.primary
            } else {
                MaterialTheme.colorScheme.onSurfaceVariant
            },
            modifier = Modifier.padding(end = 6.dp),
        )
    }

    if (expanded) {
        node.children.forEach { child ->
            TopicPickerBranch(
                node = child,
                depth = depth + 1,
                selected = selected,
                expandedKeys = expandedKeys,
                forceExpand = forceExpand,
                nodeCounts = nodeCounts,
                onToggleCheck = onToggleCheck,
                onToggleExpand = onToggleExpand,
            )
        }
    }
}

@Composable
private fun EditorSwitchRow(
    label: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .heightIn(min = 48.dp)
            .clickable { onCheckedChange(!checked) },
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text(label, style = MaterialTheme.typography.bodyMedium, modifier = Modifier.weight(1f))
        Switch(checked = checked, onCheckedChange = onCheckedChange)
    }
}
