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
    const val CURRENT_FRESH_START_EPOCH: Int = 1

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
            title = "Your daily study hub",
            body = "Switch between PIPE, MESL, and MDSP anytime, see cards due today, and jump right into Quick 10 or your subject progress.",
            tip = "Tip: Tap the study mode pill in the top bar from any screen to switch focus.",
        ),
        LIBRARY(
            index = 1,
            tabRoute = "library",
            tabLabel = "Library",
            title = "Free reading & saved sections",
            body = "Read every course note and study guide offline at your own pace, and bookmark sections to revisit later.",
            tip = "Tip: Your scroll position is remembered automatically per note.",
        ),
        REVIEW(
            index = 2,
            tabRoute = "review",
            tabLabel = "Review",
            title = "Reading packs in order",
            body = "Work through structured lessons sequentially, pick up where you left off with Continue, and check off packs as done.",
            tip = "Tip: Great for structured topic-by-topic coverage before drilling cards.",
        ),
        DRILL(
            index = 3,
            tabRoute = "drill",
            tabLabel = "Drill",
            title = "Problem solving with fresh numbers",
            body = "Practice engineering calculations with randomized givens, step-by-step hints, custom drill sets, and a built-in scientific keypad.",
            tip = "Tip: Use scratch pads inside a drill to keep intermediate values handy.",
        ),
        CARDS(
            index = 4,
            tabRoute = "cards",
            tabLabel = "Cards",
            title = "Question bank & spaced repetition",
            body = "Browse by subject, filter with the search bar, manage custom card sets, and memorize with SM-2 spaced repetition.",
            tip = "Tip: Long-press or tap card actions to flag, edit, bury, or reschedule cards.",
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

    fun shouldLoadBuiltInAssets(contentMode: ContentMode): Boolean =
        contentMode == ContentMode.BUILT_IN

    fun shouldLoadDownloadedAssets(
        contentMode: ContentMode,
        hasDownloadedFiles: Boolean,
    ): Boolean = when (contentMode) {
        ContentMode.EMPTY -> false
        ContentMode.BUILT_IN -> hasDownloadedFiles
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
        ContentMode.BUILT_IN -> "Built-in ME Board Exam Bank (39 subjects, notes & drills)"
        ContentMode.IMPORTED -> if (importedCardCount > 0) {
            "Imported files ($importedCardCount cards ready)"
        } else {
            "Imported local / GitHub content"
        }
        ContentMode.EMPTY -> "Empty fresh slate (add content anytime)"
    }
}
