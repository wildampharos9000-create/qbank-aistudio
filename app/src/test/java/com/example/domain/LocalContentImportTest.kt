package com.example.domain

import com.example.data.repository.AssetBankLoader
import org.json.JSONArray
import org.json.JSONObject
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.rules.TemporaryFolder
import java.io.ByteArrayInputStream
import java.io.ByteArrayOutputStream
import java.io.File
import java.io.InputStream
import java.io.Reader
import java.util.zip.ZipEntry
import java.util.zip.ZipOutputStream
import javax.xml.stream.XMLInputFactory
import javax.xml.stream.XMLStreamConstants
import javax.xml.stream.XMLStreamReader
import org.xmlpull.v1.XmlPullParser

class LocalContentImportTest {

    @get:Rule
    val tempFolder = TemporaryFolder()

    private val sampleOutline = Taxonomy.parseOutline(
        """
        # Q-BANK TOPIC OUTLINE

        ## 2nd Year - 1st Semester

        ### Thermodynamics 1 (100)
        > Group: PIPE
        - **Properties** (50)

        ### Machine Design 1 (80)
        > Group: MDSP
        - **Shafts** (40)

        ### Calculus 1 (90)
        > Group: MESL
        - **Limits** (30)
        """.trimIndent(),
    )

    @Test
    fun parseWorkbookXlsx_appliesAliases_skipsQuarantine_parsesMultiAnswers_andRegroupsFromOutline() {
        val xlsxBytes = buildTinyXlsx(
            sheets = listOf(
                "Thermo Sheet" to listOf(
                    // Header row using aliases from js/parser.js
                    listOf(
                        "#", "Question", "A", "B", "C", "D", "Answer", "Answer text",
                        "Type", "Flag", "MY NOTES", "Area", "Sub-subtopic", "Card ID",
                        "Group", "Status", "Basis", "Correction",
                    ),
                    // Row 1: multi-answer "A,C", group in sheet says MESL, outline says PIPE
                    listOf(
                        "12",
                        "Which laws apply to an ideal Rankine cycle?",
                        "First law", "Zero torque", "Second law", "Ohm's law",
                        "A,C",
                        "First law and Second law",
                        "Theory",
                        "",
                        "Check steam tables",
                        "Thermodynamics 1",
                        "Rankine basics",
                        "MESL|Thermo Sheet|12",
                        "MESL",
                        "CONFIRMED",
                        "Cengel Ch. 10",
                        "",
                    ),
                    // Row 2: problem type with choices -> kind must be "open", legacy flag -> confirmed
                    listOf(
                        "13",
                        "Compute thermal efficiency when Qin = 100 kJ and Qout = 60 kJ.",
                        "20%", "40%", "60%", "80%",
                        "B",
                        "40%",
                        "Problem solving",
                        "recomputed in Excel",
                        "",
                        "Thermodynamics 1",
                        "",
                        "",
                        "MD",
                        "",
                        "",
                        "",
                    ),
                ),
                "_Quarantine" to listOf(
                    listOf("No.", "Question", "Answer", "Subject Area"),
                    listOf("99", "Broken duplicate card that must never be imported", "A", "Thermodynamics 1"),
                ),
            ),
        )

        val result = LocalContentImport.parseWorkbookXlsx(
            openStream = { ByteArrayInputStream(xlsxBytes) },
            fileName = "MATH Question Bank.xlsx",
            outline = sampleOutline,
            parserFactory = { JvmStaxXmlPullParser() },
        )

        // _Quarantine sheet must be skipped completely.
        assertEquals(1, result.sheets.size)
        assertEquals("Thermo Sheet", result.sheets[0].name)
        assertEquals(2, result.cards.size)

        val first = result.cards[0]
        assertEquals("MESL|Thermo Sheet|12", first.id)
        // Group must come from topic_outline.md (PIPE), NOT from the sheet column (MESL) or filename (MATH).
        assertEquals("PIPE", first.group)
        assertEquals("MESL", first.sourceGroup)
        assertEquals("Thermodynamics 1", first.subjectArea)
        assertEquals("Rankine basics", first.subsubtopic)
        assertEquals("A", first.answer)
        assertEquals(listOf("A", "C"), first.answers)
        assertEquals("mcq", first.kind)
        assertEquals("confirmed", first.status)
        assertEquals("Check steam tables", first.myNotes)
        assertEquals("Cengel Ch. 10", first.basis)

        val second = result.cards[1]
        assertEquals("PIPE", second.group)
        assertEquals("MD", second.sourceGroup)
        assertEquals("MD|Thermo Sheet|13", second.id)
        assertEquals("open", second.kind)
        assertEquals("confirmed", second.status)
        assertEquals(listOf("B"), second.answers)
    }

    @Test
    fun stageAndCommitWorkbooks_keepsBoardGroupsNotInWorkbook() {
        val contentDir = tempFolder.newFolder("content_wb")
        val existingIndex = LocalContentImport.encodeBankIndexJson(
            listOf(
                SubjectBankMeta("Calculus 1.json", "Calculus 1", "MESL", 90),
                SubjectBankMeta("Machine Design 1.json", "Machine Design 1", "MDSP", 80),
                SubjectBankMeta("Thermodynamics 1.json", "Thermodynamics 1", "PIPE", 50),
            ),
        )
        val pipeWorkbook = buildTinyXlsx(
            sheets = listOf(
                "Thermo" to listOf(
                    listOf("No.", "Question", "A", "B", "Answer", "Subject Area", "Status"),
                    listOf("1", "Updated enthalpy question", "h = u + Pv", "h = u - Pv", "A", "Thermodynamics 1", "CONFIRMED"),
                ),
            ),
        )

        val outcome = LocalContentImport.stageAndCommitWorkbooks(
            contentDir = contentDir,
            workbooks = listOf("PIPE Bank.xlsx" to { ByteArrayInputStream(pipeWorkbook) }),
            existingBankIndexJson = existingIndex,
            outline = sampleOutline,
            parserFactory = { JvmStaxXmlPullParser() },
        )

        assertTrue(outcome is LocalContentImport.Outcome.Success)
        val ok = outcome as LocalContentImport.Outcome.Success
        assertEquals(1, ok.itemCount)
        assertEquals(1, ok.fileCount)
        assertEquals("Loaded 1 card from 1 file. Restart to use them", ok.summaryMessage)

        val newIndex = File(contentDir, "bank/bank_index.json").readText(Charsets.UTF_8)
        val subjects = LocalContentImport.parseBankIndexSubjects(newIndex)
        // MESL and MDSP must remain untouched; PIPE (Thermodynamics 1) is updated to 1 card.
        assertEquals(3, subjects.size)
        assertEquals(90, subjects.first { it.subject == "Calculus 1" }.count)
        assertEquals(80, subjects.first { it.subject == "Machine Design 1" }.count)
        assertEquals(1, subjects.first { it.subject == "Thermodynamics 1" }.count)
        assertEquals("PIPE", subjects.first { it.subject == "Thermodynamics 1" }.group)

        val thermoJson = File(contentDir, "bank/Thermodynamics 1.json").readText(Charsets.UTF_8)
        val arr = JSONArray(thermoJson)
        assertEquals(1, arr.length())
        assertEquals("Updated enthalpy question", arr.getJSONObject(0).getString("q"))
    }

    @Test
    fun stageAndCommitCardJsonFiles_failedParseLeavesOldContentIntact() {
        val contentDir = tempFolder.newFolder("content_cards")
        val bankDir = File(contentDir, "bank").apply { mkdirs() }

        val originalThermo = """
            [
            {"id":"PIPE|T|1","group":"PIPE","sheet":"T","no":"1","subjectArea":"Thermodynamics 1","q":"Original question","choices":{"A":"Yes","B":"No"},"answer":"A","answers":["A"],"answerText":"Yes","type":"Theory","status":"confirmed"}
            ]
        """.trimIndent() + "\n"
        val thermoFile = File(bankDir, "Thermodynamics 1.json").apply { writeText(originalThermo, Charsets.UTF_8) }

        val originalIndex = LocalContentImport.encodeBankIndexJson(
            listOf(SubjectBankMeta("Thermodynamics 1.json", "Thermodynamics 1", "PIPE", 1)),
        )
        val indexFile = File(bankDir, "bank_index.json").apply { writeText(originalIndex, Charsets.UTF_8) }

        val validUpdate = """
            [
            {"id":"PIPE|T|1","group":"MESL","sheet":"T","no":"1","subjectArea":"Thermodynamics 1","q":"Edited question","choices":{"A":"Yes","B":"No"},"answer":"A","answers":["A"],"answerText":"Yes","type":"Theory","status":"confirmed"}
            ]
        """.trimIndent()
        val brokenJson = """[{"id":"BAD","q":""" // truncated malformed JSON

        // One good file + one broken file -> atomic batch must abort and keep ALL old files intact.
        val failOutcome = LocalContentImport.stageAndCommitCardJsonFiles(
            contentDir = contentDir,
            files = listOf(
                "Thermodynamics 1.json" to validUpdate,
                "Broken Subject.json" to brokenJson,
            ),
            existingBankIndexJson = originalIndex,
            outline = sampleOutline,
        )

        assertTrue(failOutcome is LocalContentImport.Outcome.Failure)
        val failure = failOutcome as LocalContentImport.Outcome.Failure
        assertEquals("Broken Subject.json", failure.fileName)
        assertTrue(failure.message.contains("Broken Subject.json"))
        // Old content on disk must be byte-for-byte unchanged.
        assertEquals(originalThermo, thermoFile.readText(Charsets.UTF_8))
        assertEquals(originalIndex, indexFile.readText(Charsets.UTF_8))
        assertFalse(File(bankDir, "Broken Subject.json").exists())

        // Now loading only the valid file succeeds and regroups MESL -> PIPE via topic_outline.md.
        val okOutcome = LocalContentImport.stageAndCommitCardJsonFiles(
            contentDir = contentDir,
            files = listOf("Thermodynamics 1.json" to validUpdate),
            existingBankIndexJson = originalIndex,
            outline = sampleOutline,
        )
        assertTrue(okOutcome is LocalContentImport.Outcome.Success)
        val savedArr = JSONArray(thermoFile.readText(Charsets.UTF_8))
        assertEquals("Edited question", savedArr.getJSONObject(0).getString("q"))
        assertEquals("PIPE", savedArr.getJSONObject(0).getString("group"))
        assertEquals("MESL", savedArr.getJSONObject(0).getString("sourceGroup"))
    }

    @Test
    fun stageAndCommitNoteFiles_rebuildsNotesIndexFromFrontmatter() {
        val contentDir = tempFolder.newFolder("content_notes")
        val existingNotes = LocalContentImport.encodeNotesIndexJson(
            listOf(
                PrimerNoteMeta(
                    path = "Power and Industrial Plant Engineering (PIPE)/Thermodynamics 1/P1.0 Course Overview.md",
                    title = "P1.0 Course Overview",
                    subject = "Thermodynamics 1",
                    boardGroup = "PIPE",
                    semester = "2nd Year - 1st Semester",
                    type = "overview",
                    folder = "Power and Industrial Plant Engineering (PIPE)/Thermodynamics 1",
                ),
            ),
        )

        val newPackMd = """
            ---
            type: reading-pack
            area: Power and Industrial Plant Engineering
            subject: Thermodynamics 1
            ---
            # First Law
            Energy is conserved.
        """.trimIndent()

        val outcome = LocalContentImport.stageAndCommitNoteFiles(
            contentDir = contentDir,
            files = listOf("P1.5 First Law.md" to newPackMd.toByteArray(Charsets.UTF_8)),
            existingNotesIndexJson = existingNotes,
            outline = sampleOutline,
        )

        assertTrue(outcome is LocalContentImport.Outcome.Success)
        val indexText = File(contentDir, "notes/notes_index.json").readText(Charsets.UTF_8)
        val parsedNotes = AssetBankLoader.parseNotesIndex(indexText)
        assertEquals(2, parsedNotes.size)

        val pack = parsedNotes.first { it.title == "P1.5 First Law" }
        assertEquals("PIPE", pack.boardGroup)
        assertEquals("Thermodynamics 1", pack.subject)
        assertEquals("pack", pack.type)
        assertEquals("2nd Year - 1st Semester", pack.semester)
        assertEquals(
            "Power and Industrial Plant Engineering (PIPE)/Thermodynamics 1/P1.5 First Law.md",
            pack.path,
        )
        assertTrue(File(contentDir, "notes/${pack.path}").isFile)
    }

    /** Builds a minimal valid OOXML .xlsx byte array in memory with sharedStrings + worksheets. */
    private fun buildTinyXlsx(sheets: List<Pair<String, List<List<String>>>>): ByteArray {
        val sharedStrings = ArrayList<String>()
        val sharedIndex = LinkedHashMap<String, Int>()
        fun intern(text: String): Int = sharedIndex.getOrPut(text) {
            val idx = sharedStrings.size
            sharedStrings.add(text)
            idx
        }

        // Pre-intern all non-empty cell values
        val sheetXmls = sheets.map { (_, rows) ->
            buildString {
                append("""<?xml version="1.0" encoding="UTF-8" standalone="yes"?>""")
                append("""<worksheet xmlns="http://schemas.openxmlformats.org/spreadsheetml/2006/main"><sheetData>""")
                rows.forEachIndexed { rIdx, row ->
                    val rNum = rIdx + 1
                    append("""<row r="$rNum">""")
                    row.forEachIndexed { cIdx, cellVal ->
                        if (cellVal.isNotEmpty()) {
                            val ref = "${colLetters(cIdx)}$rNum"
                            val sIdx = intern(cellVal)
                            append("""<c r="$ref" t="s"><v>$sIdx</v></c>""")
                        }
                    }
                    append("</row>")
                }
                append("</sheetData></worksheet>")
            }
        }

        val workbookXml = buildString {
            append("""<?xml version="1.0" encoding="UTF-8" standalone="yes"?>""")
            append(
                """<workbook xmlns="http://schemas.openxmlformats.org/spreadsheetml/2006/main" """ +
                    """xmlns:r="http://schemas.openxmlformats.org/officeDocument/2006/relationships"><sheets>""",
            )
            sheets.forEachIndexed { i, (name, _) ->
                append("""<sheet name="${xmlEscape(name)}" sheetId="${i + 1}" r:id="rId${i + 1}"/>""")
            }
            append("</sheets></workbook>")
        }

        val relsXml = buildString {
            append("""<?xml version="1.0" encoding="UTF-8" standalone="yes"?>""")
            append("""<Relationships xmlns="http://schemas.openxmlformats.org/package/2006/relationships">""")
            sheets.indices.forEach { i ->
                append(
                    """<Relationship Id="rId${i + 1}" """ +
                        """Type="http://schemas.openxmlformats.org/officeDocument/2006/relationships/worksheet" """ +
                        """Target="worksheets/sheet${i + 1}.xml"/>""",
                )
            }
            append("</Relationships>")
        }

        val sharedStringsXml = buildString {
            append("""<?xml version="1.0" encoding="UTF-8" standalone="yes"?>""")
            append(
                """<sst xmlns="http://schemas.openxmlformats.org/spreadsheetml/2006/main" """ +
                    """count="${sharedStrings.size}" uniqueCount="${sharedStrings.size}">""",
            )
            for (s in sharedStrings) {
                append("""<si><t xml:space="preserve">${xmlEscape(s)}</t></si>""")
            }
            append("</sst>")
        }

        val baos = ByteArrayOutputStream()
        ZipOutputStream(baos).use { zos ->
            fun putText(entryPath: String, content: String) {
                zos.putNextEntry(ZipEntry(entryPath))
                zos.write(content.toByteArray(Charsets.UTF_8))
                zos.closeEntry()
            }
            putText("xl/workbook.xml", workbookXml)
            putText("xl/_rels/workbook.xml.rels", relsXml)
            putText("xl/sharedStrings.xml", sharedStringsXml)
            sheetXmls.forEachIndexed { i, xml ->
                putText("xl/worksheets/sheet${i + 1}.xml", xml)
            }
        }
        return baos.toByteArray()
    }

    private fun colLetters(colIndex: Int): String {
        var n = colIndex + 1
        val sb = StringBuilder()
        while (n > 0) {
            val rem = (n - 1) % 26
            sb.append(('A'.code + rem).toChar())
            n = (n - 1) / 26
        }
        return sb.reverse().toString()
    }

    private fun xmlEscape(s: String): String = s
        .replace("&", "&amp;")
        .replace("<", "&lt;")
        .replace(">", "&gt;")
        .replace("\"", "&quot;")

    /**
     * Minimal JVM-only XmlPullParser backed by JDK StAX (`javax.xml.stream`) so pure JVM unit tests
     * can exercise the exact `LocalContentImport` XmlPullParser event loop offline without needing
     * Robolectric to download an Android SDK jar.
     */
    private class JvmStaxXmlPullParser : XmlPullParser {
        private lateinit var reader: XMLStreamReader
        private var currentEvent: Int = XmlPullParser.START_DOCUMENT

        override fun setInput(inputStream: InputStream, inputEncoding: String?) {
            val factory = XMLInputFactory.newInstance().apply {
                setProperty(XMLInputFactory.IS_NAMESPACE_AWARE, true)
                setProperty(XMLInputFactory.IS_COALESCING, true)
            }
            reader = if (inputEncoding != null) {
                factory.createXMLStreamReader(inputStream, inputEncoding)
            } else {
                factory.createXMLStreamReader(inputStream)
            }
            currentEvent = XmlPullParser.START_DOCUMENT
        }

        override fun setInput(inReader: Reader) {
            val factory = XMLInputFactory.newInstance().apply {
                setProperty(XMLInputFactory.IS_NAMESPACE_AWARE, true)
                setProperty(XMLInputFactory.IS_COALESCING, true)
            }
            reader = factory.createXMLStreamReader(inReader)
            currentEvent = XmlPullParser.START_DOCUMENT
        }

        override fun getEventType(): Int = currentEvent

        override fun next(): Int {
            while (reader.hasNext()) {
                when (reader.next()) {
                    XMLStreamConstants.START_ELEMENT -> {
                        currentEvent = XmlPullParser.START_TAG
                        return currentEvent
                    }
                    XMLStreamConstants.END_ELEMENT -> {
                        currentEvent = XmlPullParser.END_TAG
                        return currentEvent
                    }
                    XMLStreamConstants.CHARACTERS, XMLStreamConstants.CDATA -> {
                        currentEvent = XmlPullParser.TEXT
                        return currentEvent
                    }
                    XMLStreamConstants.END_DOCUMENT -> {
                        currentEvent = XmlPullParser.END_DOCUMENT
                        return currentEvent
                    }
                }
            }
            currentEvent = XmlPullParser.END_DOCUMENT
            return currentEvent
        }

        override fun nextText(): String {
            val sb = StringBuilder()
            var ev = next()
            while (ev == XmlPullParser.TEXT) {
                sb.append(reader.text)
                ev = next()
            }
            return sb.toString()
        }

        override fun getName(): String? = when (currentEvent) {
            XmlPullParser.START_TAG, XmlPullParser.END_TAG -> reader.localName
            else -> null
        }

        override fun getAttributeCount(): Int =
            if (currentEvent == XmlPullParser.START_TAG) reader.attributeCount else -1

        override fun getAttributeName(index: Int): String = reader.getAttributeLocalName(index)

        override fun getAttributeValue(index: Int): String = reader.getAttributeValue(index)

        override fun getAttributeValue(namespace: String?, name: String): String? {
            if (currentEvent != XmlPullParser.START_TAG) return null
            if (namespace == null) {
                for (i in 0 until reader.attributeCount) {
                    if (reader.getAttributeLocalName(i) == name) {
                        return reader.getAttributeValue(i)
                    }
                }
                return null
            }
            return reader.getAttributeValue(namespace, name)
        }

        // Unused XmlPullParser interface members
        override fun setFeature(name: String?, state: Boolean) {}
        override fun getFeature(name: String?): Boolean = false
        override fun setProperty(name: String?, value: Any?) {}
        override fun getProperty(name: String?): Any? = null
        override fun getInputEncoding(): String? = reader.characterEncodingScheme
        override fun defineEntityReplacementText(entityName: String?, replacementText: String?) {}
        override fun getNamespaceCount(depth: Int): Int = 0
        override fun getNamespacePrefix(pos: Int): String? = null
        override fun getNamespaceUri(pos: Int): String? = null
        override fun getNamespace(prefix: String?): String? = null
        override fun getDepth(): Int = 0
        override fun getPositionDescription(): String = ""
        override fun getLineNumber(): Int = -1
        override fun getColumnNumber(): Int = -1
        override fun isWhitespace(): Boolean = false
        override fun getText(): String? = if (currentEvent == XmlPullParser.TEXT) reader.text else null
        override fun getTextCharacters(holderForStartAndLength: IntArray?): CharArray? = null
        override fun getNamespace(): String? = null
        override fun getPrefix(): String? = null
        override fun isEmptyElementTag(): Boolean = false
        override fun getAttributeNamespace(index: Int): String = reader.getAttributeNamespace(index).orEmpty()
        override fun getAttributePrefix(index: Int): String? = reader.getAttributePrefix(index)
        override fun getAttributeType(index: Int): String = "CDATA"
        override fun isAttributeDefault(index: Int): Boolean = false
        override fun nextToken(): Int = next()
        override fun require(type: Int, namespace: String?, name: String?) {}
        override fun nextTag(): Int = next()
    }
}
