/*
 * Copyright (C) 2026 Nader Magdy. All rights reserved.
 * Proprietary and confidential — not licensed for use, copying, or distribution
 * without prior written permission from the copyright holder.
 */
package nd.max.core.audio

/**
 * محاولة تطبيق واحد على جلسة: ما أُريد، وما قرأته المنصّة منه، وسبب الفشل إن فشل الإنشاء.
 *
 * @param requested هل طُلب هذا المؤثّر أصلًا (قيمة غير صفرية)؟ غير المطلوب لا يُحكم عليه.
 * @param intended القيم بوحدات المنصّة (mB للمعادل والجهارة، 0..1000 للقوتين).
 * @param actual ما قرأه المؤثّر بعد الكتابة — و`null` تعني «لم تُقرأ»، لا «طابقت».
 * @param failure اسم استثناء الإنشاء/الكتابة — حاضرٌ يعني فشلًا مقيسًا لا مجهولًا.
 */
data class AudioApplyAttempt(
    val kind: AudioEffectKind,
    val requested: Boolean,
    val intended: List<Int> = emptyList(),
    val actual: List<Int>? = null,
    val failure: String? = null,
)

/**
 * حكم تطبيق المحرّك على جلسة — **من القراءة لا من النيّة**.
 *
 * ### العطب الذي وُجد الحكم لأجله (مقيس في `AudioEffectService`)
 *
 * كان التطبيق يسجّل `outcome = "applied"` داخل `runCatching` بعد إنشاء المؤثّرات وكتابتها، **بلا أن
 * يقرأ قيمة واحدة منها**. فمؤثّر ترفضه المنصّة (جلسة ٠ بعد أندرويد ١٠، أو ملكية تطبيق آخر) كان
 * يُسجَّل «طُبِّق» ولو لم يُكتب فيه شيء — وهو نفس العطب الذي مُنع في مسار الكتابة اليدوي
 * (`AudioKnobVerdict` يقرأ بعد أن يكتب). فصار الحكم هنا واحدًا وأربعة حالات لا حالة:
 *
 * - `applied`  — كل مؤثّر مطلوب قُرئ وطابق ما أُريد.
 * - `partial`  — بعضها طابق، وبعضها فشل/خالف قراءته.
 * - `failed`   — كلها فشلت فشلًا مقيسًا (استثناء إنشاء/كتابة).
 * - `unverified` — لم يُقَس شيء: الإنشاء لم يفشل، لكن القراءة لم تُرجع قيمة (ADR-07: المجهول ليس نجاحًا).
 *
 * ولا شيء هنا يلمس منصّة: النصّ خالصٌ فتُثبته اختبارات JVM، والخدمة تملأ [AudioApplyAttempt] فقط.
 */
object AudioApplyVerification {

    /**
     * @param sessionId يُذكر في الملخّص كما يُسجَّل في `EventLog` — الجلسة جزء من الحكم لا زينة.
     */
    data class Verdict(
        val outcome: String,
        val reason: String?,
        val summary: String,
    )

    fun of(sessionId: Int, attempts: List<AudioApplyAttempt>): Verdict {
        val requested = attempts.filter { it.requested }
        if (requested.isEmpty()) {
            // لا مؤثّر طُلب: القيم كلها صفر، والمحرّك مُشغَّل. «لا شيء يُطبَّق» ليست فشلًا.
            return Verdict(outcome = OUTCOME_APPLIED, reason = null, summary = "session=$sessionId idle")
        }
        val states = requested.map { attempt -> attempt to stateOf(attempt) }
        val ok = states.count { it.second == State.OK }
        val measuredBad = states.count { it.second == State.MISMATCH || it.second == State.FAILED }
        val unread = states.count { it.second == State.UNREAD }

        val outcome = when {
            measuredBad == 0 && unread == 0 -> OUTCOME_APPLIED
            ok == 0 && unread == 0 -> OUTCOME_FAILED
            ok == 0 && measuredBad == 0 -> OUTCOME_UNVERIFIED
            else -> OUTCOME_PARTIAL
        }
        val reason = states.firstNotNullOfOrNull { (attempt, state) -> detailOf(attempt, state) }
        val summary = "session=$sessionId " + states.joinToString(" ") { (attempt, state) ->
            "${attempt.kind.token}=${state.token}"
        }
        return Verdict(outcome = outcome, reason = reason, summary = summary)
    }

    const val OUTCOME_APPLIED = "applied"
    const val OUTCOME_PARTIAL = "partial"
    const val OUTCOME_FAILED = "failed"
    const val OUTCOME_UNVERIFIED = "unverified"

    private enum class State(val token: String) {
        OK("ok"),
        MISMATCH("mismatch"),
        UNREAD("unread"),
        FAILED("failed"),
    }

    private fun stateOf(attempt: AudioApplyAttempt): State {
        if (attempt.failure != null) return State.FAILED
        val actual = attempt.actual ?: return State.UNREAD
        if (actual.size != attempt.intended.size) return State.MISMATCH
        return if (actual == attempt.intended) State.OK else State.MISMATCH
    }

    /** أول سبب يُكتب في السجلّ — واحدٌ كافٍ، وملخّص الحالات يحمل البقية. */
    private fun detailOf(attempt: AudioApplyAttempt, state: State): String? = when (state) {
        State.OK -> null
        State.FAILED -> "${attempt.kind.token} failed: ${attempt.failure ?: "unknown"}"
        State.UNREAD -> "${attempt.kind.token} readback unreadable"
        State.MISMATCH -> mismatchDetail(attempt)
    }

    private fun mismatchDetail(attempt: AudioApplyAttempt): String {
        val actual = attempt.actual ?: return "${attempt.kind.token} readback unreadable"
        // الفرق في العدد يُقال كعددٍ أولًا: «توقّعنا ٣ وقرأنا ٢» أصدق من «index 2 … got null»,
        // لأنّ المؤثّر لم يُرجع قيمة غائبة بل أرجع قائمة أقصر.
        if (actual.size != attempt.intended.size) {
            return "${attempt.kind.token} mismatch: expected ${attempt.intended.size} values got ${actual.size}"
        }
        val index = attempt.intended.indices.first { actual[it] != attempt.intended[it] }
        return "${attempt.kind.token} mismatch: index $index expected ${attempt.intended[index]} got ${actual[index]}"
    }
}
