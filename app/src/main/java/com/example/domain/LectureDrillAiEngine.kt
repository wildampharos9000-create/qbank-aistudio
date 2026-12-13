package com.example.domain

import android.graphics.Bitmap
import android.graphics.BitmapFactory
import com.google.firebase.Firebase
import com.google.firebase.ai.GenerativeModel
import com.google.firebase.ai.ai
import com.google.firebase.ai.type.GenerativeBackend
import com.google.firebase.ai.type.Schema
import com.google.firebase.ai.type.ThinkingLevel
import com.google.firebase.ai.type.content
import com.google.firebase.ai.type.generationConfig
import com.google.firebase.ai.type.thinkingConfig
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.isActive
import kotlinx.coroutines.withContext
import kotlinx.coroutines.withTimeout
import org.json.JSONArray
import org.json.JSONObject
import java.io.ByteArrayOutputStream
import java.io.File
import java.util.Locale

/**
 * Gemini-powered Lecture Drill generator, modifier, and validator.
 *
 * Uses Firebase AI Logic (`Firebase.ai`) with `gemini-4-hydrogen` (primary, `ThinkingLevel.LOW`)
 * and `gemini-3.5-flash-lite` (fallback, `ThinkingLevel.MINIMAL`).
 *
 * Prompt defaults are distilled directly from the owner's Antigravity skills:
 * `reading-pack-builder/references/drill-format.md` and `reviewer-builder/SKILL.md`.
 */
object LectureDrillAiEngine {

    const val MAX_INLINE_TOTAL_BYTES: Long = 18L * 1024L * 1024L // Safe margin under 20 MB inline cap
    private const val PRIMARY_TIMEOUT_MS = 25_000L
    private const val FALLBACK_TIMEOUT_MS = 35_000L

    sealed interface HistoryPreferenceAction {
        /** Base ON + Uploads OFF -> revert immediately to base unedited reading-pack drill. */
        data object RevertToBase : HistoryPreferenceAction

        /** Base ON + Uploads ON + exact sourceSignature already cached -> restore cached version. */
        data class RestoreCachedVersion(val version: LectureDrillVersion) : HistoryPreferenceAction

        /** Base ON + Uploads ON + new combination -> send base + uploads to Gemini. */
        data class GenerateModified(val signature: String) : HistoryPreferenceAction

        /** Base OFF + Uploads ON -> resend uploads alone to Gemini and auto-save as Custom Lecture Drill. */
        data class GenerateCustomStandalone(val signature: String) : HistoryPreferenceAction

        /** Both base and uploads are OFF -> invalid selection, tell user to enable at least one source. */
        data object NoSourcesEnabled : HistoryPreferenceAction
    }

    /** Deterministic signature capturing which sources produced a drill version. */
    fun sourceSignature(useBasePack: Boolean, enabledSourceIds: List<String>): String {
        val sortedIds = enabledSourceIds.map { it.trim() }.filter { it.isNotEmpty() }.distinct().sorted()
        return "base=${if (useBasePack) 1 else 0}|uploads=${sortedIds.joinToString(",")}"
    }

    /**
     * Pure decision matrix for the Lecture Drill Version History & Sources "Save preferences" action:
     * - Base ON + Uploads OFF -> revert to base unedited drill.
     * - Base ON + Uploads ON -> restore matching cached version if available, else generate.
     * - Base OFF + Uploads ON -> automatically generate & save standalone Custom Lecture Drill.
     */
    fun resolveHistoryPreferenceAction(
        useBasePack: Boolean,
        enabledSourceIds: List<String>,
        existingVersions: List<LectureDrillVersion>,
    ): HistoryPreferenceAction {
        val cleanUploads = enabledSourceIds.map { it.trim() }.filter { it.isNotEmpty() }.distinct().sorted()
        if (!useBasePack && cleanUploads.isEmpty()) {
            return HistoryPreferenceAction.NoSourcesEnabled
        }
        if (useBasePack && cleanUploads.isEmpty()) {
            return HistoryPreferenceAction.RevertToBase
        }
        val sig = sourceSignature(useBasePack, cleanUploads)
        if (!useBasePack) {
            return HistoryPreferenceAction.GenerateCustomStandalone(sig)
        }
        val cached = existingVersions
            .filter { it.sourceSignature == sig && it.useBasePack }
            .maxByOrNull { it.createdAt }
        return if (cached != null) {
            HistoryPreferenceAction.RestoreCachedVersion(cached)
        } else {
            HistoryPreferenceAction.GenerateModified(sig)
        }
    }

    /**
     * Preconstructed editable default prompt distilled from Antigravity's
     * `reading-pack-builder/references/drill-format.md` and `reviewer-builder/SKILL.md`.
     */
    fun defaultModifyPrompt(
        baseTitle: String,
        baseSubject: String,
        useBasePack: Boolean,
    ): String = if (useBasePack) {
        """
        Update and expand the lecture drill "$baseTitle" ($baseSubject) using the attached lecture material on top of the base reading pack.
        Follow these strict QBank drill rules:
        1. Structure into 4 sections in order: "Formulas from memory" (recall), "Problems with fresh numbers" (numeric), "Terms" (recall), and "Theory check" (recall).
        2. Keep existing item IDs intact when retaining base items, and add new high-yield formulas, worked fresh-number problems, terms, and exam pitfalls from the uploaded lecture material.
        3. For every numeric problem:
           - Use realistic Philippine Mechanical Engineering board exam numbers (`vars` with sensible min/max/step or discrete `pick` values).
           - Compute every intermediate and final answer in `calc` (in dependency order) using valid math expressions (`+`, `-`, `*`, `/`, `^`, `sqrt()`, `sin()`, `cos()`, `tan()`, `ln()`, `log()`, `pi`, `e`, `min()`, `max()`, `abs()`).
           - Add `ensure` guards (e.g., `T2 > T1`, `eta > 0 && eta < 1`) whenever physical validity or denominators require it.
           - Keep every variable interpolated in `stem`, `given`, `hint`, `work` as `{var}` matching a key in `vars` or `calc`.
        4. Voice: clear engineering professor register, direct headings, no fluff or metaphors.
        5. Math formatting: use clean KaTeX-safe LaTeX (`${'$'}...${'$'}` inline, `${'$'}${'$'}...${'$'}${'$'}` display). Always write `\%` for literal percent inside math and `\,{}^\circ\text{C}` for degrees.
        """.trimIndent()
    } else {
        defaultCustomPrompt(baseSubject)
    }

    fun defaultCustomPrompt(subjectHint: String): String {
        val subjectClause = if (subjectHint.isNotBlank()) " for $subjectHint" else ""
        return """
        Build a brand-new standalone QBank lecture drill$subjectClause solely from the uploaded lecture notes/files.
        Generate a concise, accurate drill `title` that reflects the uploaded lesson.
        Follow these strict QBank drill rules:
        1. Structure into 4 sections in order: "Formulas from memory" (recall), "Problems with fresh numbers" (numeric), "Terms" (recall), and "Theory check" (recall).
        2. Include 3–6 recall formulas, 3–5 multi-step or single-step numeric problems with fresh numbers, 2–4 key terms, and 2–4 conceptual/exam-trap theory checks grounded directly in the uploaded files.
        3. For every numeric problem:
           - Use realistic engineering parameter ranges (`vars` with min/max/step or `pick`).
           - Compute every intermediate and final answer in `calc` (in dependency order) using valid expressions (`+`, `-`, `*`, `/`, `^`, `sqrt()`, `sin()`, `cos()`, `tan()`, `ln()`, `log()`, `pi`, `e`, `min()`, `max()`, `abs()`).
           - Add `ensure` guards whenever physical constraints or non-zero denominators matter.
           - Use `{var}` placeholders in `stem`, `given`, `hint`, and `work` matching defined `vars`/`calc` names.
        4. Voice: direct Philippine Mechanical Engineering review professor register, no filler.
        5. Math formatting: clean KaTeX-safe LaTeX (`${'$'}...${'$'}` inline, `${'$'}${'$'}...${'$'}${'$'}` display), always `\%` inside math and `\,{}^\circ\text{C}` for degrees.
        """.trimIndent()
    }

    private fun drillResponseSchema(): Schema = Schema.obj(
        properties = mapOf(
            "title" to Schema.string(description = "Concise, clear lecture drill title."),
            "subject" to Schema.string(description = "Subject name, e.g. Thermodynamics, Machine Design."),
            "lesson" to Schema.string(description = "Short lesson subtitle."),
            "formulas" to Schema.array(
                items = Schema.obj(
                    properties = mapOf(
                        "name" to Schema.string(),
                        "tex" to Schema.string(),
                    ),
                ),
            ),
            "items" to Schema.array(
                items = Schema.obj(
                    properties = mapOf(
                        "id" to Schema.string(),
                        "type" to Schema.enumeration(listOf("numeric", "recall")),
                        "section" to Schema.string(),
                        "title" to Schema.string(),
                        "stem" to Schema.string(),
                        "given" to Schema.string(),
                        "reveal" to Schema.string(),
                        "vars" to Schema.array(
                            items = Schema.obj(
                                properties = mapOf(
                                    "name" to Schema.string(),
                                    "min" to Schema.double(),
                                    "max" to Schema.double(),
                                    "step" to Schema.double(),
                                    "pick" to Schema.array(items = Schema.double()),
                                    "exact" to Schema.boolean(),
                                ),
                                optionalProperties = listOf("min", "max", "step", "pick", "exact"),
                            ),
                        ),
                        "calc" to Schema.array(
                            items = Schema.obj(
                                properties = mapOf(
                                    "name" to Schema.string(),
                                    "formula" to Schema.string(),
                                ),
                            ),
                        ),
                        "ensure" to Schema.array(items = Schema.string()),
                        "parts" to Schema.array(
                            items = Schema.obj(
                                properties = mapOf(
                                    "ask" to Schema.string(),
                                    "hint" to Schema.string(),
                                    "work" to Schema.string(),
                                    "answers" to Schema.array(
                                        items = Schema.obj(
                                            properties = mapOf(
                                                "label" to Schema.string(),
                                                "value" to Schema.string(),
                                                "unit" to Schema.string(),
                                                "tol" to Schema.double(),
                                                "int" to Schema.boolean(),
                                                "dp" to Schema.integer(),
                                            ),
                                            optionalProperties = listOf("unit", "tol", "int", "dp"),
                                        ),
                                    ),
                                ),
                                optionalProperties = listOf("hint", "work"),
                            ),
                        ),
                    ),
                    optionalProperties = listOf("given", "reveal", "vars", "calc", "ensure", "parts"),
                ),
            ),
        ),
        optionalProperties = listOf("subject", "lesson", "formulas"),
    )

    private val primaryModel: GenerativeModel by lazy {
        Firebase.ai(backend = GenerativeBackend.googleAI()).generativeModel(
            modelName = "gemini-4-hydrogen",
            generationConfig = generationConfig {
                temperature = 0.25f
                maxOutputTokens = 8192
                responseMimeType = "application/json"
                responseSchema = drillResponseSchema()
                thinkingConfig = thinkingConfig {
                    thinkingLevel = ThinkingLevel.LOW
                }
            },
        )
    }

    private val fallbackModel: GenerativeModel by lazy {
        Firebase.ai(backend = GenerativeBackend.googleAI()).generativeModel(
            modelName = "gemini-3.5-flash-lite",
            generationConfig = generationConfig {
                temperature = 0.25f
                maxOutputTokens = 8192
                responseMimeType = "application/json"
                responseSchema = drillResponseSchema()
                thinkingConfig = thinkingConfig {
                    thinkingLevel = ThinkingLevel.MINIMAL
                }
            },
        )
    }

    /**
     * Generates a modified or custom lecture drill via Firebase AI Logic using multimodal inputs.
     * Validates every numeric item via [DrillMathEngine.instantiate] before returning.
     */
    suspend fun generateLectureDrill(
        basePack: DrillPack?,
        baseMarkdown: String?,
        useBasePack: Boolean,
        uploadedSources: List<LectureDrillSource>,
        userPrompt: String,
        fallbackId: String,
        fallbackSubject: String,
        fallbackBoardGroup: String,
        isCustomStandalone: Boolean,
        onStatus: (String) -> Unit = {},
    ): Result<Pair<DrillPack, String>> = withContext(Dispatchers.IO) {
        try {
            if (!useBasePack && uploadedSources.isEmpty()) {
                return@withContext Result.failure(
                    IllegalArgumentException("Enable at least one uploaded file or the base reading pack."),
                )
            }

            onStatus("Preparing source materials…")
            var totalInlineBytes = 0L
            val preparedAttachments = mutableListOf<PreparedAttachment>()

            for (src in uploadedSources) {
                val file = File(src.localPath)
                if (!file.exists() || !file.isFile) continue
                val prep = prepareAttachment(src, file)
                totalInlineBytes += prep.inlineBytes
                if (totalInlineBytes > MAX_INLINE_TOTAL_BYTES) {
                    return@withContext Result.failure(
                        IllegalStateException(
                            "Attached files exceed the 18 MB limit for a single Gemini request. Toggle off or remove a large file and retry.",
                        ),
                    )
                }
                preparedAttachments += prep
            }

            if (!useBasePack && preparedAttachments.isEmpty()) {
                return@withContext Result.failure(
                    IllegalStateException("Could not read any attached files from device storage."),
                )
            }

            val multimodalInput = content {
                text(
                    buildString {
                        appendLine("INSTRUCTIONS:")
                        appendLine(userPrompt.trim())
                        appendLine()
                        if (useBasePack && basePack != null) {
                            appendLine("BASE LECTURE DRILL METADATA:")
                            appendLine("id: ${basePack.id}")
                            appendLine("title: ${basePack.title}")
                            appendLine("subject: ${basePack.subject}")
                            appendLine("boardGroup: ${basePack.boardGroup}")
                            appendLine()
                            appendLine("CURRENT BASE DRILL JSON (keep existing item IDs when preserving base items):")
                            appendLine(serializeCanonicalPackJson(basePack).take(45_000))
                            appendLine()
                        }
                        if (useBasePack && !baseMarkdown.isNullOrBlank()) {
                            appendLine("BASE READING PACK MARKDOWN:")
                            appendLine(baseMarkdown.take(45_000))
                            appendLine()
                        }
                        if (preparedAttachments.isNotEmpty()) {
                            appendLine("UPLOADED LECTURE SOURCES (${preparedAttachments.size} file${if (preparedAttachments.size == 1) "" else "s"}):")
                            preparedAttachments.forEachIndexed { idx, att ->
                                appendLine("${idx + 1}. ${att.displayName} (${att.mimeType})")
                            }
                        }
                    },
                )
                for (att in preparedAttachments) {
                    when (att) {
                        is PreparedAttachment.TextChunk -> {
                            text("--- BEGIN FILE: ${att.displayName} ---\n${att.content}\n--- END FILE: ${att.displayName} ---")
                        }
                        is PreparedAttachment.InlineBinary -> {
                            inlineData(att.bytes, att.mimeType)
                        }
                    }
                }
            }

            onStatus("Generating lecture drill with Gemini…")
            val rawJson = streamWithFallback(multimodalInput, onStatus)
                .trim()
                .removePrefix("```json")
                .removePrefix("```")
                .removeSuffix("```")
                .trim()

            if (rawJson.isBlank()) {
                return@withContext Result.failure(
                    IllegalStateException("Gemini returned an empty response. Please try again."),
                )
            }

            onStatus("Validating formulas and fresh-number generators…")
            val parsed = parseDrillPackJson(
                rawJson = rawJson,
                fallbackId = fallbackId,
                fallbackSubject = fallbackSubject.ifBlank { basePack?.subject.orEmpty() },
                fallbackBoardGroup = fallbackBoardGroup.ifBlank { basePack?.boardGroup.orEmpty() },
                isCustom = isCustomStandalone,
                isModified = !isCustomStandalone,
            )
            val validated = validateDrillPack(parsed)
            if (validated.items.isEmpty()) {
                return@withContext Result.failure(
                    IllegalStateException("Gemini generated a drill with no valid items. Try clarifying your prompt or adding more source material."),
                )
            }
            val canonicalJson = serializeCanonicalPackJson(validated)
            Result.success(validated to canonicalJson)
        } catch (ce: CancellationException) {
            if (!currentCoroutineContext().isActive) throw ce
            Result.failure(IllegalStateException("Generation timed out. Check your connection and try again."))
        } catch (t: Throwable) {
            val detail = t.message?.takeIf { it.isNotBlank() } ?: t::class.java.simpleName
            Result.failure(IllegalStateException("Gemini generation failed: $detail", t))
        }
    }

    private suspend fun streamWithFallback(
        prompt: com.google.firebase.ai.type.Content,
        onStatus: (String) -> Unit,
    ): String {
        return try {
            withTimeout(PRIMARY_TIMEOUT_MS) {
                val sb = StringBuilder()
                var chunks = 0
                primaryModel.generateContentStream(prompt).collect { chunk ->
                    chunk.text?.let {
                        sb.append(it)
                        chunks++
                        if (chunks % 6 == 0) {
                            onStatus("Building drill items (${sb.length / 1024 + 1} KB received)…")
                        }
                    }
                }
                sb.toString()
            }
        } catch (ce: CancellationException) {
            if (!currentCoroutineContext().isActive) throw ce
            onStatus("Primary model timed out — switching to fast fallback…")
            withTimeout(FALLBACK_TIMEOUT_MS) {
                val sb = StringBuilder()
                fallbackModel.generateContentStream(prompt).collect { chunk ->
                    chunk.text?.let { sb.append(it) }
                }
                sb.toString()
            }
        } catch (_: Throwable) {
            onStatus("Retrying with fallback model…")
            withTimeout(FALLBACK_TIMEOUT_MS) {
                val sb = StringBuilder()
                fallbackModel.generateContentStream(prompt).collect { chunk ->
                    chunk.text?.let { sb.append(it) }
                }
                sb.toString()
            }
        }
    }

    private sealed interface PreparedAttachment {
        val displayName: String
        val mimeType: String
        val inlineBytes: Long

        data class TextChunk(
            override val displayName: String,
            override val mimeType: String,
            val content: String,
        ) : PreparedAttachment {
            override val inlineBytes: Long get() = 0L
        }

        data class InlineBinary(
            override val displayName: String,
            override val mimeType: String,
            val bytes: ByteArray,
        ) : PreparedAttachment {
            override val inlineBytes: Long get() = bytes.size.toLong()
        }
    }

    private fun prepareAttachment(src: LectureDrillSource, file: File): PreparedAttachment {
        val mime = src.mimeType.lowercase(Locale.ROOT)
        val ext = src.displayName.substringAfterLast('.', "").lowercase(Locale.ROOT)
        val isPlainText = mime.startsWith("text/") || ext in setOf("md", "markdown", "txt", "csv", "json")
        if (isPlainText) {
            val content = file.readText(Charsets.UTF_8).take(60_000)
            return PreparedAttachment.TextChunk(src.displayName, src.mimeType, content)
        }
        if (mime.startsWith("image/") || ext in setOf("jpg", "jpeg", "png", "webp")) {
            val compressed = downscaleImageForGemini(file)
            if (compressed != null) {
                return PreparedAttachment.InlineBinary(src.displayName, "image/jpeg", compressed)
            }
        }
        val bytes = file.readBytes()
        val effectiveMime = if (mime.isBlank() || mime == "application/octet-stream") {
            if (ext == "pdf") "application/pdf" else "application/octet-stream"
        } else {
            mime
        }
        return PreparedAttachment.InlineBinary(src.displayName, effectiveMime, bytes)
    }

    private fun downscaleImageForGemini(file: File, maxDim: Int = 1600): ByteArray? = runCatching {
        val bounds = BitmapFactory.Options().apply { inJustDecodeBounds = true }
        BitmapFactory.decodeFile(file.absolutePath, bounds)
        val w = bounds.outWidth
        val h = bounds.outHeight
        if (w <= 0 || h <= 0) return@runCatching null
        var sample = 1
        while (maxOf(w / sample, h / sample) > maxDim * 2) {
            sample *= 2
        }
        val opts = BitmapFactory.Options().apply { inSampleSize = sample }
        val decoded = BitmapFactory.decodeFile(file.absolutePath, opts) ?: return@runCatching null
        val scale = minOf(1f, maxDim.toFloat() / maxOf(decoded.width, decoded.height).toFloat())
        val finalBmp = if (scale < 0.99f) {
            Bitmap.createScaledBitmap(
                decoded,
                (decoded.width * scale).toInt().coerceAtLeast(1),
                (decoded.height * scale).toInt().coerceAtLeast(1),
                true,
            ).also { if (it != decoded) decoded.recycle() }
        } else {
            decoded
        }
        val out = ByteArrayOutputStream()
        finalBmp.compress(Bitmap.CompressFormat.JPEG, 85, out)
        finalBmp.recycle()
        out.toByteArray()
    }.getOrNull()

    /**
     * Parses canonical or Antigravity `.drill.json` into a [DrillPack].
     * Supports:
     * - flat `items: [...]` OR nested `sections: [{ title, items: [...] }]`
     * - `vars` as JSONObject OR JSONArray of `{ name, min, max, step, pick, exact }`
     * - `calc` as JSONArray of `{ name, formula }`, JSONArray of `[name, formula]`, OR JSONObject
     */
    fun parseDrillPackJson(
        rawJson: String,
        fallbackId: String,
        fallbackSubject: String = "",
        fallbackBoardGroup: String = "",
        isCustom: Boolean = false,
        isModified: Boolean = false,
    ): DrillPack {
        val root = JSONObject(rawJson)
        val id = root.optString("id").ifBlank { fallbackId }
        val title = root.optString("title").ifBlank { "Lecture drill" }
        val subject = root.optString("subject").ifBlank { fallbackSubject }
        val boardGroup = root.optString("boardGroup").ifBlank { fallbackBoardGroup }
        val lesson = root.optString("lesson").ifBlank { title }
        val reviewer = root.optString("reviewer").orEmpty()
        val guide = root.optString("guide").orEmpty()

        val formulas = mutableListOf<Pair<String, String>>()
        val fArr = root.optJSONArray("formulas")
        if (fArr != null) {
            for (i in 0 until fArr.length()) {
                val fo = fArr.optJSONObject(i) ?: continue
                val fn = fo.optString("name").trim()
                val ft = fo.optString("tex").trim()
                if (fn.isNotEmpty() || ft.isNotEmpty()) formulas += fn to ft
            }
        }

        val items = mutableListOf<DrillItemSpec>()
        val flatItems = root.optJSONArray("items")
        if (flatItems != null && flatItems.length() > 0) {
            for (i in 0 until flatItems.length()) {
                val io = flatItems.optJSONObject(i) ?: continue
                parseItemObject(io, defaultSection = io.optString("section"), index = i)?.let { items += it }
            }
        } else {
            val sectionsArr = root.optJSONArray("sections")
            if (sectionsArr != null) {
                var idx = 0
                for (s in 0 until sectionsArr.length()) {
                    val so = sectionsArr.optJSONObject(s) ?: continue
                    val secTitle = so.optString("title").trim()
                    val secItems = so.optJSONArray("items") ?: continue
                    for (j in 0 until secItems.length()) {
                        val io = secItems.optJSONObject(j) ?: continue
                        parseItemObject(io, defaultSection = secTitle, index = idx++)?.let { items += it }
                    }
                }
            }
        }

        return DrillPack(
            id = id,
            title = title,
            subject = subject,
            boardGroup = boardGroup,
            lesson = lesson,
            formulas = formulas,
            items = items,
            kind = DrillPackKind.LESSON,
            guide = guide,
            reviewer = reviewer,
            isCustomLecture = isCustom,
            isModifiedLecture = isModified,
        )
    }

    private fun parseItemObject(io: JSONObject, defaultSection: String, index: Int): DrillItemSpec? {
        val rawType = io.optString("type").lowercase(Locale.ROOT)
        val hasParts = (io.optJSONArray("parts")?.length() ?: 0) > 0
        val kind = when {
            rawType == "recall" -> DrillItemKind.RECALL
            rawType == "numeric" -> DrillItemKind.NUMERIC
            hasParts -> DrillItemKind.NUMERIC
            else -> DrillItemKind.RECALL
        }
        val itemId = io.optString("id").ifBlank { "item_${index + 1}" }
        val title = io.optString("title").ifBlank { "Item ${index + 1}" }
        val stem = io.optString("stem").ifBlank { io.optString("ask") }.trim()
        val given = io.optString("given").trim()
        val reveal = io.optString("reveal").trim()
        val section = io.optString("section").ifBlank { defaultSection }.trim()

        if (kind == DrillItemKind.RECALL) {
            if (stem.isBlank() && reveal.isBlank()) return null
            return DrillItemSpec(
                id = itemId,
                title = title,
                stem = stem.ifBlank { title },
                given = given,
                parts = emptyList(),
                kind = DrillItemKind.RECALL,
                reveal = reveal,
                section = section.ifBlank { "Formulas from memory" },
            )
        }

        val varsMap = LinkedHashMap<String, DrillVarSpec>()
        when (val varsRaw = io.opt("vars")) {
            is JSONObject -> {
                val keys = varsRaw.keys()
                while (keys.hasNext()) {
                    val k = keys.next()
                    val vo = varsRaw.optJSONObject(k) ?: continue
                    varsMap[k] = parseVarSpec(vo)
                }
            }
            is JSONArray -> {
                for (v in 0 until varsRaw.length()) {
                    val vo = varsRaw.optJSONObject(v) ?: continue
                    val name = vo.optString("name").trim()
                    if (name.isNotEmpty()) varsMap[name] = parseVarSpec(vo)
                }
            }
        }

        val calcMap = LinkedHashMap<String, String>()
        when (val calcRaw = io.opt("calc")) {
            is JSONArray -> {
                for (c in 0 until calcRaw.length()) {
                    val pair = calcRaw.optJSONArray(c)
                    if (pair != null && pair.length() >= 2) {
                        val k = pair.optString(0).trim()
                        val expr = pair.optString(1).trim()
                        if (k.isNotEmpty() && expr.isNotEmpty()) calcMap[k] = expr
                    } else {
                        val co = calcRaw.optJSONObject(c)
                        if (co != null) {
                            val k = co.optString("name").trim()
                            val expr = co.optString("formula").ifBlank { co.optString("expr") }.trim()
                            if (k.isNotEmpty() && expr.isNotEmpty()) calcMap[k] = expr
                        }
                    }
                }
            }
            is JSONObject -> {
                val keys = calcRaw.keys()
                while (keys.hasNext()) {
                    val k = keys.next()
                    val expr = calcRaw.optString(k).trim()
                    if (k.isNotEmpty() && expr.isNotEmpty()) calcMap[k] = expr
                }
            }
        }

        val ensureList = mutableListOf<String>()
        val ensArr = io.optJSONArray("ensure")
        if (ensArr != null) {
            for (e in 0 until ensArr.length()) {
                val cond = ensArr.optString(e).trim()
                if (cond.isNotEmpty()) ensureList += cond
            }
        }

        val partsList = mutableListOf<DrillPartSpec>()
        val partsArr = io.optJSONArray("parts")
        if (partsArr != null) {
            for (p in 0 until partsArr.length()) {
                val po = partsArr.optJSONObject(p) ?: continue
                val answers = mutableListOf<DrillAnswerSpec>()
                val ansArr = po.optJSONArray("answers")
                if (ansArr != null) {
                    for (a in 0 until ansArr.length()) {
                        val ao = ansArr.optJSONObject(a) ?: continue
                        val valExpr = ao.optString("value").ifBlank { ao.optString("calc") }.trim()
                        if (valExpr.isEmpty()) continue
                        answers += DrillAnswerSpec(
                            label = ao.optString("label").ifBlank { "Answer" },
                            valueExpr = valExpr,
                            unit = ao.optString("unit").trim(),
                            tol = ao.optDouble("tol", 0.01).takeIf { !it.isNaN() && it > 0.0 } ?: 0.01,
                            isInt = ao.optBoolean("int", false),
                            dp = if (ao.has("dp") && !ao.isNull("dp")) ao.optInt("dp", 2) else 2,
                        )
                    }
                }
                if (answers.isNotEmpty()) {
                    partsList += DrillPartSpec(
                        ask = po.optString("ask").ifBlank { "Find the value." },
                        hint = po.optString("hint").trim(),
                        work = po.optString("work").trim(),
                        answers = answers,
                    )
                }
            }
        }

        if (partsList.isEmpty()) return null
        return DrillItemSpec(
            id = itemId,
            title = title,
            stem = stem.ifBlank { title },
            given = given,
            vars = varsMap,
            calc = calcMap,
            ensure = ensureList,
            parts = partsList,
            kind = DrillItemKind.NUMERIC,
            section = section.ifBlank { "Problems with fresh numbers" },
        )
    }

    private fun parseVarSpec(vo: JSONObject): DrillVarSpec {
        val pickList = mutableListOf<Double>()
        val pickArr = vo.optJSONArray("pick")
        if (pickArr != null) {
            for (k in 0 until pickArr.length()) {
                val d = pickArr.optDouble(k)
                if (!d.isNaN() && !d.isInfinite()) pickList += d
            }
        }
        return DrillVarSpec(
            min = vo.optDouble("min", 0.0).takeIf { !it.isNaN() } ?: 0.0,
            max = vo.optDouble("max", 0.0).takeIf { !it.isNaN() } ?: 0.0,
            step = vo.optDouble("step", 1.0).takeIf { !it.isNaN() && it > 0.0 } ?: 1.0,
            pick = pickList,
            exact = vo.optBoolean("exact", false),
        )
    }

    /**
     * Validates a generated [DrillPack]: every recall item with text is kept, and every numeric
     * item must successfully instantiate with finite answers via [DrillMathEngine.instantiate].
     */
    fun validateDrillPack(pack: DrillPack): DrillPack {
        val validItems = pack.items.filter { item ->
            if (item.kind == DrillItemKind.RECALL) {
                item.stem.isNotBlank() || item.reveal.isNotBlank()
            } else {
                var ok = false
                for (attempt in 0 until 12) {
                    val inst = runCatching {
                        DrillMathEngine.instantiate(item, rnd = kotlin.random.Random((attempt + 1) * 7919L))
                    }.getOrNull()
                    if (inst != null &&
                        inst.parts.isNotEmpty() &&
                        inst.parts.all { p ->
                            p.answers.isNotEmpty() && p.answers.all { !it.expectedValue.isNaN() && !it.expectedValue.isInfinite() }
                        }
                    ) {
                        ok = true
                        break
                    }
                }
                ok
            }
        }
        return pack.copy(items = validItems)
    }

    /** Serializes a [DrillPack] into canonical JSON for Room storage and reliable round-tripping. */
    fun serializeCanonicalPackJson(pack: DrillPack): String {
        val root = JSONObject()
        root.put("id", pack.id)
        root.put("title", pack.title)
        root.put("subject", pack.subject)
        root.put("boardGroup", pack.boardGroup)
        root.put("lesson", pack.lesson)
        if (pack.reviewer.isNotBlank()) root.put("reviewer", pack.reviewer)
        if (pack.guide.isNotBlank()) root.put("guide", pack.guide)

        val fArr = JSONArray()
        for ((name, tex) in pack.formulas) {
            fArr.put(JSONObject().apply {
                put("name", name)
                put("tex", tex)
            })
        }
        root.put("formulas", fArr)

        val itemsArr = JSONArray()
        for (item in pack.items) {
            val io = JSONObject()
            io.put("id", item.id)
            io.put("type", if (item.kind == DrillItemKind.RECALL) "recall" else "numeric")
            io.put("section", item.section)
            io.put("title", item.title)
            io.put("stem", item.stem)
            if (item.given.isNotBlank()) io.put("given", item.given)
            if (item.reveal.isNotBlank()) io.put("reveal", item.reveal)

            if (item.vars.isNotEmpty()) {
                val vo = JSONObject()
                for ((k, spec) in item.vars) {
                    val so = JSONObject()
                    if (spec.pick.isNotEmpty()) {
                        val pa = JSONArray()
                        spec.pick.forEach { pa.put(it) }
                        so.put("pick", pa)
                    } else {
                        so.put("min", spec.min)
                        so.put("max", spec.max)
                        so.put("step", spec.step)
                    }
                    if (spec.exact) so.put("exact", true)
                    vo.put(k, so)
                }
                io.put("vars", vo)
            }

            if (item.calc.isNotEmpty()) {
                val ca = JSONArray()
                for ((k, expr) in item.calc) {
                    ca.put(JSONArray().apply {
                        put(k)
                        put(expr)
                    })
                }
                io.put("calc", ca)
            }

            if (item.ensure.isNotEmpty()) {
                val ea = JSONArray()
                item.ensure.forEach { ea.put(it) }
                io.put("ensure", ea)
            }

            if (item.parts.isNotEmpty()) {
                val pa = JSONArray()
                for (part in item.parts) {
                    val po = JSONObject()
                    po.put("ask", part.ask)
                    if (part.hint.isNotBlank()) po.put("hint", part.hint)
                    if (part.work.isNotBlank()) po.put("work", part.work)
                    val aa = JSONArray()
                    for (ans in part.answers) {
                        val ao = JSONObject()
                        ao.put("label", ans.label)
                        ao.put("value", ans.valueExpr)
                        if (ans.unit.isNotBlank()) ao.put("unit", ans.unit)
                        ao.put("tol", ans.tol)
                        if (ans.isInt) ao.put("int", true)
                        if (ans.dp != null) ao.put("dp", ans.dp)
                        aa.put(ao)
                    }
                    po.put("answers", aa)
                    pa.put(po)
                }
                io.put("parts", pa)
            }
            itemsArr.put(io)
        }
        root.put("items", itemsArr)
        return root.toString()
    }
}
