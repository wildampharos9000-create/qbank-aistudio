package com.example.domain

/**
 * Pure-Kotlin state machine and rules for QBank's Fresh Start reset and
 * interactive setup procedure (with staged pop-ups and optional 5-tab tour).
 */
object SetupWizardEngine {

    /**
     * Incrementing this epoch triggers a one-time fresh-start reset on launch
     * for devices/builds that have not yet applied this epoch.
     */
    const val CURRENT_FRESH_START_EPOCH: Int = 2

    enum class SetupStep(
        val index: Int,
        val title: String,
        val shortLabel: String,
    ) {
        WELCOME(0, "Fresh Start Ready", "Welcome"),
        CONTENT(1, "Choose Your Content", "Content"),
        FOCUS_MODE(2, "Pick Your Focus Group", "Focus"),
        APPEARANCE(3, "Style & Reading Look", "Look"),
        STUDY_PACE(4, "Study Pace & Rules", "Pace"),
        SUMMARY(5, "Ready to Study", "Ready");

        companion object {
            fun fromIndex(index: Int): SetupStep =
                entries.firstOrNull { it.index == index } ?: WELCOME
        }
    }

    enum class TourStep(
        val index: Int,
        val tabRoute: String,
        val tabLabel: String,
        val title: String,
        val body: String,
        val tip: String,
    ) {
        TODAY(
            index = 0,
            tabRoute = "today",
            tabLabel = "Today",
            title = "Daily hub",
            body = "Check due cards, jump into Quick 10, and track subject progress.",
            tip = "Tap the mode pill in the top bar anytime to switch groups.",
        ),
        LIBRARY(
            index = 1,
            tabRoute = "library",
            tabLabel = "Library",
            title = "Notes & reading packs",
            body = "Read notes and packs offline and save sections with ★.",
            tip = "Reading position is saved per note.",
        ),
        REVIEW(
            index = 2,
            tabRoute = "review",
            tabLabel = "Review",
            title = "Ordered reviewers",
            body = "Follow reviewers and lectures in order and mark them done.",
            tip = "Use Continue to pick up where you left off.",
        ),
        DRILL(
            index = 3,
            tabRoute = "drill",
            tabLabel = "Drill",
            title = "Problem solving",
            body = "Practice calculations with fresh numbers, hints, and a math keypad.",
            tip = "Use the scratch box for intermediate values.",
        ),
        CARDS(
            index = 4,
            tabRoute = "cards",
            tabLabel = "Cards",
            title = "Question cards",
            body = "Study saved sets, browse by subject, and review with SRS.",
            tip = "Long-press or tap menu to flag, edit, bury, or reschedule.",
        );
    }

    data class FreshStartOptions(
        val clearProgress: Boolean = true,
        val clearSavedSets: Boolean = true,
        val clearCardEdits: Boolean = true,
        val clearDownloadedContent: Boolean = true,
        val clearPreferences: Boolean = true,
    ) {
        val clearsAnything: Boolean
            get() = clearProgress || clearSavedSets || clearCardEdits || clearDownloadedContent || clearPreferences
    }

    fun needsFreshStartReset(
        appliedEpoch: Int,
        currentEpoch: Int = CURRENT_FRESH_START_EPOCH,
    ): Boolean = appliedEpoch < currentEpoch

    fun shouldShowSetup(
        setupCompleted: Boolean,
        appliedEpoch: Int,
        currentEpoch: Int = CURRENT_FRESH_START_EPOCH,
    ): Boolean = !setupCompleted || needsFreshStartReset(appliedEpoch, currentEpoch)

    fun shouldLoadBuiltInAssets(contentMode: ContentMode): Boolean = false

    fun shouldLoadDownloadedAssets(
        contentMode: ContentMode,
        hasDownloadedFiles: Boolean,
    ): Boolean = when (contentMode) {
        ContentMode.EMPTY -> false
        ContentMode.IMPORTED -> hasDownloadedFiles
    }

    fun nextStep(current: SetupStep): SetupStep? =
        SetupStep.entries.firstOrNull { it.index == current.index + 1 }

    fun previousStep(current: SetupStep): SetupStep? =
        SetupStep.entries.firstOrNull { it.index == current.index - 1 }

    fun stepProgress(step: SetupStep): Float =
        (step.index + 1).toFloat() / SetupStep.entries.size.toFloat()

    fun nextTourStep(current: TourStep): TourStep? =
        TourStep.entries.firstOrNull { it.index == current.index + 1 }

    fun previousTourStep(current: TourStep): TourStep? =
        TourStep.entries.firstOrNull { it.index == current.index - 1 }

    fun contentModeSummary(mode: ContentMode, importedCardCount: Int = 0): String = when (mode) {
        ContentMode.IMPORTED -> if (importedCardCount > 0) {
            "Imported ($importedCardCount cards)"
        } else {
            "Imported content"
        }
        ContentMode.EMPTY -> "Empty slate"
    }
}
