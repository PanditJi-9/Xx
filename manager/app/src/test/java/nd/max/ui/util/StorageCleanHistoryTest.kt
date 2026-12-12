/*
 * Copyright (C) 2026 Nader Magdy. All rights reserved.
 * Proprietary and confidential — not licensed for use, copying, or distribution
 * without prior written permission from the copyright holder.
 */
package nd.max.ui.util

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

/** سجلّ التنظيف — ترميز وفكّ على JVM، بلا SharedPreferences وبلا جهاز. */
class StorageCleanHistoryTest {

    private fun run(at: Long, freed: Long = 1_024L) = StorageCleanRun(
        atMs = at,
        freedBytes = freed,
        categories = listOf(StorageCareCategory.AppCaches, StorageCareCategory.Thumbnails),
        verified = true,
    )

    @Test
    fun `a run round-trips with its categories and verdict`() {
        val original = run(at = 1_700_000_000_000L, freed = 5_242_880L)
        val decoded = StorageCleanHistoryCodec.decode(StorageCleanHistoryCodec.encode(listOf(original)))
        assertEquals(listOf(original), decoded)
    }

    @Test
    fun `the newest run leads, and the cap drops the oldest`() {
        var runs = emptyList<StorageCleanRun>()
        for (index in 1..StorageCleanHistoryCodec.MAX_RUNS + 3) {
            runs = StorageCleanHistoryCodec.add(runs, run(at = index.toLong()))
        }
        assertEquals(StorageCleanHistoryCodec.MAX_RUNS, runs.size)
        assertEquals(StorageCleanHistoryCodec.MAX_RUNS + 3L, runs.first().atMs)
        assertEquals(4L, runs.last().atMs)
    }

    @Test
    fun `a malformed line is skipped, not the whole history`() {
        val valid = StorageCleanHistoryCodec.encode(listOf(run(at = 7L)))
        val raw = listOf("not-a-run", valid, "1|2|0|no_such_key").joinToString("\n")
        assertEquals(listOf(run(at = 7L)), StorageCleanHistoryCodec.decode(raw))
    }

    @Test
    fun `an empty or blank payload is an empty history`() {
        assertTrue(StorageCleanHistoryCodec.decode(null).isEmpty())
        assertTrue(StorageCleanHistoryCodec.decode("").isEmpty())
        assertTrue(StorageCleanHistoryCodec.decode("   ").isEmpty())
        assertTrue(StorageCleanHistoryCodec.encode(emptyList()).isEmpty())
    }

    @Test
    fun `negative freed bytes are written as zero, never as a negative release`() {
        val decoded = StorageCleanHistoryCodec.decode(
            StorageCleanHistoryCodec.encode(listOf(run(at = 9L, freed = -5L))),
        )
        assertEquals(0L, decoded.single().freedBytes)
    }

    @Test
    fun `an unknown category is dropped but the run survives with the known one`() {
        val raw = "1000|2048|1|app_caches,removed_in_a_later_version"
        val decoded = StorageCleanHistoryCodec.decode(raw)
        assertEquals(1, decoded.size)
        assertEquals(listOf(StorageCareCategory.AppCaches), decoded.single().categories)
    }
}
