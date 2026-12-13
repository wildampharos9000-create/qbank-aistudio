package com.example.ui.screens

import android.content.Intent
import android.net.Uri
import androidx.activity.compose.BackHandler
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.outlined.CloudDownload
import androidx.compose.material.icons.outlined.CloudUpload
import androidx.compose.material.icons.outlined.DeleteForever
import androidx.compose.material.icons.outlined.Description
import androidx.compose.material.icons.outlined.Download
import androidx.compose.material.icons.outlined.FolderOpen
import androidx.compose.material.icons.outlined.Restore
import androidx.compose.material.icons.outlined.RestartAlt
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material.icons.outlined.Shuffle
import androidx.compose.material.icons.outlined.SystemUpdateAlt
import androidx.compose.material.icons.outlined.TipsAndUpdates
import androidx.compose.material.icons.outlined.UploadFile
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.Close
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
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.domain.AppSettings
import com.example.domain.ContentMode
import com.example.domain.PaletteOption
import com.example.domain.PrimerNoteMeta
import com.example.domain.QBankRepoSyncEngine
import com.example.domain.SetupWizardEngine
import com.example.domain.StudyMode
import com.example.domain.ThemeMode
import com.example.ui.components.EmptyStateBlock
import com.example.ui.components.FreshStartResetDialog
import com.example.ui.components.LoadFromFilesSheet
import com.example.ui.components.QBankButton
import com.example.ui.components.SectionHeader
import com.example.ui.theme.QBankDefaults
import com.example.ui.theme.QBankTheme
import com.example.ui.theme.colorSchemeFor
import com.example.ui.theme.palettePreviewColor
import com.example.viewmodel.GlobalSearchResult
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GlobalSearchScreen(
    studyMode: StudyMode,
    query: String,
    result: GlobalSearchResult,
    onQueryChange: (String) -> Unit,
    onBack: () -> Unit,
    onOpenQuestion: (String, List<String>) -> Unit,
    onOpenNote: (PrimerNoteMeta) -> Unit,
) {
    BackHandler(onBack = onBack)

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Search ${studyMode.code}", style = MaterialTheme.typography.titleMedium) },
                navigationIcon = {
                    IconButton(onClick = onBack, modifier = Modifier.testTag("search_back_button")) {
                        Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Back")
                    }
                },
                colors = QBankDefaults.topAppBarColors(),
            )
        },
        containerColor = MaterialTheme.colorScheme.surface,
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
        ) {
            OutlinedTextField(
                value = query,
                onValueChange = onQueryChange,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 8.dp)
                    .testTag("global_search_input"),
                placeholder = { Text("Search ${studyMode.code}…") },
                leadingIcon = { Icon(Icons.Outlined.Search, contentDescription = null) },
                trailingIcon = {
                    if (query.isNotEmpty()) {
                        IconButton(onClick = { onQueryChange("") }) {
                            Icon(Icons.Rounded.Close, contentDescription = "Clear")
                        }
                    }
                },
                singleLine = true,
                shape = QBankTheme.shapes.pill,
                colors = QBankDefaults.searchFieldColors(),
            )

            if (query.trim().length < 2) {
                Box(modifier = Modifier.padding(16.dp)) {
                    EmptyStateBlock(
                        icon = Icons.Outlined.Search,
                        title = "Offline search",
                        subtitle = "Type 2+ characters (e.g. Brayton, Rankine, annuity).",
                    )
                }
            } else if (result.notes.isEmpty() && result.questions.isEmpty()) {
                Box(modifier = Modifier.padding(16.dp)) {
                    EmptyStateBlock(
                        icon = Icons.Outlined.Search,
                        title = "No matches for \"$query\"",
                        subtitle = "Try a shorter term.",
                    )
                }
            } else {
                val qIds = remember(result.questions) { result.questions.map { it.id } }
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(horizontal = 16.dp, vertical = 10.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    if (result.notes.isNotEmpty()) {
                        item(key = "notes_hdr") { SectionHeader(title = "Course Notes (${result.notes.size})") }
                        items(result.notes, key = { "n_${it.path}" }) { note ->
                            Surface(
                                onClick = { onOpenNote(note) },
                                shape = MaterialTheme.shapes.medium,
                                color = MaterialTheme.colorScheme.surfaceContainerLow,
                                modifier = Modifier.fillMaxWidth(),
                            ) {
                                Row(
                                    modifier = Modifier.padding(14.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                                ) {
                                    Icon(Icons.Outlined.Description, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(note.title, style = MaterialTheme.typography.titleSmall, maxLines = 1, overflow = TextOverflow.Ellipsis)
                                        Text("${note.boardGroup} · ${note.subject}", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                    }
                                }
                            }
                        }
                    }

                    if (result.questions.isNotEmpty()) {
                        item(key = "q_hdr") {
                            SectionHeader(
                                title = if (result.totalQuestionMatches > result.questions.size) {
                                    "Questions (${result.questions.size}/${result.totalQuestionMatches})"
                                } else {
                                    "Questions (${result.questions.size})"
                                },
                            )
                        }
                        items(result.questions, key = { "q_${it.id}" }) { card ->
                            Surface(
                                onClick = { onOpenQuestion(card.id, qIds) },
                                shape = MaterialTheme.shapes.medium,
                                color = MaterialTheme.colorScheme.surfaceContainerLow,
                                modifier = Modifier.fillMaxWidth(),
                            ) {
                                Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                    Text(
                                        text = "${card.group} · ${card.subjectArea}",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MaterialTheme.colorScheme.primary,
                                    )
                                    Text(
                                        text = card.q,
                                        style = MaterialTheme.typography.bodyMedium,
                                        maxLines = 3,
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
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsScreen(
    settings: AppSettings,
    isSyncing: Boolean,
    isImportingSync: Boolean = false,
    isCheckingContent: Boolean = false,
    contentCheckProgress: String? = null,
    hasDownloadedContent: Boolean = false,
    localImportProgress: String? = null,
    onBack: () -> Unit,
    onSetThemeMode: (ThemeMode) -> Unit,
    onSetPalette: (PaletteOption) -> Unit,
    onSetShuffleOptions: (Boolean) -> Unit,
    onReshuffle: () -> Unit,
    onSetNewPerDay: (Int) -> Unit,
    onSaveGitHub: (String, String, String) -> Unit,
    onSetGitHubUploadEnabled: (Boolean) -> Unit = {},
    onClearGitHubToken: () -> Unit,
    onUploadToGitHub: () -> Unit,
    onSaveAndUploadToGitHub: (String, String, String) -> Unit = { o, r, t ->
        onSaveGitHub(o, r, t)
        onUploadToGitHub()
    },
    onSaveContentSource: (String, String, String) -> Unit = { _, _, _ -> },
    onSaveContentConnection: (String, String, String, String) -> Unit = { o, r, b, _ ->
        onSaveContentSource(o, r, b)
    },
    onCheckContentUpdates: () -> Unit = {},
    onSaveAndCheckContentUpdates: (String, String, String, String) -> Unit = { o, r, b, t ->
        onSaveContentConnection(o, r, b, t)
        onCheckContentUpdates()
    },
    onClearImportedContent: () -> Unit = {},
    onRestartForContentUpdate: () -> Unit = {},
    onImportCardFiles: (List<Uri>) -> Unit = {},
    onImportNoteFiles: (List<Uri>) -> Unit = {},
    onImportWorkbookFiles: (List<Uri>) -> Unit = {},
    cardEditsCount: Int = 0,
    tagChangesCount: Int = 0,
    suspendedCardsCount: Int = 0,
    studiedCardsCount: Int = 0,
    onBuildProgressJson: suspend () -> String,
    onBuildEditsJson: suspend () -> String,
    onBuildMasterbankEditsJson: suspend () -> String = onBuildEditsJson,
    onBuildStudyStateJson: suspend () -> String = onBuildProgressJson,
    onImportPhoneSyncFromGitHub: () -> Unit = {},
    onImportPhoneSyncFiles: (List<Uri>) -> Unit = {},
    onResetProgress: () -> Unit,
    onOpenSetupWizard: () -> Unit = {},
    onStartGuidedTour: () -> Unit = {},
    onTriggerFreshStart: (SetupWizardEngine.FreshStartOptions) -> Unit = {},
) {
    BackHandler(onBack = onBack)
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val extras = QBankTheme.extras
    val isDark = when (settings.themeMode) {
        ThemeMode.AUTO -> isSystemInDarkTheme()
        ThemeMode.DARK -> true
        ThemeMode.LIGHT -> false
    }

    var ghOwner by remember(settings.ghOwner) { mutableStateOf(settings.ghOwner) }
    var ghRepo by remember(settings.ghRepo) { mutableStateOf(settings.ghRepo) }
    var ghToken by remember(settings.ghToken) { mutableStateOf(settings.ghToken) }
    var contentOwner by remember(settings.contentOwner) { mutableStateOf(settings.contentOwner) }
    var contentRepo by remember(settings.contentRepo) { mutableStateOf(settings.contentRepo) }
    var contentBranch by remember(settings.contentBranch) { mutableStateOf(settings.contentBranch) }
    var showResetDialog by remember { mutableStateOf(false) }
    var showFreshStartDialog by remember { mutableStateOf(false) }
    var showClearContentDialog by remember { mutableStateOf(false) }
    var showLoadFilesSheet by remember { mutableStateOf(false) }

    val cardFilesLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.OpenMultipleDocuments(),
    ) { uris ->
        if (uris.isNotEmpty()) {
            showLoadFilesSheet = false
            onImportCardFiles(uris)
        }
    }
    val noteFilesLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.OpenMultipleDocuments(),
    ) { uris ->
        if (uris.isNotEmpty()) {
            showLoadFilesSheet = false
            onImportNoteFiles(uris)
        }
    }
    val workbookFilesLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.OpenMultipleDocuments(),
    ) { uris ->
        if (uris.isNotEmpty()) {
            showLoadFilesSheet = false
            onImportWorkbookFiles(uris)
        }
    }
    val syncFilesLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.OpenMultipleDocuments(),
    ) { uris ->
        if (uris.isNotEmpty()) {
            onImportPhoneSyncFiles(uris)
        }
    }

    fun shareJson(subject: String, json: String) {
        val intent = Intent(Intent.ACTION_SEND).apply {
            type = "application/json"
            putExtra(Intent.EXTRA_SUBJECT, subject)
            putExtra(Intent.EXTRA_TEXT, json)
        }
        context.startActivity(Intent.createChooser(intent, "Export $subject"))
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Settings", style = MaterialTheme.typography.titleLarge) },
                navigationIcon = {
                    IconButton(onClick = onBack, modifier = Modifier.testTag("settings_back_button")) {
                        Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Back")
                    }
                },
                colors = QBankDefaults.topAppBarColors(),
            )
        },
        containerColor = MaterialTheme.colorScheme.surface,
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(innerPadding)
                .padding(horizontal = 16.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp),
        ) {
            // Appearance
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                SectionHeader(title = "Appearance")
                Surface(
                    shape = MaterialTheme.shapes.large,
                    color = MaterialTheme.colorScheme.surfaceContainerLow,
                    border = BorderStroke(1.dp, extras.glassBorder),
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(16.dp),
                    ) {
                        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            Text("Theme", style = MaterialTheme.typography.titleSmall)
                            SingleChoiceSegmentedButtonRow(modifier = Modifier.fillMaxWidth()) {
                                ThemeMode.entries.forEachIndexed { idx, mode ->
                                    SegmentedButton(
                                        selected = settings.themeMode == mode,
                                        onClick = { onSetThemeMode(mode) },
                                        shape = SegmentedButtonDefaults.itemShape(index = idx, count = ThemeMode.entries.size),
                                        modifier = Modifier.testTag("theme_mode_${mode.key}"),
                                    ) {
                                        Text(mode.label)
                                    }
                                }
                            }
                        }

                        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                            Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                                Text("Color Palette (${settings.studyMode.code})", style = MaterialTheme.typography.titleSmall)
                                Text(
                                    text = "Saved per study mode",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                )
                            }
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
                                            .padding(horizontal = 10.dp, vertical = 6.dp)
                                            .testTag("palette_${pal.key}"),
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
                    }
                }
            }

            // Study Options
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                SectionHeader(title = "Study")
                Surface(
                    shape = MaterialTheme.shapes.large,
                    color = MaterialTheme.colorScheme.surfaceContainerLow,
                    border = BorderStroke(1.dp, extras.glassBorder),
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(14.dp),
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text("Shuffle answer options", style = MaterialTheme.typography.titleSmall)
                                Text(
                                    text = "Removes source letter-A bias",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                )
                            }
                            Switch(
                                checked = settings.shuffleOptions,
                                onCheckedChange = onSetShuffleOptions,
                                modifier = Modifier.testTag("settings_shuffle_switch"),
                            )
                        }
                        if (settings.shuffleOptions) {
                            OutlinedButton(
                                onClick = onReshuffle,
                                shape = CircleShape,
                                modifier = Modifier.testTag("settings_reshuffle_button"),
                            ) {
                                Icon(Icons.Outlined.Shuffle, contentDescription = null, modifier = Modifier.size(18.dp))
                                Spacer(Modifier.width(8.dp))
                                Text("Reshuffle · Seed #${settings.shuffleSeed}")
                            }
                        }
                        HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f))
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            Column {
                                Text("New cards per session", style = MaterialTheme.typography.titleSmall)
                                Text(
                                    text = "When no due cards remain",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                )
                            }
                            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                OutlinedButton(
                                    onClick = { onSetNewPerDay((settings.newPerDay - 5).coerceAtLeast(5)) },
                                    shape = CircleShape,
                                    contentPadding = PaddingValues(0.dp),
                                    modifier = Modifier.size(40.dp),
                                ) { Text("−") }
                                Text("${settings.newPerDay}", style = MaterialTheme.typography.titleMedium)
                                OutlinedButton(
                                    onClick = { onSetNewPerDay((settings.newPerDay + 5).coerceAtMost(100)) },
                                    shape = CircleShape,
                                    contentPadding = PaddingValues(0.dp),
                                    modifier = Modifier.size(40.dp),
                                ) { Text("+") }
                            }
                        }
                    }
                }
            }

            // Unified Read-Only GitHub Content & Diagrams Pull (works directly with `qbank` or `qbank-aistudio`)
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                SectionHeader(title = "GitHub Content (Read-Only)")
                Surface(
                    shape = MaterialTheme.shapes.large,
                    color = MaterialTheme.colorScheme.surfaceContainerLow,
                    border = BorderStroke(1.dp, extras.glassBorder),
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp),
                    ) {
                        Text(
                            text = "Pull cards, packs, drills, and diagrams from GitHub. Read-only — never pushes.",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            OutlinedTextField(
                                value = contentOwner,
                                onValueChange = { contentOwner = it },
                                label = { Text("Owner") },
                                placeholder = { Text("wildampharos9000-create") },
                                singleLine = true,
                                modifier = Modifier.weight(1f),
                            )
                            OutlinedTextField(
                                value = contentRepo,
                                onValueChange = { contentRepo = it },
                                label = { Text("Repo") },
                                placeholder = { Text("qbank") },
                                singleLine = true,
                                modifier = Modifier.weight(1f),
                            )
                        }
                        OutlinedTextField(
                            value = contentBranch,
                            onValueChange = { contentBranch = it },
                            label = { Text("Branch") },
                            placeholder = { Text("main") },
                            singleLine = true,
                            modifier = Modifier.fillMaxWidth(),
                        )
                        OutlinedTextField(
                            value = ghToken,
                            onValueChange = { ghToken = it },
                            label = { Text("Token (optional, private repos)") },
                            placeholder = { Text("github_pat_…") },
                            singleLine = true,
                            visualTransformation = PasswordVisualTransformation(),
                            modifier = Modifier.fillMaxWidth().testTag("settings_gh_token_input"),
                        )
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            FilledTonalButton(
                                onClick = {
                                    onSaveContentConnection(contentOwner, contentRepo, contentBranch, ghToken)
                                },
                                shape = CircleShape,
                                modifier = Modifier.weight(1f).heightIn(min = 48.dp),
                            ) {
                                Text("Save")
                            }
                            if (settings.ghToken.isNotBlank() || ghToken.isNotBlank()) {
                                OutlinedButton(
                                    onClick = {
                                        ghToken = ""
                                        onClearGitHubToken()
                                    },
                                    shape = CircleShape,
                                    modifier = Modifier.heightIn(min = 48.dp),
                                ) {
                                    Text("Clear token")
                                }
                            }
                        }
                        val hasSource = contentOwner.trim().isNotEmpty() && contentRepo.trim().isNotEmpty()
                        QBankButton(
                            onClick = {
                                onSaveAndCheckContentUpdates(contentOwner, contentRepo, contentBranch, ghToken)
                            },
                            enabled = !isCheckingContent && hasSource,
                            modifier = Modifier.fillMaxWidth().testTag("settings_check_content_button"),
                        ) {
                            if (isCheckingContent) {
                                CircularProgressIndicator(
                                    modifier = Modifier.size(18.dp),
                                    strokeWidth = 2.dp,
                                    color = MaterialTheme.colorScheme.onPrimary,
                                )
                                Spacer(Modifier.width(8.dp))
                                Text(contentCheckProgress ?: "Checking…")
                            } else {
                                Icon(Icons.Outlined.CloudDownload, contentDescription = null, modifier = Modifier.size(18.dp))
                                Spacer(Modifier.width(8.dp))
                                Text("Pull latest content")
                            }
                        }
                        if (isCheckingContent && !contentCheckProgress.isNullOrBlank()) {
                            Column(
                                verticalArrangement = Arrangement.spacedBy(6.dp),
                                modifier = Modifier.fillMaxWidth(),
                            ) {
                                Text(
                                    text = contentCheckProgress,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.primary,
                                )
                                LinearProgressIndicator(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(5.dp)
                                        .clip(CircleShape),
                                    color = MaterialTheme.colorScheme.primary,
                                    trackColor = MaterialTheme.colorScheme.surfaceContainerHighest,
                                )
                            }
                        }
                        if (settings.lastContentCheckAt > 0L) {
                            val fmt = SimpleDateFormat("MMM d, HH:mm", Locale.getDefault()).format(Date(settings.lastContentCheckAt))
                            val msg = settings.lastContentUpdateMsg.ifBlank { "Checked" }
                            Text(
                                text = "Last checked $fmt · $msg",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                            )
                        }
                        val canClearContent = hasDownloadedContent || settings.contentMode == ContentMode.IMPORTED
                        OutlinedButton(
                            onClick = { showClearContentDialog = true },
                            enabled = !isCheckingContent && localImportProgress == null && canClearContent,
                            shape = CircleShape,
                            modifier = Modifier
                                .fillMaxWidth()
                                .heightIn(min = 48.dp)
                                .testTag("settings_reset_content_button"),
                        ) {
                            Icon(Icons.Outlined.Restore, contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(Modifier.width(8.dp))
                            Text(
                                if (canClearContent) "Clear imported content"
                                else "No imported content",
                            )
                        }

                        HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f))

                        // Phase 10d: Load a bank or notes from local files on the phone
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(MaterialTheme.shapes.medium)
                                .clickable(enabled = !isCheckingContent && localImportProgress == null) {
                                    showLoadFilesSheet = true
                                }
                                .heightIn(min = 56.dp)
                                .padding(vertical = 6.dp, horizontal = 4.dp)
                                .testTag("settings_load_from_files_row"),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp),
                        ) {
                            Icon(
                                imageVector = Icons.Outlined.FolderOpen,
                                contentDescription = "Load from files",
                                tint = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(22.dp),
                            )
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "Load from files",
                                    style = MaterialTheme.typography.titleSmall,
                                    color = MaterialTheme.colorScheme.onSurface,
                                )
                                Text(
                                    text = ".json, .md, or .xlsx offline",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                )
                            }
                            Icon(
                                imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.size(18.dp),
                            )
                        }

                        if (localImportProgress != null) {
                            Column(
                                verticalArrangement = Arrangement.spacedBy(6.dp),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("settings_local_import_progress"),
                            ) {
                                Text(
                                    text = localImportProgress,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.primary,
                                )
                                LinearProgressIndicator(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(5.dp)
                                        .clip(CircleShape),
                                    color = MaterialTheme.colorScheme.primary,
                                    trackColor = MaterialTheme.colorScheme.surfaceContainerHighest,
                                )
                            }
                        }

                        if (settings.contentUpdateReady) {
                            val readyText = if (settings.lastContentUpdateMsg.startsWith("Loaded ")) {
                                settings.lastContentUpdateMsg
                            } else {
                                "Content update ready"
                            }
                            Surface(
                                shape = MaterialTheme.shapes.medium,
                                color = MaterialTheme.colorScheme.primaryContainer,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("settings_content_update_banner"),
                            ) {
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(horizontal = 12.dp, vertical = 10.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                                ) {
                                    Icon(
                                        imageVector = Icons.Outlined.SystemUpdateAlt,
                                        contentDescription = "Update ready",
                                        tint = MaterialTheme.colorScheme.primary,
                                        modifier = Modifier.size(20.dp),
                                    )
                                    Text(
                                        text = readyText,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onPrimaryContainer,
                                        modifier = Modifier.weight(1f),
                                    )
                                    FilledTonalButton(
                                        onClick = onRestartForContentUpdate,
                                        shape = CircleShape,
                                        modifier = Modifier.testTag("settings_update_restart_button"),
                                    ) {
                                        Text("Restart")
                                    }
                                }
                            }
                        }
                    }
                }
            }

            // Upload Edits & Progress (Safety-Locked OFF during development so live `qbank` stays untouched)
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                SectionHeader(title = "Upload Edits (Safety Lock)")
                Surface(
                    shape = MaterialTheme.shapes.large,
                    color = MaterialTheme.colorScheme.surfaceContainerLow,
                    border = BorderStroke(1.dp, extras.glassBorder),
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp),
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text("Allow uploads", style = MaterialTheme.typography.titleSmall)
                                Text(
                                    text = "Off by default to protect the live qbank repo.",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                )
                            }
                            Switch(
                                checked = settings.ghUploadEnabled,
                                onCheckedChange = onSetGitHubUploadEnabled,
                                modifier = Modifier.testTag("settings_gh_upload_switch"),
                            )
                        }

                        if (settings.ghUploadEnabled) {
                            val isProtected = QBankRepoSyncEngine.isProtectedMainRepo(ghRepo)
                            Text(
                                text = "Clone/test repo for edits & progress JSON (uses token above).",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                            )
                            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                OutlinedTextField(
                                    value = ghOwner,
                                    onValueChange = { ghOwner = it },
                                    label = { Text("Upload Owner") },
                                    placeholder = { Text("your-username") },
                                    singleLine = true,
                                    modifier = Modifier.weight(1f),
                                )
                                OutlinedTextField(
                                    value = ghRepo,
                                    onValueChange = { ghRepo = it },
                                    label = { Text("Upload Repo") },
                                    placeholder = { Text("qbank-aistudio") },
                                    singleLine = true,
                                    isError = isProtected,
                                    modifier = Modifier.weight(1f),
                                )
                            }
                            if (isProtected) {
                                Text(
                                    text = "Blocked: cannot push to live 'qbank'. Use a clone repo.",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = extras.bad,
                                )
                            }
                            FilledTonalButton(
                                onClick = { onSaveGitHub(ghOwner, ghRepo, ghToken) },
                                shape = CircleShape,
                                modifier = Modifier.fillMaxWidth().heightIn(min = 48.dp),
                            ) { Text("Save target") }
                        }

                        val canUpload = !isSyncing &&
                            !isImportingSync &&
                            settings.ghUploadEnabled &&
                            !QBankRepoSyncEngine.isProtectedMainRepo(ghRepo)
                        QBankButton(
                            onClick = { onSaveAndUploadToGitHub(ghOwner, ghRepo, ghToken) },
                            enabled = canUpload,
                            modifier = Modifier.fillMaxWidth().testTag("settings_sync_upload_button"),
                        ) {
                            if (isSyncing) {
                                CircularProgressIndicator(
                                    modifier = Modifier.size(18.dp),
                                    strokeWidth = 2.dp,
                                    color = MaterialTheme.colorScheme.onPrimary,
                                )
                                Spacer(Modifier.width(8.dp))
                                Text("Uploading…")
                            } else {
                                Icon(Icons.Outlined.CloudUpload, contentDescription = null, modifier = Modifier.size(18.dp))
                                Spacer(Modifier.width(8.dp))
                                Text(
                                    if (settings.ghUploadEnabled) "Upload now"
                                    else "Uploads locked",
                                )
                            }
                        }
                        if (settings.lastSyncAt > 0L) {
                            val fmt = SimpleDateFormat("MMM d, HH:mm", Locale.getDefault()).format(Date(settings.lastSyncAt))
                            Text(
                                text = "$fmt · ${settings.lastSyncMsg}",
                                style = MaterialTheme.typography.bodySmall,
                                color = if (settings.lastSyncOk) extras.good else extras.bad,
                            )
                        }
                    }
                }
            }

            // Masterbank Edits (PC Workbook — strictly bank content edits & tag changes, zero suspensions)
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                SectionHeader(title = "Masterbank Edits (PC Workbook)")
                Surface(
                    shape = MaterialTheme.shapes.large,
                    color = MaterialTheme.colorScheme.surfaceContainerLow,
                    border = BorderStroke(1.dp, extras.glassBorder),
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp),
                    ) {
                        Text(
                            text = "$cardEditsCount edited card${if (cardEditsCount == 1) "" else "s"} · $tagChangesCount tag change${if (tagChangesCount == 1) "" else "s"}",
                            style = MaterialTheme.typography.titleSmall,
                            color = MaterialTheme.colorScheme.onSurface,
                        )
                        Text(
                            text = "Permanent card & taxonomy fixes for MASTER Question Bank.xlsx. Excludes suspensions and personal study state.",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                        FilledTonalButton(
                            onClick = {
                                scope.launch {
                                    shareJson("qbank-masterbank-edits.json", onBuildMasterbankEditsJson())
                                }
                            },
                            shape = CircleShape,
                            modifier = Modifier
                                .fillMaxWidth()
                                .heightIn(min = 48.dp)
                                .testTag("settings_export_masterbank_edits_button"),
                        ) {
                            Icon(Icons.Outlined.Download, contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(Modifier.width(8.dp))
                            Text("Export Masterbank Edits JSON")
                        }
                    }
                }
            }

            // Personal Card Study State & Progress (Suspensions, Flags, Notes, Stars, SRS)
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                SectionHeader(title = "Card Study State & Backup")
                Surface(
                    shape = MaterialTheme.shapes.large,
                    color = MaterialTheme.colorScheme.surfaceContainerLow,
                    border = BorderStroke(1.dp, extras.glassBorder),
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp),
                    ) {
                        Text(
                            text = "$suspendedCardsCount suspended · $studiedCardsCount studied card${if (studiedCardsCount == 1) "" else "s"}",
                            style = MaterialTheme.typography.titleSmall,
                            color = MaterialTheme.colorScheme.onSurface,
                        )
                        Text(
                            text = "Personal suspensions, flags, notes, stars, and SRS schedules — kept separate from the masterbank.",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                        FilledTonalButton(
                            onClick = {
                                scope.launch {
                                    shareJson("qbank-study-state.json", onBuildStudyStateJson())
                                }
                            },
                            shape = CircleShape,
                            modifier = Modifier
                                .fillMaxWidth()
                                .heightIn(min = 48.dp)
                                .testTag("settings_export_study_state_button"),
                        ) {
                            Icon(Icons.Outlined.Download, contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(Modifier.width(8.dp))
                            Text("Export Study State & Progress")
                        }
                        OutlinedButton(
                            onClick = {
                                scope.launch { shareJson("qbank-phone-progress.json", onBuildProgressJson()) }
                            },
                            shape = CircleShape,
                            modifier = Modifier
                                .fillMaxWidth()
                                .heightIn(min = 48.dp)
                                .testTag("settings_export_progress_button"),
                        ) {
                            Icon(Icons.Outlined.Download, contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(Modifier.width(8.dp))
                            Text("Export SRS progress JSON")
                        }
                        OutlinedButton(
                            onClick = {
                                scope.launch { shareJson("qbank-phone-edits.json", onBuildEditsJson()) }
                            },
                            shape = CircleShape,
                            modifier = Modifier
                                .fillMaxWidth()
                                .heightIn(min = 48.dp)
                                .testTag("settings_export_legacy_edits_button"),
                        ) {
                            Icon(Icons.Outlined.Download, contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(Modifier.width(8.dp))
                            Text("Export combined phone-edits JSON")
                        }
                        OutlinedButton(
                            onClick = onImportPhoneSyncFromGitHub,
                            enabled = !isSyncing && !isImportingSync,
                            shape = CircleShape,
                            modifier = Modifier
                                .fillMaxWidth()
                                .heightIn(min = 48.dp)
                                .testTag("settings_import_sync_github_button"),
                        ) {
                            if (isImportingSync) {
                                CircularProgressIndicator(
                                    modifier = Modifier.size(18.dp),
                                    strokeWidth = 2.dp,
                                )
                                Spacer(Modifier.width(8.dp))
                                Text("Importing sync…")
                            } else {
                                Icon(Icons.Outlined.CloudDownload, contentDescription = null, modifier = Modifier.size(18.dp))
                                Spacer(Modifier.width(8.dp))
                                Text("Import sync/ from GitHub")
                            }
                        }
                        OutlinedButton(
                            onClick = { syncFilesLauncher.launch(arrayOf("application/json", "*/*")) },
                            enabled = !isSyncing && !isImportingSync,
                            shape = CircleShape,
                            modifier = Modifier
                                .fillMaxWidth()
                                .heightIn(min = 48.dp)
                                .testTag("settings_import_sync_json_button"),
                        ) {
                            Icon(Icons.Outlined.UploadFile, contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(Modifier.width(8.dp))
                            Text("Import backup / edits JSON")
                        }
                        HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f))
                        OutlinedButton(
                            onClick = onOpenSetupWizard,
                            shape = CircleShape,
                            modifier = Modifier
                                .fillMaxWidth()
                                .heightIn(min = 48.dp)
                                .testTag("settings_run_setup_wizard_button"),
                        ) {
                            Icon(Icons.Rounded.AutoAwesome, contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(Modifier.width(8.dp))
                            Text("Setup wizard")
                        }
                        OutlinedButton(
                            onClick = onStartGuidedTour,
                            shape = CircleShape,
                            modifier = Modifier
                                .fillMaxWidth()
                                .heightIn(min = 48.dp)
                                .testTag("settings_start_tour_button"),
                        ) {
                            Icon(Icons.Outlined.TipsAndUpdates, contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(Modifier.width(8.dp))
                            Text("App tour")
                        }
                        HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f))
                        TextButton(
                            onClick = { showResetDialog = true },
                            modifier = Modifier
                                .fillMaxWidth()
                                .heightIn(min = 48.dp)
                                .testTag("settings_reset_progress_button"),
                        ) {
                            Icon(Icons.Outlined.DeleteForever, contentDescription = null, tint = extras.bad)
                            Spacer(Modifier.width(8.dp))
                            Text("Reset study progress", color = extras.bad)
                        }
                        TextButton(
                            onClick = { showFreshStartDialog = true },
                            modifier = Modifier
                                .fillMaxWidth()
                                .heightIn(min = 48.dp)
                                .testTag("settings_full_fresh_start_button"),
                        ) {
                            Icon(Icons.Outlined.RestartAlt, contentDescription = null, tint = extras.bad)
                            Spacer(Modifier.width(8.dp))
                            Text("Fresh start reset", color = extras.bad)
                        }
                    }
                }
            }
            Spacer(Modifier.height(24.dp))
        }
    }

    if (showFreshStartDialog) {
        FreshStartResetDialog(
            onDismiss = { showFreshStartDialog = false },
            onConfirmFreshStart = { options ->
                showFreshStartDialog = false
                onTriggerFreshStart(options)
            },
        )
    }

    if (showResetDialog) {
        AlertDialog(
            onDismissRequest = { showResetDialog = false },
            containerColor = MaterialTheme.colorScheme.surfaceContainerHigh,
            shape = MaterialTheme.shapes.large,
            title = { Text("Reset study progress?", style = MaterialTheme.typography.titleLarge) },
            text = { Text("Clears schedules, attempts, bookmarks, notes, and drill progress. Card edits are kept.", style = MaterialTheme.typography.bodyMedium) },
            confirmButton = {
                TextButton(
                    onClick = {
                        showResetDialog = false
                        onResetProgress()
                    },
                ) { Text("Reset", color = extras.bad) }
            },
            dismissButton = {
                TextButton(onClick = { showResetDialog = false }) { Text("Cancel") }
            },
        )
    }

    if (showLoadFilesSheet) {
        LoadFromFilesSheet(
            importProgress = localImportProgress,
            onPickCardFiles = { cardFilesLauncher.launch(arrayOf("*/*")) },
            onPickNoteFiles = { noteFilesLauncher.launch(arrayOf("*/*")) },
            onPickWorkbooks = { workbookFilesLauncher.launch(arrayOf("*/*")) },
            onDismiss = { showLoadFilesSheet = false },
        )
    }

    if (showClearContentDialog) {
        AlertDialog(
            onDismissRequest = { showClearContentDialog = false },
            containerColor = MaterialTheme.colorScheme.surfaceContainerHigh,
            shape = MaterialTheme.shapes.large,
            title = { Text("Clear imported content?", style = MaterialTheme.typography.titleLarge) },
            text = { Text("Removes imported cards, notes, drills, and cached diagrams.", style = MaterialTheme.typography.bodyMedium) },
            confirmButton = {
                TextButton(
                    onClick = {
                        showClearContentDialog = false
                        onClearImportedContent()
                    },
                ) { Text("Clear", color = extras.bad) }
            },
            dismissButton = {
                TextButton(onClick = { showClearContentDialog = false }) { Text("Cancel") }
            },
        )
    }
}
