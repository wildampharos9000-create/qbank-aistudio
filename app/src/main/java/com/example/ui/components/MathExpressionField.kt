package com.example.ui.components

import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.domain.DrillMathEngine
import com.example.domain.MathCursor
import com.example.domain.MathExpressionState
import com.example.domain.MathNode
import com.example.domain.SlotStep
import com.example.ui.theme.QBankTheme

/**
 * Interactive visual math expression field supporting:
 * - Stacked (and nested) visual fractions (`a / b`)
 * - Direct tap-anywhere cursor placement between any tokens AND inside numerator/denominator slots
 * - Live evaluated numeric preview (`≈ ...`) for compound expressions
 */
@Composable
fun MathExpressionField(
    state: MathExpressionState,
    isActive: Boolean,
    locked: Boolean = false,
    placeholder: String = "Tap to enter equation or number",
    borderColor: Color = if (isActive) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outlineVariant,
    containerColor: Color = if (isActive) MaterialTheme.colorScheme.surface else MaterialTheme.colorScheme.surfaceContainer,
    unit: String = "",
    onSelectAndMoveCursor: (MathCursor) -> Unit,
    modifier: Modifier = Modifier,
) {
    val scrollState = rememberScrollState()
    val evalStr = remember(state.nodes) { state.toEvalString() }
    val evalVal = remember(evalStr) {
        if (evalStr.isBlank()) Double.NaN else DrillMathEngine.evaluateKeypad(evalStr)
    }
    val showPreview = remember(state.nodes, evalVal) {
        evalVal.isFinite() && state.isStructurallyComplex()
    }

    val caretAlpha = if (isActive && !locked) {
        val infinite = rememberInfiniteTransition(label = "math_caret_blink")
        val a by infinite.animateFloat(
            initialValue = 1f,
            targetValue = 0.15f,
            animationSpec = infiniteRepeatable(
                animation = tween(durationMillis = 520),
                repeatMode = RepeatMode.Reverse,
            ),
            label = "caret_alpha",
        )
        a
    } else {
        0f
    }

    Surface(
        shape = MaterialTheme.shapes.medium,
        color = containerColor,
        border = BorderStroke(if (isActive) 1.5.dp else 1.dp, borderColor),
        modifier = modifier
            .fillMaxWidth()
            .clickable(
                enabled = !locked,
                interactionSource = remember { MutableInteractionSource() },
                indication = null,
            ) {
                onSelectAndMoveCursor(MathCursor(emptyList(), state.nodes.size))
            },
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp, vertical = 10.dp),
            verticalArrangement = Arrangement.spacedBy(4.dp),
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = 38.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .horizontalScroll(scrollState),
                    contentAlignment = Alignment.CenterStart,
                ) {
                    if (state.isEmpty && !isActive) {
                        Text(
                            text = placeholder,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.65f),
                        )
                    } else {
                        MathSlotRow(
                            nodes = state.nodes,
                            slotPath = emptyList(),
                            activeCursor = if (isActive && !locked) state.cursor else null,
                            caretAlpha = caretAlpha,
                            fontSize = 19.sp,
                            locked = locked,
                            onTapCursor = onSelectAndMoveCursor,
                        )
                    }
                }

                if (unit.isNotBlank()) {
                    Text(
                        text = unit,
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
            }

            if (showPreview) {
                Text(
                    text = "≈ ${DrillMathEngine.formatNumber(evalVal)}",
                    style = QBankTheme.mono.statValue.copy(fontSize = 12.sp),
                    color = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.testTag("math_field_preview"),
                )
            }
        }
    }
}

@Composable
private fun MathSlotRow(
    nodes: List<MathNode>,
    slotPath: List<SlotStep>,
    activeCursor: MathCursor?,
    caretAlpha: Float,
    fontSize: TextUnit,
    locked: Boolean,
    onTapCursor: (MathCursor) -> Unit,
) {
    val isThisSlotActive = activeCursor != null && activeCursor.path == slotPath
    val caretColor = MaterialTheme.colorScheme.primary
    val textColor = MaterialTheme.colorScheme.onSurface
    val nestedSize = (fontSize.value * 0.84f).coerceAtLeast(13f).sp

    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier
            .defaultMinSize(minWidth = if (slotPath.isNotEmpty()) 28.dp else 16.dp, minHeight = 28.dp)
            .clickable(
                enabled = !locked,
                interactionSource = remember { MutableInteractionSource() },
                indication = null,
            ) {
                onTapCursor(MathCursor(slotPath, nodes.size))
            },
    ) {
        if (nodes.isEmpty()) {
            if (isThisSlotActive) {
                CaretBar(color = caretColor, alpha = caretAlpha, heightDp = (fontSize.value * 1.15f).dp)
            }
            if (slotPath.isNotEmpty()) {
                // Visual placeholder box inside an empty fraction slot
                Box(
                    modifier = Modifier
                        .padding(horizontal = 4.dp, vertical = 2.dp)
                        .sizeBox(width = 18.dp, height = 18.dp)
                        .clip(RoundedCornerShape(4.dp))
                        .background(
                            if (isThisSlotActive) {
                                MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.65f)
                            } else {
                                MaterialTheme.colorScheme.surfaceContainerHighest.copy(alpha = 0.7f)
                            },
                        ),
                )
            }
        } else {
            // Leading tap target before index 0
            SlotTapGap(
                showCaret = isThisSlotActive && activeCursor?.index == 0,
                caretColor = caretColor,
                caretAlpha = caretAlpha,
                heightDp = (fontSize.value * 1.15f),
                enabled = !locked,
                onClick = { onTapCursor(MathCursor(slotPath, 0)) },
            )

            nodes.forEachIndexed { idx, node ->
                when (node) {
                    is MathNode.Token -> {
                        val display = formatDisplayToken(node.text)
                        val isSuperscript = node.text == "^2"
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.clickable(
                                enabled = !locked,
                                interactionSource = remember { MutableInteractionSource() },
                                indication = null,
                            ) {
                                // Tapping directly on a token places the cursor immediately after it
                                onTapCursor(MathCursor(slotPath, idx + 1))
                            },
                        ) {
                            Text(
                                text = display,
                                style = QBankTheme.mono.keypadDigit.copy(
                                    fontSize = if (isSuperscript) (fontSize.value * 0.76f).sp else fontSize,
                                    fontWeight = FontWeight.Medium,
                                ),
                                color = if (node.text in setOf("+", "−", "×", "÷", "^")) {
                                    MaterialTheme.colorScheme.primary
                                } else {
                                    textColor
                                },
                                modifier = Modifier.padding(horizontal = 0.5.dp),
                            )
                        }
                    }

                    is MathNode.Fraction -> {
                        val numPath = slotPath + SlotStep(idx, inDenominator = false)
                        val denPath = slotPath + SlotStep(idx, inDenominator = true)
                        val isNumFocused = activeCursor?.path == numPath
                        val isDenFocused = activeCursor?.path == denPath

                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            modifier = Modifier
                                .padding(horizontal = 4.dp, vertical = 2.dp)
                                .width(IntrinsicSize.Max),
                        ) {
                            Box(
                                contentAlignment = Alignment.Center,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .widthIn(min = 26.dp)
                                    .clip(RoundedCornerShape(6.dp))
                                    .background(
                                        if (isNumFocused) {
                                            MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.42f)
                                        } else {
                                            Color.Transparent
                                        },
                                    )
                                    .clickable(enabled = !locked) {
                                        onTapCursor(MathCursor(numPath, node.num.size))
                                    }
                                    .padding(horizontal = 4.dp, vertical = 2.dp),
                            ) {
                                MathSlotRow(
                                    nodes = node.num,
                                    slotPath = numPath,
                                    activeCursor = activeCursor,
                                    caretAlpha = caretAlpha,
                                    fontSize = nestedSize,
                                    locked = locked,
                                    onTapCursor = onTapCursor,
                                )
                            }

                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(1.75.dp)
                                    .background(MaterialTheme.colorScheme.onSurface.copy(alpha = 0.85f)),
                            )

                            Box(
                                contentAlignment = Alignment.Center,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .widthIn(min = 26.dp)
                                    .clip(RoundedCornerShape(6.dp))
                                    .background(
                                        if (isDenFocused) {
                                            MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.42f)
                                        } else {
                                            Color.Transparent
                                        },
                                    )
                                    .clickable(enabled = !locked) {
                                        onTapCursor(MathCursor(denPath, node.den.size))
                                    }
                                    .padding(horizontal = 4.dp, vertical = 2.dp),
                            ) {
                                MathSlotRow(
                                    nodes = node.den,
                                    slotPath = denPath,
                                    activeCursor = activeCursor,
                                    caretAlpha = caretAlpha,
                                    fontSize = nestedSize,
                                    locked = locked,
                                    onTapCursor = onTapCursor,
                                )
                            }
                        }
                    }
                }

                // Tappable insertion gap immediately after this node
                SlotTapGap(
                    showCaret = isThisSlotActive && activeCursor?.index == idx + 1,
                    caretColor = caretColor,
                    caretAlpha = caretAlpha,
                    heightDp = (fontSize.value * 1.15f),
                    enabled = !locked,
                    onClick = { onTapCursor(MathCursor(slotPath, idx + 1)) },
                )
            }
        }
    }
}

@Composable
private fun SlotTapGap(
    showCaret: Boolean,
    caretColor: Color,
    caretAlpha: Float,
    heightDp: Float,
    enabled: Boolean,
    onClick: () -> Unit,
) {
    Box(
        contentAlignment = Alignment.Center,
        modifier = Modifier
            .widthIn(min = if (showCaret) 4.dp else 3.dp)
            .height((heightDp + 6f).dp)
            .clickable(
                enabled = enabled,
                interactionSource = remember { MutableInteractionSource() },
                indication = null,
                onClick = onClick,
            ),
    ) {
        if (showCaret) {
            CaretBar(color = caretColor, alpha = caretAlpha, heightDp = heightDp.dp)
        }
    }
}

@Composable
private fun CaretBar(
    color: Color,
    alpha: Float,
    heightDp: androidx.compose.ui.unit.Dp,
) {
    Box(
        modifier = Modifier
            .width(2.dp)
            .height(heightDp)
            .alpha(alpha)
            .background(color, RoundedCornerShape(1.dp)),
    )
}

private fun Modifier.sizeBox(width: androidx.compose.ui.unit.Dp, height: androidx.compose.ui.unit.Dp): Modifier =
    this.width(width).height(height)

private fun formatDisplayToken(token: String): String = when (token) {
    "^2" -> "²"
    "E" -> "×10^"
    else -> token
}
