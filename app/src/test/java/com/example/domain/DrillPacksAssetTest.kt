package com.example.domain

import com.example.data.repository.AssetDrillLoader
import org.junit.Assert.assertTrue
import org.junit.Test
import java.io.File
import kotlin.random.Random

/** Every bundled drill item must load, draw numbers and produce finite answers. */
class DrillPacksAssetTest {

    private val packs: List<DrillPack> by lazy {
        val file = listOf("src/main/assets/drills/drill_packs.json", "app/src/main/assets/drills/drill_packs.json")
            .map(::File).first { it.exists() }
        AssetDrillLoader.parsePacks(file.readText())
    }

    @Test
    fun allPacksLoad() {
        assertTrue("expected lesson and topic packs, got ${packs.size}", packs.size >= 50)
        assertTrue(packs.any { it.kind == DrillPackKind.LESSON })
        assertTrue(packs.any { it.kind == DrillPackKind.TOPIC && it.tiers.isNotEmpty() })
    }

    @Test
    fun everyNumericItemInstantiates() {
        val rnd = Random(7)
        val problems = mutableListOf<String>()
        for (pack in packs) {
            for (spec in pack.items) {
                if (spec.kind == DrillItemKind.RECALL) {
                    if (spec.stem.isBlank() || spec.reveal.isBlank()) problems += "${pack.id}/${spec.id}: empty recall"
                    continue
                }
                repeat(5) {
                    val item = DrillMathEngine.instantiate(spec, rnd)
                    if (item.parts.isEmpty()) problems += "${pack.id}/${spec.id}: no parts"
                    for (part in item.parts) {
                        if (part.answers.isEmpty()) problems += "${pack.id}/${spec.id}: part without answers"
                        for (a in part.answers) {
                            if (!a.expectedValue.isFinite()) problems += "${pack.id}/${spec.id}: ${a.label} not finite"
                        }
                    }
                    val texts = listOf(item.stem, item.given) + item.parts.flatMap { listOf(it.ask, it.work) }
                    if (texts.any { it.contains("{{") }) problems += "${pack.id}/${spec.id}: unfilled placeholder"
                }
            }
        }
        assertTrue(problems.distinct().take(20).joinToString("\n"), problems.isEmpty())
    }

    @Test
    fun answersMatchTheirOwnValue() {
        val rnd = Random(11)
        for (pack in packs) for (spec in pack.items) {
            if (spec.kind == DrillItemKind.RECALL) continue
            val item = DrillMathEngine.instantiate(spec, rnd)
            for (part in item.parts) for (a in part.answers) {
                val typed = DrillMathEngine.formatNumber(a.expectedValue, a.dp).replace(",", "")
                val graded = DrillMathEngine.gradeAnswer(DrillMathEngine.evaluateKeypad(typed), a)
                assertTrue("${pack.id}/${spec.id} ${a.label}: typing $typed graded $graded", graded == DrillGradeResult.OK)
            }
        }
    }
}
