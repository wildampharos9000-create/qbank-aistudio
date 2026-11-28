package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material.icons.outlined.FilterList
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material.icons.outlined.Sort
import androidx.compose.material.icons.rounded.Bookmark
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Flag
import androidx.compose.material.icons.rounded.MoreVert
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.ViewList
import androidx.compose.material3.AssistChip
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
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
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.domain.AppSettings
import com.example.domain.AttemptSummary
import com.example.domain.CardFilterPreset
import com.example.domain.CardSortOption
import com.example.domain.OptionShuffler
import com.example.domain.QuestionCard
import com.example.domain.SpacedRepetitionEngine
import com.example.domain.SrsState
import com.example.domain.SubjectBankMeta
import com.example.ui.components.CardActionBottomSheet
import com.example.ui.components.EmptyStateBlock
import com.example.ui.components.StatusPill
import com.example.ui.theme.AnkiFlagColors
import com.example.ui.theme.QBankDefaults
import com.example.ui.theme.QBankTheme
import com.example.viewmodel.BrowserFilterState
import java.text.NumberFormat

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CardsBrowserScreen(
    filter: BrowserFilterState,
    filteredCards: List<QuestionCard>,
    subjects: List<SubjectBankMeta>,
    srsMap: Map<String, SrsState>,
    attemptMap: Map<String, AttemptSummary>,
    bookmarks: Set<String>,
    contentPadding: PaddingValues,
    onUpdateFilter: ((BrowserFilterState) -> BrowserFilterState) -> Unit,
    onOpenDetail: (String, List<String>) -> Unit,
    onPracticeFiltered: (String, List<String>) -> Unit,
    modifier: Modifier = Modifier,
) {
    val nf = remember { NumberFormat.getIntegerInstance() }
    val extras = QBankTheme.extras
    var showSubjectSheet by remember { mutableStateOf(false) }
    var showSortSheet by remember { mutableStateOf(false) }
    val now = remember { System.currentTimeMillis() }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(top = contentPadding.calculateTopPadding()),
    ) {
        // Search + Filter controls
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            OutlinedTextField(
                value = filter.query,
                onValueChange = { q -> onUpdateFilter { it.copy(query = q) } },
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("cards_search_input"),
                placeholder = { Text("Search questions, choices, topics…") },
                leadingIcon = { Icon(Icons.Outlined.Search, contentDescription = "Search cards") },
                trailingIcon = {
                    if (filter.query.isNotEmpty()) {
                        IconButton(onClick = { onUpdateFilter { it.copy(query = "") } }) {
                            Icon(Icons.Rounded.Close, contentDescription = "Clear search")
                        }
                    }
                },
                singleLine = true,
                shape = QBankTheme.shapes.pill,
                colors = QBankDefaults.searchFieldColors(),
            )

            // Preset filter pills
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                items(CardFilterPreset.entries) { preset ->
                    FilterChip(
                        selected = filter.preset == preset,
                        onClick = { onUpdateFilter { it.copy(preset = preset) } },
                        label = { Text(preset.label) },
                        shape = QBankTheme.shapes.pill,
                        colors = QBankDefaults.filterChipColors(),
                        modifier = Modifier.testTag("cards_preset_${preset.name.lowercase()}"),
                    )
                }
            }

            // Subject + Sort + Result Count + Practice CTA
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    AssistChip(
                        onClick = { showSubjectSheet = true },
                        label = {
                            Text(
                                text = filter.subjectArea ?: filter.boardGroup ?: "All subjects",
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                            )
                        },
                        leadingIcon = { Icon(Icons.Outlined.FilterList, contentDescription = null, modifier = Modifier.size(16.dp)) },
                        shape = CircleShape,
                        modifier = Modifier.testTag("cards_subject_chip"),
                    )
                    AssistChip(
                        onClick = { showSortSheet = true },
                        label = { Text(filter.sort.label) },
                        leadingIcon = { Icon(Icons.Outlined.Sort, contentDescription = null, modifier = Modifier.size(16.dp)) },
                        shape = CircleShape,
                        modifier = Modifier.testTag("cards_sort_chip"),
                    )
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(
                    text = "${nf.format(filteredCards.size)} cards",
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
                if (filteredCards.isNotEmpty()) {
                    TextButton(
                        onClick = {
                            val title = filter.subjectArea ?: filter.boardGroup ?: filter.preset.label
                            onPracticeFiltered(title, filteredCards.take(40).map { it.id })
                        },
                        contentPadding = PaddingValues(horizontal = 10.dp, vertical = 2.dp),
                        modifier = Modifier.testTag("cards_practice_filtered_button"),
                    ) {
                        Icon(Icons.Rounded.PlayArrow, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(Modifier.width(4.dp))
                        Text("Study these")
                    }
                }
            }
        }

        if (filteredCards.isEmpty()) {
            Box(modifier = Modifier.padding(16.dp)) {
                EmptyStateBlock(
                    icon = Icons.Rounded.ViewList,
                    title = "No cards match this filter",
                    subtitle = "Try switching back to All or clearing your subject and search filters.",
                ) {
                    FilledTonalButton(
                        onClick = { onUpdateFilter { BrowserFilterState() } },
                        shape = CircleShape,
                    ) { Text("Reset filters") }
                }
            }
        } else {
            val navContextIds = remember(filteredCards) { filteredCards.take(200).map { it.id } }
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(
                    start = 16.dp,
                    end = 16.dp,
                    top = 4.dp,
                    bottom = contentPadding.calculateBottomPadding() + 24.dp,
                ),
                verticalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                items(
                    items = filteredCards,
                    key = { it.id },
                    contentType = { "question_card_row" },
                ) { card ->
                    val st = srsMap[card.id]
                    val att = attemptMap[card.id]
                    val isBm = card.id in bookmarks
                    val flagIdx = (st?.flagColor ?: 0) - 1

                    Surface(
                        onClick = { onOpenDetail(card.id, navContextIds) },
                        shape = MaterialTheme.shapes.medium,
                        color = MaterialTheme.colorScheme.surfaceContainerLow,
                        modifier = Modifier.fillMaxWidth(),
                    ) {
                        Column(
                            modifier = Modifier.padding(14.dp),
                            verticalArrangement = Arrangement.spacedBy(6.dp),
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically,
                            ) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                                    modifier = Modifier.weight(1f),
                                ) {
                                    Text(
                                        text = "${card.group} · ${card.subjectArea}",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MaterialTheme.colorScheme.primary,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis,
                                    )
                                    if (card.edited) {
                                        StatusPill("Edited", extras.infoContainer, extras.info)
                                    }
                                }
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                                ) {
                                    if (flagIdx in AnkiFlagColors.indices) {
                                        Icon(
                                            imageVector = Icons.Rounded.Flag,
                                            contentDescription = AnkiFlagColors[flagIdx].first,
                                            tint = AnkiFlagColors[flagIdx].second,
                                            modifier = Modifier.size(14.dp),
                                        )
                                    }
                                    if (isBm) {
                                        Icon(
                                            imageVector = Icons.Rounded.Bookmark,
                                            contentDescription = "Bookmarked",
                                            tint = extras.warn,
                                            modifier = Modifier.size(14.dp),
                                        )
                                    }
                                    val badge = SpacedRepetitionEngine.dueBadgeText(st, now)
                                    val (bBg, bFg) = when {
                                        badge == "Due" -> extras.warnContainer to extras.warn
                                        att != null && !att.lastCorrect -> extras.badContainer to extras.bad
                                        att != null && att.lastCorrect -> extras.goodContainer to extras.good
                                        else -> MaterialTheme.colorScheme.surfaceContainerHigh to MaterialTheme.colorScheme.onSurfaceVariant
                                    }
                                    StatusPill(badge, bBg, bFg)
                                }
                            }
                            Text(
                                text = card.q,
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurface,
                                maxLines = 3,
                                overflow = TextOverflow.Ellipsis,
                            )
                        }
                    }
                }
            }
        }
    }

    if (showSubjectSheet) {
        ModalBottomSheet(
            onDismissRequest = { showSubjectSheet = false },
            containerColor = MaterialTheme.colorScheme.surfaceContainerLow,
            shape = QBankTheme.shapes.bottomSheet,
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 20.dp)
                    .padding(bottom = 28.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                Text("Filter by Subject", style = MaterialTheme.typography.titleLarge)
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    FilterChip(
                        selected = filter.boardGroup == null && filter.subjectArea == null,
                        onClick = {
                            onUpdateFilter { it.copy(boardGroup = null, subjectArea = null) }
                            showSubjectSheet = false
                        },
                        label = { Text("All") },
                        shape = QBankTheme.shapes.pill,
                        colors = QBankDefaults.filterChipColors(),
                    )
                    listOf("MESL", "PIPE", "MDSP").forEach { g ->
                        FilterChip(
                            selected = filter.boardGroup == g && filter.subjectArea == null,
                            onClick = {
                                onUpdateFilter { it.copy(boardGroup = g, subjectArea = null) }
                                showSubjectSheet = false
                            },
                            label = { Text(g) },
                            shape = QBankTheme.shapes.pill,
                            colors = QBankDefaults.filterChipColors(),
                        )
                    }
                }
                HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
                subjects.forEach { s ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable {
                                onUpdateFilter { it.copy(boardGroup = s.group, subjectArea = s.subject) }
                                showSubjectSheet = false
                            }
                            .heightIn(min = 48.dp)
                            .padding(vertical = 8.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(s.subject, style = MaterialTheme.typography.titleSmall)
                            Text(s.group, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                        Text("${s.count}", style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.primary)
                    }
                }
            }
        }
    }

    if (showSortSheet) {
        ModalBottomSheet(
            onDismissRequest = { showSortSheet = false },
            containerColor = MaterialTheme.colorScheme.surfaceContainerLow,
            shape = QBankTheme.shapes.bottomSheet,
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp)
                    .padding(bottom = 28.dp),
                verticalArrangement = Arrangement.spacedBy(4.dp),
            ) {
                Text("Sort Cards", style = MaterialTheme.typography.titleLarge)
                Spacer(Modifier.height(6.dp))
                CardSortOption.entries.forEach { opt ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(MaterialTheme.shapes.small)
                            .clickable {
                                onUpdateFilter { it.copy(sort = opt) }
                                showSortSheet = false
                            }
                            .heightIn(min = 50.dp)
                            .padding(horizontal = 8.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Text(
                            text = opt.label,
                            style = MaterialTheme.typography.titleSmall,
                            color = if (filter.sort == opt) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurface,
                        )
                        if (filter.sort == opt) {
                            StatusPill("Active", MaterialTheme.colorScheme.primaryContainer, MaterialTheme.colorScheme.onPrimaryContainer)
                        }
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun QuestionDetailScreen(
    card: QuestionCard,
    listIds: List<String>,
    srsState: SrsState?,
    isBookmarked: Boolean,
    userNote: String,
    settings: AppSettings,
    onBack: () -> Unit,
    onNavigateCard: (String) -> Unit,
    onToggleBookmark: (String) -> Unit,
    onSaveUserNote: (String, String) -> Unit,
    onSetFlag: (String, Int) -> Unit,
    onToggleBury: (String) -> Unit,
    onToggleSuspend: (String) -> Unit,
    onSetDueDays: (String, Int) -> Unit,
    onResetSrs: (String) -> Unit,
    onOpenEditor: (QuestionCard) -> Unit,
) {
    BackHandler(onBack = onBack)
    val extras = QBankTheme.extras
    var showAnswer by remember(card.id) { mutableStateOf(true) }
    var showCardSheet by remember { mutableStateOf(false) }
    var noteDraft by remember(card.id, userNote) { mutableStateOf(userNote) }

    val idx = listIds.indexOf(card.id)
    val prevId = if (idx > 0) listIds[idx - 1] else null
    val nextId = if (idx in 0 until listIds.lastIndex) listIds[idx + 1] else null

    val order = remember(card.id, settings.shuffleOptions, settings.shuffleSeed) {
        OptionShuffler.optionOrder(card, settings.shuffleOptions, settings.shuffleSeed)
    }
    val alphabet = "ABCDEFGH"

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(card.subjectArea, style = MaterialTheme.typography.titleMedium, maxLines = 1, overflow = TextOverflow.Ellipsis)
                        Text("${card.group} · #${card.id}", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                },
                navigationIcon = {
                    IconButton(onClick = onBack, modifier = Modifier.testTag("detail_back_button")) {
                        Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Back")
                    }
                },
                actions = {
                    IconButton(onClick = { onToggleBookmark(card.id) }, modifier = Modifier.testTag("detail_bookmark_button")) {
                        Icon(
                            imageVector = if (isBookmarked) Icons.Rounded.Bookmark else Icons.Outlined.BookmarkBorder,
                            contentDescription = "Toggle bookmark",
                            tint = if (isBookmarked) extras.warn else MaterialTheme.colorScheme.onSurface,
                        )
                    }
                    IconButton(onClick = { showCardSheet = true }, modifier = Modifier.testTag("detail_menu_button")) {
                        Icon(Icons.Rounded.MoreVert, contentDescription = "Card menu")
                    }
                },
                colors = QBankDefaults.topAppBarColors(),
            )
        },
        bottomBar = {
            if (prevId != null || nextId != null) {
                Surface(
                    color = MaterialTheme.colorScheme.surfaceContainer,
                    shape = QBankTheme.shapes.dockTop,
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .navigationBarsPadding()
                            .padding(horizontal = 16.dp, vertical = 10.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                    ) {
                        OutlinedButton(
                            onClick = { prevId?.let(onNavigateCard) },
                            enabled = prevId != null,
                            shape = CircleShape,
                        ) {
                            Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(Modifier.width(4.dp))
                            Text("Prev")
                        }
                        FilledTonalButton(
                            onClick = { showAnswer = !showAnswer },
                            shape = CircleShape,
                        ) { Text(if (showAnswer) "Hide key" else "Show key") }
                        OutlinedButton(
                            onClick = { nextId?.let(onNavigateCard) },
                            enabled = nextId != null,
                            shape = CircleShape,
                        ) {
                            Text("Next")
                            Spacer(Modifier.width(4.dp))
                            Icon(Icons.AutoMirrored.Rounded.ArrowForward, contentDescription = null, modifier = Modifier.size(16.dp))
                        }
                    }
                }
            }
        },
        containerColor = MaterialTheme.colorScheme.surface,
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(innerPadding)
                .padding(horizontal = 16.dp, vertical = 14.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp),
        ) {
            FlowRow(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                StatusPill(card.group, MaterialTheme.colorScheme.primaryContainer, MaterialTheme.colorScheme.onPrimaryContainer)
                StatusPill(card.statusLabel, MaterialTheme.colorScheme.surfaceContainerHigh, MaterialTheme.colorScheme.onSurfaceVariant)
                if (card.type.isNotBlank()) StatusPill(card.type, MaterialTheme.colorScheme.surfaceContainerHigh, MaterialTheme.colorScheme.onSurfaceVariant)
                if (card.edited) StatusPill("Edited", extras.infoContainer, extras.info)
            }

            Surface(
                shape = MaterialTheme.shapes.large,
                color = MaterialTheme.colorScheme.surfaceContainerLow,
                modifier = Modifier.fillMaxWidth(),
            ) {
                Column(modifier = Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    if (card.topic.isNotBlank()) {
                        Text(card.topic, style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.primary)
                    }
                    Text(card.q, style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.Medium))
                }
            }

            if (card.choices.isNotEmpty()) {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    order.forEachIndexed { i, src ->
                        val isCorrect = showAnswer && src in card.acceptedKeys
                        Surface(
                            shape = MaterialTheme.shapes.medium,
                            color = if (isCorrect) extras.goodContainer else MaterialTheme.colorScheme.surfaceContainerLow,
                            modifier = Modifier.fillMaxWidth(),
                        ) {
                            Row(
                                modifier = Modifier.padding(14.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(12.dp),
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(28.dp)
                                        .clip(CircleShape)
                                        .background(if (isCorrect) extras.good else MaterialTheme.colorScheme.surfaceContainerHigh),
                                    contentAlignment = Alignment.Center,
                                ) {
                                    Text(
                                        text = alphabet.getOrNull(i)?.toString() ?: src,
                                        style = MaterialTheme.typography.labelMedium,
                                        color = if (isCorrect) extras.onGood else MaterialTheme.colorScheme.primary,
                                    )
                                }
                                Text(
                                    text = card.choices[src].orEmpty(),
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = if (isCorrect) extras.good else MaterialTheme.colorScheme.onSurface,
                                    modifier = Modifier.weight(1f),
                                )
                            }
                        }
                    }
                }
            }

            if (showAnswer) {
                Surface(
                    shape = MaterialTheme.shapes.large,
                    color = MaterialTheme.colorScheme.surfaceContainer,
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text(
                            text = "Answer: ${card.answer.ifBlank { card.answerText }}",
                            style = MaterialTheme.typography.titleSmall,
                            color = extras.good,
                        )
                        if (card.basis.isNotBlank()) {
                            Text(card.basis, style = MaterialTheme.typography.bodyMedium)
                        }
                        if (card.myNotes.isNotBlank()) {
                            Text(card.myNotes, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                        if (card.correction.isNotBlank()) {
                            Text("Note: ${card.correction}", style = MaterialTheme.typography.bodySmall, color = extras.warn)
                        }
                    }
                }
            }

            // Personal study note
            Surface(
                shape = MaterialTheme.shapes.large,
                color = MaterialTheme.colorScheme.surfaceContainerLow,
                modifier = Modifier.fillMaxWidth(),
            ) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("PERSONAL NOTE", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    OutlinedTextField(
                        value = noteDraft,
                        onValueChange = { noteDraft = it },
                        placeholder = { Text("Add mnemonics, formula steps, or traps…") },
                        modifier = Modifier.fillMaxWidth(),
                        minLines = 2,
                        shape = MaterialTheme.shapes.medium,
                    )
                    FilledTonalButton(
                        onClick = { onSaveUserNote(card.id, noteDraft) },
                        shape = CircleShape,
                    ) { Text("Save note") }
                }
            }
            Spacer(Modifier.height(24.dp))
        }
    }

    if (showCardSheet) {
        CardActionBottomSheet(
            card = card,
            srsState = srsState,
            onDismiss = { showCardSheet = false },
            onSetFlag = { onSetFlag(card.id, it) },
            onToggleBury = { onToggleBury(card.id) },
            onToggleSuspend = { onToggleSuspend(card.id) },
            onSetDueDays = { onSetDueDays(card.id, it) },
            onResetSrs = { onResetSrs(card.id) },
            onEditCard = { onOpenEditor(card) },
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CardEditorBottomSheet(
    card: QuestionCard,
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
    var topic by remember(card.id) { mutableStateOf(card.topic) }
    var notes by remember(card.id) { mutableStateOf(card.myNotes) }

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
                Text("Edit Card #${card.id}", style = MaterialTheme.typography.titleLarge)
                if (card.edited) {
                    TextButton(
                        onClick = {
                            onRevert(card.id)
                            onDismiss()
                        },
                    ) { Text("Revert") }
                }
            }
            OutlinedTextField(value = q, onValueChange = { q = it }, label = { Text("Question") }, modifier = Modifier.fillMaxWidth(), minLines = 3)
            OutlinedTextField(value = a, onValueChange = { a = it }, label = { Text("Choice A") }, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(value = b, onValueChange = { b = it }, label = { Text("Choice B") }, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(value = c, onValueChange = { c = it }, label = { Text("Choice C") }, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(value = d, onValueChange = { d = it }, label = { Text("Choice D") }, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(value = answer, onValueChange = { answer = it.uppercase().take(1) }, label = { Text("Answer Key (A–D)") }, singleLine = true, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(value = topic, onValueChange = { topic = it }, label = { Text("Topic") }, singleLine = true, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(value = notes, onValueChange = { notes = it }, label = { Text("Worked solution / notes") }, modifier = Modifier.fillMaxWidth(), minLines = 2)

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
                            "topic" to topic.trim(),
                            "myNotes" to notes.trim(),
                        ),
                    )
                    onDismiss()
                },
                modifier = Modifier.fillMaxWidth().heightIn(min = 50.dp).testTag("editor_save_button"),
                shape = CircleShape,
            ) {
                Text("Save Local Edits")
            }
        }
    }
}
