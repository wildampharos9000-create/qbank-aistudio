package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.outlined.Description
import androidx.compose.material.icons.rounded.AccountTree
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material3.FilterChip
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
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.domain.LibraryGrouping
import com.example.domain.PrimerNoteMeta
import com.example.ui.components.EmptyStateBlock
import com.example.ui.theme.QBankTheme

private enum class TopicWebFilter(val label: String) {
    ALL("All"),
    READY("Ready"),
    REMAINING("Remaining"),
    DONE("Done"),
    PLANNED("Planned"),
}

/**
 * Compact pinned Topic Web Roadmap entry card shown at the top of the Library screen.
 * Displays the active board group's Topic Web level progression mini-map and next recommended pack.
 */
@Composable
fun TopicWebRoadmapTopCard(
    roadmap: LibraryGrouping.TopicWebRoadmap,
    onOpenRoadmap: () -> Unit,
    onOpenNote: (PrimerNoteMeta) -> Unit,
    modifier: Modifier = Modifier,
) {
    val extras = QBankTheme.extras
    val primary = MaterialTheme.colorScheme.primary
    val primaryContainer = MaterialTheme.colorScheme.primaryContainer
    val onPrimaryContainer = MaterialTheme.colorScheme.onPrimaryContainer
    val writtenTiers = remember(roadmap.tiers) {
        roadmap.tiers.filter { it.nodes.isNotEmpty() }
    }

    Surface(
        shape = MaterialTheme.shapes.large,
        color = MaterialTheme.colorScheme.surfaceContainerLow,
        border = BorderStroke(1.dp, extras.glassBorder),
        modifier = modifier
            .fillMaxWidth()
            .testTag("library_topic_web_card"),
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .drawBehind {
                    drawRect(
                        brush = Brush.linearGradient(
                            colors = listOf(
                                primary.copy(alpha = 0.08f),
                                Color.Transparent,
                            ),
                            start = Offset.Zero,
                            end = Offset(size.width * 0.85f, size.height),
                        ),
                    )
                },
        ) {
            // Main clickable header + mini-map opens the interactive Visual Topic Web Roadmap
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable(onClick = onOpenRoadmap)
                    .padding(horizontal = 16.dp, vertical = 14.dp)
                    .testTag("library_open_topic_web_button"),
                verticalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                    Box(
                        modifier = Modifier
                            .size(40.dp)
                            .clip(CircleShape)
                            .background(primaryContainer.copy(alpha = 0.72f)),
                        contentAlignment = Alignment.Center,
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.AccountTree,
                            contentDescription = "${roadmap.mode.code} Topic Web Roadmap",
                            tint = onPrimaryContainer,
                            modifier = Modifier.size(20.dp),
                        )
                    }
                    Column(
                        modifier = Modifier.weight(1f),
                        verticalArrangement = Arrangement.spacedBy(2.dp),
                    ) {
                        Text(
                            text = "${roadmap.mode.code} Topic Web",
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onSurface,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                        )
                        val topCardSubtitle = buildString {
                            if (roadmap.totalPacks > 0) {
                                append("${roadmap.donePacks}/${roadmap.totalPacks} packs")
                            } else {
                                append("${roadmap.unwrittenCount} planned")
                            }
                            append(" · ${roadmap.levelCount} ${if (roadmap.levelCount == 1) "level" else "levels"}")
                            if (roadmap.totalPacks > 0 && roadmap.unwrittenCount > 0) {
                                append(" · ${roadmap.unwrittenCount} planned")
                            }
                        }
                        Text(
                            text = topCardSubtitle,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                        )
                    }
                    Surface(
                        shape = CircleShape,
                        color = primaryContainer.copy(alpha = 0.65f),
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp),
                        ) {
                            Text(
                                text = "Roadmap",
                                style = MaterialTheme.typography.labelMedium,
                                color = onPrimaryContainer,
                            )
                            Icon(
                                imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                                contentDescription = null,
                                tint = onPrimaryContainer,
                                modifier = Modifier.size(14.dp),
                            )
                        }
                    }
                }

                // Horizontal visual level-progression mini-map
                val miniMapTiers = writtenTiers.ifEmpty { roadmap.tiers }
                if (miniMapTiers.isNotEmpty()) {
                    TopicWebMiniMapStrip(
                        tiers = miniMapTiers,
                        activeTierIndex = roadmap.activeTierIndex.coerceIn(0, miniMapTiers.lastIndex),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(24.dp),
                    )
                }
            }

            // Quick shortcut row for the next recommended Topic Web pack
            val next = roadmap.nextRecommended
            if (next != null) {
                HorizontalDivider(
                    modifier = Modifier.padding(horizontal = 16.dp),
                    color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.45f),
                )
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { onOpenNote(next.note) }
                        .heightIn(min = 52.dp)
                        .padding(horizontal = 16.dp, vertical = 10.dp)
                        .testTag("library_topic_web_up_next"),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    Surface(
                        shape = CircleShape,
                        color = primary.copy(alpha = 0.14f),
                    ) {
                        Text(
                            text = "L${next.globalLevel}",
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.SemiBold,
                            color = primary,
                            maxLines = 1,
                            softWrap = false,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp),
                        )
                    }
                    Column(
                        modifier = Modifier.weight(1f),
                        verticalArrangement = Arrangement.spacedBy(1.dp),
                    ) {
                        Text(
                            text = if (next.isInProgress) "Continue · ${next.note.title}" else "Up next · ${next.note.title}",
                            style = MaterialTheme.typography.labelLarge,
                            color = MaterialTheme.colorScheme.onSurface,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                        )
                        if (next.note.subject.isNotBlank()) {
                            Text(
                                text = next.note.subject,
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                            )
                        }
                    }
                    Icon(
                        imageVector = Icons.Rounded.PlayArrow,
                        contentDescription = "Open ${next.note.title}",
                        tint = primary,
                        modifier = Modifier.size(20.dp),
                    )
                }
            }
        }
    }
}

@Composable
private fun TopicWebMiniMapStrip(
    tiers: List<LibraryGrouping.TopicWebLevelTier>,
    activeTierIndex: Int,
    modifier: Modifier = Modifier,
) {
    val extras = QBankTheme.extras
    val primaryColor = MaterialTheme.colorScheme.primary
    val goodColor = extras.good
    val trackColor = MaterialTheme.colorScheme.outlineVariant
    val dotMuted = MaterialTheme.colorScheme.outline.copy(alpha = 0.55f)

    Canvas(modifier = modifier) {
        val count = tiers.size
        if (count == 0) return@Canvas
        val cy = size.height / 2f
        val dotRadius = if (count > 14) 3.dp.toPx() else 3.8.dp.toPx()
        val pad = (dotRadius * 2.4f).coerceAtLeast(10.dp.toPx())
        val usableW = (size.width - pad * 2f).coerceAtLeast(1f)
        val step = if (count == 1) 0f else usableW / (count - 1).toFloat()
        val strokeW = 2.dp.toPx()

        for (i in 0 until count - 1) {
            val x1 = pad + i * step
            val x2 = pad + (i + 1) * step
            val segDone = tiers[i].isComplete
            drawLine(
                color = if (segDone) goodColor.copy(alpha = 0.65f) else trackColor.copy(alpha = 0.7f),
                start = Offset(x1, cy),
                end = Offset(x2, cy),
                strokeWidth = strokeW,
                cap = StrokeCap.Round,
            )
        }

        for (i in 0 until count) {
            val cx = if (count == 1) size.width / 2f else pad + i * step
            val tier = tiers[i]
            when {
                tier.isComplete -> {
                    drawCircle(color = goodColor, radius = dotRadius, center = Offset(cx, cy))
                }
                i == activeTierIndex -> {
                    drawCircle(
                        color = primaryColor.copy(alpha = 0.22f),
                        radius = dotRadius * 2.1f,
                        center = Offset(cx, cy),
                    )
                    drawCircle(
                        color = primaryColor,
                        radius = dotRadius * 1.15f,
                        center = Offset(cx, cy),
                    )
                }
                tier.doneCount > 0 || tier.hasInProgress -> {
                    drawCircle(
                        color = primaryColor.copy(alpha = 0.8f),
                        radius = dotRadius,
                        center = Offset(cx, cy),
                        style = Stroke(width = 1.8.dp.toPx()),
                    )
                }
                else -> {
                    drawCircle(color = dotMuted, radius = dotRadius * 0.8f, center = Offset(cx, cy))
                }
            }
        }
    }
}

/**
 * Full interactive visual Topic Web Roadmap view for the active board exam subject group.
 * Groups packs into connected cross-course dependency levels (`L0`, `L1`, `L2`, ...) with
 * prerequisite chips, readiness status, planned/optional view, and one-tap opening into the reader.
 */
@Composable
fun TopicWebRoadmapView(
    roadmap: LibraryGrouping.TopicWebRoadmap,
    roadmapMarkdownNote: PrimerNoteMeta?,
    contentPadding: PaddingValues,
    onBack: () -> Unit,
    onOpenNote: (PrimerNoteMeta) -> Unit,
    onSelectPlannedTopic: ((LibraryGrouping.TopicWebNode) -> Unit)? = null,
    listState: LazyListState = rememberLazyListState(),
    modifier: Modifier = Modifier,
) {
    BackHandler(onBack = onBack)
    val extras = QBankTheme.extras
    val hasPlanned = roadmap.plannedCount + roadmap.optionalCount > 0
    val availableFilters = remember(hasPlanned) {
        if (hasPlanned) TopicWebFilter.entries else TopicWebFilter.entries.filter { it != TopicWebFilter.PLANNED }
    }
    var activeFilter by rememberSaveable(roadmap.mode.code) { mutableStateOf(TopicWebFilter.ALL) }
    val effectiveFilter = if (!hasPlanned && activeFilter == TopicWebFilter.PLANNED) TopicWebFilter.ALL else activeFilter

    val writtenTiers = remember(roadmap.tiers) {
        roadmap.tiers.filter { it.nodes.isNotEmpty() }
    }
    val activeFrontierLevel = writtenTiers.getOrNull(roadmap.activeTierIndex)?.globalLevel

    val filteredTiers = remember(roadmap, effectiveFilter) {
        roadmap.tiers.mapNotNull { tier ->
            val kept = when (effectiveFilter) {
                TopicWebFilter.ALL -> tier.nodes + tier.plannedNodes
                TopicWebFilter.READY -> tier.nodes.filter { it.isReady || it.isInProgress }
                TopicWebFilter.REMAINING -> tier.nodes.filter { !it.isDone }
                TopicWebFilter.DONE -> tier.nodes.filter { it.isDone }
                TopicWebFilter.PLANNED -> tier.plannedNodes
            }
            if (kept.isEmpty()) null else tier.copy(nodes = kept)
        }
    }

    LazyColumn(
        state = listState,
        modifier = modifier
            .fillMaxSize()
            .testTag("library_topic_web_roadmap_view"),
        contentPadding = PaddingValues(
            start = 16.dp,
            end = 16.dp,
            top = contentPadding.calculateTopPadding() + 8.dp,
            bottom = contentPadding.calculateBottomPadding() + 28.dp,
        ),
        // Keep zero inter-item gap so consecutive level tier spines join seamlessly without cuts.
        verticalArrangement = Arrangement.Top,
    ) {
        // Header card with Back to Subjects, board-group Topic Web progress, and optional raw Markdown link
        item(key = "roadmap_header") {
            Surface(
                shape = MaterialTheme.shapes.large,
                color = MaterialTheme.colorScheme.surfaceContainerLow,
                border = BorderStroke(1.dp, extras.glassBorder),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 10.dp),
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 14.dp, vertical = 12.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        Surface(
                            shape = CircleShape,
                            color = MaterialTheme.colorScheme.surfaceContainerHigh,
                            modifier = Modifier
                                .clip(CircleShape)
                                .clickable(onClick = onBack)
                                .heightIn(min = 40.dp)
                                .testTag("topic_web_back_to_subjects"),
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(6.dp),
                            ) {
                                Icon(
                                    imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                                    contentDescription = "Back to Subjects",
                                    tint = MaterialTheme.colorScheme.onSurface,
                                    modifier = Modifier.size(16.dp),
                                )
                                Text(
                                    text = "Subjects",
                                    style = MaterialTheme.typography.labelLarge,
                                    color = MaterialTheme.colorScheme.onSurface,
                                )
                            }
                        }

                        Spacer(Modifier.weight(1f))

                        if (roadmapMarkdownNote != null) {
                            Surface(
                                shape = CircleShape,
                                color = MaterialTheme.colorScheme.surfaceContainer,
                                border = BorderStroke(1.dp, extras.glassBorder),
                                modifier = Modifier
                                    .clip(CircleShape)
                                    .clickable { onOpenNote(roadmapMarkdownNote) }
                                    .heightIn(min = 40.dp)
                                    .testTag("topic_web_open_raw_markdown"),
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 8.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(5.dp),
                                ) {
                                    Icon(
                                        imageVector = Icons.Outlined.Description,
                                        contentDescription = "Open raw roadmap markdown",
                                        tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                        modifier = Modifier.size(15.dp),
                                    )
                                    Text(
                                        text = "Markdown",
                                        style = MaterialTheme.typography.labelMedium,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    )
                                }
                            }
                        }
                    }

                    Text(
                        text = "${roadmap.mode.code} Topic Web",
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.onSurface,
                    )

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                    ) {
                        LinearProgressIndicator(
                            progress = { roadmap.progressFraction.coerceIn(0f, 1f) },
                            modifier = Modifier
                                .weight(1f)
                                .height(6.dp)
                                .clip(CircleShape),
                            color = if (roadmap.donePacks == roadmap.totalPacks && roadmap.totalPacks > 0) {
                                extras.good
                            } else {
                                MaterialTheme.colorScheme.primary
                            },
                            trackColor = MaterialTheme.colorScheme.surfaceContainerHighest,
                        )
                        val countLabel = buildString {
                            append("${roadmap.donePacks}/${roadmap.totalPacks} · ${roadmap.levelCount} levels")
                            if (hasPlanned) {
                                append(" · ${roadmap.plannedCount + roadmap.optionalCount} planned")
                            }
                        }
                        Text(
                            text = countLabel,
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }
                }
            }
        }

        // Filter chip bar
        item(key = "roadmap_filters") {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState())
                    .padding(bottom = 12.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                availableFilters.forEach { filter ->
                    val labelText = if (filter == TopicWebFilter.PLANNED) {
                        "${filter.label} (${roadmap.plannedCount + roadmap.optionalCount})"
                    } else {
                        filter.label
                    }
                    FilterChip(
                        selected = effectiveFilter == filter,
                        onClick = { activeFilter = filter },
                        label = { Text(labelText) },
                        modifier = Modifier.testTag("topic_web_filter_${filter.name.lowercase()}"),
                    )
                }
            }
        }

        if (filteredTiers.isEmpty()) {
            item(key = "roadmap_empty") {
                EmptyStateBlock(
                    icon = Icons.Rounded.AccountTree,
                    title = when (effectiveFilter) {
                        TopicWebFilter.DONE -> "None completed"
                        TopicWebFilter.READY -> "None ready"
                        TopicWebFilter.REMAINING -> "All complete"
                        TopicWebFilter.PLANNED -> "No planned topics"
                        TopicWebFilter.ALL -> "No packs yet"
                    },
                    subtitle = when (effectiveFilter) {
                        TopicWebFilter.DONE -> "Mark packs done to track progress."
                        TopicWebFilter.REMAINING -> "Every ${roadmap.mode.code} pack is done."
                        else -> "Try another filter or sync in Settings."
                    },
                )
            }
        } else {
            itemsIndexed(
                items = filteredTiers,
                key = { _, tier -> "tier_${effectiveFilter.name}_${tier.globalLevel}" },
                contentType = { _, _ -> "topic_web_tier" },
            ) { idx, tier ->
                val prevTier = if (idx > 0) filteredTiers[idx - 1] else null
                val prevWritten = prevTier?.nodes?.count { it.isWritten } ?: 0
                val prevComplete = prevTier != null && prevWritten > 0 &&
                    prevTier.nodes.count { it.isWritten && it.isDone } == prevWritten
                TopicWebLevelTierSection(
                    tier = tier,
                    isFirst = idx == 0,
                    isLast = idx == filteredTiers.lastIndex,
                    prevTierComplete = prevComplete,
                    isActiveFrontier = effectiveFilter != TopicWebFilter.PLANNED &&
                        tier.globalLevel == activeFrontierLevel,
                    isPlannedView = effectiveFilter == TopicWebFilter.PLANNED,
                    onOpenNote = onOpenNote,
                    onSelectPlannedTopic = onSelectPlannedTopic,
                )
            }
        }
    }
}

@Composable
private fun TopicWebLevelTierSection(
    tier: LibraryGrouping.TopicWebLevelTier,
    isFirst: Boolean,
    isLast: Boolean,
    prevTierComplete: Boolean,
    isActiveFrontier: Boolean,
    isPlannedView: Boolean,
    onOpenNote: (PrimerNoteMeta) -> Unit,
    onSelectPlannedTopic: ((LibraryGrouping.TopicWebNode) -> Unit)? = null,
) {
    val extras = QBankTheme.extras
    val railColor = MaterialTheme.colorScheme.outlineVariant
    val primaryColor = MaterialTheme.colorScheme.primary
    val goodColor = extras.good
    val badgeSize = 36.dp
    val topInset = if (isFirst) 0.dp else 4.dp
    val writtenInTier = tier.nodes.count { it.isWritten }
    val doneInTier = tier.nodes.count { it.isWritten && it.isDone }
    val plannedInTier = tier.nodes.count { !it.isWritten }
    val tierCompleteWritten = writtenInTier > 0 && doneInTier == writtenInTier
    val showComplete = tierCompleteWritten && !isPlannedView

    // Draw the vertical timeline spine directly on the outer Row via drawBehind (no IntrinsicSize.Min!)
    // so FlowRow prerequisite chips and multi-line cards never cause the bar to be measured short or cut off.
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .drawBehind {
                val badgeDiameter = badgeSize.toPx()
                val badgeRadius = badgeDiameter / 2f
                val cx = badgeRadius
                val badgeTopY = topInset.toPx()
                val badgeBottomY = badgeTopY + badgeDiameter
                val strokeW = 2.dp.toPx()

                if (!isFirst && badgeTopY > 0f) {
                    drawLine(
                        color = if (prevTierComplete && !isPlannedView) goodColor.copy(alpha = 0.55f) else railColor,
                        start = Offset(cx, 0f),
                        end = Offset(cx, badgeTopY),
                        strokeWidth = strokeW,
                    )
                }
                if (!isLast && badgeBottomY < size.height) {
                    drawLine(
                        color = if (showComplete) goodColor.copy(alpha = 0.55f) else railColor,
                        start = Offset(cx, badgeBottomY),
                        end = Offset(cx, size.height),
                        strokeWidth = strokeW,
                    )
                }
            },
        horizontalArrangement = Arrangement.spacedBy(10.dp),
    ) {
        // Level node badge aligned to topInset
        Box(
            modifier = Modifier
                .padding(top = topInset)
                .size(badgeSize),
            contentAlignment = Alignment.Center,
        ) {
            Surface(
                shape = CircleShape,
                color = when {
                    showComplete -> goodColor.copy(alpha = 0.16f)
                    isActiveFrontier -> primaryColor.copy(alpha = 0.16f)
                    else -> MaterialTheme.colorScheme.surfaceContainerHigh
                },
                border = BorderStroke(
                    width = if (isActiveFrontier) 1.5.dp else 1.dp,
                    color = when {
                        showComplete -> goodColor
                        isActiveFrontier -> primaryColor
                        else -> MaterialTheme.colorScheme.outlineVariant
                    },
                ),
                modifier = Modifier.size(badgeSize),
            ) {
                Box(contentAlignment = Alignment.Center) {
                    if (showComplete) {
                        Icon(
                            imageVector = Icons.Rounded.Check,
                            contentDescription = "Level ${tier.globalLevel} complete",
                            tint = goodColor,
                            modifier = Modifier.size(16.dp),
                        )
                    } else {
                        Text(
                            text = "L${tier.globalLevel}",
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            color = if (isActiveFrontier) primaryColor else MaterialTheme.colorScheme.onSurfaceVariant,
                            maxLines = 1,
                            softWrap = false,
                        )
                    }
                }
            }
        }

        // Level header + stacked topic cards; bottom spacing lives inside the Row so the spine stays unbroken
        Column(
            modifier = Modifier
                .weight(1f)
                .padding(top = topInset, bottom = if (isLast) 0.dp else 14.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = badgeSize),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                Text(
                    text = if (tier.globalLevel == 0) {
                        "Level 0 · Foundations"
                    } else {
                        "Level ${tier.globalLevel}"
                    },
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.SemiBold,
                    color = if (isActiveFrontier) primaryColor else MaterialTheme.colorScheme.onSurface,
                )
                Spacer(Modifier.weight(1f))
                val tierCountLabel = when {
                    isPlannedView -> "${tier.totalCount}"
                    writtenInTier > 0 && plannedInTier > 0 -> "$doneInTier/$writtenInTier · +$plannedInTier"
                    writtenInTier > 0 -> "$doneInTier/$writtenInTier"
                    else -> "$plannedInTier planned"
                }
                Text(
                    text = tierCountLabel,
                    style = MaterialTheme.typography.labelSmall,
                    color = if (showComplete) goodColor else MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }

            tier.nodes.forEach { node ->
                TopicWebNodeCard(
                    node = node,
                    onOpenNote = onOpenNote,
                    onSelectPlannedTopic = onSelectPlannedTopic,
                )
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun TopicWebNodeCard(
    node: LibraryGrouping.TopicWebNode,
    onOpenNote: (PrimerNoteMeta) -> Unit,
    onSelectPlannedTopic: ((LibraryGrouping.TopicWebNode) -> Unit)? = null,
) {
    val extras = QBankTheme.extras
    val primary = MaterialTheme.colorScheme.primary
    val isPlannedOrOptional = !node.isWritten
    val borderColor = when {
        isPlannedOrOptional -> MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.65f)
        node.isDone -> extras.good.copy(alpha = 0.35f)
        node.isInProgress -> primary.copy(alpha = 0.5f)
        node.isReady -> primary.copy(alpha = 0.28f)
        else -> extras.glassBorder
    }

    Surface(
        shape = RoundedCornerShape(16.dp),
        color = if (isPlannedOrOptional) {
            MaterialTheme.colorScheme.surfaceContainerLowest
        } else {
            MaterialTheme.colorScheme.surfaceContainerLow
        },
        border = BorderStroke(1.dp, borderColor),
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .let { base ->
                when {
                    node.isWritten -> base.clickable { onOpenNote(node.note) }
                    onSelectPlannedTopic != null -> base.clickable { onSelectPlannedTopic(node) }
                    else -> base
                }
            }
            .testTag("topic_web_node_${node.note.path.hashCode()}"),
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 14.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.Top,
                horizontalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                Box(
                    modifier = Modifier.padding(top = 2.dp),
                    contentAlignment = Alignment.Center,
                ) {
                    if (node.isDone) {
                        Icon(
                            imageVector = Icons.Rounded.CheckCircle,
                            contentDescription = "Done",
                            tint = extras.good,
                            modifier = Modifier.size(18.dp),
                        )
                    } else {
                        Canvas(modifier = Modifier.size(16.dp)) {
                            val center = Offset(size.width / 2f, size.height / 2f)
                            when {
                                isPlannedOrOptional -> {
                                    drawCircle(
                                        color = extras.textMuted.copy(alpha = 0.55f),
                                        radius = 3.8.dp.toPx(),
                                        center = center,
                                        style = Stroke(width = 1.5.dp.toPx()),
                                    )
                                }
                                node.isInProgress -> {
                                    drawCircle(
                                        color = primary.copy(alpha = 0.16f),
                                        radius = 7.dp.toPx(),
                                        center = center,
                                    )
                                    drawCircle(
                                        color = primary,
                                        radius = 4.5.dp.toPx(),
                                        center = center,
                                        style = Stroke(width = 2.dp.toPx()),
                                    )
                                }
                                node.isReady -> {
                                    drawCircle(
                                        color = primary,
                                        radius = 4.dp.toPx(),
                                        center = center,
                                    )
                                }
                                else -> {
                                    drawCircle(
                                        color = extras.textMuted.copy(alpha = 0.55f),
                                        radius = 3.5.dp.toPx(),
                                        center = center,
                                    )
                                }
                            }
                        }
                    }
                }

                Column(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(3.dp),
                ) {
                    Text(
                        text = node.note.title,
                        style = MaterialTheme.typography.titleSmall,
                        color = when {
                            isPlannedOrOptional -> MaterialTheme.colorScheme.onSurfaceVariant
                            node.isDone -> MaterialTheme.colorScheme.onSurfaceVariant
                            else -> MaterialTheme.colorScheme.onSurface
                        },
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis,
                    )
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                    ) {
                        if (node.note.subject.isNotBlank()) {
                            Text(
                                text = node.note.subject,
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                                modifier = Modifier.weight(1f, fill = false),
                            )
                        }
                        when {
                            node.status == LibraryGrouping.TopicWebPackStatus.PLANNED -> {
                                Text(
                                    text = "· Planned",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    fontWeight = FontWeight.Medium,
                                )
                            }
                            node.status == LibraryGrouping.TopicWebPackStatus.OPTIONAL -> {
                                Text(
                                    text = "· Optional",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = extras.textMuted,
                                )
                            }
                            node.isInProgress -> {
                                Text(
                                    text = "· ${(node.progressFraction * 100f).toInt().coerceIn(1, 99)}%",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = primary,
                                    fontWeight = FontWeight.Medium,
                                )
                            }
                            node.isReady -> {
                                Text(
                                    text = "· Ready",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = primary,
                                    fontWeight = FontWeight.Medium,
                                )
                            }
                        }
                        if (node.unlocksCount > 0) {
                            Text(
                                text = "· Unlocks ${node.unlocksCount}",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                            )
                        }
                    }
                }

                if (node.isWritten) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                        contentDescription = "Open ${node.note.title}",
                        tint = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.7f),
                        modifier = Modifier
                            .padding(top = 2.dp)
                            .size(16.dp),
                    )
                }
            }

            // Prerequisite chips ("Builds on") — tapping any resolved chip opens that pack directly
            if (node.prerequisites.isNotEmpty()) {
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp),
                ) {
                    node.prerequisites.forEach { prereq ->
                        val chipBg = when {
                            prereq.isDone -> extras.good.copy(alpha = 0.12f)
                            prereq.isCrossGroup -> MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.55f)
                            else -> MaterialTheme.colorScheme.surfaceContainerHigh
                        }
                        val chipFg = when {
                            prereq.isDone -> extras.good
                            prereq.isCrossGroup -> MaterialTheme.colorScheme.onSecondaryContainer
                            else -> MaterialTheme.colorScheme.onSurfaceVariant
                        }
                        val labelText = buildString {
                            if (prereq.isCrossGroup && prereq.boardGroup.isNotBlank()) {
                                append("${prereq.boardGroup} · ")
                            }
                            append(prereq.title)
                        }
                        Surface(
                            shape = RoundedCornerShape(10.dp),
                            color = chipBg,
                            modifier = Modifier
                                .clip(RoundedCornerShape(10.dp))
                                .let { base ->
                                    if (prereq.resolvedNote != null) {
                                        base.clickable { onOpenNote(prereq.resolvedNote) }
                                    } else {
                                        base
                                    }
                                },
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(4.dp),
                            ) {
                                if (prereq.isDone) {
                                    Icon(
                                        imageVector = Icons.Rounded.Check,
                                        contentDescription = "Prerequisite completed",
                                        tint = chipFg,
                                        modifier = Modifier.size(12.dp),
                                    )
                                }
                                Text(
                                    text = labelText,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = chipFg,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis,
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
