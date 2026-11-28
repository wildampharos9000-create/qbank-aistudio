package com.example.ui.screens

import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.MenuBook
import androidx.compose.material.icons.outlined.Circle
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.ExpandLess
import androidx.compose.material.icons.rounded.ExpandMore
import androidx.compose.material.icons.rounded.School
import androidx.compose.material3.Button
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.domain.PrimerNoteMeta
import com.example.domain.ReadingProgress
import com.example.domain.Taxonomy
import com.example.ui.components.EmptyStateBlock
import com.example.ui.components.HeroCardContainer
import com.example.ui.components.SectionHeader
import com.example.ui.components.StatusPill

/**
 * Review = lessons to go through in order. Out of semester these are the reading packs;
 * in semester, class lectures join them. Card sets and decks live on the Cards tab.
 */
@Composable
fun ReviewPathScreen(
    notes: List<PrimerNoteMeta>,
    reading: ReadingProgress,
    contentPadding: PaddingValues,
    onOpenNote: (PrimerNoteMeta) -> Unit,
    onSetDone: (String, Boolean) -> Unit,
    modifier: Modifier = Modifier,
) {
    // notes_index.json is already in curriculum order (board group, course, lesson).
    val packs = remember(notes) { notes.filter { it.type == "pack" } }
    val lectures = remember(notes) { notes.filter { it.type == "lecture" } }
    val bySubject = remember(packs) {
        val groupRank = { g: String -> Taxonomy.GROUPS.indexOf(g).let { if (it < 0) 99 else it } }
        packs.groupBy { it.boardGroup to it.subject }.entries
            .sortedBy { groupRank(it.key.first) }
            .groupBy({ it.key.first }, { it.key.second to it.value })
    }
    val lastPack = remember(packs, reading.lastPath) { packs.firstOrNull { it.path == reading.lastPath } }
    val nextPack = remember(packs, reading.done, lastPack) {
        lastPack?.takeIf { it.path !in reading.done }
            ?: packs.firstOrNull { it.path !in reading.done }
    }
    val doneCount = packs.count { it.path in reading.done }
    var openSubject by rememberSaveable { mutableStateOf(nextPack?.let { "${it.boardGroup}|${it.subject}" }) }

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
        item(key = "review_continue") {
            HeroCardContainer {
                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text(
                        text = if (nextPack == lastPack && lastPack != null) "CONTINUE READING" else "NEXT READING PACK",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.primary,
                    )
                    Text(
                        text = nextPack?.title ?: if (packs.isEmpty()) "No reading packs yet" else "All reading packs done",
                        style = MaterialTheme.typography.headlineSmall,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis,
                    )
                    if (nextPack != null) {
                        Text(
                            text = "${nextPack.boardGroup} · ${nextPack.subject}",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }
                    if (packs.isNotEmpty()) {
                        LinearProgressIndicator(
                            progress = { doneCount.toFloat() / packs.size },
                            modifier = Modifier.fillMaxWidth().padding(top = 4.dp),
                        )
                        Text(
                            text = "$doneCount of ${packs.size} reading packs done",
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }
                    if (nextPack != null) {
                        Button(
                            onClick = { onOpenNote(nextPack) },
                            shape = CircleShape,
                            modifier = Modifier.padding(top = 4.dp).testTag("review_continue_button"),
                        ) {
                            Icon(Icons.AutoMirrored.Rounded.MenuBook, contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(Modifier.width(6.dp))
                            Text(if (nextPack == lastPack) "Continue" else "Start")
                        }
                    }
                }
            }
        }

        item(key = "packs_header") {
            SectionHeader(title = "Reading packs")
        }
        bySubject.forEach { (group, subjects) ->
            item(key = "group_$group") {
                Text(
                    text = group.ifEmpty { "Other" },
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.primary,
                )
            }
            subjects.forEach { (subject, list) ->
                val key = "$group|$subject"
                item(key = "subject_$key") {
                    SubjectPackGroup(
                        subject = subject,
                        packs = list,
                        done = reading.done,
                        lastPath = reading.lastPath,
                        expanded = openSubject == key,
                        onToggle = { openSubject = if (openSubject == key) null else key },
                        onOpenNote = onOpenNote,
                        onSetDone = onSetDone,
                    )
                }
            }
        }

        item(key = "lectures_header") {
            SectionHeader(title = "Class lectures")
        }
        if (lectures.isEmpty()) {
            item(key = "lectures_empty") {
                EmptyStateBlock(
                    icon = Icons.Rounded.School,
                    title = "No lectures yet",
                    subtitle = "Lectures and lessons for the new semester will show up here when classes start.",
                )
            }
        } else {
            lectures.forEach { note ->
                item(key = "lecture_${note.path}") {
                    PackRow(note, note.path in reading.done, note.path == reading.lastPath, onOpenNote, onSetDone)
                }
            }
        }
    }
}

@Composable
private fun SubjectPackGroup(
    subject: String,
    packs: List<PrimerNoteMeta>,
    done: Set<String>,
    lastPath: String,
    expanded: Boolean,
    onToggle: () -> Unit,
    onOpenNote: (PrimerNoteMeta) -> Unit,
    onSetDone: (String, Boolean) -> Unit,
) {
    val doneHere = packs.count { it.path in done }
    Surface(
        shape = MaterialTheme.shapes.large,
        color = MaterialTheme.colorScheme.surfaceContainerLow,
        modifier = Modifier.fillMaxWidth().animateContentSize(),
    ) {
        Column {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable(onClick = onToggle)
                    .heightIn(min = 56.dp)
                    .padding(horizontal = 16.dp, vertical = 10.dp)
                    .testTag("review_subject_$subject"),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(subject, style = MaterialTheme.typography.titleSmall)
                    Text(
                        text = "$doneHere of ${packs.size} done",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
                Icon(
                    imageVector = if (expanded) Icons.Rounded.ExpandLess else Icons.Rounded.ExpandMore,
                    contentDescription = if (expanded) "Collapse" else "Expand",
                )
            }
            if (expanded) {
                packs.forEachIndexed { i, note ->
                    if (i > 0) HorizontalDivider(Modifier.padding(horizontal = 16.dp), color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f))
                    PackRow(note, note.path in done, note.path == lastPath, onOpenNote, onSetDone)
                }
            }
        }
    }
}

@Composable
private fun PackRow(
    note: PrimerNoteMeta,
    isDone: Boolean,
    isLast: Boolean,
    onOpenNote: (PrimerNoteMeta) -> Unit,
    onSetDone: (String, Boolean) -> Unit,
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onOpenNote(note) }
            .heightIn(min = 52.dp)
            .padding(start = 8.dp, end = 16.dp, top = 6.dp, bottom = 6.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        androidx.compose.material3.IconButton(onClick = { onSetDone(note.path, !isDone) }) {
            Icon(
                imageVector = if (isDone) Icons.Rounded.CheckCircle else Icons.Outlined.Circle,
                contentDescription = if (isDone) "Done, tap to undo" else "Mark as done",
                tint = if (isDone) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outline,
            )
        }
        Text(
            text = note.title,
            style = MaterialTheme.typography.bodyMedium,
            modifier = Modifier.weight(1f),
            maxLines = 2,
            overflow = TextOverflow.Ellipsis,
        )
        if (isLast) {
            StatusPill(
                text = "Last read",
                containerColor = MaterialTheme.colorScheme.primaryContainer,
                contentColor = MaterialTheme.colorScheme.onPrimaryContainer,
            )
        }
    }
}
