package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.clickable
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.layout.Arrangement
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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.KeyboardArrowRight
import androidx.compose.material.icons.automirrored.rounded.PlaylistAdd
import androidx.compose.material.icons.outlined.DriveFileRenameOutline
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.MoreVert
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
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
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.domain.AttemptSummary
import com.example.domain.Taxonomy
import com.example.domain.TopicNode
import com.example.ui.components.EmptyStateBlock
import com.example.ui.components.MakeReviewSetDialog
import com.example.ui.theme.QBankDefaults
import com.example.ui.theme.QBankTheme
import java.text.NumberFormat

/**
 * Walk the 5-level filing outline (Board group › Subject › Topic › Subtopic › Sub-subtopic)
 * and study, make a card set, or rename a topic/subtopic/sub-subtopic at any level.
 */
@OptIn(ExperimentalMaterial3Api::class, ExperimentalFoundationApi::class)
@Composable
fun TopicBrowserScreen(
    tree: List<TopicNode>,
    attempts: Map<String, AttemptSummary>,
    onBack: () -> Unit,
    onStudy: (TopicNode) -> Unit,
    onMakeReviewSet: (name: String, cardIds: List<String>) -> Unit,
    onRenameNode: (nodePath: List<String>, newName: String) -> Unit,
) {
    val nf = remember { NumberFormat.getIntegerInstance() }
    var path by rememberSaveable { mutableStateOf(listOf<String>()) }
    var query by rememberSaveable { mutableStateOf("") }
    var makeSetNode by remember { mutableStateOf<TopicNode?>(null) }
    var optionsNode by remember { mutableStateOf<TopicNode?>(null) }
    var renameInputNode by remember { mutableStateOf<TopicNode?>(null) }
    var renameDraft by remember { mutableStateOf("") }
    var renameConfirmTarget by remember { mutableStateOf<Pair<TopicNode, String>?>(null) }

    // When scoped to a single study mode (1 board group), start directly at its subjects.
    val singleGroupRoot = remember(tree) { if (tree.size == 1) tree.first() else null }
    val rootNodes = singleGroupRoot?.children ?: tree

    // Resolve the current node from the saved path; a stale path falls back to the top.
    val trail = remember(rootNodes, path) {
        val out = mutableListOf<TopicNode>()
        var level = rootNodes
        for (name in path) {
            val n = level.firstOrNull { it.name == name } ?: break
            out += n
            level = n.children
        }
        out
    }
    val current = trail.lastOrNull() ?: singleGroupRoot
    val children = trail.lastOrNull()?.children ?: rootNodes
    val shown = remember(children, query) {
        val q = query.trim().lowercase()
        if (q.isEmpty()) children else children.filter { it.name.lowercase().contains(q) }
    }

    val goUp = {
        query = ""
        path = trail.dropLast(1).map { it.name }
    }
    BackHandler(onBack = { if (trail.isEmpty()) onBack() else goUp() })

    val headerSubtitle = remember(trail, singleGroupRoot, tree.size, rootNodes.size) {
        val depth = trail.size + if (singleGroupRoot != null) 1 else 0
        val nextLevelPlural = Taxonomy.LEVEL_PLURALS.getOrNull(depth) ?: "Cards"
        when {
            trail.isEmpty() && singleGroupRoot != null -> "${rootNodes.size} subjects"
            trail.isEmpty() -> "${tree.size} board groups"
            depth == 1 -> nextLevelPlural
            else -> {
                val parentNames = buildList {
                    if (singleGroupRoot != null) add(singleGroupRoot.name)
                    addAll(trail.dropLast(1).map { it.name })
                }
                "${parentNames.joinToString(" › ")} · $nextLevelPlural"
            }
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(
                            text = if (trail.isEmpty() && singleGroupRoot != null) {
                                "${singleGroupRoot.name} subjects"
                            } else {
                                current?.name ?: "Browse by subject"
                            },
                            style = MaterialTheme.typography.titleMedium,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                        )
                        Text(
                            text = headerSubtitle,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                        )
                    }
                },
                navigationIcon = {
                    IconButton(
                        onClick = { if (trail.isEmpty()) onBack() else goUp() },
                        modifier = Modifier.testTag("topic_back_button"),
                    ) {
                        Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Back")
                    }
                },
                colors = QBankDefaults.topAppBarColors(),
            )
        },
        containerColor = MaterialTheme.colorScheme.surface,
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(
                start = 16.dp,
                end = 16.dp,
                top = innerPadding.calculateTopPadding() + 8.dp,
                bottom = innerPadding.calculateBottomPadding() + 28.dp,
            ),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            if (current != null) {
                item(key = "study_here") {
                    val tried = current.cardIds.count { attempts[it] != null }
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Button(
                            onClick = { onStudy(current) },
                            shape = CircleShape,
                            modifier = Modifier
                                .fillMaxWidth()
                                .heightIn(min = 50.dp)
                                .testTag("topic_study_button"),
                        ) {
                            Icon(Icons.Rounded.PlayArrow, contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(Modifier.width(6.dp))
                            Text("Study ${nf.format(current.cardIds.size)} cards (${nf.format(tried)} tried)")
                        }
                        FilledTonalButton(
                            onClick = { makeSetNode = current },
                            shape = CircleShape,
                            modifier = Modifier
                                .fillMaxWidth()
                                .heightIn(min = 48.dp)
                                .testTag("topic_make_set_button"),
                        ) {
                            Icon(Icons.AutoMirrored.Rounded.PlaylistAdd, contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(Modifier.width(6.dp))
                            Text("Make a card set from these ${nf.format(current.cardIds.size)} cards")
                        }
                    }
                }
            }
            if (children.size > 8) {
                item(key = "topic_filter") {
                    OutlinedTextField(
                        value = query,
                        onValueChange = { query = it },
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("topic_filter_input"),
                        placeholder = { Text("Filter ${children.size}…") },
                        leadingIcon = { Icon(Icons.Outlined.Search, contentDescription = null) },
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
                }
            }
            if (tree.isEmpty()) {
                item(key = "loading") {
                    EmptyStateBlock(
                        icon = Icons.Outlined.Search,
                        title = "Loading the outline",
                        subtitle = "The question bank is still loading.",
                    )
                }
            }
            items(shown, key = { it.path.joinToString("|") }) { node ->
                val canRename = node.path.size in 3..5
                TopicRow(
                    node = node,
                    attempts = attempts,
                    nf = nf,
                    onOpen = {
                        if (node.children.isEmpty()) onStudy(node)
                        else {
                            query = ""
                            path = node.path
                        }
                    },
                    onLongPress = if (canRename) {
                        {
                            renameDraft = node.name
                            renameInputNode = node
                        }
                    } else null,
                    onOpenOptions = { optionsNode = node },
                )
            }
        }
    }

    optionsNode?.let { target ->
        val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
        val canRename = target.path.size in 3..5
        val levelLabel = Taxonomy.LEVEL_NAMES.getOrNull(target.path.size - 1) ?: "Topic"
        ModalBottomSheet(
            onDismissRequest = { optionsNode = null },
            sheetState = sheetState,
            containerColor = MaterialTheme.colorScheme.surfaceContainerLow,
            shape = QBankTheme.shapes.bottomSheet,
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp)
                    .padding(bottom = 28.dp),
                verticalArrangement = Arrangement.spacedBy(4.dp),
            ) {
                Text(target.name, style = MaterialTheme.typography.titleLarge, maxLines = 2, overflow = TextOverflow.Ellipsis)
                Text(
                    text = "$levelLabel · ${nf.format(target.cardIds.size)} cards",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
                Spacer(Modifier.height(8.dp))
                TopicOptionRow(
                    icon = Icons.Rounded.PlayArrow,
                    title = "Study these (${nf.format(target.cardIds.size)} cards)",
                    onClick = {
                        optionsNode = null
                        onStudy(target)
                    },
                )
                TopicOptionRow(
                    icon = Icons.AutoMirrored.Rounded.PlaylistAdd,
                    title = "Make a card set",
                    onClick = {
                        optionsNode = null
                        makeSetNode = target
                    },
                )
                if (canRename) {
                    TopicOptionRow(
                        icon = Icons.Outlined.DriveFileRenameOutline,
                        title = "Rename…",
                        onClick = {
                            optionsNode = null
                            renameDraft = target.name
                            renameInputNode = target
                        },
                    )
                }
            }
        }
    }

    renameInputNode?.let { target ->
        val levelLabel = Taxonomy.LEVEL_NAMES.getOrNull(target.path.size - 1)?.lowercase() ?: "topic"
        AlertDialog(
            onDismissRequest = { renameInputNode = null },
            title = { Text("Rename $levelLabel") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(
                        text = "Updates ${nf.format(target.cardIds.size)} cards under \"${target.name}\".",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                    OutlinedTextField(
                        value = renameDraft,
                        onValueChange = { renameDraft = it },
                        label = { Text("New name") },
                        singleLine = true,
                        shape = MaterialTheme.shapes.medium,
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("topic_rename_input"),
                    )
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        val cleaned = if (target.path.size == 5) {
                            renameDraft.replace(";", ",").trim()
                        } else {
                            renameDraft.trim()
                        }
                        if (cleaned.isNotEmpty() && cleaned != target.name) {
                            renameInputNode = null
                            renameConfirmTarget = target to cleaned
                        }
                    },
                    enabled = renameDraft.trim().isNotEmpty() && renameDraft.trim() != target.name,
                    shape = CircleShape,
                ) {
                    Text("Next")
                }
            },
            dismissButton = {
                TextButton(onClick = { renameInputNode = null }) { Text("Cancel") }
            },
        )
    }

    renameConfirmTarget?.let { (target, newName) ->
        AlertDialog(
            onDismissRequest = { renameConfirmTarget = null },
            title = { Text("Rename \"${target.name}\" on ${nf.format(target.cardIds.size)} cards?") },
            text = {
                Text("All ${nf.format(target.cardIds.size)} cards here will be updated to \"$newName\".")
            },
            confirmButton = {
                Button(
                    onClick = {
                        onRenameNode(target.path, newName)
                        renameConfirmTarget = null
                    },
                    shape = CircleShape,
                    modifier = Modifier.testTag("topic_rename_confirm_button"),
                ) {
                    Text("Rename")
                }
            },
            dismissButton = {
                TextButton(onClick = { renameConfirmTarget = null }) { Text("Cancel") }
            },
        )
    }

    makeSetNode?.let { target ->
        MakeReviewSetDialog(
            cardCount = target.cardIds.size,
            defaultName = target.path.drop(if (target.path.size >= 2) 1 else 0).joinToString(" › "),
            onDismiss = { makeSetNode = null },
            onConfirm = { chosenName ->
                onMakeReviewSet(chosenName, target.cardIds)
                makeSetNode = null
            },
        )
    }
}

@OptIn(ExperimentalFoundationApi::class)
@Composable
private fun TopicRow(
    node: TopicNode,
    attempts: Map<String, AttemptSummary>,
    nf: NumberFormat,
    onOpen: () -> Unit,
    onLongPress: (() -> Unit)?,
    onOpenOptions: () -> Unit,
) {
    val extras = QBankTheme.extras
    val total = node.cardIds.size
    var tried = 0
    var right = 0
    for (id in node.cardIds) {
        val a = attempts[id] ?: continue
        tried++
        if (a.lastCorrect) right++
    }
    val childLevelWord = Taxonomy.LEVEL_PLURALS.getOrNull(node.path.size)?.lowercase() ?: "inside"
    Surface(
        shape = MaterialTheme.shapes.large,
        color = MaterialTheme.colorScheme.surfaceContainerLow,
        modifier = Modifier
            .fillMaxWidth()
            .clip(MaterialTheme.shapes.large),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .combinedClickable(
                    onClick = onOpen,
                    onLongClick = onLongPress,
                )
                .padding(start = 16.dp, end = 6.dp, top = 12.dp, bottom = 12.dp)
                .testTag("topic_row_${node.path.joinToString("_")}"),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(6.dp),
        ) {
            Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(node.name, style = MaterialTheme.typography.titleSmall, maxLines = 2, overflow = TextOverflow.Ellipsis)
                Text(
                    text = buildString {
                        append("${nf.format(total)} cards")
                        if (node.children.isNotEmpty()) append(" · ${node.children.size} $childLevelWord")
                        if (tried > 0) append(" · ${nf.format(tried)} tried, ${right * 100 / tried}% right")
                    },
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
                if (tried > 0 && total > 0) {
                    LinearProgressIndicator(
                        progress = { (tried.toFloat() / total).coerceIn(0f, 1f) },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(4.dp)
                            .clip(CircleShape),
                        color = extras.good,
                        trackColor = MaterialTheme.colorScheme.surfaceContainerHighest,
                    )
                }
            }
            IconButton(
                onClick = onOpenOptions,
                modifier = Modifier.testTag("topic_menu_${node.path.joinToString("_")}"),
            ) {
                Icon(
                    imageVector = Icons.Rounded.MoreVert,
                    contentDescription = "Options for ${node.name}",
                    tint = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
            Icon(
                imageVector = if (node.children.isEmpty()) Icons.Rounded.PlayArrow else Icons.AutoMirrored.Rounded.KeyboardArrowRight,
                contentDescription = if (node.children.isEmpty()) "Study" else "Open",
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.padding(end = 6.dp),
            )
        }
    }
}

@Composable
private fun TopicOptionRow(
    icon: ImageVector,
    title: String,
    onClick: () -> Unit,
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(MaterialTheme.shapes.small)
            .clickable(onClick = onClick)
            .heightIn(min = 50.dp)
            .padding(horizontal = 8.dp, vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(14.dp),
    ) {
        Icon(
            imageVector = icon,
            contentDescription = title,
            tint = MaterialTheme.colorScheme.primary,
            modifier = Modifier.size(22.dp),
        )
        Text(title, style = MaterialTheme.typography.titleSmall)
    }
}
