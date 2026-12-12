/*
 * Copyright (C) 2026 Nader Magdy. All rights reserved.
 * Proprietary and confidential — not licensed for use, copying, or distribution
 * without prior written permission from the copyright holder.
 */
package nd.max.core.audio

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * يقيس تحليل منحنى AutoEq وتحويله إلى نطاقات المعادل **بلا أندرويد**.
 *
 * والحالات السلبية شرط قبول لا تحسين: ملفّ ناقص لا يُقرأ، وتردد غير تصاعديّ لا يُستوفى،
 * وجهاز بنطاق غير قابل للكتابة لا تُخطَّط له كتابة.
 */
class AutoEqProfileTest {

    private fun band(index: Int, centerHz: Int, minMb: Int = -1500, maxMb: Int = 1500) =
        AudioEqBand(
            index = index,
            centerHz = centerHz,
            rangeLowHz = centerHz / 2,
            rangeHighHz = centerHz * 2,
            levelMb = 0,
            levelMinMb = minMb,
            levelMaxMb = maxMb,
        )

    @Test
    fun graphicEqLineWithPreampIsRead() {
        val curve = AutoEqProfile.parse(
            """
            Preamp: -6.2 dB
            GraphicEQ: 20 -2.0; 1000 0.0; 20000 -3.5
            """.trimIndent(),
            name = "Test Headphone",
        )
        assertNotNull(curve)
        curve!!
        assertEquals("Test Headphone", curve.name)
        assertEquals(listOf(20.0, 1000.0, 20000.0), curve.frequenciesHz)
        assertEquals(listOf(-2.0, 0.0, -3.5), curve.gainsDb)
        assertEquals(-6.2, curve.preampDb!!, 0.0001)
    }

    @Test
    fun csvRowsAreRead() {
        val curve = AutoEqProfile.parse(
            """
            20,-2.5
            200,1.0
            2000,-1.0
            """.trimIndent(),
            name = "CSV",
        )
        assertNotNull(curve)
        assertEquals(3, curve!!.frequenciesHz.size)
        assertNull(curve.preampDb)
    }

    @Test
    fun proseAndEmptyTextAreRejected() {
        assertNull(AutoEqProfile.parse("", "x"))
        assertNull(AutoEqProfile.parse("   ", "x"))
        assertNull(AutoEqProfile.parse("No measurements were found for this headphone.", "x"))
    }

    @Test
    fun onePointIsNotACurve() {
        assertNull(AutoEqProfile.parse("GraphicEQ: 20 -1.0", "x"))
    }

    @Test
    fun descendingFrequencyIsRejected() {
        assertNull(AutoEqProfile.parse("200 -1.0; 100 0.0", "x"))
    }

    @Test
    fun gainOutsideThePhysicalRangeIsRejected() {
        assertNull(AutoEqProfile.parse("20 99.0; 200 0.0", "x"))
    }

    @Test
    fun interpolationIsLogarithmicAndClamped() {
        val curve = AutoEqProfile.parse("20 0.0; 2000 6.0", "x")!!
        assertEquals(0.0, AutoEqProfile.gainAt(curve, 10.0)!!, 0.0001)
        assertEquals(6.0, AutoEqProfile.gainAt(curve, 9000.0)!!, 0.0001)
        // المنتصف اللوغاريتميّ بين ٢٠ و٢٠٠٠ هو ٢٠٠ بالضبط: نصف الكسب.
        assertEquals(3.0, AutoEqProfile.gainAt(curve, 200.0)!!, 0.0001)
    }

    @Test
    fun targetsAreCutOnlyAndClampedToTheDeclaredBand() {
        val curve = AutoEqProfile.parse("20 6.0; 2000 0.0; 20000 -6.0", "x")!!
        val bands = listOf(band(0, 60, maxMb = 300), band(1, 1000), band(2, 12000))
        val targets = AutoEqProfile.bandTargets(curve, bands)
        assertNotNull(targets)
        // أعلى كسب 6 dB يُطرح، فكل النطاقات قصٌّ أو صفر — لا كسب موجب يُطالب به الجهاز.
        assertTrue("band0=${targets!!.getValue(0)}", targets.getValue(0) <= 0)
        assertTrue(targets.getValue(1) <= 0)
        assertTrue(targets.getValue(2) < targets.getValue(1))
    }

    @Test
    fun targetsAreClampedToTheDeclaredCeiling() {
        val flat = AutoEqProfile.parse("20 0.0; 2000 0.0", "x")!!
        val clamped = AutoEqProfile.bandTargets(flat, listOf(band(0, 60, maxMb = -100)))
        assertEquals(-100, clamped!!.getValue(0))
    }

    @Test
    fun noPlanWhenABandIsNotWritable() {
        val curve = AutoEqProfile.parse("20 1.0; 2000 0.0", "x")!!
        val bands = listOf(band(0, 60), band(1, 1000).copy(levelMinMb = null))
        assertNull(AutoEqProfile.bandTargets(curve, bands))
    }
}
