/*
 * Copyright (C) 2026 Nader Magdy. All rights reserved.
 * Proprietary and confidential — not licensed for use, copying, or distribution
 * without prior written permission from the copyright holder.
 */
package nd.max.core.hardware

import org.junit.Assert.assertEquals
import org.junit.Test

/**
 * يثبّت أن التحويل إلى السقف الحيّ يقع **قبل** التوجيه لا داخله.
 *
 * والعطب الذي وُلد منه مقيس على جهاز المالك (٢٠٢٦-١٢-١٣): السلّم يعلن 780 MHz و`max_freq`
 * الحيّ 754، فكان طلب التثبيت 780 يُكتب كما هو ثم يُقصّ فيُعاد خط الأساس وتظهر رسالة عامة.
 * والتحويل يجب أن يرى **نفس** السلّم الذي يقبل الكتابة (`nodeFrequencies`).
 */
class GpuPinClampTest {

    private fun device(
        maxFreq: Long?,
        nodeFrequencies: List<Long> = listOf(1_300_000_000L, 780_000_000L, 754_000_000L, 260_000_000L),
    ) = GpuHardwareBackend.Device(
        path = "/sys/class/devfreq/13000000.mali",
        name = "13000000.mali",
        governor = "dummy",
        governors = listOf("dummy"),
        minFreq = 260_000_000L,
        maxFreq = maxFreq,
        currentFreq = 260_000_000L,
        frequencies = nodeFrequencies,
        nodeFrequencies = nodeFrequencies,
    )

    @Test
    fun `a 780 pin on a 754 live ceiling becomes a 754 pin before routing`() {
        val effective = GpuHardwareBackend.clampPinToLiveCeiling(
            device(maxFreq = 754_000_000L),
            GpuHardwareBackend.Request(minFreq = 780_000_000L, maxFreq = 780_000_000L),
        )
        assertEquals(754_000_000L, effective.minFreq)
        assertEquals(754_000_000L, effective.maxFreq)
    }

    @Test
    fun `a pin the live ceiling already allows is untouched`() {
        val original = GpuHardwareBackend.Request(minFreq = 754_000_000L, maxFreq = 754_000_000L)
        val effective = GpuHardwareBackend.clampPinToLiveCeiling(device(maxFreq = 754_000_000L), original)
        assertEquals(original, effective)
    }

    @Test
    fun `a range request is not a pin and is untouched`() {
        val original = GpuHardwareBackend.Request(minFreq = 260_000_000L, maxFreq = 780_000_000L)
        val effective = GpuHardwareBackend.clampPinToLiveCeiling(device(maxFreq = 754_000_000L), original)
        assertEquals(original, effective)
    }

    @Test
    fun `no live ceiling means no clamp`() {
        val original = GpuHardwareBackend.Request(minFreq = 780_000_000L, maxFreq = 780_000_000L)
        val effective = GpuHardwareBackend.clampPinToLiveCeiling(device(maxFreq = null), original)
        assertEquals(original, effective)
    }

    @Test
    fun `the clamp uses the writable node ladder not the capability catalog`() {
        // الكتالوج يحمل 780، لكن عقدة الكتابة تنشر 754 و728 فقط: الكتابة تقبل 754 لا 780.
        val effective = GpuHardwareBackend.clampPinToLiveCeiling(
            device(maxFreq = 754_000_000L, nodeFrequencies = listOf(754_000_000L, 728_000_000L, 260_000_000L)),
            GpuHardwareBackend.Request(minFreq = 780_000_000L, maxFreq = 780_000_000L),
        )
        assertEquals(754_000_000L, effective.minFreq)
        assertEquals(754_000_000L, effective.maxFreq)
    }
}
