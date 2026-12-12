/*
 * Copyright (C) 2026 Nader Magdy. All rights reserved.
 *
 * MaxManager proprietary source. See LICENSE at the repository root: this file is
 * MaxManager-owned and carries no third-party licence obligations.
 */

package nd.max.ui.util

import android.content.Context
import nd.max.core.gamespace.HandleSize
import nd.max.core.gamespace.PanelSensitivity
import nd.max.core.gamespace.PanelSide
import nd.max.core.gamespace.PanelShelfModel
import nd.max.core.gamespace.validGamePackages

/**
 * تفضيلات اللوحة الجانبية للألعاب — **لكلّ لعبة، لا مفتاح عامّ واحد**.
 *
 * ### ولماذا لكلّ لعبة
 *
 * اللوحة تُفتح فوق لعبة تُقاس، فمفتاح عامّ واحد يعني أن من فعّلها لِلعبة FPS يجدها تظهر فوق
 * لعبة بلا فائدة — والتراكب الذي يظهر حيث لا يُطلب هو نفسه العطب الذي مُنع في `HudSession`
 * («قارئ واحد لا قارئان» بمعنى: لا سطح يظهر بلا طلب). فالمجموعة **أسماء حزم مُتحقَّق منها**
 * ([validGamePackages])، فلا يُكتب في المخزن اسم لم يُقرأ من مصدر حقيقي.
 *
 * ### والافتراضيّ اليوم: كل لعبة مكتشفة — بإلغاء صريح
 *
 * كان الافتراضيّ «لا لعبة مُفعَّلة» (تفعيل يدويًّا لكل لعبة)، فاشتكى المالك أن لعبة جديدة لا تعمل
 * فيها اللوحة إلا بأن يضيفها بنفسه. صارت [KEY_ENABLED] تُملأ بـ[enroll] من **مكتبة الألعاب
 * المكتشفة نفسها** (`ApplicationInfo.CATEGORY_GAME`/`FLAG_IS_GAME`)، ويبقى إطفاء لعبة قرارًا
 * محفوظًا في [KEY_DISABLED] لا يمسحه التعداد التالي. و`enabledPackages` يظلّ المصدر الوحيد
 * لقراءة الخدمة والاختبارات، فلا يُبنى مسار ثانٍ.
 *
 * ### والأسماء لا الأرقام
 *
 * كما في `FpsOverlayPrefs`/`ProcessOverlayPrefs`: [PanelSide] يُخزَّن **اسمًا**، وقراءته تُسقط
 * إلى الافتراضيّ عند أي اسم لا يُعرف — فلا يُحوَّل جهاز محفوظ من جانب إلى آخر بإعادة ترتيب.
 */
object GamePanelPrefs {

    /** نفس مخزن `GameSpaceRepository` (مكتبة الألعاب)، فالبيانات تُدار من موضع واحد. */
    private const val PREFS_NAME = "settings"

    private const val KEY_ENABLED = "game_panel_enabled"
    private const val KEY_DISABLED = "game_panel_disabled"
    private const val KEY_SNAP = "game_panel_snap"
    private const val KEY_SIDE = "game_panel_side"
    private const val KEY_HANDLE_Y = "game_panel_handle_y"
    private const val KEY_SHELF_PICKS = "game_panel_shelf_picks"
    private const val KEY_HANDLE_SIZE = "game_panel_handle_size"
    private const val KEY_SENSITIVITY = "game_panel_sensitivity"
    private const val KEY_LOCKED = "game_panel_locked"
    private const val KEY_HAPTICS = "game_panel_haptics"
    private const val KEY_SKIN = "game_panel_skin"
    private const val KEY_SKIN_CHOSEN = "game_panel_skin_chosen"
    private const val USE_PREFIX = "game_panel_use_"

    /** الحافة الافتراضية: يمين الشاشة — وهي الموضع الذي تعتاده ألواح الألعاب. */
    val DEFAULT_SIDE: PanelSide = PanelSide.End

    /** التصميم الافتراضي: الجديد [PanelSkin.Turbo] بأمر المالك — والقديم يبقى متاحًا بالاختيار. */
    val DEFAULT_SKIN: PanelSkin = PanelSkin.Turbo

    data class State(
        val enabledPackages: Set<String> = emptySet(),
        /** ألعاب أطفأها المستخدم صراحةً — تُستبعد من كل تعداد لاحق حتى يُعيد تفعيلها. */
        val disabledPackages: Set<String> = emptySet(),
        val snapEdges: Boolean = true,
        val side: PanelSide = DEFAULT_SIDE,
        /** ارتفاع المقبض كنسبة 0..1 من المدى المتاح؛ سالب = لم يُسحب بعد (الوضع الافتراضي). */
        val handleY: Float = -1f,
        /** حجم المقبض: يُضرب في أبعاد رسمه كلها. */
        val handleSize: HandleSize = HandleSize.Medium,
        /** حساسية السحب للداخل لفتح اللوحة. */
        val sensitivity: PanelSensitivity = PanelSensitivity.Balanced,
        /** مقفل: لا يُسحب المقبض (لا عموديًّا ولا بالضغط المطوّل)؛ النقر والسحب للداخل يفتحان اللوحة كالمعتاد. */
        val locked: Boolean = false,
        /** اهتزاز اللمس والتسليح على المقبض. */
        val haptics: Boolean = true,
        /** تصميم اللوحة المفتوحة: الجديد افتراضيًّا، والاختيار يُحفظ اسمًا. */
        val skin: PanelSkin = DEFAULT_SKIN,
        /** هل اختار المستخدم تصميمه فعلًا؟ حتى يُعرض مُنتقي التصميم مرة واحدة أول فتح. */
        val skinChosen: Boolean = false
    )

    /** تصميم اللوحة المفتوحة. الاسم يُخزَّن كما هو — قراءة اسم لا يُعرف تُسقط إلى الافتراضي. */
    enum class PanelSkin { Turbo, Classic }

    fun load(context: Context): State {
        val p = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        val packages = runCatching {
            validGamePackages(p.getStringSet(KEY_ENABLED, emptySet())?.toSet().orEmpty())
        }.getOrDefault(emptySet())
        val disabled = runCatching {
            validGamePackages(p.getStringSet(KEY_DISABLED, emptySet())?.toSet().orEmpty())
        }.getOrDefault(emptySet())
        return State(
            enabledPackages = packages,
            disabledPackages = disabled,
            snapEdges = p.getBoolean(KEY_SNAP, true),
            side = enumOr(p.getString(KEY_SIDE, null), PanelSide.entries, DEFAULT_SIDE),
            handleY = p.getFloat(KEY_HANDLE_Y, -1f),
            handleSize = enumOr(p.getString(KEY_HANDLE_SIZE, null), HandleSize.entries, HandleSize.Medium),
            sensitivity = enumOr(p.getString(KEY_SENSITIVITY, null), PanelSensitivity.entries, PanelSensitivity.Balanced),
            locked = p.getBoolean(KEY_LOCKED, false),
            haptics = p.getBoolean(KEY_HAPTICS, true),
            skin = enumOr(p.getString(KEY_SKIN, null), PanelSkin.entries, DEFAULT_SKIN),
            skinChosen = p.getBoolean(KEY_SKIN_CHOSEN, false)
        )
    }

    /**
     * يُفعِّل/يُطفئ لعبة. الإطفاء **قرار محفوظ** ([KEY_DISABLED])، فلا تعيده [enroll] عند أول
     * تعداد تالٍ. ويعود `false` بلا ادّعاء نجاح إن رفض المخزن أو كان الاسم غير صالح.
     */
    fun setEnabled(context: Context, pkg: String, enabled: Boolean): Boolean = runCatching {
        val current = load(context)
        val nextEnabled = validGamePackages(
            if (enabled) current.enabledPackages + pkg else current.enabledPackages - pkg
        )
        val nextDisabled = validGamePackages(
            if (enabled) current.disabledPackages - pkg else current.disabledPackages + pkg
        )
        context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE).edit()
            .putStringSet(KEY_ENABLED, nextEnabled)
            .putStringSet(KEY_DISABLED, nextDisabled)
            .commit()
    }.getOrDefault(false)

    /**
     * يضمّ كل لعبة مكتشفة إلى المفعَّل، ناقص ما أطفأه المستخدم صراحةً. ويعود `true` فقط حين
     * تغيّرت المجموعة فعلًا، فلا تُكتب ولا تُزامَن ملفّات الرفيق بلا داعٍ في كل تعداد.
     *
     * والمصدر هو `enabledPackages` نفسه الذي تقرؤه الخدمة — لا مجموعة ثانية موازية.
     */
    fun enroll(context: Context, library: Set<String>): Boolean = runCatching {
        val p = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        val current = validGamePackages(p.getStringSet(KEY_ENABLED, emptySet())?.toSet().orEmpty())
        val disabled = validGamePackages(p.getStringSet(KEY_DISABLED, emptySet())?.toSet().orEmpty())
        val next = validGamePackages(library - disabled)
        if (next == current) {
            false
        } else {
            p.edit().putStringSet(KEY_ENABLED, next).commit()
        }
    }.getOrDefault(false)

    /** يُسقط حزمة أُزيلت من الجهاز من المجموعتين، فلا تبقى في تعداد ولا في إلغاء. */
    fun forget(context: Context, pkg: String): Boolean = runCatching {
        val p = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        val enabled = validGamePackages(p.getStringSet(KEY_ENABLED, emptySet())?.toSet().orEmpty()) - pkg
        val disabled = validGamePackages(p.getStringSet(KEY_DISABLED, emptySet())?.toSet().orEmpty()) - pkg
        p.edit()
            .putStringSet(KEY_ENABLED, enabled)
            .putStringSet(KEY_DISABLED, disabled)
            .commit()
    }.getOrDefault(false)

    fun saveSide(context: Context, side: PanelSide) {
        context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE).edit()
            .putString(KEY_SIDE, side.name).apply()
    }

    fun saveHandleSize(context: Context, size: HandleSize) {
        context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE).edit()
            .putString(KEY_HANDLE_SIZE, size.name).apply()
    }

    fun saveSensitivity(context: Context, sensitivity: PanelSensitivity) {
        context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE).edit()
            .putString(KEY_SENSITIVITY, sensitivity.name).apply()
    }

    fun saveLocked(context: Context, locked: Boolean) {
        context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE).edit()
            .putBoolean(KEY_LOCKED, locked).apply()
    }

    fun saveHaptics(context: Context, enabled: Boolean) {
        context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE).edit()
            .putBoolean(KEY_HAPTICS, enabled).apply()
    }

    /** يحفظ التصميم ويومئ الاختيار — فلا يعود المُنتقي يظهر أول فتح. */
    fun saveSkin(context: Context, skin: PanelSkin) {
        context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE).edit()
            .putString(KEY_SKIN, skin.name)
            .putBoolean(KEY_SKIN_CHOSEN, true)
            .apply()
    }

    /**
     * يعيد المقبض إلى أصله: الحافة والارتفاع والحجم والحساسية والقفل والاهتزاز. **لا يمسّ** الألعاب المُفعَّلة
     * ولا شريط التطبيقات السريعة: هذه بيانات المستخدم لا مظهر المقبض.
     */
    fun resetHandle(context: Context) {
        context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE).edit()
            .putString(KEY_SIDE, DEFAULT_SIDE.name)
            .remove(KEY_HANDLE_Y)
            .remove(KEY_HANDLE_SIZE)
            .remove(KEY_SENSITIVITY)
            .remove(KEY_LOCKED)
            .remove(KEY_HAPTICS)
            .apply()
    }

    fun saveHandleY(context: Context, fraction: Float) {
        context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE).edit()
            .putFloat(KEY_HANDLE_Y, fraction.coerceIn(0f, 1f)).apply()
    }

    /** التطبيقات التي ثبّتها المستخدم في الشريط بترتيبها؛ ما لا يبدو اسم حزمة يُسقَط. */
    fun shelfPicks(context: Context): List<String> = runCatching {
        val raw = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
            .getString(KEY_SHELF_PICKS, null).orEmpty()
        PanelShelfModel.picksSanitized(raw.split(','))
    }.getOrDefault(emptyList())

    fun savePicks(context: Context, picks: List<String>) {
        context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE).edit()
            .putString(KEY_SHELF_PICKS, PanelShelfModel.picksSanitized(picks).joinToString(","))
            .apply()
    }

    /** كم مرّة فُتح كل تطبيق من هذه اللوحة نفسها: هو ما يتعلّمه الترتيب الذكيّ. */
    fun shelfUses(context: Context): Map<String, Int> = runCatching {
        context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE).all
            .mapNotNull { (key, value) ->
                if (key.startsWith(USE_PREFIX) && value is Int) key.removePrefix(USE_PREFIX) to value else null
            }.toMap()
    }.getOrDefault(emptyMap())

    fun recordUse(context: Context, pkg: String) {
        val p = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        p.edit().putInt(USE_PREFIX + pkg, p.getInt(USE_PREFIX + pkg, 0) + 1).apply()
    }

    private fun <T> enumOr(raw: String?, values: List<T>, fallback: T): T where T : Enum<T> =
        values.firstOrNull { it.name == raw } ?: fallback
}
