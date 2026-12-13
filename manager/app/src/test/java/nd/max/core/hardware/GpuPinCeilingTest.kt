/*
 * Copyright (C) 2026 Nader Magdy. All rights reserved.
 * Proprietary and confidential — not licensed for use, copying, or distribution
 * without prior written permission from the copyright holder.
 */
package nd.max.core.hardware

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * يثبّت قاعدة [GpuPinCeiling] التي وُلدت من عطبٍ مقيس على جهاز المالك: السلّم يعلن 780 MHz
 * والسقف الحيّ 754 MHz، فكان الطلب يُكتب كما هو ثم يُقصّ فيُقرأ مدىً مختلف فيُعاد خط الأساس
 * وتظهر رسالة عامة. الحالات هنا هي طرفا القاعدة وحالاتها الحدّية، بلا جهاز.
 */
class GpuPinCeilingTest {

    private val ladder = listOf(
        1_300_000_000L,
        780_000_000L,
        754_000_000L,
        260_000_000L,
    )

    @Test
    fun `a pin the live ceiling allows is written exactly`() {
        assertEquals(
            GpuPinCeiling.Pin.Exact(754_000_000L),
            GpuPinCeiling.resolve(754_000_000L, 754_000_000L, ladder, 260_000_000L),
        )
    }

    @Test
    fun `the owner's 780 pin snaps to the highest step below the 754 ceiling`() {
        assertEquals(
            GpuPinCeiling.Pin.Clamped(hz = 754_000_000L, ceilingHz = 754_000_000L),
            GpuPinCeiling.resolve(780_000_000L, 754_000_000L, ladder, 260_000_000L),
        )
    }

    @Test
    fun `a ladder top pin snaps to the live ceiling instead of being refused`() {
        assertEquals(
            GpuPinCeiling.Pin.Clamped(hz = 754_000_000L, ceilingHz = 754_000_000L),
            GpuPinCeiling.resolve(1_300_000_000L, 754_000_000L, ladder, 260_000_000L),
        )
    }

    @Test
    fun `the highest declared step wins even when the ladder is unsorted and dirty`() {
        val dirty = listOf(260_000_000L, 0L, -5L, 780_000_000L, 754_000_000L, 728_000_000L)
        assertEquals(
            GpuPinCeiling.Pin.Clamped(hz = 754_000_000L, ceilingHz = 754_000_000L),
            GpuPinCeiling.resolve(900_000_000L, 754_000_000L, dirty, 260_000_000L),
        )
    }

    @Test
    fun `no ceiling reading leaves the pin untouched`() {
        assertEquals(
            GpuPinCeiling.Pin.Exact(780_000_000L),
            GpuPinCeiling.resolve(780_000_000L, null, ladder, 260_000_000L),
        )
    }

    @Test
    fun `an empty node ladder falls back to the ceiling itself`() {
        assertEquals(
            GpuPinCeiling.Pin.Clamped(hz = 754_000_000L, ceilingHz = 754_000_000L),
            GpuPinCeiling.resolve(780_000_000L, 754_000_000L, emptyList(), 260_000_000L),
        )
    }

    @Test
    fun `a request below the floor is not silently raised`() {
        assertEquals(
            GpuPinCeiling.Pin.Exact(100_000_000L),
            GpuPinCeiling.resolve(100_000_000L, 754_000_000L, ladder, 260_000_000L),
        )
    }

    @Test
    fun `a clamped value never falls under the floor`() {
        val atFloor = GpuPinCeiling.resolve(780_000_000L, 754_000_000L, listOf(1_300_000_000L), 260_000_000L)
        assertTrue(atFloor is GpuPinCeiling.Pin.Clamped)
        assertEquals(754_000_000L, (atFloor as GpuPinCeiling.Pin.Clamped).hz)
    }
}
