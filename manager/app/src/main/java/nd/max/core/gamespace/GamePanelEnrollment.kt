/* Copyright (C) 2026 Nader Magdy. All rights reserved. */
package nd.max.core.gamespace

import android.content.Context
import nd.max.AppMonitorLogger
import nd.max.ui.util.GamePanelPrefs

/**
 * **تسليح اللوحة للألعاب المكتشفة** — مسار واحد يضمّ كل لعبة جديدة إلى `enabledPackages`،
 * ويُبلّغ الرفيق الجذري بالملفّ الذي يقرؤه قبل أن يبدأ الخدمة.
 *
 * ### العطب الذي وُلد منه (بلاغ المالك ٢٠٢٦-١٢-١٢)
 *
 * «Make the max manager game turbo panel to work automatically on every new game i install».
 * التفعيل كان يدويًّا لكل لعبة من `GameLobbyScreen`، فاللعبة المثبَّتة حديثًا تُكتشف في المكتبة
 * ولا تُضاف إلى `enabledPackages`؛ فتبقى اللوحة مخفيّة، والرفيق لا يجد الحزمة في
 * `side_panel_armed.txt` فلا يبدأ الخدمة أصلًا عند فتحها من مشغّل خارجي.
 *
 * ### والقاعدة
 *
 * - المكتشف في المكتبة يُضمّ تلقائيًّا، ناقص ما أطفأه المستخدم صراحةً (`GamePanelPrefs.enroll`).
 * - بعد كل تغيير حقيقي يُزامَن ملفّ الرفيق؛ فلا يُسلَّم تفعيل يُقرأ في الواجهة ولا يصل إلى الخدمة.
 * - لا يبدأ خدمة أمامية من هنا: البدء يبقى في `GamePanelService` و`AppMonitor`، وهذا الملفّ
 *   يُحدِّث الحالة فقط — فيصلح للاستدعاء من مستقبل بثّ التثبيت والخيط الخلفي عند الإقلاع.
 * - ولا يرمي: أي فشل يُسجَّل ويُعاد `false`، لأن هذا مسار استعادة لا مسار قرار.
 *
 * والنداءات: خيط الإقلاع في `MaxManagerApplication`، و`GameLobbyScreen` عند تحميل المكتبة،
 * و`GamePanelService.refreshLibraryIfNeeded` بعد كل قراءة ناجحة، و`GameInstallReceiver`.
 */
object GamePanelEnrollment {

    /** مكتبة الألعاب كما يراها `GameLibraryAccess` — المصدر نفسه الذي يعرضه اللوبي. */
    fun library(context: Context): Set<String> = gameLibrary(
        GameLibraryAccess.apps(context),
        GameLibraryAccess.manual(context),
        GameLibraryAccess.excluded(context),
    ).map { it.packageName }.toSet()

    /**
     * يضمّ [games] إلى المفعَّل (ناقص إلغاءات المستخدم). ويعود `true` فقط حين تغيّرت
     * المجموعة، فلا تُكتب ملفّات ولا تُسجَّل أسطر في كل دورة تعداد.
     */
    fun enroll(context: Context, games: Set<String>, stage: String): Boolean = runCatching {
        if (!GamePanelPrefs.enroll(context, games)) return@runCatching false
        val enabled = GamePanelPrefs.load(context).enabledPackages
        val sync = SidePanelArmedStore.sync(enabled)
        AppMonitorLogger.i(
            "EVENT=GAME_PANEL_ENROLLED stage=$stage games=${games.size} " +
                "enabled=${enabled.size} ${sync.logDetail()}"
        )
        if (!sync.ok) AppMonitorLogger.w("EVENT=SIDE_PANEL_ARM_SYNC_FAILED stage=$stage ${sync.logDetail()}")
        true
    }.getOrElse { failure ->
        AppMonitorLogger.w("EVENT=GAME_PANEL_ENROLL_FAILED stage=$stage reason=${failure.javaClass.simpleName}")
        false
    }

    /** قراءة المكتبة ثم الضمّ — للمستقبل الذي لا يملك القائمة في يده. */
    fun enrollInstalled(context: Context, stage: String): Boolean = runCatching {
        enroll(context, library(context), stage)
    }.getOrElse { failure ->
        AppMonitorLogger.w("EVENT=GAME_PANEL_ENROLL_FAILED stage=$stage reason=${failure.javaClass.simpleName}")
        false
    }

    /** حزمة أُزيلت من الجهاز: تُسقط من المفعَّل ومن الإلغاء، ويُزامَن ملفّ الرفيق. */
    fun forget(context: Context, pkg: String): Boolean = runCatching {
        if (!GamePanelPrefs.forget(context, pkg)) return@runCatching false
        val sync = SidePanelArmedStore.sync(GamePanelPrefs.load(context).enabledPackages)
        AppMonitorLogger.i("EVENT=GAME_PANEL_FORGOTTEN pkg=$pkg ${sync.logDetail()}")
        if (!sync.ok) AppMonitorLogger.w("EVENT=SIDE_PANEL_ARM_SYNC_FAILED stage=uninstall ${sync.logDetail()}")
        true
    }.getOrElse { failure ->
        AppMonitorLogger.w("EVENT=GAME_PANEL_FORGET_FAILED pkg=$pkg reason=${failure.javaClass.simpleName}")
        false
    }
}
