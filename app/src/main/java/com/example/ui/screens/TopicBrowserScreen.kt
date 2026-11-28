package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.clickable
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
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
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

/**
 * Walk the filing tree (board group, subject, topic, subtopic, sub-subtopic) and study the cards filed at any
 * level. Each row shows how many cards sit there and how many have been tried.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TopicBrowserScreen(
    tree: List<TopicNode>,
    attempts: Map<String, AttemptSummary>,
    onBack: () -> Unit,
    onStudy: (TopicNode) -> Unit,
    onMakeReviewSet: (name: String, cardIds: List<String>) -> Unit,
) {
    var path by rememberSaveable { mutableStateOf(listOf<String>()) }
    var query by rememberSaveable { mutableStateOf("") }
    var makeSetNode by remember { mutableStateOf<TopicNode?>(null) }

    // Resolve the current node from the saved path; a stale path falls back to the top.
    val trail = remember(tree, path) {
        val out = mutableListOf<TopicNode>()
        var level = tree
        for (name in path) {
            val n = level.firstOrNull { it.name == name } ?: break
            out += n
            level = n.children
        }
        out
    }
    val current = trail.lastOrNull()
    val children = current?.children ?: tree
    val shown = remember(children, query) {
        val q = query.trim().lowercase()
        if (q.isEmpty()) children else children.filter { it.name.lowercase().contains(q) }
    }

    val goUp = {
        query = ""
        path = trail.dropLast(1).map { it.name }
    }
    BackHandler(onBack = { if (trail.isEmpty()) onBack() else goUp() })

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(current?.name ?: "Browse by subject", style = MaterialTheme.typography.titleMedium, maxLines = 1, overflow = TextOverflow.Ellipsis)
                        Text(
                            text = if (trail.size > 1) trail.dropLast(1).joinToString(" › ") { it.name }
                            else if (current == null) "Board groups" else Taxonomy.LEVEL_NAMES.getOrElse(trail.size) { "" } + "s",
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
                            modifier = Modifier.fillMaxWidth().heightIn(min = 50.dp).testTag("topic_study_button"),
                        ) {
                            Icon(Icons.Rounded.PlayArrow, contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(Modifier.width(6.dp))
                            Text("Study ${current.cardIds.size} cards ($tried tried)")
                        }
                        FilledTonalButton(
                            onClick = { makeSetNode = current },
                            shape = CircleShape,
                            modifier = Modifier.fillMaxWidth().heightIn(min = 48.dp).testTag("topic_make_set_button"),
                        ) {
                            Icon(Icons.AutoMirrored.Rounded.PlaylistAdd, contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(Modifier.width(6.dp))
                            Text("Make a review set from these ${current.cardIds.size} cards")
                        }
                    }
                }
            }
            if (children.size > 8) {
                item(key = "topic_filter") {
                    OutlinedTextField(
                        value = query,
                        onValueChange = { query = it },
                        modifier = Modifier.fillMaxWidth().testTag("topic_filter_input"),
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
                TopicRow(
                    node = node,
                    attempts = attempts,
                    onOpen = {
                        if (node.children.isEmpty()) onStudy(node)
                        else {
                            query = ""
                            path = node.path
                        }
                    },
                    onMakeSet = { makeSetNode = node },
                )
            }
        }
    }

    makeSetNode?.let { target ->
        MakeReviewSetDialog(
            cardCount = target.cardIds.size,
            defaultName = target.path.joinToString(" › "),
            onDismiss = { makeSetNode = null },
            onConfirm = { chosenName ->
                onMakeReviewSet(chosenName, target.cardIds)
                makeSetNode = null
            },
        )
    }
}

@Composable
private fun TopicRow(
    node: TopicNode,
    attempts: Map<String, AttemptSummary>,
    onOpen: () -> Unit,
    onMakeSet: () -> Unit,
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
    Surface(
        shape = MaterialTheme.shapes.large,
        color = MaterialTheme.colorScheme.surfaceContainerLow,
        modifier = Modifier.fillMaxWidth(),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clickable(onClick = onOpen)
                .padding(horizontal = 16.dp, vertical = 12.dp)
                .testTag("topic_row_${node.path.joinToString("_")}"),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(node.name, style = MaterialTheme.typography.titleSmall, maxLines = 2, overflow = TextOverflow.Ellipsis)
                Text(
                    text = buildString {
                        append("$total cards")
                        if (node.children.isNotEmpty()) append(" · ${node.children.size} inside")
                        if (tried > 0) append(" · $tried tried, ${right * 100 / tried}% right last time")
                    },
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
                if (tried > 0) {
                    LinearProgressIndicator(
                        progress = { tried.toFloat() / total },
                        modifier = Modifier.fillMaxWidth().height(4.dp).clip(CircleShape),
                        color = extras.good,
                        trackColor = MaterialTheme.colorScheme.surfaceContainerHighest,
                    )
                }
            }
            if (node.children.isEmpty()) {
                IconButton(onClick = onMakeSet) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Rounded.PlaylistAdd,
                        contentDescription = "Make a review set from ${node.name}",
                        tint = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
            }
            Icon(
                imageVector = if (node.children.isEmpty()) Icons.Rounded.PlayArrow else Icons.AutoMirrored.Rounded.KeyboardArrowRight,
                contentDescription = if (node.children.isEmpty()) "Study" else "Open",
                tint = MaterialTheme.colorScheme.primary,
            )
        }
    }
}
