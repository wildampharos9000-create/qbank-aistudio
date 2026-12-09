package com.example.ui.screens

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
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
import androidx.compose.material.icons.outlined.LibraryBooks
import androidx.compose.material.icons.outlined.SystemUpdateAlt
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Bolt
import androidx.compose.material.icons.rounded.Functions
import androidx.compose.material.icons.rounded.LocalFireDepartment
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.PrecisionManufacturing
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.selected
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.domain.AppSettings
import com.example.domain.ContentMode
import com.example.domain.PrimerNoteMeta
import com.example.domain.RecentEntry
import com.example.domain.StudyMode
import com.example.domain.ThemeMode
import com.example.ui.components.ContinueReadingCard
import com.example.ui.components.HeroCardContainer
import com.example.ui.components.QBankButton
import com.example.ui.components.QBankButtonVariant
import com.example.ui.components.SectionHeader
import com.example.ui.components.StatusPill
import com.example.ui.components.TonalShortcutTile
import com.example.ui.theme.PlusJakartaSansFamily
import com.example.ui.theme.QBankTheme
import com.example.ui.theme.colorSchemeFor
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
    onQuickLoadBuiltIn: () -> Unit = {},
    onOpenSetupWizard: () -> Unit = {},
    modifier: Modifier = Modifier,
) {
    val extras = QBankTheme.extras
    val nf = remember { NumberFormat.getIntegerInstance() }
    val todayLabel = remember {
        SimpleDateFormat("EEEE, MMMM d", Locale.getDefault()).format(Date())
    }
    val systemDark = isSystemInDarkTheme()
    val isDark = when (settings.themeMode) {
        ThemeMode.AUTO -> systemDark
        ThemeMode.DARK -> true
        ThemeMode.LIGHT -> false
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
        // Phase 8 / 10d Content Update Ready banner
        if (contentUpdateReady) {
            item(key = "content_update_banner") {
                val bannerText = if (contentUpdateMessage.startsWith("Loaded ")) {
                    contentUpdateMessage
                } else {
                    "New cards and notes are ready"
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

        // Fresh Start empty-content card when user chose an empty slate
        if (!isLoadingBank && settings.contentMode == ContentMode.EMPTY && metrics.totalCards == 0) {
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
                                text = "Fresh Start — Ready for Content",
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.onPrimaryContainer,
                            )
                        }
                        Text(
                            text = "You're starting from an empty slate. Load the built-in ME Board Exam library anytime, or reopen the setup wizard to import local files or sync from GitHub.",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.85f),
                        )
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp),
                        ) {
                            QBankButton(
                                text = "Load Built-in",
                                leadingIcon = Icons.Outlined.LibraryBooks,
                                onClick = onQuickLoadBuiltIn,
                                variant = QBankButtonVariant.Primary,
                                modifier = Modifier
                                    .weight(1f)
                                    .testTag("today_empty_load_builtin_button"),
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

        // Focused Study Mode Selector (PIPE / MESL / MDSP)
        item(key = "study_mode_selector") {
            StudyModeSelectorCard(
                activeMode = studyMode,
                settings = settings,
                isDark = isDark,
                onSelectMode = onSelectStudyMode,
            )
        }

        // Expressive Hero Card (scoped to active StudyMode)
        item(key = "hero") {
            HeroCardContainer {
                Text(
                    text = "${studyMode.code} · ${todayLabel.uppercase()}",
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
                                "${nf.format(metrics.inRotationCount)} in rotation · ${nf.format(metrics.totalCards)} ${studyMode.code} cards"
                            } else if (isLoadingBank) {
                                "Loading ${studyMode.code} board exam bank…"
                            } else {
                                "${nf.format(metrics.totalCards)} ${studyMode.code} questions ready offline"
                            },
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }
                }
                Spacer(Modifier.height(18.dp))
                QBankButton(
                    text = if (metrics.dueCount > 0) "Review ${studyMode.code} now" else "Study ${studyMode.code} cards",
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
                SectionHeader(title = "Jump in · ${studyMode.code}")
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                    TonalShortcutTile(
                        title = "Quick 10",
                        subtitle = "Random ${studyMode.code} sprint",
                        icon = Icons.Rounded.Bolt,
                        iconBg = extras.tile1Bg,
                        iconFg = extras.tile1Fg,
                        onClick = onStartQuick10,
                        modifier = Modifier.weight(1f),
                        testTagName = "today_quick_10_tile",
                    )
                    TonalShortcutTile(
                        title = "Build a quiz",
                        subtitle = "${studyMode.code} card sets",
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

        // Continue reading (scoped to active StudyMode)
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

        // Recents (scoped to active StudyMode)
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

        // Focused Progress in Active Mode + Per-Subject Breakdown
        item(key = "mode_progress") {
            val activeStat = metrics.activeGroupStat ?: metrics.groupStats.firstOrNull()
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                SectionHeader(title = "${studyMode.code} progress by subject")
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
                                    Row(
                                        modifier = Modifier.weight(1f),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                                    ) {
                                        StatusPill(
                                            text = activeStat.group,
                                            containerColor = MaterialTheme.colorScheme.primaryContainer,
                                            contentColor = MaterialTheme.colorScheme.onPrimaryContainer,
                                        )
                                        Text(
                                            text = activeStat.label,
                                            style = MaterialTheme.typography.titleSmall,
                                            maxLines = 1,
                                            overflow = TextOverflow.Ellipsis,
                                        )
                                    }
                                    Text(
                                        text = if (activeStat.accuracyPct != null) {
                                            "${activeStat.accuracyPct}% acc"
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
                                        .height(7.dp)
                                        .clip(CircleShape),
                                    color = MaterialTheme.colorScheme.primary,
                                    trackColor = MaterialTheme.colorScheme.surfaceContainerHighest,
                                )
                                Text(
                                    text = "${nf.format(activeStat.tried)} / ${nf.format(activeStat.total)} tried overall",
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
                                                "${subj.accuracyPct}% acc · ${nf.format(subj.tried)}/${nf.format(subj.total)}"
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

@Composable
private fun StudyModeSelectorCard(
    activeMode: StudyMode,
    settings: AppSettings,
    isDark: Boolean,
    onSelectMode: (StudyMode) -> Unit,
) {
    val extras = QBankTheme.extras
    val reducedMotion = QBankTheme.reducedMotion

    Surface(
        shape = MaterialTheme.shapes.large,
        color = MaterialTheme.colorScheme.surfaceContainerLow,
        border = BorderStroke(1.dp, extras.glassBorder),
        modifier = Modifier
            .fillMaxWidth()
            .testTag("today_mode_selector_card"),
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(
                    text = "STUDY MODE",
                    style = MaterialTheme.typography.labelSmall.copy(
                        fontFamily = PlusJakartaSansFamily,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 0.9.sp,
                    ),
                    color = MaterialTheme.colorScheme.primary,
                )
                Text(
                    text = activeMode.fullName,
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                StudyMode.entries.forEach { mode ->
                    val isSelected = mode == activeMode
                    val modeScheme = colorSchemeFor(settings.paletteFor(mode), isDark)
                    val interactionSource = remember { MutableInteractionSource() }
                    val pressed by interactionSource.collectIsPressedAsState()

                    val scale by animateFloatAsState(
                        targetValue = if (pressed && !reducedMotion) 0.96f else 1f,
                        animationSpec = if (reducedMotion) tween(0) else spring(
                            dampingRatio = 0.72f,
                            stiffness = Spring.StiffnessMedium,
                        ),
                        label = "mode_tile_scale_${mode.code}",
                    )
                    val containerColor by animateColorAsState(
                        targetValue = if (isSelected) modeScheme.primaryContainer else MaterialTheme.colorScheme.surfaceContainerHigh.copy(alpha = 0.65f),
                        animationSpec = if (reducedMotion) tween(0) else spring(stiffness = Spring.StiffnessMediumLow),
                        label = "mode_tile_bg_${mode.code}",
                    )
                    val borderColor by animateColorAsState(
                        targetValue = if (isSelected) modeScheme.primary else extras.glassBorder,
                        animationSpec = if (reducedMotion) tween(0) else spring(stiffness = Spring.StiffnessMediumLow),
                        label = "mode_tile_border_${mode.code}",
                    )

                    Surface(
                        onClick = { onSelectMode(mode) },
                        interactionSource = interactionSource,
                        shape = MaterialTheme.shapes.medium,
                        color = containerColor,
                        border = BorderStroke(if (isSelected) 1.5.dp else 1.dp, borderColor),
                        modifier = Modifier
                            .weight(1f)
                            .scale(scale)
                            .heightIn(min = 66.dp)
                            .semantics { selected = isSelected }
                            .testTag("today_mode_${mode.code.lowercase()}"),
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 8.dp, vertical = 10.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(6.dp),
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(6.dp),
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(8.dp)
                                        .clip(CircleShape)
                                        .background(modeScheme.primary),
                                )
                                Icon(
                                    imageVector = studyModeIcon(mode),
                                    contentDescription = "${mode.code} — ${mode.fullName}",
                                    tint = if (isSelected) modeScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant,
                                    modifier = Modifier.size(18.dp),
                                )
                            }
                            Text(
                                text = mode.label,
                                style = MaterialTheme.typography.titleSmall.copy(
                                    fontFamily = PlusJakartaSansFamily,
                                    fontWeight = if (isSelected) FontWeight.Bold else FontWeight.SemiBold,
                                ),
                                color = if (isSelected) modeScheme.onPrimaryContainer else MaterialTheme.colorScheme.onSurface,
                                maxLines = 1,
                            )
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
