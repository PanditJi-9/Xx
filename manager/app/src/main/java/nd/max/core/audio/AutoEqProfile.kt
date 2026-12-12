/*
 * Copyright (C) 2026 Nader Magdy. All rights reserved.
 * Proprietary and confidential — not licensed for use, copying, or distribution
 * without prior written permission from the copyright holder.
 */
/*
 * ───────────────────────── Attribution (Apache-2.0) ─────────────────────────
 * The AutoEq profile shape read here (a `GraphicEQ:` point list plus an optional `Preamp:`
 * line) follows the **LunarisDolby** implementation —
 * `project-sm7435/packages_apps_LunarisDolby` (branch `16.2`), whose files carry
 * `SPDX-License-Identifier: Apache-2.0` in their own headers. The parser and the band mapping
 * below are written for this project's measured band model; no source file is copied verbatim.
 * The credit is recorded in `THIRD_PARTY_NOTICES.md` and `README.md` → Credits.
 *
 * ولماذا هنا لا في الشاشة: التحليل والتحويل **صافيان بلا أندرويد**، فيُقاسان باختبار JVM
 * (`AutoEqProfileTest`). والكتابة لا تقع هنا: [AudioPresetController] هو من يكتب عبر المحكِّم.
 *
 * **والصيغ المقبولة معلنة لا مُخمَّنة:**
 *  - `Preamp: -6.2 dB` — سطر واحد، ويُقرأ ولا يُطبَّق (لا نكتب مقدّمة عامّة على هذا المسار).
 *  - `GraphicEQ: 20 -1.2; 21 -1.2; …` — نقاط متعدّدة على سطر واحد أو عدّة أسطر.
 *  - `20,-1.2` أو `20 -1.2` — سطر لكل نقطة (ملفّات CSV/LST من AutoEq).
 * وما لا يُقرأ يُرفض كاملًا (`null`) — لا منحنى جزئيّ يُكتب ثمّ يُقال «طُبِّق».
 */
package nd.max.core.audio

import kotlin.math.ln
import kotlin.math.roundToInt

/** منحنى تصحيح مقروء — الترددات تصاعديّة والديسيبل كما في الملفّ. */
data class AutoEqCurve(
    val name: String,
    val frequenciesHz: List<Double>,
    val gainsDb: List<Double>,
    val preampDb: Double? = null,
) {
    init {
        require(frequenciesHz.size == gainsDb.size)
        require(frequenciesHz.size >= 2)
    }
}

/** ما تعود به محاولة تطبيق منحنى — يُعرض في الشاشة، والسبب رمزٌ يُترجم عند العرض. */
data class AutoEqApplyOutcome(
    val profileName: String,
    val applied: Boolean,
    val reason: String?,
)

object AutoEqProfile {

    /** أقصى حجم مقبول — ملفّ تصحيح واحد لا يتجاوز بضعة كيلوبايتات؛ وما زاد مشبوه. */
    const val MAX_CHARS = 512_000

    private const val MAX_POINTS = 4096
    private const val MIN_HZ = 1.0
    private const val MAX_HZ = 48_000.0
    private const val MAX_ABS_GAIN_DB = 40.0

    /**
     * يقرأ منحنى من نصّ ملفّ AutoEq. و`null` تعني «لم يُقرأ» — لا منحنى صفريّ صامت.
     *
     * وثلاثة شروط ترفض الملفّ كاملًا بدل أن تُصلحه بصمت: نقاط أقلّ من اثنتين، ترددات غير
     * تصاعديّة (الاستيفاء الخطّي يفترض ترتيبًا)، وقيمة خارج المدى الفيزيائيّ المعقول.
     */
    fun parse(text: String, name: String): AutoEqCurve? {
        if (text.isBlank() || text.length > MAX_CHARS) return null
        var preamp: Double? = null
        val frequencies = ArrayList<Double>()
        val gains = ArrayList<Double>()
        for (raw in text.lineSequence()) {
            val line = raw.trim()
            if (line.isEmpty()) continue
            if (line.startsWith("Preamp", ignoreCase = true)) {
                val value = numbers(line).firstOrNull() ?: return null
                if (!value.isFinite() || value < -60.0 || value > 20.0) return null
                preamp = value
                continue
            }
            val body = if (line.startsWith("GraphicEQ", ignoreCase = true)) {
                line.substringAfter(':', missingDelimiterValue = "")
            } else {
                line
            }
            for (chunk in body.split(';')) {
                val tokens = chunk.trim().split(Regex("[,\\s]+")).filter { it.isNotEmpty() }
                if (tokens.size != 2) continue
                val hz = tokens[0].replace(',', '.').toDoubleOrNull() ?: continue
                val gain = tokens[1].replace(',', '.').toDoubleOrNull() ?: continue
                if (!hz.isFinite() || !gain.isFinite()) return null
                if (hz < MIN_HZ || hz > MAX_HZ) return null
                if (gain < -MAX_ABS_GAIN_DB || gain > MAX_ABS_GAIN_DB) return null
                frequencies += hz
                gains += gain
                if (frequencies.size > MAX_POINTS) return null
            }
        }
        if (frequencies.size < 2) return null
        if (frequencies.zipWithNext().any { (a, b) -> b <= a }) return null
        return AutoEqCurve(
            name = name.trim().take(80).ifEmpty { "AutoEq" },
            frequenciesHz = frequencies,
            gainsDb = gains,
            preampDb = preamp,
        )
    }

    /** أول رقم في السطر — `Preamp: -6.2 dB` ← `-6.2`. */
    private fun numbers(line: String): List<Double> =
        Regex("[-+]?\\d+(?:[.,]\\d+)?").findAll(line)
            .mapNotNull { it.value.replace(',', '.').toDoubleOrNull() }
            .toList()

    /** كسب المنحنى عند تردد واحد — استيفاء خطّي على محور لوغاريتميّ. */
    fun gainAt(curve: AutoEqCurve, hz: Double): Double? {
        val freqs = curve.frequenciesHz
        val gains = curve.gainsDb
        if (freqs.size != gains.size || freqs.size < 2 || hz <= 0.0) return null
        if (hz <= freqs.first()) return gains.first()
        if (hz >= freqs.last()) return gains.last()
        var index = 1
        while (index < freqs.size && freqs[index] < hz) index++
        val low = index - 1
        val high = index
        val span = ln(freqs[high]) - ln(freqs[low])
        if (span <= 0.0) return gains[low]
        val fraction = ((ln(hz) - ln(freqs[low])) / span).coerceIn(0.0, 1.0)
        return gains[low] + (gains[high] - gains[low]) * fraction
    }

    /**
     * نطاقات المعادل كما تُكتب: **قصٌّ فقط** — يُطرح أعلى كسب موجب حتى لا يُطالب الجهاز بكسبٍ
     * يزيد الفرق الذي لا نملك كتابته. والناتج مُقيَّد بمدى كل نطاق المعلَن من المنصّة.
     *
     * و`null` تعني أن الكتابة لا تُخطط أصلًا: نطاق غير قابل للكتابة، أو مركزه غير مقروء، أو
     * فهرس مكرّر — فلا يُكتب منحنى على جهاز لا يعلن نطاقاته.
     */
    fun bandTargets(curve: AutoEqCurve, bands: List<AudioEqBand>): Map<Int, Int>? {
        if (bands.isEmpty()) return null
        if (bands.map { it.index }.toSet().size != bands.size) return null
        val offset = maxOf(0.0, curve.gainsDb.maxOrNull() ?: 0.0)
        val targets = linkedMapOf<Int, Int>()
        for (band in bands) {
            if (!band.isWritable) return null
            val min = band.levelMinMb ?: return null
            val max = band.levelMaxMb ?: return null
            val center = band.centerHz?.takeIf { it > 0 } ?: return null
            val gain = gainAt(curve, center.toDouble()) ?: return null
            targets[band.index] = ((gain - offset) * 100.0).roundToInt()
                .coerceIn(min.coerceAtMost(max), max.coerceAtLeast(min))
        }
        return targets
    }
}
