/* Copyright (C) 2026 Nader Magdy. All rights reserved. */
package nd.max.ui.hidden

import android.content.ComponentName
import android.content.Context
import nd.max.core.hidden.HiddenSettingMatch
import nd.max.core.hidden.HiddenSettingsCatalog
import nd.max.core.hidden.HiddenSettingsDiscovery
import nd.max.core.hidden.InstalledActivity
import nd.max.ui.activitylauncher.ActivityIndex

/**
 * صفّ إعداد مخفي **مُتحقَّق من وجوده على هذا الجهاز**:
 * @param match الإعداد والنشاط المطابقان.
 * @param exported هل يعلنه الروم لباقي الحِزم؛ غير المُصدَّر يحتاج جذرًا.
 * @param enabled هل النشاط مُفعَّل؛ المعطَّل لا يُعرض أصلًا.
 */
data class HiddenSettingRow(
    val match: HiddenSettingMatch,
    val exported: Boolean,
    val enabled: Boolean,
)

/**
 * يحوّل الكتالوج إلى صفوف حقيقية: يقرأ الأنشطة المُعلنة من `PackageManager`، يطابقها
 * بالأنماط، ثم **يتحقق من كل مكوّن بـ`getActivityInfo`** قبل عرضه.
 *
 * - لا صفّ لمكوّن غير موجود أو معطَّل: الشاشة لا تَعِد بما لا يستطيع النظام فتحه.
 * - لا كتابة هنا ولا فتح: القراءة فقط، والفتح مسؤولية `ActivityLauncher`.
 * - يعمل على خيط خلفي لأن `PackageManager` قد يستغرق مئات المللي ثانية.
 */
object HiddenSettingsRepository {
    fun load(context: Context): List<HiddenSettingRow> {
        val pm = context.packageManager
        val installed = HiddenSettingsCatalog.specs
            .flatMap { it.packages }
            .distinct()
            .flatMap { packageName ->
                ActivityIndex.activitiesFor(context, packageName).map { activity ->
                    InstalledActivity(
                        packageName = packageName,
                        activityName = activity.name,
                    )
                }
            }
        if (installed.isEmpty()) return emptyList()
        val matches = HiddenSettingsDiscovery.discover(installed = installed)
        if (matches.isEmpty()) return emptyList()
        val rows = ArrayList<HiddenSettingRow>(matches.size)
        for (match in matches) {
            val info = runCatching {
                pm.getActivityInfo(
                    ComponentName(match.packageName, match.activityName),
                    0,
                )
            }.getOrNull() ?: continue
            if (!info.enabled) continue
            rows += HiddenSettingRow(
                match = match,
                exported = info.exported,
                enabled = info.enabled,
            )
        }
        return rows
    }
}
