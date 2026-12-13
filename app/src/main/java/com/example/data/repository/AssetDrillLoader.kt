package com.example.data.repository

import android.content.Context
import com.example.domain.DrillAnswerSpec
import com.example.domain.DrillItemKind
import com.example.domain.DrillItemSpec
import com.example.domain.DrillPack
import com.example.domain.DrillPackKind
import com.example.domain.DrillPartSpec
import com.example.domain.DrillTier
import com.example.domain.DrillVarSpec
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.json.JSONArray
import org.json.JSONObject

/**
 * Loads the lesson drills and the topic drill bank bundled in assets/drills/drill_packs.json.
 * The file is written by tools/sync_from_qbank.py from the main qbank repository, which
 * normalises both sources into one shape, so this loader only maps JSON to domain models.
 */
class AssetDrillLoader(
    context: Context,
    private val contentSource: ContentSource = ContentSource(context),
) {

    suspend fun loadPacks(downloadedOnly: Boolean = false): List<DrillPack> = withContext(Dispatchers.IO) {
        val raw = try {
            if (downloadedOnly) {
                contentSource.readDownloadedText(PATH) ?: return@withContext emptyList()
            } else {
                contentSource.readText(PATH)
            }
        } catch (_: Exception) {
            return@withContext emptyList()
        }
        parsePacks(raw)
    }

    companion object {
        const val PATH = "drills/drill_packs.json"

        fun parsePacks(raw: String): List<DrillPack> {
            val arr = JSONObject(raw).optJSONArray("packs") ?: return emptyList()
            return List(arr.length()) { i -> arr.getJSONObject(i) }.mapNotNull { obj ->
                try {
                    parsePack(obj)
                } catch (_: Exception) {
                    null
                }
            }
        }

        private fun parsePack(obj: JSONObject): DrillPack {
            val formulas = obj.optJSONArray("formulas").objects().map {
                it.optString("name") to it.optString("tex")
            }
            val items = obj.optJSONArray("items").objects().map(::parseItem)
            return DrillPack(
                id = obj.getString("id"),
                title = obj.optString("title"),
                subject = obj.optString("subject"),
                boardGroup = obj.optString("boardGroup"),
                lesson = obj.optString("lesson"),
                formulas = formulas,
                items = items,
                kind = if (obj.optString("kind") == "topic") DrillPackKind.TOPIC else DrillPackKind.LESSON,
                guide = obj.optString("guide"),
                reviewer = obj.optString("reviewer"),
            )
        }

        private fun parseItem(obj: JSONObject): DrillItemSpec {
            val kind = if (obj.optString("type") == "recall") DrillItemKind.RECALL else DrillItemKind.NUMERIC
            val varsObj = obj.optJSONObject("vars")
            val vars = LinkedHashMap<String, DrillVarSpec>()
            varsObj?.keys()?.forEach { k -> vars[k] = parseVar(varsObj.getJSONObject(k)) }
            // [[name, formula], ...] in the order they must be worked out
            val calc = LinkedHashMap<String, String>()
            obj.optJSONArray("calc")?.let { arr ->
                for (i in 0 until arr.length()) {
                    val pair = arr.getJSONArray(i)
                    calc[pair.getString(0)] = pair.getString(1)
                }
            }
            val ensure = obj.optJSONArray("ensure").strings()
            return DrillItemSpec(
                id = obj.optString("id"),
                title = obj.optString("title"),
                stem = obj.optString("stem"),
                given = obj.optString("given"),
                vars = vars,
                calc = calc,
                ensure = ensure,
                parts = obj.optJSONArray("parts").objects().map(::parsePart),
                kind = kind,
                reveal = obj.optString("reveal"),
                section = obj.optString("section"),
                tier = DrillTier.fromKey(obj.optString("tier")),
            )
        }

        private fun parseVar(obj: JSONObject): DrillVarSpec {
            val pick = obj.optJSONArray("pick")
            return DrillVarSpec(
                min = obj.optDouble("min", 0.0),
                max = obj.optDouble("max", 0.0),
                step = obj.optDouble("step", 1.0),
                pick = if (pick != null) List(pick.length()) { pick.getDouble(it) } else emptyList(),
                exact = obj.optBoolean("exact", false),
            )
        }

        private fun parsePart(obj: JSONObject): DrillPartSpec = DrillPartSpec(
            ask = obj.optString("ask"),
            hint = obj.optString("hint"),
            work = obj.optString("work"),
            answers = obj.optJSONArray("answers").objects().map { a ->
                DrillAnswerSpec(
                    label = a.optString("label"),
                    valueExpr = a.optString("value"),
                    unit = a.optString("unit"),
                    tol = a.optDouble("tol", 0.01),
                    isInt = a.optBoolean("int", false),
                    dp = if (a.isNull("dp")) null else a.optInt("dp"),
                    allowNegative = a.optBoolean("neg", false),
                )
            },
        )

        private fun JSONArray?.objects(): List<JSONObject> =
            if (this == null) emptyList() else List(length()) { getJSONObject(it) }

        private fun JSONArray?.strings(): List<String> =
            if (this == null) emptyList() else List(length()) { optString(it) }
    }
}
