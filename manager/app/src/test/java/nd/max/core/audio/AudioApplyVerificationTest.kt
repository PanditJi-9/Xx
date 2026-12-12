/*
 * Copyright (C) 2026 Nader Magdy. All rights reserved.
 * Proprietary and confidential — not licensed for use, copying, or distribution
 * without prior written permission from the copyright holder.
 */
package nd.max.core.audio

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * حكم تطبيق المحرّك — أربع حالات لا «applied» واحدة.
 *
 * العطب الذي يمنعه مُقاس: التطبيق كان يسجّل `applied` بعد الكتابة بلا قراءة، فمؤثّر ترفضه المنصّة
 * يُسجَّل ناجحًا. هذا الاختبار يثبّت الحالات الأربع على مدخلات صافية: مطابقة، مخالفة، تعذّر قراءة،
 * وفشل استثناء — وكذلك «لا شيء مطلوب» ليست فشلًا.
 */
class AudioApplyVerificationTest {

    private fun attempt(
        kind: AudioEffectKind,
        intended: List<Int>,
        actual: List<Int>?,
        failure: String? = null,
        requested: Boolean = true,
    ) = AudioApplyAttempt(kind, requested = requested, intended = intended, actual = actual, failure = failure)

    @Test
    fun `nothing requested is not a failure`() {
        val verdict = AudioApplyVerification.of(
            sessionId = 0,
            attempts = listOf(
                attempt(AudioEffectKind.EQUALIZER, emptyList(), null, requested = false),
                attempt(AudioEffectKind.BASS_BOOST, emptyList(), null, requested = false),
            ),
        )
        assertEquals(AudioApplyVerification.OUTCOME_APPLIED, verdict.outcome)
        assertNull(verdict.reason)
        assertEquals("session=0 idle", verdict.summary)
    }

    @Test
    fun `every value read back equal is applied`() {
        val verdict = AudioApplyVerification.of(
            sessionId = 3,
            attempts = listOf(
                attempt(AudioEffectKind.EQUALIZER, listOf(0, 300, -300), listOf(0, 300, -300)),
                attempt(AudioEffectKind.BASS_BOOST, listOf(800), listOf(800)),
            ),
        )
        assertEquals("applied", verdict.outcome)
        assertNull(verdict.reason)
        assertTrue(verdict.summary.contains("equalizer=ok"))
        assertTrue(verdict.summary.contains("bass_boost=ok"))
    }

    @Test
    fun `a different value read back is a mismatch with its index, never applied`() {
        val verdict = AudioApplyVerification.of(
            sessionId = 0,
            attempts = listOf(
                attempt(AudioEffectKind.EQUALIZER, listOf(0, 300, -300), listOf(0, 180, -300)),
                attempt(AudioEffectKind.BASS_BOOST, listOf(800), listOf(800)),
            ),
        )
        assertEquals("partial", verdict.outcome)
        assertEquals("equalizer mismatch: index 1 expected 300 got 180", verdict.reason)
    }

    @Test
    fun `a failed creation is failed, not unverified`() {
        val verdict = AudioApplyVerification.of(
            sessionId = 0,
            attempts = listOf(
                attempt(AudioEffectKind.BASS_BOOST, emptyList(), null, failure = "IllegalArgumentException"),
            ),
        )
        assertEquals("failed", verdict.outcome)
        assertEquals("bass_boost failed: IllegalArgumentException", verdict.reason)
    }

    @Test
    fun `a missing read-back is unverified, not applied`() {
        val verdict = AudioApplyVerification.of(
            sessionId = 0,
            attempts = listOf(
                attempt(AudioEffectKind.VIRTUALIZER, listOf(500), actual = null),
                attempt(AudioEffectKind.LOUDNESS, listOf(1000), actual = null),
            ),
        )
        assertEquals("unverified", verdict.outcome)
        assertEquals("virtualizer readback unreadable", verdict.reason)
    }

    @Test
    fun `mixing an equal read-back with an unreadable one is partial`() {
        val verdict = AudioApplyVerification.of(
            sessionId = 0,
            attempts = listOf(
                attempt(AudioEffectKind.BASS_BOOST, listOf(120), listOf(120)),
                attempt(AudioEffectKind.LOUDNESS, listOf(900), actual = null),
            ),
        )
        assertEquals("partial", verdict.outcome)
        assertEquals("loudness_enhancer readback unreadable", verdict.reason)
    }

    @Test
    fun `fewer values than intended is a mismatch, not a pass`() {
        val verdict = AudioApplyVerification.of(
            sessionId = 0,
            attempts = listOf(
                attempt(AudioEffectKind.EQUALIZER, listOf(0, 100, 200), listOf(0, 100)),
            ),
        )
        assertEquals("failed", verdict.outcome)
        assertEquals("equalizer mismatch: expected 3 values got 2", verdict.reason)
    }

    @Test
    fun `failure outranks a stale read-back in the same attempt`() {
        // قيمة قديمة تُقرأ بعد استثناء كتابة: القراءة لا تُبيّض الفشل.
        val verdict = AudioApplyVerification.of(
            sessionId = 0,
            attempts = listOf(
                attempt(AudioEffectKind.BASS_BOOST, listOf(500), listOf(500), failure = "IllegalStateException"),
            ),
        )
        assertEquals("failed", verdict.outcome)
        assertEquals("bass_boost failed: IllegalStateException", verdict.reason)
        assertTrue(verdict.summary.contains("bass_boost=failed"))
    }
}
