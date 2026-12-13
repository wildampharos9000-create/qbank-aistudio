package com.example.domain

import com.example.data.repository.AssetDrillLoader
import org.junit.Assert.assertTrue
import org.junit.Test
import java.io.File
import kotlin.random.Random

/**
 * Verifies the bundled drill asset ships cleanly empty (fresh app structure)
 * and that any parsed drill items still instantiate and grade accurately.
 */
class DrillPacksAssetTest {

    private val packs: List<DrillPack> by lazy {
        val file = listOf("src/main/assets/drills/drill_packs.json", "app/src/main/assets/drills/drill_packs.json")
            .map(::File).first { it.exists() }
        AssetDrillLoader.parsePacks(file.readText())
    }

    @Test
    fun bundledAssetsShipEmptyForFreshStart() {
        assertTrue("expected empty bundled drill_packs.json, got ${packs.size}", packs.isEmpty())
        assertTrue("expected empty BuiltInDrills, got ${BuiltInDrills.packs.size}", BuiltInDrills.packs.isEmpty())
    }

    @Test
    fun parsedSampleDrillPackInstantiatesAndGradesAccurately() {
        val sampleJson = """
            {
              "packs": [
                {
                  "id": "sample-thermo",
                  "title": "Sample Brayton Drill",
                  "subject": "Thermodynamics",
                  "boardGroup": "PIPE",
                  "lesson": "Lesson 1",
                  "kind": "topic",
                  "formulas": [{"name": "Brayton", "tex": "eta = 1 - 1/rp^0.2857"}],
                  "items": [
                    {
                      "id": "brayton-1",
                      "title": "Ideal Brayton Efficiency",
                      "type": "numeric",
                      "tier": "easy",
                      "stem": "Pressure ratio rp = {{rp:0}}",
                      "given": "rp = {{rp:0}}",
                      "vars": {"rp": {"min": 6.0, "max": 12.0, "step": 2.0}},
                      "calc": [["eta", "(1 - 1 / (rp ^ (0.4 / 1.4))) * 100"]],
                      "parts": [
                        {
                          "ask": "Find efficiency (%)",
                          "hint": "eta = (1 - 1/rp^((k-1)/k))*100",
                          "work": "eta = {{eta:2}} %",
                          "answers": [{"label": "eta", "value": "eta", "unit": "%", "tol": 0.01, "dp": 2}]
                        }
                      ]
                    }
                  ]
                }
              ]
            }
        """.trimIndent()
        val parsed = AssetDrillLoader.parsePacks(sampleJson)
        assertTrue(parsed.size == 1)
        val rnd = Random(11)
        for (pack in parsed) for (spec in pack.items) {
            val item = DrillMathEngine.instantiate(spec, rnd)
            assertTrue(item.parts.isNotEmpty())
            for (part in item.parts) for (a in part.answers) {
                assertTrue(a.expectedValue.isFinite())
                val typed = DrillMathEngine.formatNumber(a.expectedValue, a.dp).replace(",", "")
                val graded = DrillMathEngine.gradeAnswer(DrillMathEngine.evaluateKeypad(typed), a)
                assertTrue("typing $typed graded $graded", graded == DrillGradeResult.OK)
            }
        }
    }
}
