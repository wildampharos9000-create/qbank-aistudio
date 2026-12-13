package com.example.domain

import com.example.data.repository.AssetBankLoader
import org.json.JSONArray
import org.json.JSONObject
import org.xmlpull.v1.XmlPullParser
import org.xmlpull.v1.XmlPullParserFactory
import java.io.BufferedInputStream
import java.io.File
import java.io.InputStream
import java.util.zip.ZipInputStream

/**
 * Pure-Kotlin local-file import engine for Phase 10d.
 *
 * Supports:
 * 1. Bank card JSON files (`bank/<Subject>.json`) — validated strictly before any write.
 * 2. Markdown reading packs / notes (`.md`) — written under `notes/` with `notes_index.json`
 *    rebuilt from frontmatter using the exact conventions of `tools/sync_from_qbank.py`.
 * 3. Exported question bank workbooks (`.xlsx`) — parsed via `ZipInputStream` + `XmlPullParser`
 *    using the rules of `js/parser.js` (`parseWorkbook`) and regrouped by `topic_outline.md`
 *    (`sync_from_qbank.py --regroup`), keeping untouched board groups intact.
 *
 * Writes only into the Phase 8 downloaded-content directory (`filesDir/content/`), atomically via
 * `.part` staging files, and never modifies bundled `assets/`, GitHub, or Room progress.
 */
object LocalContentImport {

    sealed interface Outcome {
        data class Success(
            val itemCount: Int,
            val fileCount: Int,
            val kind: ImportKind,
            val summaryMessage: String,
        ) : Outcome

        data class Failure(
            val fileName: String,
            val message: String,
        ) : Outcome
    }

    enum class ImportKind { CARDS, NOTES, WORKBOOK }

    data class ParsedCardRecord(
        val id: String,
        val group: String,
        val sourceGroup: String,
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
        val origQ: String,
        val topic: String,
        val subtopic: String,
        val subsubtopic: String,
        val kind: String,
        val status: String,
        val basis: String,
    ) {
        fun toJsonObject(): JSONObject = JSONObject().apply {
            put("id", id)
            put("group", group)
            put("sheet", sheet)
            put("no", no)
            put("subjectArea", subjectArea)
            put("q", q)
            put("choices", JSONObject().apply {
                for ((k, v) in choices) put(k, v)
            })
            put("answer", answer)
            put("answers", JSONArray().apply {
                for (a in answers) put(a)
            })
            put("answerText", answerText)
            put("type", type)
            put("flag", flag)
            put("myNotes", myNotes)
            put("correction", correction)
            put("source", source)
            put("origQ", origQ)
            put("topic", topic)
            put("subtopic", subtopic)
            put("subsubtopic", subsubtopic)
            put("kind", kind)
            put("status", status)
            put("basis", basis)
            put("sourceGroup", sourceGroup)
        }
    }

    data class WorkbookSheetSummary(
        val name: String,
        val count: Int,
    )

    data class WorkbookParseResult(
        val cards: List<ParsedCardRecord>,
        val sheets: List<WorkbookSheetSummary>,
        val fileGroup: String,
    )

    // Header aliases matching `qbank-slim/QBank App/web/js/parser.js`.
    private val HEADER_ALIASES: Map<String, String> = mapOf(
        "no." to "no",
        "no" to "no",
        "#" to "no",
        "question" to "q",
        "a" to "A",
        "b" to "B",
        "c" to "C",
        "d" to "D",
        "answer" to "answer",
        "answer text" to "answerText",
        "type" to "type",
        "flag" to "flag",
        "my notes" to "myNotes",
        "source" to "source",
        "orig q#" to "origQ",
        "topic" to "topic",
        "subtopic" to "subtopic",
        "sub-subtopic" to "subsubtopic",
        "subsubtopic" to "subsubtopic",
        "cardid" to "cardId",
        "card id" to "cardId",
        "group" to "grp",
        "sheet" to "sht",
        "subject area" to "subjectArea",
        "area" to "subjectArea",
        "subject" to "subjectArea",
        "status" to "status",
        "basis" to "basis",
        "correction" to "correction",
    )

    private val PROBLEM_TYPE_RE = Regex("problem|solv|comput", RegexOption.IGNORE_CASE)
    private val NON_CHOICE_RE = Regex("[^A-D]")
    private val FLAG_RESOLVED_RE = Regex("resolved|not broken|cleared", RegexOption.IGNORE_CASE)
    private val FLAG_UNKNOWN_RE = Regex(
        "needs review|conflicting key|uncertain|could not be verified|no key",
        RegexOption.IGNORE_CASE,
    )
    private val FLAG_CONFIRMED_RE = Regex(
        "recomputed|source-confirmed|https?://|\\bp\\.?\\s?\\d|\\bslide\\s*\\d|\\.pdf|\\.pptx",
        RegexOption.IGNORE_CASE,
    )

    private val FOLDER_OF_GROUP: Map<String, String> = mapOf(
        "MESL" to "Mathematics, Engineering Economics and Basic Engineering Sciences (MESL)",
        "PIPE" to "Power and Industrial Plant Engineering (PIPE)",
        "MDSP" to "Machine Design, Materials and Shop Practice (MDSP)",
        "Other" to "Other Subjects",
    )

    private val GROUP_ORDER: Map<String, Int> = mapOf(
        "MESL" to 0,
        "PIPE" to 1,
        "MDSP" to 2,
        "Other" to 3,
        "" to 4,
    )

    private val PACK_NAME_RE = Regex("^([A-Z][0-9A-Z]*)\\.(\\d+)\\s+(.+)\\.md$", RegexOption.IGNORE_CASE)
    private val FRONTMATTER_KV_RE = Regex("^([A-Za-z][\\w-]*):\\s*(.*)$")
    private val INVALID_FILENAME_CHARS_RE = Regex("[\\\\/:*?\"<>|\\r\\n]+")

    fun defaultXmlPullParser(): XmlPullParser {
        return try {
            android.util.Xml.newPullParser()
        } catch (_: Throwable) {
            XmlPullParserFactory.newInstance().apply { isNamespaceAware = true }.newPullParser()
        }
    }

    fun cleanCell(v: String?): String {
        if (v == null) return ""
        val s = v.trim()
        return if (s == "None") "" else s
    }

    fun groupFromFilename(fileName: String): String {
        val n = fileName.uppercase()
        return when {
            "MATH" in n || "MESL" in n -> "MATH"
            "PIPE" in n -> "PIPE"
            "MDSP" in n || "MD" in n -> "MD"
            else -> "OTHER"
        }
    }

    fun readStatus(status: String?, flag: String?): String {
        return when ((status ?: "").trim().uppercase()) {
            "CONFIRMED" -> "confirmed"
            "UNCHECKED" -> "unchecked"
            "UNKNOWN" -> "unknown"
            else -> legacyStatusFromFlag(flag)
        }
    }

    fun legacyStatusFromFlag(flag: String?): String {
        val f = (flag ?: "").trim()
        if (f.isEmpty()) return "unknown"
        if (FLAG_RESOLVED_RE.containsMatchIn(f)) return "unchecked"
        if (FLAG_UNKNOWN_RE.containsMatchIn(f)) return "unknown"
        if (FLAG_CONFIRMED_RE.containsMatchIn(f)) return "confirmed"
        return "unchecked"
    }

    /**
     * Resolves a card's board group from `topic_outline.md` (`> Group:` lines), matching
     * `tools/sync_from_qbank.py --regroup`.
     */
    fun resolveBoardGroup(
        subjectArea: String,
        fallbackSubject: String,
        sourceGroup: String,
        outline: Taxonomy.Outline,
    ): String {
        val bySubject = subjectArea.trim().takeIf { it.isNotEmpty() }?.let { outline.groupForSubject(it) }
        if (!bySubject.isNullOrBlank()) return bySubject
        val byFallback = fallbackSubject.trim().takeIf { it.isNotEmpty() }?.let { outline.groupForSubject(it) }
        if (!byFallback.isNullOrBlank()) return byFallback
        return when (val s = sourceGroup.trim().uppercase()) {
            "MD" -> "MDSP"
            "MATH" -> "MESL"
            "" -> "OTHER"
            else -> s
        }
    }

    fun sanitizeFileName(rawName: String): String {
        val base = rawName.substringAfterLast('/').substringAfterLast('\\').trim()
        return base.replace(INVALID_FILENAME_CHARS_RE, "_").trim()
    }

    // -------------------------------------------------------------------------
    // 1. Card files (.json)
    // -------------------------------------------------------------------------

    /**
     * Strictly validates a `bank/<Subject>.json` file using the existing `AssetBankLoader.parseCardObject`
     * logic before any file on disk is touched. Throws [IllegalArgumentException] on invalid input.
     */
    fun parseCardJsonFile(
        fileName: String,
        rawText: String,
        outline: Taxonomy.Outline,
    ): List<JSONObject> {
        val cleanName = sanitizeFileName(fileName)
        require(cleanName.lowercase().endsWith(".json")) { "Expected a .json card file" }
        require(!cleanName.equals("bank_index.json", ignoreCase = true)) {
            "Pick subject card files (not bank_index.json)"
        }
        val trimmed = rawText.removePrefix("\uFEFF").trim()
        require(trimmed.startsWith("[")) { "File must be a JSON array of cards" }

        val arr = JSONArray(trimmed)
        require(arr.length() > 0) { "Card file is empty" }

        val fileSubject = cleanName.removeSuffix(".json").removeSuffix(".JSON")
        val out = ArrayList<JSONObject>(arr.length())
        for (i in 0 until arr.length()) {
            val obj = arr.optJSONObject(i)
                ?: throw IllegalArgumentException("Entry #${i + 1} is not a card object")
            val parsed = AssetBankLoader.parseCardObject(obj)
                ?: throw IllegalArgumentException("Entry #${i + 1} could not be parsed as a card")
            if (parsed.q.isBlank()) {
                throw IllegalArgumentException("Entry #${i + 1} has no question text")
            }
            val copy = JSONObject(obj.toString())
            val origGroup = copy.optString("sourceGroup", "").ifBlank {
                copy.optString("group", "OTHER").ifBlank { "OTHER" }
            }
            copy.put("sourceGroup", origGroup)
            copy.put(
                "group",
                resolveBoardGroup(
                    subjectArea = parsed.subjectArea,
                    fallbackSubject = fileSubject,
                    sourceGroup = origGroup,
                    outline = outline,
                ),
            )
            out.add(copy)
        }
        return out
    }

    fun stageAndCommitCardJsonFiles(
        contentDir: File,
        files: List<Pair<String, String>>,
        existingBankIndexJson: String,
        outline: Taxonomy.Outline,
        onProgress: (String) -> Unit = {},
    ): Outcome {
        if (files.isEmpty()) {
            return Outcome.Failure("", "No card files selected")
        }

        // Phase A: Parse & validate EVERY file before writing anything to disk.
        val validated = ArrayList<Pair<String, List<JSONObject>>>(files.size)
        for ((index, pair) in files.withIndex()) {
            val (rawName, rawText) = pair
            val safeName = sanitizeFileName(rawName)
            onProgress("Checking $safeName (${index + 1}/${files.size})…")
            if (safeName.isBlank()) {
                return Outcome.Failure(rawName, "Invalid file name")
            }
            val cards = try {
                parseCardJsonFile(safeName, rawText, outline)
            } catch (e: Exception) {
                return Outcome.Failure(
                    fileName = safeName,
                    message = "Failed to parse $safeName: ${e.message ?: "invalid JSON"}",
                )
            }
            validated.add(safeName to cards)
        }

        val existingSubjects = parseBankIndexSubjects(existingBankIndexJson).toMutableList()

        // Phase B: Stage .part files inside contentDir/bank/ and commit atomically.
        val bankDir = File(contentDir, "bank")
        bankDir.mkdirs()
        val stagedParts = mutableListOf<Pair<File, File>>()
        val modifiedRelPaths = mutableSetOf<String>()
        var totalLoadedCards = 0

        try {
            for ((index, pair) in validated.withIndex()) {
                val (fileName, cardObjs) = pair
                onProgress("Saving $fileName (${index + 1}/${validated.size})…")
                val subjectName = fileName.dropLast(5) // strip ".json"
                val existingIdx = existingSubjects.indexOfFirst {
                    it.file.equals(fileName, ignoreCase = true) ||
                        it.subject.equals(subjectName, ignoreCase = true)
                }
                val targetFileName = if (existingIdx >= 0) existingSubjects[existingIdx].file else fileName
                val targetSubject = if (existingIdx >= 0) existingSubjects[existingIdx].subject else subjectName

                val groupCounts = HashMap<String, Int>()
                for (obj in cardObjs) {
                    val g = obj.optString("group", "OTHER").ifBlank { "OTHER" }
                    groupCounts[g] = (groupCounts[g] ?: 0) + 1
                }
                val subjectGroup = outline.groupForSubject(targetSubject)
                    ?: groupCounts.maxByOrNull { it.value }?.key
                    ?: "OTHER"

                val targetFile = File(bankDir, targetFileName)
                val partFile = stageCardsJsonLines(targetFile, cardObjs)
                stagedParts.add(partFile to targetFile)
                modifiedRelPaths.add("bank/$targetFileName")
                totalLoadedCards += cardObjs.size

                val updatedMeta = SubjectBankMeta(
                    file = targetFileName,
                    subject = targetSubject,
                    group = subjectGroup,
                    count = cardObjs.size,
                )
                if (existingIdx >= 0) {
                    existingSubjects[existingIdx] = updatedMeta
                } else {
                    existingSubjects.add(updatedMeta)
                }
            }

            existingSubjects.sortBy { it.subject.lowercase() }
            val indexTarget = File(bankDir, "bank_index.json")
            val indexPart = stageTextFile(indexTarget, encodeBankIndexJson(existingSubjects))
            stagedParts.add(indexPart to indexTarget)
            modifiedRelPaths.add("bank/bank_index.json")

            commitStagedParts(stagedParts)
            invalidateShasForPaths(contentDir, modifiedRelPaths)

            val fileWord = if (validated.size == 1) "file" else "files"
            val cardWord = if (totalLoadedCards == 1) "card" else "cards"
            val summary = "Loaded $totalLoadedCards $cardWord from ${validated.size} $fileWord. Restart to use them"
            return Outcome.Success(
                itemCount = totalLoadedCards,
                fileCount = validated.size,
                kind = ImportKind.CARDS,
                summaryMessage = summary,
            )
        } catch (e: Exception) {
            cleanupParts(stagedParts)
            return Outcome.Failure(
                fileName = validated.firstOrNull()?.first.orEmpty(),
                message = "Could not save card files: ${e.message ?: "storage error"}",
            )
        }
    }

    // -------------------------------------------------------------------------
    // 2. Workbook (.xlsx) via ZipInputStream + XmlPullParser
    // -------------------------------------------------------------------------

    fun parseWorkbookXlsx(
        openStream: () -> InputStream,
        fileName: String,
        outline: Taxonomy.Outline,
        onProgress: (String) -> Unit = {},
        parserFactory: () -> XmlPullParser = ::defaultXmlPullParser,
    ): WorkbookParseResult {
        val fileGroup = groupFromFilename(fileName)

        // Pass 1: Read workbook.xml, workbook.xml.rels, and sharedStrings.xml.
        onProgress("Reading $fileName structure…")
        var sheetDefs: List<Pair<String, String>> = emptyList() // (sheetName, rId)
        var rels: Map<String, String> = emptyMap() // rId -> normalized zip path
        val sharedStrings = ArrayList<String>()

        openStream().use { raw ->
            ZipInputStream(BufferedInputStream(raw, 64 * 1024)).use { zis ->
                var entry = zis.nextEntry
                while (entry != null) {
                    if (!entry.isDirectory) {
                        when (entry.name.replace('\\', '/').trimStart('/')) {
                            "xl/workbook.xml" -> {
                                sheetDefs = parseWorkbookSheetsXml(nonClosingStream(zis), parserFactory())
                            }
                            "xl/_rels/workbook.xml.rels" -> {
                                rels = parseWorkbookRelsXml(nonClosingStream(zis), parserFactory())
                            }
                            "xl/sharedStrings.xml" -> {
                                onProgress("Reading shared text from $fileName…")
                                parseSharedStringsXml(nonClosingStream(zis), parserFactory(), sharedStrings)
                            }
                        }
                    }
                    zis.closeEntry()
                    entry = zis.nextEntry
                }
            }
        }

        require(sheetDefs.isNotEmpty()) { "No worksheets found in $fileName" }

        // Map worksheet zip path -> sheet name (skipping any sheet starting with `_`).
        val orderedTargetPaths = ArrayList<Pair<String, String>>() // (zipPath, sheetName)
        val pathToSheetName = LinkedHashMap<String, String>()
        for ((sheetName, rId) in sheetDefs) {
            if (sheetName.startsWith("_")) continue
            val target = rels[rId] ?: continue
            orderedTargetPaths.add(target to sheetName)
            pathToSheetName[target] = sheetName
        }

        // Pass 2: Stream each included worksheet XML row by row.
        val cardsBySheet = LinkedHashMap<String, List<ParsedCardRecord>>()
        val sheetCountMap = LinkedHashMap<String, Int>()
        var parsedSheetIndex = 0
        var runningTotal = 0

        openStream().use { raw ->
            ZipInputStream(BufferedInputStream(raw, 64 * 1024)).use { zis ->
                var entry = zis.nextEntry
                while (entry != null) {
                    if (!entry.isDirectory) {
                        val normPath = entry.name.replace('\\', '/').trimStart('/')
                        val sheetName = pathToSheetName[normPath]
                        if (sheetName != null) {
                            parsedSheetIndex++
                            onProgress("Reading $sheetName ($parsedSheetIndex/${pathToSheetName.size})…")
                            val sheetCards = parseWorksheetXml(
                                input = nonClosingStream(zis),
                                parser = parserFactory(),
                                sharedStrings = sharedStrings,
                                sheetName = sheetName,
                                fileGroup = fileGroup,
                                outline = outline,
                                onRowMilestone = { countInSheet ->
                                    onProgress(
                                        "Reading $sheetName (${runningTotal + countInSheet} cards)…",
                                    )
                                },
                            )
                            cardsBySheet[sheetName] = sheetCards
                            sheetCountMap[sheetName] = sheetCards.size
                            runningTotal += sheetCards.size
                        }
                    }
                    zis.closeEntry()
                    entry = zis.nextEntry
                }
            }
        }

        // Reassemble cards in workbook sheet order.
        val allCards = ArrayList<ParsedCardRecord>(runningTotal)
        val sheetSummaries = ArrayList<WorkbookSheetSummary>(orderedTargetPaths.size)
        for ((_, sheetName) in orderedTargetPaths) {
            val sc = cardsBySheet[sheetName].orEmpty()
            allCards.addAll(sc)
            sheetSummaries.add(WorkbookSheetSummary(name = sheetName, count = sc.size))
        }

        return WorkbookParseResult(
            cards = allCards,
            sheets = sheetSummaries,
            fileGroup = fileGroup,
        )
    }

    fun stageAndCommitWorkbooks(
        contentDir: File,
        workbooks: List<Pair<String, () -> InputStream>>,
        existingBankIndexJson: String,
        outline: Taxonomy.Outline,
        onProgress: (String) -> Unit = {},
        parserFactory: () -> XmlPullParser = ::defaultXmlPullParser,
    ): Outcome {
        if (workbooks.isEmpty()) {
            return Outcome.Failure("", "No workbook selected")
        }

        // Phase A: Parse all picked workbooks before touching contentDir.
        val parsedCards = ArrayList<ParsedCardRecord>()
        for ((rawName, openStream) in workbooks) {
            val safeName = sanitizeFileName(rawName)
            if (!safeName.lowercase().endsWith(".xlsx")) {
                return Outcome.Failure(safeName, "Failed to parse $safeName: expected an .xlsx workbook")
            }
            val result = try {
                parseWorkbookXlsx(
                    openStream = openStream,
                    fileName = safeName,
                    outline = outline,
                    onProgress = onProgress,
                    parserFactory = parserFactory,
                )
            } catch (e: Exception) {
                return Outcome.Failure(
                    fileName = safeName,
                    message = "Failed to parse $safeName: ${e.message ?: "invalid workbook"}",
                )
            }
            if (result.cards.isEmpty()) {
                return Outcome.Failure(
                    fileName = safeName,
                    message = "Failed to parse $safeName: no question rows found",
                )
            }
            parsedCards.addAll(result.cards)
        }

        onProgress("Grouping ${parsedCards.size} cards by subject…")
        val importedGroups = parsedCards.map { it.group.uppercase() }.toSet()

        // Group newly parsed cards by subject name.
        val cardsBySubject = LinkedHashMap<String, MutableList<ParsedCardRecord>>()
        for (card in parsedCards) {
            val subject = card.subjectArea.ifBlank { card.sheet.ifBlank { "General" } }
            cardsBySubject.getOrPut(subject) { ArrayList() }.add(card)
        }

        val existingSubjects = parseBankIndexSubjects(existingBankIndexJson)
        val keptSubjects = existingSubjects.filter { it.group.uppercase() !in importedGroups }
        val replacedGroupFiles = existingSubjects
            .filter { it.group.uppercase() in importedGroups }
            .map { it.file }
            .toSet()

        val newSubjectFiles = LinkedHashMap<String, Pair<SubjectBankMeta, List<JSONObject>>>()
        val usedFileNames = HashSet<String>()
        for ((subject, subjectCards) in cardsBySubject) {
            val baseFileName = "${sanitizeFileName(subject).ifBlank { "General" }}.json"
            val groupCounts = HashMap<String, Int>()
            for (c in subjectCards) {
                groupCounts[c.group] = (groupCounts[c.group] ?: 0) + 1
            }
            val subjGroup = outline.groupForSubject(subject)
                ?: groupCounts.maxByOrNull { it.value }?.key
                ?: "OTHER"
            val jsonCards = subjectCards.map { it.toJsonObject() }
            newSubjectFiles[baseFileName] = SubjectBankMeta(
                file = baseFileName,
                subject = subject,
                group = subjGroup,
                count = jsonCards.size,
            ) to jsonCards
            usedFileNames.add(baseFileName.lowercase())
        }

        val mergedSubjects = ArrayList<SubjectBankMeta>()
        for (kept in keptSubjects) {
            if (kept.file.lowercase() !in usedFileNames) {
                mergedSubjects.add(kept)
            }
        }
        for ((meta, _) in newSubjectFiles.values) {
            mergedSubjects.add(meta)
        }
        mergedSubjects.sortBy { it.subject.lowercase() }

        // Phase B: Stage and commit atomically into contentDir/bank/.
        val bankDir = File(contentDir, "bank")
        bankDir.mkdirs()
        val stagedParts = mutableListOf<Pair<File, File>>()
        val modifiedRelPaths = mutableSetOf<String>()

        try {
            var writtenIdx = 0
            val totalFilesToWrite = newSubjectFiles.size
            for ((fileName, pair) in newSubjectFiles) {
                writtenIdx++
                onProgress("Saving subject files ($writtenIdx/$totalFilesToWrite)…")
                val target = File(bankDir, fileName)
                val part = stageCardsJsonLines(target, pair.second)
                stagedParts.add(part to target)
                modifiedRelPaths.add("bank/$fileName")
            }

            val indexTarget = File(bankDir, "bank_index.json")
            val indexPart = stageTextFile(indexTarget, encodeBankIndexJson(mergedSubjects))
            stagedParts.add(indexPart to indexTarget)
            modifiedRelPaths.add("bank/bank_index.json")

            commitStagedParts(stagedParts)

            // Remove stale downloaded files from replaced groups that weren't in the new workbook.
            for (oldFile in replacedGroupFiles) {
                if (oldFile.lowercase() !in usedFileNames) {
                    val stale = ContentUpdateEngine.resolveDownloadedFile(contentDir, "bank/$oldFile")
                    stale?.delete()
                    modifiedRelPaths.add("bank/$oldFile")
                }
            }

            invalidateShasForPaths(contentDir, modifiedRelPaths)

            val fileWord = if (workbooks.size == 1) "file" else "files"
            val cardWord = if (parsedCards.size == 1) "card" else "cards"
            val summary = "Loaded ${parsedCards.size} $cardWord from ${workbooks.size} $fileWord. Restart to use them"
            return Outcome.Success(
                itemCount = parsedCards.size,
                fileCount = workbooks.size,
                kind = ImportKind.WORKBOOK,
                summaryMessage = summary,
            )
        } catch (e: Exception) {
            cleanupParts(stagedParts)
            return Outcome.Failure(
                fileName = workbooks.firstOrNull()?.first.orEmpty(),
                message = "Could not save workbook cards: ${e.message ?: "storage error"}",
            )
        }
    }

    private fun parseWorkbookSheetsXml(
        input: InputStream,
        parser: XmlPullParser,
    ): List<Pair<String, String>> {
        parser.setInput(input, "UTF-8")
        val sheets = ArrayList<Pair<String, String>>()
        var event = parser.eventType
        while (event != XmlPullParser.END_DOCUMENT) {
            if (event == XmlPullParser.START_TAG && localTagName(parser.name) == "sheet") {
                val name = parser.getAttributeValue(null, "name").orEmpty()
                val rId = findRelIdAttribute(parser)
                if (name.isNotBlank() && rId.isNotBlank()) {
                    sheets.add(name to rId)
                }
            }
            event = parser.next()
        }
        return sheets
    }

    private fun parseWorkbookRelsXml(
        input: InputStream,
        parser: XmlPullParser,
    ): Map<String, String> {
        parser.setInput(input, "UTF-8")
        val rels = LinkedHashMap<String, String>()
        var event = parser.eventType
        while (event != XmlPullParser.END_DOCUMENT) {
            if (event == XmlPullParser.START_TAG && localTagName(parser.name) == "Relationship") {
                val id = parser.getAttributeValue(null, "Id").orEmpty()
                val target = parser.getAttributeValue(null, "Target").orEmpty()
                if (id.isNotBlank() && target.isNotBlank()) {
                    rels[id] = normalizeXlTargetPath(target)
                }
            }
            event = parser.next()
        }
        return rels
    }

    private fun parseSharedStringsXml(
        input: InputStream,
        parser: XmlPullParser,
        out: MutableList<String>,
    ) {
        parser.setInput(input, "UTF-8")
        var inSi = false
        var inPhonetic = false
        val buf = StringBuilder()
        var event = parser.eventType
        while (event != XmlPullParser.END_DOCUMENT) {
            when (event) {
                XmlPullParser.START_TAG -> {
                    when (localTagName(parser.name)) {
                        "si" -> {
                            inSi = true
                            buf.setLength(0)
                        }
                        "rPh" -> inPhonetic = true
                        "t" -> if (inSi && !inPhonetic) {
                            buf.append(parser.nextText())
                        }
                    }
                }
                XmlPullParser.END_TAG -> {
                    when (localTagName(parser.name)) {
                        "rPh" -> inPhonetic = false
                        "si" -> {
                            if (inSi) {
                                out.add(buf.toString())
                                inSi = false
                            }
                        }
                    }
                }
            }
            event = parser.next()
        }
    }

    private fun parseWorksheetXml(
        input: InputStream,
        parser: XmlPullParser,
        sharedStrings: List<String>,
        sheetName: String,
        fileGroup: String,
        outline: Taxonomy.Outline,
        onRowMilestone: (Int) -> Unit,
    ): List<ParsedCardRecord> {
        parser.setInput(input, "UTF-8")
        val cards = ArrayList<ParsedCardRecord>()
        var headerMap: Map<Int, String>? = null
        var dataRowIndex = 0

        var inRow = false
        val rowCells = HashMap<Int, String>()
        var lastCol = -1

        var inCell = false
        var cellCol = 0
        var cellType = ""
        var inPhonetic = false
        val cellBuf = StringBuilder()

        var event = parser.eventType
        while (event != XmlPullParser.END_DOCUMENT) {
            when (event) {
                XmlPullParser.START_TAG -> {
                    when (localTagName(parser.name)) {
                        "row" -> {
                            inRow = true
                            rowCells.clear()
                            lastCol = -1
                        }
                        "c" -> if (inRow) {
                            inCell = true
                            val ref = parser.getAttributeValue(null, "r")
                            cellCol = if (!ref.isNullOrBlank()) parseColumnIndex(ref) else (lastCol + 1)
                            lastCol = cellCol
                            cellType = parser.getAttributeValue(null, "t").orEmpty()
                            cellBuf.setLength(0)
                            inPhonetic = false
                        }
                        "rPh" -> if (inCell) inPhonetic = true
                        "v" -> if (inCell && cellType != "inlineStr") {
                            cellBuf.append(parser.nextText())
                        }
                        "t" -> if (inCell && cellType == "inlineStr" && !inPhonetic) {
                            cellBuf.append(parser.nextText())
                        }
                    }
                }
                XmlPullParser.END_TAG -> {
                    when (localTagName(parser.name)) {
                        "rPh" -> inPhonetic = false
                        "c" -> if (inCell) {
                            val raw = cellBuf.toString()
                            val resolved = when (cellType) {
                                "s" -> {
                                    val idx = raw.trim().toIntOrNull()
                                    if (idx != null && idx in sharedStrings.indices) sharedStrings[idx] else ""
                                }
                                "b" -> if (raw.trim() == "1") "TRUE" else "FALSE"
                                "e" -> ""
                                else -> raw
                            }
                            if (resolved.isNotEmpty()) {
                                rowCells[cellCol] = resolved
                            }
                            inCell = false
                        }
                        "row" -> if (inRow) {
                            inRow = false
                            if (rowCells.isNotEmpty()) {
                                val headers = headerMap
                                if (headers == null) {
                                    val mapped = HashMap<Int, String>()
                                    for ((col, rawH) in rowCells) {
                                        val alias = HEADER_ALIASES[cleanCell(rawH).lowercase()]
                                        if (alias != null) mapped[col] = alias
                                    }
                                    headerMap = mapped
                                } else {
                                    dataRowIndex++
                                    val card = buildCardFromRow(
                                        headers = headers,
                                        rowCells = rowCells,
                                        rowIndex = dataRowIndex,
                                        sheetName = sheetName,
                                        fileGroup = fileGroup,
                                        outline = outline,
                                    )
                                    if (card != null) {
                                        cards.add(card)
                                        if (cards.size % 1000 == 0) {
                                            onRowMilestone(cards.size)
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
            event = parser.next()
        }
        return cards
    }

    private fun buildCardFromRow(
        headers: Map<Int, String>,
        rowCells: Map<Int, String>,
        rowIndex: Int,
        sheetName: String,
        fileGroup: String,
        outline: Taxonomy.Outline,
    ): ParsedCardRecord? {
        val obj = HashMap<String, String>(headers.size)
        for ((col, field) in headers) {
            val raw = rowCells[col]
            if (raw != null) {
                val cleaned = cleanCell(raw)
                if (cleaned.isNotEmpty()) obj[field] = cleaned
            }
        }
        val question = obj["q"].orEmpty()
        if (question.isEmpty()) return null

        val choices = LinkedHashMap<String, String>(4)
        for (letter in listOf("A", "B", "C", "D")) {
            val v = obj[letter]
            if (!v.isNullOrEmpty()) choices[letter] = v
        }
        val hasChoices = choices.isNotEmpty()

        val rawGroup = obj["grp"]?.ifBlank { null } ?: fileGroup
        val sht = obj["sht"]?.ifBlank { null } ?: sheetName
        val no = obj["no"].orEmpty()
        val id = obj["cardId"]?.ifBlank { null } ?: "$rawGroup|$sht|${no.ifBlank { "r$rowIndex" }}"
        val subjectArea = obj["subjectArea"].orEmpty()
        val type = obj["type"].orEmpty()

        val cleanAns = obj["answer"].orEmpty().uppercase().replace(NON_CHOICE_RE, "")
        val answers = LinkedHashSet<String>().apply {
            for (ch in cleanAns) add(ch.toString())
        }.toList()
        val primaryAnswer = answers.firstOrNull().orEmpty()

        val kind = if (hasChoices && !PROBLEM_TYPE_RE.containsMatchIn(type)) "mcq" else "open"
        val status = readStatus(obj["status"], obj["flag"])
        val boardGroup = resolveBoardGroup(
            subjectArea = subjectArea,
            fallbackSubject = sht,
            sourceGroup = rawGroup,
            outline = outline,
        )

        return ParsedCardRecord(
            id = id,
            group = boardGroup,
            sourceGroup = rawGroup,
            sheet = sht,
            no = no,
            subjectArea = subjectArea,
            q = question,
            choices = choices,
            answer = primaryAnswer,
            answers = answers,
            answerText = obj["answerText"].orEmpty(),
            type = type,
            flag = obj["flag"].orEmpty(),
            myNotes = obj["myNotes"].orEmpty(),
            correction = obj["correction"].orEmpty(),
            source = obj["source"].orEmpty(),
            origQ = obj["origQ"].orEmpty(),
            topic = obj["topic"].orEmpty(),
            subtopic = obj["subtopic"].orEmpty(),
            subsubtopic = obj["subsubtopic"].orEmpty(),
            kind = kind,
            status = status,
            basis = obj["basis"].orEmpty(),
        )
    }

    internal fun parseColumnIndex(cellRef: String): Int {
        var col = 0
        for (ch in cellRef) {
            if (ch in 'A'..'Z') {
                col = col * 26 + (ch - 'A' + 1)
            } else if (ch in 'a'..'z') {
                col = col * 26 + (ch - 'a' + 1)
            } else {
                break
            }
        }
        return (col - 1).coerceAtLeast(0)
    }

    private fun localTagName(name: String): String = name.substringAfter(':')

    private fun findRelIdAttribute(parser: XmlPullParser): String {
        val nsVal = parser.getAttributeValue(
            "http://schemas.openxmlformats.org/officeDocument/2006/relationships",
            "id",
        )
        if (!nsVal.isNullOrBlank()) return nsVal
        for (i in 0 until parser.attributeCount) {
            val attrName = parser.getAttributeName(i)
            if (attrName == "r:id" || attrName == "id") {
                return parser.getAttributeValue(i).orEmpty()
            }
        }
        return ""
    }

    private fun normalizeXlTargetPath(target: String): String {
        val unix = target.replace('\\', '/')
        val prefixed = if (unix.startsWith("/")) unix.trimStart('/') else "xl/$unix"
        val parts = ArrayList<String>()
        for (seg in prefixed.split('/')) {
            when (seg) {
                "", "." -> Unit
                ".." -> if (parts.isNotEmpty()) parts.removeAt(parts.lastIndex)
                else -> parts.add(seg)
            }
        }
        return parts.joinToString("/")
    }

    private fun nonClosingStream(zis: ZipInputStream): InputStream = object : InputStream() {
        override fun read(): Int = zis.read()
        override fun read(b: ByteArray, off: Int, len: Int): Int = zis.read(b, off, len)
        override fun close() {
            // Keep the ZipInputStream open for subsequent entries.
        }
    }

    // -------------------------------------------------------------------------
    // 3. Notes (.md) + notes_index.json rebuild
    // -------------------------------------------------------------------------

    fun parseFrontmatter(markdown: String): Map<String, String> {
        val norm = markdown.removePrefix("\uFEFF").replace("\r\n", "\n")
        if (!norm.startsWith("---")) return emptyMap()
        val end = norm.indexOf("\n---", startIndex = 3)
        if (end < 0) return emptyMap()
        val out = LinkedHashMap<String, String>()
        for (line in norm.substring(3, end).lineSequence()) {
            val m = FRONTMATTER_KV_RE.matchEntire(line) ?: continue
            val key = m.groupValues[1].trim()
            val value = m.groupValues[2].trim().trim('"').trim('\'')
            if (value.isNotEmpty()) {
                out[key] = value
            }
        }
        return out
    }

    fun buildNoteMeta(
        fileName: String,
        markdown: String,
        existingNotes: List<PrimerNoteMeta>,
        outline: Taxonomy.Outline,
    ): PrimerNoteMeta {
        val safeName = sanitizeFileName(fileName)
        val fm = parseFrontmatter(markdown)
        val stem = safeName
            .removeSuffix(".md")
            .removeSuffix(".MD")
            .removeSuffix(".markdown")

        val existingByName = existingNotes.firstOrNull {
            it.path.substringAfterLast('/').equals(safeName, ignoreCase = true)
        }

        val title = fm["title"]?.ifBlank { null } ?: stem
        val subject = fm["subject"]?.ifBlank { null }
            ?: existingByName?.subject?.ifBlank { null }
            ?: "Imported Notes"

        val boardGroup = resolveNoteBoardGroup(
            fm = fm,
            subject = subject,
            fileName = safeName,
            existingGroup = existingByName?.boardGroup.orEmpty(),
            outline = outline,
        )

        val semester = fm["semester"]?.ifBlank { null }
            ?: existingByName?.semester?.ifBlank { null }
            ?: outline.bySubjectLower[subject.lowercase()]?.semester?.ifBlank { null }
            ?: existingNotes.firstOrNull {
                it.subject.equals(subject, ignoreCase = true) && it.semester.isNotBlank()
            }?.semester.orEmpty()

        val type = resolveNoteType(
            fileName = safeName,
            fm = fm,
            existingType = existingByName?.type.orEmpty(),
        )

        val (path, folder) = if (existingByName != null) {
            existingByName.path to existingByName.folder
        } else if (type == "index" || type == "scratch") {
            safeName to ""
        } else {
            val topFolder = FOLDER_OF_GROUP[boardGroup] ?: "Other Subjects"
            val subjFolder = sanitizeFileName(subject).ifBlank { "Imported Notes" }
            val dir = "$topFolder/$subjFolder"
            "$dir/$safeName" to dir
        }

        val needs = if (type == "pack") QBankRepoSyncEngine.parseFrontmatterNeeds(markdown) else emptyList()

        return PrimerNoteMeta(
            path = path,
            title = title,
            subject = if (folder.isEmpty()) "" else subject,
            boardGroup = if (folder.isEmpty()) "" else boardGroup,
            semester = semester,
            type = type,
            folder = folder,
            needs = needs,
        )
    }

    private fun resolveNoteBoardGroup(
        fm: Map<String, String>,
        subject: String,
        fileName: String,
        existingGroup: String,
        outline: Taxonomy.Outline,
    ): String {
        val rawFm = fm["board-subject"] ?: fm["boardGroup"] ?: fm["group"]
        if (!rawFm.isNullOrBlank()) {
            val norm = normalizeBoardGroupName(rawFm)
            if (norm != null) return norm
        }
        val area = fm["area"].orEmpty()
        if (area.isNotBlank()) {
            val norm = normalizeBoardGroupName(area)
            if (norm != null) return norm
        }
        outline.groupForSubject(subject)?.let { return it }
        if (existingGroup.isNotBlank() && existingGroup in GROUP_ORDER) return existingGroup
        val packMatch = PACK_NAME_RE.matchEntire(fileName)
        if (packMatch != null) {
            when (packMatch.groupValues[1].uppercase().firstOrNull()) {
                'M' -> return "MESL"
                'P' -> return "PIPE"
                'D' -> return "MDSP"
            }
        }
        return "Other"
    }

    private fun normalizeBoardGroupName(raw: String): String? {
        val u = raw.trim().uppercase()
        return when {
            u == "MESL" || "MESL" in u || "MATHEMATICS" in u -> "MESL"
            u == "PIPE" || "PIPE" in u || "POWER" in u -> "PIPE"
            u == "MDSP" || "MDSP" in u || "MACHINE DESIGN" in u || u == "MD" -> "MDSP"
            u == "OTHER" || "OTHER" in u -> "Other"
            else -> null
        }
    }

    private fun resolveNoteType(
        fileName: String,
        fm: Map<String, String>,
        existingType: String,
    ): String {
        val fileLow = fileName.trim().lowercase()
        if (fileLow == "roadmap.md" ||
            fileLow.endsWith(" roadmap.md") ||
            fileLow.endsWith("-roadmap.md") ||
            fileLow.endsWith("_roadmap.md") ||
            fm["type"]?.trim()?.lowercase() == "roadmap"
        ) {
            return "roadmap"
        }
        if (fileName.equals("Scratchpad.md", ignoreCase = true)) return "scratch"
        if (fileName.endsWith("Overview.md", ignoreCase = true)) return "overview"
        if (PACK_NAME_RE.matches(fileName)) return "pack"
        return when (fm["type"]?.trim()?.lowercase()) {
            "reading-pack", "pack", "reviewer" -> "pack"
            "overview", "course-overview" -> "overview"
            "scratch" -> "scratch"
            "index" -> if (existingType.isNotBlank()) existingType else "index"
            else -> if (existingType.isNotBlank()) existingType else "pack"
        }
    }

    fun stageAndCommitNoteFiles(
        contentDir: File,
        files: List<Pair<String, ByteArray>>,
        existingNotesIndexJson: String,
        outline: Taxonomy.Outline,
        onProgress: (String) -> Unit = {},
    ): Outcome {
        if (files.isEmpty()) {
            return Outcome.Failure("", "No note files selected")
        }

        val existingNotes = try {
            AssetBankLoader.parseNotesIndex(existingNotesIndexJson)
        } catch (_: Exception) {
            emptyList()
        }

        // Phase A: Validate all picked markdown files before writing anything.
        val validated = ArrayList<Triple<PrimerNoteMeta, String, ByteArray>>(files.size)
        for ((index, pair) in files.withIndex()) {
            val (rawName, bytes) = pair
            val safeName = sanitizeFileName(rawName)
            onProgress("Checking $safeName (${index + 1}/${files.size})…")
            val lower = safeName.lowercase()
            if (!lower.endsWith(".md") && !lower.endsWith(".markdown")) {
                return Outcome.Failure(safeName, "Failed to parse $safeName: expected a .md note file")
            }
            if (bytes.isEmpty()) {
                return Outcome.Failure(safeName, "Failed to parse $safeName: note file is empty")
            }
            val text = bytes.toString(Charsets.UTF_8)
            if (text.isBlank()) {
                return Outcome.Failure(safeName, "Failed to parse $safeName: note file has no text")
            }
            val meta = buildNoteMeta(safeName, text, existingNotes, outline)
            validated.add(Triple(meta, safeName, bytes))
        }

        // Merge into existing notes index by relative path.
        val mergedByPath = LinkedHashMap<String, PrimerNoteMeta>()
        for (n in existingNotes) mergedByPath[n.path] = n
        for ((meta, _, _) in validated) {
            mergedByPath[meta.path] = meta
        }
        val sortedNotes = sortNotesLikeSyncScript(
            LibraryGrouping.backfillMissingSemesters(mergedByPath.values.toList()),
        )

        // Phase B: Stage .part files inside contentDir/notes/ and commit atomically.
        val notesDir = File(contentDir, "notes")
        notesDir.mkdirs()
        val stagedParts = mutableListOf<Pair<File, File>>()
        val modifiedRelPaths = mutableSetOf<String>()

        try {
            for ((index, triple) in validated.withIndex()) {
                val (meta, safeName, bytes) = triple
                onProgress("Saving $safeName (${index + 1}/${validated.size})…")
                val target = File(notesDir, meta.path)
                val part = stageBytesFile(target, bytes)
                stagedParts.add(part to target)
                modifiedRelPaths.add("notes/${meta.path}")
            }

            val indexTarget = File(notesDir, "notes_index.json")
            val indexPart = stageTextFile(indexTarget, encodeNotesIndexJson(sortedNotes))
            stagedParts.add(indexPart to indexTarget)
            modifiedRelPaths.add("notes/notes_index.json")

            commitStagedParts(stagedParts)
            invalidateShasForPaths(contentDir, modifiedRelPaths)

            val noteWord = if (validated.size == 1) "note" else "notes"
            val fileWord = if (validated.size == 1) "file" else "files"
            val summary = "Loaded ${validated.size} $noteWord from ${validated.size} $fileWord. Restart to use them"
            return Outcome.Success(
                itemCount = validated.size,
                fileCount = validated.size,
                kind = ImportKind.NOTES,
                summaryMessage = summary,
            )
        } catch (e: Exception) {
            cleanupParts(stagedParts)
            return Outcome.Failure(
                fileName = validated.firstOrNull()?.second.orEmpty(),
                message = "Could not save note files: ${e.message ?: "storage error"}",
            )
        }
    }

    private fun sortNotesLikeSyncScript(notes: List<PrimerNoteMeta>): List<PrimerNoteMeta> {
        return notes.sortedWith(
            compareBy<PrimerNoteMeta> { if (it.folder.isEmpty()) 0 else 1 }
                .thenBy { GROUP_ORDER[it.boardGroup] ?: 9 }
                .thenBy { it.subject.lowercase() }
                .thenBy { if (it.type == "overview") 0 else 1 }
                .thenBy { lessonNumberForNote(it.path.substringAfterLast('/')) }
                .thenBy { it.title.lowercase() },
        )
    }

    private fun lessonNumberForNote(fileName: String): Int {
        val m = PACK_NAME_RE.matchEntire(fileName) ?: return 0
        return m.groupValues[2].toIntOrNull() ?: 0
    }

    // -------------------------------------------------------------------------
    // Shared JSON encoders & atomic file helpers
    // -------------------------------------------------------------------------

    fun parseBankIndexSubjects(rawJson: String): List<SubjectBankMeta> {
        if (rawJson.isBlank()) return emptyList()
        return try {
            val root = JSONObject(rawJson)
            val arr = root.optJSONArray("subjects") ?: return emptyList()
            List(arr.length()) { i ->
                val obj = arr.getJSONObject(i)
                SubjectBankMeta(
                    file = obj.getString("file"),
                    subject = obj.getString("subject"),
                    group = obj.optString("group", "OTHER"),
                    count = obj.optInt("count", 0),
                )
            }
        } catch (_: Exception) {
            emptyList()
        }
    }

    fun encodeBankIndexJson(subjects: List<SubjectBankMeta>): String {
        val arr = JSONArray()
        var total = 0
        for (s in subjects) {
            total += s.count
            arr.put(
                JSONObject().apply {
                    put("file", s.file)
                    put("subject", s.subject)
                    put("group", s.group)
                    put("count", s.count)
                },
            )
        }
        return JSONObject().apply {
            put("totalCards", total)
            put("subjects", arr)
        }.toString(2) + "\n"
    }

    fun encodeNotesIndexJson(notes: List<PrimerNoteMeta>): String {
        val arr = JSONArray()
        for (n in notes) {
            arr.put(
                JSONObject().apply {
                    put("path", n.path)
                    put("title", n.title)
                    put("subject", n.subject)
                    put("boardGroup", n.boardGroup)
                    put("semester", n.semester)
                    put("type", n.type)
                    put("folder", n.folder)
                    if (n.needs.isNotEmpty()) {
                        val needsArr = JSONArray()
                        for (dep in n.needs) needsArr.put(dep)
                        put("needs", needsArr)
                    }
                    if (n.topicWebLevel >= 0) put("topicWebLevel", n.topicWebLevel)
                    if (n.topicWebOrder >= 0) put("topicWebOrder", n.topicWebOrder)
                    if (n.companionDrillId.isNotBlank()) put("companionDrillId", n.companionDrillId)
                    if (n.cardTopicHint.isNotBlank()) put("cardTopicHint", n.cardTopicHint)
                },
            )
        }
        return JSONObject().apply {
            put("totalNotes", notes.size)
            put("notes", arr)
        }.toString(2) + "\n"
    }

    private fun stageCardsJsonLines(target: File, cards: List<JSONObject>): File {
        target.parentFile?.mkdirs()
        val part = File(target.parentFile, "${target.name}.part")
        part.bufferedWriter(Charsets.UTF_8).use { writer ->
            writer.write("[\n")
            for (i in cards.indices) {
                writer.write(cards[i].toString())
                if (i < cards.lastIndex) writer.write(",\n") else writer.write("\n")
            }
            writer.write("]\n")
        }
        return part
    }

    private fun stageTextFile(target: File, text: String): File {
        target.parentFile?.mkdirs()
        val part = File(target.parentFile, "${target.name}.part")
        part.writeText(text, Charsets.UTF_8)
        return part
    }

    private fun stageBytesFile(target: File, bytes: ByteArray): File {
        target.parentFile?.mkdirs()
        val part = File(target.parentFile, "${target.name}.part")
        part.writeBytes(bytes)
        return part
    }

    private fun commitStagedParts(parts: List<Pair<File, File>>) {
        for ((part, target) in parts) {
            if (target.exists()) target.delete()
            if (!part.renameTo(target)) {
                part.copyTo(target, overwrite = true)
                part.delete()
            }
        }
    }

    private fun cleanupParts(parts: List<Pair<File, File>>) {
        for ((part, _) in parts) {
            runCatching { if (part.exists()) part.delete() }
        }
    }

    /**
     * Drops locally-overwritten paths from Phase 8's `.shas.json` (if present) so a future
     * GitHub update check knows those files were replaced locally.
     */
    private fun invalidateShasForPaths(contentDir: File, relPaths: Set<String>) {
        val shaFile = File(contentDir, ".shas.json")
        if (!shaFile.isFile) return
        runCatching {
            val obj = JSONObject(shaFile.readText(Charsets.UTF_8))
            var changed = false
            for (p in relPaths) {
                if (obj.has(p)) {
                    obj.remove(p)
                    changed = true
                }
            }
            if (changed) {
                val part = stageTextFile(shaFile, obj.toString())
                commitStagedParts(listOf(part to shaFile))
            }
        }
    }
}
