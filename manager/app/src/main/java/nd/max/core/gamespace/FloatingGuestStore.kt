/* Copyright (C) 2026 Nader Magdy. All rights reserved. */
package nd.max.core.gamespace

import android.content.Context
import nd.max.core.platform.ForegroundAppResolver

/**
 * **ضيف النافذة العائمة** الذي فتحه المستخدم من اللوحة نفسها أثناء اللعب.
 *
 * ### العطب الذي وُلد منه (بلاغ المالك ٢٠٢٦-١٢-١٢)
 *
 * «when i open any flouting apps it disappears» — فتح تطبيق عائم من شريط اللوحة يُغيِّر التطبيق
 * الأمامي إلى الضيف؛ فتُقرأ اللعبة «غير أمامية» وتُطوى اللوحة (وقد تنتهي الخدمة بعد مهلة الخمول).
 * والضيف نافذة **فوق** اللعبة لا بديلًا عنها، فطيّ اللوحة عنها خطأ في التفسير لا في الرسم.
 *
 * ### والحدّ المعلن
 *
 * - يُسجَّل الضيف **فقط** حين يُفتح من لوحتنا (`GamePanelCockpit.launchFloating`)، لأننا نعرف
 *   حينها أنه عائم وفوق لعبة متتبَّعة. تطبيق عائم يُفتح من خارج اللوحة لا نميّزه عن تطبيق
 *   كامل الشاشة — ولا يُقرأ حجم نافذته من `dumpsys` هنا: لا جهاز يثبت صيغته، فلا يُبنى تخمين.
 * - والصلاحية محدودة بـ[TTL_MS]: سجلّ قديم لا يُبقي اللوحة فوق تطبيقٍ فُتح لاحقًا بالاسم نفسه.
 * - واللعبة يجب أن تبقى في المكتبة؛ فإن أُزيلت أو أُطفئت لا يُعاد الضيف لعبةً.
 */

/** ضيف عائم: التطبيق المفتوح، واللعبة التي كان فوقها، ولحظة الفتح (ساعة الحائط للمقارنة بين العمليات). */
data class FloatingGuest(val guest: String, val game: String, val atMs: Long)

object FloatingGuestStore {

    /** نفس مخزن `GamePanelPrefs` (مكتبة الألعاب)، فلا مصدر حالة ثانٍ. */
    private const val PREFS_NAME = "settings"
    private const val KEY_GUEST = "game_panel_floating_guest"
    private const val KEY_GAME = "game_panel_floating_game"
    private const val KEY_AT = "game_panel_floating_at"

    /** مدّة صلاحية السجلّ: جلسة لعب طويلة تغطّيها، ولا تصل إلى جلسة الغد. */
    const val TTL_MS = 3 * 60 * 60 * 1000L

    fun record(context: Context, guest: String, game: String, nowMs: Long = System.currentTimeMillis()) {
        if (!ForegroundAppResolver.isPackageName(guest) || !ForegroundAppResolver.isPackageName(game)) return
        context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE).edit()
            .putString(KEY_GUEST, guest)
            .putString(KEY_GAME, game)
            .putLong(KEY_AT, nowMs)
            .apply()
    }

    /** السجلّ الصالح فقط؛ المنتهي أو الناقص لا يُعاد. والقراءة لا ترمي. */
    fun active(context: Context, nowMs: Long = System.currentTimeMillis()): FloatingGuest? = runCatching {
        val p = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        val guest = p.getString(KEY_GUEST, null)
        val game = p.getString(KEY_GAME, null)
        val at = p.getLong(KEY_AT, 0L)
        val age = nowMs - at
        if (!ForegroundAppResolver.isPackageName(guest) ||
            !ForegroundAppResolver.isPackageName(game) ||
            age !in 0..TTL_MS
        ) {
            null
        } else {
            FloatingGuest(guest = guest!!, game = game!!, atMs = at)
        }
    }.getOrNull()

    fun clear(context: Context) {
        context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE).edit()
            .remove(KEY_GUEST)
            .remove(KEY_GAME)
            .remove(KEY_AT)
            .apply()
    }
}
