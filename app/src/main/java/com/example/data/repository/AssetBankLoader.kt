package com.example.data.repository

import android.content.Context
import com.example.domain.LibraryGrouping
import com.example.domain.PrimerNoteMeta
import com.example.domain.QuestionCard
import com.example.domain.SubjectBankMeta
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.json.JSONObject
import java.io.BufferedReader
import java.io.InputStreamReader

/**
 * High-speed streaming loader for the bundled ME Board Exam question bank (39 subjects, 24,537 cards)
 * and study notes in app/src/main/assets/.
 */
class AssetBankLoader(
    context: Context,
    private val contentSource: ContentSource = ContentSource(context),
) {

    suspend fun loadBankIndex(downloadedOnly: Boolean = false): Pair<Int, List<SubjectBankMeta>> =
        withContext(Dispatchers.IO) {
            val raw = if (downloadedOnly) {
                contentSource.readDownloadedText("bank/bank_index.json") ?: return@withContext 0 to emptyList()
            } else {
                contentSource.readText("bank/bank_index.json")
            }
            val root = JSONObject(raw)
            val total = root.optInt("totalCards", 0)
            val arr = root.getJSONArray("subjects")
            val list = ArrayList<SubjectBankMeta>(arr.length())
            for (i in 0 until arr.length()) {
                val obj = arr.getJSONObject(i)
                list.add(
                    SubjectBankMeta(
                        file = obj.getString("file"),
                        subject = obj.getString("subject"),
                        group = obj.optString("group", "OTHER"),
                        count = obj.optInt("count", 0),
                    ),
                )
            }
            total to list
        }

    suspend fun loadAllQuestions(
        subjects: List<SubjectBankMeta>,
        downloadedOnly: Boolean = false,
    ): List<QuestionCard> =
        withContext(Dispatchers.IO) {
            val all = ArrayList<QuestionCard>(if (downloadedOnly) 2_000 else 25_000)
            for (meta in subjects) {
                loadSubjectFile(meta.file, all, downloadedOnly)
            }
            all
        }

    private fun loadSubjectFile(
        fileName: String,
        out: MutableList<QuestionCard>,
        downloadedOnly: Boolean,
    ) {
        val stream = if (downloadedOnly) {
            contentSource.openDownloadedStream("bank/$fileName") ?: return
        } else {
            contentSource.openStream("bank/$fileName")
        }
        stream.use { s ->
            BufferedReader(InputStreamReader(s, Charsets.UTF_8), 32 * 1024).use { reader ->
                var line: String? = reader.readLine()
                while (line != null) {
                    val trimmed = line.trim().removeSuffix(",")
                    if (trimmed.startsWith("{") && trimmed.endsWith("}")) {
                        parseCardLine(trimmed)?.let { out.add(it) }
                    }
                    line = reader.readLine()
                }
            }
        }
    }

    private fun parseCardLine(jsonLine: String): QuestionCard? {
        return try {
            parseCardObject(JSONObject(jsonLine))
        } catch (_: Exception) {
            null
        }
    }

    suspend fun loadNotesIndex(downloadedOnly: Boolean = false): List<PrimerNoteMeta> =
        withContext(Dispatchers.IO) {
            val raw = if (downloadedOnly) {
                contentSource.readDownloadedText("notes/notes_index.json") ?: return@withContext emptyList()
            } else {
                contentSource.readText("notes/notes_index.json")
            }
            parseNotesIndex(raw)
        }

    suspend fun loadNoteBody(relativePath: String, downloadedOnly: Boolean = false): String =
        withContext(Dispatchers.IO) {
            val raw = if (downloadedOnly) {
                contentSource.readDownloadedText("notes/$relativePath") ?: return@withContext ""
            } else {
                contentSource.readText("notes/$relativePath")
            }
            stripFrontmatter(raw)
        }

    suspend fun loadTopicOutline(downloadedOnly: Boolean = false): String =
        withContext(Dispatchers.IO) {
            if (downloadedOnly) {
                contentSource.readDownloadedText("topic_outline.md").orEmpty()
            } else {
                contentSource.readText("topic_outline.md")
            }
        }

    companion object {
        fun parseCardObject(obj: JSONObject): QuestionCard? {
            return try {
                val choicesObj = obj.optJSONObject("choices")
                val choices = if (choicesObj != null) {
                    val map = LinkedHashMap<String, String>(4)
                    val keys = choicesObj.keys()
                    while (keys.hasNext()) {
                        val k = keys.next()
                        val v = choicesObj.optString(k, "").trim()
                        if (v.isNotEmpty()) map[k] = v
                    }
                    map
                } else {
                    emptyMap()
                }
                val answersArr = obj.optJSONArray("answers")
                val answers = if (answersArr != null) {
                    List(answersArr.length()) { idx -> answersArr.optString(idx, "") }.filter { it.isNotEmpty() }
                } else {
                    emptyList()
                }
                QuestionCard(
                    id = obj.optString("id", ""),
                    group = obj.optString("group", "OTHER").ifBlank { "OTHER" },
                    sheet = obj.optString("sheet", ""),
                    no = obj.optString("no", ""),
                    subjectArea = obj.optString("subjectArea", ""),
                    q = obj.optString("q", ""),
                    choices = choices,
                    answer = obj.optString("answer", ""),
                    answers = answers,
                    answerText = obj.optString("answerText", ""),
                    type = obj.optString("type", ""),
                    flag = obj.optString("flag", ""),
                    myNotes = obj.optString("myNotes", ""),
                    correction = obj.optString("correction", ""),
                    source = obj.optString("source", ""),
                    topic = obj.optString("topic", ""),
                    subtopic = obj.optString("subtopic", ""),
                    subsubtopic = obj.optString("subsubtopic", ""),
                    status = obj.optString("status", "unknown"),
                    basis = obj.optString("basis", ""),
                )
            } catch (_: Exception) {
                null
            }
        }

        fun parseNotesIndex(raw: String): List<PrimerNoteMeta> {
            val root = JSONObject(raw)
            val arr = root.getJSONArray("notes")
            val parsed = List(arr.length()) { i ->
                val obj = arr.getJSONObject(i)
                val needsArr = obj.optJSONArray("needs")
                val needs = if (needsArr != null) {
                    List(needsArr.length()) { idx -> needsArr.optString(idx, "").trim() }
                        .filter { it.isNotEmpty() }
                } else {
                    emptyList()
                }
                PrimerNoteMeta(
                    path = obj.getString("path"),
                    title = obj.getString("title"),
                    subject = obj.optString("subject", ""),
                    boardGroup = obj.optString("boardGroup", ""),
                    semester = obj.optString("semester", ""),
                    type = obj.optString("type", "note"),
                    folder = obj.optString("folder", ""),
                    needs = needs,
                    topicWebLevel = obj.optInt("topicWebLevel", -1),
                    topicWebOrder = obj.optInt("topicWebOrder", -1),
                    companionDrillId = obj.optString("companionDrillId", ""),
                    cardTopicHint = obj.optString("cardTopicHint", ""),
                )
            }
            return LibraryGrouping.backfillMissingSemesters(parsed)
        }

        fun stripFrontmatter(markdown: String): String {
            val withoutBom = markdown.removePrefix("\uFEFF")
            val trimmed = withoutBom.trimStart()
            if (!trimmed.startsWith("---")) return withoutBom
            val secondIdx = trimmed.indexOf("\n---", startIndex = 3)
            if (secondIdx < 0) return withoutBom
            val after = trimmed.indexOf('\n', startIndex = secondIdx + 4)
            return if (after >= 0) trimmed.substring(after + 1).trimStart() else ""
        }
    }
}
