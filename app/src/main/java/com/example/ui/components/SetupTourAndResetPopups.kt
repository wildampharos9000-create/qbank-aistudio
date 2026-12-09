package com.example.ui.components

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.MenuBook
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.outlined.Calculate
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.RestartAlt
import androidx.compose.material.icons.outlined.Style
import androidx.compose.material.icons.outlined.TipsAndUpdates
import androidx.compose.material.icons.outlined.ViewList
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.domain.SetupWizardEngine
import com.example.domain.SetupWizardEngine.FreshStartOptions
import com.example.domain.SetupWizardEngine.TourStep
import com.example.ui.theme.PlusJakartaSansFamily
import com.example.ui.theme.QBankTheme

/**
 * Floating interactive 5-tab coach-mark pop-up shown after setup (when enabled).
 * As the user steps through, the real underlying tab switches live behind the pop-up.
 */
@Composable
fun InteractiveTabTourPopup(
    step: TourStep,
    onNext: () -> Unit,
    onBack: () -> Unit,
    onJumpTo: (TourStep) -> Unit,
    onSkip: () -> Unit,
) {
    BackHandler(onBack = {
        if (step.index > 0) onBack() else onSkip()
    })

    val extras = QBankTheme.extras
    val reducedMotion = QBankTheme.reducedMotion
    val isLast = step.index == TourStep.entries.lastIndex

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.scrim.copy(alpha = 0.28f))
            .navigationBarsPadding()
            .padding(horizontal = 16.dp)
            .padding(bottom = 96.dp)
            .testTag("guided_tour_overlay"),
        contentAlignment = Alignment.BottomCenter,
    ) {
        Surface(
            shape = QBankTheme.shapes.heroCard,
            color = MaterialTheme.colorScheme.surfaceContainerHigh,
            border = BorderStroke(1.5.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.35f)),
            modifier = Modifier
                .fillMaxWidth()
                .widthIn(max = 460.dp)
                .shadow(
                    elevation = 18.dp,
                    shape = QBankTheme.shapes.heroCard,
                    ambientColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.22f),
                    spotColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.22f),
                )
                .testTag("guided_tour_popup"),
        ) {
            AnimatedContent(
                targetState = step,
                transitionSpec = {
                    if (reducedMotion) {
                        fadeIn(tween(0)) togetherWith fadeOut(tween(0))
                    } else {
                        fadeIn(spring(stiffness = Spring.StiffnessMediumLow)) togetherWith
                            fadeOut(spring(stiffness = Spring.StiffnessMedium))
                    }
                },
                label = "guided_tour_step",
            ) { current ->
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(18.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween,
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(10.dp),
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(38.dp)
                                    .clip(QBankTheme.shapes.iconBadge)
                                    .background(MaterialTheme.colorScheme.primaryContainer),
                                contentAlignment = Alignment.Center,
                            ) {
                                Icon(
                                    imageVector = tourStepIcon(current),
                                    contentDescription = current.tabLabel,
                                    tint = MaterialTheme.colorScheme.primary,
                                    modifier = Modifier.size(20.dp),
                                )
                            }
                            StatusPill(
                                text = "${current.index + 1} / ${TourStep.entries.size} · ${current.tabLabel.uppercase()}",
                                containerColor = MaterialTheme.colorScheme.primaryContainer,
                                contentColor = MaterialTheme.colorScheme.onPrimaryContainer,
                            )
                        }
                        TextButton(
                            onClick = onSkip,
                            modifier = Modifier.testTag("tour_skip_button"),
                        ) {
                            Text("Skip tour")
                        }
                    }

                    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Text(
                            text = current.title,
                            style = MaterialTheme.typography.titleLarge.copy(
                                fontFamily = PlusJakartaSansFamily,
                                fontWeight = FontWeight.Bold,
                            ),
                            color = MaterialTheme.colorScheme.onSurface,
                        )
                        Text(
                            text = current.body,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }

                    Surface(
                        shape = MaterialTheme.shapes.medium,
                        color = MaterialTheme.colorScheme.surfaceContainerLow,
                        border = BorderStroke(1.dp, extras.glassBorder),
                        modifier = Modifier.fillMaxWidth(),
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                        ) {
                            Icon(
                                imageVector = Icons.Outlined.TipsAndUpdates,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(18.dp),
                            )
                            Text(
                                text = current.tip,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurface,
                            )
                        }
                    }

                    // Interactive tappable dots for each tab
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.Center,
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        TourStep.entries.forEach { dot ->
                            val active = dot == current
                            Box(
                                modifier = Modifier
                                    .padding(horizontal = 4.dp)
                                    .size(width = if (active) 22.dp else 8.dp, height = 8.dp)
                                    .clip(CircleShape)
                                    .background(
                                        if (active) MaterialTheme.colorScheme.primary
                                        else MaterialTheme.colorScheme.outlineVariant,
                                    )
                                    .clickable { onJumpTo(dot) }
                                    .testTag("tour_dot_${dot.tabRoute}"),
                            )
                        }
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                    ) {
                        if (current.index > 0) {
                            OutlinedButton(
                                onClick = onBack,
                                shape = CircleShape,
                                modifier = Modifier
                                    .heightIn(min = 48.dp)
                                    .testTag("tour_back_button"),
                            ) {
                                Icon(
                                    imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                                    contentDescription = "Previous",
                                    modifier = Modifier.size(18.dp),
                                )
                                Spacer(Modifier.width(4.dp))
                                Text("Prev")
                            }
                        }
                        QBankButton(
                            onClick = onNext,
                            modifier = Modifier
                                .weight(1f)
                                .testTag("tour_next_button"),
                        ) {
                            Text(if (isLast) "Start studying" else "Next tab")
                            Spacer(Modifier.width(6.dp))
                            Icon(
                                imageVector = if (isLast) Icons.Rounded.Check else Icons.AutoMirrored.Rounded.ArrowForward,
                                contentDescription = null,
                                modifier = Modifier.size(18.dp),
                            )
                        }
                    }
                }
            }
        }
    }
}

private fun tourStepIcon(step: TourStep): ImageVector = when (step) {
    TourStep.TODAY -> Icons.Outlined.Home
    TourStep.LIBRARY -> Icons.AutoMirrored.Outlined.MenuBook
    TourStep.REVIEW -> Icons.Outlined.ViewList
    TourStep.DRILL -> Icons.Outlined.Calculate
    TourStep.CARDS -> Icons.Outlined.Style
}

/**
 * Interactive Full Fresh-Start Reset pop-up launched from Settings -> Backup & Data.
 * Lets the user choose exactly what to wipe before restarting the interactive setup procedure.
 */
@Composable
fun FreshStartResetDialog(
    onDismiss: () -> Unit,
    onConfirmFreshStart: (FreshStartOptions) -> Unit,
) {
    val extras = QBankTheme.extras
    var clearProgress by remember { mutableStateOf(true) }
    var clearSavedSets by remember { mutableStateOf(true) }
    var clearCardEdits by remember { mutableStateOf(true) }
    var clearDownloadedContent by remember { mutableStateOf(true) }
    var clearPreferences by remember { mutableStateOf(true) }

    val options = FreshStartOptions(
        clearProgress = clearProgress,
        clearSavedSets = clearSavedSets,
        clearCardEdits = clearCardEdits,
        clearDownloadedContent = clearDownloadedContent,
        clearPreferences = clearPreferences,
    )

    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = MaterialTheme.colorScheme.surfaceContainerHigh,
        shape = MaterialTheme.shapes.large,
        icon = {
            Icon(
                imageVector = Icons.Outlined.RestartAlt,
                contentDescription = null,
                tint = extras.bad,
            )
        },
        title = {
            Text("Fresh Start Reset?", style = MaterialTheme.typography.titleLarge)
        },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(
                    text = "Reset app contents for a clean start and relaunch the interactive setup procedure. Choose what to clear:",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
                ResetCheckRow(
                    title = "Study progress & reading marks",
                    subtitle = "SRS schedules, attempts, bookmarks, notes, recents & drill stats",
                    checked = clearProgress,
                    onCheckedChange = { clearProgress = it },
                    testTagName = "fresh_reset_chk_progress",
                )
                ResetCheckRow(
                    title = "Saved card & drill sets",
                    subtitle = "Custom review sets and drill sets",
                    checked = clearSavedSets,
                    onCheckedChange = { clearSavedSets = it },
                    testTagName = "fresh_reset_chk_sets",
                )
                ResetCheckRow(
                    title = "Local card edits",
                    subtitle = "Revert all locally edited question fields",
                    checked = clearCardEdits,
                    onCheckedChange = { clearCardEdits = it },
                    testTagName = "fresh_reset_chk_edits",
                )
                ResetCheckRow(
                    title = "Downloaded & imported files",
                    subtitle = "Clear local/GitHub content files & cached figures",
                    checked = clearDownloadedContent,
                    onCheckedChange = { clearDownloadedContent = it },
                    testTagName = "fresh_reset_chk_downloaded",
                )
                ResetCheckRow(
                    title = "Preferences & theme settings",
                    subtitle = "Reset mode, palette, font, and daily pace to defaults",
                    checked = clearPreferences,
                    onCheckedChange = { clearPreferences = it },
                    testTagName = "fresh_reset_chk_prefs",
                )
            }
        },
        confirmButton = {
            TextButton(
                onClick = { onConfirmFreshStart(options) },
                modifier = Modifier.testTag("fresh_reset_confirm_button"),
            ) {
                Text("Reset & Setup", color = extras.bad, fontWeight = FontWeight.Bold)
            }
        },
        dismissButton = {
            TextButton(
                onClick = onDismiss,
                modifier = Modifier.testTag("fresh_reset_cancel_button"),
            ) {
                Text("Cancel")
            }
        },
    )
}

@Composable
private fun ResetCheckRow(
    title: String,
    subtitle: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
    testTagName: String,
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(MaterialTheme.shapes.small)
            .clickable { onCheckedChange(!checked) }
            .padding(vertical = 4.dp)
            .testTag(testTagName),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        Checkbox(
            checked = checked,
            onCheckedChange = onCheckedChange,
        )
        Column(modifier = Modifier.weight(1f)) {
            Text(text = title, style = MaterialTheme.typography.titleSmall)
            Text(
                text = subtitle,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
    }
}
