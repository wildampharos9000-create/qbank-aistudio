package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.ExpandLess
import androidx.compose.material.icons.rounded.ExpandMore
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import com.example.domain.FiledUnder
import com.example.domain.QuestionCard
import com.example.domain.Taxonomy
import com.example.domain.TopicNode
import com.example.ui.components.FiledUnderPicker
import com.example.ui.theme.QBankDefaults
import com.example.ui.theme.QBankTheme

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun CardEditorBottomSheet(
    card: QuestionCard,
    outline: Taxonomy.Outline,
    topicTree: List<TopicNode>,
    onDismiss: () -> Unit,
    onSave: (String, Map<String, String>) -> Unit,
    onRevert: (String) -> Unit,
) {
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    val extras = QBankTheme.extras

    var q by remember(card.id) { mutableStateOf(card.q) }
    var a by remember(card.id) { mutableStateOf(card.choices["A"].orEmpty()) }
    var b by remember(card.id) { mutableStateOf(card.choices["B"].orEmpty()) }
    var c by remember(card.id) { mutableStateOf(card.choices["C"].orEmpty()) }
    var d by remember(card.id) { mutableStateOf(card.choices["D"].orEmpty()) }
    var answer by remember(card.id) { mutableStateOf(card.answer) }
    var answerText by remember(card.id) { mutableStateOf(card.answerText) }
    var filing by remember(card.id) {
        mutableStateOf(
            FiledUnder.FilingValue(
                subjectArea = card.subjectArea,
                topic = card.topic,
                subtopic = card.subtopic,
                subsubtopics = Taxonomy.splitSubsubtopics(card.subsubtopic),
            ),
        )
    }
    var rawType by remember(card.id) { mutableStateOf(card.type.trim()) }
    var notes by remember(card.id) { mutableStateOf(card.myNotes) }
    var statusOption by remember(card.id) { mutableStateOf(FiledUnder.CardStatusOption.fromRawStatus(card.status)) }
    var basis by remember(card.id) { mutableStateOf(card.basis) }
    var correction by remember(card.id) { mutableStateOf(card.correction) }
    var flag by remember(card.id) { mutableStateOf(card.flag) }
    var source by remember(card.id) { mutableStateOf(card.source) }
    var verificationExpanded by remember(card.id) { mutableStateOf(false) }

    val selectedTypeOpt = FiledUnder.CardTypeOption.fromRawType(rawType)
    val hasAnyChoice = a.isNotBlank() || b.isNotBlank() || c.isNotBlank() || d.isNotBlank()
    val isNonMcqType = selectedTypeOpt == FiledUnder.CardTypeOption.PROBLEM ||
        selectedTypeOpt == FiledUnder.CardTypeOption.IDENTIFICATION
    val filledVerificationFields = listOf(basis, correction, flag, source).count { it.isNotBlank() }

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState,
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
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text("Edit card", style = MaterialTheme.typography.titleLarge)
                if (card.edited) {
                    TextButton(
                        onClick = {
                            onRevert(card.id)
                            onDismiss()
                        },
                    ) { Text("Undo edits") }
                }
            }
            OutlinedTextField(value = q, onValueChange = { q = it }, label = { Text("Question") }, modifier = Modifier.fillMaxWidth(), minLines = 3)

            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Text(
                    text = "CARD TYPE",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp),
                ) {
                    FiledUnder.CardTypeOption.entries.forEach { opt ->
                        FilterChip(
                            selected = selectedTypeOpt == opt,
                            onClick = { rawType = opt.storedValue },
                            label = { Text(opt.shortLabel) },
                            shape = QBankTheme.shapes.pill,
                            colors = QBankDefaults.filterChipColors(),
                            modifier = Modifier.testTag("editor_type_${opt.queryKey}"),
                        )
                    }
                    FilterChip(
                        selected = rawType.isBlank(),
                        onClick = { rawType = "" },
                        label = { Text("Not set") },
                        shape = QBankTheme.shapes.pill,
                        colors = QBankDefaults.filterChipColors(),
                        modifier = Modifier.testTag("editor_type_none"),
                    )
                }
                if (isNonMcqType && hasAnyChoice) {
                    Text(
                        text = "Choices stay hidden during study for ${selectedTypeOpt.shortLabel} cards (or clear them below).",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(
                    text = "CHOICES",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
                if (hasAnyChoice) {
                    TextButton(
                        onClick = {
                            a = ""
                            b = ""
                            c = ""
                            d = ""
                        },
                        modifier = Modifier.testTag("editor_clear_choices_button"),
                    ) { Text("Clear choices") }
                }
            }
            OutlinedTextField(value = a, onValueChange = { a = it }, label = { Text("A") }, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(value = b, onValueChange = { b = it }, label = { Text("B") }, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(value = c, onValueChange = { c = it }, label = { Text("C") }, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(value = d, onValueChange = { d = it }, label = { Text("D") }, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(value = answer, onValueChange = { answer = it.uppercase().take(1) }, label = { Text("Answer (A–D)") }, singleLine = true, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(
                value = answerText,
                onValueChange = { answerText = it },
                label = { Text("Answer text (problem / direct)") },
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("editor_answer_text_input"),
                minLines = 2,
            )

            FiledUnderPicker(
                value = filing,
                outline = outline,
                topicTree = topicTree,
                onValueChange = { filing = it },
            )

            OutlinedTextField(value = notes, onValueChange = { notes = it }, label = { Text("Notes") }, modifier = Modifier.fillMaxWidth(), minLines = 2)

            // Collapsible Verification & source section (5 workbook fields for apply_card_edits.py)
            Surface(
                shape = MaterialTheme.shapes.medium,
                color = MaterialTheme.colorScheme.surfaceContainer,
                border = BorderStroke(1.dp, extras.glassBorder),
                modifier = Modifier.fillMaxWidth(),
            ) {
                Column(modifier = Modifier.fillMaxWidth()) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(MaterialTheme.shapes.medium)
                            .clickable { verificationExpanded = !verificationExpanded }
                            .heightIn(min = 52.dp)
                            .padding(horizontal = 14.dp, vertical = 10.dp)
                            .testTag("editor_verification_section_toggle"),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "Verification & source",
                                style = MaterialTheme.typography.titleSmall,
                                color = MaterialTheme.colorScheme.onSurface,
                            )
                            Text(
                                text = if (filledVerificationFields > 0) {
                                    "${statusOption.label} · $filledVerificationFields field${if (filledVerificationFields == 1) "" else "s"} filled"
                                } else {
                                    "${statusOption.label} · basis, correction, problem note, source"
                                },
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                            )
                        }
                        Icon(
                            imageVector = if (verificationExpanded) Icons.Rounded.ExpandLess else Icons.Rounded.ExpandMore,
                            contentDescription = if (verificationExpanded) "Collapse verification and source" else "Expand verification and source",
                            tint = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }

                    AnimatedVisibility(visible = verificationExpanded) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(start = 14.dp, end = 14.dp, bottom = 14.dp),
                            verticalArrangement = Arrangement.spacedBy(10.dp),
                        ) {
                            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                Text(
                                    text = "STATUS",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                )
                                FlowRow(
                                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                                    verticalArrangement = Arrangement.spacedBy(6.dp),
                                ) {
                                    FiledUnder.CardStatusOption.entries.forEach { opt ->
                                        FilterChip(
                                            selected = statusOption == opt,
                                            onClick = { statusOption = opt },
                                            label = { Text(opt.label) },
                                            shape = QBankTheme.shapes.pill,
                                            colors = QBankDefaults.filterChipColors(),
                                            modifier = Modifier.testTag("editor_status_${opt.key}"),
                                        )
                                    }
                                }
                            }

                            OutlinedTextField(
                                value = basis,
                                onValueChange = { basis = it },
                                label = { Text("Basis") },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("editor_basis_input"),
                                minLines = 2,
                            )
                            OutlinedTextField(
                                value = correction,
                                onValueChange = { correction = it },
                                label = { Text("Correction") },
                                placeholder = { Text("Shown as a warning under the answer") },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("editor_correction_input"),
                                minLines = 2,
                            )
                            OutlinedTextField(
                                value = flag,
                                onValueChange = { flag = it },
                                label = { Text("Problem note") },
                                placeholder = { Text("What is wrong with the source, if anything") },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("editor_flag_input"),
                                minLines = 2,
                            )
                            OutlinedTextField(
                                value = source,
                                onValueChange = { source = it },
                                label = { Text("Source") },
                                singleLine = true,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("editor_source_input"),
                            )
                        }
                    }
                }
            }

            Button(
                onClick = {
                    onSave(
                        card.id,
                        mapOf(
                            "q" to q.trim(),
                            "A" to a.trim(),
                            "B" to b.trim(),
                            "C" to c.trim(),
                            "D" to d.trim(),
                            "answer" to answer.trim(),
                            "answerText" to answerText.trim(),
                            "subjectArea" to filing.subjectArea.trim(),
                            "topic" to filing.topic.trim(),
                            "subtopic" to filing.subtopic.trim(),
                            "subsubtopic" to filing.subsubtopicJoined,
                            "type" to rawType.trim(),
                            "myNotes" to notes.trim(),
                            "status" to statusOption.storedValue,
                            "basis" to basis.trim(),
                            "correction" to correction.trim(),
                            "flag" to flag.trim(),
                            "source" to source.trim(),
                        ),
                    )
                    onDismiss()
                },
                modifier = Modifier.fillMaxWidth().heightIn(min = 50.dp).testTag("editor_save_button"),
                shape = CircleShape,
            ) {
                Text("Save")
            }
        }
    }
}
