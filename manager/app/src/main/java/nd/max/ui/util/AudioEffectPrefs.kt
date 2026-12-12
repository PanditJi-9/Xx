/*
 * Copyright (C) 2026 Nader Magdy. All rights reserved.
 * Proprietary and confidential — not licensed for use, copying, or distribution
 * without prior written permission from the copyright holder.
 */

package nd.max.ui.util

import android.content.Context
import nd.max.core.audio.AudioSoundPreset

/**
 * ما يُحفظ من محرّك الصوت: **القرار وقيمه** — لا جلسات النظام.
 *
 * ### ولماذا وُجد
 *
 * كان `AudioEffectService` يحمل حالته في ذاكرة العملية وحدها (`masterEnabled` ·
 * `activePreset` · `activeIntensity`)، فمن أطفأ الجهاز عاد وقد «نُسي» إعداد الصوت — بينما
 * القسم الذي يَعِد بحفظ كل خيار لا يستطيع أن يقول ذلك وفمُه مغلق. الحفظ هنا لا يُعيد الجلسات
 * (وهي ملك النظام وتُلتقط عند فتحها)؛ يُعيد **القرار** فيُطبَّق على أول جلسة تفتح.
 *
 * ### ولماذا صارت قيم المقابض تُحفظ أيضًا
 *
 * كان يُحفظ `preset/intensity` وحدهما، فيعود المحرّك بعد إعادة التشغيل بقيم الوصفة (أو
 * أصفارًا إن كانت `OFF`) ويمحو ما ضبطه المستخدم بمقابض الباص والمحيط والوضوح والجهارة
 * يدويًّا — أي أن ضبطًا «مُطبَّقًا» يتبخّر عند أول إقلاع. فصار يُحفظ مع القرار **ما يقرؤه
 * المحرّك فعلًا**: عشر درجات EQ وجهارة الباص والمحيط والـLoudness (mB). والقيم تُقصّ عند
 * القراءة إلى نطاقاتها المعلنة، فلا يُعيد ملفٌّ قديم أو مشوّه رقمًا خارج الحدّ.
 *
 * ### والأسماء لا الأرقام
 *
 * الوصفة تُخزَّن برمزها (`bass` · `movie`)؛ رمز لا يُعرف يعود إلى `OFF` — فلا تُحوَّل وصفة
 * محفوظة إلى أخرى عند إعادة ترتيب القائمة.
 */
object AudioEffectPrefs {

    private const val PREFS = "maxmanager_audio_effect"
    private const val KEY_ENABLED = "audio_effect_enabled"
    private const val KEY_PRESET = "audio_effect_preset"
    private const val KEY_INTENSITY = "audio_effect_intensity"
    private const val KEY_EQ_DB = "audio_effect_eq_db"
    private const val KEY_BASS = "audio_effect_bass_percent"
    private const val KEY_VIRTUALIZER = "audio_effect_virtualizer_percent"
    private const val KEY_LOUDNESS = "audio_effect_loudness_mb"

    /** عدد درجات مُعادل الصوت — نفس ما يبنيه `CyberCurveEqualizer` ويكتبه المحرّك. */
    const val EQ_BANDS = 10

    /** حدّ درجة المُعادل بالـdB، وحدود القوتين بالنسب، وحدّ Loudness بالـmB. */
    private const val EQ_MIN_DB = -15
    private const val EQ_MAX_DB = 15
    private const val STRENGTH_MIN_PERCENT = 0
    private const val STRENGTH_MAX_PERCENT = 100
    private const val LOUDNESS_MIN_MB = 0
    private const val LOUDNESS_MAX_MB = 3000

    data class State(
        val enabled: Boolean = false,
        val preset: AudioSoundPreset = AudioSoundPreset.OFF,
        val intensity: Int = 50,
        val eqBands: List<Int> = List(EQ_BANDS) { 0 },
        val bassPercent: Int = 0,
        val virtualizerPercent: Int = 0,
        val loudnessMb: Int = 0,
    )

    fun load(context: Context): State {
        val p = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
        val token = p.getString(KEY_PRESET, null)
        return State(
            enabled = p.getBoolean(KEY_ENABLED, false),
            preset = token?.let(AudioSoundPreset::ofToken) ?: AudioSoundPreset.OFF,
            intensity = p.getInt(KEY_INTENSITY, 50).coerceIn(0, 100),
            eqBands = parseEqBands(p.getString(KEY_EQ_DB, null)),
            bassPercent = p.getInt(KEY_BASS, 0).coerceIn(STRENGTH_MIN_PERCENT, STRENGTH_MAX_PERCENT),
            virtualizerPercent = p.getInt(KEY_VIRTUALIZER, 0)
                .coerceIn(STRENGTH_MIN_PERCENT, STRENGTH_MAX_PERCENT),
            loudnessMb = p.getInt(KEY_LOUDNESS, 0).coerceIn(LOUDNESS_MIN_MB, LOUDNESS_MAX_MB),
        )
    }

    /**
     * حفظ القرار وقيمه معًا. القيم لها افتراضات (وصفة بلا مقابض) كي لا يُلزم كل مستدعٍ
     * قديم بتمريرها؛ ومن كتبها صراحةً — وهو المحرّك — يُحفظ عن آخر قراءة.
     */
    fun save(
        context: Context,
        enabled: Boolean,
        preset: AudioSoundPreset,
        intensity: Int,
        eqBands: List<Int> = List(EQ_BANDS) { 0 },
        bassPercent: Int = 0,
        virtualizerPercent: Int = 0,
        loudnessMb: Int = 0,
    ) {
        context.getSharedPreferences(PREFS, Context.MODE_PRIVATE).edit().apply {
            putBoolean(KEY_ENABLED, enabled)
            putString(KEY_PRESET, preset.token)
            putInt(KEY_INTENSITY, intensity.coerceIn(0, 100))
            putString(KEY_EQ_DB, normalizeEqBands(eqBands).joinToString(","))
            putInt(KEY_BASS, bassPercent.coerceIn(STRENGTH_MIN_PERCENT, STRENGTH_MAX_PERCENT))
            putInt(
                KEY_VIRTUALIZER,
                virtualizerPercent.coerceIn(STRENGTH_MIN_PERCENT, STRENGTH_MAX_PERCENT)
            )
            putInt(KEY_LOUDNESS, loudnessMb.coerceIn(LOUDNESS_MIN_MB, LOUDNESS_MAX_MB))
            apply()
        }
    }

    /**
     * قراءة درجات المُعادل: عشرة دائمًا، وكل درجة مقصوصة عند حدّها.
     *
     * وما لا يُقرأ (نصّ غائب، عدد أقل أو أكثر، رقم ليس عددًا) يعود صفرًا في موضعه بدل أن يُسقط
     * الملفّ كله — سطر مشوّه واحد لا يمحو ضبط المستخدم الباقي.
     */
    fun parseEqBands(raw: String?): List<Int> {
        if (raw.isNullOrBlank()) return List(EQ_BANDS) { 0 }
        val values = raw.split(",").map { it.trim().toIntOrNull() }
        return List(EQ_BANDS) { index ->
            values.getOrNull(index)?.coerceIn(EQ_MIN_DB, EQ_MAX_DB) ?: 0
        }
    }

    /** يقصّ القائمة إلى عشر درجات قبل الكتابة، فلا يُحفظ طول يخالف ما يقرؤه المحرّك. */
    fun normalizeEqBands(bands: List<Int>): List<Int> = List(EQ_BANDS) { index ->
        bands.getOrNull(index)?.coerceIn(EQ_MIN_DB, EQ_MAX_DB) ?: 0
    }
}
