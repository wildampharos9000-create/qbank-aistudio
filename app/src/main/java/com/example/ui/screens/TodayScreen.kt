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
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material.icons.outlined.Build
import androidx.compose.material.icons.outlined.ErrorOutline
import androidx.compose.material.icons.outlined.History
import androidx.compose.material.icons.outlined.LibraryBooks
import androidx.compose.material.icons.outlined.SystemUpdateAlt
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Bolt
import androidx.compose.material.icons.rounded.Functions
import androidx.compose.material.icons.rounded.LocalFireDepartment
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.PrecisionManufacturing
import androidx.compose.material.icons.rounded.Verified
import androidx.compose.material3.FilterChip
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
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.domain.AppSettings
import com.example.domain.PrimerNoteMeta
import com.example.domain.RecentEntry
import com.example.domain.StudyMode
import com.example.ui.components.CompactContinueReadingBar
import com.example.ui.components.HeroCardContainer
import com.example.ui.components.QBankButton
import com.example.ui.components.QBankButtonVariant
import com.example.ui.components.SectionHeader
import com.example.ui.components.TonalShortcutTile
import com.example.ui.theme.PlusJakartaSansFamily
import com.example.ui.theme.QBankDefaults
import com.example.ui.theme.QBankTheme
import com.example.viewmodel.TodayMetrics
import java.text.NumberFormat
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun TodayScreen(
    studyMode: StudyMode,
    settings: AppSettings,
    metrics: TodayMetrics,
    recents: List<RecentEntry>,
    isLoadingBank: Boolean,
    contentPadding: PaddingValues,
    onSelectStudyMode: (StudyMode) -> Unit,
    onStartDueReview: () -> Unit,
    onStartQuick10: () -> Unit,
    onOpenReviewSets: () -> Unit,
    onOpenBookmarks: () -> Unit,
    onOpenMistakes: () -> Unit,
    onOpenGroupCards: (String) -> Unit,
    onOpenSubjectCards: (String) -> Unit,
    onOpenRecent: (RecentEntry) -> Unit,
    continueNote: PrimerNoteMeta? = null,
    continueNoteProgress: Float = 0f,
    onOpenContinueNote: (PrimerNoteMeta) -> Unit = {},
    contentUpdateReady: Boolean = false,
    contentUpdateMessage: String = "",
    onRestartForContentUpdate: () -> Unit = {},
    onOpenAddContent: () -> Unit = {},
    onOpenSetupWizard: () -> Unit = {},
    onToggleConfirmedOnly: (Boolean) -> Unit = {},
    listState: LazyListState = rememberLazyListState(),
    modifier: Modifier = Modifier,
) {
    val extras = QBankTheme.extras
    val nf = remember { NumberFormat.getIntegerInstance() }
    val todayLabel = remember {
        SimpleDateFormat("EEEE, MMMM d", Locale.getDefault()).format(Date())
    }

    LazyColumn(
        state = listState,
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(
            start = 16.dp,
            end = 16.dp,
            top = contentPadding.calculateTopPadding() + 8.dp,
            bottom = contentPadding.calculateBottomPadding() + 28.dp,
        ),
        verticalArrangement = Arrangement.spacedBy(18.dp),
    ) {
        // Phase 8 / 10d Content Update Ready banner
        if (contentUpdateReady) {
            item(key = "content_update_banner") {
                val bannerText = if (contentUpdateMessage.startsWith("Loaded ")) {
                    contentUpdateMessage
                } else {
                    "Content update ready"
                }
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
                            text = bannerText,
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

        // Fresh Start empty-content card when workspace has no cards loaded
        if (!isLoadingBank && metrics.totalCards == 0) {
            item(key = "fresh_start_empty_card") {
                Surface(
                    shape = MaterialTheme.shapes.large,
                    color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.72f),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.30f)),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("today_fresh_start_empty_card"),
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(18.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp),
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(10.dp),
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.AutoAwesome,
                                contentDescription = "Fresh start",
                                tint = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(22.dp),
                            )
                            Text(
                                text = "Empty workspace",
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.onPrimaryContainer,
                            )
                        }
                        Text(
                            text = "Import files or sync from GitHub.",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.85f),
                        )
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp),
                        ) {
                            QBankButton(
                                text = "Add Content",
                                leadingIcon = Icons.Outlined.LibraryBooks,
                                onClick = onOpenAddContent,
                                variant = QBankButtonVariant.Primary,
                                modifier = Modifier
                                    .weight(1f)
                                    .testTag("today_empty_add_content_button"),
                            )
                            QBankButton(
                                text = "Setup Wizard",
                                onClick = onOpenSetupWizard,
                                variant = QBankButtonVariant.Secondary,
                                modifier = Modifier
                                    .weight(1f)
                                    .testTag("today_empty_open_setup_button"),
                            )
                        }
                    }
                }
            }
        }

        // Expressive Hero Card (mode is already selected in top bar dropdown)
        item(key = "hero") {
            HeroCardContainer {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Text(
                        text = todayLabel.uppercase(),
                        style = MaterialTheme.typography.labelSmall.copy(
                            fontFamily = PlusJakartaSansFamily,
                            fontWeight = FontWeight.Bold,
                            fontSize = 12.sp,
                            letterSpacing = 0.9.sp,
                        ),
                        color = MaterialTheme.colorScheme.primary,
                    )
                    FilterChip(
                        selected = settings.confirmedOnlyStudy,
                        onClick = { onToggleConfirmedOnly(!settings.confirmedOnlyStudy) },
                        label = {
                            Text(
                                text = "Confirmed only",
                                style = MaterialTheme.typography.labelSmall,
                            )
                        },
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.Rounded.Verified,
                                contentDescription = null,
                                modifier = Modifier.size(16.dp),
                            )
                        },
                        shape = QBankTheme.shapes.pill,
                        colors = QBankDefaults.filterChipColors(),
                        modifier = Modifier.testTag("today_confirmed_only_chip"),
                    )
                }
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
                            text = if (metrics.dueCount == 1) "card due" else "cards due",
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onSurface,
                        )
                        Text(
                            text = if (metrics.inRotationCount > 0) {
                                "${nf.format(metrics.inRotationCount)} in rotation · ${nf.format(metrics.totalCards)} total"
                            } else if (isLoadingBank) {
                                "Loading…"
                            } else if (metrics.totalCards == 0) {
                                "No cards loaded"
                            } else {
                                "${nf.format(metrics.totalCards)} cards"
                            },
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }
                }
                Spacer(Modifier.height(18.dp))
                QBankButton(
                    text = if (metrics.dueCount > 0) "Review now" else "Study cards",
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
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                    TonalShortcutTile(
                        title = "Quick 10",
                        subtitle = "10 random",
                        icon = Icons.Rounded.Bolt,
                        iconBg = extras.tile1Bg,
                        iconFg = extras.tile1Fg,
                        onClick = onStartQuick10,
                        modifier = Modifier.weight(1f),
                        testTagName = "today_quick_10_tile",
                    )
                    TonalShortcutTile(
                        title = "Card sets",
                        subtitle = "Saved decks",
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
                        subtitle = "${nf.format(metrics.mistakeCount)} missed",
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

        // Compact 1-line Continue reading strip
        if (continueNote != null) {
            item(key = "continue_reading") {
                CompactContinueReadingBar(
                    subject = continueNote.subject,
                    topic = continueNote.title,
                    progressFraction = continueNoteProgress,
                    onClick = { onOpenContinueNote(continueNote) },
                    testTagName = "today_continue_reading_card",
                )
            }
        }

        // Recents (scoped to active StudyMode)
        if (recents.isNotEmpty()) {
            item(key = "recents") {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    SectionHeader(title = "Recents")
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

        // Card review progress by subject
        item(key = "mode_progress") {
            val activeStat = metrics.activeGroupStat ?: metrics.groupStats.firstOrNull()
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                SectionHeader(title = "Progress")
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
                        if (activeStat != null) {
                            val groupFrac = if (activeStat.total > 0) activeStat.tried.toFloat() / activeStat.total.toFloat() else 0f
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable { onOpenGroupCards(activeStat.group) }
                                    .padding(horizontal = 16.dp, vertical = 14.dp)
                                    .testTag("today_group_${activeStat.group.lowercase()}"),
                                verticalArrangement = Arrangement.spacedBy(8.dp),
                            ) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically,
                                ) {
                                    Text(
                                        text = activeStat.label,
                                        style = MaterialTheme.typography.titleSmall,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis,
                                        modifier = Modifier.weight(1f),
                                    )
                                    Spacer(Modifier.width(8.dp))
                                    Text(
                                        text = if (activeStat.accuracyPct != null) {
                                            "${activeStat.accuracyPct}%"
                                        } else {
                                            "${nf.format(activeStat.total)} cards"
                                        },
                                        style = MaterialTheme.typography.labelMedium,
                                        color = MaterialTheme.colorScheme.primary,
                                    )
                                }
                                LinearProgressIndicator(
                                    progress = { groupFrac.coerceIn(0f, 1f) },
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(6.dp)
                                        .clip(CircleShape),
                                    color = MaterialTheme.colorScheme.primary,
                                    trackColor = MaterialTheme.colorScheme.surfaceContainerHighest,
                                )
                                Text(
                                    text = "${nf.format(activeStat.tried)} / ${nf.format(activeStat.total)} tried",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                )
                            }
                        }

                        if (metrics.subjectStats.isNotEmpty()) {
                            HorizontalDivider(
                                modifier = Modifier.padding(horizontal = 16.dp),
                                color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.6f),
                            )
                            metrics.subjectStats.forEachIndexed { idx, subj ->
                                val frac = if (subj.total > 0) subj.tried.toFloat() / subj.total.toFloat() else 0f
                                Column(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .clickable { onOpenSubjectCards(subj.subject) }
                                        .padding(horizontal = 16.dp, vertical = 12.dp)
                                        .testTag("today_subject_${subj.subject.lowercase().replace(" ", "_")}"),
                                    verticalArrangement = Arrangement.spacedBy(6.dp),
                                ) {
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        verticalAlignment = Alignment.CenterVertically,
                                    ) {
                                        Text(
                                            text = subj.subject,
                                            style = MaterialTheme.typography.titleSmall,
                                            maxLines = 1,
                                            overflow = TextOverflow.Ellipsis,
                                            modifier = Modifier.weight(1f),
                                        )
                                        Spacer(Modifier.width(8.dp))
                                        Text(
                                            text = if (subj.accuracyPct != null) {
                                                "${nf.format(subj.tried)}/${nf.format(subj.total)} · ${subj.accuracyPct}%"
                                            } else {
                                                "${nf.format(subj.tried)}/${nf.format(subj.total)}"
                                            },
                                            style = MaterialTheme.typography.labelSmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                                        )
                                    }
                                    LinearProgressIndicator(
                                        progress = { frac.coerceIn(0f, 1f) },
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .height(5.dp)
                                            .clip(CircleShape),
                                        color = MaterialTheme.colorScheme.primary.copy(alpha = 0.85f),
                                        trackColor = MaterialTheme.colorScheme.surfaceContainerHighest,
                                    )
                                }
                                if (idx < metrics.subjectStats.lastIndex) {
                                    HorizontalDivider(
                                        modifier = Modifier.padding(horizontal = 16.dp),
                                        color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.4f),
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

fun studyModeIcon(mode: StudyMode): ImageVector = when (mode) {
    StudyMode.PIPE -> Icons.Rounded.LocalFireDepartment
    StudyMode.MESL -> Icons.Rounded.Functions
    StudyMode.MDSP -> Icons.Rounded.PrecisionManufacturing
}
