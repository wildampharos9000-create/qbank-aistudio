package com.example.ui.screens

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
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedTextField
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
    var cardType by remember(card.id) { mutableStateOf(FiledUnder.CardTypeOption.fromCard(card)) }
    var notes by remember(card.id) { mutableStateOf(card.myNotes) }
    val hasAnyChoice = a.isNotBlank() || b.isNotBlank() || c.isNotBlank() || d.isNotBlank()
    val isNonMcqType = cardType == FiledUnder.CardTypeOption.PROBLEM || cardType == FiledUnder.CardTypeOption.IDENTIFICATION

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
                            selected = cardType == opt,
                            onClick = { cardType = opt },
                            label = { Text(opt.shortLabel) },
                            shape = QBankTheme.shapes.pill,
                            colors = QBankDefaults.filterChipColors(),
                            modifier = Modifier.testTag("editor_type_${opt.queryKey}"),
                        )
                    }
                }
                if (isNonMcqType && hasAnyChoice) {
                    Text(
                        text = "Choices stay hidden during study for ${cardType.shortLabel} cards (or clear them below).",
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
                            "type" to cardType.storedValue,
                            "myNotes" to notes.trim(),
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
