package com.example.ui.screens

import android.net.Uri
import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.MenuBook
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.outlined.AutoAwesome
import androidx.compose.material.icons.outlined.Calculate
import androidx.compose.material.icons.outlined.Delete
import androidx.compose.material.icons.outlined.Edit
import androidx.compose.material.icons.outlined.Functions
import androidx.compose.material.icons.outlined.History
import androidx.compose.material.icons.outlined.Keyboard
import androidx.compose.material.icons.outlined.Lightbulb
import androidx.compose.material.icons.outlined.Refresh
import androidx.compose.material.icons.outlined.Timer
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.ExpandLess
import androidx.compose.material.icons.rounded.ExpandMore
import androidx.compose.material.icons.rounded.MoreVert
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.rememberModalBottomSheetState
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
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.domain.CustomLectureDrill
import com.example.domain.DrillGradeResult
import com.example.domain.DrillMathEngine
import com.example.domain.DrillPack
import com.example.domain.DrillPackKind
import com.example.domain.DrillSetEngine
import com.example.domain.DrillTier
import com.example.domain.InstantiatedDrillItem
import com.example.domain.LectureDrillPref
import com.example.domain.LectureDrillSource
import com.example.domain.LectureDrillVersion
import com.example.domain.MathCursor
import com.example.domain.QuestionCard
import com.example.domain.ReadMore
import com.example.domain.SavedDrillSet
import com.example.domain.StudyMode
import com.example.ui.components.EmptyStateBlock
import com.example.ui.components.HeroCardContainer
import com.example.ui.components.MarkdownArticleView
import com.example.ui.components.MathExpressionField
import com.example.ui.components.QBankButton
import com.example.ui.components.QBankButtonVariant
import com.example.ui.components.ScientificKeypad
import com.example.ui.components.SectionHeader
import com.example.ui.components.StatusPill
import com.example.ui.components.appendTex
import com.example.ui.components.markdownInline
import com.example.ui.theme.QBankDefaults
import com.example.ui.theme.QBankTheme
import com.example.viewmodel.DrillSessionState
import com.example.viewmodel.DrillTarget
import com.example.viewmodel.LectureDrillAiUiState

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DrillHubScreen(
    studyMode: StudyMode,
    packs: List<DrillPack>,
    drillProgress: Map<String, Map<String, Pair<Boolean, Int>>>,
    usableBankCards: List<QuestionCard>,
    drillSets: List<SavedDrillSet>,
    drillSetsExpanded: Boolean,
    lectureDrillSources: List<LectureDrillSource>,
    lectureDrillVersions: List<LectureDrillVersion>,
    lectureDrillPrefs: Map<String, LectureDrillPref>,
    customLectureDrills: List<CustomLectureDrill>,
    lectureDrillAiState: LectureDrillAiUiState,
    contentPadding: PaddingValues,
    onToggleDrillSetsExpanded: (Boolean) -> Unit,
    onOpenDrillSetEditor: (String?) -> Unit,
    onStartOrContinueDrillSet: (SavedDrillSet) -> Unit,
    onDeleteDrillSet: (String) -> Unit,
    onStartPack: (DrillPack, DrillTier?, String?) -> Unit,
    onClearPackProgress: (String) -> Unit,
    onStartProblemBankDrill: (boardGroup: String?, subject: String?) -> Unit,
    onAttachLectureFiles: (String, List<Uri>) -> Unit,
    onToggleLectureSource: (String, Boolean) -> Unit,
    onDeleteLectureSource: (LectureDrillSource) -> Unit,
    onGenerateLectureDrill: (
        basePack: DrillPack?,
        drillKey: String,
        subjectHint: String,
        useBasePack: Boolean,
        prompt: String,
        onComplete: () -> Unit,
    ) -> Unit,
    onSaveLectureHistoryPrefs: (
        basePack: DrillPack,
        useBasePack: Boolean,
        sourceToggles: Map<String, Boolean>,
        prompt: String,
        onComplete: () -> Unit,
    ) -> Unit,
    onActivateLectureVersion: (baseDrillId: String, versionId: String) -> Unit,
    onRevertLectureToBase: (baseDrillId: String) -> Unit,
    onRenameCustomLectureDrill: (id: String, newTitle: String) -> Unit,
    onDeleteCustomLectureDrill: (id: String) -> Unit,
    onClearLectureAiError: () -> Unit,
    onDismissPendingRename: () -> Unit,
    listState: LazyListState = rememberLazyListState(),
    modifier: Modifier = Modifier,
) {
    val visibleKinds = remember { listOf(DrillPackKind.LESSON, DrillPackKind.TOPIC) }
    var kind by rememberSaveable(studyMode.code) { mutableStateOf(DrillPackKind.LESSON) }
    var subject by rememberSaveable(studyMode.code) { mutableStateOf<String?>(null) }
    var openPackId by rememberSaveable(studyMode.code) { mutableStateOf<String?>(null) }
    var deletingSet by remember { mutableStateOf<SavedDrillSet?>(null) }

    // Lecture Drill Studio sheets & dialogs
    var modifyTargetPack by remember { mutableStateOf<DrillPack?>(null) }
    var creatingNewCustom by remember { mutableStateOf(false) }
    var historyTargetPack by remember { mutableStateOf<DrillPack?>(null) }
    var renamingCustomDrill by remember { mutableStateOf<CustomLectureDrill?>(null) }
    var deletingCustomDrill by remember { mutableStateOf<CustomLectureDrill?>(null) }

    val customPacks = remember(packs) { packs.filter { it.isCustomLecture } }
    val baseOfKind = remember(packs, kind) {
        packs.filter { it.kind == kind && !it.isCustomLecture }
    }
    val subjects = remember(baseOfKind) { baseOfKind.map { it.subject }.filter { it.isNotBlank() }.distinct() }
    if (subject != null && subject !in subjects) subject = null
    val shown = remember(baseOfKind, subject) { baseOfKind.filter { subject == null || it.subject == subject } }
    val bySubject = remember(shown) { shown.groupBy { it.subject.ifBlank { "General" } }.toList() }

    val versionsByBase = remember(lectureDrillVersions) {
        lectureDrillVersions.groupBy { it.baseDrillId }
    }
    val customMetaById = remember(customLectureDrills) {
        customLectureDrills.associateBy { it.id }
    }

    val eligibleBankCount = remember(usableBankCards, subject) {
        usableBankCards.count { card ->
            subject == null || card.subjectArea.equals(subject, ignoreCase = true)
        }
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
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        // Your drill sets (compact top card, no oversized explainer hero)
        item(key = "your_drill_sets") {
            Surface(
                shape = MaterialTheme.shapes.large,
                color = MaterialTheme.colorScheme.surfaceContainerLow,
                border = BorderStroke(1.dp, QBankTheme.extras.glassBorder),
                modifier = Modifier.fillMaxWidth(),
            ) {
                Column(modifier = Modifier.fillMaxWidth()) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { onToggleDrillSetsExpanded(!drillSetsExpanded) }
                            .padding(horizontal = 16.dp, vertical = 12.dp)
                            .heightIn(min = 48.dp)
                            .testTag("drill_sets_toggle"),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween,
                    ) {
                        Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                            Text(
                                text = "Drill sets (${drillSets.size})",
                                style = MaterialTheme.typography.titleSmall,
                            )
                            if (drillSets.isEmpty()) {
                                Text(
                                    text = "Custom topic & difficulty sets",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                )
                            }
                        }
                        Icon(
                            imageVector = if (drillSetsExpanded) Icons.Rounded.ExpandLess else Icons.Rounded.ExpandMore,
                            contentDescription = if (drillSetsExpanded) "Collapse drill sets" else "Expand drill sets",
                            tint = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }
                    AnimatedVisibility(visible = drillSetsExpanded) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(start = 12.dp, end = 12.dp, bottom = 12.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp),
                        ) {
                            if (drillSets.isEmpty()) {
                                TextButton(
                                    onClick = { onOpenDrillSetEditor(null) },
                                    modifier = Modifier.heightIn(min = 48.dp),
                                ) {
                                    Icon(Icons.Rounded.Add, contentDescription = null, modifier = Modifier.size(18.dp))
                                    Spacer(Modifier.width(6.dp))
                                    Text("Create drill set")
                                }
                            } else {
                                drillSets.forEach { ds ->
                                    SavedDrillSetRow(
                                        set = ds,
                                        onStart = { onStartOrContinueDrillSet(ds) },
                                        onEdit = { onOpenDrillSetEditor(ds.id) },
                                        onDelete = { deletingSet = ds },
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }

        // Kind + Subject filters
        item(key = "drill_filters") {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(visibleKinds, key = { it.name }) { k ->
                        val isSel = kind == k
                        val count = packs.count { it.kind == k }
                        FilterChip(
                            selected = isSel,
                            onClick = { kind = k },
                            label = { Text("${k.label} ($count)") },
                            shape = QBankTheme.shapes.pill,
                            colors = QBankDefaults.filterChipColors(),
                            border = QBankDefaults.filterChipBorder(isSel),
                            modifier = Modifier.testTag("drill_kind_${k.name.lowercase()}"),
                        )
                    }
                }
                if (subjects.size > 1) {
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        item {
                            val isAll = subject == null
                            FilterChip(
                                selected = isAll,
                                onClick = { subject = null },
                                label = { Text("All subjects") },
                                shape = QBankTheme.shapes.pill,
                                colors = QBankDefaults.filterChipColors(),
                                border = QBankDefaults.filterChipBorder(isAll),
                            )
                        }
                        items(subjects) { sub ->
                            val isSel = subject == sub
                            FilterChip(
                                selected = isSel,
                                onClick = { subject = if (isSel) null else sub },
                                label = { Text(sub) },
                                shape = QBankTheme.shapes.pill,
                                colors = QBankDefaults.filterChipColors(),
                                border = QBankDefaults.filterChipBorder(isSel),
                            )
                        }
                    }
                }
            }
        }

        // Compact problem-bank action row when in QBank problems drill tab
        if (kind == DrillPackKind.TOPIC && eligibleBankCount > 0) {
            item(key = "problem_bank_quick_row") {
                val batchSize = if (eligibleBankCount in 1..9) eligibleBankCount else 10
                Surface(
                    onClick = { onStartProblemBankDrill(studyMode.code, subject) },
                    shape = MaterialTheme.shapes.large,
                    color = MaterialTheme.colorScheme.surfaceContainerLow,
                    border = BorderStroke(1.dp, QBankTheme.extras.glassBorder),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("drill_problem_bank_button"),
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp, vertical = 12.dp)
                            .heightIn(min = 48.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.Calculate,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(22.dp),
                        )
                        Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                            Text(
                                text = "$batchSize problem cards",
                                style = MaterialTheme.typography.titleSmall,
                            )
                            Text(
                                text = "$eligibleBankCount verified" + (subject?.let { " · $it" } ?: ""),
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                            )
                        }
                        Icon(
                            imageVector = Icons.Rounded.PlayArrow,
                            contentDescription = "Start problem cards drill",
                            tint = MaterialTheme.colorScheme.primary,
                        )
                    }
                }
            }
        }

        // Custom lecture drills section (visible inside Lecture drills tab)
        if (kind == DrillPackKind.LESSON) {
            item(key = "custom_lecture_header") {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 4.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    SectionHeader(
                        title = "Custom lecture drills · ${customPacks.size}",
                        modifier = Modifier.weight(1f),
                    )
                    TextButton(
                        onClick = {
                            onClearLectureAiError()
                            creatingNewCustom = true
                        },
                        modifier = Modifier
                            .heightIn(min = 48.dp)
                            .testTag("drill_create_custom_lecture_button"),
                    ) {
                        Icon(Icons.Outlined.AutoAwesome, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(Modifier.width(6.dp))
                        Text("Create from files")
                    }
                }
            }
            if (customPacks.isNotEmpty()) {
                items(customPacks, key = { "custom_${it.id}" }) { pack ->
                    val meta = customMetaById[pack.id]
                    CustomLectureDrillRow(
                        pack = pack,
                        progress = drillProgress[pack.id].orEmpty(),
                        onClick = { openPackId = pack.id },
                        onRename = { meta?.let { renamingCustomDrill = it } },
                        onDelete = { meta?.let { deletingCustomDrill = it } },
                    )
                }
            }
        }

        // Main packs grouped by subject
        if (shown.isEmpty() && (kind != DrillPackKind.LESSON || customPacks.isEmpty()) && (kind != DrillPackKind.TOPIC || eligibleBankCount == 0)) {
            item(key = "drill_empty_state") {
                EmptyStateBlock(
                    icon = Icons.Outlined.Calculate,
                    title = if (kind == DrillPackKind.LESSON) "No lecture drills" else "No problem packs",
                    subtitle = if (kind == DrillPackKind.LESSON) {
                        "Create from files or import in Settings."
                    } else {
                        "Import drill packs in Settings."
                    },
                )
            }
        } else {
            bySubject.forEach { (sub, list) ->
                item(key = "hdr_${kind.name}_$sub") {
                    SectionHeader(title = "$sub · ${list.size}", modifier = Modifier.padding(top = 6.dp))
                }
                items(list, key = { it.id }) { pack ->
                    val versionsForPack = versionsByBase[pack.id].orEmpty()
                    val isLecture = pack.kind == DrillPackKind.LESSON && !pack.isCustomLecture
                    DrillPackRow(
                        pack = pack,
                        progress = drillProgress[pack.id].orEmpty(),
                        showLectureModify = isLecture,
                        showLectureHistory = isLecture && (pack.isModifiedLecture || versionsForPack.isNotEmpty()),
                        onClick = { openPackId = pack.id },
                        onModify = {
                            onClearLectureAiError()
                            modifyTargetPack = pack
                        },
                        onHistory = {
                            onClearLectureAiError()
                            historyTargetPack = pack
                        },
                    )
                }
            }
        }

        item(key = "new_drill_set_cta") {
            OutlinedButton(
                onClick = { onOpenDrillSetEditor(null) },
                shape = CircleShape,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 6.dp)
                    .heightIn(min = 50.dp)
                    .testTag("drill_new_set_button"),
            ) {
                Icon(Icons.Rounded.Add, contentDescription = null, modifier = Modifier.size(18.dp))
                Spacer(Modifier.width(8.dp))
                Text("New drill set")
            }
        }
    }

    val openPack = packs.firstOrNull { it.id == openPackId }
    if (openPack != null) {
        DrillPackSheet(
            pack = openPack,
            progress = drillProgress[openPack.id].orEmpty(),
            onDismiss = { openPackId = null },
            onStart = { tier, section ->
                openPackId = null
                onStartPack(openPack, tier, section)
            },
            onReset = { onClearPackProgress(openPack.id) },
        )
    }

    // Modify existing base lecture drill sheet
    modifyTargetPack?.let { target ->
        val drillKey = target.id
        LectureDrillModifySheet(
            basePack = target,
            drillKey = drillKey,
            defaultSubject = target.subject,
            sources = lectureDrillSources.filter { it.drillKey == drillKey },
            aiState = lectureDrillAiState,
            onAttachFiles = onAttachLectureFiles,
            onToggleSource = onToggleLectureSource,
            onDeleteSource = onDeleteLectureSource,
            onGenerate = { useBase, subjHint, prompt ->
                onGenerateLectureDrill(target, drillKey, subjHint, useBase, prompt) {
                    modifyTargetPack = null
                }
            },
            onClearError = onClearLectureAiError,
            onDismiss = { modifyTargetPack = null },
        )
    }

    // Create brand-new standalone custom lecture drill sheet
    if (creatingNewCustom) {
        val drillKey = "custom_new_${studyMode.code.lowercase()}"
        LectureDrillModifySheet(
            basePack = null,
            drillKey = drillKey,
            defaultSubject = subject.orEmpty(),
            sources = lectureDrillSources.filter { it.drillKey == drillKey },
            aiState = lectureDrillAiState,
            onAttachFiles = onAttachLectureFiles,
            onToggleSource = onToggleLectureSource,
            onDeleteSource = onDeleteLectureSource,
            onGenerate = { _, subjHint, prompt ->
                onGenerateLectureDrill(null, drillKey, subjHint, false, prompt) {
                    creatingNewCustom = false
                }
            },
            onClearError = onClearLectureAiError,
            onDismiss = { creatingNewCustom = false },
        )
    }

    // Version history & sources sheet
    historyTargetPack?.let { target ->
        LectureDrillHistorySheet(
            basePack = target,
            sources = lectureDrillSources.filter { it.drillKey == target.id },
            versions = versionsByBase[target.id].orEmpty(),
            pref = lectureDrillPrefs[target.id],
            aiState = lectureDrillAiState,
            onSavePreferences = { useBase, toggles, prompt ->
                onSaveLectureHistoryPrefs(target, useBase, toggles, prompt) {
                    historyTargetPack = null
                }
            },
            onActivateVersion = { vid ->
                onActivateLectureVersion(target.id, vid)
                historyTargetPack = null
            },
            onRevertToBase = {
                onRevertLectureToBase(target.id)
                historyTargetPack = null
            },
            onClearError = onClearLectureAiError,
            onDismiss = { historyTargetPack = null },
        )
    }

    // Auto-opened rename dialog after Gemini creates a custom lecture drill
    lectureDrillAiState.pendingRenameCustomDrillId?.let { pendingId ->
        RenameCustomLectureDrillDialog(
            initialTitle = lectureDrillAiState.pendingRenameDefaultTitle.ifBlank { "Custom Lecture Drill" },
            isNewFromGemini = true,
            onConfirm = { newTitle -> onRenameCustomLectureDrill(pendingId, newTitle) },
            onDismiss = onDismissPendingRename,
        )
    }

    // Manual rename dialog
    renamingCustomDrill?.let { target ->
        RenameCustomLectureDrillDialog(
            initialTitle = target.title,
            isNewFromGemini = false,
            onConfirm = { newTitle ->
                renamingCustomDrill = null
                onRenameCustomLectureDrill(target.id, newTitle)
            },
            onDismiss = { renamingCustomDrill = null },
        )
    }

    // Delete custom lecture drill confirmation
    deletingCustomDrill?.let { target ->
        AlertDialog(
            onDismissRequest = { deletingCustomDrill = null },
            title = { Text("Delete \"${target.title}\"?") },
            text = { Text("Cannot be undone.") },
            confirmButton = {
                TextButton(
                    onClick = {
                        deletingCustomDrill = null
                        onDeleteCustomLectureDrill(target.id)
                    },
                ) { Text("Delete", color = QBankTheme.extras.bad) }
            },
            dismissButton = {
                TextButton(onClick = { deletingCustomDrill = null }) { Text("Cancel") }
            },
        )
    }

    deletingSet?.let { target ->
        AlertDialog(
            onDismissRequest = { deletingSet = null },
            title = { Text("Delete \"${target.name}\"?") },
            text = { Text("Drill history is kept.") },
            confirmButton = {
                TextButton(
                    onClick = {
                        deletingSet = null
                        onDeleteDrillSet(target.id)
                    },
                ) { Text("Delete", color = QBankTheme.extras.bad) }
            },
            dismissButton = {
                TextButton(onClick = { deletingSet = null }) { Text("Cancel") }
            },
        )
    }
}

@Composable
private fun SavedDrillSetRow(
    set: SavedDrillSet,
    onStart: () -> Unit,
    onEdit: () -> Unit,
    onDelete: () -> Unit,
) {
    var menuOpen by remember { mutableStateOf(false) }
    val extras = QBankTheme.extras
    Surface(
        onClick = onStart,
        shape = MaterialTheme.shapes.medium,
        color = MaterialTheme.colorScheme.surfaceContainer,
        modifier = Modifier.fillMaxWidth().testTag("drill_set_row_${set.id}"),
    ) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(start = 14.dp, end = 6.dp, top = 10.dp, bottom = 10.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(
                    text = set.name,
                    style = MaterialTheme.typography.titleSmall,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
                Row(
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    StatusPill(
                        text = set.tier.label,
                        containerColor = MaterialTheme.colorScheme.primaryContainer,
                        contentColor = MaterialTheme.colorScheme.onPrimaryContainer,
                    )
                    if (set.hasActiveRun) {
                        StatusPill(
                            text = "${set.runDoneCount}/${set.runQueue.size}",
                            containerColor = extras.infoContainer,
                            contentColor = extras.info,
                        )
                    }
                    Text(
                        text = "${set.topicIds.size} topic${if (set.topicIds.size == 1) "" else "s"} · ${set.count}",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                }
            }
            FilledTonalButton(
                onClick = onStart,
                shape = CircleShape,
                contentPadding = PaddingValues(horizontal = 14.dp, vertical = 0.dp),
                modifier = Modifier.heightIn(min = 44.dp).testTag("drill_set_start_${set.id}"),
            ) {
                Text(if (set.hasActiveRun) "Continue" else "Start")
            }
            Box {
                IconButton(onClick = { menuOpen = true }, modifier = Modifier.size(44.dp)) {
                    Icon(Icons.Rounded.MoreVert, contentDescription = "More options for ${set.name}")
                }
                DropdownMenu(expanded = menuOpen, onDismissRequest = { menuOpen = false }) {
                    DropdownMenuItem(
                        text = { Text("Edit") },
                        leadingIcon = { Icon(Icons.Outlined.Edit, contentDescription = null) },
                        onClick = {
                            menuOpen = false
                            onEdit()
                        },
                    )
                    DropdownMenuItem(
                        text = { Text("Delete", color = extras.bad) },
                        leadingIcon = { Icon(Icons.Outlined.Delete, contentDescription = null, tint = extras.bad) },
                        onClick = {
                            menuOpen = false
                            onDelete()
                        },
                    )
                }
            }
        }
    }
}

@Composable
private fun CustomLectureDrillRow(
    pack: DrillPack,
    progress: Map<String, Pair<Boolean, Int>>,
    onClick: () -> Unit,
    onRename: () -> Unit,
    onDelete: () -> Unit,
) {
    val extras = QBankTheme.extras
    val total = pack.items.size
    val solved = pack.items.count { progress[it.id]?.first == true }
    val frac = if (total > 0) solved.toFloat() / total else 0f
    Surface(
        onClick = onClick,
        shape = MaterialTheme.shapes.large,
        color = MaterialTheme.colorScheme.surfaceContainerLow,
        border = BorderStroke(1.dp, extras.glassBorder),
        modifier = Modifier
            .fillMaxWidth()
            .testTag("custom_lecture_drill_${pack.id}"),
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 16.dp, end = 8.dp, top = 12.dp, bottom = 12.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp),
            ) {
                Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                    Text(pack.title, style = MaterialTheme.typography.titleSmall, maxLines = 2, overflow = TextOverflow.Ellipsis)
                    val subline = listOf(pack.subject, "$solved/$total done").filter { it.isNotBlank() }.joinToString(" · ")
                    Text(
                        text = subline,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                }
                IconButton(
                    onClick = onRename,
                    modifier = Modifier.size(44.dp).testTag("custom_lecture_rename_${pack.id}"),
                ) {
                    Icon(
                        imageVector = Icons.Outlined.Edit,
                        contentDescription = "Rename ${pack.title}",
                        tint = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.size(18.dp),
                    )
                }
                IconButton(
                    onClick = onDelete,
                    modifier = Modifier.size(44.dp).testTag("custom_lecture_delete_${pack.id}"),
                ) {
                    Icon(
                        imageVector = Icons.Outlined.Delete,
                        contentDescription = "Delete ${pack.title}",
                        tint = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.size(18.dp),
                    )
                }
            }
            LinearProgressIndicator(
                progress = { frac.coerceIn(0f, 1f) },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(end = 8.dp)
                    .height(4.dp)
                    .clip(CircleShape),
                color = MaterialTheme.colorScheme.primary,
                trackColor = MaterialTheme.colorScheme.surfaceContainerHighest,
            )
        }
    }
}

@Composable
private fun DrillPackRow(
    pack: DrillPack,
    progress: Map<String, Pair<Boolean, Int>>,
    showLectureModify: Boolean = false,
    showLectureHistory: Boolean = false,
    onClick: () -> Unit,
    onModify: () -> Unit = {},
    onHistory: () -> Unit = {},
) {
    val extras = QBankTheme.extras
    val total = pack.items.size
    val solved = pack.items.count { progress[it.id]?.first == true }
    val frac = if (total > 0) solved.toFloat() / total else 0f
    Surface(
        onClick = onClick,
        shape = MaterialTheme.shapes.large,
        color = MaterialTheme.colorScheme.surfaceContainerLow,
        border = BorderStroke(1.dp, extras.glassBorder),
        modifier = Modifier.fillMaxWidth().testTag("drill_pack_${pack.id}"),
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 16.dp, end = if (showLectureModify) 8.dp else 16.dp, top = 12.dp, bottom = 12.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                    Text(pack.title, style = MaterialTheme.typography.titleSmall, maxLines = 2, overflow = TextOverflow.Ellipsis)
                    if (pack.lesson.isNotBlank()) {
                        Text(
                            text = pack.lesson,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                        )
                    }
                }
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(2.dp),
                ) {
                    Text(
                        text = "$solved/$total",
                        style = MaterialTheme.typography.labelMedium,
                        color = if (solved == total && total > 0) extras.good else MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(end = if (showLectureModify) 2.dp else 0.dp),
                    )
                    if (showLectureHistory) {
                        IconButton(
                            onClick = onHistory,
                            modifier = Modifier
                                .size(44.dp)
                                .testTag("drill_history_${pack.id}"),
                        ) {
                            Icon(
                                imageVector = Icons.Outlined.History,
                                contentDescription = "Version history for ${pack.title}",
                                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.size(19.dp),
                            )
                        }
                    }
                    if (showLectureModify) {
                        IconButton(
                            onClick = onModify,
                            modifier = Modifier
                                .size(44.dp)
                                .testTag("drill_modify_${pack.id}"),
                        ) {
                            Icon(
                                imageVector = Icons.Outlined.AutoAwesome,
                                contentDescription = "Modify ${pack.title} with Gemini",
                                tint = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(19.dp),
                            )
                        }
                    }
                }
            }
            Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                if (pack.isModifiedLecture) {
                    StatusPill(
                        text = "Modified",
                        containerColor = MaterialTheme.colorScheme.primaryContainer,
                        contentColor = MaterialTheme.colorScheme.onPrimaryContainer,
                    )
                }
                if (pack.recallCount > 0) {
                    StatusPill(
                        text = "${pack.recallCount} recall",
                        containerColor = MaterialTheme.colorScheme.secondaryContainer,
                        contentColor = MaterialTheme.colorScheme.onSecondaryContainer,
                    )
                }
                if (pack.numericCount > 0) {
                    StatusPill(
                        text = "${pack.numericCount} problems",
                        containerColor = extras.goodContainer,
                        contentColor = extras.good,
                    )
                }
            }
            LinearProgressIndicator(
                progress = { frac.coerceIn(0f, 1f) },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(end = if (showLectureModify) 8.dp else 0.dp)
                    .height(4.dp)
                    .clip(CircleShape),
                color = MaterialTheme.colorScheme.primary,
                trackColor = MaterialTheme.colorScheme.surfaceContainerHighest,
            )
        }
    }
}

/** Everything about one pack: start all or one part of it, formula sheet, solving guide, reset. */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun DrillPackSheet(
    pack: DrillPack,
    progress: Map<String, Pair<Boolean, Int>>,
    onDismiss: () -> Unit,
    onStart: (DrillTier?, String?) -> Unit,
    onReset: () -> Unit,
) {
    var showFormulas by remember { mutableStateOf(false) }
    var showGuide by remember { mutableStateOf(false) }
    val accent = MaterialTheme.colorScheme.primary
    val codeBg = MaterialTheme.colorScheme.surfaceContainerHigh
    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true),
        containerColor = MaterialTheme.colorScheme.surfaceContainerLow,
        shape = QBankTheme.shapes.bottomSheet,
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp)
                .padding(bottom = 28.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                Text(pack.title, style = MaterialTheme.typography.titleLarge)
                Text(
                    text = listOf(pack.subject, pack.lesson).filter { it.isNotBlank() }.joinToString(" · "),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
            QBankButton(
                text = "Start all ${pack.items.size}",
                leadingIcon = Icons.Rounded.PlayArrow,
                onClick = { onStart(null, null) },
                variant = QBankButtonVariant.Primary,
                modifier = Modifier.fillMaxWidth().testTag("drill_start_all"),
            )

            val parts: List<Triple<String, String, () -> Unit>> = when {
                pack.tiers.isNotEmpty() -> pack.tiers.map { t ->
                    val start: () -> Unit = { onStart(t, null) }
                    Triple(t.label, t.blurb, start)
                }
                pack.sections.size > 1 -> pack.sections.map { sec ->
                    val start: () -> Unit = { onStart(null, sec) }
                    Triple(sec, "", start)
                }
                else -> emptyList()
            }
            if (parts.isNotEmpty()) {
                SectionHeader(title = if (pack.tiers.isNotEmpty()) "By level" else "By section")
                Surface(shape = MaterialTheme.shapes.large, color = MaterialTheme.colorScheme.surfaceContainer) {
                    Column {
                        parts.forEachIndexed { idx, (label, blurb, start) ->
                            val items = pack.items.filter {
                                if (pack.tiers.isNotEmpty()) it.tier?.label == label else it.section == label
                            }
                            val done = items.count { progress[it.id]?.first == true }
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable(onClick = start)
                                    .padding(horizontal = 16.dp, vertical = 12.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(12.dp),
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(label, style = MaterialTheme.typography.titleSmall)
                                    if (blurb.isNotBlank()) {
                                        Text(blurb, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                    }
                                }
                                Text("$done/${items.size}", style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                Icon(Icons.Rounded.PlayArrow, contentDescription = "Start $label", tint = accent, modifier = Modifier.size(20.dp))
                            }
                            if (idx < parts.lastIndex) {
                                HorizontalDivider(
                                    modifier = Modifier.padding(horizontal = 16.dp),
                                    color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f),
                                )
                            }
                        }
                    }
                }
            }

            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                if (pack.formulas.isNotEmpty()) {
                    FilledTonalButton(onClick = { showFormulas = !showFormulas; showGuide = false }, shape = CircleShape) {
                        Icon(Icons.Outlined.Functions, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(Modifier.width(4.dp))
                        Text("Formulas (${pack.formulas.size})")
                    }
                }
                if (pack.guide.isNotBlank()) {
                    FilledTonalButton(onClick = { showGuide = !showGuide; showFormulas = false }, shape = CircleShape) {
                        Icon(Icons.Outlined.Lightbulb, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(Modifier.width(4.dp))
                        Text("Solving guide")
                    }
                }
            }
            if (showFormulas) {
                pack.formulas.forEach { (name, eq) ->
                    Surface(
                        color = MaterialTheme.colorScheme.surfaceContainerHigh,
                        shape = MaterialTheme.shapes.medium,
                        modifier = Modifier.fillMaxWidth(),
                    ) {
                        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                            Text(markdownInline(name, accent, codeBg), style = MaterialTheme.typography.labelMedium, color = accent)
                            MarkdownArticleView(markdown = eq, fontSizeSp = 15f, useSerif = false)
                        }
                    }
                }
            }
            if (showGuide) {
                MarkdownArticleView(markdown = pack.guide, fontSizeSp = 15f, useSerif = false)
            }
            if (progress.isNotEmpty()) {
                TextButton(onClick = onReset) { Text("Reset progress") }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DrillRunnerScreen(
    state: DrillSessionState,
    onBack: () -> Unit,
    onRestartFresh: () -> Unit,
    onSelectTarget: (DrillTarget) -> Unit,
    onSetCursor: (DrillTarget, MathCursor) -> Unit,
    onToggleKeypad: (Boolean) -> Unit,
    onToggleHint: () -> Unit,
    onToggleGiven: () -> Unit,
    onAddScratch: () -> Unit,
    onRemoveScratch: (Int) -> Unit,
    onKey: (String) -> Unit,
    onMoveCaret: (Int) -> Unit,
    onNextBox: () -> Unit,
    onCheck: () -> Unit,
    onReveal: () -> Unit,
    onNextStep: () -> Unit,
    onRevealRecall: () -> Unit,
    onGradeRecall: (Boolean) -> Unit,
    onOpenReadMore: (ReadMore.Target) -> Unit,
    onToggleStemCollapsed: () -> Unit = {},
) {
    BackHandler(onBack = onBack)
    val accent = MaterialTheme.colorScheme.primary
    val codeBg = MaterialTheme.colorScheme.surfaceContainerHigh
    val extras = QBankTheme.extras
    val item = state.currentItem
    val part = state.currentPart

    Scaffold(
        topBar = {
            Column {
                TopAppBar(
                    title = {
                        Column {
                            Text(state.pack.title, style = MaterialTheme.typography.titleMedium, maxLines = 1, overflow = TextOverflow.Ellipsis)
                            Text(
                                text = when {
                                    state.completed -> if (state.isCustomSet) "Round complete" else "Pack complete"
                                    item?.isRecall == true -> "Card ${state.itemIndex + 1}/${state.items.size}"
                                    else -> "Problem ${state.itemIndex + 1}/${state.items.size} · Part ${state.partIndex + 1}/${item?.parts?.size ?: 1}"
                                } + (state.scopeLabel?.let { " · $it" } ?: "") + (if (!state.completed && state.currentRep > 0) " · again" else ""),
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                            )
                        }
                    },
                    navigationIcon = {
                        IconButton(onClick = onBack, modifier = Modifier.testTag("drill_back_button")) {
                            Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Exit drill")
                        }
                    },
                    actions = {
                        if (!state.completed && state.showItemTimer) {
                            Surface(
                                shape = CircleShape,
                                color = MaterialTheme.colorScheme.surfaceContainerHigh,
                                modifier = Modifier.padding(end = 4.dp).testTag("drill_item_timer"),
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                                ) {
                                    Icon(
                                        imageVector = Icons.Outlined.Timer,
                                        contentDescription = "Elapsed time",
                                        tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                        modifier = Modifier.size(14.dp),
                                    )
                                    Text(
                                        text = DrillSetEngine.formatElapsed(state.itemElapsedSec),
                                        style = QBankTheme.mono.statValue,
                                        color = MaterialTheme.colorScheme.onSurface,
                                    )
                                }
                            }
                        }
                        IconButton(onClick = onRestartFresh, modifier = Modifier.testTag("drill_fresh_numbers_button")) {
                            Icon(Icons.Rounded.Refresh, contentDescription = "Fresh numbers")
                        }
                        if (!state.completed && item?.isRecall != true) {
                            IconButton(onClick = { onToggleKeypad(!state.keypadVisible) }) {
                                Icon(Icons.Outlined.Keyboard, contentDescription = "Toggle keypad")
                            }
                        }
                    },
                    colors = QBankDefaults.topAppBarColors(),
                )
                val progress = if (state.items.isNotEmpty()) {
                    (if (state.completed) 1f else state.itemIndex.toFloat() / state.items.size.toFloat()).coerceIn(0f, 1f)
                } else 0f
                LinearProgressIndicator(
                    progress = { progress },
                    modifier = Modifier.fillMaxWidth().height(3.dp),
                    color = MaterialTheme.colorScheme.primary,
                    trackColor = MaterialTheme.colorScheme.surfaceContainerHigh,
                )
            }
        },
        bottomBar = {
            if (!state.completed && state.keypadVisible && item?.isRecall != true) {
                val hasNegativeAnswer = item?.parts?.any { p -> p.answers.any { it.allowNegative } } == true
                ScientificKeypad(
                    onKey = onKey,
                    onMoveCaret = onMoveCaret,
                    onAddScratch = onAddScratch,
                    onNextBox = onNextBox,
                    onHide = { onToggleKeypad(false) },
                    highlightNegative = hasNegativeAnswer,
                )
            }
        },
        containerColor = MaterialTheme.colorScheme.surface,
    ) { innerPadding ->
        if (state.completed) {
            if (state.isCustomSet) {
                val denom = state.completedOriginalCount.coerceAtLeast(1)
                val avgSec = state.totalElapsedSec / denom
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .verticalScroll(rememberScrollState())
                        .padding(innerPadding)
                        .padding(20.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp),
                ) {
                    HeroCardContainer {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            Icon(Icons.Rounded.CheckCircle, contentDescription = "Completed", tint = extras.good, modifier = Modifier.size(44.dp))
                            state.customSetTier?.let { t ->
                                StatusPill(
                                    text = t.label,
                                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                                    contentColor = MaterialTheme.colorScheme.onPrimaryContainer,
                                )
                            }
                        }
                        Spacer(Modifier.height(10.dp))
                        Text("Round Complete", style = MaterialTheme.typography.headlineMedium)
                        Spacer(Modifier.height(6.dp))
                        Text(
                            text = "${state.solvedItemsCount} / ${state.plannedCount} first-try",
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onSurface,
                        )
                        Spacer(Modifier.height(4.dp))
                        Text(
                            text = "${DrillSetEngine.formatElapsed(state.totalElapsedSec)} total · ${DrillSetEngine.formatElapsed(avgSec)} / problem",
                            style = QBankTheme.mono.statValue,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                        Spacer(Modifier.height(18.dp))
                        Row(horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.fillMaxWidth()) {
                            QBankButton(
                                text = "Done",
                                onClick = onBack,
                                variant = QBankButtonVariant.Secondary,
                                modifier = Modifier.weight(1f),
                            )
                            QBankButton(
                                text = "Another round",
                                leadingIcon = Icons.Outlined.Refresh,
                                onClick = onRestartFresh,
                                variant = QBankButtonVariant.Primary,
                                modifier = Modifier.weight(1f).testTag("drill_new_round_button"),
                            )
                        }
                    }

                    if (state.missedFormulas.isNotEmpty()) {
                        SectionHeader(title = "Review formulas")
                        state.missedFormulas.forEach { (fname, feq) ->
                            Surface(
                                color = MaterialTheme.colorScheme.surfaceContainerLow,
                                shape = MaterialTheme.shapes.medium,
                                border = BorderStroke(1.dp, extras.glassBorder),
                                modifier = Modifier.fillMaxWidth(),
                            ) {
                                Column(
                                    modifier = Modifier.padding(14.dp),
                                    verticalArrangement = Arrangement.spacedBy(4.dp),
                                ) {
                                    if (fname.isNotBlank()) {
                                        Text(
                                            text = markdownInline(fname, accent, codeBg),
                                            style = MaterialTheme.typography.labelMedium,
                                            color = accent,
                                        )
                                    }
                                    if (feq.isNotBlank()) {
                                        MarkdownArticleView(markdown = feq, fontSizeSp = 15f, useSerif = false)
                                    }
                                }
                            }
                        }
                    }
                }
            } else {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding)
                        .padding(20.dp),
                    contentAlignment = Alignment.Center,
                ) {
                    HeroCardContainer {
                        Icon(Icons.Rounded.CheckCircle, contentDescription = "Completed", tint = extras.good, modifier = Modifier.size(48.dp))
                        Spacer(Modifier.height(10.dp))
                        Text("Drill Complete", style = MaterialTheme.typography.headlineMedium)
                        Spacer(Modifier.height(6.dp))
                        Text(
                            text = "${state.solvedItemsCount} / ${state.items.size} solved unassisted",
                            style = MaterialTheme.typography.bodyLarge,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                        Spacer(Modifier.height(18.dp))
                        Row(horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.fillMaxWidth()) {
                            QBankButton(
                                text = "Done",
                                onClick = onBack,
                                variant = QBankButtonVariant.Secondary,
                                modifier = Modifier.weight(1f),
                            )
                            QBankButton(
                                text = "Fresh round",
                                leadingIcon = Icons.Outlined.Refresh,
                                onClick = onRestartFresh,
                                variant = QBankButtonVariant.Primary,
                                modifier = Modifier.weight(1f).testTag("drill_new_round_button"),
                            )
                        }
                    }
                }
            }
        } else if (item != null && item.isRecall) {
            RecallItemCard(
                item = item,
                revealed = state.recallRevealed,
                readMoreTarget = state.readMoreTarget,
                onReveal = onRevealRecall,
                onGrade = onGradeRecall,
                onOpenReadMore = onOpenReadMore,
                modifier = Modifier.padding(innerPadding),
            )
        } else if (item != null && part != null) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(innerPadding)
                    .padding(horizontal = 16.dp, vertical = 14.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                // Problem Stem (collapsible when > 160 chars so keypad & scratch pads stay in view)
                val isLongStem = remember(item.id, item.stem) { item.stem.trim().length > 160 }
                val stemExpanded = !isLongStem || !state.stemCollapsed
                Surface(
                    shape = MaterialTheme.shapes.large,
                    color = MaterialTheme.colorScheme.surfaceContainerLow,
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Column(
                        modifier = Modifier.padding(18.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            Text(
                                text = item.title.ifBlank { item.section.ifBlank { item.tier?.label ?: "Problem ${state.itemIndex + 1}" } },
                                style = MaterialTheme.typography.titleMedium,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                                modifier = Modifier.weight(1f),
                            )
                            if (item.isFreshNumbers) {
                                StatusPill("Fresh", extras.goodContainer, extras.good)
                            }
                            if (isLongStem) {
                                Surface(
                                    onClick = onToggleStemCollapsed,
                                    shape = CircleShape,
                                    color = MaterialTheme.colorScheme.surfaceContainerHigh,
                                    modifier = Modifier.testTag("drill_stem_toggle_button"),
                                ) {
                                    Text(
                                        text = if (stemExpanded) "Hide problem" else "Show problem",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MaterialTheme.colorScheme.primary,
                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                                    )
                                }
                            }
                        }
                        if (!stemExpanded) {
                            Text(
                                text = item.stem.replace(Regex("\\s+"), " ").trim(),
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                            )
                        }
                        AnimatedVisibility(visible = stemExpanded) {
                            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                MarkdownArticleView(markdown = item.stem, fontSizeSp = 16f, useSerif = false)
                                if (item.given.isNotBlank()) {
                                    TextButton(
                                        onClick = onToggleGiven,
                                        contentPadding = PaddingValues(0.dp),
                                    ) {
                                        Text(if (state.showGiven) "Hide given" else "Show given")
                                    }
                                    AnimatedVisibility(visible = state.showGiven) {
                                        Surface(
                                            color = MaterialTheme.colorScheme.surfaceContainerHigh,
                                            shape = MaterialTheme.shapes.small,
                                            modifier = Modifier.fillMaxWidth(),
                                        ) {
                                            MarkdownArticleView(
                                                markdown = item.given.replace(Regex(";\\s+"), "\n\n"),
                                                fontSizeSp = 14.5f,
                                                useSerif = false,
                                                modifier = Modifier.padding(12.dp),
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }
                }

                // Current Part Ask
                Text(
                    text = markdownInline(part.ask, accent, codeBg),
                    style = MaterialTheme.typography.titleSmall,
                    color = MaterialTheme.colorScheme.primary,
                )

                // Scratch Pads (with visual fractions & direct cursor placement)
                state.scratchPads.forEach { pad ->
                    val isActive = state.activeTarget == DrillTarget.Scratch(pad.id)
                    val evalVal = remember(pad.math) {
                        val s = pad.math.toEvalString()
                        if (s.isBlank()) Double.NaN else DrillMathEngine.evaluateKeypad(s)
                    }
                    Column(
                        modifier = Modifier.fillMaxWidth(),
                        verticalArrangement = Arrangement.spacedBy(4.dp),
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                            ) {
                                Text(
                                    text = "Scratch",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                )
                                if (evalVal.isFinite()) {
                                    Text(
                                        text = "= ${DrillMathEngine.formatNumber(evalVal)}",
                                        style = QBankTheme.mono.statValue,
                                        color = MaterialTheme.colorScheme.primary,
                                    )
                                }
                            }
                            IconButton(
                                onClick = { onRemoveScratch(pad.id) },
                                modifier = Modifier.size(32.dp),
                            ) {
                                Icon(Icons.Rounded.Close, contentDescription = "Remove scratch pad", modifier = Modifier.size(16.dp))
                            }
                        }
                        MathExpressionField(
                            state = pad.math,
                            isActive = isActive,
                            placeholder = "Scratch…",
                            borderColor = if (isActive) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outlineVariant,
                            containerColor = MaterialTheme.colorScheme.surfaceContainer,
                            onSelectAndMoveCursor = { cursor ->
                                onSetCursor(DrillTarget.Scratch(pad.id), cursor)
                            },
                            modifier = Modifier.testTag("drill_scratch_box_${pad.id}"),
                        )
                    }
                }

                // Answer Input Boxes (visual stacked fractions + tap-anywhere cursor)
                state.fields.forEachIndexed { idx, field ->
                    val isActive = state.activeTarget == DrillTarget.Answer(idx)
                    val borderCol = when {
                        field.gradeResult == DrillGradeResult.OK -> extras.good
                        field.gradeResult == DrillGradeResult.WRONG_UNIT -> extras.warn
                        field.gradeResult == DrillGradeResult.INCORRECT -> extras.bad
                        isActive -> MaterialTheme.colorScheme.primary
                        else -> MaterialTheme.colorScheme.outlineVariant
                    }
                    Column(
                        modifier = Modifier.fillMaxWidth(),
                        verticalArrangement = Arrangement.spacedBy(4.dp),
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable(enabled = !field.locked) {
                                    onSelectTarget(DrillTarget.Answer(idx))
                                }
                                .padding(horizontal = 4.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            Text(
                                text = buildAnnotatedString { appendTex(field.label); append(" =") },
                                style = QBankTheme.mono.expressionMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                            )
                            if (field.unit.isNotBlank()) {
                                StatusPill(
                                    text = field.unit,
                                    containerColor = MaterialTheme.colorScheme.surfaceContainerHigh,
                                    contentColor = MaterialTheme.colorScheme.onSurfaceVariant,
                                )
                            }
                        }
                        MathExpressionField(
                            state = field.math,
                            isActive = isActive,
                            locked = field.locked,
                            placeholder = "Enter answer…",
                            borderColor = borderCol,
                            containerColor = MaterialTheme.colorScheme.surfaceContainerLow,
                            unit = "",
                            onSelectAndMoveCursor = { cursor ->
                                onSetCursor(DrillTarget.Answer(idx), cursor)
                            },
                            modifier = Modifier.testTag("drill_answer_box_$idx"),
                        )
                    }
                }

                // Action Row: Check / Hint / Reveal / Next
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    if (!state.partSolved) {
                        QBankButton(
                            text = "Check",
                            onClick = onCheck,
                            variant = QBankButtonVariant.Primary,
                            modifier = Modifier.weight(1.3f).testTag("drill_check_button"),
                        )
                        QBankButton(
                            text = "Hint",
                            leadingIcon = Icons.Outlined.Lightbulb,
                            onClick = onToggleHint,
                            variant = QBankButtonVariant.Secondary,
                            modifier = Modifier.weight(0.95f).testTag("drill_hint_button"),
                        )
                        if (state.triesOnPart >= 1) {
                            TextButton(
                                onClick = onReveal,
                                modifier = Modifier.heightIn(min = 48.dp).testTag("drill_reveal_button"),
                            ) { Text("Reveal") }
                        }
                    } else {
                        QBankButton(
                            text = if (state.partIndex < item.parts.lastIndex) "Next Part"
                            else if (state.itemIndex < state.items.lastIndex) "Next Problem"
                            else "Finish Drill",
                            onClick = onNextStep,
                            variant = QBankButtonVariant.Primary,
                            modifier = Modifier.fillMaxWidth().testTag("drill_next_step_button"),
                        )
                    }
                }

                // Hint Banner
                AnimatedVisibility(visible = state.showHint && part.hint.isNotBlank()) {
                    Surface(
                        color = extras.infoContainer,
                        shape = MaterialTheme.shapes.medium,
                        modifier = Modifier.fillMaxWidth(),
                    ) {
                        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                            Text("Hint", style = MaterialTheme.typography.labelMedium, color = accent)
                            MarkdownArticleView(markdown = part.hint, fontSizeSp = 14.5f, useSerif = false)
                        }
                    }
                }

                // Feedback & Worked Solution Banner
                state.feedback?.let { fb ->
                    val (bg, fg) = when (fb.tone) {
                        "good" -> extras.goodContainer to extras.good
                        "warn" -> extras.warnContainer to extras.warn
                        else -> extras.badContainer to extras.bad
                    }
                    Surface(
                        color = bg,
                        shape = MaterialTheme.shapes.medium,
                        modifier = Modifier.fillMaxWidth(),
                    ) {
                        Column(
                            modifier = Modifier.padding(14.dp),
                            verticalArrangement = Arrangement.spacedBy(6.dp),
                        ) {
                            Text(fb.title, style = MaterialTheme.typography.titleSmall, color = fg)
                            if (fb.detail.isNotBlank()) {
                                Text(fb.detail, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurface)
                            }
                            if (fb.work.isNotBlank()) {
                                HorizontalDivider(color = fg.copy(alpha = 0.25f))
                                MarkdownArticleView(markdown = fb.work, fontSizeSp = 14.5f, useSerif = false)
                            }
                        }
                    }
                }

                // Phase 10b: Read more button (hidden when no matching reading pack)
                state.readMoreTarget?.let { target ->
                    ReadMoreButton(
                        target = target,
                        onClick = { onOpenReadMore(target) },
                    )
                }

                Spacer(Modifier.height(16.dp))
            }
        }
    }
}

@Composable
private fun ReadMoreButton(
    target: ReadMore.Target,
    onClick: () -> Unit,
) {
    TextButton(
        onClick = onClick,
        modifier = Modifier
            .heightIn(min = 48.dp)
            .testTag("drill_read_more_button"),
    ) {
        Icon(
            imageVector = Icons.AutoMirrored.Outlined.MenuBook,
            contentDescription = null,
            modifier = Modifier.size(18.dp),
        )
        Spacer(Modifier.width(6.dp))
        Text(
            text = "Read more · ${target.note.title}",
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
        )
    }
}

/** A "formulas from memory" or term card: think of the answer, reveal it, then say whether you knew it. */
@Composable
private fun RecallItemCard(
    item: InstantiatedDrillItem,
    revealed: Boolean,
    readMoreTarget: ReadMore.Target?,
    onReveal: () -> Unit,
    onGrade: (Boolean) -> Unit,
    onOpenReadMore: (ReadMore.Target) -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 16.dp, vertical = 14.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Surface(
            shape = MaterialTheme.shapes.large,
            color = MaterialTheme.colorScheme.surfaceContainerLow,
            modifier = Modifier.fillMaxWidth(),
        ) {
            Column(modifier = Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                if (item.section.isNotBlank()) {
                    Text(item.section.uppercase(), style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary)
                }
                MarkdownArticleView(markdown = item.stem, fontSizeSp = 18f, useSerif = false)
            }
        }
        if (!revealed) {
            QBankButton(
                text = "Show answer",
                onClick = onReveal,
                variant = QBankButtonVariant.Primary,
                modifier = Modifier.fillMaxWidth().testTag("drill_recall_show"),
            )
        } else {
            Surface(
                shape = MaterialTheme.shapes.large,
                color = QBankTheme.extras.infoContainer,
                modifier = Modifier.fillMaxWidth(),
            ) {
                MarkdownArticleView(
                    markdown = item.reveal,
                    fontSizeSp = 16f,
                    useSerif = false,
                    modifier = Modifier.padding(18.dp),
                )
            }
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.fillMaxWidth()) {
                QBankButton(
                    text = "Not yet",
                    onClick = { onGrade(false) },
                    variant = QBankButtonVariant.Secondary,
                    modifier = Modifier.weight(1f).testTag("drill_recall_not_yet"),
                )
                QBankButton(
                    text = "I knew it",
                    onClick = { onGrade(true) },
                    variant = QBankButtonVariant.Primary,
                    modifier = Modifier.weight(1f).testTag("drill_recall_knew"),
                )
            }
        }
        readMoreTarget?.let { target ->
            ReadMoreButton(
                target = target,
                onClick = { onOpenReadMore(target) },
            )
        }
    }
}
