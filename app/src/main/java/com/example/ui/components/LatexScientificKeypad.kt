package com.example.ui.components

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.Backspace
import androidx.compose.material.icons.automirrored.rounded.KeyboardArrowLeft
import androidx.compose.material.icons.automirrored.rounded.KeyboardArrowRight
import androidx.compose.material.icons.automirrored.rounded.KeyboardTab
import androidx.compose.material.icons.outlined.ContentCopy
import androidx.compose.material.icons.outlined.Functions
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.KeyboardHide
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilledTonalButton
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
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.role
import androidx.compose.ui.semantics.selected
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.TextRange
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.domain.ConstantInsertMode
import com.example.domain.LatexEditState
import com.example.domain.LatexKeyCategory
import com.example.domain.LatexKeyKind
import com.example.domain.LatexKeySpec
import com.example.domain.LatexKeypadEngine
import com.example.ui.theme.QBankDefaults
import com.example.ui.theme.QBankTheme

/**
 * Custom Jetpack Compose scientific keypad tailored for Mechanical Engineering LaTeX input.
 *
 * Supports four tabbed banks — Numbers & Fractions (`123`), Calculus & Engineering Operators (`Ops`),
 * Greek Alphabet (`αβγ`), and ME Physical Constants (`Const`, toggleable between symbolic LaTeX
 * and SI/English values with units) — along with smart cursor placement inside `{}`, placeholder
 * jumping, LaTeX-aware backspace, optional `$...$` inline delimiter wrapping, and live rendered
 * equation preview via [texAnnotated].
 */
@Composable
fun LatexScientificKeypad(
    value: TextFieldValue,
    onValueChange: (TextFieldValue) -> Unit,
    modifier: Modifier = Modifier,
    showPreviewBar: Boolean = true,
    showInlineMathAction: Boolean = false,
    applyNavigationBarsPadding: Boolean = true,
    onHide: (() -> Unit)? = null,
) {
    val applyEdit: ((LatexEditState) -> LatexEditState) -> Unit = { transform ->
        val current = LatexEditState(
            text = value.text,
            selectionStart = value.selection.start,
            selectionEnd = value.selection.end,
        )
        val updated = transform(current)
        onValueChange(
            value.copy(
                text = updated.text,
                selection = TextRange(updated.selectionStart, updated.selectionEnd),
            ),
        )
    }

    LatexScientificKeypad(
        previewLatex = value.text,
        onInsertKey = { key -> applyEdit { LatexKeypadEngine.insert(it, key) } },
        onBackspace = { applyEdit { LatexKeypadEngine.backspace(it) } },
        onClear = { applyEdit { LatexKeypadEngine.clear() } },
        onMoveCaret = { delta -> applyEdit { LatexKeypadEngine.moveCaret(it, delta) } },
        onNextPlaceholder = { applyEdit { LatexKeypadEngine.jumpNextPlaceholder(it) } },
        onWrapInlineMath = if (showInlineMathAction) {
            { applyEdit { LatexKeypadEngine.insertInlineMathDelimiters(it) } }
        } else {
            null
        },
        onHide = onHide,
        showPreviewBar = showPreviewBar,
        applyNavigationBarsPadding = applyNavigationBarsPadding,
        modifier = modifier,
    )
}

/**
 * Callback-driven core implementation of [LatexScientificKeypad] for screens managing
 * custom expression state outside [TextFieldValue].
 */
@Composable
fun LatexScientificKeypad(
    previewLatex: String,
    onInsertKey: (LatexKeySpec) -> Unit,
    onBackspace: () -> Unit,
    onClear: () -> Unit,
    onMoveCaret: (Int) -> Unit,
    onNextPlaceholder: () -> Unit,
    modifier: Modifier = Modifier,
    onWrapInlineMath: (() -> Unit)? = null,
    onHide: (() -> Unit)? = null,
    showPreviewBar: Boolean = true,
    applyNavigationBarsPadding: Boolean = true,
) {
    val haptic = LocalHapticFeedback.current
    val extras = QBankTheme.extras
    var activeCategory by rememberSaveable { mutableStateOf(LatexKeyCategory.BASIC) }
    var constantMode by rememberSaveable { mutableStateOf(ConstantInsertMode.SYMBOL) }
    val rows = remember(activeCategory, constantMode) {
        LatexKeypadEngine.rowsFor(activeCategory, constantMode)
    }

    Surface(
        modifier = modifier
            .fillMaxWidth()
            .testTag("latex_scientific_keypad"),
        color = MaterialTheme.colorScheme.surfaceContainer,
        shape = QBankTheme.shapes.dockTop,
        border = BorderStroke(1.dp, extras.glassBorder),
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .then(if (applyNavigationBarsPadding) Modifier.navigationBarsPadding() else Modifier)
                .padding(horizontal = 10.dp, vertical = 10.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            // Optional live rendered preview bar
            AnimatedVisibility(
                visible = showPreviewBar && previewLatex.isNotBlank(),
                enter = expandVertically(spring(dampingRatio = 0.8f, stiffness = 420f)) + fadeIn(),
                exit = shrinkVertically(spring(dampingRatio = 0.85f, stiffness = 420f)) + fadeOut(),
            ) {
                LatexLivePreviewStrip(
                    latex = previewLatex,
                    modifier = Modifier.testTag("latex_keypad_preview"),
                )
            }

            // Category tab bar (123 | Ops | αβγ | Const)
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                LatexKeyCategory.entries.forEach { category ->
                    val isSelected = activeCategory == category
                    val containerColor by animateColorAsState(
                        targetValue = if (isSelected) {
                            MaterialTheme.colorScheme.primary
                        } else {
                            MaterialTheme.colorScheme.surfaceContainerHigh
                        },
                        animationSpec = spring(dampingRatio = 0.75f, stiffness = 460f),
                        label = "latex_tab_bg",
                    )
                    val contentColor by animateColorAsState(
                        targetValue = if (isSelected) {
                            MaterialTheme.colorScheme.onPrimary
                        } else {
                            MaterialTheme.colorScheme.onSurfaceVariant
                        },
                        animationSpec = spring(dampingRatio = 0.75f, stiffness = 460f),
                        label = "latex_tab_fg",
                    )
                    Surface(
                        onClick = {
                            haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                            activeCategory = category
                        },
                        shape = QBankTheme.shapes.pill,
                        color = containerColor,
                        contentColor = contentColor,
                        modifier = Modifier
                            .weight(1f)
                            .heightIn(min = 48.dp)
                            .semantics {
                                selected = isSelected
                                role = Role.Tab
                                contentDescription = category.contentDescription
                            }
                            .testTag("latex_tab_${category.name.lowercase()}"),
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Text(
                                text = category.label,
                                style = MaterialTheme.typography.labelLarge,
                                maxLines = 1,
                            )
                        }
                    }
                }
            }

            // Utility strip: caret left/right, jump placeholder, optional $...$, backspace, clear, hide
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                UtilityActionChip(
                    onClick = {
                        haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                        onMoveCaret(-1)
                    },
                    contentDescription = stringResource(R.string.cd_latex_caret_left),
                    modifier = Modifier
                        .weight(0.85f)
                        .testTag("latex_caret_left"),
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Rounded.KeyboardArrowLeft,
                        contentDescription = null,
                        modifier = Modifier.size(20.dp),
                    )
                }
                UtilityActionChip(
                    onClick = {
                        haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                        onMoveCaret(1)
                    },
                    contentDescription = stringResource(R.string.cd_latex_caret_right),
                    modifier = Modifier
                        .weight(0.85f)
                        .testTag("latex_caret_right"),
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Rounded.KeyboardArrowRight,
                        contentDescription = null,
                        modifier = Modifier.size(20.dp),
                    )
                }
                UtilityActionChip(
                    onClick = {
                        haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                        onNextPlaceholder()
                    },
                    contentDescription = stringResource(R.string.cd_latex_next_slot),
                    modifier = Modifier
                        .weight(1.15f)
                        .testTag("latex_next_slot"),
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Rounded.KeyboardTab,
                        contentDescription = null,
                        modifier = Modifier.size(16.dp),
                    )
                    Spacer(Modifier.width(3.dp))
                    Text("{ }", style = QBankTheme.mono.statValue, maxLines = 1)
                }
                if (onWrapInlineMath != null) {
                    UtilityActionChip(
                        onClick = {
                            haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                            onWrapInlineMath()
                        },
                        contentDescription = stringResource(R.string.cd_latex_inline_math),
                        containerColor = MaterialTheme.colorScheme.secondaryContainer,
                        contentColor = MaterialTheme.colorScheme.onSecondaryContainer,
                        modifier = Modifier
                            .weight(0.95f)
                            .testTag("latex_wrap_inline"),
                    ) {
                        Text("$…$", style = QBankTheme.mono.statValue, maxLines = 1)
                    }
                }
                UtilityActionChip(
                    onClick = {
                        haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                        onBackspace()
                    },
                    contentDescription = stringResource(R.string.cd_latex_backspace),
                    containerColor = MaterialTheme.colorScheme.errorContainer,
                    contentColor = MaterialTheme.colorScheme.onErrorContainer,
                    modifier = Modifier
                        .weight(1f)
                        .testTag("latex_backspace"),
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Rounded.Backspace,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp),
                    )
                }
                UtilityActionChip(
                    onClick = {
                        haptic.performHapticFeedback(HapticFeedbackType.LongPress)
                        onClear()
                    },
                    contentDescription = stringResource(R.string.cd_latex_clear),
                    containerColor = MaterialTheme.colorScheme.errorContainer,
                    contentColor = MaterialTheme.colorScheme.onErrorContainer,
                    modifier = Modifier
                        .weight(0.85f)
                        .testTag("latex_clear"),
                ) {
                    Text("AC", style = MaterialTheme.typography.labelMedium, maxLines = 1)
                }
                if (onHide != null) {
                    UtilityActionChip(
                        onClick = onHide,
                        contentDescription = stringResource(R.string.cd_latex_hide),
                        modifier = Modifier
                            .weight(0.85f)
                            .testTag("latex_hide"),
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.KeyboardHide,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp),
                        )
                    }
                }
            }

            // Constant insertion mode toggle (Symbol vs Value) shown only on the Const tab
            AnimatedVisibility(
                visible = activeCategory == LatexKeyCategory.CONSTANTS,
                enter = expandVertically(spring(dampingRatio = 0.8f, stiffness = 420f)) + fadeIn(),
                exit = shrinkVertically(spring(dampingRatio = 0.85f, stiffness = 420f)) + fadeOut(),
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Text(
                        text = stringResource(R.string.latex_const_insert_as),
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                    ConstantInsertMode.entries.forEach { mode ->
                        val active = constantMode == mode
                        Surface(
                            onClick = {
                                haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                                constantMode = mode
                            },
                            shape = QBankTheme.shapes.pill,
                            color = if (active) {
                                MaterialTheme.colorScheme.primaryContainer
                            } else {
                                MaterialTheme.colorScheme.surfaceContainerHigh
                            },
                            contentColor = if (active) {
                                MaterialTheme.colorScheme.onPrimaryContainer
                            } else {
                                MaterialTheme.colorScheme.onSurfaceVariant
                            },
                            modifier = Modifier
                                .weight(1f)
                                .heightIn(min = 48.dp)
                                .testTag("latex_const_mode_${mode.name.lowercase()}"),
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Text(
                                    text = if (mode == ConstantInsertMode.SYMBOL) {
                                        stringResource(R.string.latex_const_mode_symbol)
                                    } else {
                                        stringResource(R.string.latex_const_mode_value)
                                    },
                                    style = MaterialTheme.typography.labelMedium,
                                    maxLines = 1,
                                )
                            }
                        }
                    }
                }
            }

            // Key grid with spring-damped category switching
            AnimatedContent(
                targetState = activeCategory to rows,
                transitionSpec = {
                    fadeIn(spring(dampingRatio = Spring.DampingRatioNoBouncy, stiffness = Spring.StiffnessMediumLow)) togetherWith
                        fadeOut(spring(dampingRatio = Spring.DampingRatioNoBouncy, stiffness = Spring.StiffnessMedium))
                },
                label = "latex_keypad_rows",
            ) { (category, keyRows) ->
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(6.dp),
                ) {
                    keyRows.forEach { row ->
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(6.dp),
                        ) {
                            row.forEach { key ->
                                LatexKeyCap(
                                    spec = key,
                                    isConstantTile = category == LatexKeyCategory.CONSTANTS,
                                    onClick = {
                                        haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                                        onInsertKey(key)
                                    },
                                    modifier = Modifier.weight(key.weight),
                                )
                            }
                            // Pad incomplete trailing rows in Constants grid so tiles keep uniform width
                            if (category == LatexKeyCategory.CONSTANTS && row.size < 3) {
                                repeat(3 - row.size) {
                                    Spacer(Modifier.weight(1f))
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun LatexLivePreviewStrip(
    latex: String,
    modifier: Modifier = Modifier,
) {
    val accent = MaterialTheme.colorScheme.primary
    val codeBg = MaterialTheme.colorScheme.surfaceContainerHighest
    val rendered = remember(latex, accent, codeBg) {
        if ('$' in latex) markdownInline(latex, accent, codeBg) else texAnnotated(latex)
    }

    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.small,
        color = MaterialTheme.colorScheme.surfaceContainerLowest,
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            Text(
                text = "PREVIEW",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.primary,
            )
            Box(
                modifier = Modifier
                    .weight(1f)
                    .horizontalScroll(rememberScrollState()),
            ) {
                Text(
                    text = rendered,
                    style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.Medium),
                    color = MaterialTheme.colorScheme.onSurface,
                    softWrap = false,
                    maxLines = 1,
                )
            }
        }
    }
}

@Composable
private fun LatexKeyCap(
    spec: LatexKeySpec,
    isConstantTile: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val interactionSource = remember { MutableInteractionSource() }
    val pressed by interactionSource.collectIsPressedAsState()
    val scale by animateFloatAsState(
        targetValue = if (pressed) 0.94f else 1f,
        animationSpec = spring(dampingRatio = 0.65f, stiffness = 520f),
        label = "latex_key_scale",
    )

    val (bg, fg) = when (spec.kind) {
        LatexKeyKind.DIGIT -> MaterialTheme.colorScheme.surfaceContainerLowest to MaterialTheme.colorScheme.onSurface
        LatexKeyKind.OPERATOR -> MaterialTheme.colorScheme.primaryContainer to MaterialTheme.colorScheme.onPrimaryContainer
        LatexKeyKind.FUNCTION -> MaterialTheme.colorScheme.surfaceContainerHigh to MaterialTheme.colorScheme.onSurfaceVariant
        LatexKeyKind.GREEK -> MaterialTheme.colorScheme.surfaceContainerHigh to MaterialTheme.colorScheme.onSurface
        LatexKeyKind.CONSTANT -> MaterialTheme.colorScheme.secondaryContainer to MaterialTheme.colorScheme.onSecondaryContainer
        LatexKeyKind.ACTION -> MaterialTheme.colorScheme.errorContainer to MaterialTheme.colorScheme.onErrorContainer
        LatexKeyKind.PRIMARY -> MaterialTheme.colorScheme.primary to MaterialTheme.colorScheme.onPrimary
    }

    Surface(
        onClick = onClick,
        interactionSource = interactionSource,
        shape = QBankTheme.shapes.keypadKey,
        color = bg,
        contentColor = fg,
        modifier = modifier
            .heightIn(min = if (isConstantTile) 54.dp else 48.dp)
            .graphicsLayer {
                scaleX = scale
                scaleY = scale
            }
            .semantics {
                contentDescription = spec.contentDescription
            }
            .testTag("latex_key_${spec.id}"),
    ) {
        Column(
            modifier = Modifier.padding(horizontal = 4.dp, vertical = 4.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
        ) {
            Text(
                text = spec.label,
                style = when {
                    spec.kind == LatexKeyKind.DIGIT -> QBankTheme.mono.keypadDigit
                    spec.kind == LatexKeyKind.GREEK -> QBankTheme.mono.keypadDigit.copy(fontSize = 17.sp)
                    spec.kind == LatexKeyKind.CONSTANT -> QBankTheme.mono.keypadDigit.copy(fontSize = 15.sp)
                    else -> QBankTheme.mono.keypadFn
                },
                maxLines = 1,
                overflow = TextOverflow.Clip,
            )
            if (spec.subLabel.isNotEmpty()) {
                Text(
                    text = spec.subLabel,
                    style = MaterialTheme.typography.labelSmall.copy(
                        fontSize = if (isConstantTile) 10.sp else 9.sp,
                        lineHeight = 12.sp,
                        letterSpacing = 0.sp,
                        fontWeight = FontWeight.Medium,
                    ),
                    color = fg.copy(alpha = 0.78f),
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
            }
        }
    }
}

@Composable
private fun UtilityActionChip(
    onClick: () -> Unit,
    contentDescription: String,
    modifier: Modifier = Modifier,
    containerColor: androidx.compose.ui.graphics.Color = MaterialTheme.colorScheme.surfaceContainerHigh,
    contentColor: androidx.compose.ui.graphics.Color = MaterialTheme.colorScheme.onSurface,
    content: @Composable () -> Unit,
) {
    Surface(
        onClick = onClick,
        shape = QBankTheme.shapes.keypadChip,
        color = containerColor,
        contentColor = contentColor,
        modifier = modifier
            .heightIn(min = 48.dp)
            .semantics { this.contentDescription = contentDescription },
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 6.dp, vertical = 6.dp),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            content()
        }
    }
}

/**
 * Interactive ModalBottomSheet showcasing [LatexScientificKeypad] as an ME LaTeX Equation Pad
 * with live rendered math output, preset ME board formulas, and one-tap clipboard copy.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LatexEquationPadSheet(
    onDismiss: () -> Unit,
    initialLatex: String = "",
) {
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    val clipboard = LocalClipboardManager.current
    var expr by remember { mutableStateOf(TextFieldValue(initialLatex, TextRange(initialLatex.length))) }
    var copiedFeedback by remember { mutableStateOf(false) }

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState,
        containerColor = MaterialTheme.colorScheme.surfaceContainerLow,
        shape = QBankTheme.shapes.bottomSheet,
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            // Header
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    Icon(
                        imageVector = Icons.Outlined.Functions,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary,
                    )
                    Column {
                        Text(
                            text = stringResource(R.string.latex_pad_title),
                            style = MaterialTheme.typography.titleLarge,
                        )
                        Text(
                            text = stringResource(R.string.latex_pad_subtitle),
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }
                }
                TextButton(
                    onClick = onDismiss,
                    modifier = Modifier
                        .heightIn(min = 48.dp)
                        .testTag("latex_pad_close"),
                ) {
                    Icon(Icons.Rounded.Close, contentDescription = stringResource(R.string.cd_close))
                }
            }

            // Live Rendered Equation Card
            Surface(
                shape = MaterialTheme.shapes.large,
                color = MaterialTheme.colorScheme.surfaceContainer,
                border = BorderStroke(1.dp, QBankTheme.extras.glassBorder),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp)
                    .testTag("latex_pad_rendered_card"),
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp),
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Text(
                            text = "RENDERED EQUATION",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.primary,
                        )
                        if (expr.text.isNotBlank()) {
                            FilledTonalButton(
                                onClick = {
                                    clipboard.setText(AnnotatedString("\$${expr.text}\$"))
                                    copiedFeedback = true
                                },
                                shape = CircleShape,
                                contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp),
                                modifier = Modifier
                                    .heightIn(min = 48.dp)
                                    .testTag("latex_pad_copy_button"),
                            ) {
                                Icon(
                                    imageVector = if (copiedFeedback) Icons.Rounded.Check else Icons.Outlined.ContentCopy,
                                    contentDescription = null,
                                    modifier = Modifier.size(16.dp),
                                )
                                Spacer(Modifier.width(6.dp))
                                Text(if (copiedFeedback) "Copied" else "Copy \$LaTeX\$")
                            }
                        }
                    }
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .heightIn(min = 44.dp)
                            .horizontalScroll(rememberScrollState()),
                        contentAlignment = Alignment.CenterStart,
                    ) {
                        if (expr.text.isBlank()) {
                            Text(
                                text = stringResource(R.string.latex_pad_empty_preview),
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                            )
                        } else {
                            Text(
                                text = texAnnotated(expr.text),
                                style = MaterialTheme.typography.headlineSmall,
                                color = MaterialTheme.colorScheme.onSurface,
                                softWrap = false,
                            )
                        }
                    }
                }
            }

            // Raw LaTeX Source Field
            OutlinedTextField(
                value = expr,
                onValueChange = {
                    expr = it
                    copiedFeedback = false
                },
                label = { Text(stringResource(R.string.latex_pad_input_label)) },
                placeholder = { Text("\\tau = \\frac{16T}{\\pi d^3}") },
                textStyle = QBankTheme.mono.expressionMedium,
                shape = MaterialTheme.shapes.medium,
                colors = QBankDefaults.searchFieldColors(),
                minLines = 2,
                maxLines = 4,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp)
                    .testTag("latex_pad_source_input"),
            )

            // Quick ME Equation Presets
            LazyRow(
                contentPadding = PaddingValues(horizontal = 20.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                items(LatexKeypadEngine.ME_EQUATION_PRESETS, key = { it.id }) { preset ->
                    Surface(
                        onClick = {
                            expr = TextFieldValue(preset.latex, TextRange(preset.latex.length))
                            copiedFeedback = false
                        },
                        shape = CircleShape,
                        color = MaterialTheme.colorScheme.surfaceContainerHigh,
                        modifier = Modifier
                            .heightIn(min = 48.dp)
                            .testTag("latex_preset_${preset.id}"),
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp),
                        ) {
                            Text(
                                text = preset.title,
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.onSurface,
                            )
                            Text(
                                text = preset.subject,
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.primary,
                            )
                        }
                    }
                }
            }

            // Docked Scientific LaTeX Keypad
            LatexScientificKeypad(
                value = expr,
                onValueChange = {
                    expr = it
                    copiedFeedback = false
                },
                showPreviewBar = false,
                showInlineMathAction = false,
                applyNavigationBarsPadding = true,
            )
        }
    }
}
