package com.example.domain

import org.json.JSONArray
import org.json.JSONObject
import java.io.File

/**
 * Normalizes raw synced lesson drills (`drills/_raw/study/`) and topic drillbank files
 * (`drills/_raw/drillbank/`) into the single on-device `drills/drill_packs.json` index.
 * Extracted from [QBankRepoSyncEngine] to keep sync indexing modular.
 */
object DrillSyncNormalizer {

    private const val RAW_STUDY_PREFIX = "drills/_raw/study/"
    private const val RAW_DRILLBANK_PREFIX = "drills/_raw/drillbank/"
    private val TIER_ORDER = listOf("easy", "average", "difficult", "exam")
    private val GROUP_ORDER = mapOf("MESL" to 0, "PIPE" to 1, "MDSP" to 2, "Other" to 3, "" to 4)
    private val LESSON_NUM_RE = Regex("(\\d+(?:\\.\\d+)?)")

    fun rebuildDrillPacks(
        contentDir: File,
        courseGroupMap: Map<String, String> = emptyMap(),
    ): Int {
        val rawStudyDir = File(contentDir, RAW_STUDY_PREFIX)
        val rawBankDir = File(contentDir, RAW_DRILLBANK_PREFIX)
        val hasRawStudy = rawStudyDir.isDirectory && rawStudyDir.walkTopDown().any { it.isFile && it.name.endsWith(".drill.json") }
        val hasRawBank = rawBankDir.isDirectory && rawBankDir.walkTopDown().any { it.isFile && it.name.endsWith(".json") }
        if (!hasRawStudy && !hasRawBank) {
            val existing = File(contentDir, "drills/drill_packs.json")
            return if (existing.isFile) {
                runCatching { JSONObject(existing.readText(Charsets.UTF_8)).optJSONArray("packs")?.length() ?: 0 }.getOrDefault(0)
            } else {
                0
            }
        }

        val outlineFile = File(contentDir, "topic_outline.md")
        val outline = Taxonomy.parseOutline(if (outlineFile.isFile) outlineFile.readText(Charsets.UTF_8) else "")

        fun resolveGroup(subject: String): String {
            if (subject.isBlank()) return ""
            return outline.groupForSubject(subject)
                ?: courseGroupMap[subject]
                ?: courseGroupMap.entries.firstOrNull { it.key.equals(subject, ignoreCase = true) }?.value
                ?: ""
        }

        data class PackRow(
            val boardGroup: String,
            val subject: String,
            val kind: String,
            val order: Double,
            val title: String,
            val json: JSONObject,
        )

        val rows = ArrayList<PackRow>()

        // 1. Lesson drills (`study/<course>/*.drill.json`)
        if (hasRawStudy) {
            val studyFiles = rawStudyDir.walkTopDown()
                .onEnter { dir -> dir == rawStudyDir || (!dir.name.startsWith(".") && !dir.name.startsWith("_")) }
                .filter { it.isFile && it.name.lowercase().endsWith(".drill.json") }
                .sortedBy { it.relativeTo(rawStudyDir).invariantSeparatorsPath.lowercase() }
                .toList()
            for (file in studyFiles) {
                runCatching {
                    val d = JSONObject(file.readText(Charsets.UTF_8).removePrefix("\uFEFF"))
                    val courseFolder = file.relativeTo(rawStudyDir).invariantSeparatorsPath.substringBefore('/', "")
                    val itemsArr = JSONArray()
                    val formulasArr = JSONArray()
                    val sections = d.optJSONArray("sections") ?: JSONArray()
                    for (si in 0 until sections.length()) {
                        val sec = sections.optJSONObject(si) ?: continue
                        val secTitle = sec.optString("title", "")
                        val secItems = sec.optJSONArray("items") ?: JSONArray()
                        for (ii in 0 until secItems.length()) {
                            val rawItem = secItems.optJSONObject(ii) ?: continue
                            val norm = normalizeDrillItem(rawItem, section = secTitle)
                            itemsArr.put(norm)
                            if (norm.optString("type") == "recall" && secTitle.lowercase().contains("formula")) {
                                formulasArr.put(
                                    JSONObject().apply {
                                        put("name", norm.optString("stem", ""))
                                        put("tex", norm.optString("reveal", ""))
                                    },
                                )
                            }
                        }
                    }
                    val id = d.optString("id", file.nameWithoutExtension)
                    val rawSubject = d.optString("subject", "").ifBlank { courseFolder }
                    val subject = SubjectAliases.canonicalSubject(rawSubject, outline)
                    val group = resolveGroup(subject)
                    val lesson = d.optString("lesson", "")
                    val title = d.optString("title", id)
                    val order = extractLessonNumber(lesson)
                    val packObj = JSONObject().apply {
                        put("id", id)
                        put("kind", "lesson")
                        put("title", title)
                        put("subject", subject)
                        put("boardGroup", group)
                        put("lesson", lesson)
                        put("order", order)
                        put("guide", "")
                        put("formulas", formulasArr)
                        put("items", itemsArr)
                        d.optString("reviewer", "").takeIf { it.isNotBlank() }?.let { put("reviewer", it) }
                    }
                    rows.add(PackRow(group, subject, "lesson", order, title, packObj))
                }
            }
        }

        // 2. Topic drill bank (`drillbank/*.json`)
        if (hasRawBank) {
            val bankFiles = rawBankDir.walkTopDown()
                .filter { it.isFile && it.name.lowercase().endsWith(".json") }
                .sortedBy { it.relativeTo(rawBankDir).invariantSeparatorsPath.lowercase() }
                .toList()
            for (file in bankFiles) {
                runCatching {
                    val t = JSONObject(file.readText(Charsets.UTF_8).removePrefix("\uFEFF"))
                    val rawFormulas = t.optJSONArray("formulas") ?: JSONArray()
                    val fmap = LinkedHashMap<String, JSONObject>()
                    val formulasOut = JSONArray()
                    for (fi in 0 until rawFormulas.length()) {
                        val f = rawFormulas.optJSONObject(fi) ?: continue
                        val fid = f.optString("id", "")
                        if (fid.isNotEmpty()) fmap[fid] = f
                        val tex = f.optString("tex", "")
                        val md = f.optString("md", "")
                        formulasOut.put(
                            JSONObject().apply {
                                put("name", f.optString("name", ""))
                                put("tex", if (tex.isNotEmpty()) "$" + tex + "$" else md)
                            },
                        )
                    }
                    val rawItems = t.optJSONArray("items") ?: JSONArray()
                    val normalizedItems = ArrayList<JSONObject>(rawItems.length())
                    for (ii in 0 until rawItems.length()) {
                        val rawItem = rawItems.optJSONObject(ii) ?: continue
                        val refIds = rawItem.optJSONArray("f")
                        val hintParts = ArrayList<String>()
                        if (refIds != null) {
                            for (ri in 0 until refIds.length()) {
                                val f = fmap[refIds.optString(ri, "")] ?: continue
                                val fname = f.optString("name", "")
                                val ftex = f.optString("tex", "")
                                val fmd = f.optString("md", "")
                                val body = if (ftex.isNotEmpty()) "$$" + ftex + "$$" else fmd
                                hintParts.add("**$fname**: $body")
                            }
                        }
                        val tier = rawItem.optString("tier", "easy").ifBlank { "easy" }
                        normalizedItems.add(
                            normalizeDrillItem(rawItem, tier = tier, defaultHint = hintParts.joinToString("\n\n")),
                        )
                    }
                    normalizedItems.sortBy { obj ->
                        val idx = TIER_ORDER.indexOf(obj.optString("tier", ""))
                        if (idx >= 0) idx else 9
                    }
                    val itemsArr = JSONArray()
                    for (itObj in normalizedItems) itemsArr.put(itObj)

                    val tid = t.optString("id", file.nameWithoutExtension)
                    val rawSubject = t.optString("subject", "")
                    val subject = SubjectAliases.canonicalSubject(rawSubject, outline)
                    val group = resolveGroup(subject)
                    val lesson = t.optString("lesson", "")
                    val title = t.optString("title", tid)
                    val order = t.optDouble("order", 999.0).let { if (it.isNaN()) 999.0 else it }
                    val packObj = JSONObject().apply {
                        put("id", "bank-$tid")
                        put("kind", "topic")
                        put("title", title)
                        put("subject", subject)
                        put("boardGroup", group)
                        put("lesson", lesson)
                        put("order", order)
                        put("guide", formatSolvingGuide(t.opt("solvingGuide")))
                        put("formulas", formulasOut)
                        put("items", itemsArr)
                        t.optString("reviewer", "").takeIf { it.isNotBlank() }?.let { put("reviewer", it) }
                    }
                    rows.add(PackRow(group, subject, "topic", order, title, packObj))
                }
            }
        }

        rows.sortWith(
            compareBy<PackRow> { GROUP_ORDER[it.boardGroup] ?: 9 }
                .thenBy { it.subject }
                .thenBy { it.kind }
                .thenBy { it.order }
                .thenBy { it.title },
        )

        val packsArr = JSONArray()
        for (row in rows) packsArr.put(row.json)
        val outRoot = JSONObject().put("packs", packsArr)
        writeTextAtomically(File(contentDir, "drills/drill_packs.json"), outRoot.toString() + "\n")
        return rows.size
    }

    private fun normalizeDrillItem(
        raw: JSONObject,
        section: String = "",
        tier: String = "",
        defaultHint: String = "",
    ): JSONObject {
        val kind = raw.optString("type", "").ifBlank { "numeric" }
        val item = JSONObject().apply {
            put("id", raw.optString("id", ""))
            put("type", kind)
            put("section", section)
            put("tier", tier)
            put("title", raw.optString("title", ""))
        }
        if (kind == "recall") {
            item.put("stem", raw.optString("ask", raw.optString("stem", "")))
            item.put("reveal", raw.optString("reveal", ""))
            return item
        }

        item.put("stem", raw.optString("stem", ""))
        item.put("given", raw.optString("given", ""))

        val varsOut = JSONObject()
        val rawVars = raw.optJSONObject("vars")
        if (rawVars != null) {
            val keys = rawVars.keys()
            while (keys.hasNext()) {
                val k = keys.next()
                val v = rawVars.opt(k)
                varsOut.put(k, normalizeVarSpec(v))
            }
        }
        item.put("vars", varsOut)

        val calcArr = JSONArray()
        val rawCalc = raw.opt("calc")
        when (rawCalc) {
            is JSONArray -> {
                for (i in 0 until rawCalc.length()) {
                    val pair = rawCalc.optJSONArray(i) ?: continue
                    if (pair.length() >= 2) {
                        calcArr.put(JSONArray().put(pair.optString(0)).put(pair.optString(1)))
                    }
                }
            }
            is JSONObject -> {
                val keys = rawCalc.keys()
                while (keys.hasNext()) {
                    val k = keys.next()
                    calcArr.put(JSONArray().put(k).put(rawCalc.optString(k, "")))
                }
            }
        }
        item.put("calc", calcArr)
        item.put("ensure", raw.optJSONArray("ensure") ?: JSONArray())

        val rawParts = raw.optJSONArray("parts")
        val partsOut = JSONArray()
        if (rawParts != null && rawParts.length() > 0) {
            for (pi in 0 until rawParts.length()) {
                val p = rawParts.optJSONObject(pi) ?: continue
                partsOut.put(normalizeDrillPart(p, defaultHint))
            }
        } else {
            val synth = JSONObject().apply {
                put("ask", raw.optString("ask", ""))
                put("hint", raw.optString("hint", ""))
                put("work", raw.optString("work", ""))
                val ansArr = JSONArray()
                raw.optJSONObject("ans")?.let { ansArr.put(it) }
                put("answers", ansArr)
            }
            partsOut.put(normalizeDrillPart(synth, defaultHint))
        }
        item.put("parts", partsOut)
        return item
    }

    private fun normalizeVarSpec(spec: Any?): JSONObject {
        val out = JSONObject()
        when (spec) {
            is Number -> out.put("pick", JSONArray().put(spec.toDouble()))
            is JSONObject -> {
                for (k in listOf("min", "max", "step", "pick", "exact")) {
                    if (spec.has(k) && !spec.isNull(k)) {
                        out.put(k, spec.get(k))
                    }
                }
            }
        }
        return out
    }

    private fun normalizeDrillPart(p: JSONObject, defaultHint: String): JSONObject {
        val rawAnswers = p.optJSONArray("answers") ?: JSONArray()
        val answersOut = JSONArray()
        for (ai in 0 until rawAnswers.length()) {
            val a = rawAnswers.optJSONObject(ai) ?: continue
            val rawVal = a.opt("value")
            val valStr = when {
                rawVal == null || rawVal == JSONObject.NULL -> ""
                rawVal is String -> rawVal
                else -> rawVal.toString()
            }
            answersOut.put(
                JSONObject().apply {
                    put("label", a.optString("label", ""))
                    put("value", valStr)
                    put("unit", a.optString("unit", ""))
                    if (a.has("dp") && !a.isNull("dp")) put("dp", a.optInt("dp")) else put("dp", JSONObject.NULL)
                    put("tol", a.optDouble("tol", 0.01).let { if (it.isNaN()) 0.01 else it })
                    put("int", a.optBoolean("int", false))
                    put("neg", a.optBoolean("neg", false))
                },
            )
        }
        return JSONObject().apply {
            put("ask", p.optString("ask", ""))
            put("hint", p.optString("hint", "").ifBlank { defaultHint })
            put("work", p.optString("work", ""))
            put("answers", answersOut)
        }
    }

    private fun formatSolvingGuide(guide: Any?): String {
        if (guide is String) return guide.trim()
        if (guide !is JSONArray) return ""
        val out = ArrayList<String>()
        for (i in 0 until guide.length()) {
            val g = guide.optJSONObject(i) ?: continue
            g.optString("title", "").takeIf { it.isNotBlank() }?.let { out.add("## $it") }
            g.optString("spot", "").takeIf { it.isNotBlank() }?.let { out.add("**Spot it.** $it") }
            val steps = g.optJSONArray("steps")
            if (steps != null && steps.length() > 0) {
                out.add("**3-minute steps**")
                val lines = (0 until steps.length()).map { idx -> "${idx + 1}. ${steps.optString(idx)}" }
                out.add(lines.joinToString("\n"))
            }
            g.optString("traps", "").takeIf { it.isNotBlank() }?.let { out.add("> **Traps and conventions.** $it") }
            g.optString("check", "").takeIf { it.isNotBlank() }?.let { out.add("**Sanity check.** $it") }
        }
        return out.joinToString("\n\n")
    }

    private fun extractLessonNumber(text: String): Double {
        val m = LESSON_NUM_RE.find(text) ?: return 999.0
        return m.groupValues[1].toDoubleOrNull() ?: 999.0
    }

    private fun writeTextAtomically(target: File, text: String) {
        target.parentFile?.mkdirs()
        val part = File(target.parentFile, "${target.name}.part")
        part.writeText(text, Charsets.UTF_8)
        if (target.exists()) target.delete()
        if (!part.renameTo(target)) {
            part.copyTo(target, overwrite = true)
            part.delete()
        }
    }
}
