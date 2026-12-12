/*
 * Copyright (C) 2026 Nader Magdy. All rights reserved.
 * Proprietary and confidential — not licensed for use, copying, or distribution
 * without prior written permission from the copyright holder.
 */
package nd.max.receiver

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import nd.max.AppMonitorLogger
import nd.max.core.gamespace.GamePanelEnrollment

/**
 * **التسليح عند التثبيت** — اللعبة الجديدة تعمل بلا أن يفتح المستخدم شاشة الألعاب.
 *
 * العطب الذي يحرسه: كانت اللوحة تفعيلًا اختياريًّا لكل لعبة، فمن ثبّت لعبة وفتحها من مشغّل
 * خارجي لم يرَ لوحة أصلًا، و`AppMonitor` لا يشغّل الخدمة إلّا لِما في ملفّ التسليح. فالاستقبال
 * يعيد حساب المكتبة ويُسلّح المكتشَف، ثم يُزامن ملفّ الرفيق الجذري — وهذا كل ما يحتاجه التشغيل
 * لاحقًا. **ولا يُشغّل خدمة أمامية من الخلفية**: البدء من بثّ التثبيت مقيَّد على المنصّة،
 * والخدمة تُشغَّل عند فتح اللعبة (الرفيق) أو عند فتح الشاشة.
 *
 * ولا يرمي ولا يُسقط: كل عمل في خيط مستقل بعد `goAsync`، والفشل يُسجَّل بِمَرحلته.
 */
class GameInstallReceiver : BroadcastReceiver() {

    override fun onReceive(context: Context, intent: Intent?) {
        val action = intent?.action ?: return
        val app = context.applicationContext
        if (action != Intent.ACTION_PACKAGE_ADDED &&
            action != Intent.ACTION_PACKAGE_REPLACED &&
            action != Intent.ACTION_PACKAGE_FULLY_REMOVED
        ) {
            return
        }
        val pkg = intent.data?.schemeSpecificPart.orEmpty()
        val pending = goAsync()
        Thread {
            try {
                when (action) {
                    // التثبيت والتحديث يعيدان حساب المكتبة كاملة: قد تكون الحزمة لعبة، وقد يكون
                    // تحديث تطبيقٍ آخر غيّر تصنيف لعبةٍ سابقة. وحساب المكتبة محدود ومقيس.
                    Intent.ACTION_PACKAGE_ADDED,
                    Intent.ACTION_PACKAGE_REPLACED ->
                        GamePanelEnrollment.enrollInstalled(app, stage = "install")

                    // الإزالة الكاملة وحدها تُنسي الحزمة؛ `PACKAGE_REMOVED` مع EXTRA_REPLACING
                    // يسبق التحديث، ولو نسيناها لخرجت اللعبة من التسليح ثم فُقدت بعد التحديث.
                    Intent.ACTION_PACKAGE_FULLY_REMOVED ->
                        if (pkg.isNotEmpty()) GamePanelEnrollment.forget(app, pkg)
                }
            } catch (t: Throwable) {
                AppMonitorLogger.w("EVENT=GAME_INSTALL_RECEIVE_FAILED action=$action pkg=$pkg", t)
            } finally {
                pending.finish()
            }
        }.apply { isDaemon = true }.start()
    }
}
