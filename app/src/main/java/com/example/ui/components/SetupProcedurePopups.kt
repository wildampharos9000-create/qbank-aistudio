package com.example.ui.components

import android.net.Uri
import androidx.activity.compose.BackHandler
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.isSystemInDarkTheme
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
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.outlined.CloudDownload
import androidx.compose.material.icons.outlined.FolderOpen
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material.icons.outlined.LayersClear
import androidx.compose.material.icons.outlined.LibraryBooks
import androidx.compose.material.icons.outlined.Palette
import androidx.compose.material.icons.outlined.RestartAlt
import androidx.compose.material.icons.outlined.Tune
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Edit
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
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
import androidx.compose.ui.draw.scale
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.domain.AppSettings
import com.example.domain.ContentMode
import com.example.domain.PaletteOption
import com.example.domain.SetupWizardEngine
import com.example.domain.SetupWizardEngine.SetupStep
import com.example.domain.StudyMode
import com.example.domain.ThemeMode
import com.example.ui.screens.studyModeIcon
import com.example.ui.theme.DMSansFamily
import com.example.ui.theme.PlusJakartaSansFamily
import com.example.ui.theme.QBankTheme
import com.example.ui.theme.colorSchemeFor
import com.example.ui.theme.palettePreviewColor

/**
 * Interactive fresh-start setup procedure rendered as a floating pop-up dialog card
 * with live theme/palette preview behind it and secondary interactable pop-ups for
 * built-in bank preview, local file import, GitHub pull, and study mode tips.
 */
@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun SetupProcedurePopups(
    step: SetupStep,
    settings: AppSettings,
    selectedContentMode: ContentMode,
    wantTour: Boolean,
    canDismiss: Boolean,
    isCheckingContent: Boolean,
    localImportProgress: String?,
    importSummary: String?,
    onSetStep: (SetupStep) -> Unit,
    onNext: () -> Unit,
    onBack: () -> Unit,
    onDismiss: () -> Unit,
    onSelectContentMode: (ContentMode) -> Unit,
    onSelectStudyMode: (StudyMode) -> Unit,
    onSetThemeMode: (ThemeMode) -> Unit,
    onSetPalette: (PaletteOption) -> Unit,
    onSetReaderSerif: (Boolean) -> Unit,
    onSetReaderFontStep: (Int) -> Unit,
    onSetNewPerDay: (Int) -> Unit,
    onSetShuffleOptions: (Boolean) -> Unit,
    onSetWantTour: (Boolean) -> Unit,
    onSaveContentSource: (String, String, String) -> Unit,
    onSaveGitHubToken: (String, String, String) -> Unit,
    onCheckContentUpdates: () -> Unit,
    onImportCardFiles: (List<Uri>) -> Unit,
    onImportNoteFiles: (List<Uri>) -> Unit,
    onImportWorkbookFiles: (List<Uri>) -> Unit,
    onComplete: () -> Unit,
) {
    BackHandler(enabled = true) {
        if (step.index > 0) {
            onBack()
        } else if (canDismiss) {
            onDismiss()
        }
    }

    val extras = QBankTheme.extras
    val reducedMotion = QBankTheme.reducedMotion
    val systemDark = isSystemInDarkTheme()
    val isDark = when (settings.themeMode) {
        ThemeMode.AUTO -> systemDark
        ThemeMode.DARK -> true
        ThemeMode.LIGHT -> false
    }

    // Secondary interactable pop-up states
    var infoPopup by remember { mutableStateOf<Pair<String, String>?>(null) }
    var showBuiltInPreviewPopup by remember { mutableStateOf(false) }
    var showLocalImportSheet by remember { mutableStateOf(false) }
    var showGitHubPullPopup by remember { mutableStateOf(false) }

    val cardFilesLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.OpenMultipleDocuments(),
    ) { uris ->
        if (uris.isNotEmpty()) {
            showLocalImportSheet = false
            onImportCardFiles(uris)
        }
    }
    val noteFilesLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.OpenMultipleDocuments(),
    ) { uris ->
        if (uris.isNotEmpty()) {
            showLocalImportSheet = false
            onImportNoteFiles(uris)
        }
    }
    val workbookFilesLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.OpenMultipleDocuments(),
    ) { uris ->
        if (uris.isNotEmpty()) {
            showLocalImportSheet = false
            onImportWorkbookFiles(uris)
        }
    }

    // Atmospheric modal backdrop over the live themed QBank background
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.scrim.copy(alpha = if (isDark) 0.62f else 0.36f))
            .safeDrawingPadding()
            .padding(horizontal = 16.dp, vertical = 14.dp)
            .testTag("setup_wizard_backdrop"),
        contentAlignment = Alignment.Center,
    ) {
        Surface(
            shape = QBankTheme.shapes.heroCard,
            color = MaterialTheme.colorScheme.surfaceContainerHigh,
            border = BorderStroke(1.dp, extras.glassBorder),
            modifier = Modifier
                .fillMaxWidth()
                .widthIn(max = 480.dp)
                .shadow(
                    elevation = 24.dp,
                    shape = QBankTheme.shapes.heroCard,
                    ambientColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.20f),
                    spotColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.20f),
                )
                .testTag("setup_wizard_popup"),
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp),
            ) {
                // Header: step badge + interactive progress pills + optional close
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween,
                    ) {
                        StatusPill(
                            text = "STEP ${step.index + 1} OF ${SetupStep.entries.size} · ${step.shortLabel.uppercase()}",
                            containerColor = MaterialTheme.colorScheme.primaryContainer,
                            contentColor = MaterialTheme.colorScheme.onPrimaryContainer,
                        )
                        if (canDismiss) {
                            IconButton(
                                onClick = onDismiss,
                                modifier = Modifier
                                    .size(40.dp)
                                    .testTag("setup_close_button"),
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.Close,
                                    contentDescription = "Close setup",
                                    tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                )
                            }
                        }
                    }

                    // Interactive segmented progress bar — tap any step to jump!
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                    ) {
                        SetupStep.entries.forEach { s ->
                            val reached = s.index <= step.index
                            val barColor by animateColorAsState(
                                targetValue = when {
                                    s == step -> MaterialTheme.colorScheme.primary
                                    reached -> MaterialTheme.colorScheme.primary.copy(alpha = 0.48f)
                                    else -> MaterialTheme.colorScheme.surfaceContainerHighest
                                },
                                animationSpec = if (reducedMotion) tween(0) else spring(),
                                label = "setup_step_bar_${s.index}",
                            )
                            Box(
                                modifier = Modifier
                                    .weight(1f)
                                    .height(7.dp)
                                    .clip(CircleShape)
                                    .background(barColor)
                                    .clickable { onSetStep(s) }
                                    .testTag("setup_step_pill_${s.index}"),
                            )
                        }
                    }
                }

                // Animated step body inside scrollable container so compact phones never clip
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f, fill = false)
                        .heightIn(max = 470.dp),
                ) {
                    AnimatedContent(
                        targetState = step,
                        transitionSpec = {
                            if (reducedMotion) {
                                fadeIn(tween(0)) togetherWith fadeOut(tween(0))
                            } else {
                                val forward = targetState.index >= initialState.index
                                val slideIn = slideInHorizontally(
                                    spring(dampingRatio = 0.85f, stiffness = Spring.StiffnessMediumLow),
                                ) { if (forward) it / 4 else -it / 4 }
                                val slideOut = slideOutHorizontally(
                                    spring(dampingRatio = 0.85f, stiffness = Spring.StiffnessMedium),
                                ) { if (forward) -it / 5 else it / 5 }
                                (slideIn + fadeIn() + scaleIn(initialScale = 0.97f)) togetherWith (slideOut + fadeOut())
                            }
                        },
                        label = "setup_step_content",
                    ) { currentStep ->
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .verticalScroll(rememberScrollState()),
                            verticalArrangement = Arrangement.spacedBy(14.dp),
                        ) {
                            when (currentStep) {
                                SetupStep.WELCOME -> WelcomeStepContent(
                                    onTapFeatureTip = { title, body -> infoPopup = title to body },
                                )

                                SetupStep.CONTENT -> ContentStepContent(
                                    selectedMode = selectedContentMode,
                                    isCheckingContent = isCheckingContent,
                                    localImportProgress = localImportProgress,
                                    importSummary = importSummary,
                                    onSelectMode = onSelectContentMode,
                                    onPreviewBuiltIn = { showBuiltInPreviewPopup = true },
                                    onOpenLocalImport = { showLocalImportSheet = true },
                                    onOpenGitHubPull = { showGitHubPullPopup = true },
                                )

                                SetupStep.FOCUS_MODE -> FocusModeStepContent(
                                    settings = settings,
                                    isDark = isDark,
                                    onSelectMode = onSelectStudyMode,
                                    onShowModeTip = {
                                        infoPopup = "How Study Modes Work" to
                                            "Choosing PIPE, MESL, or MDSP focuses all 5 tabs (Today, Library, Review, Drill, Cards) on that board group and gives each group its own accent palette. You can switch anytime from the top bar without losing progress in other groups."
                                    },
                                )

                                SetupStep.APPEARANCE -> AppearanceStepContent(
                                    settings = settings,
                                    isDark = isDark,
                                    onSetThemeMode = onSetThemeMode,
                                    onSetPalette = onSetPalette,
                                    onSetReaderSerif = onSetReaderSerif,
                                    onSetReaderFontStep = onSetReaderFontStep,
                                )

                                SetupStep.STUDY_PACE -> StudyPaceStepContent(
                                    settings = settings,
                                    wantTour = wantTour,
                                    onSetNewPerDay = onSetNewPerDay,
                                    onSetShuffleOptions = onSetShuffleOptions,
                                    onSetWantTour = onSetWantTour,
                                )

                                SetupStep.SUMMARY -> SummaryStepContent(
                                    settings = settings,
                                    selectedContentMode = selectedContentMode,
                                    importSummary = importSummary,
                                    wantTour = wantTour,
                                    onJumpToStep = onSetStep,
                                )
                            }
                        }
                    }
                }

                // Bottom action row
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    if (step.index > 0) {
                        OutlinedButton(
                            onClick = onBack,
                            shape = CircleShape,
                            modifier = Modifier
                                .heightIn(min = 50.dp)
                                .testTag("setup_back_button"),
                        ) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                                contentDescription = "Back",
                                modifier = Modifier.size(18.dp),
                            )
                            Spacer(Modifier.width(6.dp))
                            Text("Back")
                        }
                    }

                    val primaryLabel = when (step) {
                        SetupStep.WELCOME -> "Start setup"
                        SetupStep.SUMMARY -> "Launch QBank"
                        else -> "Continue"
                    }
                    QBankButton(
                        onClick = {
                            if (step == SetupStep.SUMMARY) onComplete() else onNext()
                        },
                        enabled = localImportProgress == null && !isCheckingContent,
                        modifier = Modifier
                            .weight(1f)
                            .testTag(if (step == SetupStep.SUMMARY) "setup_finish_button" else "setup_next_button"),
                    ) {
                        Text(primaryLabel)
                        Spacer(Modifier.width(8.dp))
                        Icon(
                            imageVector = if (step == SetupStep.SUMMARY) Icons.Rounded.Check else Icons.AutoMirrored.Rounded.ArrowForward,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp),
                        )
                    }
                }
            }
        }
    }

    // Secondary interactable pop-up: Quick tip / info dialog
    infoPopup?.let { (title, body) ->
        AlertDialog(
            onDismissRequest = { infoPopup = null },
            containerColor = MaterialTheme.colorScheme.surfaceContainerHigh,
            shape = MaterialTheme.shapes.large,
            icon = {
                Icon(
                    imageVector = Icons.Outlined.Info,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary,
                )
            },
            title = { Text(title, style = MaterialTheme.typography.titleLarge) },
            text = { Text(body, style = MaterialTheme.typography.bodyMedium) },
            confirmButton = {
                TextButton(
                    onClick = { infoPopup = null },
                    modifier = Modifier.testTag("setup_tip_ok_button"),
                ) { Text("Got it") }
            },
        )
    }

    // Secondary interactable pop-up: Built-in ME Bank preview
    if (showBuiltInPreviewPopup) {
        AlertDialog(
            onDismissRequest = { showBuiltInPreviewPopup = false },
            containerColor = MaterialTheme.colorScheme.surfaceContainerHigh,
            shape = MaterialTheme.shapes.large,
            icon = {
                Icon(
                    imageVector = Icons.Outlined.LibraryBooks,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary,
                )
            },
            title = { Text("Built-in ME Board Exam Bank", style = MaterialTheme.typography.titleLarge) },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text(
                        text = "Everything is bundled offline inside the app — zero internet needed:",
                        style = MaterialTheme.typography.bodyMedium,
                    )
                    PreviewBulletRow("PIPE", "Thermodynamics, Heat Transfer, Fluid Machineries, Refrigeration, HVAC, Power & Industrial Plants.")
                    PreviewBulletRow("MESL", "Calculus, Diff. Equations, Mechanics, Eng. Economics, Data Analysis, Physics, Chemistry & ME Laws.")
                    PreviewBulletRow("MDSP", "Machine Elements, Machine Design 1 & 2, Materials Science, Shop Theory & Manufacturing.")
                    Text(
                        text = "Includes 39 subjects (24,500+ cards), structured reading packs, and randomized numeric drills.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
            },
            confirmButton = {
                FilledTonalButton(
                    onClick = {
                        onSelectContentMode(ContentMode.BUILT_IN)
                        showBuiltInPreviewPopup = false
                    },
                    shape = CircleShape,
                    modifier = Modifier.testTag("setup_preview_use_builtin_button"),
                ) {
                    Text("Use Built-in Bank")
                }
            },
            dismissButton = {
                TextButton(onClick = { showBuiltInPreviewPopup = false }) { Text("Close") }
            },
        )
    }

    // Secondary interactable pop-up: Local file import sheet
    if (showLocalImportSheet) {
        LoadFromFilesSheet(
            importProgress = localImportProgress,
            onPickCardFiles = { cardFilesLauncher.launch(arrayOf("application/json", "text/plain", "*/*")) },
            onPickNoteFiles = { noteFilesLauncher.launch(arrayOf("text/markdown", "text/plain", "*/*")) },
            onPickWorkbooks = {
                workbookFilesLauncher.launch(
                    arrayOf("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet", "*/*"),
                )
            },
            onDismiss = { showLocalImportSheet = false },
        )
    }

    // Secondary interactable pop-up: Pull from GitHub repository
    if (showGitHubPullPopup) {
        SetupGitHubPullPopup(
            settings = settings,
            isChecking = isCheckingContent,
            onDismiss = { showGitHubPullPopup = false },
            onPull = { owner, repo, branch, token ->
                onSaveContentSource(owner, repo, branch)
                if (token.isNotBlank()) {
                    onSaveGitHubToken(settings.ghOwner, settings.ghRepo, token)
                }
                onCheckContentUpdates()
                showGitHubPullPopup = false
            },
        )
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun WelcomeStepContent(
    onTapFeatureTip: (String, String) -> Unit,
) {
    val extras = QBankTheme.extras
    Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
        Box(
            modifier = Modifier
                .size(58.dp)
                .clip(RoundedCornerShape(18.dp))
                .background(
                    Brush.linearGradient(
                        listOf(
                            MaterialTheme.colorScheme.primaryContainer,
                            MaterialTheme.colorScheme.secondaryContainer,
                        ),
                    ),
                ),
            contentAlignment = Alignment.Center,
        ) {
            Icon(
                imageVector = Icons.Rounded.AutoAwesome,
                contentDescription = "Fresh start",
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(30.dp),
            )
        }

        Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
            Text(
                text = "Fresh Start Ready",
                style = MaterialTheme.typography.headlineSmall.copy(
                    fontFamily = PlusJakartaSansFamily,
                    fontWeight = FontWeight.Bold,
                ),
                color = MaterialTheme.colorScheme.onSurface,
            )
            Text(
                text = "Your study data and contents have been reset to a clean slate. Let's set up QBank the way you want to review — tap any badge below to preview what you'll configure.",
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
            Column(
                modifier = Modifier.padding(14.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    Icon(
                        imageVector = Icons.Outlined.RestartAlt,
                        contentDescription = null,
                        tint = extras.good,
                        modifier = Modifier.size(18.dp),
                    )
                    Text(
                        text = "Clean slate active · 0 progress · Offline-first",
                        style = MaterialTheme.typography.labelMedium,
                        color = extras.good,
                    )
                }
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    InteractiveTipChip(
                        icon = Icons.Outlined.LibraryBooks,
                        label = "Content Source",
                        testTagName = "setup_tip_content",
                        onClick = {
                            onTapFeatureTip(
                                "Content Source",
                                "Choose whether to load the bundled offline ME Board Exam bank, import your own .json/.md/.xlsx files, pull from GitHub, or start completely empty.",
                            )
                        },
                    )
                    InteractiveTipChip(
                        icon = Icons.Outlined.Palette,
                        label = "Focus & Theme",
                        testTagName = "setup_tip_theme",
                        onClick = {
                            onTapFeatureTip(
                                "Focus Mode & Theme",
                                "Pick PIPE, MESL, or MDSP as your active study focus and customize Light/Dark mode, palette colors, and reader typography live.",
                            )
                        },
                    )
                    InteractiveTipChip(
                        icon = Icons.Outlined.Tune,
                        label = "Study Pace",
                        testTagName = "setup_tip_pace",
                        onClick = {
                            onTapFeatureTip(
                                "Study Pace & Tour",
                                "Set how many new cards to introduce per session, toggle deterministic option shuffling, and optionally take a quick 5-tab interactive tour.",
                            )
                        },
                    )
                }
            }
        }
    }
}

@Composable
private fun ContentStepContent(
    selectedMode: ContentMode,
    isCheckingContent: Boolean,
    localImportProgress: String?,
    importSummary: String?,
    onSelectMode: (ContentMode) -> Unit,
    onPreviewBuiltIn: () -> Unit,
    onOpenLocalImport: () -> Unit,
    onOpenGitHubPull: () -> Unit,
) {
    val extras = QBankTheme.extras
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
            Text(
                text = "Choose Your Content",
                style = MaterialTheme.typography.headlineSmall.copy(
                    fontFamily = PlusJakartaSansFamily,
                    fontWeight = FontWeight.Bold,
                ),
            )
            Text(
                text = "Pick how to populate QBank right now. You can change or add files anytime in Settings.",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }

        if (localImportProgress != null || isCheckingContent) {
            Surface(
                shape = MaterialTheme.shapes.medium,
                color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.7f),
                modifier = Modifier.fillMaxWidth(),
            ) {
                Column(
                    modifier = Modifier.padding(12.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    Text(
                        text = localImportProgress ?: "Downloading content from GitHub…",
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.onPrimaryContainer,
                    )
                    LinearProgressIndicator(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(5.dp)
                            .clip(CircleShape),
                    )
                }
            }
        }

        if (!importSummary.isNullOrBlank()) {
            Surface(
                shape = MaterialTheme.shapes.medium,
                color = extras.good.copy(alpha = 0.14f),
                border = BorderStroke(1.dp, extras.good.copy(alpha = 0.45f)),
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("setup_import_success_banner"),
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    Icon(
                        imageVector = Icons.Rounded.CheckCircle,
                        contentDescription = null,
                        tint = extras.good,
                        modifier = Modifier.size(18.dp),
                    )
                    Text(
                        text = importSummary,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurface,
                    )
                }
            }
        }

        SetupOptionCard(
            icon = Icons.Outlined.LibraryBooks,
            title = "Built-in ME Board Exam Library",
            subtitle = "Load 39 subjects, 24,500+ cards, reading packs & drills offline",
            badge = "Recommended",
            selected = selectedMode == ContentMode.BUILT_IN,
            testTagName = "setup_content_builtin",
            onClick = { onSelectMode(ContentMode.BUILT_IN) },
            actionLabel = "Preview contents",
            onAction = onPreviewBuiltIn,
        )

        SetupOptionCard(
            icon = Icons.Outlined.FolderOpen,
            title = "Import from Local Files",
            subtitle = "Load your own .json card files, .md notes, or .xlsx workbooks",
            selected = selectedMode == ContentMode.IMPORTED,
            testTagName = "setup_content_import",
            onClick = {
                onSelectMode(ContentMode.IMPORTED)
                onOpenLocalImport()
            },
            actionLabel = "Pick files",
            onAction = onOpenLocalImport,
        )

        SetupOptionCard(
            icon = Icons.Outlined.CloudDownload,
            title = "Pull from GitHub Repo",
            subtitle = "Download cards, notes & drills from a GitHub content repository",
            selected = false,
            testTagName = "setup_content_github",
            onClick = onOpenGitHubPull,
            actionLabel = "Configure & pull",
            onAction = onOpenGitHubPull,
        )

        SetupOptionCard(
            icon = Icons.Outlined.LayersClear,
            title = "Start Completely Empty",
            subtitle = "Keep 0 cards, 0 notes, and 0 drills — add content later",
            selected = selectedMode == ContentMode.EMPTY,
            testTagName = "setup_content_empty",
            onClick = { onSelectMode(ContentMode.EMPTY) },
        )
    }
}

@Composable
private fun FocusModeStepContent(
    settings: AppSettings,
    isDark: Boolean,
    onSelectMode: (StudyMode) -> Unit,
    onShowModeTip: () -> Unit,
) {
    val extras = QBankTheme.extras
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text(
                text = "Pick Your Focus Group",
                style = MaterialTheme.typography.headlineSmall.copy(
                    fontFamily = PlusJakartaSansFamily,
                    fontWeight = FontWeight.Bold,
                ),
                modifier = Modifier.weight(1f),
            )
            IconButton(
                onClick = onShowModeTip,
                modifier = Modifier.testTag("setup_focus_info_button"),
            ) {
                Icon(
                    imageVector = Icons.Outlined.Info,
                    contentDescription = "How study modes work",
                    tint = MaterialTheme.colorScheme.primary,
                )
            }
        }
        Text(
            text = "Tap a board group to preview its live accent theme right away:",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )

        StudyMode.entries.forEach { mode ->
            val selected = settings.studyMode == mode
            val modePrimary = colorSchemeFor(settings.paletteFor(mode), isDark).primary
            val modeContainer = colorSchemeFor(settings.paletteFor(mode), isDark).primaryContainer
            Surface(
                onClick = { onSelectMode(mode) },
                shape = MaterialTheme.shapes.medium,
                color = if (selected) modeContainer else MaterialTheme.colorScheme.surfaceContainerLow,
                border = BorderStroke(
                    width = if (selected) 2.dp else 1.dp,
                    color = if (selected) modePrimary else extras.glassBorder,
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("setup_mode_${mode.code.lowercase()}"),
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(min = 68.dp)
                        .padding(horizontal = 14.dp, vertical = 12.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                    Box(
                        modifier = Modifier
                            .size(44.dp)
                            .clip(QBankTheme.shapes.iconBadge)
                            .background(modePrimary.copy(alpha = 0.16f)),
                        contentAlignment = Alignment.Center,
                    ) {
                        Icon(
                            imageVector = studyModeIcon(mode),
                            contentDescription = mode.code,
                            tint = modePrimary,
                            modifier = Modifier.size(22.dp),
                        )
                    }
                    Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                        Text(
                            text = mode.code,
                            style = MaterialTheme.typography.titleMedium.copy(
                                fontFamily = PlusJakartaSansFamily,
                                fontWeight = FontWeight.Bold,
                            ),
                            color = MaterialTheme.colorScheme.onSurface,
                        )
                        Text(
                            text = mode.fullName,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }
                    if (selected) {
                        Icon(
                            imageVector = Icons.Rounded.CheckCircle,
                            contentDescription = "Selected",
                            tint = modePrimary,
                            modifier = Modifier.size(22.dp),
                        )
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun AppearanceStepContent(
    settings: AppSettings,
    isDark: Boolean,
    onSetThemeMode: (ThemeMode) -> Unit,
    onSetPalette: (PaletteOption) -> Unit,
    onSetReaderSerif: (Boolean) -> Unit,
    onSetReaderFontStep: (Int) -> Unit,
) {
    val extras = QBankTheme.extras
    val readerSizeSp = listOf(14f, 15.5f, 17f, 18.5f, 20f).getOrElse(settings.readerFontStep) { 17f }

    Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
        Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
            Text(
                text = "Style & Reading Look",
                style = MaterialTheme.typography.headlineSmall.copy(
                    fontFamily = PlusJakartaSansFamily,
                    fontWeight = FontWeight.Bold,
                ),
            )
            Text(
                text = "Changes apply live as you tap.",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }

        // Theme mode segmented control
        Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
            Text("Theme", style = MaterialTheme.typography.labelLarge)
            SingleChoiceSegmentedButtonRow(modifier = Modifier.fillMaxWidth()) {
                ThemeMode.entries.forEachIndexed { idx, mode ->
                    SegmentedButton(
                        selected = settings.themeMode == mode,
                        onClick = { onSetThemeMode(mode) },
                        shape = SegmentedButtonDefaults.itemShape(index = idx, count = ThemeMode.entries.size),
                        modifier = Modifier.testTag("setup_theme_${mode.key}"),
                    ) {
                        Text(mode.label)
                    }
                }
            }
        }

        // Palette picker for current study mode
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text(
                text = "Accent Palette (${settings.studyMode.code})",
                style = MaterialTheme.typography.labelLarge,
            )
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
            ) {
                PaletteOption.entries.forEach { pal ->
                    val swatch = palettePreviewColor(pal, isDark)
                    val selected = settings.activePalette == pal
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(6.dp),
                        modifier = Modifier
                            .clip(MaterialTheme.shapes.small)
                            .clickable { onSetPalette(pal) }
                            .padding(horizontal = 8.dp, vertical = 6.dp)
                            .testTag("setup_palette_${pal.key}"),
                    ) {
                        Box(
                            modifier = Modifier
                                .size(44.dp)
                                .clip(CircleShape)
                                .background(swatch)
                                .then(
                                    if (selected) Modifier.border(3.dp, MaterialTheme.colorScheme.onSurface, CircleShape)
                                    else Modifier,
                                ),
                            contentAlignment = Alignment.Center,
                        ) {
                            if (selected) {
                                Icon(
                                    imageVector = Icons.Rounded.Check,
                                    contentDescription = "${pal.label} selected",
                                    tint = colorSchemeFor(pal, isDark).onPrimary,
                                )
                            }
                        }
                        Text(
                            text = pal.label,
                            style = MaterialTheme.typography.labelSmall,
                            color = if (selected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }
                }
            }
        }

        // Live reader typography preview
        Surface(
            shape = MaterialTheme.shapes.medium,
            color = MaterialTheme.colorScheme.surfaceContainerLow,
            border = BorderStroke(1.dp, extras.glassBorder),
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
                    Text("Reader Font", style = MaterialTheme.typography.labelLarge)
                    Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        OutlinedButton(
                            onClick = { onSetReaderFontStep((settings.readerFontStep - 1).coerceAtLeast(0)) },
                            shape = CircleShape,
                            contentPadding = PaddingValues(0.dp),
                            modifier = Modifier
                                .size(38.dp)
                                .testTag("setup_font_smaller"),
                        ) { Text("A−") }
                        OutlinedButton(
                            onClick = { onSetReaderFontStep((settings.readerFontStep + 1).coerceAtMost(4)) },
                            shape = CircleShape,
                            contentPadding = PaddingValues(0.dp),
                            modifier = Modifier
                                .size(38.dp)
                                .testTag("setup_font_larger"),
                        ) { Text("A+") }
                    }
                }
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    FilledTonalButton(
                        onClick = { onSetReaderSerif(false) },
                        shape = CircleShape,
                        modifier = Modifier
                            .weight(1f)
                            .testTag("setup_font_sans"),
                    ) {
                        Text(if (!settings.readerSerif) "✓ Clean Sans" else "Clean Sans")
                    }
                    FilledTonalButton(
                        onClick = { onSetReaderSerif(true) },
                        shape = CircleShape,
                        modifier = Modifier
                            .weight(1f)
                            .testTag("setup_font_serif"),
                    ) {
                        Text(if (settings.readerSerif) "✓ Book Serif" else "Book Serif")
                    }
                }
                Text(
                    text = "For an ideal Rankine cycle, thermal efficiency rises as boiler pressure increases and condenser pressure drops.",
                    style = MaterialTheme.typography.bodyMedium.copy(
                        fontFamily = if (settings.readerSerif) FontFamily.Serif else DMSansFamily,
                        fontSize = readerSizeSp.sp,
                        lineHeight = (readerSizeSp * 1.45f).sp,
                    ),
                    color = MaterialTheme.colorScheme.onSurface,
                )
            }
        }
    }
}

@Composable
private fun StudyPaceStepContent(
    settings: AppSettings,
    wantTour: Boolean,
    onSetNewPerDay: (Int) -> Unit,
    onSetShuffleOptions: (Boolean) -> Unit,
    onSetWantTour: (Boolean) -> Unit,
) {
    val extras = QBankTheme.extras
    Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
        Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
            Text(
                text = "Study Pace & Rules",
                style = MaterialTheme.typography.headlineSmall.copy(
                    fontFamily = PlusJakartaSansFamily,
                    fontWeight = FontWeight.Bold,
                ),
            )
            Text(
                text = "Tune your daily card introduction limit and quiz behavior.",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }

        Surface(
            shape = MaterialTheme.shapes.medium,
            color = MaterialTheme.colorScheme.surfaceContainerLow,
            border = BorderStroke(1.dp, extras.glassBorder),
            modifier = Modifier.fillMaxWidth(),
        ) {
            Column(
                modifier = Modifier.padding(14.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text("New cards per session", style = MaterialTheme.typography.titleSmall)
                        Text(
                            text = "Introduced when due reviews are caught up",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                    ) {
                        OutlinedButton(
                            onClick = { onSetNewPerDay((settings.newPerDay - 5).coerceAtLeast(5)) },
                            shape = CircleShape,
                            contentPadding = PaddingValues(0.dp),
                            modifier = Modifier
                                .size(40.dp)
                                .testTag("setup_pace_minus"),
                        ) { Text("−") }
                        Text(
                            text = "${settings.newPerDay}",
                            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                        )
                        OutlinedButton(
                            onClick = { onSetNewPerDay((settings.newPerDay + 5).coerceAtMost(100)) },
                            shape = CircleShape,
                            contentPadding = PaddingValues(0.dp),
                            modifier = Modifier
                                .size(40.dp)
                                .testTag("setup_pace_plus"),
                        ) { Text("+") }
                    }
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    listOf(10, 20, 30, 50).forEach { preset ->
                        val selected = settings.newPerDay == preset
                        Surface(
                            onClick = { onSetNewPerDay(preset) },
                            shape = CircleShape,
                            color = if (selected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surfaceContainerHigh,
                            contentColor = if (selected) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurface,
                            modifier = Modifier
                                .weight(1f)
                                .heightIn(min = 40.dp)
                                .testTag("setup_pace_preset_$preset"),
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Text(
                                    text = "$preset",
                                    style = MaterialTheme.typography.labelLarge,
                                )
                            }
                        }
                    }
                }
            }
        }

        Surface(
            shape = MaterialTheme.shapes.medium,
            color = MaterialTheme.colorScheme.surfaceContainerLow,
            border = BorderStroke(1.dp, extras.glassBorder),
            modifier = Modifier.fillMaxWidth(),
        ) {
            Column(
                modifier = Modifier.padding(14.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text("Shuffle answer options", style = MaterialTheme.typography.titleSmall)
                        Text(
                            text = "Removes source letter-A bias automatically",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }
                    Switch(
                        checked = settings.shuffleOptions,
                        onCheckedChange = onSetShuffleOptions,
                        modifier = Modifier.testTag("setup_shuffle_switch"),
                    )
                }
                HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text("Quick 5-tab pop-up tour", style = MaterialTheme.typography.titleSmall)
                        Text(
                            text = "Walks through Today, Library, Review, Drill & Cards",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }
                    Switch(
                        checked = wantTour,
                        onCheckedChange = onSetWantTour,
                        modifier = Modifier.testTag("setup_tour_switch"),
                    )
                }
            }
        }
    }
}

@Composable
private fun SummaryStepContent(
    settings: AppSettings,
    selectedContentMode: ContentMode,
    importSummary: String?,
    wantTour: Boolean,
    onJumpToStep: (SetupStep) -> Unit,
) {
    val extras = QBankTheme.extras
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
            Text(
                text = "All Set to Study",
                style = MaterialTheme.typography.headlineSmall.copy(
                    fontFamily = PlusJakartaSansFamily,
                    fontWeight = FontWeight.Bold,
                ),
            )
            Text(
                text = "Tap any row below to tweak before launching your fresh workspace.",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }

        Surface(
            shape = MaterialTheme.shapes.medium,
            color = MaterialTheme.colorScheme.surfaceContainerLow,
            border = BorderStroke(1.dp, extras.glassBorder),
            modifier = Modifier.fillMaxWidth(),
        ) {
            Column(modifier = Modifier.fillMaxWidth()) {
                SummaryEditRow(
                    label = "Content",
                    value = if (selectedContentMode == ContentMode.IMPORTED && !importSummary.isNullOrBlank()) {
                        importSummary
                    } else {
                        SetupWizardEngine.contentModeSummary(selectedContentMode)
                    },
                    testTagName = "setup_summary_content",
                    onClick = { onJumpToStep(SetupStep.CONTENT) },
                )
                HorizontalDivider(modifier = Modifier.padding(horizontal = 14.dp), color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f))
                SummaryEditRow(
                    label = "Focus Group",
                    value = "${settings.studyMode.code} · ${settings.studyMode.fullName}",
                    testTagName = "setup_summary_mode",
                    onClick = { onJumpToStep(SetupStep.FOCUS_MODE) },
                )
                HorizontalDivider(modifier = Modifier.padding(horizontal = 14.dp), color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f))
                SummaryEditRow(
                    label = "Appearance",
                    value = "${settings.themeMode.label} · ${settings.activePalette.label} · ${if (settings.readerSerif) "Serif" else "Sans"}",
                    testTagName = "setup_summary_look",
                    onClick = { onJumpToStep(SetupStep.APPEARANCE) },
                )
                HorizontalDivider(modifier = Modifier.padding(horizontal = 14.dp), color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f))
                SummaryEditRow(
                    label = "Study Pace",
                    value = "${settings.newPerDay} new/session · Shuffle ${if (settings.shuffleOptions) "On" else "Off"} · Tour ${if (wantTour) "On" else "Off"}",
                    testTagName = "setup_summary_pace",
                    onClick = { onJumpToStep(SetupStep.STUDY_PACE) },
                )
            }
        }
    }
}

@Composable
private fun SummaryEditRow(
    label: String,
    value: String,
    testTagName: String,
    onClick: () -> Unit,
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .heightIn(min = 56.dp)
            .padding(horizontal = 14.dp, vertical = 10.dp)
            .testTag(testTagName),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(10.dp),
    ) {
        Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
            Text(
                text = label.uppercase(),
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.primary,
            )
            Text(
                text = value,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurface,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
            )
        }
        Icon(
            imageVector = Icons.Rounded.Edit,
            contentDescription = "Edit $label",
            tint = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.size(18.dp),
        )
    }
}

@Composable
private fun SetupOptionCard(
    icon: ImageVector,
    title: String,
    subtitle: String,
    selected: Boolean,
    testTagName: String,
    onClick: () -> Unit,
    badge: String? = null,
    actionLabel: String? = null,
    onAction: (() -> Unit)? = null,
) {
    val extras = QBankTheme.extras
    val reducedMotion = QBankTheme.reducedMotion
    val interactionSource = remember { MutableInteractionSource() }
    val pressed by interactionSource.collectIsPressedAsState()
    val scale by animateFloatAsState(
        targetValue = if (pressed && !reducedMotion) 0.98f else 1f,
        animationSpec = if (reducedMotion) tween(0) else spring(dampingRatio = 0.75f),
        label = "setup_opt_scale",
    )

    Surface(
        onClick = onClick,
        interactionSource = interactionSource,
        shape = MaterialTheme.shapes.medium,
        color = if (selected) MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.72f) else MaterialTheme.colorScheme.surfaceContainerLow,
        border = BorderStroke(
            width = if (selected) 2.dp else 1.dp,
            color = if (selected) MaterialTheme.colorScheme.primary else extras.glassBorder,
        ),
        modifier = Modifier
            .fillMaxWidth()
            .scale(scale)
            .testTag(testTagName),
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                Box(
                    modifier = Modifier
                        .size(40.dp)
                        .clip(QBankTheme.shapes.iconBadge)
                        .background(
                            if (selected) MaterialTheme.colorScheme.primary
                            else MaterialTheme.colorScheme.surfaceContainerHighest,
                        ),
                    contentAlignment = Alignment.Center,
                ) {
                    Icon(
                        imageVector = icon,
                        contentDescription = title,
                        tint = if (selected) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(20.dp),
                    )
                }
                Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                    ) {
                        Text(
                            text = title,
                            style = MaterialTheme.typography.titleSmall,
                            color = MaterialTheme.colorScheme.onSurface,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                            modifier = Modifier.weight(1f, fill = false),
                        )
                        if (badge != null) {
                            StatusPill(
                                text = badge,
                                containerColor = MaterialTheme.colorScheme.primary,
                                contentColor = MaterialTheme.colorScheme.onPrimary,
                            )
                        }
                    }
                    Text(
                        text = subtitle,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
                if (selected) {
                    Icon(
                        imageVector = Icons.Rounded.CheckCircle,
                        contentDescription = "Selected",
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(20.dp),
                    )
                }
            }
            if (actionLabel != null && onAction != null) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.End,
                ) {
                    TextButton(
                        onClick = onAction,
                        contentPadding = PaddingValues(horizontal = 10.dp, vertical = 4.dp),
                        modifier = Modifier.heightIn(min = 36.dp),
                    ) {
                        Text(actionLabel, style = MaterialTheme.typography.labelMedium)
                    }
                }
            }
        }
    }
}

@Composable
private fun InteractiveTipChip(
    icon: ImageVector,
    label: String,
    testTagName: String,
    onClick: () -> Unit,
) {
    Surface(
        onClick = onClick,
        shape = CircleShape,
        color = MaterialTheme.colorScheme.surfaceContainerHigh,
        border = BorderStroke(1.dp, QBankTheme.extras.glassBorder),
        modifier = Modifier
            .heightIn(min = 40.dp)
            .testTag(testTagName),
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(6.dp),
        ) {
            Icon(
                imageVector = icon,
                contentDescription = label,
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(16.dp),
            )
            Text(
                text = label,
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurface,
            )
        }
    }
}

@Composable
private fun PreviewBulletRow(group: String, desc: String) {
    Row(
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalAlignment = Alignment.Top,
    ) {
        StatusPill(
            text = group,
            containerColor = MaterialTheme.colorScheme.primaryContainer,
            contentColor = MaterialTheme.colorScheme.onPrimaryContainer,
        )
        Text(
            text = desc,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurface,
            modifier = Modifier.weight(1f),
        )
    }
}

@Composable
private fun SetupGitHubPullPopup(
    settings: AppSettings,
    isChecking: Boolean,
    onDismiss: () -> Unit,
    onPull: (owner: String, repo: String, branch: String, token: String) -> Unit,
) {
    var owner by remember(settings.contentOwner) { mutableStateOf(settings.contentOwner) }
    var repo by remember(settings.contentRepo) { mutableStateOf(settings.contentRepo) }
    var branch by remember(settings.contentBranch) { mutableStateOf(settings.contentBranch) }
    var token by remember(settings.ghToken) { mutableStateOf(settings.ghToken) }

    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = MaterialTheme.colorScheme.surfaceContainerHigh,
        shape = MaterialTheme.shapes.large,
        title = { Text("Pull Content from GitHub", style = MaterialTheme.typography.titleLarge) },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Text(
                    text = "Downloads cards, notes, drills, and topic outline directly into offline storage.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
                OutlinedTextField(
                    value = owner,
                    onValueChange = { owner = it },
                    label = { Text("Owner") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth(),
                )
                OutlinedTextField(
                    value = repo,
                    onValueChange = { repo = it },
                    label = { Text("Repository") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth(),
                )
                OutlinedTextField(
                    value = branch,
                    onValueChange = { branch = it },
                    label = { Text("Branch") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth(),
                )
                OutlinedTextField(
                    value = token,
                    onValueChange = { token = it },
                    label = { Text("GitHub PAT (optional for private repos)") },
                    singleLine = true,
                    visualTransformation = PasswordVisualTransformation(),
                    modifier = Modifier.fillMaxWidth(),
                )
            }
        },
        confirmButton = {
            FilledTonalButton(
                onClick = { onPull(owner, repo, branch, token) },
                enabled = !isChecking,
                shape = CircleShape,
                modifier = Modifier.testTag("setup_github_pull_confirm"),
            ) {
                if (isChecking) {
                    CircularProgressIndicator(modifier = Modifier.size(16.dp), strokeWidth = 2.dp)
                    Spacer(Modifier.width(6.dp))
                }
                Text("Download now")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text("Cancel") }
        },
    )
}
