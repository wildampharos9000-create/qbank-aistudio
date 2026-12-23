package com.example.viewmodel

import com.example.domain.CardFilterPreset
import com.example.domain.CardSortOption
import com.example.domain.DrillGradeResult
import com.example.domain.DrillPack
import com.example.domain.DrillTier
import com.example.domain.InstantiatedDrillItem
import com.example.domain.MathExpressionState
import com.example.domain.PrimerNoteMeta
import com.example.domain.QuestionCard
import com.example.domain.ReadMore
import com.example.domain.StudyLoopResolver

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
    data class NoteReader(val note: PrimerNoteMeta, val heading: String? = null) : ActiveOverlay
    data class QuestionDetail(val cardId: String, val listIds: List<String>) : ActiveOverlay
    data object GlobalSearch : ActiveOverlay
    data object Settings : ActiveOverlay
    data object TopicBrowser : ActiveOverlay
    data class SetEditor(val setId: String?) : ActiveOverlay
    data class DrillSetEditor(val setId: String?) : ActiveOverlay
    data object CardBrowser : ActiveOverlay
}

data class LectureDrillAiUiState(
    val isGenerating: Boolean = false,
    val statusMessage: String = "",
    val errorMessage: String? = null,
    val pendingRenameCustomDrillId: String? = null,
    val pendingRenameDefaultTitle: String = "",
)

data class BoardGroupStat(
    val group: String,
    val label: String,
    val total: Int,
    val tried: Int,
    val accuracyPct: Int?,
)

data class SubjectProgressStat(
    val group: String,
    val subject: String,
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
    val activeGroupStat: BoardGroupStat? = null,
    val subjectStats: List<SubjectProgressStat> = emptyList(),
)

data class SessionHistoryEntry(
    val index: Int,
    val cardId: String,
    val previousSrs: com.example.domain.SrsState?,
    val srsWasSaved: Boolean,
    val attemptRecorded: Boolean,
    val prevRelearnIds: Set<String>,
    val prevAgainCount: Int,
    val prevAnsweredCount: Int,
    val prevCorrectCount: Int,
    val prevResults: Map<String, Boolean>,
    val prevCardIds: List<String>,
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
    val relearnIds: Set<String> = emptySet(),
    val againCount: Int = 0,
    val history: List<SessionHistoryEntry> = emptyList(),
    val attemptRecordedForCurrent: Boolean = false,
) {
    val currentCardId: String? get() = cardIds.getOrNull(currentIndex)
    val total: Int get() = cardIds.size
    val canUndo: Boolean get() = history.isNotEmpty()
    val remainingCardIds: List<String> get() = if (completed) emptyList() else cardIds.drop(currentIndex)
    val missedCardIds: List<String> get() = cardIds.distinct().filter { results[it] == false }
}

data class DrillFieldState(
    val label: String,
    val unit: String,
    val expr: String = "",
    val caretPos: Int = 0,
    val math: MathExpressionState = MathExpressionState(),
    val gradeResult: DrillGradeResult? = null,
    val locked: Boolean = false,
    val expectedDisplay: String = "",
)

data class ScratchPadState(
    val id: Int,
    val expr: String = "",
    val caretPos: Int = 0,
    val math: MathExpressionState = MathExpressionState(),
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
    val stemCollapsed: Boolean = false,
    val feedback: DrillFeedback? = null,
    val partSolved: Boolean = false,
    val keypadVisible: Boolean = true,
    val completed: Boolean = false,
    val solvedItemsCount: Int = 0,
    val recallRevealed: Boolean = false,
    val scopeTier: DrillTier? = null,
    val scopeSection: String? = null,
    /** Non-null when running a saved custom drill set (Phase 10c). */
    val customSetId: String? = null,
    val customSetTier: DrillTier? = null,
    val plannedCount: Int = items.size,
    val itemReps: List<Int> = List(items.size) { 0 },
    val itemElapsedSec: Int = 0,
    val itemTimerStopped: Boolean = false,
    val itemHadWrongTry: Boolean = false,
    val itemPeekedHint: Boolean = false,
    val totalElapsedSec: Int = 0,
    val completedOriginalCount: Int = 0,
    val missedPackIds: Set<String> = emptySet(),
    val missedFormulas: List<Pair<String, String>> = emptyList(),
    /** Background-resolved reading pack target for the current item (Phase 10b). */
    val readMoreTarget: ReadMore.Target? = null,
) {
    val currentItem: InstantiatedDrillItem? get() = items.getOrNull(itemIndex)
    val currentRep: Int get() = itemReps.getOrElse(itemIndex) { 0 }
    val isCustomSet: Boolean get() = customSetId != null
    val showItemTimer: Boolean
        get() = isCustomSet && (customSetTier == DrillTier.DIFFICULT || customSetTier == DrillTier.EXAM)

    /** What part of the pack this run covers, e.g. "Easy" or "Formulas from memory". */
    val scopeLabel: String? get() = customSetTier?.label ?: scopeTier?.label ?: scopeSection
    val currentPart get() = currentItem?.parts?.getOrNull(partIndex)
}

data class BrowserFilterState(
    val query: String = "",
    val boardGroup: String? = null,
    val subjectArea: String? = null,
    val taxSel: Set<String> = emptySet(),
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
    val targetHeading: String? = null,
    val initialScrollFraction: Float = 0f,
    val studyLoop: StudyLoopResolver.StudyLoopContext = StudyLoopResolver.StudyLoopContext(),
)

data class GlobalSearchResult(
    val query: String = "",
    val questions: List<QuestionCard> = emptyList(),
    val totalQuestionMatches: Int = 0,
    val notes: List<PrimerNoteMeta> = emptyList(),
)

data class SubjectFormulaSheetUiState(
    val visible: Boolean = false,
    val loading: Boolean = false,
    val subject: String = "",
    val items: List<com.example.domain.SubjectFormulaSheetEngine.SubjectFormulaItem> = emptyList(),
)
