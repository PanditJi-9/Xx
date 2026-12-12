/*
 * Copyright (C) 2026 Nader Magdy. All rights reserved.
 * Proprietary and confidential — not licensed for use, copying, or distribution
 * without prior written permission from the copyright holder.
 */
package nd.max.core.hardware

import org.junit.Assert.assertEquals
import org.junit.Test

/**
 * أين يقف مقبض «التردد المثبَّت» — مُختبر **بلا جهاز**، لأن العطب مُقاس من لقطة حقيقية:
 *
 * لقطة المالك (٢٠٢٦-١٢-١٢، Mali `13000000.mali`): «التردد الحالي ٧٥٤ MHz»، وسلّم القدرة
 * ٢٦٠–١٣٠٠؛ وفتح «التثبيت» فقرأ «التردد المثبَّت ١٣٠٠ MHz». أي أن المفتاح رفع التردد إلى
 * أعلى السلّم بدل أن يثبّته على الدرجة التي يعمل عليها الرسّام (٧٥٢، تُقرأ ٧٥٤).
 *
 * والاختبار يثبّت القاعدة والحدّ معًا: البداية من الواقع، والسلّم يبقى كاملًا حتى ١٣٠٠.
 */
class GpuLockAnchorTest {

    /** سلّم Mali كما تقرؤه الشاشة بالـMHz (تصاعديّ). */
    private val ladder = listOf(260, 331, 458, 546, 650, 752, 899, 1040, 1300)

    @Test
    fun `a device running at 754 anchors at 752 and not at the ladder top`() {
        // الحالة المقيسة في اللقطة: ٧٥٤ ليست درجة، وأقرب درجة هي ٧٥٢.
        assertEquals(
            ladder.indexOf(752),
            GpuLockAnchor.index(frequenciesMhz = ladder, currentMhz = 754, savedLockMhz = null),
        )
    }

    @Test
    fun `the full ladder stays available so 1300 is still reachable`() {
        // البداية من الواقع لا تقصّ السلّم: الطلب السابق (٢٠٢٦-١١-٢٦) باقٍ.
        assertEquals(ladder.lastIndex, GpuLockAnchor.index(ladder, currentMhz = 1300, savedLockMhz = null))
        assertEquals(1300, ladder.last())
    }

    @Test
    fun `a saved lock from a previous session wins over the live reading`() {
        assertEquals(
            ladder.indexOf(899),
            GpuLockAnchor.index(frequenciesMhz = ladder, currentMhz = 754, savedLockMhz = 899),
        )
    }

    @Test
    fun `a stale saved lock that is not a step falls to its nearest step`() {
        assertEquals(
            ladder.indexOf(752),
            GpuLockAnchor.index(frequenciesMhz = ladder, currentMhz = 1300, savedLockMhz = 780),
        )
    }

    @Test
    fun `an exact live step anchors on itself`() {
        assertEquals(
            ladder.indexOf(1040),
            GpuLockAnchor.index(frequenciesMhz = ladder, currentMhz = 1040, savedLockMhz = null),
        )
    }

    @Test
    fun `with no reading and no saved lock the old top of the ladder remains`() {
        assertEquals(
            ladder.lastIndex,
            GpuLockAnchor.index(frequenciesMhz = ladder, currentMhz = null, savedLockMhz = null),
        )
    }

    @Test
    fun `a tie chooses the lower step because holding must not raise the clock`() {
        // ٢٥٠ بين ٢٠٠ و٣٠٠ بالمسافة نفسها ⇒ الأدنى، لا الأعلى.
        assertEquals(0, GpuLockAnchor.index(listOf(200, 300), currentMhz = 250, savedLockMhz = null))
    }

    @Test
    fun `an empty ladder does not crash or invent a step`() {
        assertEquals(0, GpuLockAnchor.index(emptyList(), currentMhz = 754, savedLockMhz = 752))
    }
}
