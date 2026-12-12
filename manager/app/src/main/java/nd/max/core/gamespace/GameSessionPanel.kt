/* Copyright (C) 2026 Nader Magdy. All rights reserved. */
package nd.max.core.gamespace

import nd.max.core.platform.ForegroundAppResolver
import nd.max.core.platform.HudField

/**
 * لوحة الألعاب الجانبية — **القواعد وحدها، بلا أندرويد وبلا Compose**.
 *
 * ### ما هذا الملفّ ولماذا ليس في `ui/`
 *
 * سؤال اللوحة الجانبية ليس سؤالًا بصريًّا: «أيّ لعبة تُعرض لها اللوحة الآن؟»، و«متى تكون
 * مطويّة ومتى تُفتح؟»، و«أين تُوضع على حافة شاشة عرضية فيها شرائح نظام؟» — ثلاثة قرارات
 * تُخطئ في ثلاث حالات حقيقية (لا قراءة بعد · اللعبة ليست في المكتبة · تدوير الجهاز)، وكلّها
 * قابلة للقياس بلا شاشة. فوُضعت هنا لتُختبر وحدها كما تُختبر `GameLibrary` و`compareVisibility`،
 * وليبقى ملفّ الخدمة قيادةً لا منطقًا.
 *
 * ### والحدّ المعلن
 *
 * لا كتابة عتاد هنا ولا قراءته: هذا الملفّ يحسب **أيضًا** هل اللوحة تغطّي اللعبة ([coversGame])
 * لتُقال في الواجهة صراحةً، لا ليُبنى محرّك ثانٍ.
 */

/** ما تعرفه اللوحة عن اللعبة التي فوقها. */
sealed interface PanelSubject {

    /** اللعبة الحالية **وهي في المكتبة** — الحالة الوحيدة التي تُعرض فيها اللوحة. */
    data class Tracked(val packageName: String) : PanelSubject

    /**
     * التطبيق الأمامي صالح لكنّه **ليس** لعبة في المكتبة.
     *
     * وفُصل عن [NotAGame] لأنّ الإجراء مختلف: هنا نقول اسم التطبيق، وهناك نقول «لا قراءة بعد».
     */
    data class Other(val packageName: String) : PanelSubject

    /** لا قراءة مقروءة بعد (الخدمة بدأت للتوّ أو المصدر لم يجب). */
    data object Unknown : PanelSubject
}

/**
 * قرار المطابقة: اسم حزمة صالح ⟶ لعبة في المكتبة أو غيره، وغائب/غير صالح ⟶ [PanelSubject.Unknown].
 *
 * **والغائب ليس «غير لعبة»:** `FpsMonitorUtil.getForegroundPackage()` تُعيد `""` حين لا يجيب
 * المصدر، وقراءة `""` كـ«التطبيق الأمامي ليس لعبة» تُطوي اللوحة عن لعبة قائمة — وهو نفس عطب
 * `status_unknown` في طبقة البيانات بلون آخر. فما لم يُقَس لا يُحكم عليه.
 */
fun panelSubject(foreground: String?, library: Set<String>): PanelSubject = when {
    !ForegroundAppResolver.isPackageName(foreground) -> PanelSubject.Unknown
    foreground!! in library -> PanelSubject.Tracked(foreground)
    else -> PanelSubject.Other(foreground)
}

/**
 * حِزم **واجهة النظام** التي تظهر في نافذة التركيز بلا أن تكون «التطبيق الأمامي».
 *
 * `com.android.systemui` هو اسم الحزمة الذي يُطبع عند سحب ستارة الإشعارات أو ظهور إشعار عائم
 * أثناء اللعب (`mCurrentFocus=Window{… com.android.systemui/…}`)، و`android` هو نافذة حوارٍ
 * نظامية. وقراءتهما كتطبيقٍ أماميّ تُطوي لوحة اللعبة — وهو بلاغ المالك نفسه: «when i want to
 * see the notifications while playing a game» تختفي اللوحة.
 */
val SYSTEM_CHROME_PACKAGES: Set<String> = setOf("com.android.systemui", "android")

/**
 * هل نافذة التركيز تحكم على التطبيق فعلًا؟ اسم صالح **وليس حِزمة واجهة نظام**. وغير المقروء
 * أو حِزمة النظام لا تُبطل المقيم، فما لم يُقَس لا يُحكم به.
 */
fun panelFocusIsDecisive(focused: String?): Boolean =
    focused != null && ForegroundAppResolver.isPackageName(focused) && focused !in SYSTEM_CHROME_PACKAGES

/**
 * التطبيق الأمامي بعد مراجعة **نافذة التركيز**: قراءة `mResumedActivity` وحدها قد تُبقي اللعبة «مقيمة»
 * بعد مغادرتها (مهمّتها حيّة في الخلفية)، فيبقى مقبض اللوحة على الشاشة فوق الشاشة الرئيسية وفوق كل تطبيق.
 * ونافذة التركيز (`mCurrentFocus`/`mFocusedApp`) هي ما يُعرض فعلًا الآن.
 *
 * القاعدة: اسم صالح من نافذة التركيز **يُقدَّم** على المقيم؛ وغير مقروء (أو غير صالح الصيغة، أو حِزمة
 * واجهة نظام كستارة الإشعارات) لا يُبطل شيئًا فيبقى المقيم — فما لم يُقَس لا يُحكم به.
 */
fun preferFocusedPackage(resumed: String?, focused: String?): String? =
    if (panelFocusIsDecisive(focused)) focused else resumed

/**
 * المقدّمة عبر **حِزم واجهة النظام**: ستارة الإشعارات أو حوار نظامي يصبح التركيز/المقيم فيهما
 * (`com.android.systemui`) بلا أن يغادر المستخدم لعبته. تُعاد حينها آخر مقدّمة حاكمة معروفة
 * ([previous])، فلا تُقرأ واجهة النظام تطبيقًا أماميًّا وتُطوى اللوحة.
 *
 * وما سوى حِزم النظام يُعاد كما هو — ومنها `null` (شاشة مطفأة أو قراءة فاشلة): الفشل يبقى فشلًا
 * ولا يُستبدل بلعبة قديمة.
 */
fun panelForegroundIgnoringChrome(foreground: String?, previous: String?): String? =
    if (foreground != null && foreground in SYSTEM_CHROME_PACKAGES) previous else foreground

/**
 * المقدّمة بعد احتساب **ضيف النافذة العائمة** الذي فتحناه من اللوحة.
 *
 * إن كانت المقدّمة هي `guest` نفسه، واللعبة ما زالت في المكتبة، والسجلّ لم يتجاوز [FloatingGuestStore.TTL_MS]
 * ⇒ تُقرأ اللعبة هي المقدّمة، فتبقى اللوحة ولا يبدأ عدّ الخمول. وما عدا ذلك تُعاد المقدّمة كما هي:
 * ضيفٌ منتهٍ أو لعبةٌ أُزيلت أو تطبيقٌ لا علاقة له لا يتنكّر لعبة.
 */
fun panelForegroundKeepingGuest(
    foreground: String?,
    library: Set<String>,
    guest: FloatingGuest?,
    nowMs: Long,
): String? {
    if (guest == null || foreground != guest.guest) return foreground
    if (guest.game !in library) return foreground
    val age = nowMs - guest.atMs
    if (age !in 0..FloatingGuestStore.TTL_MS) return foreground
    return guest.game
}

/** حالات اللوحة الثلاث. ولا رابعة: كل ما ليس هذين مخفيّ. */
enum class GamePanelMode {
    /** لا شيء على الشاشة — اللعبة كاملة الرؤية. */
    Hidden,

    /**
     * مقبض رقيق ملتصق بالحافة: **لا يغطّي اللعبة** (سِتّةَ عشرَ dp على الحافة) ويفتح اللوحة بلمسة.
     *
     * **ولماذا مقبض لا لوحة مطويّة:** المطلوب «قائمة جانبية مثل REDMAGIC» لا تراكب يغطّي اللعب.
     * والمقبض هو أصغر تمثيل ممكن يبقى **قابلًا للفتح** بلا لوحة نظام ولا اختصار مفاتيح.
     */
    Handle,

    /** اللوحة مفتوحة — **وهي الحالة الوحيدة التي تشغل من مساحة اللعبة**. */
    Open
}

/** حافة الالتصاق. والاتجاه يُقرأ من التخطيط لا من اللغة وحدها. */
enum class PanelSide { Start, End }

/**
 * حالة اللوحة كما تصل الواجهة.
 *
 * @param enabled هل اللوحة مُفعَّلة لهذه اللعبة؟ (تفضيل لكل لعبة، لا مفتاح عامّ واحد)
 * @param openByUser هل فتحها المستخدم في هذه الجلسة؟ (يُصفَّر عند مغادرة اللعبة)
 * @param side الحافة الحالية — تبقى عبر الطيّ فلا تقفز اللوحة من جانب إلى آخر.
 * @param dismissed أُغلقت اللوحة من داخلها في هذه الجلسة فقط. تعود مع اللعبة التالية، ولا تُوقف الخدمة.
 */
data class GamePanelState(
    val mode: GamePanelMode = GamePanelMode.Hidden,
    val subject: PanelSubject = PanelSubject.Unknown,
    val enabled: Boolean = false,
    val openByUser: Boolean = false,
    val side: PanelSide = PanelSide.End,
    val dismissed: Boolean = false
) {
    /** هل يُرسم شيء أصلًا؟ */
    val visible: Boolean get() = mode != GamePanelMode.Hidden

    /**
     * هل تشغل اللوحة من مساحة اللعبة الآن؟ — **يُقال في الواجهة صراحةً** («لا تغطّي اللعبة»
     * مقابل «اللوحة مفتوحة») بدل أن يُدَّعى أن التراكب لا يغطّي أبدًا.
     */
    val coversGame: Boolean get() = mode == GamePanelMode.Open

    /** تُفتح اللوحة فقط للعبة مُفعَّلة ومُتابَعة؛ وما عدا ذلك مقبض أو لا شيء. */
    val canOpen: Boolean get() = enabled && subject is PanelSubject.Tracked
}

/**
 * الدالّة الوحيدة التي تُنتج الحالة من الوقائع — كل تغيير يمرّ من هنا.
 *
 * **والقاعدة التي تحكمها:** مفعَّل + لعبة في المكتبة ⟹ **مقبض على الأقلّ**؛ فمن فعّل اللوحة
 * لا يُترك بلا أثر يفتحه (وهو العطب الذي يجعل «الميزة مفعَّلة ولا أراها»). وما عدا ذلك ⟹ مخفيّ.
 *
 * **والفتح لا يُحفظ:** [openByUser] حالة جلسة، فمغادرة اللعبة تُعيدها إلى المقبض — وإلّا فُتحت
 * اللوحة تلقائيًّا فوق أوّل لعبة تُشغَّل بعد ساعة.
 *
 * **والإغلاق لا يُعطّل اللعبة:** `dismissed` يُخفي اللوحة لبقية الجلسة فقط، و`enabled` يبقى كما هو فتعود عند اللعبة التالية.
 * وإعادته إلى `false` عند مغادرة اللعبة قرار الخدمة لا هذه الدالّة.
 */
fun reconcileGamePanel(
    state: GamePanelState,
    subject: PanelSubject,
    enabled: Boolean,
    openByUser: Boolean,
    dismissed: Boolean = false
): GamePanelState {
    val tracked = subject is PanelSubject.Tracked
    val mode = when {
        !enabled || !tracked || dismissed -> GamePanelMode.Hidden
        openByUser -> GamePanelMode.Open
        else -> GamePanelMode.Handle
    }
    return state.copy(mode = mode, subject = subject, enabled = enabled, openByUser = openByUser, dismissed = dismissed)
}

/** موضع اللوحة بالبكسل بعد تطبيق الشرائح وحدود الشاشة. */
data class PanelPlacement(val x: Int, val y: Int)

/**
 * موضع اللوحة على الحافة: **ملتصقة تمامًا** بها، ومحترمةً شرائح النظام، وباقيةً داخل الشاشة.
 *
 * **والعطب الذي تمنعه:** على شاشة عرضية فيها شريحة حالة وشريحة تنقّل، الالتصاق عند `y = 0`
 * يضع رأس اللوحة **تحت شريحة الحالة** فيصير أوّل زرّ غير قابل للمس. وهذا يُقاس بلا جهاز.
 *
 * والحدّ الأدنى محفوظ: لو ضاقت الشاشة عن اللوحة تُقصّ إلى ما تبقّى بدل أن تُخرج خارجها.
 *
 * **والشرائح تُطبَّق بعد القياس لا قبله:** لو حُسب الارتفاع المتاح أوّلًا ثم طُلب من المحتوى أن
 * يسكن فيه، لبقي ارتفاع اللوحة محسوبًا قبل أن يُعرف. فتُطبَّق `insetTop` على `y` الناتج، وتُحصر
 * النتيجة بين `insetTop` و`screenHeight - insetBottom` — وهذا هو مسار الشاشة الضيّقة الذي كانت
 * `coerceAtLeast(insetTop)` وحدها تُفلته (شاشة ٢٠٠px وشريحة سفلية ٤٨ ⟹ `y = 52`، أي أسفل
 * الشاشة).
 */
fun panelPlacement(
    screenWidth: Int,
    screenHeight: Int,
    panelWidth: Int,
    panelHeight: Int,
    insetTop: Int,
    insetBottom: Int,
    side: PanelSide
): PanelPlacement {
    val width = panelWidth.coerceIn(0, screenWidth.coerceAtLeast(0))
    val x = if (side == PanelSide.End) (screenWidth - width).coerceAtLeast(0) else 0
    val maxY = (screenHeight - insetBottom - panelHeight).coerceAtLeast(insetTop)
    val y = (insetTop + (screenHeight - panelHeight) / 2).coerceIn(insetTop, maxY)
    return PanelPlacement(x = x, y = y)
}

/**
 * هل **لعبة مُفعَّلة أمامية الآن؟** سؤال عن اللحظة لا عن العمر.
 *
 * منذ تكملة ٢٧٢ **لا تُوقف الخدمة نفسها** ما دامت هناك لعبة مُفعَّلة ([panelServiceLifetime])، فهذا
 * السؤال يحدّد شيئين فقط: فاصل الاستطلاع ([panelPollDelayMs])، وهل تعمل قراءة الأداء للّوحة. وقبل
 * اللعبة لا قراءة أداء ولا رسم، فلا يُكلَّف الجهاز شيئًا لا يُرى.
 *
 * **والمقارنة على اسم صالح فقط:** قراءة غير مقروءة ليست دليلًا على أن اللعبة غادرت.
 */
fun panelServiceNeeded(enabledPackages: Set<String>, foreground: String?): Boolean =
    ForegroundAppResolver.isPackageName(foreground) && foreground in enabledPackages

/** فاصل الاستطلاع الحيّ: أسرع ما تكون لعبة مُفعَّلة أمامية، وأبطأ حين لا تكون. */
const val PANEL_ACTIVE_POLL_MS: Long = 1_500L
const val PANEL_IDLE_POLL_MS: Long = 2_000L
const val PANEL_SCREEN_OFF_POLL_MS: Long = 10_000L

/**
 * فاصل الاستطلاع والوحة **مفتوحة**: اللوحة تغطّي اللعبة، فخروجها منها يُطوى خلال ثانية لا بعد ثانيتين.
 * يُدفع ثمنه ما دامت اللوحة مفتوحة فقط، ويعود إلى [PANEL_IDLE_POLL_MS] فور المغادرة.
 */
const val PANEL_OPEN_POLL_MS: Long = 1_000L

/**
 * الإيقاع الخامل **وتوفير البطارية مُفعَّل** — ثماني ثوانٍ.
 *
 * **المقيس الذي أوجبه:** الاستطلاع ليس `stat`؛ كل دورة تسأل النظام عن المقدّمة بصدفة
 * (`FpsMonitorUtil`: `dumpsys activity activities` وهو أثقل تفريغ في النظام). فثانيتان خاملة
 * معناها **١٨٠٠ صدفة في الساعة** بلا لعبة في المقدّمة. وتوفير البطارية يعني: كشف فتح اللعبة
 * يتأخّر ثوانيَ معدودة، وهو ثمن مقبول مقابل إسكات المسار الأثقل.
 */
const val PANEL_IDLE_POWER_SAVE_POLL_MS: Long = 8_000L

/** والوحة مفتوحة في توفير البطارية: ثانيتان — لا تُجمَّد أمام المستخدم. */
const val PANEL_OPEN_POWER_SAVE_POLL_MS: Long = 2_000L

/**
 * كم ينتظر الاستطلاع التالي.
 *
 * **ولماذا يبطؤ حين لا لعبة:** الخدمة تبقى على الجهاز ما دامت هناك لعبة مُفعَّلة، وكل استطلاع يسأل
 * النظام عن المقدّمة بصدفة. فالخمول كل ثانيتين (وهو السقف نفسه الذي يلتزم به `AppMonitor` في قراءته
 * بالصدفة)، والشاشة المطفأة لا تُستطلع أصلًا، لأنه لا لعبة تُلعب والشاشة مطفأة.
 *
 * @param powerSave وضع توفير البطارية في النظام — يُبطئ الخمول وحده، **لا** لحظة اللعب.
 */
fun panelPollDelayMs(
    interactive: Boolean,
    gameInFront: Boolean,
    cockpitOpen: Boolean = false,
    powerSave: Boolean = false,
): Long = when {
    !interactive -> PANEL_SCREEN_OFF_POLL_MS
    cockpitOpen -> if (powerSave) PANEL_OPEN_POWER_SAVE_POLL_MS else PANEL_OPEN_POLL_MS
    gameInFront -> PANEL_ACTIVE_POLL_MS
    powerSave -> PANEL_IDLE_POWER_SAVE_POLL_MS
    else -> PANEL_IDLE_POLL_MS
}

/**
 * كم يمرّ بين سؤاليْن عن التطبيق المقدّمة — **منفصل عن إيقاع الحالة**.
 *
 * **العطب المقيس:** `poll()` كان يسأل النظام عن المقدّمة **في كل دورة**، فصار الإيقاع الخامل
 * (٢ ث) هو إيقاع السؤال نفسه. والجواب لا يلزم إلا لمعرفة «هل فُتحت لعبة؟»؛ وقيمة أخيرة معروفة
 * تكفي بين سؤاليْن لأن كل ما يُبنى عليها (`panelStep`) لا يتغيّر بغير تبديل المقدّمة.
 *
 * والقيم: لحظة اللعب تُبقى على إيقاع الاستطلاع نفسه (‏١٫٥ ث)، والخمول ثماني ثوانٍ، وتوفير
 * البطارية عشرين، والشاشة المطفأة لا سؤال أصلًا (`Long.MAX_VALUE`).
 */
fun panelForegroundProbeMs(
    interactive: Boolean,
    gameInFront: Boolean,
    powerSave: Boolean = false,
): Long = when {
    !interactive -> Long.MAX_VALUE
    gameInFront -> PANEL_ACTIVE_POLL_MS
    powerSave -> 20_000L
    else -> 8_000L
}

/** خيارات معدّل التحديث المعروضة في اللوحة، بالهرتز. */
val PANEL_REFRESH_CHOICES: List<Int> = listOf(60, 90, 120)

/**
 * الحلقة التالية في معدّل التحديث: 60 ⟶ 90 ⟶ 120 ⟶ **الافتراضي** ⟶ 60…
 *
 * **و`null` تعني «بلا فرض»:** الوضع الأخير في الحلقة ليس رقمًا بل **إزالة الفرض** ليختار
 * النظام من جديد. وهذا الفرق هو الذي يمنع تسمية الرجوع إلى الافتراضيّ «٦٠Hz» — وهو ما كان
 * يُثبّت الجهاز على ٦٠ ظنًّا أنّه أرجعه.
 *
 * وما لا يُعرف يُبدأ من أوّله: قيمة حالية غائبة أو غير مدرجة ⟹ أوّل خيار، لا رقم مخترع.
 */
fun nextRefreshRate(current: Int?, choices: List<Int> = PANEL_REFRESH_CHOICES): Int? {
    if (choices.isEmpty()) return null
    val index = choices.indexOf(current)
    if (index < 0) return choices.first()
    return if (index == choices.lastIndex) null else choices[index + 1]
}

/** ما تعرضه اللوحة من أدوات. ولا يُعرض زرّ لا يُعرف ما يفعله. */
enum class GamePanelTile {
    /** معدّل التحديث — يُرسَل إلى مالكه القائم (`RefreshRateReceiver`)، ولا يُكتب من هنا. */
    RefreshRate,

    /** عدم الإزعاج — يُقرأ حاله ويُحرَّر في `App Settings` لأنّ أثره عالميّ ومالكه هناك. */
    DoNotDisturb,

    /** تسجيل الجلسة — الحائز القائم `HudRecorder`. */
    RecordSession,

    /** التقاط الشاشة — **غير مُنفَّذ بعد**، ويُعرض بهذه الحالة لا كزرّ يعمل. */
    Capture
}

/**
 * حالة أداة: تُعرض، أو تُعرض مع سبب، أو تُعرض بلا تنفيذ.
 *
 * **وهذا هو نصّ ADR-08:** المقابض المطفأة تُعلن سببها بدل أن تُخفى أو تدّعي عملًا. وأداة
 * التقاط الشاشة تُعلن «غير متاحة بعد» لأنّ التزام الصمت عنها يعني زرًّا يبدو معطوبًا.
 */
enum class GamePanelTileState { Ready, ControlledElsewhere, NotAvailableYet }

fun gamePanelTileState(tile: GamePanelTile): GamePanelTileState = when (tile) {
    GamePanelTile.RefreshRate -> GamePanelTileState.Ready
    GamePanelTile.RecordSession -> GamePanelTileState.Ready
    GamePanelTile.DoNotDisturb -> GamePanelTileState.ControlledElsewhere
    GamePanelTile.Capture -> GamePanelTileState.NotAvailableYet
}

/** قرار عمر الخدمة بعد كل استطلاع. */
enum class PanelLifetime { Continue, Stop }

/**
 * كم يلزم من مقدّمة **مقروءة** غير لعبة قبل أن تُوقف الخدمة في وضع الجذر.
 *
 * خمس ثوانٍ: أطول من تبديل تطبيق عابر، وأقصر من أن يبقى إشعار الخمول دقيقة كاملة. ولا يبدأ
 * العدّ إلّا على `PanelSubject.Other`؛ قراءة مجهولة أو شاشة مطفأة ليست دليل خمول.
 */
const val PANEL_IDLE_STOP_GRACE_MS: Long = 5_000L

/**
 * متى تُوقف الخدمة نفسها. **وهذا القرار تغيّر مرّتين بطلب المالك:** أولًا «يعمل دائمًا» (تكملة ٢٧٢)
 * لأنّ الإيقاف عند مغادرة اللعبة لم يكن يعيدها شيء، ثمّ «لا داعي لظهور هذا الاشعار» بعد أن صار
 * الإشعار الدائم يظهر فوق كل تطبيق. فالقاعدة الآن:
 *
 * 1. لا لعبة مُفعَّلة ⟹ **توقّف** (إلّا إذا أبقاها التصويب وحده، وهذا يُحسم في الخدمة).
 * 2. لعبة من المكتبة أمامية ⟹ **استمرّ**: اللوحة/العلامة/الستارة تُرسم فوقها.
 * 3. لعبة مُفعَّلة، ولا لعبة أمامية، والرفيق الجذريّ يستطيع إعادة التشغيل عند فتح اللعبة
 *    (`canRearm`)، ومرّت مهلة التأكيد على مقدّمة مقروءة غير لعبة (`idleConfirmed`) ⟹ **توقّف**.
 * 4. غير ذلك ⟹ **استمرّ**: بلا جذر لا شيء يعيد التشغيل، وقراءة مجهولة أو شاشة مطفأة ليست دليل خمول.
 *
 * والمستخدم يملك النهاية دائمًا: تعطيل آخر لعبة في الردهة، أو زرّ الإيقاف في الإشعار.
 */
fun panelServiceLifetime(
    enabledPackages: Set<String>,
    gameInFront: Boolean = false,
    canRearm: Boolean = false,
    idleConfirmed: Boolean = false,
): PanelLifetime = when {
    enabledPackages.isEmpty() -> PanelLifetime.Stop
    gameInFront -> PanelLifetime.Continue
    canRearm && idleConfirmed -> PanelLifetime.Stop
    else -> PanelLifetime.Continue
}

/** ما تقرّره خطوة استطلاع واحدة، مُحسوبًا هنا بلا أندرويد: الحالة، وبقاء الخدمة، وتشغيل القارئ، والفاصل. */
data class PanelStep(
    val state: GamePanelState,
    val lifetime: PanelLifetime,
    val samplerWanted: Boolean,
    val nextDelayMs: Long
)

/**
 * خطوة استطلاع واحدة من الحالة السابقة ومعطيات هذه اللحظة.
 *
 * ### لماذا في هذا الملف
 *
 * الخدمة تقرأ النظام والعتاد، وهذه الدالّة تقرّر **ماذا يحدث بعد القراءة**: متى تبقى الخدمة، ومتى تُطوى اللوحة،
 * ومتى يعمل القارئ، وكم ينتظر الاستطلاع التالي. فصار كل ما يراه المستخدم من اللوحة قابلًا للاختبار بالتشغيل،
 * لا بالقراءة وحدها، وهذا هو سبب وجود هذا الملف أصلًا («القواعد وحدها، بلا أندرويد»).
 *
 * `sameGame` هنا هو السطر نفسه الذي كانت الخدمة تحسبه: الفتح والإغلاق لا ينتقلان إلى لعبة أخرى. وقراءة مفقودة
 * تُصفّر الفتح، وهذا يُخالف ما يصفه اختبار `anUnreadableSample…` (فرق قائم قبل هذه الخطوة، لم يُغيَّر هنا).
 */
fun panelStep(
    previous: GamePanelState,
    enabledPackages: Set<String>,
    side: PanelSide,
    interactive: Boolean,
    foreground: String?,
    library: Set<String>,
    powerSave: Boolean = false,
    canRearm: Boolean = false,
    idleConfirmed: Boolean = false,
): PanelStep {
    val subject = if (interactive) panelSubject(foreground, library) else PanelSubject.Unknown
    val sameGame = subject is PanelSubject.Tracked && previous.subject == subject
    val enabled = subject is PanelSubject.Tracked && subject.packageName in enabledPackages
    val next = reconcileGamePanel(
        state = previous,
        subject = subject,
        enabled = enabled,
        openByUser = sameGame && previous.openByUser,
        dismissed = sameGame && previous.dismissed
    ).copy(side = side)
    return PanelStep(
        state = next,
        lifetime = panelServiceLifetime(
            enabledPackages = enabledPackages,
            gameInFront = subject is PanelSubject.Tracked,
            canRearm = canRearm,
            idleConfirmed = idleConfirmed,
        ),
        samplerWanted = next.mode != GamePanelMode.Hidden,
        nextDelayMs = panelPollDelayMs(
            interactive = interactive,
            gameInFront = panelServiceNeeded(enabledPackages, foreground),
            cockpitOpen = next.mode == GamePanelMode.Open,
            powerSave = powerSave,
        )
    )
}

/**
 * حقول القارئ الواحد (`HudSampler`) بحسب ما يُرسم من اللوحة **فعلًا**.
 *
 * ### العطب المقيس الذي وُلدت منه
 *
 * كان القارئ يبدأ بكل الحقول (`HudField.entries.toSet()`) في كل مرة، ويبقى كذلك في وضع
 * **المقبض المطويّ** أيضًا — لأن `samplerWanted` صحيح ما دامت اللوحة غير مخفيّة. والمستهلك
 * الوحيد في ذلك الوضع هو توهّج المقبض عند الحرارة (`reading?.heat` في `GamePanelSurface`).
 * فكانت اللعبة تُقاس كل ثانية بقراءات لا يقرأها أحد: إطارات وتقطيع من `gfxinfo`، ومعالج
 * من `/proc/stat`، وذاكرة، وقدرة، وشبكة، وتردّدات CPU/GPU/DDR، ومُصيِّر من خريطة ذاكرة
 * اللعبة — كلها على خيط القراءة أثناء اللعب نفسه. والحدّ الأعمّ: كل قراءة زائدة تنافس اللعبة
 * على المعالج والـI/O، وهذا ضدّ السلاسة المطلوبة.
 *
 * ### القاعدة
 *
 * - **مقبض مطويّ بلا تسجيل:** حرارة البطارية وحدها، وهي المدخل الوحيد لتوهّج المقبض.
 * - **لوحة مفتوحة:** كل الحقول، لأنها هي التي تعرضها.
 * - **تسجيل جارٍ:** كل الحقول في كل وضع، لأن [nd.max.core.platform.HudRecorder] يقيّد القراءة
 *   كاملة في جلسة اللعب؛ ولو اقتُصرت على الحرارة لبقي سجلّ الجلسة ناقصًا بلا إعلان.
 *
 * والمجموعتان ثابتتان مُعاد استعمالهما، فلا تُبنى مجموعة جديدة كل عيّنة (كانت `entries.toSet()`
 * تُبنى **كل ثانية**).
 */
fun samplerFieldsFor(mode: GamePanelMode, recording: Boolean): Set<HudField> =
    if (recording || mode == GamePanelMode.Open) ALL_PANEL_HUD_FIELDS else FOLDED_PANEL_HUD_FIELDS

private val ALL_PANEL_HUD_FIELDS: Set<HudField> = HudField.entries.toSet()
private val FOLDED_PANEL_HUD_FIELDS: Set<HudField> = setOf(HudField.Heat)

/** الإغلاق من داخل اللوحة: تُطوى لبقية **هذه** الجلسة، واللعبة تبقى مُفعَّلة. */
fun dismissGamePanel(state: GamePanelState): GamePanelState =
    state.copy(mode = GamePanelMode.Hidden, openByUser = false, dismissed = true)

/** عمر المكتبة المقروءة قبل إعادة القراءة. عشر دقائق تكفي، فالتثبيت الجديد يُرى في وقت معقول. */
const val PANEL_LIBRARY_TTL_MS: Long = 10 * 60_000L

/**
 * هل تُعاد قراءة المكتبة؟ نعم حين تتغيّر الألعاب المُفعَّلة، أو حين تتقادم القراءة، لأن الخدمة تعيش طويلًا الآن،
 * وتثبيت لعبة جديدة بعد بدء الخدمة لا يُرى إلا بقراءة جديدة.
 */
fun panelLibraryStale(loadedFor: Set<String>, enabled: Set<String>, ageMs: Long): Boolean =
    enabled != loadedFor || ageMs >= PANEL_LIBRARY_TTL_MS
