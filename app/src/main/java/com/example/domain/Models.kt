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

enum class CardSortOption(val key: String, val label: String) {
    BANK("bank", "Bank order"),
    AZ("az", "Question A–Z"),
    WRONG("wrong", "Wrong last time"),
    UNTRIED("untried", "Not tried first"),
    DUE("due", "Due soonest"),
    AREA("area", "Subject area"),
}

enum class CardFilterPreset(val label: String) {
    ALL("All"),
    DUE("Due"),
    ROTATION("In rotation"),
    BOOKMARKED("Bookmarks"),
    MISTAKES("Mistakes"),
    FLAGGED("Flagged"),
    EDITED("Edited"),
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

    val isMcq: Boolean
        get() = !isProblemType && choices.isNotEmpty()

    val warningHeadline: String?
        get() {
            val match = Regex("^\\s*([A-Z][A-Z ]{3,}?)\\s+-\\s+see MY NOTES").find(flag)
            return match?.groupValues?.getOrNull(1)
        }

    val acceptedKeys: List<String>
        get() = when {
            answers.isNotEmpty() -> answers
            answer.isNotBlank() -> listOf(answer)
            else -> emptyList()
        }

    val statusLabel: String
        get() = when (status) {
            "confirmed" -> "Fact verified"
            "unchecked" -> "Source only"
            else -> "No verified key"
        }
}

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
    val boardGroup: String?,
    val subjectArea: String?,
    val topic: String?,
    val includeMcq: Boolean = true,
    val includeOpen: Boolean = true,
    val includeVerified: Boolean = true,
    val includeSourceOnly: Boolean = true,
    val includeWarned: Boolean = false,
    val bookmarksOnly: Boolean = false,
    val createdAt: Long = System.currentTimeMillis(),
    val lastUsedAt: Long = 0L,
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
    val palette: PaletteOption = PaletteOption.COBALT,
    val shuffleOptions: Boolean = true,
    val shuffleSeed: Int = 1,
    val newPerDay: Int = 20,
    val readerFontStep: Int = 2, // 0..4 -> 15,16,17,19,21 sp
    val readerSerif: Boolean = false,
    val ghOwner: String = "wildampharos9000-create",
    val ghRepo: String = "qbank",
    val ghToken: String = "",
    val lastSyncAt: Long = 0L,
    val lastSyncOk: Boolean = true,
    val lastSyncMsg: String = "",
)

data class DrillVarSpec(
    val min: Double = 0.0,
    val max: Double = 0.0,
    val step: Double = 1.0,
    val pick: List<Double> = emptyList(),
    val exact: Boolean = false,
)

data class DrillAnswerSpec(
    val label: String,
    val valueExpr: String,
    val unit: String = "",
    val tol: Double = 0.01,
    val isInt: Boolean = false,
    val dp: Int? = 2,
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
)

data class DrillPack(
    val id: String,
    val title: String,
    val subject: String,
    val boardGroup: String,
    val lesson: String,
    val formulas: List<Pair<String, String>>,
    val items: List<DrillItemSpec>,
)

data class InstantiatedAnswer(
    val label: String,
    val expectedValue: Double,
    val unit: String,
    val tol: Double,
    val isInt: Boolean,
    val dp: Int?,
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
)

enum class DrillGradeResult {
    OK,
    WRONG_UNIT,
    INCORRECT,
}
