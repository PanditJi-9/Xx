/* Copyright (C) 2026 Nader Magdy. All rights reserved. */
package nd.max.core.hidden

/**
 * كتالوج **الإعدادات المخفية**: شاشات نظام يعلنها الروم في `PackageManager` ولا يعرضها
 * تطبيق الإعدادات في قوائمه. وليس جدولًا بأسماء مكوّنات محفوظة — الأسماء تختلف بين AOSP
 * وMIUI وOne UI وColorOS، فالحفظ يعني صفًّا لا يفتح على نصف الأجهزة. البديل المقيس:
 * نعلن **حِزمًا مسموحة** و**أنماط أسماء**، ثم يطابق الاكتشاف النشاط الموجود فعلًا، ويُتحقّق
 * منه بـ`getActivityInfo` قبل العرض (انظر `HiddenSettingsRepository`).
 *
 * ### لماذا هذا الملفّ بلا أندرويد
 *
 * قرار «أيّ نشاط يمثّل أي إعداد» قابل للاختبار بلا جهاز ولا مُصرّف أندرويد: قائمة مدخلات،
 * أسبقية حِزم، تطابق حالة الأحرف، ومنع ازدواج المكوّن. وضعه في `ui/` كان سيخلط المنطق
 * بالعرض ويجعله غير قابل للاختبار إلّا في CI كامل. فهو هنا، ويُستدعى من طبقة `ui` فقط.
 *
 * ### حدود معلنة
 *
 * - الأنماط **مقصودة**: لا نطابق أي نشاط عشوائي، ولا نفتح ما لم يعلنه الروم أصلًا.
 * - لا كتابة من هذا الملفّ: الكتالوج والاكتشاف **قراءة فقط**، والفتح يمرّ بـ`ActivityLauncher`
 *   القائم (نية صريحة، ثم مسار جذر عند الضرورة).
 * - `Advanced` ليست تصنيفًا شكليًّا: تعني «شاشة قد تغيّر سلوك الراديو أو الشبكة أو العرض»،
 *   فتُعرض بوسم تحذيري قبل الفتح.
 */
enum class HiddenSettingsKey {
    RadioInfo,
    TestingSettings,
    NotificationHistory,
    RunningServices,
    MemorySettings,
    DemoMode,
    NightDisplay,
    NotificationStation,
    UsageAccess,
    PremiumSms,
    EngineerMode,
}

/** Standard يُعرض بلا وسم؛ Advanced يُعرض بوسم تحذيري لأن الشاشة تغيّر سلوكًا حيًّا. */
enum class HiddenSettingRisk {
    Standard,
    Advanced,
}

/**
 * تعريف إعداد واحد:
 * @param packages الحِزم التي قد تُعلن الشاشة، **بأسبقية**: الأولى أولى عند وجودها.
 * @param patterns أنماط تُطابق **جزءًا** من اسم النشاط الكامل، بلا حساسية لحالة الأحرف.
 * @param risk التصنيف التحذيري.
 */
data class HiddenSettingSpec(
    val key: HiddenSettingsKey,
    val packages: List<String>,
    val patterns: List<String>,
    val risk: HiddenSettingRisk = HiddenSettingRisk.Standard,
)

/** نشاط مُعلَن في جهاز فعلي: الحزمة واسم الصنف كما يعيدهما `PackageManager`. */
data class InstalledActivity(
    val packageName: String,
    val activityName: String,
)

/** إعداد وُجد له نشاط فعلي على هذا الجهاز. */
data class HiddenSettingMatch(
    val spec: HiddenSettingSpec,
    val packageName: String,
    val activityName: String,
)

/**
 * القائمة المعلنة. الترتيب هنا هو ترتيب العرض، وأسبقية الحزمة داخل كل إدخال هي أسبقية
 * الاكتشاف. ولا يُعرض إدخال لم يوجد له نشاط حقيقي، فلا صفوف وهمية (ADR-07).
 */
object HiddenSettingsCatalog {
    private val AOSP = listOf("com.android.settings")
    private val AOSP_AND_SYSTEM_UI = listOf("com.android.settings", "com.android.systemui")
    private val SETTINGS_WITH_OEM = listOf(
        "com.android.settings",
        "com.miui.securitycenter",
        "com.samsung.android.settings",
    )
    private val ENGINEER_MODE_PACKAGES = listOf(
        "com.oplus.engineermode",
        "com.mediatek.engineermode",
        "com.samsung.android.settings",
        "com.miui.securitycenter",
    )

    val specs: List<HiddenSettingSpec> = listOf(
        HiddenSettingSpec(
            key = HiddenSettingsKey.RadioInfo,
            packages = SETTINGS_WITH_OEM,
            patterns = listOf("RadioInfo"),
            risk = HiddenSettingRisk.Advanced,
        ),
        HiddenSettingSpec(
            key = HiddenSettingsKey.TestingSettings,
            packages = SETTINGS_WITH_OEM,
            patterns = listOf("TestingSettings"),
            risk = HiddenSettingRisk.Advanced,
        ),
        HiddenSettingSpec(
            key = HiddenSettingsKey.NotificationHistory,
            packages = SETTINGS_WITH_OEM,
            patterns = listOf("NotificationHistory"),
        ),
        HiddenSettingSpec(
            key = HiddenSettingsKey.RunningServices,
            packages = AOSP,
            patterns = listOf("RunningServices"),
        ),
        HiddenSettingSpec(
            key = HiddenSettingsKey.MemorySettings,
            packages = AOSP,
            patterns = listOf("MemorySettings"),
        ),
        HiddenSettingSpec(
            key = HiddenSettingsKey.DemoMode,
            packages = AOSP_AND_SYSTEM_UI,
            patterns = listOf("DemoMode"),
        ),
        HiddenSettingSpec(
            key = HiddenSettingsKey.NightDisplay,
            packages = AOSP,
            patterns = listOf("NightDisplay"),
        ),
        HiddenSettingSpec(
            key = HiddenSettingsKey.NotificationStation,
            packages = AOSP,
            patterns = listOf("NotificationStation"),
        ),
        HiddenSettingSpec(
            key = HiddenSettingsKey.UsageAccess,
            packages = AOSP,
            patterns = listOf("UsageAccess"),
        ),
        HiddenSettingSpec(
            key = HiddenSettingsKey.PremiumSms,
            packages = AOSP,
            patterns = listOf("PremiumSms"),
            risk = HiddenSettingRisk.Advanced,
        ),
        HiddenSettingSpec(
            key = HiddenSettingsKey.EngineerMode,
            packages = ENGINEER_MODE_PACKAGES,
            patterns = listOf("EngineerMode", "EngineeringMode"),
            risk = HiddenSettingRisk.Advanced,
        ),
    )
}

/**
 * الاكتشاف: من أنشطة **مثبّتة فعلًا** إلى إعدادات معروفة، بلا افتعال مكوّنات.
 *
 * - ترتيب النتيجة = ترتيب الكتالوج.
 * - أسبقية الحزمة = ترتيب `spec.packages`، ثم الاسم أبجديًّا ليكون القرار حتميًّا.
 * - مكوّن واحد لا يخدم إعدادين: أول إدخال في الكتالوج يفوز، فلا يظهر الصفّ نفسه مرتين.
 */
object HiddenSettingsDiscovery {
    fun discover(
        specs: List<HiddenSettingSpec> = HiddenSettingsCatalog.specs,
        installed: List<InstalledActivity>,
    ): List<HiddenSettingMatch> {
        if (installed.isEmpty()) return emptyList()
        val byPackage = installed.groupBy { it.packageName }
        val used = HashSet<String>()
        val matches = ArrayList<HiddenSettingMatch>(specs.size)
        for (spec in specs) {
            val candidates = spec.packages.asSequence()
                .flatMap { pkg -> byPackage[pkg].orEmpty().asSequence() }
                .filter { activity ->
                    spec.patterns.any { pattern ->
                        activity.activityName.contains(pattern, ignoreCase = true)
                    }
                }
                .sortedWith(
                    compareBy(
                        { spec.packages.indexOf(it.packageName) },
                        { it.activityName },
                    )
                )
            val match = candidates.firstOrNull { activity ->
                used.add(activity.packageName + "/" + activity.activityName)
            } ?: continue
            matches += HiddenSettingMatch(
                spec = spec,
                packageName = match.packageName,
                activityName = match.activityName,
            )
        }
        return matches
    }
}
