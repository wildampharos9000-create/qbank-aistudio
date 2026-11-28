package com.example.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import com.example.ui.theme.QBankTheme

private enum class KeyKind { NUM, OP, FN, ACTION, PRIMARY }

private data class PadKey(
    val label: String,
    val token: String,
    val kind: KeyKind = KeyKind.NUM,
    val weight: Float = 1f,
)

private val SCIENTIFIC_ROWS: List<List<PadKey>> = listOf(
    listOf(
        PadKey("sin°", "sin(", KeyKind.FN),
        PadKey("cos°", "cos(", KeyKind.FN),
        PadKey("tan°", "tan(", KeyKind.FN),
        PadKey("log", "log(", KeyKind.FN),
        PadKey("ln", "ln(", KeyKind.FN),
    ),
    listOf(
        PadKey("(", "(", KeyKind.FN),
        PadKey(")", ")", KeyKind.FN),
        PadKey("x²", "^2", KeyKind.FN),
        PadKey("xʸ", "^", KeyKind.FN),
        PadKey("√", "√(", KeyKind.FN),
    ),
    listOf(
        PadKey("7", "7"),
        PadKey("8", "8"),
        PadKey("9", "9"),
        PadKey("÷", "÷", KeyKind.OP),
        PadKey("⌫", "BKSP", KeyKind.ACTION),
    ),
    listOf(
        PadKey("4", "4"),
        PadKey("5", "5"),
        PadKey("6", "6"),
        PadKey("×", "×", KeyKind.OP),
        PadKey("AC", "AC", KeyKind.ACTION),
    ),
    listOf(
        PadKey("1", "1"),
        PadKey("2", "2"),
        PadKey("3", "3"),
        PadKey("−", "−", KeyKind.OP),
        PadKey("Ans", "ANS", KeyKind.FN),
    ),
    listOf(
        PadKey("0", "0"),
        PadKey(".", "."),
        PadKey("×10ⁿ", "E", KeyKind.FN),
        PadKey("+", "+", KeyKind.OP),
        PadKey("π", "π", KeyKind.FN),
    ),
)

@Composable
fun ScientificKeypad(
    onKey: (String) -> Unit,
    onMoveCaret: (Int) -> Unit,
    onAddScratch: () -> Unit,
    onNextBox: () -> Unit,
    onHide: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val haptic = LocalHapticFeedback.current
    Surface(
        modifier = modifier.fillMaxWidth(),
        color = MaterialTheme.colorScheme.surfaceContainer,
        shape = QBankTheme.shapes.dockTop,
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .navigationBarsPadding()
                .padding(horizontal = 10.dp, vertical = 10.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp),
        ) {
            // Utility strip: + Scratch, caret left/right, Next box, Hide
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(6.dp),
            ) {
                StripChip("+ Scratch", Modifier.weight(1.3f).testTag("keypad_add_scratch")) {
                    haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                    onAddScratch()
                }
                StripChip("‹", Modifier.weight(0.75f).testTag("keypad_caret_left")) {
                    onMoveCaret(-1)
                }
                StripChip("›", Modifier.weight(0.75f).testTag("keypad_caret_right")) {
                    onMoveCaret(1)
                }
                StripChip("Next box", Modifier.weight(1.2f).testTag("keypad_next_box")) {
                    onNextBox()
                }
                StripChip("Hide", Modifier.weight(0.95f).testTag("keypad_hide")) {
                    onHide()
                }
            }

            // 6x5 Scientific Engineering Keypad
            SCIENTIFIC_ROWS.forEach { row ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                ) {
                    row.forEach { key ->
                        val (bg, fg) = when (key.kind) {
                            KeyKind.NUM -> MaterialTheme.colorScheme.surfaceContainerLowest to MaterialTheme.colorScheme.onSurface
                            KeyKind.OP -> MaterialTheme.colorScheme.primaryContainer to MaterialTheme.colorScheme.onPrimaryContainer
                            KeyKind.FN -> MaterialTheme.colorScheme.surfaceContainerHigh to MaterialTheme.colorScheme.onSurfaceVariant
                            KeyKind.ACTION -> MaterialTheme.colorScheme.errorContainer to MaterialTheme.colorScheme.onErrorContainer
                            KeyKind.PRIMARY -> MaterialTheme.colorScheme.primary to MaterialTheme.colorScheme.onPrimary
                        }
                        Surface(
                            onClick = {
                                haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                                onKey(key.token)
                            },
                            modifier = Modifier
                                .weight(key.weight)
                                .height(46.dp)
                                .testTag("keypad_key_${key.token}"),
                            shape = QBankTheme.shapes.keypadKey,
                            color = bg,
                            contentColor = fg,
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Text(
                                    text = key.label,
                                    style = if (key.kind == KeyKind.FN) {
                                        QBankTheme.mono.keypadFn
                                    } else {
                                        QBankTheme.mono.keypadDigit
                                    },
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun StripChip(
    label: String,
    modifier: Modifier = Modifier,
    onClick: () -> Unit,
) {
    Surface(
        onClick = onClick,
        modifier = modifier.heightIn(min = 38.dp),
        shape = QBankTheme.shapes.keypadChip,
        color = MaterialTheme.colorScheme.surfaceContainerHigh,
        contentColor = MaterialTheme.colorScheme.onSurface,
    ) {
        Box(
            modifier = Modifier.padding(horizontal = 6.dp, vertical = 8.dp),
            contentAlignment = Alignment.Center,
        ) {
            Text(
                text = label,
                style = MaterialTheme.typography.labelMedium,
                maxLines = 1,
            )
        }
    }
}
