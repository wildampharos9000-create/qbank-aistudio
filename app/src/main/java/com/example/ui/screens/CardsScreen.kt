package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.combinedClickable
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
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.automirrored.rounded.MenuBook
import androidx.compose.material.icons.automirrored.rounded.PlaylistAdd
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material.icons.outlined.CheckBox
import androidx.compose.material.icons.outlined.CheckBoxOutlineBlank
import androidx.compose.material.icons.outlined.Delete
import androidx.compose.material.icons.outlined.DriveFileMove
import androidx.compose.material.icons.outlined.Edit
import androidx.compose.material.icons.outlined.EditNote
import androidx.compose.material.icons.outlined.FilterList
import androidx.compose.material.icons.outlined.RadioButtonUnchecked
import androidx.compose.material.icons.outlined.Replay
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material.icons.outlined.Shuffle
import androidx.compose.material.icons.outlined.Sort
import androidx.compose.material.icons.outlined.Tune
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.Block
import androidx.compose.material.icons.rounded.Bookmark
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.ExpandLess
import androidx.compose.material.icons.rounded.ExpandMore
import androidx.compose.material.icons.rounded.Flag
import androidx.compose.material.icons.rounded.MoreVert
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Style
import androidx.compose.material.icons.rounded.ViewList
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.AssistChip
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.InputChip
import androidx.compose.material3.LinearProgressIndicator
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
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Size
import com.example.ui.components.ChoiceRow
import com.example.ui.components.ChoiceRowState
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.domain.AppSettings
import com.example.domain.AttemptSummary
import com.example.domain.CardFilterPreset
import com.example.domain.CardQuery
import com.example.domain.CardSortOption
import com.example.domain.FiledUnder
import com.example.domain.OptionShuffler
import com.example.domain.QuestionCard
import com.example.domain.ReviewSetEngine
import com.example.domain.SavedBrowserSearch
import com.example.domain.SavedReviewSet
import com.example.domain.SpacedRepetitionEngine
import com.example.domain.SrsState
import com.example.domain.StudyMode
import com.example.domain.Taxonomy
import com.example.domain.TopicNode
import com.example.ui.components.BrowserOptionsSheet
import com.example.ui.components.BulkCardTypeSheet
import com.example.ui.components.BulkDueDateSheet
import com.example.ui.components.BulkFindReplaceSheet
import com.example.ui.components.BulkFlagSheet
import com.example.ui.components.BulkMoreActionsSheet
import com.example.ui.components.BulkMoveTopicSheet
import com.example.ui.components.CardActionBottomSheet
import com.example.ui.components.CardTagRow
import com.example.ui.components.EmptyStateBlock
import com.example.ui.components.FiledUnderPicker
import com.example.ui.components.GoogleLookupFab
import com.example.ui.components.HeroCardContainer
import com.example.ui.components.LookupAnswerButton
import com.example.ui.components.MakeReviewSetDialog
import com.example.ui.components.PrintedHintBanner
import com.example.ui.components.PrintedOptionsSection
import com.example.ui.components.SavedSearchesSheet
import com.example.ui.components.SearchTipsSheet
import com.example.ui.components.SectionHeader
import com.example.ui.components.StatusPill
import com.example.ui.components.VerificationNoteBody
import com.example.ui.components.VerificationNoteSection
import com.example.ui.components.VerificationNoteToggle
import com.example.ui.components.formatRevealedAnswerLine
import com.example.ui.components.printedHintText
import com.example.ui.theme.AnkiFlagColors
import com.example.ui.theme.QBankDefaults
import com.example.ui.theme.QBankTheme
import com.example.viewmodel.BrowserFilterState
import com.example.viewmodel.TodayMetrics
import java.text.NumberFormat

@OptIn(ExperimentalMaterial3Api::class, ExperimentalFoundationApi::class, ExperimentalLayoutApi::class)
@Composable
fun CardsBrowserScreen(
    studyMode: StudyMode,
    filter: BrowserFilterState,
    filteredCards: List<QuestionCard>,
    outline: Taxonomy.Outline,
    topicTree: List<TopicNode>,
    metrics: TodayMetrics,
    srsMap: Map<String, SrsState>,
    attemptMap: Map<String, AttemptSummary>,
    bookmarks: Set<String>,
    savedSearches: List<SavedBrowserSearch>,
    queryErrors: List<String>,
    onBack: () -> Unit,
    onUpdateFilter: ((BrowserFilterState) -> BrowserFilterState) -> Unit,
    onOpenDetail: (String, List<String>) -> Unit,
    onPracticeFiltered: (String, List<String>) -> Unit,
    onMakeReviewSet: (name: String, cardIds: List<String>) -> Unit,
    onSaveBrowserSearch: (String) -> Unit,
    onApplyBrowserSearch: (SavedBrowserSearch) -> Unit,
    onDeleteBrowserSearch: (String) -> Unit,
    onBulkSetFlag: (List<String>, Int) -> Unit,
    onBulkSetSuspended: (List<String>, Boolean) -> Unit,
    onBulkSetBuried: (List<String>, Boolean) -> Unit,
    onBulkSetDueRange: (List<String>, IntRange) -> Unit,
    onBulkForgetSrs: (List<String>) -> Unit,
    onBulkSetBookmarks: (List<String>, Boolean) -> Unit,
    onBulkChangeCardType: (List<String>, String) -> Unit,
    onBulkMoveToTopic: (List<String>, String, String, String, String) -> Unit,
    onBulkFindAndReplace: (List<String>, String, String, CardQuery.ReplaceScope, Boolean) -> Unit,
    modifier: Modifier = Modifier,
) {
    val nf = remember { NumberFormat.getIntegerInstance() }
    val extras = QBankTheme.extras
    var showSubjectSheet by remember { mutableStateOf(false) }
    var showSortSheet by remember { mutableStateOf(false) }
    var showOptionsSheet by remember { mutableStateOf(false) }
    var showSavedSearchesSheet by remember { mutableStateOf(false) }
    var showSearchTipsSheet by remember { mutableStateOf(false) }
    var showMakeSetDialog by remember { mutableStateOf(false) }

    // Multi-select & bulk action sheets
    var selecting by remember { mutableStateOf(false) }
    var selectedIds by remember { mutableStateOf(setOf<String>()) }
    var showBulkFlagSheet by remember { mutableStateOf(false) }
    var showBulkMoveSheet by remember { mutableStateOf(false) }
    var showBulkMoreSheet by remember { mutableStateOf(false) }
    var showBulkDueSheet by remember { mutableStateOf(false) }
    var showBulkTypeSheet by remember { mutableStateOf(false) }
    var showBulkReplaceSheet by remember { mutableStateOf(false) }

    val now = remember { System.currentTimeMillis() }

    BackHandler {
        if (selecting) {
            selecting = false
            selectedIds = emptySet()
        } else {
            onBack()
        }
    }

    val selectedList = remember(selectedIds) { selectedIds.toList() }
    val selectedCards = remember(selectedIds, filteredCards) {
        if (selectedIds.isEmpty()) emptyList() else filteredCards.filter { it.id in selectedIds }
    }
    val allSelectedSuspended = remember(selectedList, srsMap) {
        selectedList.isNotEmpty() && selectedList.all { srsMap[it]?.suspended == true }
    }

    val subjectChipLabel = remember(filter.taxSel, filter.subjectArea, filter.boardGroup) {
        when {
            filter.taxSel.isNotEmpty() -> Taxonomy.summarizeSelection(filter.taxSel)
            filter.subjectArea != null -> filter.subjectArea
            filter.boardGroup != null -> filter.boardGroup
            else -> "All subjects"
        }
    }

    val defaultSetName = remember(filter, filteredCards.size) {
        buildList {
            if (filter.taxSel.isNotEmpty()) add(Taxonomy.summarizeSelection(filter.taxSel))
            else filter.subjectArea?.let { add(it) } ?: filter.boardGroup?.let { add(it) }
            if (filter.preset != CardFilterPreset.ALL) add(filter.preset.label)
            if (filter.flagFilter != null) {
                val lbl = if (filter.flagFilter == 0) "Unflagged"
                else "${AnkiFlagColors.getOrNull(filter.flagFilter - 1)?.first ?: "Flag"} flag"
                add(lbl)
            }
            if (filter.duplicatesOnly) add("Duplicates")
            if (filter.query.isNotBlank()) add(filter.query.trim().take(28))
        }.ifEmpty { listOf("Filtered cards (${filteredCards.size})") }.joinToString(" · ")
    }

    val hasExtraOptionActive = filter.flagFilter != null || filter.duplicatesOnly

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(
                            text = "Browse cards",
                            style = MaterialTheme.typography.titleMedium,
                        )
                        Text(
                            text = "${nf.format(filteredCards.size)} shown · ${studyMode.code}",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }
                },
                navigationIcon = {
                    IconButton(
                        onClick = {
                            if (selecting) {
                                selecting = false
                                selectedIds = emptySet()
                            } else {
                                onBack()
                            }
                        },
                        modifier = Modifier.testTag("card_browser_back_button"),
                    ) {
                        Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Back to Card sets")
                    }
                },
                colors = QBankDefaults.topAppBarColors(),
            )
        },
        containerColor = MaterialTheme.colorScheme.surface,
        modifier = modifier,
    ) { contentPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(top = contentPadding.calculateTopPadding()),
        ) {
            Column(modifier = Modifier.fillMaxSize()) {
        // Search + Filter controls
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp),
            ) {
                OutlinedTextField(
                    value = filter.query,
                    onValueChange = { q -> onUpdateFilter { it.copy(query = q) } },
                    modifier = Modifier
                        .weight(1f)
                        .testTag("cards_search_input"),
                    placeholder = { Text("Search cards or is:due", maxLines = 1, overflow = TextOverflow.Ellipsis) },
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
                IconButton(
                    onClick = { showOptionsSheet = true },
                    modifier = Modifier.testTag("cards_options_button"),
                ) {
                    BadgedBox(
                        badge = {
                            if (hasExtraOptionActive) {
                                Badge(containerColor = MaterialTheme.colorScheme.primary)
                            }
                        },
                    ) {
                        Icon(Icons.Outlined.Tune, contentDescription = "Browser options")
                    }
                }
            }

            if (queryErrors.isNotEmpty()) {
                Text(
                    text = "Unknown filter: ${queryErrors.joinToString(", ")}",
                    style = MaterialTheme.typography.labelSmall,
                    color = extras.warn,
                )
            }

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

            // Active extra filter pills (Flag colour, Duplicates)
            if (filter.flagFilter != null || filter.duplicatesOnly) {
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp),
                ) {
                    if (filter.flagFilter != null) {
                        val fLabel = if (filter.flagFilter == 0) "No flag"
                        else "${AnkiFlagColors.getOrNull(filter.flagFilter - 1)?.first ?: "Flag ${filter.flagFilter}"} flag"
                        InputChip(
                            selected = true,
                            onClick = { onUpdateFilter { it.copy(flagFilter = null) } },
                            label = { Text(fLabel) },
                            trailingIcon = { Icon(Icons.Rounded.Close, contentDescription = "Clear flag filter", modifier = Modifier.size(16.dp)) },
                            shape = QBankTheme.shapes.pill,
                        )
                    }
                    if (filter.duplicatesOnly) {
                        InputChip(
                            selected = true,
                            onClick = { onUpdateFilter { it.copy(duplicatesOnly = false) } },
                            label = { Text("Duplicates only") },
                            trailingIcon = { Icon(Icons.Rounded.Close, contentDescription = "Clear duplicates filter", modifier = Modifier.size(16.dp)) },
                            shape = QBankTheme.shapes.pill,
                        )
                    }
                }
            }

            // Subject + Sort + Select toggle
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    modifier = Modifier.weight(1f),
                ) {
                    AssistChip(
                        onClick = { showSubjectSheet = true },
                        label = {
                            Text(
                                text = subjectChipLabel,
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
                        label = { Text(filter.sort.label, maxLines = 1, overflow = TextOverflow.Ellipsis) },
                        leadingIcon = { Icon(Icons.Outlined.Sort, contentDescription = null, modifier = Modifier.size(16.dp)) },
                        shape = CircleShape,
                        modifier = Modifier.testTag("cards_sort_chip"),
                    )
                }
                TextButton(
                    onClick = {
                        if (selecting) {
                            selecting = false
                            selectedIds = emptySet()
                        } else {
                            selecting = true
                        }
                    },
                    modifier = Modifier.testTag("cards_select_mode_button"),
                ) {
                    Text(if (selecting) "Done" else "Select")
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(
                    text = if (selecting) "${selectedIds.size} of ${nf.format(filteredCards.size)} selected"
                    else "${nf.format(filteredCards.size)} cards",
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
                if (filteredCards.isNotEmpty() && !selecting) {
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(2.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        TextButton(
                            onClick = { showMakeSetDialog = true },
                            contentPadding = PaddingValues(horizontal = 10.dp, vertical = 2.dp),
                            modifier = Modifier.testTag("cards_make_set_button"),
                        ) {
                            Icon(Icons.AutoMirrored.Rounded.PlaylistAdd, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(Modifier.width(4.dp))
                            Text("Save set")
                        }
                        TextButton(
                            onClick = {
                                val title = if (filter.taxSel.isNotEmpty()) {
                                    Taxonomy.summarizeSelection(filter.taxSel)
                                } else {
                                    filter.subjectArea ?: filter.boardGroup ?: filter.preset.label
                                }
                                onPracticeFiltered(title, filteredCards.take(40).map { it.id })
                            },
                            contentPadding = PaddingValues(horizontal = 10.dp, vertical = 2.dp),
                            modifier = Modifier.testTag("cards_practice_filtered_button"),
                        ) {
                            Icon(Icons.Rounded.PlayArrow, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(Modifier.width(4.dp))
                            Text("Study")
                        }
                    }
                } else if (selecting && filteredCards.isNotEmpty()) {
                    TextButton(
                        onClick = {
                            selectedIds = if (selectedIds.size == filteredCards.size) emptySet()
                            else filteredCards.mapTo(LinkedHashSet()) { it.id }
                        },
                        contentPadding = PaddingValues(horizontal = 10.dp, vertical = 2.dp),
                    ) {
                        Text(if (selectedIds.size == filteredCards.size) "Clear all" else "Select all")
                    }
                }
            }
        }

        val navContextIds = remember(filteredCards) { filteredCards.take(200).map { it.id } }
        val extraBottom = if (selecting) 88.dp else 24.dp
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(
                start = 16.dp,
                end = 16.dp,
                top = 4.dp,
                bottom = contentPadding.calculateBottomPadding() + extraBottom,
            ),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {

            if (filteredCards.isEmpty()) {
                item(key = "cards_empty_state") {
                    if (metrics.totalCards == 0) {
                        EmptyStateBlock(
                            icon = Icons.Rounded.ViewList,
                            title = "No cards yet",
                            subtitle = "Import card files in Settings.",
                        )
                    } else {
                        EmptyStateBlock(
                            icon = Icons.Rounded.ViewList,
                            title = "No matching cards",
                            subtitle = "Clear or adjust filters.",
                        ) {
                            FilledTonalButton(
                                onClick = { onUpdateFilter { BrowserFilterState() } },
                                shape = CircleShape,
                            ) { Text("Reset filters") }
                        }
                    }
                }
            } else {
                items(
                    items = filteredCards,
                    key = { it.id },
                    contentType = { "question_card_row" },
                ) { card ->
                    val st = srsMap[card.id]
                    val att = attemptMap[card.id]
                    val isBm = card.id in bookmarks
                    val flagIdx = (st?.flagColor ?: 0) - 1
                    val isSelected = card.id in selectedIds

                    val flagColor = if (flagIdx in AnkiFlagColors.indices) AnkiFlagColors[flagIdx].second else null
                    val badge = SpacedRepetitionEngine.dueBadgeText(st, now)
                    val (bBg, bFg) = when {
                        badge == "Due" -> extras.warnContainer to extras.warn
                        badge == "Suspended" || badge == "Buried" -> MaterialTheme.colorScheme.surfaceContainerHighest to MaterialTheme.colorScheme.onSurfaceVariant
                        att != null && !att.lastCorrect -> extras.badContainer to extras.bad
                        att != null && att.lastCorrect -> extras.goodContainer to extras.good
                        else -> MaterialTheme.colorScheme.surfaceContainerHigh to MaterialTheme.colorScheme.onSurfaceVariant
                    }

                    Surface(
                        shape = MaterialTheme.shapes.medium,
                        color = MaterialTheme.colorScheme.surfaceContainerLow,
                        border = BorderStroke(1.dp, extras.glassBorder),
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(MaterialTheme.shapes.medium)
                            .combinedClickable(
                                onClick = {
                                    if (selecting) {
                                        selectedIds = if (isSelected) selectedIds - card.id else selectedIds + card.id
                                    } else {
                                        onOpenDetail(card.id, navContextIds)
                                    }
                                },
                                onLongClick = {
                                    selecting = true
                                    selectedIds = selectedIds + card.id
                                },
                            )
                            .testTag("card_row_${card.id}"),
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .drawBehind {
                                    if (flagColor != null) {
                                        drawRect(
                                            color = flagColor,
                                            size = Size(4.dp.toPx(), size.height),
                                        )
                                    }
                                }
                                .padding(
                                    start = if (flagColor != null) 16.dp else 14.dp,
                                    end = 14.dp,
                                    top = 13.dp,
                                    bottom = 13.dp,
                                ),
                            horizontalArrangement = Arrangement.spacedBy(10.dp),
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            if (selecting) {
                                Icon(
                                    imageVector = if (isSelected) Icons.Rounded.CheckCircle else Icons.Outlined.RadioButtonUnchecked,
                                    contentDescription = if (isSelected) "Selected" else "Not selected",
                                    tint = if (isSelected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant,
                                    modifier = Modifier.size(22.dp),
                                )
                            }
                            Column(
                                modifier = Modifier.weight(1f),
                                verticalArrangement = Arrangement.spacedBy(8.dp),
                            ) {
                                Text(
                                    text = card.q,
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurface,
                                    maxLines = 2,
                                    overflow = TextOverflow.Ellipsis,
                                )
                                FlowRow(
                                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                                    verticalArrangement = Arrangement.spacedBy(4.dp),
                                ) {
                                    StatusPill(
                                        text = card.group,
                                        containerColor = MaterialTheme.colorScheme.primaryContainer,
                                        contentColor = MaterialTheme.colorScheme.onPrimaryContainer,
                                    )
                                    if (card.subjectArea.isNotBlank()) {
                                        StatusPill(
                                            text = card.subjectArea,
                                            containerColor = MaterialTheme.colorScheme.surfaceContainerHigh,
                                            contentColor = MaterialTheme.colorScheme.onSurfaceVariant,
                                        )
                                    }
                                    StatusPill(badge, bBg, bFg)
                                    if (card.edited) {
                                        StatusPill("Edited", extras.infoContainer, extras.info)
                                    }
                                    if (isBm) {
                                        Icon(
                                            imageVector = Icons.Rounded.Bookmark,
                                            contentDescription = "Bookmarked",
                                            tint = extras.warn,
                                            modifier = Modifier
                                                .size(16.dp)
                                                .align(Alignment.CenterVertically),
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        }

        // Bottom Bulk Action Bar when multi-selecting
        if (selecting) {
            Surface(
                color = MaterialTheme.colorScheme.surfaceContainerHigh,
                tonalElevation = 4.dp,
                shape = QBankTheme.shapes.dockTop,
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .fillMaxWidth()
                    .padding(bottom = contentPadding.calculateBottomPadding())
                    .testTag("cards_bulk_bar"),
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 12.dp, vertical = 8.dp),
                    horizontalArrangement = Arrangement.SpaceEvenly,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    BulkBarButton(
                        icon = Icons.Outlined.DriveFileMove,
                        label = "Move",
                        enabled = selectedIds.isNotEmpty(),
                        onClick = { showBulkMoveSheet = true },
                        testTag = "bulk_btn_move",
                    )
                    BulkBarButton(
                        icon = Icons.Rounded.Flag,
                        label = "Flag",
                        enabled = selectedIds.isNotEmpty(),
                        onClick = { showBulkFlagSheet = true },
                        testTag = "bulk_btn_flag",
                    )
                    BulkBarButton(
                        icon = Icons.Rounded.Block,
                        label = if (allSelectedSuspended) "Unsuspend" else "Suspend",
                        enabled = selectedIds.isNotEmpty(),
                        onClick = { onBulkSetSuspended(selectedList, !allSelectedSuspended) },
                        testTag = "bulk_btn_suspend",
                    )
                    BulkBarButton(
                        icon = Icons.Rounded.MoreVert,
                        label = "More",
                        enabled = true,
                        onClick = { showBulkMoreSheet = true },
                        testTag = "bulk_btn_more",
                    )
                }
            }
        }
        }
    }

    if (showMakeSetDialog) {
        MakeReviewSetDialog(
            cardCount = filteredCards.size,
            defaultName = defaultSetName,
            onDismiss = { showMakeSetDialog = false },
            onConfirm = { chosenName ->
                onMakeReviewSet(chosenName, filteredCards.map { it.id })
                showMakeSetDialog = false
            },
        )
    }

    if (showOptionsSheet) {
        BrowserOptionsSheet(
            filter = filter,
            savedSearchCount = savedSearches.size,
            onDismiss = { showOptionsSheet = false },
            onOpenSavedSearches = { showSavedSearchesSheet = true },
            onOpenSearchTips = { showSearchTipsSheet = true },
            onSetFlagFilter = { flag -> onUpdateFilter { it.copy(flagFilter = flag) } },
            onToggleDuplicates = { enabled -> onUpdateFilter { it.copy(duplicatesOnly = enabled) } },
            onResetAll = { onUpdateFilter { BrowserFilterState() } },
        )
    }

    if (showSavedSearchesSheet) {
        SavedSearchesSheet(
            savedSearches = savedSearches,
            currentFilter = filter,
            onDismiss = { showSavedSearchesSheet = false },
            onSaveCurrent = onSaveBrowserSearch,
            onApply = onApplyBrowserSearch,
            onDelete = onDeleteBrowserSearch,
        )
    }

    if (showSearchTipsSheet) {
        SearchTipsSheet(
            onDismiss = { showSearchTipsSheet = false },
            onInsertToken = { token ->
                onUpdateFilter { cur ->
                    val next = if (cur.query.isBlank()) token else "${cur.query.trimEnd()} $token"
                    cur.copy(query = next)
                }
            },
        )
    }

    if (showBulkFlagSheet) {
        BulkFlagSheet(
            selectedCount = selectedIds.size,
            onDismiss = { showBulkFlagSheet = false },
            onSelectFlag = { code -> onBulkSetFlag(selectedList, code) },
        )
    }

    if (showBulkMoveSheet) {
        val firstCard = selectedCards.firstOrNull()
        BulkMoveTopicSheet(
            selectedCount = selectedIds.size,
            outline = outline,
            topicTree = topicTree,
            initialArea = firstCard?.subjectArea.orEmpty(),
            initialTopic = firstCard?.topic.orEmpty(),
            initialSubtopic = firstCard?.subtopic.orEmpty(),
            initialSubsubtopic = firstCard?.subsubtopic.orEmpty(),
            onDismiss = { showBulkMoveSheet = false },
            onApply = { area, topic, sub, ss ->
                onBulkMoveToTopic(selectedList, area, topic, sub, ss)
            },
        )
    }

    if (showBulkMoreSheet) {
        BulkMoreActionsSheet(
            selectedCount = selectedIds.size,
            totalVisibleCount = filteredCards.size,
            onDismiss = { showBulkMoreSheet = false },
            onSelectAllVisible = { selectedIds = filteredCards.mapTo(LinkedHashSet()) { it.id } },
            onClearSelection = {
                selecting = false
                selectedIds = emptySet()
            },
            onBury = { onBulkSetBuried(selectedList, true) },
            onUnbury = { onBulkSetBuried(selectedList, false) },
            onOpenSetDue = { if (selectedIds.isNotEmpty()) showBulkDueSheet = true },
            onForget = { onBulkForgetSrs(selectedList) },
            onOpenChangeType = { if (selectedIds.isNotEmpty()) showBulkTypeSheet = true },
            onOpenFindReplace = { if (selectedIds.isNotEmpty()) showBulkReplaceSheet = true },
            onBookmarkAll = { onBulkSetBookmarks(selectedList, true) },
            onUnbookmarkAll = { onBulkSetBookmarks(selectedList, false) },
        )
    }

    if (showBulkDueSheet) {
        BulkDueDateSheet(
            selectedCount = selectedIds.size,
            onDismiss = { showBulkDueSheet = false },
            onApply = { range -> onBulkSetDueRange(selectedList, range) },
        )
    }

    if (showBulkTypeSheet) {
        BulkCardTypeSheet(
            selectedCount = selectedIds.size,
            onDismiss = { showBulkTypeSheet = false },
            onApply = { type -> onBulkChangeCardType(selectedList, type) },
        )
    }

    if (showBulkReplaceSheet) {
        BulkFindReplaceSheet(
            selectedCards = selectedCards,
            onDismiss = { showBulkReplaceSheet = false },
            onApply = { find, rep, scope, matchCase ->
                onBulkFindAndReplace(selectedList, find, rep, scope, matchCase)
            },
        )
    }

    if (showSubjectSheet) {
        val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
        val levels = remember(topicTree, filter.taxSel) {
            Taxonomy.levelOptions(topicTree, filter.taxSel)
        }
        ModalBottomSheet(
            onDismissRequest = { showSubjectSheet = false },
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
                verticalArrangement = Arrangement.spacedBy(14.dp),
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text("Subject filter", style = MaterialTheme.typography.titleLarge)
                        if (filter.taxSel.isNotEmpty()) {
                            Text(
                                text = Taxonomy.summarizeSelection(filter.taxSel),
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                maxLines = 2,
                                overflow = TextOverflow.Ellipsis,
                            )
                        }
                    }
                    if (filter.taxSel.isNotEmpty() || filter.boardGroup != null || filter.subjectArea != null) {
                        TextButton(
                            onClick = {
                                onUpdateFilter { it.copy(boardGroup = null, subjectArea = null, taxSel = emptySet()) }
                            },
                        ) { Text("Clear") }
                    }
                }

                // Level 1: Board group (only when multiple groups are present)
                if (levels.groups.size > 1) {
                    CascadeChipGroup(
                        heading = "BOARD GROUP",
                        nodes = levels.groups,
                        chosen = filter.taxSel,
                        nf = nf,
                        onToggle = { node ->
                            onUpdateFilter { cur ->
                                cur.copy(
                                    boardGroup = null,
                                    subjectArea = null,
                                    taxSel = Taxonomy.toggle(cur.taxSel, node),
                                )
                            }
                        },
                    )
                }

                // Level 2: Subject
                if (levels.subjects.isNotEmpty()) {
                    CascadeChipGroup(
                        heading = "SUBJECT",
                        nodes = levels.subjects,
                        chosen = filter.taxSel,
                        nf = nf,
                        onToggle = { node ->
                            onUpdateFilter { cur ->
                                cur.copy(
                                    boardGroup = null,
                                    subjectArea = null,
                                    taxSel = Taxonomy.toggle(cur.taxSel, node),
                                )
                            }
                        },
                    )
                }

                // Level 3: Topic
                if (levels.topics.isNotEmpty()) {
                    CascadeChipGroup(
                        heading = "TOPIC",
                        nodes = levels.topics,
                        chosen = filter.taxSel,
                        nf = nf,
                        onToggle = { node ->
                            onUpdateFilter { cur ->
                                cur.copy(
                                    boardGroup = null,
                                    subjectArea = null,
                                    taxSel = Taxonomy.toggle(cur.taxSel, node),
                                )
                            }
                        },
                    )
                }

                // Level 4: Subtopic
                if (levels.subtopics.isNotEmpty()) {
                    CascadeChipGroup(
                        heading = "SUBTOPIC",
                        nodes = levels.subtopics,
                        chosen = filter.taxSel,
                        nf = nf,
                        onToggle = { node ->
                            onUpdateFilter { cur ->
                                cur.copy(
                                    boardGroup = null,
                                    subjectArea = null,
                                    taxSel = Taxonomy.toggle(cur.taxSel, node),
                                )
                            }
                        },
                    )
                }

                // Level 5: Sub-subtopic
                if (levels.subsubtopics.isNotEmpty()) {
                    CascadeChipGroup(
                        heading = "SUB-SUBTOPIC",
                        nodes = levels.subsubtopics,
                        chosen = filter.taxSel,
                        nf = nf,
                        onToggle = { node ->
                            onUpdateFilter { cur ->
                                cur.copy(
                                    boardGroup = null,
                                    subjectArea = null,
                                    taxSel = Taxonomy.toggle(cur.taxSel, node),
                                )
                            }
                        },
                    )
                }

                Button(
                    onClick = { showSubjectSheet = false },
                    shape = CircleShape,
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(min = 48.dp),
                ) {
                    Text("Show ${nf.format(filteredCards.size)}")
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

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun CascadeChipGroup(
    heading: String,
    nodes: List<TopicNode>,
    chosen: Set<String>,
    nf: NumberFormat,
    onToggle: (TopicNode) -> Unit,
) {
    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
        Text(
            text = heading,
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
        FlowRow(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp),
        ) {
            nodes.forEach { node ->
                val key = Taxonomy.nodeKey(node)
                val selected = key in chosen
                FilterChip(
                    selected = selected,
                    onClick = { onToggle(node) },
                    label = {
                        Text(
                            text = "${node.name} (${nf.format(node.cardIds.size)})",
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                        )
                    },
                    shape = QBankTheme.shapes.pill,
                    colors = QBankDefaults.filterChipColors(),
                )
            }
        }
    }
}

@Composable
fun CardsSetsHomeScreen(
    studyMode: StudyMode,
    metrics: TodayMetrics,
    savedSets: List<SavedReviewSet>,
    setMatchCounts: Map<String, Int>,
    contentPadding: PaddingValues,
    onStartDueReview: () -> Unit,
    onOpenCardBrowser: () -> Unit,
    onBrowseSubjects: () -> Unit,
    onStartQuickQuiz: (Int, String?, String) -> Unit,
    onStartBookmarks: () -> Unit,
    onStartMistakes: () -> Unit,
    onOpenSetEditor: (String?) -> Unit,
    onContinueOrStartSet: (SavedReviewSet) -> Unit,
    onRestartSet: (SavedReviewSet) -> Unit,
    onRedealRestSet: (SavedReviewSet) -> Unit,
    onDeleteSavedSet: (String) -> Unit,
    listState: LazyListState = rememberLazyListState(),
    modifier: Modifier = Modifier,
) {
    val nf = remember { NumberFormat.getIntegerInstance() }
    val extras = QBankTheme.extras
    var menuSet by remember { mutableStateOf<SavedReviewSet?>(null) }
    var deleteConfirmSet by remember { mutableStateOf<SavedReviewSet?>(null) }

    LazyColumn(
        state = listState,
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(
            start = 16.dp,
            end = 16.dp,
            top = contentPadding.calculateTopPadding() + 8.dp,
            bottom = contentPadding.calculateBottomPadding() + 28.dp,
        ),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        // Slim daily review bar
        item(key = "cards_daily_srs") {
            Surface(
                onClick = onStartDueReview,
                shape = MaterialTheme.shapes.large,
                color = MaterialTheme.colorScheme.surfaceContainerLow,
                border = BorderStroke(1.dp, extras.glassBorder),
                modifier = Modifier.fillMaxWidth(),
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 14.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                        Text(
                            text = if (metrics.dueCount > 0) "${nf.format(metrics.dueCount)} due" else "All caught up",
                            style = MaterialTheme.typography.titleMedium,
                        )
                        Text(
                            text = "${nf.format(metrics.inRotationCount)} in rotation",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }
                    Spacer(Modifier.width(12.dp))
                    Button(
                        onClick = onStartDueReview,
                        shape = CircleShape,
                        modifier = Modifier
                            .heightIn(min = 42.dp)
                            .testTag("review_start_due_button"),
                    ) {
                        Icon(Icons.Rounded.PlayArrow, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(Modifier.width(4.dp))
                        Text("Study")
                    }
                }
            }
        }

        // Primary Card Sets section
        item(key = "cards_sets_header") {
            SectionHeader(
                title = "Card sets",
                actionLabel = "+ New set",
                onAction = { onOpenSetEditor(null) },
            )
        }

        if (savedSets.isEmpty()) {
            item(key = "cards_sets_empty") {
                EmptyStateBlock(
                    icon = Icons.Rounded.Style,
                    title = "No card sets",
                    subtitle = "Filter by subject, bookmarks, or mistakes.",
                ) {
                    FilledTonalButton(
                        onClick = { onOpenSetEditor(null) },
                        shape = CircleShape,
                        modifier = Modifier.testTag("review_new_set_button"),
                    ) {
                        Icon(Icons.Rounded.Add, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(Modifier.width(6.dp))
                        Text("New set")
                    }
                }
            }
        } else {
            items(savedSets, key = { "set_${it.id}" }) { set ->
                val matchCount = setMatchCounts[set.id] ?: (set.cardIds?.size ?: 0)
                val totalInRun = set.runQueue.size.coerceAtLeast(1)
                val done = set.runDoneCount
                val left = (totalInRun - done).coerceAtLeast(0)
                Surface(
                    onClick = { onContinueOrStartSet(set) },
                    shape = MaterialTheme.shapes.large,
                    color = MaterialTheme.colorScheme.surfaceContainerLow,
                    border = BorderStroke(1.dp, extras.glassBorder),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("set_primary_${set.id}"),
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(start = 16.dp, end = 6.dp, top = 12.dp, bottom = 12.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                        ) {
                            Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                                Text(
                                    text = set.name,
                                    style = MaterialTheme.typography.titleMedium,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis,
                                )
                                Text(
                                    text = if (set.hasActiveRun) {
                                        "$done/$totalInRun · ${set.runRightCount} right"
                                    } else {
                                        "${nf.format(matchCount)} cards · ${ReviewSetEngine.describeSet(set)}"
                                    },
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis,
                                )
                            }
                            StatusPill(
                                text = if (set.hasActiveRun) "$left left" else nf.format(matchCount),
                                containerColor = if (set.hasActiveRun) MaterialTheme.colorScheme.primaryContainer
                                else MaterialTheme.colorScheme.surfaceContainerHigh,
                                contentColor = if (set.hasActiveRun) MaterialTheme.colorScheme.onPrimaryContainer
                                else MaterialTheme.colorScheme.onSurfaceVariant,
                            )
                            IconButton(
                                onClick = { menuSet = set },
                                modifier = Modifier.testTag("set_menu_${set.id}"),
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.MoreVert,
                                    contentDescription = "Options for ${set.name}",
                                    tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                )
                            }
                        }

                        if (set.hasActiveRun) {
                            LinearProgressIndicator(
                                progress = { (done.toFloat() / totalInRun.toFloat()).coerceIn(0f, 1f) },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(end = 10.dp)
                                    .height(3.dp)
                                    .clip(CircleShape),
                                color = MaterialTheme.colorScheme.primary,
                                trackColor = MaterialTheme.colorScheme.surfaceContainerHighest,
                            )
                        }
                    }
                }
            }
        }

        // Secondary card browser & quick access
        item(key = "cards_browse_section") {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                SectionHeader(title = "Browse")
                Surface(
                    shape = MaterialTheme.shapes.large,
                    color = MaterialTheme.colorScheme.surfaceContainerLow,
                    border = BorderStroke(1.dp, extras.glassBorder),
                ) {
                    Column(modifier = Modifier.fillMaxWidth()) {
                        QuickDeckRow(
                            title = "All cards",
                            subtitle = "${nf.format(metrics.totalCards)} cards",
                            badge = "Browse",
                            testTag = "cards_open_browser_row",
                            onClick = onOpenCardBrowser,
                        )
                        HorizontalDivider(Modifier.padding(horizontal = 16.dp), color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f))
                        QuickDeckRow(
                            title = "By subject",
                            subtitle = "Topic outline",
                            badge = "Tree",
                            testTag = "cards_browse_subjects_row",
                            onClick = onBrowseSubjects,
                        )
                        HorizontalDivider(Modifier.padding(horizontal = 16.dp), color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f))
                        QuickDeckRow(
                            title = "Quick 15",
                            subtitle = "15 random",
                            badge = "Quiz",
                            testTag = "cards_mode_sprint_row",
                        ) {
                            onStartQuickQuiz(15, studyMode.code, "${studyMode.code} Quick 15")
                        }
                        HorizontalDivider(Modifier.padding(horizontal = 16.dp), color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f))
                        QuickDeckRow("Bookmarks", "${nf.format(metrics.bookmarkCount)} saved", "Saved") {
                            onStartBookmarks()
                        }
                        HorizontalDivider(Modifier.padding(horizontal = 16.dp), color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f))
                        QuickDeckRow("Mistakes", "${nf.format(metrics.mistakeCount)} missed", "Retry") {
                            onStartMistakes()
                        }
                    }
                }
            }
        }
    }

    menuSet?.let { activeSet ->
        SetOptionsSheet(
            set = activeSet,
            onDismiss = { menuSet = null },
            onContinue = {
                menuSet = null
                onContinueOrStartSet(activeSet)
            },
            onEdit = {
                menuSet = null
                onOpenSetEditor(activeSet.id)
            },
            onRedealRest = {
                menuSet = null
                onRedealRestSet(activeSet)
            },
            onRestart = {
                menuSet = null
                onRestartSet(activeSet)
            },
            onDelete = {
                menuSet = null
                deleteConfirmSet = activeSet
            },
        )
    }

    deleteConfirmSet?.let { target ->
        AlertDialog(
            onDismissRequest = { deleteConfirmSet = null },
            title = { Text("Delete \"${target.name}\"?") },
            text = { Text("Card progress is kept.") },
            confirmButton = {
                TextButton(
                    onClick = {
                        onDeleteSavedSet(target.id)
                        deleteConfirmSet = null
                    },
                ) { Text("Delete", color = extras.bad) }
            },
            dismissButton = {
                TextButton(onClick = { deleteConfirmSet = null }) { Text("Cancel") }
            },
        )
    }
}

@Composable
private fun QuickDeckRow(
    title: String,
    subtitle: String,
    badge: String,
    testTag: String = "",
    onClick: () -> Unit,
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .heightIn(min = 60.dp)
            .padding(horizontal = 16.dp, vertical = 12.dp)
            .then(if (testTag.isNotEmpty()) Modifier.testTag(testTag) else Modifier),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(title, style = MaterialTheme.typography.titleSmall)
            Text(
                text = subtitle,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
        }
        StatusPill(
            text = badge,
            containerColor = MaterialTheme.colorScheme.primaryContainer,
            contentColor = MaterialTheme.colorScheme.onPrimaryContainer,
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun SetOptionsSheet(
    set: SavedReviewSet,
    onDismiss: () -> Unit,
    onContinue: () -> Unit,
    onEdit: () -> Unit,
    onRedealRest: () -> Unit,
    onRestart: () -> Unit,
    onDelete: () -> Unit,
) {
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState,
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
            Text(set.name, style = MaterialTheme.typography.titleLarge, maxLines = 2, overflow = TextOverflow.Ellipsis)
            Text(
                text = ReviewSetEngine.describeSet(set),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
            Spacer(Modifier.height(8.dp))

            if (set.hasActiveRun) {
                SetSheetActionRow(
                    icon = Icons.Rounded.PlayArrow,
                    title = "Continue (${set.runDoneCount}/${set.runQueue.size})",
                    subtitle = "",
                    onClick = onContinue,
                )
            }
            SetSheetActionRow(
                icon = Icons.Outlined.Edit,
                title = "Edit set",
                subtitle = "",
                onClick = onEdit,
            )
            if (set.hasActiveRun && set.runDoneCount > 0) {
                SetSheetActionRow(
                    icon = Icons.Outlined.Shuffle,
                    title = "Redeal remaining",
                    subtitle = "",
                    onClick = onRedealRest,
                )
            }
            SetSheetActionRow(
                icon = Icons.Outlined.Replay,
                title = "Restart",
                subtitle = "",
                onClick = onRestart,
            )
            HorizontalDivider(modifier = Modifier.padding(vertical = 6.dp), color = MaterialTheme.colorScheme.outlineVariant)
            SetSheetActionRow(
                icon = Icons.Outlined.Delete,
                title = "Delete",
                subtitle = "",
                tint = QBankTheme.extras.bad,
                onClick = onDelete,
            )
        }
    }
}

@Composable
private fun SetSheetActionRow(
    icon: ImageVector,
    title: String,
    subtitle: String,
    tint: Color = MaterialTheme.colorScheme.primary,
    onClick: () -> Unit,
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(MaterialTheme.shapes.small)
            .clickable(onClick = onClick)
            .heightIn(min = 50.dp)
            .padding(horizontal = 8.dp, vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(14.dp),
    ) {
        Icon(imageVector = icon, contentDescription = title, tint = tint, modifier = Modifier.size(22.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(title, style = MaterialTheme.typography.titleSmall, color = if (tint == QBankTheme.extras.bad) tint else MaterialTheme.colorScheme.onSurface)
            if (subtitle.isNotBlank()) {
                Text(subtitle, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant, maxLines = 2, overflow = TextOverflow.Ellipsis)
            }
        }
    }
}

@Composable
private fun BulkBarButton(
    icon: ImageVector,
    label: String,
    enabled: Boolean,
    onClick: () -> Unit,
    testTag: String,
) {
    val contentColor = if (enabled) MaterialTheme.colorScheme.onSurface else MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.45f)
    Column(
        modifier = Modifier
            .clip(MaterialTheme.shapes.small)
            .clickable(enabled = enabled, onClick = onClick)
            .heightIn(min = 48.dp)
            .padding(horizontal = 12.dp, vertical = 4.dp)
            .testTag(testTag),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
    ) {
        Icon(imageVector = icon, contentDescription = label, tint = contentColor, modifier = Modifier.size(20.dp))
        Text(text = label, style = MaterialTheme.typography.labelSmall, color = contentColor)
    }
}

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun QuestionDetailScreen(
    card: QuestionCard,
    listIds: List<String>,
    allCards: List<QuestionCard>,
    outline: Taxonomy.Outline,
    topicTree: List<TopicNode>,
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
    onQuickUpdateTags: (String, Map<String, String>, String?) -> Unit,
    onRenameOrDeleteTag: (
        level: FiledUnder.TagLevel,
        subject: String,
        topic: String,
        subtopic: String,
        oldName: String,
        newName: String,
    ) -> Unit,
    readPackTitle: String? = null,
    onOpenReadPack: (() -> Unit)? = null,
) {
    BackHandler(onBack = onBack)
    val extras = QBankTheme.extras
    var showAnswer by remember(card.id) { mutableStateOf(true) }
    var showCardSheet by remember { mutableStateOf(false) }
    var showNoteBox by remember(card.id) { mutableStateOf(false) }
    var showVerificationNote by remember(card.id) { mutableStateOf(false) }
    var noteDraft by remember(card.id, userNote) { mutableStateOf(userNote) }

    val idx = listIds.indexOf(card.id)
    val prevId = if (idx > 0) listIds[idx - 1] else null
    val nextId = if (idx in 0 until listIds.lastIndex) listIds[idx + 1] else null

    val order = remember(card.id, settings.shuffleOptions, settings.shuffleSeed) {
        OptionShuffler.optionOrder(card, settings.shuffleOptions, settings.shuffleSeed)
    }
    val alphabet = "ABCDEFGH"
    val flagIdx = (srsState?.flagColor ?: 0) - 1
    val flagColor = AnkiFlagColors.getOrNull(flagIdx)?.second

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = if (idx >= 0 && listIds.size > 1) "${idx + 1} / ${listIds.size}" else card.subjectArea.ifBlank { "Card" },
                        style = MaterialTheme.typography.titleMedium,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onBack, modifier = Modifier.testTag("detail_back_button")) {
                        Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Back")
                    }
                },
                actions = {
                    IconButton(onClick = { onOpenEditor(card) }, modifier = Modifier.testTag("detail_edit_button")) {
                        Icon(Icons.Outlined.Edit, contentDescription = "Edit card")
                    }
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
                            .padding(horizontal = 16.dp, vertical = 8.dp),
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
                        ) { Text(if (showAnswer) "Hide" else "Show") }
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
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 14.dp, vertical = 10.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                Surface(
                    shape = RoundedCornerShape(26.dp),
                    color = MaterialTheme.colorScheme.surfaceContainerLow,
                    border = BorderStroke(1.dp, extras.glassBorder),
                    modifier = Modifier
                        .widthIn(max = 600.dp)
                        .fillMaxWidth(),
                ) {
                    Column(modifier = Modifier.fillMaxWidth()) {
                        if (flagColor != null) {
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(4.dp)
                                    .background(flagColor),
                            )
                        }

                        // Question stem + choices
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 20.dp, vertical = 22.dp),
                            verticalArrangement = Arrangement.spacedBy(16.dp),
                        ) {
                            val isShortStem = card.q.length < 110 && '\n' !in card.q
                            Text(
                                text = card.q,
                                style = MaterialTheme.typography.bodyLarge.copy(
                                    fontSize = if (isShortStem) 20.sp else 18.sp,
                                    lineHeight = if (isShortStem) 29.sp else 27.sp,
                                    fontWeight = FontWeight.Medium,
                                ),
                                textAlign = if (isShortStem) TextAlign.Center else TextAlign.Start,
                                color = MaterialTheme.colorScheme.onSurface,
                                modifier = Modifier.fillMaxWidth(),
                            )

                            if (card.isMcq) {
                                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                    order.forEachIndexed { i, src ->
                                        val isCorrect = showAnswer && src in card.acceptedKeys
                                        val dispLetter = alphabet.getOrNull(i)?.toString() ?: src
                                        ChoiceRow(
                                            letter = dispLetter,
                                            state = if (isCorrect) ChoiceRowState.Correct else ChoiceRowState.Neutral,
                                            onClick = {},
                                            enabled = false,
                                            animateFeedback = false,
                                        ) {
                                            Text(
                                                text = card.choices[src].orEmpty(),
                                                style = MaterialTheme.typography.bodyMedium,
                                                color = if (isCorrect) extras.good else MaterialTheme.colorScheme.onSurface,
                                            )
                                        }
                                    }
                                }
                            }
                        }

                        if (showAnswer) {
                            val hint = remember(card, settings.shuffleOptions, settings.shuffleSeed) {
                                printedHintText(
                                    card = card,
                                    shuffleOptions = settings.shuffleOptions,
                                    shuffleSeed = settings.shuffleSeed,
                                    choicesShown = card.isMcq,
                                )
                            }
                            val answerLine = remember(card, settings.shuffleOptions, settings.shuffleSeed) {
                                formatRevealedAnswerLine(
                                    card = card,
                                    shuffleOptions = settings.shuffleOptions,
                                    shuffleSeed = settings.shuffleSeed,
                                    choicesShown = card.isMcq,
                                )
                            }
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 20.dp),
                                verticalArrangement = Arrangement.spacedBy(10.dp),
                            ) {
                                HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.65f))
                                Text(
                                    text = answerLine,
                                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.SemiBold),
                                    color = extras.good,
                                )
                                if (hint != null) {
                                    PrintedHintBanner(
                                        hint = hint,
                                        modifier = Modifier.testTag("detail_printed_hint"),
                                    )
                                }
                                if (card.isProblemType && card.choices.isNotEmpty()) {
                                    PrintedOptionsSection(
                                        card = card,
                                        shuffleOptions = settings.shuffleOptions,
                                        shuffleSeed = settings.shuffleSeed,
                                    )
                                }
                                if (card.basis.isNotBlank()) {
                                    Text(card.basis, style = MaterialTheme.typography.bodyMedium)
                                }
                                if (card.myNotes.isNotBlank()) {
                                    Text(card.myNotes, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                }
                                if (card.correction.isNotBlank()) {
                                    Text(card.correction, style = MaterialTheme.typography.bodySmall, color = extras.warn)
                                }

                                if (userNote.isNotBlank() && !showNoteBox) {
                                    Surface(
                                        onClick = { showNoteBox = true },
                                        shape = MaterialTheme.shapes.small,
                                        color = MaterialTheme.colorScheme.surfaceContainerHigh.copy(alpha = 0.7f),
                                        modifier = Modifier.fillMaxWidth(),
                                    ) {
                                        Text(
                                            text = userNote,
                                            style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.onSurface,
                                            modifier = Modifier.padding(10.dp),
                                        )
                                    }
                                }

                                FlowRow(
                                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                                    verticalArrangement = Arrangement.spacedBy(2.dp),
                                ) {
                                    TextButton(
                                        onClick = { showNoteBox = !showNoteBox },
                                        contentPadding = PaddingValues(horizontal = 10.dp, vertical = 4.dp),
                                    ) {
                                        Icon(Icons.Outlined.EditNote, contentDescription = null, modifier = Modifier.size(16.dp))
                                        Spacer(Modifier.width(4.dp))
                                        Text(if (userNote.isBlank()) "Note" else "Edit note", style = MaterialTheme.typography.labelMedium)
                                    }
                                    if (readPackTitle != null && onOpenReadPack != null) {
                                        TextButton(
                                            onClick = onOpenReadPack,
                                            contentPadding = PaddingValues(horizontal = 10.dp, vertical = 4.dp),
                                            modifier = Modifier.testTag("detail_read_pack_button"),
                                        ) {
                                            Icon(
                                                Icons.AutoMirrored.Rounded.MenuBook,
                                                contentDescription = "Read $readPackTitle",
                                                modifier = Modifier.size(16.dp),
                                            )
                                            Spacer(Modifier.width(4.dp))
                                            Text("Read pack", style = MaterialTheme.typography.labelMedium)
                                        }
                                    }
                                    if (card.flag.isNotBlank()) {
                                        VerificationNoteToggle(
                                            expanded = showVerificationNote,
                                            onToggle = { showVerificationNote = !showVerificationNote },
                                            modifier = Modifier.testTag("detail_verification_note"),
                                        )
                                    }
                                }

                                if (card.flag.isNotBlank()) {
                                    VerificationNoteBody(
                                        flag = card.flag,
                                        expanded = showVerificationNote,
                                    )
                                }

                                AnimatedVisibility(visible = showNoteBox) {
                                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                        OutlinedTextField(
                                            value = noteDraft,
                                            onValueChange = { noteDraft = it },
                                            placeholder = { Text("Personal note…") },
                                            modifier = Modifier.fillMaxWidth(),
                                            minLines = 2,
                                            shape = MaterialTheme.shapes.medium,
                                        )
                                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                            FilledTonalButton(
                                                onClick = {
                                                    onSaveUserNote(card.id, noteDraft)
                                                    showNoteBox = false
                                                },
                                                shape = CircleShape,
                                            ) { Text("Save") }
                                            TextButton(onClick = { showNoteBox = false }) { Text("Cancel") }
                                        }
                                    }
                                }
                                Spacer(Modifier.height(4.dp))
                            }
                        }

                        // Real-time editable tag row at bottom of card
                        HorizontalDivider(
                            modifier = Modifier.padding(horizontal = 16.dp),
                            color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.4f),
                        )
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 14.dp, vertical = 12.dp),
                            verticalArrangement = Arrangement.spacedBy(4.dp),
                        ) {
                            CardTagRow(
                                card = card,
                                allCards = allCards,
                                outline = outline,
                                topicTree = topicTree,
                                onQuickUpdateTags = { fields, msg ->
                                    onQuickUpdateTags(card.id, fields, msg)
                                },
                                onRenameOrDeleteTag = onRenameOrDeleteTag,
                            )
                            if (card.edited) {
                                Text(
                                    text = "Edited",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = extras.info,
                                    modifier = Modifier.padding(start = 4.dp),
                                )
                            }
                        }
                    }
                }
                Spacer(Modifier.height(68.dp))
            }

            GoogleLookupFab(
                card = card,
                visible = showAnswer,
                modifier = Modifier
                    .align(Alignment.BottomEnd)
                    .padding(end = 16.dp, bottom = 12.dp)
                    .testTag("detail_lookup_button"),
            )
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
            OutlinedTextField(value = a, onValueChange = { a = it }, label = { Text("A") }, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(value = b, onValueChange = { b = it }, label = { Text("B") }, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(value = c, onValueChange = { c = it }, label = { Text("C") }, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(value = d, onValueChange = { d = it }, label = { Text("D") }, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(value = answer, onValueChange = { answer = it.uppercase().take(1) }, label = { Text("Answer (A–D)") }, singleLine = true, modifier = Modifier.fillMaxWidth())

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
            }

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
