/* Copyright (C) 2026 Nader Magdy. All rights reserved. */
package nd.max.ui.subscreens

import android.text.format.Formatter
import android.util.LruCache
import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.background
import androidx.compose.foundation.focusable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.displayCutoutPadding
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.pager.PagerDefaults
import androidx.compose.foundation.pager.VerticalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Apps
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.History
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.State
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.produceState
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.input.key.Key
import androidx.compose.ui.input.key.KeyEventType
import androidx.compose.ui.input.key.isCtrlPressed
import androidx.compose.ui.input.key.key
import androidx.compose.ui.input.key.onKeyEvent
import androidx.compose.ui.input.key.type
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import kotlin.math.abs
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.drop
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import nd.max.AppMonitorLogger
import nd.max.R
import nd.max.core.gamespace.GameApp
import nd.max.core.gamespace.GameLibraryAccess
import nd.max.core.gamespace.GameLobbyMeta
import nd.max.core.gamespace.GameLobbyMetaReader
import nd.max.core.gamespace.GamePanelEnrollment
import nd.max.core.gamespace.GamePlayStats
import nd.max.core.gamespace.LobbyCue
import nd.max.core.gamespace.LobbyOrder
import nd.max.core.gamespace.LobbyPrefs
import nd.max.core.gamespace.LobbyPrefsState
import nd.max.core.gamespace.LobbySort
import nd.max.core.gamespace.PanelOverlayGate
import nd.max.core.gamespace.PlaySession
import nd.max.core.gamespace.PlaySessionLedger
import nd.max.core.gamespace.PlaySessionStore
import nd.max.core.platform.GameSessionStore
import nd.max.core.platform.StoredGameSession
import nd.max.core.platform.sessionInsight
import nd.max.core.gamespace.SidePanelArmedStore
import nd.max.core.gamespace.gameLibrary
import nd.max.core.platform.ForegroundAppResolver
import nd.max.service.GamePanelService
import nd.max.ui.component.rememberLobbyIcon
import nd.max.ui.component.LobbyEntrance
import nd.max.ui.component.LobbyKeepScreenOn
import nd.max.ui.component.LobbyNotice
import nd.max.ui.component.LobbyRoundButton
import nd.max.ui.component.LobbySnapSpring
import nd.max.ui.component.LobbyStatusCapsule
import nd.max.ui.component.LobbyWindowEffect
import nd.max.ui.component.LocalLobbySounds
import nd.max.ui.component.lobbyIntro
import nd.max.ui.component.lobbyLoop
import nd.max.ui.component.rememberLobbyAnimationsEnabled
import nd.max.ui.component.rememberLobbyBattery
import nd.max.ui.component.rememberLobbyClock
import nd.max.ui.component.rememberLobbyIntro
import nd.max.ui.component.rememberLobbyMemory
import nd.max.ui.component.rememberLobbySounds
import nd.max.ui.component.rememberLobbyTone
import nd.max.ui.design.MaxDuration
import nd.max.ui.design.MaxSize
import nd.max.ui.design.MaxSpace
import nd.max.ui.gamespace.CommandPalette
import nd.max.ui.gamespace.GameSpaceSkin
import nd.max.ui.gamespace.LobbyBackdrop
import nd.max.ui.gamespace.NexusPage
import nd.max.ui.gamespace.NexusState
import nd.max.ui.gamespace.ReadyGap
import nd.max.ui.gamespace.PaletteAction
import nd.max.ui.gamespace.PaletteActionId
import nd.max.ui.gamespace.PaletteCopy
import nd.max.ui.gamespace.PaletteGame
import nd.max.ui.navigation.MaxDestination
import nd.max.ui.navigation.openAppSettings
import nd.max.ui.theme.DisplayFontFamily
import nd.max.ui.util.AppConfig
import nd.max.ui.util.GamePanelPrefs
import nd.max.ui.util.OverlayPermission
import nd.max.ui.util.customizedFieldCount
import nd.max.ui.viewmodel.AppSettingsViewModel
import nd.max.ui.viewmodel.GameSpaceViewModel

internal val TopBarHeight = 56.dp

/** تحت هذا الارتفاع (هاتف عرضيّ) تُعرض لوحة القراءات بلا هامش توضيحيّ. */
private val StageCompactHeight = 420.dp

/** من هذا العرض تُثبَّت أعمدة الإطار (شريط الأقسام + لوحة القراءات) حول المسرح. */
private val GameSpaceWideStage = 720.dp

/** عرض عمود اللوحة — ٣٠٠dp ≈ ٢٣٪ من ١٢٨٠dp كما في اللقطة. */
private val GameSpaceBoardWidth = 300.dp

/* كبسولة الحالة في شريط الأقسام تظهر حين يتّسع العرض لها بجوار العنوان والأزرار. */
private const val SectionCapsuleWidthDp = 900

/** عمود المعلومات والحلقة القديمة يوجّهان إضاءة الخلفية؛ المركز بينهما. */

/** وميض الإطلاق: شدّة اللون، وتكبير الشاشة وتلاشيها أثناء الغوص. */
private const val LAUNCH_ALPHA = 0.60f
private const val DIVE_ZOOM = 0.05f
private const val DIVE_FADE = 0.35f

/** انتقال المسرح ⇄ مركز التحكم: تلاشٍ فقط. لا ميل ولا تصغير — حركة الصفحة ليست زخرفة. */
private const val ROOT_FADE = 0.85f

/** سرعة مسحة الانتقال بين الصفحتين: أسرع صعودًا إلى مركز التحكّم، وأبطأ نزولًا إلى المسرح. */
private const val SWISH_UP_RATE = 1.15f
private const val SWISH_DOWN_RATE = 0.85f

private val metaCache = LruCache<String, GameLobbyMeta>(64)

/**
 * مساحة الألعاب: مُصفِّح رأسيّ واحد — **الرئيسية** (لعبة واحدة كبيرة، جاهزيتها، والإطلاق، كلّها في شاشة
 * واحدة) ثم صفحة لكل قسم (المكتبة، الأداء، الأدوات، المزايا، ملف اللعبة، الإعدادات) بترتيب الشريط
 * الجانبيّ. الشريط ثابت فوق الصفحات (أفقيًّا) أو سفليّ (عموديًّا)، والسحب الرأسيّ ولمسه يصلان إلى الصفحة نفسها.
 *
 *  - الخلفية حقل بازلتيّ ساكن واحد؛ لا مسرح متحرّك ولا جسيمات خلف واجهة ساكنة.
 *  - الانتقال بين الصفحتين تلاشٍ بسيط يتبع الإصبع (VerticalPager)، والتبويبات العلويّة تنزلق معه.
 *  - من الريموت: ↓ أو R1 للصفحة التالية، L1 للسابقة، الرجوع يعيد «الرئيسية»، و←/→ يبدّلان اللعبة.
 *
 * ### الدخول السينمائيّ والأصوات (بطلب المالك ٢٠٢٦-١٠-٢١)
 *
 *  - عند فتح اللوبي يعلوه دخول قصير (~٣٫٤ث): اندفاع ضوئيّ ← وميض ← شعار ← تلاشٍ، وتنساب عناصر
 *    اللوبي بعده. يُتخطّى بلمسة أو رجوع أو أي زرّ ريموت، ويُلغى إن كان أنيميشن النظام مُطفأً أو
 *    أُوقف مفتاحه في «خيارات اللوبي». (الخطّ الزمنيّ في `LobbyEntranceTimeline`، والرسم في `LobbyEntrance`.)
 *  - أصوات للنقر (`Tap`) وعبور البطاقات (`Tick`) والانتقال بين الصفحتين (`Swish`) والمفاتيح (`On`/`Off`)
 *    و«ابدأ» (`Start`) والدخول (`Intro`)، عبر `LocalLobbySounds` فلا يعرف المكوّن غير `cue`. مفتاحها
 *    «أصوات اللوبي»، وتعمل بمستوى الوسائط.
 *
 * ### حدود لم تتغيّر
 *
 * - لا كتابة عتاد من هذه الشاشة (ADR-11): التشغيل بـ`GameLibraryAccess.launch`، والإعدادات
 *   بـ`AppSettingsViewModel.updateSetting`، ومفتاح اللوحة بـ`GamePanelPrefs` وخدمتها.
 * - لا أرقام مختلقة (ADR-07): كبسولة الحالة تعرض قراءات النظام وما لم يُقرأ «—»، والبطاقة تعرض حجم
 *   الحزمة وعمر التثبيت المقروءين فعلًا.
 * - خيارات اللوبي الجديدة تفضيلات عرض محلّية (`LobbyPrefs`) لا تلمس الجهاز.
 * - لا أصول منقولة: كل رسم بالكود، والصور أيقونات التطبيقات المثبَّتة.
 *
 * **غير مُتحقَّق على جهاز:** القفل العرضي وإخفاء الأشرطة وقصّ الكاميرا، وإشارة ميل الشرائح ورفع
 * الصفحة في RTL، وسلاسة ٦٠fps أثناء السحب، وعتبة الانتقال الرأسيّ، وتزامن صوت الدخول مع الوميض،
 * وزمن استجابة النقر الصوتيّ، وسلاسة الدخول على الأجهزة الضعيفة.
 */
@Composable
fun GameLobbyScreen(
    navController: NavController,
    viewModel: GameSpaceViewModel = hiltViewModel(),
    settingsViewModel: AppSettingsViewModel = viewModel()
) {
    val context = LocalContext.current
    val haptic = LocalHapticFeedback.current
    val scope = rememberCoroutineScope()

    // اختيار مظهر Game Turbo داخل مساحة الألعاب وحدها (أمر المالك ٢٠٢٦-١١-٢٠): لا يظهر على
    // الشاشة الرئيسية. أول فتح بعد التثبيت يعرضه هنا، ويُعاد فتحه من «أدوات ← اللوحة» في اللوبي.
    nd.max.ui.component.GameTurboStyleHost(enabled = true)

    // صلاحية التراكب تُقرأ عند كل عودة إلى الشاشة لا مرة واحدة: المنح يقع في إعدادات النظام
    // خارج التطبيق، وقراءة واحدة كانت تُبقي البند ظاهرًا بعد المنح أو تُخفيه قبل تحقّقه.
    var overlayGranted by remember { mutableStateOf(OverlayPermission.granted(context)) }
    // سجلّ اللعب يُعاد قراءته عند كل عودة إلى الشاشة، لا مرة واحدة: الجلسة تُكتب واللوبي في الخلفية.
    var statsRevision by remember { mutableIntStateOf(0) }
    val lifecycleOwner = LocalLifecycleOwner.current
    DisposableEffect(lifecycleOwner) {
        val observer = LifecycleEventObserver { _, event ->
            if (event == Lifecycle.Event.ON_RESUME) {
                val granted = OverlayPermission.granted(context)
                overlayGranted = granted
                statsRevision += 1
                // بعد المنح لا ننتظر إعادة الإقلاع: تُطابَق الخدمة فتُثبّت اللوحة إن كانت لعبة مفعّلة.
                if (granted && GamePanelPrefs.load(context).enabledPackages.isNotEmpty()) {
                    GamePanelService.reconcile(context)
                }
            }
        }
        lifecycleOwner.lifecycle.addObserver(observer)
        onDispose { lifecycleOwner.lifecycle.removeObserver(observer) }
    }

    var lobbyPrefs by remember { mutableStateOf(LobbyPrefs.load(context)) }
    // دالّة تحوّل الخيارات الحاليّة إلى الجديدة وتحفظها؛ تقرأ الحالة لحظة النداء فلا تضيع تغييرات متتابعة.
    val updatePrefs: ((LobbyPrefsState) -> LobbyPrefsState) -> Unit = { change ->
        val next = change(lobbyPrefs)
        lobbyPrefs = next
        LobbyPrefs.save(context, next)
    }
    LobbyWindowEffect()
    LobbyKeepScreenOn(lobbyPrefs.keepScreenOn)
    val sounds = rememberLobbySounds(lobbyPrefs.sounds)

    val library by viewModel.library.collectAsStateWithLifecycle()
    var playStats by remember { mutableStateOf<Map<String, GamePlayStats>>(emptyMap()) }
    // السجلّ الخام يُقرأ مرّة ويُشتقّ منه الملخّص: Nexus يحتاج الجلسات نفسها لسلسلة الأيام،
    // فلا نقرأ الملفّ مرّتين ولا نبني مصدر حقيقة ثانيًا.
    var sessions by remember { mutableStateOf<List<PlaySession>>(emptyList()) }
    LaunchedEffect(library, statsRevision) {
        val read = withContext(Dispatchers.IO) { PlaySessionStore.read(context) }
        sessions = read
        playStats = withContext(Dispatchers.Default) { PlaySessionLedger.stats(read) }
    }
    // حكم آخر جلسة يحتاج السجلّ الغنيّ (`StoredGameSession`)، لا سجلّ وقت اللعب: ملفّان مختلفان
    // وغرضان مختلفان، وكلٌّ يُقرأ مرّة عند العودة كما يُقرأ سجلّ الوقت.
    var storedSessions by remember { mutableStateOf<List<StoredGameSession>>(emptyList()) }
    LaunchedEffect(statsRevision) {
        storedSessions = withContext(Dispatchers.IO) { GameSessionStore.load(context) }
    }
    var selected by rememberSaveable {
        mutableStateOf<String?>(lobbyPrefs.lastPackage.takeIf { lobbyPrefs.resumeLast })
    }
    var favoritesOnly by rememberSaveable { mutableStateOf(false) }
    var exploreOpen by rememberSaveable { mutableStateOf(false) }
    var paletteOpen by rememberSaveable { mutableStateOf(false) }
    var section by rememberSaveable { mutableStateOf(LobbySection.Game) }
    var launchFailed by remember { mutableStateOf(false) }
    /** فشل تثبيت قائمة اللوحة الجانبية (المخزن أو ملفّ الرفيق الجذري) — يُعرض ولا يُخفى. */
    var panelArmFailed by remember { mutableStateOf(false) }
    var panelRevision by remember { mutableIntStateOf(0) }
    val panelPrefs = remember(panelRevision) { GamePanelPrefs.load(context) }

    val allGames = remember(library) { gameLibrary(library.apps, library.manual, library.excluded) }
    // **التسليح التلقائي عند فتح الشاشة**: المكتبة محسوبة هنا أصلًا، فتُسلَّح كل لعبة مكتشفة
    // قبل أن يفتحها المستخدم من مشغّل خارجي. و`enroll` لا يكتب إن لم يتغيّر شيء، فلا وميض
    // ولا كتابة في كل دخول. والخدمة تُستشار فقط عند تغيير حقيقي.
    LaunchedEffect(allGames) {
        val games = allGames.map { it.packageName }.toSet()
        val changed = withContext(Dispatchers.IO) {
            GamePanelEnrollment.enroll(context, games, stage = "lobby")
        }
        if (changed) panelRevision += 1
        // والاستشارة **غير مشروطة بالتغيير**: خدمة أُوقفت (أو قُتلت) والعالم محفوظ يحتاج
        // مَن يعيدها، وفتح اللوبي هو النقطة التي يملك فيها المستخدم السياق. وهي لا تشغّل
        // شيئًا حين يكون الرفيق حيًّا (`reconcile` يفحص حياته أوّلًا).
        GamePanelService.reconcile(context)
    }
    val installedDays by rememberInstalledDays(allGames, lobbyPrefs.sort == LobbySort.Newest)
    val games = remember(library, favoritesOnly, lobbyPrefs.sort, installedDays, playStats) {
        LobbyOrder.sort(
            games = allGames.filter { !favoritesOnly || it.packageName in library.favorites },
            favorites = library.favorites,
            order = lobbyPrefs.sort,
            installedDays = installedDays,
            playStats = playStats
        )
    }
    val rootState = rememberPagerState(initialPage = 0) { LobbyPage.entries.size }

    // الانتقال بين الصفحات: مسحة هواء حين تعبر الصفحة منتصفها (سحبًا أو بلمس الشريط)؛ أسرع نزولًا إلى
    // الأقسام وأبطأ صعودًا إلى الرئيسية.
    LaunchedEffect(rootState) {
        var previous = rootState.currentPage
        snapshotFlow { rootState.currentPage }.drop(1).collect { page ->
            sounds.play(LobbyCue.Swish, rate = if (page > previous) SWISH_UP_RATE else SWISH_DOWN_RATE)
            previous = page
        }
    }

    // الاختيار هو المصدر: المركز يعرض اللعبة المختارة نفسها من أي سطح (المسرح أو استكشف أو الرؤى)،
    // ولا يعتمد على صفحة حلقة لم تعد مركّبة. و`coerceAtLeast(0)` تعني «الأولى» حين لا اختيار بعد.
    val activeIndex = remember(selected, games) {
        games.indexOfFirst { it.packageName == selected }.coerceAtLeast(0)
    }
    val active = games.getOrNull(activeIndex)
    val activeConfig: AppConfig? = active?.let { settingsViewModel.fullConfig[it.packageName] }
    val panelEnabled = active?.packageName in panelPrefs.enabledPackages

    // قاعدة الحالة تحكم على اللعبة المحدَّدة وحدها: الأساس لا يخلط لعبة ثقيلة بأخرى خفيفة.
    val activeSessions = remember(storedSessions, active) {
        storedSessions
            .filter { it.packageName == active?.packageName }
            .sortedByDescending { it.endedAtMs }
    }
    val insight = remember(activeSessions, storedSessions) {
        activeSessions.firstOrNull()?.let { sessionInsight(it, storedSessions) }
    }
    val lobbyBattery by rememberLobbyBattery()
    val lobbyMemory by rememberLobbyMemory()
    val lobbyClock by rememberLobbyClock()
    val lobbyDate by rememberLobbyDate()
    val screenWidthDp = LocalConfiguration.current.screenWidthDp
    // عدد مقابض الملفّ المضبوطة لكل لعبة، من `AppConfig` نفسه الذي يقرؤه المراقب — لا عدّاد ثانٍ.
    val tweaksByGame = remember(settingsViewModel.fullConfig) {
        settingsViewModel.fullConfig.mapValues { entry -> entry.value.customizedFieldCount() }
    }
    // جاهزية المسرح من الدالة النقيّة نفسها التي تغذّي Nexus — رقم واحد لا رقمين.
    val readinessSnapshot = remember(
        allGames, playStats, sessions, panelPrefs.enabledPackages, overlayGranted, tweaksByGame, active
    ) {
        NexusState.snapshot(
            games = allGames,
            stats = playStats,
            sessions = sessions,
            armed = panelPrefs.enabledPackages,
            overlayGranted = overlayGranted,
            tweaks = tweaksByGame,
            selected = active,
            nowMs = System.currentTimeMillis()
        )
    }

    // لون المسرح يتبع اللعبة المحدَّدة (أو لون العلامة إن أُوقف «ألوان من اللعبة») وينتقل بنعومة؛
    // يُقرأ في مرحلة الرسم عبر `toneState.value` حيث أمكن.
    val gameTone = rememberLobbyTone(active?.packageName)
    val toneState = animateColorAsState(
        targetValue = if (lobbyPrefs.gameColors) gameTone else GameSpacePalette.Violet,
        animationSpec = tween(MaxDuration.deliberate),
        label = "lobbyStageTone"
    )
    // وميض الإطلاق: يتمدّد من أسفل الشاشة بلون اللعبة، ثم يبدأ التشغيل. `launching` يمنع نقرتين متتاليتين.
    val burst = remember { Animatable(0f) }
    var launching by remember { mutableStateOf(false) }

    val setPanel: (Boolean) -> Unit = { enabled ->
        // التفعيل بلا صلاحية تراكب كان يمرّ صامتًا: المفتاح يقول «مفعّل» والخدمة تفشل في
        // إضافة النافذة وتُغلق. فيُفتح المنح لحظة التفعيل، ويبقى البند الإرشادي بعد العودة
        // إن أُلغي المنح — فلا يُظنّ أن اللوحة لا تعمل أصلًا.
        if (enabled && !OverlayPermission.granted(context)) {
            OverlayPermission.openSettings(context)
        }
        active?.packageName?.let { pkg ->
            if (GamePanelPrefs.setEnabled(context, pkg, enabled)) {
                panelRevision += 1
                GamePanelService.reconcile(context)
                scope.launch(Dispatchers.IO) {
                    // والنتيجة **تُقرأ** ولا تُرمى: الملفّ الذي يقرؤه الرفيق الجذري هو شرط تشغيل اللوحة
                    // عند فتح اللعبة من مشغّل خارجي والتطبيق مقتول، وفشل كتابته كان يمرّ صامتًا فيرى
                    // المستخدم المفتاح «مُفعَّلًا» واللوحة لا تظهر أبدًا (حزمة المستخدم ٢٠٢٦-١٠-١٥:
                    // `side_panel_armed.txt` غائب، ولا سطر واحد في السجل كلّه يشرح ذلك).
                    val sync = SidePanelArmedStore.sync(GamePanelPrefs.load(context).enabledPackages)
                    if (!sync.ok) {
                        AppMonitorLogger.w("EVENT=SIDE_PANEL_ARM_SYNC_FAILED pkg=$pkg ${sync.logDetail()}")
                    }
                    withContext(Dispatchers.Main) { panelArmFailed = !sync.ok }
                }
            } else {
                AppMonitorLogger.w("EVENT=SIDE_PANEL_ARM_SYNC_FAILED pkg=$pkg reason=prefs-write-refused")
                panelArmFailed = true
            }
        }
    }

    val animations = rememberLobbyAnimationsEnabled()
    // الدخول السينمائيّ: مرّة لكل فتح للشاشة (`rememberSaveable` فلا يُعاد عند تدوير الجهاز). ويُحجَز معه
    // انسياب عناصر اللوبي (`hold`) ليبدأ حين يتلاشى الغطاء لا خلفه.
    var entranceDone by rememberSaveable { mutableStateOf(false) }
    var entranceSkip by remember { mutableIntStateOf(0) }
    val entranceOn = animations && lobbyPrefs.entrance && !entranceDone
    val intro = rememberLobbyIntro(animations, hold = entranceOn)
    // ساعة الحركة الواحدة للوبي كلّه (غبار الأجواء، طفو البطل، لمعة الأزرار، نبض «Live»): تُقرأ في الرسم فقط.
    val stageClock = lobbyLoop(animations, StageClockMs)

    val tick = {
        if (lobbyPrefs.haptics) haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
    }
    // كل الأقسام صفحات في مُصفِّح واحد: اللمس على الشريط والسحب الرأسيّ والريموت تصل إلى المكان نفسه.
    val goPage: (Int) -> Unit = { index ->
        scope.launch {
            rootState.animateScrollToPage(
                index.coerceIn(0, LobbyPage.entries.lastIndex),
                animationSpec = tween(MaxDuration.deliberate, easing = FastOutSlowInEasing)
            )
        }
    }
    val openControl: (LobbySection) -> Unit = { target ->
        section = target
        goPage(LobbyPage.of(target).ordinal)
    }
    val closeControl: () -> Unit = { goPage(0) }
    BackHandler(enabled = rootState.currentPage != 0) { closeControl() }
    // «استكشف» يعلو الصفحتين: أوّل رجوع يغلق الطبقة وحدها قبل أي انتقال أو خروج من اللوبي.
    BackHandler(enabled = exploreOpen) { exploreOpen = false }

    // اختيار لعبة من أي سطح (المسرح أو استكشف أو الرؤى) يثبّت الاختيار. وإن كانت «المفضّلة فقط»
    // تخفيها يُطفأ المرشّح أولًا، فلا يبقى الاختيار على لعبة لا تظهر في القائمة.
    val selectGame: (String) -> Unit = { pkg ->
        if (favoritesOnly && pkg !in library.favorites) favoritesOnly = false
        selected = pkg
        if (lobbyPrefs.resumeLast && lobbyPrefs.lastPackage != pkg) {
            updatePrefs { it.copy(lastPackage = pkg) }
        }
    }

    // وميض الإطلاق ثم التشغيل؛ `launching` يمنع نقرتين، وتُستدعى من الزرّ ومن الريموت/الكيبورد.
    val start: () -> Unit = start@{
        val pkg = active?.packageName ?: return@start
        if (launching) return@start
        launching = true
        if (lobbyPrefs.haptics) haptic.performHapticFeedback(HapticFeedbackType.LongPress)
        sounds.play(LobbyCue.Start)
        scope.launch {
            if (animations && lobbyPrefs.launchFlash) {
                burst.animateTo(1f, tween(MaxDuration.standard, easing = FastOutSlowInEasing))
            }
            launchFailed = !GameLibraryAccess.launch(context, pkg)
            launching = false
            burst.animateTo(0f, tween(MaxDuration.deliberate))
        }
    }
    // تحكم بالريموت/الكيبورد (أجهزة الألعاب): ←/→ بين الألعاب (معكوسة في RTL)، ↓ أو R1 الصفحة التالية،
    // L1 السابقة، الرجوع للرئيسية، Enter/A تشغيل، X ملف اللعبة. الأزرار المركَّزة تستهلك Enter بنفسها قبل هنا.
    val rtl = LocalLayoutDirection.current == LayoutDirection.Rtl
    val focus = remember { FocusRequester() }
    // إغلاق «استكشف» يُعيد التركيز إلى المسرح، وإلا بقيت الأسهم بلا هدف بعد الطبقة.
    LaunchedEffect(exploreOpen) { if (!exploreOpen) runCatching { focus.requestFocus() } }
    val step: (Int) -> Unit = { delta ->
        val target = (activeIndex + delta).coerceIn(0, (games.size - 1).coerceAtLeast(0))
        games.getOrNull(target)?.let { selectGame(it.packageName) }
    }
    val rootFling = PagerDefaults.flingBehavior(
        state = rootState,
        snapAnimationSpec = LobbySnapSpring
    )
    val manageApps = remember(library) {
        library.apps.filter { ForegroundAppResolver.isPackageName(it.packageName) }
            .distinctBy { it.packageName }
    }
    // لوحة الأوامر تقرأ نفس المكتبة ونفس الأبواب؛ لا إجراء فيها بلا وجهة قائمة.
    val paletteGames = remember(games) {
        games.map { PaletteGame(it.packageName, it.label) }
    }
    val paletteActions = listOfNotNull(
        active?.let {
            PaletteAction(
                id = PaletteActionId.Launch,
                label = stringResource(R.string.lobby_start),
                detail = stringResource(R.string.palette_launch_detail, it.label)
            )
        },
        PaletteAction(
            id = PaletteActionId.Vault,
            label = stringResource(R.string.lobby_cc_library),
            detail = stringResource(R.string.palette_vault_detail)
        ),
        PaletteAction(
            id = PaletteActionId.Loadout,
            label = stringResource(R.string.lobby_cc_loadout),
            detail = stringResource(R.string.palette_loadout_detail)
        ),
        PaletteAction(
            id = PaletteActionId.Career,
            label = stringResource(R.string.lobby_insights_career),
            detail = stringResource(R.string.palette_career_detail)
        ),
        PaletteAction(
            id = PaletteActionId.Sessions,
            label = stringResource(R.string.game_sessions_lobby_open),
            detail = stringResource(R.string.palette_sessions_detail)
        ),
        PaletteAction(
            id = PaletteActionId.Close,
            label = stringResource(R.string.lobby_close),
            detail = stringResource(R.string.palette_close_detail)
        )
    )

    // أزرار اللوبي العلويّة: مرّة واحدة، تُرسم في شريط مركز التحكّم وفوق لوحة المسرح.
    val lobbyButtons: @Composable () -> Unit = {
        // استكشاف المكتبة من المسرح: بحث فوري ومرشّحات وبطاقات غنية، بلا مغادرة اللوبي.
        LobbyRoundButton(
            icon = Icons.Rounded.Apps,
            description = stringResource(R.string.lobby_explore_open),
            onClick = {
                tick()
                exploreOpen = true
            },
            tone = toneState.value
        )
        LobbyRoundButton(
            icon = Icons.Rounded.Star,
            description = stringResource(R.string.lobby_favorites_filter),
            onClick = {
                tick()
                favoritesOnly = !favoritesOnly
            },
            selected = favoritesOnly,
            tone = toneState.value,
            cue = if (favoritesOnly) LobbyCue.Off else LobbyCue.On
        )
        LobbyRoundButton(
            icon = Icons.Rounded.Refresh,
            description = stringResource(R.string.gaming_refresh),
            onClick = { viewModel.refresh() }
        )
        // سجلّ الجلسات من سطح اللعب نفسه: اللاعب يخرج من اللعبة ويسأل «كيف كانت؟»
        // فلا يُطلب منه العودة إلى شاشة التراكب للوصول إلى الجواب.
        LobbyRoundButton(
            icon = Icons.Rounded.History,
            description = stringResource(R.string.game_sessions_lobby_open),
            // launchSingleTop: ضغطتان على الباب لا تكدّسان نسخًا من الشاشة —
            // النسخ المتكدّسة تعرض أوّل رجوع الشاشة نفسها فيُقرأ «لا يرجع».
            onClick = {
                navController.navigate(MaxDestination.GameSessions.route) {
                    launchSingleTop = true
                }
            }
        )
        LobbyRoundButton(
            icon = Icons.Rounded.Close,
            description = stringResource(R.string.lobby_close),
            onClick = { navController.navigateUp() }
        )
    }

    CompositionLocalProvider(
        LocalLobbySounds provides sounds,
        LocalStageClock provides stageClock,
        LocalStageIntro provides intro
    ) {
        Box(
            Modifier
                .fillMaxSize()
                .onKeyEvent { event ->
                    if (event.type != KeyEventType.KeyDown) {
                        false
                    } else if (entranceOn) {
                        entranceSkip += 1
                        true
                    } else if (exploreOpen) {
                        // الطبقة مفتوحة: لا أسهم ولا Enter تُحرّك المسرح خلفها؛ الرجوع وحده يغلقها.
                        false
                    } else if (paletteOpen) {
                        // الحوار يملك لوحة المفاتيح؛ لا يختطف المسرح حرفًا يُكتب في البحث.
                        false
                    } else if (rootState.currentPage != 0) {
                        when (event.key) {
                            Key.ButtonL1 -> { goPage(rootState.currentPage - 1); true }
                            Key.ButtonR1 -> { goPage(rootState.currentPage + 1); true }
                            Key.ButtonY -> { paletteOpen = true; true }
                            Key.K -> {
                                if (event.isCtrlPressed) {
                                    paletteOpen = true
                                    true
                                } else {
                                    false
                                }
                            }
                            else -> false
                        }
                    } else {
                        when (event.key) {
                            Key.DirectionLeft -> { step(if (rtl) 1 else -1); true }
                            Key.DirectionRight -> { step(if (rtl) -1 else 1); true }
                            Key.DirectionDown -> { goPage(1); true }
                            Key.ButtonR1 -> { goPage(1); true }
                            Key.ButtonY -> { paletteOpen = true; true }
                            Key.K -> {
                                if (event.isCtrlPressed) {
                                    paletteOpen = true
                                    true
                                } else {
                                    false
                                }
                            }
                            Key.Enter, Key.NumPadEnter, Key.ButtonA -> { start(); true }
                            Key.ButtonX -> { if (active != null) openControl(LobbySection.Game); true }
                            else -> false
                        }
                    }
                }
                .focusRequester(focus)
                .focusable()
        ) {
            // فنّ اللعبة نفسها خلف الشاشتين، مموّهًا حتى يصير ضوءًا؛ ولونه يضيء من زاويتين.
            // لا مسرح متحرّك: الخلفية ساكنة، والحركة تُشرح بانتقال.
            val backdropIcon by rememberLobbyIcon(active?.packageName)
            LobbyBackdrop(
                accent = toneState.value,
                icon = backdropIcon,
                modifier = Modifier.fillMaxSize()
            )
            // أجواء موحّدة خلف المُصفِّح: سماء بنفسجيّة وتوهّجات وغبار متصاعد، فتتّحد الرئيسية والأقسام في مشهد واحد.
            LobbyAtmosphere()

            // الصفحات كلها في مُصفِّح رأسيّ واحد: الرئيسية أولًا ثم الأقسام بترتيب الشريط الجانبيّ. الشريط
            // نفسه ثابت فوقها (أفقيًّا)، أو شريط سفليّ (عموديًّا)، والسحب واللمس يصلان إلى الصفحة نفسها.
            BoxWithConstraints(
                Modifier
                    .fillMaxSize()
                    .displayCutoutPadding()
            ) {
                val portrait = maxHeight > maxWidth
                val frame = remember(maxWidth, maxHeight) { stageFrame(maxWidth, maxHeight) }
                val currentPage = LobbyPage.at(rootState.currentPage)

                VerticalPager(
                    state = rootState,
                    modifier = Modifier
                        .fillMaxSize()
                        .graphicsLayer {
                            val p = burst.value
                            alpha = 1f - DIVE_FADE * p
                            scaleX = 1f + DIVE_ZOOM * p
                            scaleY = scaleX
                        },
                    beyondViewportPageCount = 1,
                    flingBehavior = rootFling,
                    key = { it }
                ) { page ->
                    Box(
                        Modifier
                            .fillMaxSize()
                            .graphicsLayer {
                                val slot = page - (rootState.currentPage + rootState.currentPageOffsetFraction)
                                val a = abs(slot).coerceIn(0f, 1f)
                                alpha = 1f - ROOT_FADE * a
                            }
                    ) {
                        if (page == 0) {
                            val readyPercent = if (readinessSnapshot.readyTotal > 0) {
                                readinessSnapshot.readyDone * 100 / readinessSnapshot.readyTotal
                            } else {
                                0
                            }
                            val gapText = readinessSnapshot.gap?.let { gap ->
                                stringResource(
                                    when (gap) {
                                        ReadyGap.Profile -> R.string.lobby_nexus_gap_profile
                                        ReadyGap.Panel -> R.string.lobby_nexus_gap_panel
                                        ReadyGap.Overlay -> R.string.lobby_nexus_gap_overlay
                                    }
                                )
                            }
                            // الرئيسية كما في تصميم المالك: بطل، لوحة أداء، رفّ ألعاب، قاعدة — كلّها في شاشة واحدة.
                            GameSpaceStage(
                                games = games,
                                selected = active,
                                readinessPercent = readyPercent,
                                // «تم تحسين الأداء بنجاح» لا تُكتب إلا حين تكتمل الجاهزية؛ دونها عنوان محايد فلا يناقض الشريط ٠٪.
                                statusTitle = insight?.let { gameSpaceVerdictLabel(it.verdict) }
                                    ?: stringResource(
                                        if (readyPercent >= 100) R.string.gs_ready_title else R.string.gs_ready_pending
                                    ),
                                statusDetail = gapText.orEmpty(),
                                panelEnabled = panelEnabled,
                                batteryPercent = lobbyBattery?.percent,
                                batteryTempC = lobbyBattery?.tempTenthsC?.let { it / 10f },
                                charging = lobbyBattery?.charging == true,
                                // تبديل اللعبة (بالسحب على البطل أو بنقر البطاقة) يُسمَع ويُحَسّ كعبور بطاقة في الحلقة.
                                onSelect = { pkg ->
                                    if (pkg != active?.packageName) {
                                        sounds.play(LobbyCue.Tick)
                                        tick()
                                    }
                                    selectGame(pkg)
                                },
                                onLaunch = start,
                                onOptions = { openControl(LobbySection.Game) },
                                onHome = {},
                                onOpenSection = openControl,
                                onOpenLibrary = { openControl(LobbySection.Library) },
                                tagline = active?.let { lobbyPlayAgeText(playStats[it.packageName]) },
                                stats = active?.let { playStats[it.packageName] },
                                clock = lobbyClock,
                                date = lobbyDate,
                                launching = launching,
                                // أزرار اللوبي فقط: الساعة والبطارية والحرارة مرسومة في اللوحة نفسها، وكبسولة
                                // الحالة كانت تغطّي الساعة والشريط فتُركت لشريط الأقسام.
                                topActions = {
                                    Row(
                                        horizontalArrangement = Arrangement.spacedBy(MaxSpace.sm),
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        lobbyButtons()
                                    }
                                },
                                onOpenSessions = {
                                    navController.navigate(MaxDestination.GameSessions.route) {
                                        launchSingleTop = true
                                    }
                                },
                                modifier = Modifier.fillMaxSize()
                            )
                        } else {
                            // ─────────────── صفحة قسم ───────────────
                            val target = LobbyPage.at(page).section ?: LobbySection.Game
                            Column(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .padding(
                                        start = if (portrait) 0.dp else frame.railEnd + MaxSpace.md,
                                        bottom = if (portrait) PortraitNavHeight else 0.dp
                                    )
                            ) {
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(TopBarHeight)
                                        .padding(horizontal = if (portrait) MaxSpace.md else MaxSpace.xl)
                                        .lobbyIntro(intro, fromBelow = (-24).dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(MaxSpace.sm)
                                ) {
                                    Box(
                                        Modifier
                                            .width(4.dp)
                                            .height(22.dp)
                                            .clip(CircleShape)
                                            .background(Brush.verticalGradient(listOf(LuxGold, LuxGoldDeep)))
                                    )
                                    Text(
                                        text = stringResource(target.titleRes),
                                        color = LuxIvory,
                                        fontSize = 22.sp,
                                        fontFamily = DisplayFontFamily,
                                        fontWeight = FontWeight.SemiBold,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis,
                                        modifier = Modifier.weight(1f)
                                    )
                                    if (!portrait && lobbyPrefs.showStatus && screenWidthDp >= SectionCapsuleWidthDp) {
                                        LobbyStatusCapsule()
                                    }
                                    lobbyButtons()
                                }
                                Box(
                                    modifier = Modifier
                                        .weight(1f)
                                        .fillMaxWidth(),
                                    contentAlignment = Alignment.TopCenter
                                ) {
                                    Box(
                                        Modifier
                                            .widthIn(max = MaxSize.readingMaxWidth)
                                            .fillMaxSize()
                                    ) {
                                        LobbySectionContent(
                                            section = target,
                                            app = active,
                                            config = activeConfig ?: AppConfig(),
                                            games = allGames,
                                            stats = playStats,
                                            sessions = sessions,
                                            tweaks = tweaksByGame,
                                            armed = panelPrefs.enabledPackages,
                                            panelEnabled = panelEnabled,
                                            onPanelEnabled = setPanel,
                                            overlayGranted = overlayGranted,
                                            onGrantOverlay = { OverlayPermission.openSettings(context) },
                                            onUpdate = { key, value ->
                                                active?.let { settingsViewModel.updateSetting(it.packageName, key, value) }
                                            },
                                            onOpenFull = { active?.let { navController.openAppSettings(it.packageName) } },
                                            onSection = openControl,
                                            onOpenHistory = {
                                                navController.navigate(MaxDestination.GameSessions.route) {
                                                    launchSingleTop = true
                                                }
                                            },
                                            onOpenClips = {
                                                navController.navigate(MaxDestination.ClipAlbum.route) {
                                                    launchSingleTop = true
                                                }
                                            },
                                            onOpenGame = { pkg ->
                                                closeControl()
                                                selectGame(pkg)
                                            },
                                            // مدخل «التحكم» انتقل من الرئيسية إلى هنا (أمر المالك ٢٠٢٦-١١-٢٠).
                                            onOpenControl = {
                                                navController.navigate(MaxDestination.Control.route)
                                            },
                                            prefs = lobbyPrefs,
                                            onPrefs = updatePrefs,
                                            apps = manageApps,
                                            manual = library.manual,
                                            excluded = library.excluded,
                                            onToggleGame = viewModel::membership,
                                            accent = toneState.value
                                        )
                                    }
                                }
                            }
                        }
                    }
                }

                if (portrait) {
                    GameSpaceBottomNav(
                        current = currentPage,
                        onPage = { goPage(it.ordinal) },
                        modifier = Modifier.align(Alignment.BottomCenter)
                    )
                } else {
                    GameSpaceRailLayer(current = currentPage, onPage = { goPage(it.ordinal) })
                }
            }

            Column(
                modifier = Modifier
                    .align(Alignment.TopCenter)
                    .displayCutoutPadding()
                    .padding(top = TopBarHeight),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(MaxSpace.xs)
            ) {
                if (library.failed) LobbyNotice(stringResource(R.string.gaming_config_failed), caution = true)
                if (launchFailed) LobbyNotice(stringResource(R.string.game_space_launch_failed), caution = true)
                if (panelArmFailed) LobbyNotice(stringResource(R.string.lobby_panel_arm_failed), caution = true)
                if (PanelOverlayGate.needsGrant(panelPrefs.enabledPackages, overlayGranted)) {
                    LobbyNotice(
                        message = stringResource(R.string.game_space_overlay_needed),
                        caution = true,
                        action = stringResource(R.string.game_space_overlay_grant),
                        onAction = { OverlayPermission.openSettings(context) }
                    )
                }
            }

            // «استكشف»: طبقة كاملة فوق المسرح ومركز التحكّم، تُغلق بالرجوع أو بالزرّ قبل أي تنقّل.
            AnimatedVisibility(
                visible = exploreOpen,
                enter = fadeIn(tween(MaxDuration.quick)),
                exit = fadeOut(tween(MaxDuration.quick)),
                modifier = Modifier.fillMaxSize()
            ) {
                LobbyExplore(
                    games = allGames,
                    favorites = library.favorites,
                    stats = playStats,
                    tweaks = tweaksByGame,
                    armed = panelPrefs.enabledPackages,
                    currentPackage = active?.packageName,
                    accent = toneState.value,
                    animations = animations,
                    onSelect = { game ->
                        exploreOpen = false
                        selectGame(game.packageName)
                    },
                    onClose = { exploreOpen = false }
                )
            }

            // لوحة الأوامر: بحث واحد للألعاب والإجراءات، بلا طبقة ثالثة ولا مخزن ثانٍ.
            CommandPalette(
                visible = paletteOpen,
                games = paletteGames,
                actions = paletteActions,
                copy = PaletteCopy(
                    search = stringResource(R.string.palette_search),
                    hint = stringResource(R.string.palette_hint),
                    empty = stringResource(R.string.palette_empty)
                ),
                onDismiss = { paletteOpen = false },
                onGame = { pkg ->
                    paletteOpen = false
                    selectGame(pkg)
                },
                onAction = { id ->
                    paletteOpen = false
                    when (id) {
                        PaletteActionId.Launch -> start()
                        PaletteActionId.Vault -> {
                            tick()
                            exploreOpen = true
                        }
                        PaletteActionId.Loadout -> openControl(LobbySection.Loadout)
                        PaletteActionId.Career -> openControl(LobbySection.Insights)
                        PaletteActionId.Sessions -> navController.navigate(MaxDestination.GameSessions.route) {
                            launchSingleTop = true
                        }
                        PaletteActionId.Close -> navController.navigateUp()
                    }
                }
            )

            // طبقة الإطلاق: رسم فقط (لا مدخلات)، تُقرأ فيها `burst` في مرحلة الرسم فلا إعادة تركيب أثناء الحركة.
            Box(
                Modifier
                    .fillMaxSize()
                    .drawBehind {
                        val p = burst.value
                        if (p > 0f) {
                            val tone = toneState.value
                            drawRect(
                                brush = Brush.radialGradient(
                                    0f to tone.copy(alpha = LAUNCH_ALPHA * (1f - p * 0.4f)),
                                    0.55f to tone.copy(alpha = LAUNCH_ALPHA * 0.35f),
                                    1f to Color.Transparent,
                                    center = Offset(size.width * 0.5f, size.height * 0.88f),
                                    radius = size.maxDimension * (0.2f + p * 1.1f)
                                ),
                                alpha = p.coerceIn(0f, 1f)
                            )
                        }
                    }
            )

            // الدخول السينمائيّ: أعلى طبقة فوق كل شيء (يستهلك اللمس ليُتخطّى)، ويُزال حين ينتهي.
            if (entranceOn) {
                LobbyEntrance(
                    title = stringResource(R.string.game_space_title).uppercase(),
                    skipLabel = stringResource(R.string.lobby_entrance_skip),
                    tone = { toneState.value },
                    skipSignal = entranceSkip,
                    onFinished = { entranceDone = true }
                )
            }
        }
    }
}

/** سطر بيانات اللعبة: حجم الحزمة وعمر التثبيت في سطر واحد تفصل بينهما نقطة وسطى (يُقتطع بنقاط إن ضاق
 * العرض). أرقام مقروءة فعلًا من النظام (ADR-07)، وما لم يُقرأ لا يُكتب. يقرأ على IO مرّة ويحفظ في [metaCache].
 */
@Composable
private fun rememberLobbyMeta(packageName: String): GameLobbyMeta? {
    val context = LocalContext.current
    val meta by produceState<GameLobbyMeta?>(metaCache.get(packageName), packageName) {
        if (value == null) {
            val read = withContext(Dispatchers.IO) { GameLobbyMetaReader.read(context, packageName) }
            metaCache.put(packageName, read)
            value = read
        }
    }
    return meta
}

/** عمر التثبيت وحده، بصياغة معرّبة/إنجليزية جاهزة للشريحة. لا يُخترع عمرٌ لم يُقرأ. */
@Composable
internal fun rememberLobbyInstalledAge(packageName: String): String? {
    val days = rememberLobbyMeta(packageName)?.installedDays ?: return null
    return if (days < 1) {
        stringResource(R.string.lobby_meta_age_today)
    } else {
        stringResource(R.string.lobby_meta_age_days, days)
    }
}

@Composable
private fun rememberLobbyMetaText(packageName: String): String {
    val context = LocalContext.current
    val meta = rememberLobbyMeta(packageName)
    val today = stringResource(R.string.lobby_meta_age_today)
    val ageText = meta?.installedDays?.let { days ->
        if (days < 1) today else stringResource(R.string.lobby_meta_age_days, days)
    }
    val sizeText = meta?.sizeBytes?.let { Formatter.formatShortFileSize(context, it) }
    return listOfNotNull(sizeText, ageText).joinToString(" · ")
}

/**
 * عمر تثبيت كل لعبة بالأيام (لترتيب «الأحدث»). يُقرأ على IO مرّة لكل حزمة من نفس [metaCache]، ولا يُقرأ
 * شيء ما لم يكن الترتيب «الأحدث». ما لم يُعرف عمره لا يدخل الخريطة فيُرتَّب في الآخر.
 */
@Composable
private fun rememberInstalledDays(games: List<GameApp>, enabled: Boolean): State<Map<String, Int>> {
    val context = LocalContext.current
    return produceState<Map<String, Int>>(emptyMap(), games, enabled) {
        value = if (!enabled) {
            emptyMap()
        } else {
            withContext(Dispatchers.IO) {
                buildMap<String, Int> {
                    for (app in games) {
                        val meta = metaCache.get(app.packageName)
                            ?: GameLobbyMetaReader.read(context, app.packageName)
                                .also { metaCache.put(app.packageName, it) }
                        meta.installedDays?.let { put(app.packageName, it) }
                    }
                }
            }
        }
    }
}
