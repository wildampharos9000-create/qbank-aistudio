package com.example.domain

/**
 * Filtering and 1st–4th Year grouping rules for the Library tab.
 *
 * The bundled `notes/` directory mirrors an Obsidian vault whose root holds vault-only
 * files (e.g. `Home.md`, `How To Use This Vault.md`, `ME BOARDS - Master Topic Index.md`,
 * `Scratchpad.md`). Those live outside subject folders (`folder.isBlank()`) and have
 * `type` of `"index"` or `"scratch"`, so they are excluded from the app's Library.
 */
object LibraryGrouping {

    private val EXCLUDED_TYPES = setOf("index", "scratch")
    private val YEAR_REGEX = Regex("^(\\d+(?:st|nd|rd|th))\\s+Year", RegexOption.IGNORE_CASE)

    data class CourseGroup(
        val subject: String,
        val notes: List<PrimerNoteMeta>,
    )

    data class YearGroup(
        val yearLabel: String,
        val courses: List<CourseGroup>,
    )

    /** True for study notes that belong in the Library (course overviews, reading packs, lectures). */
    fun isLibraryNote(note: PrimerNoteMeta): Boolean {
        if (note.folder.isBlank()) return false
        if (note.type.lowercase() in EXCLUDED_TYPES) return false
        return true
    }

    /** Returns only app-facing library notes (excludes Obsidian vault root files). */
    fun filterLibraryNotes(notes: List<PrimerNoteMeta>): List<PrimerNoteMeta> =
        notes.filter(::isLibraryNote)

    /**
     * Fills in blank `semester` values on subject-folder notes (such as a Course Overview whose
     * frontmatter missed parsing) using sibling notes in the same folder or subject.
     */
    fun backfillMissingSemesters(notes: List<PrimerNoteMeta>): List<PrimerNoteMeta> {
        val semesterByFolder = HashMap<String, String>()
        val semesterBySubject = HashMap<String, String>()
        for (note in notes) {
            val sem = note.semester.trim()
            if (sem.isEmpty()) continue
            if (note.folder.isNotBlank() && note.folder !in semesterByFolder) {
                semesterByFolder[note.folder] = sem
            }
            if (note.subject.isNotBlank() && note.subject !in semesterBySubject) {
                semesterBySubject[note.subject] = sem
            }
        }
        return notes.map { note ->
            if (note.semester.isNotBlank() || !isLibraryNote(note)) {
                note
            } else {
                val inferred = semesterByFolder[note.folder]
                    ?: semesterBySubject[note.subject]
                    ?: ""
                if (inferred.isNotBlank()) note.copy(semester = inferred) else note
            }
        }
    }

    /**
     * Collapses a semester string like `"1st Year - 1st Semester"` or `"2nd Year - 2nd Semester"`
     * into its simple year label (`"1st Year"`, `"2nd Year"`, `"3rd Year"`, `"4th Year"`).
     */
    fun extractYearLabel(semester: String): String {
        val trimmed = semester.trim()
        if (trimmed.isEmpty()) return ""
        YEAR_REGEX.find(trimmed)?.let { match ->
            return "${match.groupValues[1].lowercase()} Year"
        }
        return when {
            trimmed.startsWith("1") -> "1st Year"
            trimmed.startsWith("2") -> "2nd Year"
            trimmed.startsWith("3") -> "3rd Year"
            trimmed.startsWith("4") -> "4th Year"
            trimmed.startsWith("5") -> "5th Year"
            else -> ""
        }
    }

    fun yearSortOrder(yearLabel: String): Int {
        val s = yearLabel.trim().lowercase()
        return when {
            s.startsWith("1") -> 1
            s.startsWith("2") -> 2
            s.startsWith("3") -> 3
            s.startsWith("4") -> 4
            s.startsWith("5") -> 5
            else -> 9
        }
    }

    /**
     * Groups Library notes by Year (`1st Year` .. `4th Year`) and then by Subject folder.
     *
     * Pass [allNotes] so that a filtered note whose own `semester` was blank still resolves
     * its year from siblings in the same subject folder. Inside each subject folder, course
     * overviews appear first while preserving relative pack order.
     */
    fun groupByYear(
        allNotes: List<PrimerNoteMeta>,
        filteredNotes: List<PrimerNoteMeta> = allNotes,
    ): List<YearGroup> {
        val normalizedAll = backfillMissingSemesters(allNotes)
        val semByPath = normalizedAll.associate { it.path to it.semester }
        val libFiltered = filteredNotes
            .filter(::isLibraryNote)
            .map { note ->
                val resolvedSem = note.semester.ifBlank { semByPath[note.path].orEmpty() }
                if (resolvedSem != note.semester) note.copy(semester = resolvedSem) else note
            }

        return libFiltered
            .groupBy { extractYearLabel(it.semester).ifBlank { "Other" } }
            .toList()
            .sortedBy { (year, _) -> yearSortOrder(year) }
            .map { (year, yearNotes) ->
                val courses = yearNotes
                    .groupBy { it.subject.ifBlank { "General" } }
                    .map { (subject, subjectNotes) ->
                        val ordered = subjectNotes.sortedBy { if (it.type == "overview") 0 else 1 }
                        CourseGroup(subject = subject, notes = ordered)
                    }
                YearGroup(yearLabel = year, courses = courses)
            }
    }
}
