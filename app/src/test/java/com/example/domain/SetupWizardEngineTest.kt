package com.example.domain

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class SetupWizardEngineTest {

    @Test
    fun freshStartResetTriggeredWhenAppliedEpochBehindCurrent() {
        assertTrue(SetupWizardEngine.needsFreshStartReset(appliedEpoch = 0, currentEpoch = 1))
        assertFalse(SetupWizardEngine.needsFreshStartReset(appliedEpoch = 1, currentEpoch = 1))
        assertFalse(SetupWizardEngine.needsFreshStartReset(appliedEpoch = 2, currentEpoch = 1))
    }

    @Test
    fun shouldShowSetupWhenIncompleteOrEpochNeedsReset() {
        assertTrue(SetupWizardEngine.shouldShowSetup(setupCompleted = false, appliedEpoch = 1, currentEpoch = 1))
        assertTrue(SetupWizardEngine.shouldShowSetup(setupCompleted = true, appliedEpoch = 0, currentEpoch = 1))
        assertFalse(SetupWizardEngine.shouldShowSetup(setupCompleted = true, appliedEpoch = 1, currentEpoch = 1))
    }

    @Test
    fun contentModeAssetLoadingRules() {
        assertFalse(SetupWizardEngine.shouldLoadBuiltInAssets(ContentMode.EMPTY))
        assertFalse(SetupWizardEngine.shouldLoadBuiltInAssets(ContentMode.IMPORTED))
        assertTrue(SetupWizardEngine.shouldLoadBuiltInAssets(ContentMode.BUILT_IN))

        assertFalse(SetupWizardEngine.shouldLoadDownloadedAssets(ContentMode.EMPTY, hasDownloadedFiles = true))
        assertTrue(SetupWizardEngine.shouldLoadDownloadedAssets(ContentMode.IMPORTED, hasDownloadedFiles = true))
        assertFalse(SetupWizardEngine.shouldLoadDownloadedAssets(ContentMode.IMPORTED, hasDownloadedFiles = false))
        assertTrue(SetupWizardEngine.shouldLoadDownloadedAssets(ContentMode.BUILT_IN, hasDownloadedFiles = true))
    }

    @Test
    fun setupStepTransitionsForwardAndBackward() {
        val steps = SetupWizardEngine.SetupStep.entries
        assertNull(SetupWizardEngine.previousStep(steps.first()))
        assertNull(SetupWizardEngine.nextStep(steps.last()))

        var cur: SetupWizardEngine.SetupStep? = SetupWizardEngine.SetupStep.WELCOME
        val visited = mutableListOf<SetupWizardEngine.SetupStep>()
        while (cur != null) {
            visited.add(cur)
            cur = SetupWizardEngine.nextStep(cur)
        }
        assertEquals(steps, visited)

        assertEquals(
            SetupWizardEngine.SetupStep.WELCOME,
            SetupWizardEngine.previousStep(SetupWizardEngine.SetupStep.CONTENT),
        )
        assertEquals(1f, SetupWizardEngine.stepProgress(SetupWizardEngine.SetupStep.SUMMARY), 0.001f)
    }

    @Test
    fun tourStepsCoverAllFiveMainTabsInOrder() {
        val routes = SetupWizardEngine.TourStep.entries.map { it.tabRoute }
        assertEquals(listOf("today", "library", "review", "drill", "cards"), routes)
        assertNull(SetupWizardEngine.previousTourStep(SetupWizardEngine.TourStep.TODAY))
        assertNull(SetupWizardEngine.nextTourStep(SetupWizardEngine.TourStep.CARDS))
        assertEquals(
            SetupWizardEngine.TourStep.LIBRARY,
            SetupWizardEngine.nextTourStep(SetupWizardEngine.TourStep.TODAY),
        )
    }

    @Test
    fun freshStartOptionsClearsAnythingFlag() {
        assertTrue(SetupWizardEngine.FreshStartOptions().clearsAnything)
        assertFalse(
            SetupWizardEngine.FreshStartOptions(
                clearProgress = false,
                clearSavedSets = false,
                clearCardEdits = false,
                clearDownloadedContent = false,
                clearPreferences = false,
            ).clearsAnything,
        )
    }

    @Test
    fun contentModeFromKeyDefaultsToEmpty() {
        assertEquals(ContentMode.EMPTY, ContentMode.fromKey(null))
        assertEquals(ContentMode.EMPTY, ContentMode.fromKey("unknown"))
        assertEquals(ContentMode.BUILT_IN, ContentMode.fromKey("built_in"))
        assertEquals(ContentMode.IMPORTED, ContentMode.fromKey("imported"))
    }
}
