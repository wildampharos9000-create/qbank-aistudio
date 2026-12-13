package com.example.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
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
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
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

private val FN_ROW_PRIMARY: List<PadKey> = listOf(
    PadKey("a/b", "FRAC", KeyKind.PRIMARY),
    PadKey("sin°", "sin(", KeyKind.FN),
    PadKey("cos°", "cos(", KeyKind.FN),
    PadKey("tan°", "tan(", KeyKind.FN),
    PadKey("ln", "ln(", KeyKind.FN),
)

private val FN_ROW_SECOND: List<PadKey> = listOf(
    PadKey("a/b", "FRAC", KeyKind.PRIMARY),
    PadKey("sin⁻¹", "sin⁻¹(", KeyKind.FN),
    PadKey("cos⁻¹", "cos⁻¹(", KeyKind.FN),
    PadKey("tan⁻¹", "tan⁻¹(", KeyKind.FN),
    PadKey("eˣ", "exp(", KeyKind.FN),
)

private val ROW2_PRIMARY: List<PadKey> = listOf(
    PadKey("(", "(", KeyKind.FN),
    PadKey(")", ")", KeyKind.FN),
    PadKey("x²", "^2", KeyKind.FN),
    PadKey("xʸ", "^", KeyKind.FN),
    PadKey("√", "√(", KeyKind.FN),
)

private val ROW2_SECOND: List<PadKey> = listOf(
    PadKey("log", "log(", KeyKind.FN),
    PadKey("10ˣ", "10^(", KeyKind.FN),
    PadKey("|x|", "abs(", KeyKind.FN),
    PadKey("ⁿ√", "^(1/", KeyKind.FN),
    PadKey("e", "e", KeyKind.FN),
)

private val BASE_NUM_ROWS: List<List<PadKey>> = listOf(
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
    highlightNegative: Boolean = false,
    modifier: Modifier = Modifier,
) {
    val haptic = LocalHapticFeedback.current
    var secondMode by remember { mutableStateOf(false) }

    val rows = remember(secondMode) {
        listOf(
            if (secondMode) FN_ROW_SECOND else FN_ROW_PRIMARY,
            if (secondMode) ROW2_SECOND else ROW2_PRIMARY,
        ) + BASE_NUM_ROWS
    }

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
            // Utility strip: 2nd toggle, + Scratch, caret left/right, Next box, Hide
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(6.dp),
            ) {
                StripChip(
                    label = "2nd",
                    selected = secondMode,
                    modifier = Modifier.weight(0.85f).testTag("keypad_2nd"),
                ) {
                    haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                    secondMode = !secondMode
                }
                StripChip(
                    label = "+ Scratch",
                    modifier = Modifier.weight(1.2f).testTag("keypad_add_scratch"),
                ) {
                    haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                    onAddScratch()
                }
                StripChip(
                    label = "‹",
                    modifier = Modifier.weight(0.65f).testTag("keypad_caret_left"),
                ) {
                    onMoveCaret(-1)
                }
                StripChip(
                    label = "›",
                    modifier = Modifier.weight(0.65f).testTag("keypad_caret_right"),
                ) {
                    onMoveCaret(1)
                }
                StripChip(
                    label = "Next",
                    modifier = Modifier.weight(0.9f).testTag("keypad_next_box"),
                ) {
                    onNextBox()
                }
                StripChip(
                    label = "Hide",
                    modifier = Modifier.weight(0.8f).testTag("keypad_hide"),
                ) {
                    onHide()
                }
            }

            // 6x5 Scientific Engineering Keypad with stacked fraction (`a/b`) & 2nd shift
            rows.forEach { row ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                ) {
                    row.forEach { key ->
                        val isNegAccent = highlightNegative && key.token == "-"
                        val (bg, fg) = when {
                            isNegAccent -> MaterialTheme.colorScheme.tertiaryContainer to MaterialTheme.colorScheme.onTertiaryContainer
                            key.kind == KeyKind.NUM -> MaterialTheme.colorScheme.surfaceContainerLowest to MaterialTheme.colorScheme.onSurface
                            key.kind == KeyKind.OP -> MaterialTheme.colorScheme.primaryContainer to MaterialTheme.colorScheme.onPrimaryContainer
                            key.kind == KeyKind.FN -> MaterialTheme.colorScheme.surfaceContainerHigh to MaterialTheme.colorScheme.onSurfaceVariant
                            key.kind == KeyKind.ACTION -> MaterialTheme.colorScheme.errorContainer to MaterialTheme.colorScheme.onErrorContainer
                            else -> MaterialTheme.colorScheme.secondaryContainer to MaterialTheme.colorScheme.onSecondaryContainer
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
                                    style = if (key.kind == KeyKind.FN || key.kind == KeyKind.PRIMARY) {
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
    selected: Boolean = false,
    modifier: Modifier = Modifier,
    onClick: () -> Unit,
) {
    Surface(
        onClick = onClick,
        modifier = modifier.heightIn(min = 38.dp),
        shape = QBankTheme.shapes.keypadChip,
        color = if (selected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surfaceContainerHigh,
        contentColor = if (selected) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurface,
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
