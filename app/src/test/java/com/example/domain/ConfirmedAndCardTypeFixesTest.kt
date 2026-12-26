package com.example.domain

import com.example.data.repository.AssetDrillLoader
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test
import java.io.File
import java.nio.file.Files
import kotlin.random.Random

class ConfirmedAndCardTypeFixesTest {

    private fun sampleCard(
        type: String = "MCQ",
        choices: Map<String, String> = mapOf("A" to "10", "B" to "20", "C" to "30", "D" to "40"),
        status: String = "confirmed",
        flag: String = "",
    ): QuestionCard = QuestionCard(
        id = "P-001",
        group = "PIPE",
        sheet = "Thermodynamics",
        no = "1",
        subjectArea = "Thermodynamics",
        q = "Find the change in entropy.",
        choices = choices,
        answer = "A",
        answers = listOf("A"),
        answerText = "10 kJ/K",
        type = type,
        flag = flag,
        myNotes = "",
        correction = "",
        source = "",
        topic = "Entropy",
        subtopic = "",
        subsubtopic = "",
        status = status,
        basis = "",
        edited = false,
    )

    @Test
    fun `isConfirmed requires confirmed status with no warning headline`() {
        assertTrue(sampleCard(status = "confirmed", flag = "").isConfirmed)
        assertTrue(sampleCard(status = "CONFIRMED", flag = "").isConfirmed)
        assertFalse(sampleCard(status = "unchecked", flag = "").isConfirmed)
        assertFalse(sampleCard(status = "confirmed", flag = "WRONG KEY - see MY NOTES").isConfirmed)
    }

    @Test
    fun `switching an MCQ card with choices to Problem or Direct clears isMcq`() {
        val mcq = sampleCard(type = "Theory")
        assertTrue(mcq.isMcq)
        assertFalse(mcq.isProblemType)
        assertFalse(mcq.isDirectType)

        val problemWithLeftoverChoices = mcq.copy(type = "Problem solving")
        assertTrue(problemWithLeftoverChoices.isProblemType)
        assertFalse(problemWithLeftoverChoices.isMcq)

        val directWithLeftoverChoices = mcq.copy(type = "Direct answer")
        assertTrue(directWithLeftoverChoices.isDirectType)
        assertFalse(directWithLeftoverChoices.isMcq)

        val identificationWithChoices = mcq.copy(type = "Identification")
        assertTrue(identificationWithChoices.isDirectType)
        assertFalse(identificationWithChoices.isMcq)

        val backToTheory = directWithLeftoverChoices.copy(type = "Theory")
        assertTrue(backToTheory.isMcq)
    }

    @Test
    fun `Formula Drill Set markdown is skipped while Reviewers and drill json are synced`() {
        val entries = listOf(
            "QBank App/study/Power Plant Engineering/Geothermal and Combined Cycle - Formula Drill Set.md",
            "QBank App/study/Power Plant Engineering/Geothermal and Combined Cycle - Reviewer.md",
            "QBank App/study/Power Plant Engineering/Geothermal and Combined Cycle - Drill.md",
            "QBank App/study/Power Plant Engineering/Geothermal.drill.json",
        ).mapIndexed { idx, p -> ContentUpdateEngine.RemoteTreeEntry(path = p, sha = "sha_$idx", type = "blob") }

        val mapped = QBankRepoSyncEngine.mapNativeQBankEntries(entries).associateBy { it.remotePath }

        assertFalse(
            "Formula Drill Set.md should be skipped",
            mapped.containsKey("QBank App/study/Power Plant Engineering/Geothermal and Combined Cycle - Formula Drill Set.md"),
        )
        assertFalse(
            "Drill.md companion should be skipped",
            mapped.containsKey("QBank App/study/Power Plant Engineering/Geothermal and Combined Cycle - Drill.md"),
        )
        assertTrue(
            "Reviewer.md should still be synced",
            mapped.containsKey("QBank App/study/Power Plant Engineering/Geothermal and Combined Cycle - Reviewer.md"),
        )
        assertTrue(
            "drill.json should still be synced",
            mapped.containsKey("QBank App/study/Power Plant Engineering/Geothermal.drill.json"),
        )
    }

    @Test
    fun `drill neg flag survives sync normalization, AssetDrillLoader, and DrillMathEngine instantiation`() {
        val tempRoot = Files.createTempDirectory("qbank_drill_neg_test").toFile()
        try {
            val rawDir = File(tempRoot, "drills/_raw/drillbank").apply { mkdirs() }
            File(rawDir, "algebra-neg.json").writeText(
                """
                {
                  "id": "algebra-neg-test",
                  "title": "Signed Roots",
                  "subject": "Algebra",
                  "items": [
                    {
                      "id": "q1",
                      "title": "Negative Slope",
                      "vars": { "a": { "pick": [2, 3, 5] } },
                      "parts": [
                        {
                          "ask": "Compute -a",
                          "answers": [
                            { "label": "m", "value": "-a", "unit": "", "neg": true }
                          ]
                        }
                      ]
                    }
                  ]
                }
                """.trimIndent(),
            )
            QBankRepoSyncEngine.rebuildDrillPacks(tempRoot, courseGroupMap = mapOf("Algebra" to "MESL"))
            val normalizedJson = File(tempRoot, "drills/drill_packs.json").readText()
            assertTrue("Normalized drill JSON must preserve neg flag", normalizedJson.contains("\"neg\":true"))

            val packs = AssetDrillLoader.parsePacks(normalizedJson)
            assertEquals(1, packs.size)
            val spec = packs.first().items.first().parts.first().answers.first()
            assertTrue("AssetDrillLoader must parse allowNegative", spec.allowNegative)

            val instantiated = DrillMathEngine.instantiate(packs.first().items.first(), rnd = Random(42))
            val instAns = instantiated.parts.first().answers.first()
            assertTrue("InstantiatedAnswer must preserve allowNegative", instAns.allowNegative)
            assertTrue("Evaluated answer should be negative", instAns.expectedValue < 0.0)
        } finally {
            tempRoot.deleteRecursively()
        }
    }

    @Test
    fun `drill calcFormula supports equality and logical operators`() {
        val env = mapOf("a" to 2.0, "b" to 3.0, "c" to 2.0, "rho" to 1.8, "Ef" to 250.0)
        assertEquals(1.0, DrillMathEngine.calcFormula("a != b", env), 1e-9)
        assertEquals(0.0, DrillMathEngine.calcFormula("a != c", env), 1e-9)
        assertEquals(1.0, DrillMathEngine.calcFormula("a == c", env), 1e-9)
        assertEquals(0.0, DrillMathEngine.calcFormula("a == b", env), 1e-9)
        assertEquals(1.0, DrillMathEngine.calcFormula("a < b && c == 2", env), 1e-9)
        assertEquals(0.0, DrillMathEngine.calcFormula("a > b && c == 2", env), 1e-9)
        assertEquals(
            1.0,
            DrillMathEngine.calcFormula("(rho < 2.0 && Ef >= 200) || (rho > 2.0 && Ef < 100)", env),
            1e-9,
        )
        assertEquals(
            0.0,
            DrillMathEngine.calcFormula("(rho < 2.0 && Ef >= 300) || (rho > 2.0 && Ef < 100)", env),
            1e-9,
        )
    }
}
