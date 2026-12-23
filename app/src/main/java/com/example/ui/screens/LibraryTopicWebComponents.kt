package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.automirrored.rounded.MenuBook
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.ExpandLess
import androidx.compose.material.icons.rounded.ExpandMore
import androidx.compose.material.icons.rounded.Functions
import androidx.compose.material.icons.rounded.Style
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.domain.LibraryGrouping
import com.example.domain.PrimerNoteMeta
import com.example.domain.QBankRepoSyncEngine
import com.example.ui.theme.QBankTheme

@Composable
internal fun SubjectTopicWebCard(
    group: LibraryGrouping.SubjectTopicWebGroup,
    expanded: Boolean,
    packsDone: Set<String>,
    notePositions: Map<String, Float>,
    wikiArticle: PrimerNoteMeta? = null,
    onOpenWiki: ((PrimerNoteMeta) -> Unit)? = null,
    onOpenFormulas: (() -> Unit)? = null,
    onToggle: () -> Unit,
    onOpenNote: (PrimerNoteMeta) -> Unit,
    onSelectPlannedTopic: (LibraryGrouping.SubjectTopicItem) -> Unit = {},
) {
    val extras = QBankTheme.extras
    val totalCount = group.writtenCount
    val doneCount = remember(group.notes, packsDone) {
        group.notes.count { it.path in packsDone }
    }
    val progressFrac = if (totalCount > 0) doneCount.toFloat() / totalCount.toFloat() else 0f
    val subjectSlug = remember(group.subject) {
        group.subject.lowercase().replace(Regex("[^a-z0-9]+"), "_").trim('_')
    }
    val subtitleText = remember(totalCount, doneCount, group.unwrittenCount) {
        buildString {
            when {
                totalCount > 0 && doneCount > 0 -> append("$doneCount / $totalCount done")
                totalCount > 0 -> append("$totalCount ${if (totalCount == 1) "topic" else "topics"}")
                group.unwrittenCount > 0 -> append("${group.unwrittenCount} planned · no packs yet")
                else -> append("Reference only")
            }
            if (totalCount > 0 && group.unwrittenCount > 0) {
                append(" · ${group.unwrittenCount} planned")
            }
        }
    }

    Surface(
        shape = MaterialTheme.shapes.large,
        color = MaterialTheme.colorScheme.surfaceContainerLow,
        border = BorderStroke(1.dp, extras.glassBorder),
        modifier = Modifier.fillMaxWidth(),
    ) {
        Column(modifier = Modifier.fillMaxWidth()) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable(onClick = onToggle)
                    .heightIn(min = 60.dp)
                    .padding(horizontal = 16.dp, vertical = 12.dp)
                    .testTag("library_subject_$subjectSlug"),
                verticalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(5.dp)) {
                        Text(
                            text = group.subject,
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onSurface,
                            maxLines = 2,
                            overflow = TextOverflow.Ellipsis,
                        )
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                        ) {
                            Text(
                                text = subtitleText,
                                style = MaterialTheme.typography.labelSmall,
                                color = if (doneCount == totalCount && totalCount > 0) {
                                    extras.good
                                } else {
                                    MaterialTheme.colorScheme.onSurfaceVariant
                                },
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                            )
                            if (doneCount > 0 && totalCount > 0) {
                                LinearProgressIndicator(
                                    progress = { progressFrac.coerceIn(0f, 1f) },
                                    modifier = Modifier
                                        .width(64.dp)
                                        .height(4.dp)
                                        .clip(CircleShape),
                                    color = if (doneCount == totalCount) extras.good else MaterialTheme.colorScheme.primary,
                                    trackColor = MaterialTheme.colorScheme.surfaceContainerHighest,
                                )
                            }
                        }
                    }
                    if (group.items.isNotEmpty()) {
                        Icon(
                            imageVector = if (expanded) Icons.Rounded.ExpandLess else Icons.Rounded.ExpandMore,
                            contentDescription = if (expanded) "Collapse ${group.subject}" else "Expand ${group.subject}",
                            tint = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }
                }
                if ((wikiArticle != null && onOpenWiki != null) || (totalCount > 0 && onOpenFormulas != null)) {
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        if (totalCount > 0 && onOpenFormulas != null) {
                            Surface(
                                onClick = onOpenFormulas,
                                shape = CircleShape,
                                color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.72f),
                                contentColor = MaterialTheme.colorScheme.onPrimaryContainer,
                                border = BorderStroke(
                                    1.dp,
                                    MaterialTheme.colorScheme.primary.copy(alpha = 0.22f),
                                ),
                                modifier = Modifier
                                    .minimumInteractiveComponentSize()
                                    .testTag("library_subject_formulas_$subjectSlug"),
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(5.dp),
                                ) {
                                    Icon(
                                        imageVector = androidx.compose.material.icons.Icons.Rounded.Functions,
                                        contentDescription = "Open ${group.subject} formulas",
                                        modifier = Modifier.size(14.dp),
                                    )
                                    Text(
                                        text = "Formulas",
                                        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.SemiBold),
                                        maxLines = 1,
                                    )
                                }
                            }
                        }
                        if (wikiArticle != null && onOpenWiki != null) {
                            Surface(
                                onClick = { onOpenWiki(wikiArticle) },
                                shape = CircleShape,
                                color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.72f),
                                contentColor = MaterialTheme.colorScheme.onSecondaryContainer,
                                border = BorderStroke(
                                    1.dp,
                                    MaterialTheme.colorScheme.secondary.copy(alpha = 0.22f),
                                ),
                                modifier = Modifier
                                    .minimumInteractiveComponentSize()
                                    .testTag("library_subject_ref_$subjectSlug"),
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(5.dp),
                                ) {
                                    Icon(
                                        imageVector = Icons.AutoMirrored.Rounded.MenuBook,
                                        contentDescription = "Open ${group.subject} reference",
                                        modifier = Modifier.size(14.dp),
                                    )
                                    Text(
                                        text = "Reference",
                                        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.SemiBold),
                                        maxLines = 1,
                                    )
                                }
                            }
                        }
                    }
                }
            }

            AnimatedVisibility(visible = expanded && group.items.isNotEmpty()) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 8.dp),
                ) {
                    HorizontalDivider(
                        modifier = Modifier.padding(horizontal = 16.dp),
                        color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.45f),
                    )
                    Spacer(Modifier.height(4.dp))
                    group.items.forEachIndexed { idx, item ->
                        val isDone = item.isWritten && item.note.path in packsDone
                        val frac = if (item.isWritten) (notePositions[item.note.path] ?: 0f).coerceIn(0f, 1f) else 0f
                        val isInProgress = item.isWritten && !isDone && frac > 0.01f
                        TopicWebPathRow(
                            item = item,
                            isFirst = idx == 0,
                            isLast = idx == group.items.lastIndex,
                            isDone = isDone,
                            isInProgress = isInProgress,
                            progressFraction = frac,
                            onClick = {
                                if (item.isWritten) {
                                    onOpenNote(item.note)
                                } else {
                                    onSelectPlannedTopic(item)
                                }
                            },
                        )
                    }
                }
            }
        }
    }
}

@Composable
internal fun TopicWebPathRow(
    item: LibraryGrouping.SubjectTopicItem,
    isFirst: Boolean,
    isLast: Boolean,
    isDone: Boolean,
    isInProgress: Boolean,
    progressFraction: Float,
    onClick: () -> Unit,
) {
    val note = item.note
    val isPlannedOrOptional = !item.isWritten
    val extras = QBankTheme.extras
    val railColor = MaterialTheme.colorScheme.outlineVariant
    val primaryColor = MaterialTheme.colorScheme.primary
    val goodColor = extras.good
    val dotColor = MaterialTheme.colorScheme.outline

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .drawBehind {
                // Draw continuous vertical timeline rail against exact post-layout Row height
                val cx = 14.dp.toPx() + 11.dp.toPx()
                val cy = size.height / 2f
                val stroke = 2.dp.toPx()
                val gap = 9.dp.toPx()
                val lineColor = if (isDone) goodColor.copy(alpha = 0.55f) else railColor
                if (!isFirst && cy - gap > 0f) {
                    drawLine(
                        color = lineColor,
                        start = Offset(cx, 0f),
                        end = Offset(cx, cy - gap),
                        strokeWidth = stroke,
                    )
                }
                if (!isLast && cy + gap < size.height) {
                    drawLine(
                        color = lineColor,
                        start = Offset(cx, cy + gap),
                        end = Offset(cx, size.height),
                        strokeWidth = stroke,
                    )
                }
                if (!isDone) {
                    when {
                        isPlannedOrOptional -> {
                            drawCircle(
                                color = dotColor.copy(alpha = 0.55f),
                                radius = 3.8.dp.toPx(),
                                center = Offset(cx, cy),
                                style = Stroke(width = 1.5.dp.toPx()),
                            )
                        }
                        isInProgress -> {
                            drawCircle(
                                color = primaryColor.copy(alpha = 0.16f),
                                radius = 7.5.dp.toPx(),
                                center = Offset(cx, cy),
                            )
                            drawCircle(
                                color = primaryColor,
                                radius = 4.5.dp.toPx(),
                                center = Offset(cx, cy),
                                style = Stroke(width = 2.dp.toPx()),
                            )
                        }
                        else -> {
                            drawCircle(
                                color = dotColor.copy(alpha = 0.7f),
                                radius = 3.5.dp.toPx(),
                                center = Offset(cx, cy),
                            )
                        }
                    }
                }
            }
            .heightIn(min = 54.dp)
            .padding(start = 14.dp, end = 14.dp)
            .testTag(
                if (item.isWritten) {
                    "library_note_${note.path.hashCode()}"
                } else {
                    "library_planned_${note.path.hashCode()}"
                },
            ),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(10.dp),
    ) {
        Box(
            modifier = Modifier.size(22.dp),
            contentAlignment = Alignment.Center,
        ) {
            if (isDone) {
                Icon(
                    imageVector = Icons.Rounded.CheckCircle,
                    contentDescription = "Done",
                    tint = goodColor,
                    modifier = Modifier.size(16.dp),
                )
            }
        }

        Column(
            modifier = Modifier
                .weight(1f)
                .padding(vertical = 10.dp),
            verticalArrangement = Arrangement.spacedBy(3.dp),
        ) {
            Text(
                text = note.title,
                style = MaterialTheme.typography.titleSmall,
                color = when {
                    isPlannedOrOptional -> MaterialTheme.colorScheme.onSurfaceVariant
                    isDone -> MaterialTheme.colorScheme.onSurfaceVariant
                    else -> MaterialTheme.colorScheme.onSurface
                },
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
            )
            val metaLine = buildString {
                if (item.globalLevel >= 0) {
                    append("L${item.globalLevel}")
                }
                if (isInProgress) {
                    if (isNotEmpty()) append(" · ")
                    append("${(progressFraction * 100f).toInt().coerceIn(1, 99)}% read")
                }
                if (item.needs.isNotEmpty()) {
                    if (isNotEmpty()) append(" · ")
                    append("Needs: ${item.needs.joinToString(", ")}")
                }
            }
            if (metaLine.isNotBlank()) {
                Text(
                    text = metaLine,
                    style = MaterialTheme.typography.labelSmall,
                    color = if (isInProgress && item.needs.isEmpty() && item.globalLevel < 0) {
                        MaterialTheme.colorScheme.primary
                    } else {
                        MaterialTheme.colorScheme.onSurfaceVariant
                    },
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
            }
        }

        if (isPlannedOrOptional) {
            Surface(
                shape = CircleShape,
                color = MaterialTheme.colorScheme.surfaceContainerHigh,
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.6f)),
            ) {
                Text(
                    text = if (item.status == LibraryGrouping.TopicWebPackStatus.OPTIONAL) "Optional" else "Planned",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp),
                )
            }
        } else {
            Icon(
                imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                contentDescription = "Read ${note.title}",
                tint = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.7f),
                modifier = Modifier.size(16.dp),
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
internal fun PlannedTopicBottomSheet(
    item: LibraryGrouping.SubjectTopicItem,
    allNotes: List<PrimerNoteMeta>,
    packsDone: Set<String>,
    hasSubjectWiki: Boolean,
    matchedCardIds: List<String>,
    onDismiss: () -> Unit,
    onOpenPrerequisite: (PrimerNoteMeta) -> Unit,
    onOpenWikiReference: () -> Unit,
    onStudyCards: (List<String>) -> Unit,
) {
    val extras = QBankTheme.extras
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    val resolvedPrereqs = remember(item.needs, allNotes) {
        val byNorm = HashMap<String, PrimerNoteMeta>(allNotes.size)
        for (n in allNotes) {
            if (!LibraryGrouping.isLibraryNote(n)) continue
            val k = QBankRepoSyncEngine.normalizeTopicKey(n.title)
            if (k.isNotEmpty() && k !in byNorm) byNorm[k] = n
        }
        item.needs.map { raw ->
            val resolved = byNorm[QBankRepoSyncEngine.normalizeTopicKey(raw)]
            raw to resolved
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
                .padding(bottom = 28.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                if (item.globalLevel >= 0) {
                    Surface(
                        shape = CircleShape,
                        color = MaterialTheme.colorScheme.surfaceContainerHigh,
                    ) {
                        Text(
                            text = "L${item.globalLevel}",
                            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.SemiBold),
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp),
                        )
                    }
                }
                Surface(
                    shape = CircleShape,
                    color = MaterialTheme.colorScheme.surfaceContainerHigh,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.65f)),
                ) {
                    Text(
                        text = if (item.status == LibraryGrouping.TopicWebPackStatus.OPTIONAL) "Optional" else "Planned",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp),
                    )
                }
                if (item.note.subject.isNotBlank()) {
                    Text(
                        text = item.note.subject,
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                }
            }

            Text(
                text = item.note.title,
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.onSurface,
            )

            Text(
                text = "No reading pack written yet.",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )

            if (resolvedPrereqs.isNotEmpty()) {
                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text(
                        text = "BUILDS ON",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp),
                    ) {
                        resolvedPrereqs.forEach { (title, resolved) ->
                            val isDone = resolved != null && resolved.path in packsDone
                            Surface(
                                shape = RoundedCornerShape(10.dp),
                                color = if (isDone) {
                                    extras.good.copy(alpha = 0.12f)
                                } else {
                                    MaterialTheme.colorScheme.surfaceContainerHigh
                                },
                                modifier = Modifier
                                    .clip(RoundedCornerShape(10.dp))
                                    .let { base ->
                                        if (resolved != null) {
                                            base.clickable { onOpenPrerequisite(resolved) }
                                        } else {
                                            base
                                        }
                                    },
                            ) {
                                Text(
                                    text = resolved?.title ?: title,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = if (isDone) extras.good else MaterialTheme.colorScheme.onSurfaceVariant,
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                                )
                            }
                        }
                    }
                }
            }

            if (hasSubjectWiki || matchedCardIds.isNotEmpty()) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    if (hasSubjectWiki) {
                        StudyLoopActionPill(
                            label = "Open Reference",
                            icon = Icons.AutoMirrored.Rounded.MenuBook,
                            containerColor = MaterialTheme.colorScheme.secondaryContainer,
                            contentColor = MaterialTheme.colorScheme.onSecondaryContainer,
                            borderColor = MaterialTheme.colorScheme.secondary.copy(alpha = 0.25f),
                            onClick = onOpenWikiReference,
                            modifier = Modifier
                                .weight(1f)
                                .testTag("planned_topic_open_reference"),
                        )
                    }
                    if (matchedCardIds.isNotEmpty()) {
                        StudyLoopActionPill(
                            label = "Cards (${matchedCardIds.size})",
                            icon = Icons.Rounded.Style,
                            containerColor = MaterialTheme.colorScheme.primaryContainer,
                            contentColor = MaterialTheme.colorScheme.onPrimaryContainer,
                            borderColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.28f),
                            onClick = { onStudyCards(matchedCardIds) },
                            modifier = Modifier
                                .weight(1f)
                                .testTag("planned_topic_study_cards"),
                        )
                    }
                }
            }
        }
    }
}

@Composable
internal fun StudyLoopActionPill(
    label: String,
    icon: ImageVector,
    containerColor: Color,
    contentColor: Color,
    borderColor: Color,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Surface(
        onClick = onClick,
        shape = CircleShape,
        color = containerColor,
        contentColor = contentColor,
        border = BorderStroke(1.dp, borderColor),
        modifier = modifier
            .heightIn(min = 44.dp)
            .minimumInteractiveComponentSize(),
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 9.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center,
        ) {
            Icon(
                imageVector = icon,
                contentDescription = label,
                modifier = Modifier.size(16.dp),
            )
            Spacer(Modifier.width(6.dp))
            Text(
                text = label,
                style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.SemiBold),
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
        }
    }
}
