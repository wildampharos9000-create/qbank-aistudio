package com.example.ui.screens

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.AutoAwesome
import androidx.compose.material.icons.outlined.Delete
import androidx.compose.material.icons.outlined.Description
import androidx.compose.material.icons.outlined.History
import androidx.compose.material.icons.outlined.Image
import androidx.compose.material.icons.outlined.PictureAsPdf
import androidx.compose.material.icons.outlined.Restore
import androidx.compose.material.icons.outlined.UploadFile
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.domain.DrillPack
import com.example.domain.LectureDrillAiEngine
import com.example.domain.LectureDrillPref
import com.example.domain.LectureDrillSource
import com.example.domain.LectureDrillVersion
import com.example.ui.components.QBankButton
import com.example.ui.components.QBankButtonVariant
import com.example.ui.components.SectionHeader
import com.example.ui.components.StatusPill
import com.example.ui.theme.QBankTheme
import com.example.viewmodel.LectureDrillAiUiState
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LectureDrillModifySheet(
    basePack: DrillPack?,
    drillKey: String,
    defaultSubject: String,
    sources: List<LectureDrillSource>,
    aiState: LectureDrillAiUiState,
    onAttachFiles: (String, List<Uri>) -> Unit,
    onToggleSource: (String, Boolean) -> Unit,
    onDeleteSource: (LectureDrillSource) -> Unit,
    onGenerate: (useBasePack: Boolean, subjectHint: String, prompt: String) -> Unit,
    onClearError: () -> Unit,
    onDismiss: () -> Unit,
) {
    val extras = QBankTheme.extras
    var useBasePack by remember(drillKey) { mutableStateOf(basePack != null) }
    var subjectText by remember(drillKey) { mutableStateOf(basePack?.subject?.ifBlank { defaultSubject } ?: defaultSubject) }
    var userEditedPrompt by remember(drillKey) { mutableStateOf(false) }
    var promptText by remember(drillKey) {
        mutableStateOf(
            if (basePack != null) {
                LectureDrillAiEngine.defaultModifyPrompt(basePack.title, basePack.subject, true)
            } else {
                LectureDrillAiEngine.defaultCustomPrompt(defaultSubject)
            },
        )
    }

    LaunchedEffect(useBasePack) {
        if (!userEditedPrompt) {
            promptText = if (basePack != null) {
                LectureDrillAiEngine.defaultModifyPrompt(basePack.title, basePack.subject, useBasePack)
            } else {
                LectureDrillAiEngine.defaultCustomPrompt(subjectText)
            }
        }
    }

    val filePickerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.OpenMultipleDocuments(),
    ) { uris ->
        if (uris.isNotEmpty()) {
            onClearError()
            onAttachFiles(drillKey, uris)
        }
    }

    val baseFileName = remember(basePack) {
        basePack?.let { pack ->
            val raw = pack.title.trim().ifBlank { pack.id }
            if (raw.endsWith(".md", ignoreCase = true)) raw else "$raw.md"
        } ?: ""
    }
    val enabledUploadsCount = sources.count { it.enabled }
    val willSaveAsCustom = !useBasePack || basePack == null

    ModalBottomSheet(
        onDismissRequest = { if (!aiState.isGenerating) onDismiss() },
        sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true),
        containerColor = MaterialTheme.colorScheme.surfaceContainerLow,
        shape = QBankTheme.shapes.bottomSheet,
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp)
                .padding(bottom = 32.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp),
        ) {
            // Header
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                    Text(
                        text = if (basePack != null) "Modify lecture drill" else "Create custom lecture drill",
                        style = MaterialTheme.typography.titleLarge,
                    )
                    if (basePack != null) {
                        Text(
                            text = basePack.title,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                        )
                    }
                }
                StatusPill(
                    text = if (willSaveAsCustom) "Custom drill" else "Updates drill",
                    containerColor = if (willSaveAsCustom) MaterialTheme.colorScheme.secondaryContainer else MaterialTheme.colorScheme.primaryContainer,
                    contentColor = if (willSaveAsCustom) MaterialTheme.colorScheme.onSecondaryContainer else MaterialTheme.colorScheme.onPrimaryContainer,
                )
            }

            // Grounded notice
            Surface(
                shape = MaterialTheme.shapes.medium,
                color = extras.infoContainer,
                modifier = Modifier.fillMaxWidth(),
            ) {
                Text(
                    text = if (basePack != null) {
                        "Built on this reading pack. Upload files to extend it, or toggle off the base pack for a custom drill."
                    } else {
                        "Upload notes, slides, PDFs, or images to generate a custom drill."
                    },
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurface,
                    modifier = Modifier.padding(14.dp),
                )
            }

            // Upload button
            FilledTonalButton(
                onClick = { filePickerLauncher.launch(arrayOf("*/*")) },
                enabled = !aiState.isGenerating,
                shape = CircleShape,
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = 48.dp)
                    .testTag("lecture_drill_upload_button"),
            ) {
                Icon(Icons.Outlined.UploadFile, contentDescription = null, modifier = Modifier.size(18.dp))
                Spacer(Modifier.width(8.dp))
                Text("Upload files")
            }

            // Sources sent to Gemini
            SectionHeader(title = "Sources")
            Surface(
                shape = MaterialTheme.shapes.large,
                color = MaterialTheme.colorScheme.surfaceContainer,
                border = BorderStroke(1.dp, extras.glassBorder),
                modifier = Modifier.fillMaxWidth(),
            ) {
                Column(modifier = Modifier.fillMaxWidth()) {
                    if (basePack != null) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 14.dp, vertical = 10.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(10.dp),
                        ) {
                            Icon(
                                imageVector = Icons.Outlined.Description,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(20.dp),
                            )
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = baseFileName,
                                    style = MaterialTheme.typography.titleSmall,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis,
                                )
                                Text(
                                    text = if (useBasePack) {
                                        "Base pack · included"
                                    } else {
                                        "Excluded · saves as custom drill"
                                    },
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                )
                            }
                            Switch(
                                checked = useBasePack,
                                onCheckedChange = {
                                    onClearError()
                                    useBasePack = it
                                },
                                enabled = !aiState.isGenerating,
                                modifier = Modifier.testTag("lecture_drill_base_toggle"),
                            )
                        }
                        if (sources.isNotEmpty()) {
                            HorizontalDivider(
                                modifier = Modifier.padding(horizontal = 14.dp),
                                color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f),
                            )
                        }
                    }

                    if (sources.isEmpty()) {
                        Text(
                            text = "No files attached.",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.padding(14.dp),
                        )
                    } else {
                        sources.forEachIndexed { idx, src ->
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 14.dp, vertical = 8.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                            ) {
                                Icon(
                                    imageVector = sourceFileIcon(src.mimeType, src.displayName),
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                    modifier = Modifier.size(20.dp),
                                )
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = src.displayName,
                                        style = MaterialTheme.typography.bodyMedium,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis,
                                    )
                                    Text(
                                        text = formatByteSize(src.sizeBytes),
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    )
                                }
                                Switch(
                                    checked = src.enabled,
                                    onCheckedChange = {
                                        onClearError()
                                        onToggleSource(src.id, it)
                                    },
                                    enabled = !aiState.isGenerating,
                                    modifier = Modifier.testTag("lecture_source_toggle_${src.id}"),
                                )
                                IconButton(
                                    onClick = { onDeleteSource(src) },
                                    enabled = !aiState.isGenerating,
                                    modifier = Modifier.size(40.dp),
                                ) {
                                    Icon(
                                        imageVector = Icons.Outlined.Delete,
                                        contentDescription = "Remove ${src.displayName}",
                                        tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                        modifier = Modifier.size(18.dp),
                                    )
                                }
                            }
                            if (idx < sources.lastIndex) {
                                HorizontalDivider(
                                    modifier = Modifier.padding(horizontal = 14.dp),
                                    color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.4f),
                                )
                            }
                        }
                    }
                }
            }

            if (basePack == null) {
                OutlinedTextField(
                    value = subjectText,
                    onValueChange = { subjectText = it },
                    label = { Text("Subject (optional)") },
                    singleLine = true,
                    enabled = !aiState.isGenerating,
                    modifier = Modifier.fillMaxWidth(),
                )
            }

            // Editable preconstructed prompt
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                SectionHeader(title = "Prompt")
                TextButton(
                    onClick = {
                        userEditedPrompt = false
                        promptText = if (basePack != null) {
                            LectureDrillAiEngine.defaultModifyPrompt(basePack.title, basePack.subject, useBasePack)
                        } else {
                            LectureDrillAiEngine.defaultCustomPrompt(subjectText)
                        }
                    },
                    enabled = !aiState.isGenerating,
                ) {
                    Text("Reset")
                }
            }
            OutlinedTextField(
                value = promptText,
                onValueChange = {
                    promptText = it
                    userEditedPrompt = true
                },
                enabled = !aiState.isGenerating,
                minLines = 5,
                maxLines = 10,
                textStyle = MaterialTheme.typography.bodySmall,
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("lecture_drill_prompt_field"),
            )

            // Live generation status / error
            if (aiState.isGenerating) {
                Surface(
                    shape = MaterialTheme.shapes.medium,
                    color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.55f),
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Row(
                        modifier = Modifier.padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                    ) {
                        CircularProgressIndicator(modifier = Modifier.size(20.dp), strokeWidth = 2.5.dp)
                        Text(
                            text = aiState.statusMessage.ifBlank { "Generating drill…" },
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onPrimaryContainer,
                        )
                    }
                }
            }
            aiState.errorMessage?.let { err ->
                Surface(
                    shape = MaterialTheme.shapes.medium,
                    color = extras.badContainer,
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Text(
                        text = err,
                        style = MaterialTheme.typography.bodySmall,
                        color = extras.bad,
                        modifier = Modifier.padding(14.dp),
                    )
                }
            }

            // Send CTA
            QBankButton(
                text = when {
                    aiState.isGenerating -> "Generating…"
                    willSaveAsCustom -> "Generate custom drill"
                    else -> "Generate"
                },
                leadingIcon = Icons.Outlined.AutoAwesome,
                onClick = { onGenerate(useBasePack, subjectText, promptText) },
                enabled = !aiState.isGenerating && enabledUploadsCount > 0,
                variant = QBankButtonVariant.Primary,
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("lecture_drill_generate_button"),
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LectureDrillHistorySheet(
    basePack: DrillPack,
    sources: List<LectureDrillSource>,
    versions: List<LectureDrillVersion>,
    pref: LectureDrillPref?,
    aiState: LectureDrillAiUiState,
    onSavePreferences: (useBasePack: Boolean, sourceToggles: Map<String, Boolean>, prompt: String) -> Unit,
    onActivateVersion: (String) -> Unit,
    onRevertToBase: () -> Unit,
    onClearError: () -> Unit,
    onDismiss: () -> Unit,
) {
    val extras = QBankTheme.extras
    val activeVersion = remember(versions, pref) {
        pref?.activeVersionId?.let { vid -> versions.firstOrNull { it.versionId == vid } }
            ?: versions.firstOrNull { it.isActive }
    }
    var useBasePack by remember(basePack.id, pref) {
        mutableStateOf(pref?.useBasePack ?: true)
    }
    val sourceToggles = remember(basePack.id, sources) {
        mutableStateMapOf<String, Boolean>().apply {
            sources.forEach { src ->
                val defaultOn = if (activeVersion != null) {
                    src.id in activeVersion.enabledSourceIds
                } else {
                    false
                }
                put(src.id, defaultOn)
            }
        }
    }
    val enabledIds = sources.filter { sourceToggles[it.id] == true }.map { it.id }
    val predictedAction = remember(useBasePack, enabledIds, versions) {
        LectureDrillAiEngine.resolveHistoryPreferenceAction(useBasePack, enabledIds, versions)
    }
    val baseFileName = remember(basePack) {
        val raw = basePack.title.trim().ifBlank { basePack.id }
        if (raw.endsWith(".md", ignoreCase = true)) raw else "$raw.md"
    }
    val sourcesById = remember(sources) { sources.associateBy { it.id } }
    val dateFmt = remember { SimpleDateFormat("MMM d, h:mm a", Locale.getDefault()) }

    ModalBottomSheet(
        onDismissRequest = { if (!aiState.isGenerating) onDismiss() },
        sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true),
        containerColor = MaterialTheme.colorScheme.surfaceContainerLow,
        shape = QBankTheme.shapes.bottomSheet,
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp)
                .padding(bottom = 32.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp),
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                Icon(Icons.Outlined.History, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                Column(modifier = Modifier.weight(1f)) {
                    Text("Version history", style = MaterialTheme.typography.titleLarge)
                    Text(
                        text = basePack.title,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                }
            }

            // Source Toggles card
            SectionHeader(title = "Active sources")
            Surface(
                shape = MaterialTheme.shapes.large,
                color = MaterialTheme.colorScheme.surfaceContainer,
                border = BorderStroke(1.dp, extras.glassBorder),
                modifier = Modifier.fillMaxWidth(),
            ) {
                Column(modifier = Modifier.fillMaxWidth()) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 14.dp, vertical = 10.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.Description,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(20.dp),
                        )
                        Column(modifier = Modifier.weight(1f)) {
                            Text(baseFileName, style = MaterialTheme.typography.titleSmall, maxLines = 1, overflow = TextOverflow.Ellipsis)
                            Text(
                                text = "Base reading pack",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                            )
                        }
                        Switch(
                            checked = useBasePack,
                            onCheckedChange = {
                                onClearError()
                                useBasePack = it
                            },
                            enabled = !aiState.isGenerating,
                            modifier = Modifier.testTag("history_base_toggle"),
                        )
                    }
                    sources.forEach { src ->
                        HorizontalDivider(
                            modifier = Modifier.padding(horizontal = 14.dp),
                            color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.45f),
                        )
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 14.dp, vertical = 10.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(10.dp),
                        ) {
                            Icon(
                                imageVector = sourceFileIcon(src.mimeType, src.displayName),
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.size(20.dp),
                            )
                            Column(modifier = Modifier.weight(1f)) {
                                Text(src.displayName, style = MaterialTheme.typography.bodyMedium, maxLines = 1, overflow = TextOverflow.Ellipsis)
                                Text(
                                    text = formatByteSize(src.sizeBytes),
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                )
                            }
                            Switch(
                                checked = sourceToggles[src.id] == true,
                                onCheckedChange = {
                                    onClearError()
                                    sourceToggles[src.id] = it
                                },
                                enabled = !aiState.isGenerating,
                                modifier = Modifier.testTag("history_source_toggle_${src.id}"),
                            )
                        }
                    }
                }
            }

            // Clear action summary
            val actionHint = when (predictedAction) {
                is LectureDrillAiEngine.HistoryPreferenceAction.NoSourcesEnabled ->
                    "Enable the base pack or an uploaded file."
                is LectureDrillAiEngine.HistoryPreferenceAction.RevertToBase ->
                    "Reverts to the base reading pack."
                is LectureDrillAiEngine.HistoryPreferenceAction.RestoreCachedVersion ->
                    "Restores saved version for these sources."
                is LectureDrillAiEngine.HistoryPreferenceAction.GenerateModified ->
                    "Generates a new version for these sources."
                is LectureDrillAiEngine.HistoryPreferenceAction.GenerateCustomStandalone ->
                    "Generates a standalone custom drill."
            }
            Text(
                text = actionHint,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )

            if (aiState.isGenerating) {
                Surface(
                    shape = MaterialTheme.shapes.medium,
                    color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.55f),
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Row(
                        modifier = Modifier.padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                    ) {
                        CircularProgressIndicator(modifier = Modifier.size(20.dp), strokeWidth = 2.5.dp)
                        Text(
                            text = aiState.statusMessage.ifBlank { "Updating with Gemini…" },
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onPrimaryContainer,
                        )
                    }
                }
            }
            aiState.errorMessage?.let { err ->
                Surface(
                    shape = MaterialTheme.shapes.medium,
                    color = extras.badContainer,
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Text(
                        text = err,
                        style = MaterialTheme.typography.bodySmall,
                        color = extras.bad,
                        modifier = Modifier.padding(14.dp),
                    )
                }
            }

            QBankButton(
                text = if (aiState.isGenerating) "Applying…" else "Apply",
                onClick = {
                    val prompt = activeVersion?.promptUsed?.takeIf { it.isNotBlank() && useBasePack }
                        ?: LectureDrillAiEngine.defaultModifyPrompt(basePack.title, basePack.subject, useBasePack)
                    onSavePreferences(useBasePack, sourceToggles.toMap(), prompt)
                },
                enabled = !aiState.isGenerating && predictedAction !is LectureDrillAiEngine.HistoryPreferenceAction.NoSourcesEnabled,
                variant = QBankButtonVariant.Primary,
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("history_save_preferences_button"),
            )

            // Version list
            SectionHeader(title = "Saved versions (${versions.size})")
            Surface(
                shape = MaterialTheme.shapes.large,
                color = MaterialTheme.colorScheme.surfaceContainer,
                border = BorderStroke(1.dp, extras.glassBorder),
                modifier = Modifier.fillMaxWidth(),
            ) {
                Column(modifier = Modifier.fillMaxWidth()) {
                    // Base unedited entry
                    val isBaseActive = activeVersion == null
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable(enabled = !isBaseActive && !aiState.isGenerating) { onRevertToBase() }
                            .padding(horizontal = 14.dp, vertical = 12.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                    ) {
                        Icon(
                            imageVector = if (isBaseActive) Icons.Rounded.CheckCircle else Icons.Outlined.Restore,
                            contentDescription = null,
                            tint = if (isBaseActive) extras.good else MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.size(20.dp),
                        )
                        Column(modifier = Modifier.weight(1f)) {
                            Text("Base reading pack", style = MaterialTheme.typography.titleSmall)
                            Text(baseFileName, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                        if (isBaseActive) {
                            StatusPill("Active", extras.goodContainer, extras.good)
                        }
                    }

                    versions.sortedByDescending { it.createdAt }.forEach { ver ->
                        HorizontalDivider(
                            modifier = Modifier.padding(horizontal = 14.dp),
                            color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.45f),
                        )
                        val isVerActive = activeVersion?.versionId == ver.versionId
                        val srcNames = ver.enabledSourceIds.mapNotNull { sourcesById[it]?.displayName }
                        val summary = if (srcNames.isNotEmpty()) {
                            "Base + ${srcNames.joinToString(", ")}"
                        } else {
                            "Base + ${ver.enabledSourceIds.size} uploaded file(s)"
                        }
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable(enabled = !isVerActive && !aiState.isGenerating) {
                                    onActivateVersion(ver.versionId)
                                }
                                .padding(horizontal = 14.dp, vertical = 12.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(10.dp),
                        ) {
                            Icon(
                                imageVector = if (isVerActive) Icons.Rounded.CheckCircle else Icons.Outlined.AutoAwesome,
                                contentDescription = null,
                                tint = if (isVerActive) extras.good else MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(20.dp),
                            )
                            Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                                Text(
                                    text = dateFmt.format(Date(ver.createdAt)),
                                    style = MaterialTheme.typography.titleSmall,
                                )
                                Text(
                                    text = summary,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    maxLines = 2,
                                    overflow = TextOverflow.Ellipsis,
                                )
                            }
                            if (isVerActive) {
                                StatusPill("Active", extras.goodContainer, extras.good)
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun RenameCustomLectureDrillDialog(
    initialTitle: String,
    isNewFromGemini: Boolean,
    onConfirm: (String) -> Unit,
    onDismiss: () -> Unit,
) {
    var title by remember(initialTitle) { mutableStateOf(initialTitle) }
    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Text(if (isNewFromGemini) "Custom drill ready" else "Rename drill")
        },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                if (isNewFromGemini) {
                    Text(
                        text = "Edit the suggested title or keep it.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
                OutlinedTextField(
                    value = title,
                    onValueChange = { title = it },
                    label = { Text("Title") },
                    singleLine = true,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("custom_lecture_title_input"),
                )
            }
        },
        confirmButton = {
            TextButton(
                onClick = { onConfirm(title.trim().ifBlank { initialTitle }) },
                enabled = title.isNotBlank(),
                modifier = Modifier.testTag("custom_lecture_title_save"),
            ) {
                Text("Save")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text(if (isNewFromGemini) "Keep" else "Cancel")
            }
        },
    )
}

private fun sourceFileIcon(mimeType: String, name: String) = when {
    mimeType.startsWith("image/") || name.endsWith(".png", true) || name.endsWith(".jpg", true) || name.endsWith(".jpeg", true) || name.endsWith(".webp", true) ->
        Icons.Outlined.Image
    mimeType == "application/pdf" || name.endsWith(".pdf", true) ->
        Icons.Outlined.PictureAsPdf
    else -> Icons.Outlined.Description
}

private fun formatByteSize(bytes: Long): String = when {
    bytes <= 0L -> "Attached file"
    bytes < 1024L -> "$bytes B"
    bytes < 1024L * 1024L -> "${bytes / 1024L} KB"
    else -> String.format(Locale.US, "%.1f MB", bytes / (1024.0 * 1024.0))
}
