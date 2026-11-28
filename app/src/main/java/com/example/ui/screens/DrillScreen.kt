package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.outlined.Calculate
import androidx.compose.material.icons.outlined.Functions
import androidx.compose.material.icons.outlined.Keyboard
import androidx.compose.material.icons.outlined.Lightbulb
import androidx.compose.material.icons.outlined.Refresh
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilledTonalButton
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
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.domain.DrillGradeResult
import com.example.domain.DrillMathEngine
import com.example.domain.DrillPack
import com.example.ui.components.HeroCardContainer
import com.example.ui.components.ScientificKeypad
import com.example.ui.components.SectionHeader
import com.example.ui.components.StatusPill
import com.example.ui.theme.QBankDefaults
import com.example.ui.theme.QBankTheme
import com.example.viewmodel.DrillSessionState
import com.example.viewmodel.DrillTarget

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DrillHubScreen(
    packs: List<DrillPack>,
    drillProgress: Map<String, Map<String, Pair<Boolean, Int>>>,
    contentPadding: PaddingValues,
    onStartPack: (DrillPack) -> Unit,
    onClearPackProgress: (String) -> Unit,
    onStartProblemBankDrill: () -> Unit,
    modifier: Modifier = Modifier,
) {
    var formulaSheetPack by remember { mutableStateOf<DrillPack?>(null) }
    val extras = QBankTheme.extras

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(
            start = 16.dp,
            end = 16.dp,
            top = contentPadding.calculateTopPadding() + 8.dp,
            bottom = contentPadding.calculateBottomPadding() + 28.dp,
        ),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        item(key = "drill_hero") {
            HeroCardContainer {
                Text(
                    text = "NUMERIC ENGINEERING DRILLS",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.primary,
                )
                Spacer(Modifier.height(6.dp))
                Text(
                    text = "Fresh randomized numbers every round",
                    style = MaterialTheme.typography.headlineSmall,
                )
                Spacer(Modifier.height(4.dp))
                Text(
                    text = "Solve step-by-step with the built-in degree scientific keypad, scratch pads, and automatic unit-conversion checks.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
                Spacer(Modifier.height(14.dp))
                FilledTonalButton(
                    onClick = onStartProblemBankDrill,
                    shape = CircleShape,
                    modifier = Modifier.testTag("drill_problem_bank_button"),
                ) {
                    Icon(Icons.Outlined.Calculate, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(Modifier.width(8.dp))
                    Text("Practice 10 Problem-Solving Cards")
                }
            }
        }

        item(key = "packs_header") {
            SectionHeader(title = "Parametric Drill Packs (${packs.size})")
        }

        items(packs, key = { it.id }) { pack ->
            val prog = drillProgress[pack.id].orEmpty()
            val solved = prog.values.count { it.first }
            val total = pack.items.size
            val frac = if (total > 0) solved.toFloat() / total.toFloat() else 0f

            Surface(
                onClick = { onStartPack(pack) },
                shape = MaterialTheme.shapes.large,
                color = MaterialTheme.colorScheme.surfaceContainerLow,
                modifier = Modifier.testTag("drill_pack_${pack.id}"),
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(18.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            StatusPill(
                                text = pack.boardGroup,
                                containerColor = MaterialTheme.colorScheme.primaryContainer,
                                contentColor = MaterialTheme.colorScheme.onPrimaryContainer,
                            )
                            StatusPill(
                                text = "Fresh numbers",
                                containerColor = extras.goodContainer,
                                contentColor = extras.good,
                            )
                        }
                        Text(
                            text = "$solved/$total solved",
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }
                    Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                        Text(pack.title, style = MaterialTheme.typography.titleMedium)
                        Text(
                            text = "${pack.subject} · ${pack.lesson}",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }
                    LinearProgressIndicator(
                        progress = { frac.coerceIn(0f, 1f) },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(6.dp)
                            .clip(CircleShape),
                        color = MaterialTheme.colorScheme.primary,
                        trackColor = MaterialTheme.colorScheme.surfaceContainerHighest,
                    )
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            TextButton(
                                onClick = { formulaSheetPack = pack },
                                contentPadding = PaddingValues(horizontal = 10.dp, vertical = 4.dp),
                            ) {
                                Icon(Icons.Outlined.Functions, contentDescription = null, modifier = Modifier.size(16.dp))
                                Spacer(Modifier.width(4.dp))
                                Text("Formulas")
                            }
                            if (solved > 0) {
                                TextButton(
                                    onClick = { onClearPackProgress(pack.id) },
                                    contentPadding = PaddingValues(horizontal = 10.dp, vertical = 4.dp),
                                ) {
                                    Text("Reset")
                                }
                            }
                        }
                        Button(
                            onClick = { onStartPack(pack) },
                            shape = CircleShape,
                            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
                        ) {
                            Icon(Icons.Rounded.PlayArrow, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(Modifier.width(4.dp))
                            Text("Start")
                        }
                    }
                }
            }
        }
    }

    formulaSheetPack?.let { pack ->
        ModalBottomSheet(
            onDismissRequest = { formulaSheetPack = null },
            containerColor = MaterialTheme.colorScheme.surfaceContainerLow,
            shape = QBankTheme.shapes.bottomSheet,
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp)
                    .padding(bottom = 28.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                Text("${pack.title} — Formulas", style = MaterialTheme.typography.titleLarge)
                pack.formulas.forEach { (name, eq) ->
                    Surface(
                        color = MaterialTheme.colorScheme.surfaceContainerHigh,
                        shape = MaterialTheme.shapes.medium,
                        modifier = Modifier.fillMaxWidth(),
                    ) {
                        Column(
                            modifier = Modifier.padding(14.dp),
                            verticalArrangement = Arrangement.spacedBy(4.dp),
                        ) {
                            Text(name, style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.primary)
                            Text(eq, style = QBankTheme.mono.formula)
                        }
                    }
                }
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
) {
    BackHandler(onBack = onBack)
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
                                text = if (state.completed) "Pack complete" else "Problem ${state.itemIndex + 1}/${state.items.size} · Part ${state.partIndex + 1}/${item?.parts?.size ?: 1}",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                            )
                        }
                    },
                    navigationIcon = {
                        IconButton(onClick = onBack, modifier = Modifier.testTag("drill_back_button")) {
                            Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Exit drill")
                        }
                    },
                    actions = {
                        IconButton(onClick = onRestartFresh, modifier = Modifier.testTag("drill_fresh_numbers_button")) {
                            Icon(Icons.Rounded.Refresh, contentDescription = "Fresh numbers")
                        }
                        if (!state.completed) {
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
            if (!state.completed && state.keypadVisible) {
                ScientificKeypad(
                    onKey = onKey,
                    onMoveCaret = onMoveCaret,
                    onAddScratch = onAddScratch,
                    onNextBox = onNextBox,
                    onHide = { onToggleKeypad(false) },
                )
            }
        },
        containerColor = MaterialTheme.colorScheme.surface,
    ) { innerPadding ->
        if (state.completed) {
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
                    Text("Drill Pack Complete", style = MaterialTheme.typography.headlineMedium)
                    Spacer(Modifier.height(6.dp))
                    Text(
                        text = "${state.solvedItemsCount} of ${state.items.size} problems solved without reveal.",
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                    Spacer(Modifier.height(18.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.fillMaxWidth()) {
                        OutlinedButton(
                            onClick = onBack,
                            modifier = Modifier.weight(1f).heightIn(min = 50.dp),
                            shape = CircleShape,
                        ) { Text("Done") }
                        Button(
                            onClick = onRestartFresh,
                            modifier = Modifier.weight(1f).heightIn(min = 50.dp).testTag("drill_new_round_button"),
                            shape = CircleShape,
                        ) {
                            Icon(Icons.Outlined.Refresh, contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(Modifier.width(6.dp))
                            Text("Fresh round")
                        }
                    }
                }
            }
        } else if (item != null && part != null) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(innerPadding)
                    .padding(horizontal = 16.dp, vertical = 14.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                // Problem Stem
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
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            Text(item.title, style = MaterialTheme.typography.titleMedium)
                            if (item.isFreshNumbers) {
                                StatusPill("Fresh", extras.goodContainer, extras.good)
                            }
                        }
                        Text(item.stem, style = MaterialTheme.typography.bodyLarge)
                        if (item.given.isNotBlank()) {
                            TextButton(
                                onClick = onToggleGiven,
                                contentPadding = PaddingValues(0.dp),
                            ) {
                                Text(if (state.showGiven) "Hide given values" else "Show given values")
                            }
                            AnimatedVisibility(visible = state.showGiven) {
                                Surface(
                                    color = MaterialTheme.colorScheme.surfaceContainerHigh,
                                    shape = MaterialTheme.shapes.small,
                                    modifier = Modifier.fillMaxWidth(),
                                ) {
                                    Text(
                                        text = item.given,
                                        style = QBankTheme.mono.formula,
                                        modifier = Modifier.padding(12.dp),
                                    )
                                }
                            }
                        }
                    }
                }

                // Current Part Ask
                Text(
                    text = part.ask,
                    style = MaterialTheme.typography.titleSmall,
                    color = MaterialTheme.colorScheme.primary,
                )

                // Scratch Pads
                state.scratchPads.forEach { pad ->
                    val isActive = state.activeTarget == DrillTarget.Scratch(pad.id)
                    val evalVal = remember(pad.expr) { DrillMathEngine.evaluateKeypad(pad.expr) }
                    Surface(
                        onClick = { onSelectTarget(DrillTarget.Scratch(pad.id)) },
                        shape = MaterialTheme.shapes.medium,
                        color = MaterialTheme.colorScheme.surfaceContainer,
                        modifier = Modifier
                            .fillMaxWidth()
                            .then(
                                if (isActive) Modifier.border(2.dp, MaterialTheme.colorScheme.primary, MaterialTheme.shapes.medium)
                                else Modifier,
                            ),
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                        ) {
                            Text("Scratch", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            Text(
                                text = renderWithCaret(pad.expr, pad.caretPos, isActive),
                                style = QBankTheme.mono.expressionMedium,
                                modifier = Modifier.weight(1f),
                            )
                            if (evalVal.isFinite()) {
                                Text(
                                    text = "= ${DrillMathEngine.formatNumber(evalVal)}",
                                    style = QBankTheme.mono.statValue,
                                    color = MaterialTheme.colorScheme.primary,
                                )
                            }
                            IconButton(onClick = { onRemoveScratch(pad.id) }, modifier = Modifier.size(32.dp)) {
                                Icon(Icons.Rounded.Close, contentDescription = "Remove scratch pad", modifier = Modifier.size(16.dp))
                            }
                        }
                    }
                }

                // Answer Input Boxes
                state.fields.forEachIndexed { idx, field ->
                    val isActive = state.activeTarget == DrillTarget.Answer(idx)
                    val evalVal = remember(field.expr) { DrillMathEngine.evaluateKeypad(field.expr) }
                    val borderCol = when {
                        field.gradeResult == DrillGradeResult.OK -> extras.good
                        field.gradeResult == DrillGradeResult.WRONG_UNIT -> extras.warn
                        field.gradeResult == DrillGradeResult.INCORRECT -> extras.bad
                        isActive -> MaterialTheme.colorScheme.primary
                        else -> MaterialTheme.colorScheme.outlineVariant
                    }
                    Surface(
                        onClick = { onSelectTarget(DrillTarget.Answer(idx)) },
                        shape = MaterialTheme.shapes.medium,
                        color = MaterialTheme.colorScheme.surfaceContainerLow,
                        modifier = Modifier
                            .fillMaxWidth()
                            .border(if (isActive || field.gradeResult != null) 2.dp else 1.dp, borderCol, MaterialTheme.shapes.medium)
                            .testTag("drill_answer_box_$idx"),
                    ) {
                        Column(
                            modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp),
                            verticalArrangement = Arrangement.spacedBy(4.dp),
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically,
                            ) {
                                Text(
                                    text = "${field.label} =",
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
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically,
                            ) {
                                Text(
                                    text = if (field.expr.isEmpty() && !isActive) "Tap to calculate…" else renderWithCaret(field.expr, field.caretPos, isActive),
                                    style = QBankTheme.mono.expressionLarge,
                                    color = if (field.expr.isEmpty() && !isActive) MaterialTheme.colorScheme.onSurfaceVariant else MaterialTheme.colorScheme.onSurface,
                                    modifier = Modifier.weight(1f),
                                )
                                if (evalVal.isFinite() && field.expr.any { !it.isDigit() && it != '.' && it != '-' }) {
                                    Text(
                                        text = "≈ ${DrillMathEngine.formatNumber(evalVal)}",
                                        style = QBankTheme.mono.statValue,
                                        color = MaterialTheme.colorScheme.primary,
                                    )
                                }
                            }
                        }
                    }
                }

                // Action Row: Check / Hint / Reveal / Next
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    if (!state.partSolved) {
                        Button(
                            onClick = onCheck,
                            modifier = Modifier.weight(1.3f).heightIn(min = 48.dp).testTag("drill_check_button"),
                            shape = CircleShape,
                        ) {
                            Text("Check")
                        }
                        OutlinedButton(
                            onClick = onToggleHint,
                            modifier = Modifier.weight(0.9f).heightIn(min = 48.dp).testTag("drill_hint_button"),
                            shape = CircleShape,
                        ) {
                            Icon(Icons.Outlined.Lightbulb, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(Modifier.width(4.dp))
                            Text("Hint")
                        }
                        if (state.triesOnPart >= 1) {
                            TextButton(
                                onClick = onReveal,
                                modifier = Modifier.heightIn(min = 48.dp).testTag("drill_reveal_button"),
                            ) { Text("Reveal") }
                        }
                    } else {
                        Button(
                            onClick = onNextStep,
                            modifier = Modifier.fillMaxWidth().heightIn(min = 50.dp).testTag("drill_next_step_button"),
                            shape = CircleShape,
                        ) {
                            Text(
                                if (state.partIndex < item.parts.lastIndex) "Next Part"
                                else if (state.itemIndex < state.items.lastIndex) "Next Problem"
                                else "Finish Drill",
                            )
                        }
                    }
                }

                // Hint Banner
                AnimatedVisibility(visible = state.showHint && part.hint.isNotBlank()) {
                    Surface(
                        color = extras.infoContainer,
                        shape = MaterialTheme.shapes.medium,
                        modifier = Modifier.fillMaxWidth(),
                    ) {
                        Text(
                            text = "Hint: ${part.hint}",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurface,
                            modifier = Modifier.padding(14.dp),
                        )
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
                                Text(
                                    text = fb.work,
                                    style = QBankTheme.mono.formula,
                                    color = MaterialTheme.colorScheme.onSurface,
                                )
                            }
                        }
                    }
                }

                Spacer(Modifier.height(16.dp))
            }
        }
    }
}

private fun renderWithCaret(expr: String, caretPos: Int, active: Boolean): String {
    if (!active) return expr
    val pos = caretPos.coerceIn(0, expr.length)
    return expr.substring(0, pos) + "│" + expr.substring(pos)
}
