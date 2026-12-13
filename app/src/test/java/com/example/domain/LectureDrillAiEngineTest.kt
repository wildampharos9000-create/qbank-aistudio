package com.example.domain

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class LectureDrillAiEngineTest {

    @Test
    fun sourceSignatureIsDeterministicRegardlessOfOrder() {
        val a = LectureDrillAiEngine.sourceSignature(true, listOf("s2", "s1", "s2"))
        val b = LectureDrillAiEngine.sourceSignature(true, listOf("s1", "s2"))
        assertEquals(a, b)
        assertEquals("base=1|uploads=s1,s2", a)
    }

    @Test
    fun historyPreferenceActionFollowsThreeBranchMatrix() {
        val sig = LectureDrillAiEngine.sourceSignature(true, listOf("u1"))
        val cached = LectureDrillVersion(
            versionId = "ver_1",
            baseDrillId = "pack_thermo",
            sourceSignature = sig,
            useBasePack = true,
            enabledSourceIds = listOf("u1"),
            drillJson = "{}",
            promptUsed = "",
            title = "Thermo Modified",
            createdAt = 1000L,
            isActive = true,
        )

        // 1. Both off -> NoSourcesEnabled
        assertEquals(
            LectureDrillAiEngine.HistoryPreferenceAction.NoSourcesEnabled,
            LectureDrillAiEngine.resolveHistoryPreferenceAction(false, emptyList(), listOf(cached)),
        )

        // 2. Base ON + Uploads OFF -> RevertToBase
        assertEquals(
            LectureDrillAiEngine.HistoryPreferenceAction.RevertToBase,
            LectureDrillAiEngine.resolveHistoryPreferenceAction(true, emptyList(), listOf(cached)),
        )

        // 3. Base ON + Uploads ON (matching cached signature) -> RestoreCachedVersion
        val restored = LectureDrillAiEngine.resolveHistoryPreferenceAction(true, listOf("u1"), listOf(cached))
        assertTrue(restored is LectureDrillAiEngine.HistoryPreferenceAction.RestoreCachedVersion)
        assertEquals("ver_1", (restored as LectureDrillAiEngine.HistoryPreferenceAction.RestoreCachedVersion).version.versionId)

        // 4. Base ON + Uploads ON (new combination) -> GenerateModified
        val genMod = LectureDrillAiEngine.resolveHistoryPreferenceAction(true, listOf("u1", "u2"), listOf(cached))
        assertTrue(genMod is LectureDrillAiEngine.HistoryPreferenceAction.GenerateModified)

        // 5. Base OFF + Uploads ON -> GenerateCustomStandalone
        val genCustom = LectureDrillAiEngine.resolveHistoryPreferenceAction(false, listOf("u1"), listOf(cached))
        assertTrue(genCustom is LectureDrillAiEngine.HistoryPreferenceAction.GenerateCustomStandalone)
    }

    @Test
    fun parseAndValidateDrillPackHandlesNumericAndRecallItems() {
        val json = """
        {
          "title": "Carnot Efficiency Drill",
          "subject": "Thermodynamics 1",
          "lesson": "Second Law",
          "formulas": [
            {"name": "Carnot efficiency", "tex": "\\eta = 1 - \\frac{T_L}{T_H}"}
          ],
          "items": [
            {
              "id": "recall_1",
              "type": "recall",
              "section": "Formulas from memory",
              "title": "Carnot Efficiency",
              "stem": "State the Carnot thermal efficiency in Kelvin.",
              "reveal": "${'$'}\\eta = 1 - T_L / T_H${'$'}"
            },
            {
              "id": "num_1",
              "type": "numeric",
              "section": "Problems with fresh numbers",
              "title": "Carnot Engine",
              "stem": "Find the Carnot efficiency between {TL} K and {TH} K in percent.",
              "given": "T_L = {TL} K; T_H = {TH} K",
              "vars": [
                {"name": "TL", "min": 300, "max": 400, "step": 20},
                {"name": "TH", "min": 600, "max": 900, "step": 50}
              ],
              "calc": [
                {"name": "eta", "formula": "(1 - TL / TH) * 100"}
              ],
              "ensure": ["TH > TL"],
              "parts": [
                {
                  "ask": "Compute Carnot efficiency",
                  "hint": "Use Kelvin temperatures directly.",
                  "work": "eta = (1 - {TL}/{TH}) * 100 = {eta}%",
                  "answers": [
                    {"label": "\\eta", "calc": "eta", "unit": "%", "dp": 2}
                  ]
                }
              ]
            }
          ]
        }
        """.trimIndent()

        val parsed = LectureDrillAiEngine.parseDrillPackJson(
            rawJson = json,
            fallbackId = "custom_1",
            fallbackSubject = "Thermodynamics 1",
            fallbackBoardGroup = "PIPE",
            isCustom = true,
            isModified = false,
        )
        val validated = LectureDrillAiEngine.validateDrillPack(parsed)
        assertEquals("Carnot Efficiency Drill", validated.title)
        assertEquals(2, validated.items.size)
        assertEquals(1, validated.recallCount)
        assertEquals(1, validated.numericCount)
        assertTrue(validated.isCustomLecture)
    }
}
