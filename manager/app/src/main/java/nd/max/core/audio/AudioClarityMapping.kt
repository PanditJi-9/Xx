/*
 * Copyright (C) 2026 Nader Magdy. All rights reserved.
 * Proprietary and confidential — not licensed for use, copying, or distribution
 * without prior written permission from the copyright holder.
 */
package nd.max.core.audio

/**
 * مقياس واحد لمقبض «الوضوح»: نسبته في الواجهة (٠–١٠٠) ⇄ درجته في المُعادل (٠–١٢ dB).
 *
 * ### لماذا وُجد
 *
 * كان المقبض يكتب `(النسبة * 12 / 100)` داخل الشاشة وحدها، ويحتفظ بقيمته في `remember`
 * محليّ لا يقرأ درجة المُعادل الخامسة أصلًا؛ فكان يُقرأ صفرًا عند كل فتح، ولا يتحرّك إذا
 * سُحبت الدرجة الخامسة في المنحنى. فصارت العلاقة **قاعدة واحدة مُسمّاة** يستعملها الاتجاهان،
 * وقابلة للاختبار بلا جهاز.
 *
 * والقيمة تكبيرٌ لا قصّ (٠–١٢ dB): «الوضوح» في هذا المحرّك رفعٌ لدرجة الحضور، لا خفض.
 */
object AudioClarityMapping {

    /** أقصى رفع يمنحه المقبض بالـdB — ويتّسع له نطاق درجة المُعادل (±15). */
    const val MAX_DB = 12

    /** نسبة المقبض (٠–١٠٠) ⇄ رفع بالـdB، بتقريب إلى أقرب درجة صحيحة. */
    fun dbFor(percent: Int): Int = ((percent.coerceIn(0, 100) * MAX_DB + 50) / 100)

    /** رفع بالـdB ⇄ نسبة المقبض (٠–١٠٠)، مقصوصة عند النطاق. */
    fun percentFor(db: Int): Int = ((db.coerceIn(0, MAX_DB) * 100 + MAX_DB / 2) / MAX_DB)
}
