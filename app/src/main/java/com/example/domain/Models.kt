package com.example.domain

enum class PaletteOption(val key: String, val label: String) {
    COBALT("cobalt", "Cobalt"),
    SAGE("sage", "Sage"),
    CORAL("coral", "Coral"),
    IRIS("iris", "Iris");

    companion object {
        fun fromKey(key: String?): PaletteOption =
            entries.firstOrNull { it.key == key } ?: COBALT
    }
}

enum class ThemeMode(val key: String, val label: String) {
    AUTO("auto", "Auto"),
    LIGHT("light", "Light"),
    DARK("dark", "Dark");

    companion object {
        fun fromKey(key: String?): ThemeMode =
            entries.firstOrNull { it.key == key } ?: AUTO
    }
}

enum class ContentMode(val key: String, val label: String) {
    EMPTY("empty", "Empty slate"),
    IMPORTED("imported", "Imported files");

    companion object {
        fun fromKey(key: String?): ContentMode =
            entries.firstOrNull { it.key == key } ?: EMPTY
    }
}

enum class CardSortOption(val key: String, val label: String) {
    BANK("bank", "Bank order"),
    AZ("az", "Question A–Z"),
    WRONG("wrong", "Wrong last time"),
    UNTRIED("untried", "Not tried first"),
    DUE("due", "Due soonest"),
    AREA("area", "Subject"),
}

enum class CardFilterPreset(val label: String) {
    ALL("All"),
    DUE("Due"),
    ROTATION("In rotation"),
    NEW("New"),
    BOOKMARKED("Bookmarks"),
    MISTAKES("Mistakes"),
    FLAGGED("Flagged"),
    EDITED("Edited"),
    SUSPENDED("Suspended"),
    BURIED("Buried"),
}

data class QuestionCard(
    val id: String,
    val group: String,
    val sheet: String,
    val no: String,
    val subjectArea: String,
    val q: String,
    val choices: Map<String, String>,
    val answer: String,
    val answers: List<String>,
    val answerText: String,
    val type: String,
    val flag: String,
    val myNotes: String,
    val correction: String,
    val source: String,
    val topic: String,
    val subtopic: String,
    val subsubtopic: String,
    val status: String,
    val basis: String,
    val edited: Boolean = false,
) {
    val isProblemType: Boolean
        get() = Regex("problem|solv|comput", RegexOption.IGNORE_CASE).containsMatchIn(type)

    val isDirectType: Boolean
        get() = Regex("direct|ident", RegexOption.IGNORE_CASE).containsMatchIn(type)

    val isMcq: Boolean
        get() = !isProblemType && !isDirectType && choices.isNotEmpty()

    val warningHeadline: String?
        get() {
            val match = Regex("^\\s*([A-Z][A-Z ]{3,}?)\\s+-\\s+see MY NOTES").find(flag)
            return match?.groupValues?.getOrNull(1)
        }

    val isConfirmed: Boolean
        get() = status.equals("confirmed", ignoreCase = true) && warningHeadline == null

    val acceptedKeys: List<String>
        get() = when {
            answers.isNotEmpty() -> answers
            answer.isNotBlank() -> listOf(answer)
            else -> emptyList()
        }

    val statusLabel: String
        get() = when (status.trim().lowercase()) {
            "confirmed" -> "Fact verified"
            "unchecked" -> "Source only"
            else -> "No verified key"
        }
}

/** One level of the topic outline (subject area, topic or subtopic) with the cards filed under it. */
data class TopicNode(
    val name: String,
    val path: List<String>,
    val cardIds: List<String>,
    val children: List<TopicNode> = emptyList(),
)

data class SubjectBankMeta(
    val file: String,
    val subject: String,
    val group: String,
    val count: Int,
)

data class PrimerNoteMeta(
    val path: String,
    val title: String,
    val subject: String,
    val boardGroup: String,
    val semester: String,
    val type: String,
    val folder: String,
    val needs: List<String> = emptyList(),
    val topicWebLevel: Int = -1,
    val topicWebOrder: Int = -1,
    val companionDrillId: String = "",
    val cardTopicHint: String = "",
)

data class SrsState(
    val cardId: String,
    val ef: Double = 2.5,
    val ivl: Int = 0,
    val reps: Int = 0,
    val lapses: Int = 0,
    val due: Long = 0L,
    val last: Long = 0L,
    val flagColor: Int = 0, // 0 = none, 1..7 = Anki flag
    val suspended: Boolean = false,
    val buriedUntil: Long = 0L,
)

data class AttemptSummary(
    val cardId: String,
    val totalAttempts: Int,
    val correctAttempts: Int,
    val lastCorrect: Boolean,
    val lastTimestamp: Long,
)

data class CardEditOverride(
    val cardId: String,
    val fieldsJson: String,
    val originalJson: String,
    val updatedAt: Long,
)

data class SavedReviewSet(
    val id: String,
    val name: String,
    val boardGroup: String? = null,
    val subjectArea: String? = null,
    val topic: String? = null,
    val includeMcq: Boolean = true,
    val includeOpen: Boolean = true,
    val includeVerified: Boolean = true,
    val includeSourceOnly: Boolean = true,
    val includeWarned: Boolean = false,
    val bookmarksOnly: Boolean = false,
    val createdAt: Long = System.currentTimeMillis(),
    val lastUsedAt: Long = 0L,
    /** Fixed card list captured from the card browser or topic browser; null means filter-only. */
    val cardIds: List<String>? = null,
    /** Selected topic-tree node paths joined by "|". */
    val taxSel: List<String> = emptyList(),
    val mistakesOnly: Boolean = false,
    val maxNew: Int = 20,
    val maxRev: Int = 100,
    /** Active run queue, current position, and right/wrong outcome per card ID. */
    val runQueue: List<String> = emptyList(),
    val runIndex: Int = 0,
    val runResults: Map<String, Boolean> = emptyMap(),
) {
    val hasActiveRun: Boolean
        get() = runQueue.isNotEmpty() && runIndex < runQueue.size

    val runDoneCount: Int
        get() = runIndex.coerceIn(0, runQueue.size)

    val runRightCount: Int
        get() = runResults.values.count { it }
}

data class SavedBrowserSearch(
    val id: String,
    val name: String,
    val query: String,
    val boardGroup: String?,
    val subjectArea: String?,
    val preset: CardFilterPreset,
    val sort: CardSortOption,
    val flagFilter: Int?,
    val duplicatesOnly: Boolean,
    val createdAt: Long = System.currentTimeMillis(),
    val taxSel: Set<String> = emptySet(),
)

data class SavedNoteSection(
    val key: String,
    val path: String,
    val heading: String,
    val noteTitle: String,
    val savedAt: Long = System.currentTimeMillis(),
)

data class RecentEntry(
    val key: String,
    val kind: String,
    val title: String,
    val targetType: String, // "question", "note", "drill", "subject"
    val targetId: String,
    val timestamp: Long,
)

data class AppSettings(
    val themeMode: ThemeMode = ThemeMode.AUTO,
    val studyMode: StudyMode = StudyMode.PIPE,
    val pipePalette: PaletteOption = StudyMode.PIPE.defaultPalette,
    val meslPalette: PaletteOption = StudyMode.MESL.defaultPalette,
    val mdspPalette: PaletteOption = StudyMode.MDSP.defaultPalette,
    val palette: PaletteOption = StudyMode.PIPE.defaultPalette,
    val shuffleOptions: Boolean = true,
    val shuffleSeed: Int = 1,
    val newPerDay: Int = 20,
    val readerFontStep: Int = 2, // 0..4 -> 15,16,17,19,21 sp
    val readerSerif: Boolean = false,
    val ghOwner: String = ContentUpdateEngine.DEFAULT_CONTENT_OWNER,
    val ghRepo: String = ContentUpdateEngine.DEFAULT_CONTENT_REPO,
    val ghToken: String = "",
    val ghUploadEnabled: Boolean = false,
    val lastSyncAt: Long = 0L,
    val lastSyncOk: Boolean = true,
    val lastSyncMsg: String = "",
    val contentOwner: String = ContentUpdateEngine.DEFAULT_CONTENT_OWNER,
    val contentRepo: String = ContentUpdateEngine.DEFAULT_CONTENT_REPO,
    val contentBranch: String = ContentUpdateEngine.DEFAULT_CONTENT_BRANCH,
    val lastContentCheckAt: Long = 0L,
    val lastContentUpdateMsg: String = "",
    val contentUpdateReady: Boolean = false,
    val setupCompleted: Boolean = false,
    val contentMode: ContentMode = ContentMode.EMPTY,
    val freshStartEpoch: Int = 0,
    val tourCompleted: Boolean = false,
    val confirmedOnlyStudy: Boolean = false,
) {
    fun paletteFor(mode: StudyMode): PaletteOption = when (mode) {
        StudyMode.PIPE -> pipePalette
        StudyMode.MESL -> meslPalette
        StudyMode.MDSP -> mdspPalette
    }

    val activePalette: PaletteOption
        get() = paletteFor(studyMode)
}

data class DrillVarSpec(
    val min: Double = 0.0,
    val max: Double = 0.0,
    val step: Double = 1.0,
    val pick: List<Double> = emptyList(),
    val exact: Boolean = false,
)

/** Numeric items are solved on the keypad; recall items ("formulas from memory", terms) are self-graded. */
enum class DrillItemKind { NUMERIC, RECALL }

/** Where a pack comes from: hand-built in the app, a lecture drill, QBank problems drill, or bank problem cards. */
enum class DrillPackKind(val label: String) {
    BUILT_IN("Built-in"),
    LESSON("Lecture drill"),
    TOPIC("QBank problems drill"),
    BANK("Problem bank"),
}

/** Difficulty levels used by the topic drill bank. */
enum class DrillTier(val key: String, val label: String, val blurb: String) {
    EASY("easy", "Easy", "One formula. Substitute, often after rearranging it or fixing the units."),
    AVERAGE("average", "Average", "Two or three formulas chained before the answer comes out."),
    DIFFICULT("difficult", "Difficult", "Board-exam problems. Two to three minutes each."),
    EXAM("exam", "Exam", "Long problems in several parts, the kind set in a university exam.");

    companion object {
        fun fromKey(key: String?): DrillTier? = entries.firstOrNull { it.key == key }
    }
}

data class DrillAnswerSpec(
    val label: String,
    val valueExpr: String,
    val unit: String = "",
    val tol: Double = 0.01,
    val isInt: Boolean = false,
    val dp: Int? = 2,
    val allowNegative: Boolean = false,
)

data class DrillPartSpec(
    val ask: String,
    val hint: String,
    val work: String,
    val answers: List<DrillAnswerSpec>,
)

data class DrillItemSpec(
    val id: String,
    val title: String,
    val stem: String,
    val given: String = "",
    val vars: Map<String, DrillVarSpec> = emptyMap(),
    val calc: LinkedHashMap<String, String> = linkedMapOf(),
    val ensure: List<String> = emptyList(),
    val parts: List<DrillPartSpec>,
    val kind: DrillItemKind = DrillItemKind.NUMERIC,
    /** Answer side of a recall item. */
    val reveal: String = "",
    /** Section heading inside a lesson drill ("Formulas from memory", "Problems with fresh numbers"). */
    val section: String = "",
    val tier: DrillTier? = null,
)

data class DrillPack(
    val id: String,
    val title: String,
    val subject: String,
    val boardGroup: String,
    val lesson: String,
    val formulas: List<Pair<String, String>>,
    val items: List<DrillItemSpec>,
    val kind: DrillPackKind = DrillPackKind.BUILT_IN,
    /** Board-exam solving guide (Markdown), shown from the pack sheet. */
    val guide: String = "",
    /** Optional [[wikilink]] to a reviewer note or reading pack. */
    val reviewer: String = "",
    /** True when this lecture drill is a standalone user-created custom lecture drill. */
    val isCustomLecture: Boolean = false,
    /** True when this base lecture drill currently has a Gemini-modified version active. */
    val isModifiedLecture: Boolean = false,
) {
    /** Section names in pack order, for lecture drills. */
    val sections: List<String> get() = items.map { it.section }.filter { it.isNotBlank() }.distinct()

    val tiers: List<DrillTier> get() = DrillTier.entries.filter { t -> items.any { it.tier == t } }

    val numericCount: Int get() = items.count { it.kind == DrillItemKind.NUMERIC }
    val recallCount: Int get() = items.count { it.kind == DrillItemKind.RECALL }
}

data class InstantiatedAnswer(
    val label: String,
    val expectedValue: Double,
    val unit: String,
    val tol: Double,
    val isInt: Boolean,
    val dp: Int?,
    val allowNegative: Boolean = false,
)

data class InstantiatedPart(
    val ask: String,
    val hint: String,
    val work: String,
    val answers: List<InstantiatedAnswer>,
)

data class InstantiatedDrillItem(
    val id: String,
    val title: String,
    val stem: String,
    val given: String,
    val isFreshNumbers: Boolean,
    val parts: List<InstantiatedPart>,
    val kind: DrillItemKind = DrillItemKind.NUMERIC,
    val reveal: String = "",
    val section: String = "",
    val tier: DrillTier? = null,
    /** Originating drill pack id (useful when a custom drill set mixes items from several packs). */
    val sourcePackId: String? = null,
) {
    val isRecall: Boolean get() = kind == DrillItemKind.RECALL
}

enum class DrillGradeResult {
    OK,
    WRONG_UNIT,
    INCORRECT,
}

data class SavedDrillSet(
    val id: String,
    val name: String,
    val tier: DrillTier,
    val count: Int = 10,
    val topicIds: List<String> = emptyList(),
    val createdAt: Long = System.currentTimeMillis(),
    val updatedAt: Long = System.currentTimeMillis(),
    val runQueue: List<String> = emptyList(),
    val runIndex: Int = 0,
) {
    val hasActiveRun: Boolean
        get() = runQueue.isNotEmpty() && runIndex < runQueue.size

    val runDoneCount: Int
        get() = runIndex.coerceIn(0, runQueue.size)
}

data class DrillItemStat(
    val statKey: String,
    val seen: Int = 0,
    val right: Int = 0,
    val lastOk: Boolean = false,
    val lastAt: Long = 0L,
)

/** Uploaded lecture file (PDF, image, slide deck, doc, text) persisted locally for a lecture drill. */
data class LectureDrillSource(
    val id: String,
    val drillKey: String,
    val displayName: String,
    val mimeType: String,
    val localPath: String,
    val sizeBytes: Long,
    val enabled: Boolean = true,
    val createdAt: Long = System.currentTimeMillis(),
)

/** Saved Gemini-generated version snapshot for a base reading-pack lecture drill. */
data class LectureDrillVersion(
    val versionId: String,
    val baseDrillId: String,
    val sourceSignature: String,
    val useBasePack: Boolean,
    val enabledSourceIds: List<String>,
    val drillJson: String,
    val promptUsed: String,
    val title: String,
    val createdAt: Long = System.currentTimeMillis(),
    val isActive: Boolean = false,
)

/** Persisted source-toggle preference for a base reading-pack lecture drill. */
data class LectureDrillPref(
    val baseDrillId: String,
    val useBasePack: Boolean = true,
    val activeVersionId: String? = null,
    val updatedAt: Long = System.currentTimeMillis(),
)

/** Standalone custom lecture drill generated from uploaded sources alone (base reading pack OFF). */
data class CustomLectureDrill(
    val id: String,
    val title: String,
    val subject: String,
    val boardGroup: String,
    val drillJson: String,
    val sourceUploadIds: List<String>,
    val originBaseDrillId: String? = null,
    val promptUsed: String = "",
    val createdAt: Long = System.currentTimeMillis(),
    val updatedAt: Long = System.currentTimeMillis(),
)
