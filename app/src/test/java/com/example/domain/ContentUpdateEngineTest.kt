package com.example.domain

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.rules.TemporaryFolder
import java.io.File

class ContentUpdateEngineTest {

    @get:Rule
    val tempFolder = TemporaryFolder()

    @Test
    fun filterAllowedAssets_keepsOnlyAllowedContentBlobsAndSkipsImages() {
        val entries = listOf(
            ContentUpdateEngine.RemoteTreeEntry("app/src/main/assets/bank/Calculus 1.json", "blob", "sha1"),
            ContentUpdateEngine.RemoteTreeEntry("app/src/main/assets/notes/notes_index.json", "blob", "sha2"),
            ContentUpdateEngine.RemoteTreeEntry("app/src/main/assets/drills/drill_packs.json", "blob", "sha3"),
            ContentUpdateEngine.RemoteTreeEntry("app/src/main/assets/topic_outline.md", "blob", "sha4"),
            // Directories ("tree"), images, files outside assets, and traversal paths must be ignored
            ContentUpdateEngine.RemoteTreeEntry("app/src/main/assets/bank", "tree", "sha5"),
            ContentUpdateEngine.RemoteTreeEntry("app/src/main/assets/notes/Images/fig1.png", "blob", "sha6"),
            ContentUpdateEngine.RemoteTreeEntry("app/src/main/assets/notes/Images/fig2.JPEG", "blob", "sha7"),
            ContentUpdateEngine.RemoteTreeEntry("app/src/main/assets/other/readme.txt", "blob", "sha8"),
            ContentUpdateEngine.RemoteTreeEntry("app/src/main/java/com/example/MainActivity.kt", "blob", "sha9"),
            ContentUpdateEngine.RemoteTreeEntry("app/src/main/assets/bank/../secret.json", "blob", "sha10"),
        )

        val allowed = ContentUpdateEngine.filterAllowedAssets(entries)

        assertEquals(
            mapOf(
                "bank/Calculus 1.json" to "sha1",
                "notes/notes_index.json" to "sha2",
                "drills/drill_packs.json" to "sha3",
                "topic_outline.md" to "sha4",
            ),
            allowed,
        )
    }

    @Test
    fun filesToDownload_andRemovedFiles_detectChangedAddedAndRemovedShas() {
        val local = mapOf(
            "bank/Calculus 1.json" to "aaa",
            "bank/Thermodynamics 1.json" to "bbb",
            "notes/old_note.md" to "ccc",
            "topic_outline.md" to "ddd",
        )
        val remote = mapOf(
            "bank/Calculus 1.json" to "aaa", // unchanged
            "bank/Thermodynamics 1.json" to "bbb_v2", // modified
            "bank/Heat Transfer.json" to "eee", // added
            "topic_outline.md" to "ddd", // unchanged
        )

        assertEquals(
            listOf("bank/Heat Transfer.json", "bank/Thermodynamics 1.json"),
            ContentUpdateEngine.filesToDownload(remote, local),
        )
        assertEquals(
            listOf("notes/old_note.md"),
            ContentUpdateEngine.removedFiles(remote, local),
        )
    }

    @Test
    fun resolveDownloadedFile_prefersDownloadedFileAndFallsBackToNullWhenAbsent() {
        val contentDir = tempFolder.newFolder("content")
        val bankFile = File(contentDir, "bank/Calculus 1.json").apply {
            parentFile?.mkdirs()
            writeText("{\"cards\":[]}")
        }

        // Present in filesDir/content -> returns downloaded file
        val resolved = ContentUpdateEngine.resolveDownloadedFile(contentDir, "bank/Calculus 1.json")
        assertNotNull(resolved)
        assertEquals(bankFile.canonicalPath, resolved?.canonicalPath)

        // Missing in filesDir/content -> returns null so ContentSource falls back to bundled asset
        assertNull(ContentUpdateEngine.resolveDownloadedFile(contentDir, "bank/Thermodynamics 1.json"))

        // Path traversal or absolute paths must be rejected
        assertNull(ContentUpdateEngine.resolveDownloadedFile(contentDir, "../secret.txt"))
        assertNull(ContentUpdateEngine.resolveDownloadedFile(contentDir, "/etc/hosts"))
    }

    @Test
    fun encodePathSegments_encodesSpacesAndPreservesSlashes() {
        val encoded = ContentUpdateEngine.encodePathSegments(
            "app/src/main/assets/notes/Power and Industrial Plant Engineering (PIPE)/Thermodynamics 1/P1A.1 Intro.md",
        )
        assertTrue(encoded.contains("Power%20and%20Industrial%20Plant%20Engineering%20(PIPE)"))
        assertTrue(encoded.contains("Thermodynamics%201/P1A.1%20Intro.md"))
        assertFalse(encoded.contains("+"))
    }

    @Test
    fun shouldAutoCheck_respects24HourWindow() {
        val dayMs = ContentUpdateEngine.AUTO_CHECK_INTERVAL_MS
        assertTrue(ContentUpdateEngine.shouldAutoCheck(lastCheckAt = 0L, nowMs = 1_000L))
        assertFalse(ContentUpdateEngine.shouldAutoCheck(lastCheckAt = 10_000L, nowMs = 10_000L + dayMs - 1L))
        assertTrue(ContentUpdateEngine.shouldAutoCheck(lastCheckAt = 10_000L, nowMs = 10_000L + dayMs))
    }

    @Test
    fun hasConfiguredSource_requiresNonBlankOwnerAndRepo() {
        assertFalse(ContentUpdateEngine.hasConfiguredSource("", ""))
        assertFalse(ContentUpdateEngine.hasConfiguredSource("owner", "   "))
        assertFalse(ContentUpdateEngine.hasConfiguredSource("  ", "repo"))
        assertTrue(ContentUpdateEngine.hasConfiguredSource("my-user", "my-qbank"))
    }
}
