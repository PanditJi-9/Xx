/*
 * Copyright (C) 2026 Nader Magdy. All rights reserved.
 * Proprietary and confidential — not licensed for use, copying, or distribution
 * without prior written permission from the copyright holder.
 */
package nd.max.core.hardware

import kotlin.math.abs

/**
 * «أين يقف مقبض التردد المثبَّت لحظة تشغيله؟» — قرار **خالص**: بلا عقدة ولا كتابة ولا جهاز.
 *
 * ### العطب المقيس الذي وُلدت منه
 *
 * لقطة المالك (٢٠٢٦-١٢-١٢، Mali `13000000.mali`): الشاشة تقول «التردد الحالي ٧٥٤ MHz»
 * و«الحد الأقصى ديناميكي ٧٥٤»، وسلّم القدرة ٢٦٠–١٣٠٠. وبعد ثوانٍ فتح «التثبيت» فقرأ
 * «التردد المثبَّت **١٣٠٠** MHz» — أي أعلى السلّم، لا الدرجة التي يعمل عليها الرسّام الآن.
 * والمفروض ٧٥٢ (درجة OPP التي يُقرأ عنها ٧٥٤ بانحراف الساعة).
 *
 * والسبب أن `GpuRangeControls` كانت تبدأ المقبض عند `frequencies.lastIndex` كلما لم يكن
 * العتاد مثبَّتًا أصلًا (`min_freq != max_freq`)، فتفعل «التثبيت» **وترفع التردد إلى السقف**
 * بدل أن تُثبّته حيث هو. وهذا عكس ما يطلبه المستخدم من مفتاح اسمه «تثبيت».
 *
 * ### القاعدة
 *
 * ١. **قفل محفوظ من جلسة سابقة** ([GpuTweakPersistence] يعيد تطبيقه كل إقلاع) ⇒ هو النيّة
 *    المقيسة، فيُبدأ عليه ولو كان التردد الجاري مختلفًا.
 * ٢. **وإلا فالتردد الجاري المقروء** ⇒ أقرب درجة معلنة إليه بالسلّم — لا أعلى السلّم.
 * ٣. **وإلا** (لا قراءة ولا قفل) ⇒ أعلى السلّم، وهو السلوك القديم الوحيد الباقي.
 *
 * ### وما لا يتغيّر
 *
 * **سلّم المقبض يبقى كاملًا حتى آخر درجة** (١٣٠٠): طلب المالك (٢٠٢٦-١١-٢٦) كان ألّا يُقصّ
 * السلّم عند السقف الديناميكي. هذا الملف يغيّر **أين يبدأ المقبض** فقط، لا مداه.
 */
object GpuLockAnchor {

    /**
     * فهرس درجة البداية في سلّم معروض بالـMHz.
     *
     * @param frequenciesMhz درجات السلّم بالـMHz بترتيب تصاعديّ، كما تُعرض للقبض.
     * @param currentMhz التردد الذي تقوله الشاشة الآن (السقف الديناميكي أو القراءة الجارية).
     * @param savedLockMhz درجة القفل المحفوظة عبر الإقلاع، إن كانت قفلًا لا مدًى.
     */
    fun index(
        frequenciesMhz: List<Int>,
        currentMhz: Int?,
        savedLockMhz: Int?,
    ): Int {
        if (frequenciesMhz.isEmpty()) return 0
        // القفل المحفوظ نيّة صريحة من المستخدم: يُقدَّم على أي قراءة لحظية.
        savedLockMhz?.let { return nearestIndex(frequenciesMhz, it) }
        currentMhz?.let { return nearestIndex(frequenciesMhz, it) }
        // لا قراءة ولا نيّة: يبقى السلوك القديم (آخر السلّم) بدل اختراع رقم.
        return frequenciesMhz.lastIndex
    }

    /**
     * أقرب درجة إلى [targetMhz]، وعند التعادل **الأدنى** — لأن رفع التردد إلى درجة أعلى
     * ممّا يعمل عليه الجهاز ليس «تثبيتًا لما هو قائم».
     *
     * والدرجات غير الصالحة (`<= 0`) تُتخطّى؛ ولو لم تصلح أي درجة يُعاد الفهرس الأخير.
     */
    fun nearestIndex(frequenciesMhz: List<Int>, targetMhz: Int): Int {
        var best = -1
        var bestDelta = Int.MAX_VALUE
        frequenciesMhz.forEachIndexed { index, step ->
            if (step <= 0) return@forEachIndexed
            val delta = abs(step - targetMhz)
            // `<` وحدها (لا `<=`) تُبقي الأدنى عند التعادل، لأن السلّم تصاعديّ.
            if (delta < bestDelta) {
                best = index
                bestDelta = delta
            }
        }
        return if (best >= 0) best else frequenciesMhz.lastIndex.coerceAtLeast(0)
    }
}
