package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material.icons.outlined.Build
import androidx.compose.material.icons.outlined.ErrorOutline
import androidx.compose.material.icons.outlined.History
import androidx.compose.material.icons.outlined.SystemUpdateAlt
import androidx.compose.material.icons.rounded.Bolt
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.domain.PrimerNoteMeta
import com.example.domain.RecentEntry
import com.example.ui.components.ContinueReadingCard
import com.example.ui.components.HeroCardContainer
import com.example.ui.components.QBankButton
import com.example.ui.components.QBankButtonVariant
import com.example.ui.components.SectionHeader
import com.example.ui.components.StatusPill
import com.example.ui.components.TonalShortcutTile
import com.example.ui.theme.PlusJakartaSansFamily
import com.example.ui.theme.QBankTheme
import com.example.viewmodel.TodayMetrics
import java.text.NumberFormat
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun TodayScreen(
    metrics: TodayMetrics,
    recents: List<RecentEntry>,
    isLoadingBank: Boolean,
    contentPadding: PaddingValues,
    onStartDueReview: () -> Unit,
    onStartQuick10: () -> Unit,
    onOpenReviewSets: () -> Unit,
    onOpenBookmarks: () -> Unit,
    onOpenMistakes: () -> Unit,
    onOpenGroupCards: (String) -> Unit,
    onOpenRecent: (RecentEntry) -> Unit,
    continueNote: PrimerNoteMeta? = null,
    continueNoteProgress: Float = 0f,
    onOpenContinueNote: (PrimerNoteMeta) -> Unit = {},
    contentUpdateReady: Boolean = false,
    onRestartForContentUpdate: () -> Unit = {},
    modifier: Modifier = Modifier,
) {
    val extras = QBankTheme.extras
    val nf = remember { NumberFormat.getIntegerInstance() }
    val todayLabel = remember {
        SimpleDateFormat("EEEE, MMMM d", Locale.getDefault()).format(Date())
    }

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(
            start = 16.dp,
            end = 16.dp,
            top = contentPadding.calculateTopPadding() + 8.dp,
            bottom = contentPadding.calculateBottomPadding() + 28.dp,
        ),
        verticalArrangement = Arrangement.spacedBy(20.dp),
    ) {
        // Phase 8 OTA Content Update Ready banner
        if (contentUpdateReady) {
            item(key = "content_update_banner") {
                Surface(
                    shape = MaterialTheme.shapes.large,
                    color = MaterialTheme.colorScheme.primaryContainer,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.25f)),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("today_content_update_banner"),
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp, vertical = 12.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.SystemUpdateAlt,
                            contentDescription = "Update ready",
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(22.dp),
                        )
                        Text(
                            text = "New cards and notes are ready",
                            style = MaterialTheme.typography.titleSmall,
                            color = MaterialTheme.colorScheme.onPrimaryContainer,
                            modifier = Modifier.weight(1f),
                        )
                        QBankButton(
                            text = "Restart",
                            onClick = onRestartForContentUpdate,
                            variant = QBankButtonVariant.Primary,
                            modifier = Modifier.testTag("today_update_restart_button"),
                        )
                    }
                }
            }
        }

        // Expressive Hero Card
        item(key = "hero") {
            HeroCardContainer {
                Text(
                    text = todayLabel.uppercase(),
                    style = MaterialTheme.typography.labelSmall.copy(
                        fontFamily = PlusJakartaSansFamily,
                        fontWeight = FontWeight.Bold,
                        fontSize = 12.5.sp,
                        letterSpacing = 0.9.sp,
                    ),
                    color = MaterialTheme.colorScheme.primary,
                )
                Spacer(Modifier.height(10.dp))
                Row(
                    verticalAlignment = Alignment.Bottom,
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                    Text(
                        text = if (isLoadingBank && metrics.totalCards == 0) "…" else nf.format(metrics.dueCount),
                        style = MaterialTheme.typography.displayLarge.copy(
                            fontFamily = PlusJakartaSansFamily,
                            fontWeight = FontWeight.ExtraBold,
                            fontSize = 62.sp,
                            lineHeight = 64.sp,
                            letterSpacing = (-2.0).sp,
                            brush = Brush.linearGradient(
                                colors = listOf(
                                    MaterialTheme.colorScheme.primary,
                                    MaterialTheme.colorScheme.secondary,
                                ),
                            ),
                        ),
                    )
                    Column(modifier = Modifier.padding(bottom = 6.dp)) {
                        Text(
                            text = if (metrics.dueCount == 1) "card due today" else "cards due today",
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onSurface,
                        )
                        Text(
                            text = if (metrics.inRotationCount > 0) {
                                "${nf.format(metrics.inRotationCount)} in rotation · ${nf.format(metrics.totalCards)} in bank"
                            } else if (isLoadingBank) {
                                "Loading ME board exam bank…"
                            } else {
                                "${nf.format(metrics.totalCards)} ME board questions ready offline"
                            },
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }
                }
                Spacer(Modifier.height(18.dp))
                QBankButton(
                    text = if (metrics.dueCount > 0) "Review now" else "Study new cards",
                    leadingIcon = Icons.Rounded.PlayArrow,
                    onClick = onStartDueReview,
                    variant = QBankButtonVariant.Primary,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("today_primary_review_button"),
                )
            }
        }

        // 2x2 Tonal Shortcut Grid
        item(key = "shortcuts") {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                SectionHeader(title = "Jump in")
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                    TonalShortcutTile(
                        title = "Quick 10",
                        subtitle = "Random board sprint",
                        icon = Icons.Rounded.Bolt,
                        iconBg = extras.tile1Bg,
                        iconFg = extras.tile1Fg,
                        onClick = onStartQuick10,
                        modifier = Modifier.weight(1f),
                        testTagName = "today_quick_10_tile",
                    )
                    TonalShortcutTile(
                        title = "Build a quiz",
                        subtitle = "Custom card sets",
                        icon = Icons.Outlined.Build,
                        iconBg = extras.tile2Bg,
                        iconFg = extras.tile2Fg,
                        onClick = onOpenReviewSets,
                        modifier = Modifier.weight(1f),
                        testTagName = "today_build_quiz_tile",
                    )
                }
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                    TonalShortcutTile(
                        title = "Bookmarks",
                        subtitle = "${nf.format(metrics.bookmarkCount)} saved",
                        icon = Icons.Outlined.BookmarkBorder,
                        iconBg = extras.tile3Bg,
                        iconFg = extras.tile3Fg,
                        onClick = onOpenBookmarks,
                        modifier = Modifier.weight(1f),
                        testTagName = "today_bookmarks_tile",
                    )
                    TonalShortcutTile(
                        title = "Mistakes",
                        subtitle = "${nf.format(metrics.mistakeCount)} to retry",
                        icon = Icons.Outlined.ErrorOutline,
                        iconBg = extras.tile4Bg,
                        iconFg = extras.tile4Fg,
                        onClick = onOpenMistakes,
                        modifier = Modifier.weight(1f),
                        testTagName = "today_mistakes_tile",
                    )
                }
            }
        }

        // Continue reading (Phase 6)
        if (continueNote != null) {
            item(key = "continue_reading") {
                val pct = (continueNoteProgress * 100f).toInt().coerceIn(0, 100)
                ContinueReadingCard(
                    kicker = "Continue reading",
                    title = continueNote.title,
                    subtitle = listOf(continueNote.boardGroup, continueNote.subject)
                        .filter { it.isNotBlank() }
                        .joinToString(" · "),
                    progressFraction = if (continueNoteProgress > 0.01f) continueNoteProgress else null,
                    progressLabel = if (pct > 0) "$pct% read" else null,
                    compact = true,
                    onClick = { onOpenContinueNote(continueNote) },
                    testTagName = "today_continue_reading_card",
                )
            }
        }

        // Recents
        if (recents.isNotEmpty()) {
            item(key = "recents") {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    SectionHeader(title = "Pick up where you left off")
                    Surface(
                        shape = MaterialTheme.shapes.large,
                        color = MaterialTheme.colorScheme.surfaceContainerLow,
                        border = BorderStroke(1.dp, extras.glassBorder),
                    ) {
                        Column(modifier = Modifier.fillMaxWidth()) {
                            recents.take(5).forEachIndexed { idx, entry ->
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .clickable { onOpenRecent(entry) }
                                        .heightIn(min = 56.dp)
                                        .padding(horizontal = 16.dp, vertical = 12.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                                ) {
                                    Icon(
                                        imageVector = Icons.Outlined.History,
                                        contentDescription = entry.kind,
                                        tint = MaterialTheme.colorScheme.primary,
                                        modifier = Modifier.size(20.dp),
                                    )
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(
                                            text = entry.title,
                                            style = MaterialTheme.typography.titleSmall,
                                            maxLines = 1,
                                            overflow = TextOverflow.Ellipsis,
                                        )
                                        Text(
                                            text = entry.kind,
                                            style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                                        )
                                    }
                                    Icon(
                                        imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                                        contentDescription = "Open",
                                        tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                        modifier = Modifier.size(18.dp),
                                    )
                                }
                                if (idx < minOf(recents.size, 5) - 1) {
                                    HorizontalDivider(
                                        modifier = Modifier.padding(horizontal = 16.dp),
                                        color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f),
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }

        // Progress by ME Board Exam Group
        item(key = "board_groups") {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                SectionHeader(title = "Progress by board exam subject")
                Surface(
                    shape = MaterialTheme.shapes.large,
                    color = MaterialTheme.colorScheme.surfaceContainerLow,
                    border = BorderStroke(1.dp, extras.glassBorder),
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 6.dp),
                    ) {
                        metrics.groupStats.forEachIndexed { idx, stat ->
                            val frac = if (stat.total > 0) stat.tried.toFloat() / stat.total.toFloat() else 0f
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable { onOpenGroupCards(stat.group) }
                                    .padding(horizontal = 16.dp, vertical = 14.dp)
                                    .testTag("today_group_${stat.group.lowercase()}"),
                                verticalArrangement = Arrangement.spacedBy(8.dp),
                            ) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically,
                                ) {
                                    Column(modifier = Modifier.weight(1f)) {
                                        Row(
                                            verticalAlignment = Alignment.CenterVertically,
                                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                                        ) {
                                            StatusPill(
                                                text = stat.group,
                                                containerColor = MaterialTheme.colorScheme.primaryContainer,
                                                contentColor = MaterialTheme.colorScheme.onPrimaryContainer,
                                            )
                                            Text(
                                                text = stat.label,
                                                style = MaterialTheme.typography.titleSmall,
                                                maxLines = 1,
                                                overflow = TextOverflow.Ellipsis,
                                            )
                                        }
                                    }
                                    Text(
                                        text = if (stat.accuracyPct != null) {
                                            "${stat.accuracyPct}% acc"
                                        } else {
                                            "${nf.format(stat.total)} cards"
                                        },
                                        style = MaterialTheme.typography.labelMedium,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    )
                                }
                                LinearProgressIndicator(
                                    progress = { frac.coerceIn(0f, 1f) },
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(6.dp)
                                        .clip(CircleShape),
                                    color = MaterialTheme.colorScheme.primary,
                                    trackColor = MaterialTheme.colorScheme.surfaceContainerHighest,
                                )
                                Text(
                                    text = "${nf.format(stat.tried)} / ${nf.format(stat.total)} tried",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                )
                            }
                            if (idx < metrics.groupStats.lastIndex) {
                                HorizontalDivider(
                                    modifier = Modifier.padding(horizontal = 16.dp),
                                    color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f),
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
