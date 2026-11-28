package com.example.viewmodel

import com.example.domain.CardFilterPreset
import com.example.domain.CardSortOption
import com.example.domain.DrillGradeResult
import com.example.domain.DrillPack
import com.example.domain.DrillTier
import com.example.domain.InstantiatedDrillItem
import com.example.domain.PrimerNoteMeta
import com.example.domain.QuestionCard

enum class CardsPane(val label: String) {
    BROWSE("Browse"),
    SETS("Sets"),
}

enum class MainTab(val route: String, val label: String) {
    TODAY("today", "Today"),
    LIBRARY("library", "Library"),
    REVIEW("review", "Review"),
    DRILL("drill", "Drill"),
    CARDS("cards", "Cards"),
}

sealed interface ActiveOverlay {
    data object None : ActiveOverlay
    data object StudySession : ActiveOverlay
    data object DrillRunner : ActiveOverlay
    data class NoteReader(val note: PrimerNoteMeta) : ActiveOverlay
    data class QuestionDetail(val cardId: String, val listIds: List<String>) : ActiveOverlay
    data object GlobalSearch : ActiveOverlay
    data object Settings : ActiveOverlay
    data object TopicBrowser : ActiveOverlay
    data class SetEditor(val setId: String?) : ActiveOverlay
}

data class BoardGroupStat(
    val group: String,
    val label: String,
    val total: Int,
    val tried: Int,
    val accuracyPct: Int?,
)

data class TodayMetrics(
    val dueCount: Int = 0,
    val inRotationCount: Int = 0,
    val bookmarkCount: Int = 0,
    val mistakeCount: Int = 0,
    val flaggedCount: Int = 0,
    val editedCount: Int = 0,
    val totalCards: Int = 0,
    val groupStats: List<BoardGroupStat> = emptyList(),
)

data class StudySessionState(
    val title: String,
    val mode: String, // "srs" | "quiz" | "practice"
    val cardIds: List<String>,
    val currentIndex: Int = 0,
    val selectedSourceLetter: String? = null,
    val isRevealed: Boolean = false,
    val correctCount: Int = 0,
    val answeredCount: Int = 0,
    val completed: Boolean = false,
    val setId: String? = null,
    val results: Map<String, Boolean> = emptyMap(),
) {
    val currentCardId: String? get() = cardIds.getOrNull(currentIndex)
    val total: Int get() = cardIds.size
    val missedCardIds: List<String> get() = cardIds.filter { results[it] == false }
}

data class DrillFieldState(
    val label: String,
    val unit: String,
    val expr: String = "",
    val caretPos: Int = 0,
    val gradeResult: DrillGradeResult? = null,
    val locked: Boolean = false,
    val expectedDisplay: String = "",
)

data class ScratchPadState(
    val id: Int,
    val expr: String = "",
    val caretPos: Int = 0,
)

sealed interface DrillTarget {
    data class Answer(val index: Int) : DrillTarget
    data class Scratch(val id: Int) : DrillTarget
}

data class DrillFeedback(
    val tone: String, // "good" | "warn" | "bad"
    val title: String,
    val detail: String = "",
    val work: String = "",
)

data class DrillSessionState(
    val pack: DrillPack,
    val items: List<InstantiatedDrillItem>,
    val itemIndex: Int = 0,
    val partIndex: Int = 0,
    val fields: List<DrillFieldState> = emptyList(),
    val scratchPads: List<ScratchPadState> = emptyList(),
    val nextScratchId: Int = 1,
    val activeTarget: DrillTarget = DrillTarget.Answer(0),
    val ansMemory: Double? = null,
    val triesOnPart: Int = 0,
    val showHint: Boolean = false,
    val showGiven: Boolean = true,
    val feedback: DrillFeedback? = null,
    val partSolved: Boolean = false,
    val keypadVisible: Boolean = true,
    val completed: Boolean = false,
    val solvedItemsCount: Int = 0,
    val recallRevealed: Boolean = false,
    val scopeTier: DrillTier? = null,
    val scopeSection: String? = null,
) {
    val currentItem: InstantiatedDrillItem? get() = items.getOrNull(itemIndex)

    /** What part of the pack this run covers, e.g. "Easy" or "Formulas from memory". */
    val scopeLabel: String? get() = scopeTier?.label ?: scopeSection
    val currentPart get() = currentItem?.parts?.getOrNull(partIndex)
}

data class BrowserFilterState(
    val query: String = "",
    /** Picked filing-tree keys (board group › subject › topic › …), see Taxonomy.cascadeCardIds. */
    val taxSel: Set<String> = emptySet(),
    /** Older single-choice filters, still honoured for saved searches made before taxSel. */
    val boardGroup: String? = null,
    val subjectArea: String? = null,
    val preset: CardFilterPreset = CardFilterPreset.ALL,
    val sort: CardSortOption = CardSortOption.BANK,
    val flagFilter: Int? = null,
    val duplicatesOnly: Boolean = false,
)

data class NoteHeading(
    val level: Int,
    val title: String,
    val lineIndex: Int,
)

data class NoteReaderState(
    val meta: PrimerNoteMeta? = null,
    val body: String = "",
    val headings: List<NoteHeading> = emptyList(),
    val isLoading: Boolean = false,
)

data class GlobalSearchResult(
    val query: String = "",
    val questions: List<QuestionCard> = emptyList(),
    val totalQuestionMatches: Int = 0,
    val notes: List<PrimerNoteMeta> = emptyList(),
)
