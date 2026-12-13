/*
 * Copyright (C) 2026 Nader Magdy. All rights reserved.
 * Proprietary and confidential — not licensed for use, copying, or distribution
 * without prior written permission from the copyright holder.
 */
package nd.max.core.hardware

/**
 * حكم كتابة **تثبيت** تردد على عقدة `devfreq` قبل أن تُكتب.
 *
 * ### العطب المقيس الذي وُجد له
 *
 * على جهاز المالك (`13000000.mali` · MediaTek): السلّم المعلن يحمل `780 MHz`، بينما
 * `max_freq` الحيّ يقرأ `754 MHz` — قمع حراري/GED يقيّد العقدة تحت أعلى درجة معلنة. اختار
 * المستخدم `780` فكُتب كما هو، فقصّه السائق إلى `754`، وقرأ التحقّق مدىً غير المطلوب، فأعاد
 * خط الأساس وأظهر «رفض العتاد التغيير وتمت استعادة الحالة السابقة» بلا رقم ولا سبب. وقيس
 * أيضًا أن الساعة بقيت `260 MHz` (حاكم `dummy`) فظهر `req=780 MHz - clock=260 MHz`.
 *
 * ### والقاعدة
 *
 * طلبٌ داخل السقف الحيّ يُكتب **كما هو** (لا نقترح درجة أخرى حين تكون المطلوبة ممكنة).
 * وطلبٌ فوق السقف يُحوَّل إلى **أعلى درجة معلنة لا تتجاوزه** — أي أعلى تثبيت يستطيعه الجهاز
 * فعلًا — وتُعلَن [Pin.Clamped.ceilingHz] كي يقول السجلّ ما الذي قيّد الطلب. والدرجة الناتجة
 * تُقاس ساعتها كهدفٍ ممكن، فلا يُطالب المحرّك بساعة يعلم مسبقًا أن السقف يمنعها.
 *
 * ولا يُرفع طلبٌ تحت الأرضية: «اطلب أقل من المتاح» قرار مختلف (وربما مقصود)، ورفضه يأتي من
 * العقدة نفسها لا من هنا — فلا نُصلح ما لم نُطلب إصلاحه.
 *
 * والدالة صافية بلا قراءة ولا كتابة، فتُختبر على JVM وحدها.
 */
object GpuPinCeiling {

    sealed class Pin {
        /** الطلب ممكن كما هو. */
        data class Exact(val hz: Long) : Pin()

        /** الطلب فوق السقف الحيّ: يُثبَّت [hz] (أعلى درجة معلنة ≤ السقف) ويُعلَن [ceilingHz]. */
        data class Clamped(val hz: Long, val ceilingHz: Long) : Pin()
    }

    /**
     * @param pinHz التردد المطلوب تثبيته (Hz).
     * @param ceilingHz السقف الحيّ للعقدة (`max_freq`) إن قُرئ.
     * @param declaredHz درجات عقدة الكتابة (`available_frequencies`)، بأي ترتيب.
     * @param floorHz أرضية العقدة (`min_freq`) إن قُرئت — تمنع نتيجةً تحت الأرضية.
     */
    fun resolve(
        pinHz: Long,
        ceilingHz: Long?,
        declaredHz: List<Long>,
        floorHz: Long? = null,
    ): Pin {
        if (pinHz <= 0L) return Pin.Exact(pinHz)
        val ceiling = ceilingHz?.takeIf { it > 0L } ?: return Pin.Exact(pinHz)
        if (pinHz <= ceiling) return Pin.Exact(pinHz)
        // أعلى درجة معلنة ≤ السقف؛ وإن لم يُعلن شيء تحته فالسقف نفسه هو أعلى ما تقبله العقدة.
        val highestStep = declaredHz.filter { it > 0L && it <= ceiling }.maxOrNull() ?: ceiling
        val floor = floorHz?.takeIf { it > 0L } ?: 0L
        return Pin.Clamped(hz = maxOf(highestStep, floor), ceilingHz = ceiling)
    }
}
