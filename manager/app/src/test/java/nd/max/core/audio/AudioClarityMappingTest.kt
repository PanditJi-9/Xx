/*
 * Copyright (C) 2026 Nader Magdy. All rights reserved.
 * Proprietary and confidential — not licensed for use, copying, or distribution
 * without prior written permission from the copyright holder.
 */
package nd.max.core.audio

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * «مقبض الوضوح» كان حالةً محليّة يتيمة: يبدأ صفرًا في كل فتح، ولا يتبع سحب النطاق الخامس،
 * ويكتب ديسيبل مباشرةً بصيغة `it * 12 / 100` مكرّرة في الشاشة. فجُمع التحويل هنا مرّة واحدة،
 * وهذا الاختبار يثبّت طرفيه (٠٪ ⇒ ‎0‎dB و١٠٠٪ ⇒ ‎+12‎dB) والعودة، والقصّ عند الحدّين.
 */
class AudioClarityMappingTest {

    @Test
    fun `zero percent is no boost`() {
        assertEquals(0, AudioClarityMapping.dbFor(0))
        assertEquals(0, AudioClarityMapping.percentFor(0))
    }

    @Test
    fun `the declared ceiling is the only one`() {
        assertEquals(AudioClarityMapping.MAX_DB, AudioClarityMapping.dbFor(100))
        assertEquals(100, AudioClarityMapping.percentFor(AudioClarityMapping.MAX_DB))
    }

    @Test
    fun `the midpoint is half the ceiling`() {
        assertEquals(6, AudioClarityMapping.dbFor(50))
        assertEquals(50, AudioClarityMapping.percentFor(6))
    }

    @Test
    fun `a percent above the range clamps instead of inventing a gain`() {
        assertEquals(AudioClarityMapping.MAX_DB, AudioClarityMapping.dbFor(150))
        assertEquals(0, AudioClarityMapping.dbFor(-40))
    }

    @Test
    fun `a gain above the ceiling clamps instead of inverting the knob`() {
        assertEquals(100, AudioClarityMapping.percentFor(99))
        assertEquals(0, AudioClarityMapping.percentFor(-3))
    }

    @Test
    fun `every gain round-trips exactly through its percent`() {
        // الاتجاه المضبوط: dB ⇒ نسبة ⇒ dB. المقبض يعرض النسبة، والكتابة بالـdB،
        // فيجب ألا يتحوّل +7 dB يومًا إلى +6 dB بعد مرور المقبض عليه.
        for (db in 0..AudioClarityMapping.MAX_DB) {
            val percent = AudioClarityMapping.percentFor(db)
            assertEquals("db=$db percent=$percent", db, AudioClarityMapping.dbFor(percent))
        }
    }

    @Test
    fun `the percent view lands within one step of the gain it represents`() {
        // الضلع الآخر لا يمكن أن يكون أدقّ من دقّة المقياس نفسها: ١٢ dB على ١٠٠٪
        // تساوي ٨٫٣٣٪ للدرجة، فأقصى انحراف ممكن نصف درجة ≈ ٤٪. هذا سقف رياضي
        // لا تنازل، وما فوقه يعني خطأ تحويل حقيقيًّا.
        val maxDeviation = 100.0 / AudioClarityMapping.MAX_DB / 2
        for (percent in 0..100) {
            val db = AudioClarityMapping.dbFor(percent)
            val back = AudioClarityMapping.percentFor(db)
            assertTrue(
                "percent=$percent db=$db back=$back deviation=${kotlin.math.abs(back - percent)}",
                kotlin.math.abs(back - percent) <= maxDeviation + 0.5,
            )
        }
    }
}
