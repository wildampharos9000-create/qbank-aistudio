package com.example.domain

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class FigureHelperTest {

    @Test
    fun parseFigureLine_handlesObsidianEmbedWithWidthOrCaption() {
        val withWidth = FigureHelper.parseFigureLine("![[1.1-01-energy-conversion-heat-direction.png|480]]")
        assertEquals(1, withWidth.size)
        assertEquals("1.1-01-energy-conversion-heat-direction.png", withWidth[0].file)
        assertEquals("energy conversion heat direction", withWidth[0].caption)

        val withCaption = FigureHelper.parseFigureLine("![[brayton_cycle.png|Ideal Brayton T-s diagram]]")
        assertEquals(1, withCaption.size)
        assertEquals("brayton_cycle.png", withCaption[0].file)
        assertEquals("Ideal Brayton T-s diagram", withCaption[0].caption)
    }

    @Test
    fun parseFigureLine_handlesSideBySideAndStandardMarkdownImages() {
        val sideBySide = FigureHelper.parseFigureLine("![[Pasted image 1.jpeg|320]] ![[Pasted image 2.jpeg|320]]")
        assertEquals(2, sideBySide.size)
        assertEquals("Pasted image 1.jpeg", sideBySide[0].file)
        assertEquals("Pasted image 2.jpeg", sideBySide[1].file)

        val md = FigureHelper.parseFigureLine("![Rankine Cycle](rankine-ts.png)")
        assertEquals(1, md.size)
        assertEquals("rankine-ts.png", md[0].file)
        assertEquals("Rankine Cycle", md[0].caption)

        // Mixed prose line is not a pure figure block
        assertTrue(FigureHelper.parseFigureLine("See ![[fig.png]] for details.").isEmpty())
    }

    @Test
    fun candidateRepoPaths_triesImagesSubfolderThenFolderRoot() {
        val paths = FigureHelper.candidateRepoPaths(
            folder = "Power and Industrial Plant Engineering (PIPE)/Thermodynamics 1",
            file = "1.1-01-energy.png",
        )
        assertEquals(
            listOf(
                "notes/Power and Industrial Plant Engineering (PIPE)/Thermodynamics 1/Images/1.1-01-energy.png",
                "notes/Power and Industrial Plant Engineering (PIPE)/Thermodynamics 1/1.1-01-energy.png",
            ),
            paths,
        )
    }

    @Test
    fun cacheKeySha1_isDeterministic40HexChars() {
        val k1 = FigureHelper.cacheKeySha1("notes/PIPE/Thermo/Images/fig1.png")
        val k2 = FigureHelper.cacheKeySha1("notes/PIPE/Thermo/Images/fig1.png")
        val k3 = FigureHelper.cacheKeySha1("notes/PIPE/Thermo/Images/fig2.png")
        assertEquals(40, k1.length)
        assertEquals(k1, k2)
        assertNotEquals(k1, k3)
        assertTrue(k1.all { it in '0'..'9' || it in 'a'..'f' })
    }

    @Test
    fun calculateInSampleSize_downsamplesLargeImagesByPowersOfTwo() {
        assertEquals(1, FigureHelper.calculateInSampleSize(srcWidth = 800, srcHeight = 600, reqWidthPx = 1080))
        assertEquals(2, FigureHelper.calculateInSampleSize(srcWidth = 2400, srcHeight = 1600, reqWidthPx = 1080))
        assertEquals(4, FigureHelper.calculateInSampleSize(srcWidth = 4400, srcHeight = 3000, reqWidthPx = 1080))
        assertEquals(1, FigureHelper.calculateInSampleSize(srcWidth = 0, srcHeight = 0, reqWidthPx = 1080))
    }
}
