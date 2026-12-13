/*
 * Copyright (C) 2026 Nader Magdy. All rights reserved.
 *
 * MaxManager proprietary source. See LICENSE at the repository root: this file is
 * MaxManager-owned and carries no third-party licence obligations.
 */

package nd.max.core.gamespace

import nd.max.core.privilege.PrivilegeLevel

/**
 * عقد الفصل والربط بين **مساحة الألعاب (Game Space)** و**محرك العتاد (MaxManager)**.
 *
 * ### لماذا وُجد هذا العقد؟
 * لفصل تطوير ونشر مساحة الألعاب كتطبيق مستقل (`nd.max.gamespace`) يعمل لأي مستخدم
 * بدون Root (أو مع Shizuku)، مع إمكانية ربطه تلقائيًا بـ MaxManager (`nd.max`) حين يكون
 * مثبّتًا على الجهاز لفتح قدرات العتاد العميقة (ترددات CPU/GPU، أوضاع Max AI، تجاوز الشحن،
 * والرفيق الجذري) عبر قناة IPC موقَّعة بمفتاح التوقيع نفسه (`signature`).
 *
 * ### قاعدة الصدق (ADR-07)
 * الوضع الافتراضي داخل تطبيق MaxManager الموحد هو [InProcessMaxManagerBridge]،
 * وحين يُبنى موديول `:gamespace` المستقل يُسجَّل [StandaloneGameSpaceBridge] أو عميل IPC
 * عبر [GameSpaceHost.install] في `Application.onCreate()` دون تعديل أي شاشة واجهة.
 */
object GameSpaceBridgeContract {
    const val PROTOCOL_VERSION = 1

    /** معرّف حزمة تطبيق المحرك (MaxManager). */
    const val MAX_MANAGER_PACKAGE = "nd.max"

    /** معرّف حزمة تطبيق مساحة الألعاب المستقل عند النشر المنفصل. */
    const val GAMESPACE_PACKAGE = "nd.max.gamespace"

    /** فعل الربط للخدمة العابرة للتطبيقات (Bound Service). */
    const val ACTION_BIND_BRIDGE = "nd.max.action.GAMESPACE_BRIDGE"

    /** صلاحية بمستوى التوقيع (`protectionLevel="signature"`) تمنع أي تطبيق غريب من الربط. */
    const val PERMISSION_BRIDGE = "nd.max.permission.GAMESPACE_BRIDGE"

    // ── رموز رسائل البروتوكول عبر Messenger ────────────────────────
    const val MSG_PING = 1
    const val MSG_READ_CONTROLS = 2
    const val MSG_APPLY_PROFILE = 3
    const val MSG_SET_BYPASS = 4
    const val MSG_TOUCH_STATE = 5
    const val MSG_SET_TOUCH = 6
    const val MSG_SYNC_ARMED = 7

    // ── مفاتيح الحزمة (Bundle Keys) ────────────────────────────────
    const val KEY_PROTOCOL_VERSION = "protocol_version"
    const val KEY_OK = "ok"
    const val KEY_PROFILE = "profile"
    const val KEY_AUTO = "auto"
    const val KEY_BYPASS = "bypass"
    const val KEY_ENABLED = "enabled"
    const val KEY_AVAILABLE = "available"
    const val KEY_PACKAGES = "packages"
    const val KEY_REASON = "reason"
    const val KEY_WROTE = "wrote"
}

/**
 * وضع تشغيل مساحة الألعاب المقيس فعليًا في لحظة التشغيل — **دالة نقية تُقاس على JVM**.
 */
sealed interface GameSpaceHostMode {
    /** تطبيق مستقل بلا امتيازات إضافية: المكتبة، اللوحات، Crosshair، تسجيل الشاشة، المذكرات. */
    data object StandaloneBasic : GameSpaceHostMode

    /** تطبيق مستقل مع Shizuku / ADB Shell: يضيف DND، Wi-Fi/Data، تغيير الدقة، اللقطات. */
    data object StandaloneShizuku : GameSpaceHostMode

    /** مرتبط بمحرك MaxManager (داخل العملية نفسها أو عبر IPC): يفتح العتاد العميق وMax AI. */
    data class MaxManagerLinked(
        val inProcess: Boolean,
        val protocolVersion: Int = GameSpaceBridgeContract.PROTOCOL_VERSION,
    ) : GameSpaceHostMode
}

/**
 * قواعد حسم وضع التشغيل من الحقائق المقيسة وحدها (بلا Android).
 */
object GameSpaceHostResolver {
    fun resolve(
        inProcessMaxManager: Boolean,
        externalMaxManagerBound: Boolean,
        privilegeLevel: PrivilegeLevel,
        protocolVersion: Int = GameSpaceBridgeContract.PROTOCOL_VERSION,
    ): GameSpaceHostMode = when {
        inProcessMaxManager -> GameSpaceHostMode.MaxManagerLinked(inProcess = true, protocolVersion = protocolVersion)
        externalMaxManagerBound -> GameSpaceHostMode.MaxManagerLinked(inProcess = false, protocolVersion = protocolVersion)
        privilegeLevel.atLeast(PrivilegeLevel.SHIZUKU) -> GameSpaceHostMode.StandaloneShizuku
        else -> GameSpaceHostMode.StandaloneBasic
    }

    /** هل هذه النسخة متوافقة مع عقد الربط؟ */
    fun isProtocolCompatible(remoteVersion: Int): Boolean =
        remoteVersion == GameSpaceBridgeContract.PROTOCOL_VERSION
}

/**
 * واجهة المضيف التي تعزل Game Space عن تفاصيل `core.hardware` و`core.daemon` و`MaxManagerProps`.
 *
 * أي عملية غير متاحة في الوضع المستقل تُعيد قيمة سلبية/فارغة صريحة (لا استثناء ولا نجاح وهمي).
 */
interface GameSpaceHostBridge {
    val inProcessMaxManager: Boolean
    val externalMaxManagerBound: Boolean

    fun readPanelControlState(): PanelControlState
    fun applyPerformanceProfile(profileId: String, autoKnown: Boolean? = null): Boolean
    fun setBypassCharging(enabled: Boolean): Boolean
    fun syncSidePanelArmed(enabledPackages: Set<String>): SidePanelArmedStore.Outcome

    fun isTouchBoostAvailable(): Boolean
    fun isTouchBoostOn(): Boolean
    fun setTouchBoost(enabled: Boolean)

    fun prewarmPanelClocks()
    fun readPanelClocks(onPartial: ((PanelClocks) -> Unit)? = null): PanelClocks
}

/**
 * تنفيذ الوضع المستقل (عندما لا يكون MaxManager مثبّتًا أو غير مرتبط).
 * يعلن عدم توفر تحكم العتاد الجذري بصدق دون لمس أي ملف جذر.
 */
object StandaloneGameSpaceBridge : GameSpaceHostBridge {
    override val inProcessMaxManager: Boolean = false
    override val externalMaxManagerBound: Boolean = false

    override fun readPanelControlState(): PanelControlState =
        PanelControlState(profile = null, auto = false, bypass = BypassState.Unsupported)

    override fun applyPerformanceProfile(profileId: String, autoKnown: Boolean?): Boolean = false

    override fun setBypassCharging(enabled: Boolean): Boolean = false

    override fun syncSidePanelArmed(enabledPackages: Set<String>): SidePanelArmedStore.Outcome =
        SidePanelArmedStore.Outcome(
            ok = true,
            reason = "standalone-local-only",
            packages = enabledPackages.size,
            wrote = false,
        )

    override fun isTouchBoostAvailable(): Boolean = false

    override fun isTouchBoostOn(): Boolean = false

    override fun setTouchBoost(enabled: Boolean) = Unit

    override fun prewarmPanelClocks() = Unit

    override fun readPanelClocks(onPartial: ((PanelClocks) -> Unit)?): PanelClocks = PanelClocks()
}

/**
 * نقطة الوصول الوحيدة للمضيف النشط.
 *
 * داخل MaxManager الموحد يُضبط تلقائيًا إلى [InProcessMaxManagerBridge] (الذي يفوّض للمسارات
 * القائمة بلا تغيير سلوك). وعند فصل موديول `:gamespace` يُستبدل بـ [StandaloneGameSpaceBridge]
 * أو عميل IPC عند الإقلاع.
 */
object GameSpaceHost {
    @Volatile
    private var active: GameSpaceHostBridge = InProcessMaxManagerBridge

    fun bridge(): GameSpaceHostBridge = active

    fun install(bridge: GameSpaceHostBridge) {
        active = bridge
    }

    fun resetToDefault() {
        active = InProcessMaxManagerBridge
    }

    fun mode(privilegeLevel: PrivilegeLevel): GameSpaceHostMode = GameSpaceHostResolver.resolve(
        inProcessMaxManager = active.inProcessMaxManager,
        externalMaxManagerBound = active.externalMaxManagerBound,
        privilegeLevel = privilegeLevel,
    )
}

/**
 * الجسر الافتراضي داخل تطبيق MaxManager الحالي — يحافظ على نفس المسارات القائمة بحرفيتها.
 */
private object InProcessMaxManagerBridge : GameSpaceHostBridge {
    override val inProcessMaxManager: Boolean = true
    override val externalMaxManagerBound: Boolean = false

    override fun readPanelControlState(): PanelControlState = PanelControls.readDirect()

    override fun applyPerformanceProfile(profileId: String, autoKnown: Boolean?): Boolean =
        PanelControls.applyProfileDirect(profileId, autoKnown)

    override fun setBypassCharging(enabled: Boolean): Boolean =
        PanelControls.setBypassDirect(enabled)

    override fun syncSidePanelArmed(enabledPackages: Set<String>): SidePanelArmedStore.Outcome =
        SidePanelArmedStore.syncDirect(enabledPackages)

    override fun isTouchBoostAvailable(): Boolean = PanelToggles.touchAvailableDirect()

    override fun isTouchBoostOn(): Boolean = PanelToggles.touchOnDirect()

    override fun setTouchBoost(enabled: Boolean) = PanelToggles.setTouchDirect(enabled)

    override fun prewarmPanelClocks() = PanelClockReader.prewarmDirect()

    override fun readPanelClocks(onPartial: ((PanelClocks) -> Unit)?): PanelClocks =
        PanelClockReader.readDirect(onPartial)
}
