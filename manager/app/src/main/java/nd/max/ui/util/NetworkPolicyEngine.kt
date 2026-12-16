/*
 * Copyright (C) 2026-2027 MaxManager contributors
 *
 * Licensed under the Apache License, Version 2.0.
 */
package nd.max.ui.util

import android.content.Context
import android.content.pm.PackageManager
import android.net.ConnectivityManager
import android.net.NetworkCapabilities
import android.net.wifi.WifiManager
import android.os.Build
import nd.max.core.platform.SettingsAccess
import nd.max.core.privilege.PlatformShell
import nd.max.core.privilege.RootCommands
import java.io.File
import java.net.NetworkInterface

/**
 * قراءة/كتابة سياسة الشبكة التي لا تخصّ عقدة نواة واحدة:
 *
 * - **Private DNS** إعداد `Settings.Global` (الوضع + اسم المضيف)، لا عقدة sysfs.
 * - **مسح Wi-Fi في الخلفية** إعداد عامّ يقرأه ماسح المنصّة.
 * - **MTU** خاصية واجهة الشبكة النشطة، وتُقرأ من `/sys/class/net/<iface>/mtu`
 *   أو من `NetworkInterface` بعد الكتابة.
 *
 * **ولماذا ملف مستقلّ عن الشاشة:** الشاشة لا تكتب عتادًا ولا إعدادات مباشرة؛
 * تمرّ من هنا، وهذه الطبقة هي المسار المخوّل بالكتابة في `ui/util/` (ADR-11).
 *
 * **وحدود الصدق:** كل دالة كتابة تُعيد نتيجة التحقق بعد قراءة الحالة الفعلية،
 * ولا تُعيد `true` بمجرّد نجاح الأمر. وMTU يحتاج جذرًا (`ip link`)، وPrivate DNS
 * ومسح Wi-Fi قد يمرّان بإعداد المنصّة المميّز أو بالجذر حسب الجهاز.
 */
data class NetworkPolicySnapshot(
    val privateDnsSupported: Boolean,
    val privateDnsMode: String,
    val privateDnsSpecifier: String,
    val wifiScanAvailable: Boolean,
    val wifiScanEnabled: Boolean,
    val wifiEnabled: Boolean?,
    val interfaceName: String?,
    val mtu: Int?,
    val wifiScanThrottleAvailable: Boolean = false,
    val wifiScanThrottleEnabled: Boolean = true,
    val mobileDataAlwaysOnAvailable: Boolean = false,
    val mobileDataAlwaysOnEnabled: Boolean = false,
)

data class PrivateDnsProvider(val label: String, val host: String)

data class MtuOutcome(val executed: Boolean, val actual: Int?)

object NetworkPolicyEngine {

    const val MODE_OFF = "off"
    const val MODE_OPPORTUNISTIC = "opportunistic"
    const val MODE_HOSTNAME = "hostname"

    private const val PRIVATE_DNS_MODE = "private_dns_mode"
    private const val PRIVATE_DNS_SPECIFIER = "private_dns_specifier"
    private const val WIFI_SCAN_ALWAYS = "wifi_scan_always_enabled"
    private const val WIFI_SCAN_THROTTLE = "wifi_scan_throttle_enabled"
    private const val MOBILE_DATA_ALWAYS_ON = "mobile_data_always_on"
    private const val INTERFACE_PATTERN = "^[A-Za-z0-9_.:-]+$"
    /**
     * اسم مضيف DoT فقط؛ يمنع المسافات ومحارف الصدفة من الوصول إلى مسار الجذر.
     *
     * وكل لِيسانة تُقاس وحدها: تبدأ وتنتهي بحرف أو رقم، والشرطة داخلية فقط. وكان النمط يقبل
     * `bad-.example` لأن الشرطة كانت مباحة في أي موضع — وهو اسم لا تحلّه المنصّة، فالرفض قبلها
     * أوضح من كتابةٍ ترتدّ.
     */
    private const val HOST_LABEL = "[A-Za-z0-9](?:[A-Za-z0-9-]{0,61}[A-Za-z0-9])?"
    private const val HOST_PATTERN = "^(?:$HOST_LABEL\\.)*$HOST_LABEL\$"

    /** أقصى طول لاسم مضيف كامل (RFC 1035) — يُقاس مع النمط فلا يُقبل نصّ أطول. */
    private const val HOST_MAX_LENGTH = 253

    /** مزوّدون حقيقيون لـDNS-over-TLS؛ الأسماء تجارية ولا تُترجم. */
    val providers = listOf(
        PrivateDnsProvider("Cloudflare", "one.one.one.one"),
        PrivateDnsProvider("Google", "dns.google"),
        PrivateDnsProvider("AdGuard", "dns.adguard-dns.com"),
        PrivateDnsProvider("Quad9", "dns.quad9.net"),
    )

    /** قيم MTU الشائعة فقط؛ القيمة الحرة تحتاج شرحًا وتحققًا مستقلًّا. */
    val mtuPresets = listOf(1500, 1492, 1460, 1420)

    fun snapshot(context: Context): NetworkPolicySnapshot {
        val privateDnsSupported = Build.VERSION.SDK_INT >= Build.VERSION_CODES.P
        val mode = if (privateDnsSupported) {
            SettingsAccess.getDirect("global", PRIVATE_DNS_MODE) ?: MODE_OFF
        } else {
            MODE_OFF
        }
        val specifier = if (privateDnsSupported) {
            SettingsAccess.getDirect("global", PRIVATE_DNS_SPECIFIER).orEmpty()
        } else {
            ""
        }
        val iface = activeInterface(context)
        val throttleAvailable = Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q
        val mobileAvailable = runCatching {
            context.packageManager.hasSystemFeature(PackageManager.FEATURE_TELEPHONY)
        }.getOrDefault(false)
        return NetworkPolicySnapshot(
            privateDnsSupported = privateDnsSupported,
            privateDnsMode = mode,
            privateDnsSpecifier = specifier,
            wifiScanAvailable = Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q,
            wifiScanEnabled = SettingsAccess.getDirect("global", WIFI_SCAN_ALWAYS) == "1",
            wifiEnabled = wifiEnabled(context),
            interfaceName = iface,
            mtu = iface?.let(::readMtu),
            // مفتاح أندرويد الافتراضي مفعّل (`1`) إن لم يكن مضبوطًا.
            wifiScanThrottleAvailable = throttleAvailable,
            wifiScanThrottleEnabled = if (throttleAvailable) {
                (SettingsAccess.getDirect("global", WIFI_SCAN_THROTTLE) ?: "1") == "1"
            } else {
                true
            },
            mobileDataAlwaysOnAvailable = mobileAvailable,
            mobileDataAlwaysOnEnabled = mobileAvailable &&
                SettingsAccess.getDirect("global", MOBILE_DATA_ALWAYS_ON) == "1",
        )
    }

    /**
     * يكتب الوضع واسم المضيف ثم يقرأهما. و`off`/`opportunistic` يحاولان تفريغ
     * اسم المضيف، لكن الفشل في التفريغ وحده لا يُسقط نجاح الوضع لأن المنصّة تتجاهله.
     */
    fun isValidPrivateDnsHost(host: String): Boolean =
        host.length in 1..HOST_MAX_LENGTH && Regex(HOST_PATTERN).matches(host)

    fun setPrivateDns(mode: String, specifier: String): Boolean {
        if (mode !in setOf(MODE_OFF, MODE_OPPORTUNISTIC, MODE_HOSTNAME)) return false
        val host = specifier.trim()
        if (mode == MODE_HOSTNAME && !isValidPrivateDnsHost(host)) return false

        // اسم المضيف أولًا: كتابة الوضع وحده قد تترك لحظة `hostname` بلا مضيف.
        val specifierWritten = if (mode == MODE_HOSTNAME) {
            SettingsAccess.put("global", PRIVATE_DNS_SPECIFIER, host)
        } else {
            true
        }
        if (mode == MODE_HOSTNAME && !specifierWritten) return false

        val modeWritten = SettingsAccess.put("global", PRIVATE_DNS_MODE, mode)
        if (mode != MODE_HOSTNAME) {
            SettingsAccess.put("global", PRIVATE_DNS_SPECIFIER, "")
        }

        Thread.sleep(150)
        val actualMode = SettingsAccess.getDirect("global", PRIVATE_DNS_MODE)
        val actualSpecifier = SettingsAccess.getDirect("global", PRIVATE_DNS_SPECIFIER).orEmpty()
        return modeWritten &&
            specifierWritten &&
            actualMode == mode &&
            (mode != MODE_HOSTNAME || actualSpecifier == host)
    }

    fun setWifiScan(enabled: Boolean): Boolean {
        val desired = if (enabled) "1" else "0"
        val written = SettingsAccess.put("global", WIFI_SCAN_ALWAYS, desired)
        Thread.sleep(120)
        // غياب المفتاح يعني الافتراضي «متوقف» لا «لم يتغيّر»؛ وإلا أُعلن فشل كاذب للإيقاف.
        val actual = SettingsAccess.getDirect("global", WIFI_SCAN_ALWAYS) ?: "0"
        return written && actual == desired
    }

    fun setWifiScanThrottle(enabled: Boolean): Boolean {
        val desired = if (enabled) "1" else "0"
        val written = SettingsAccess.put("global", WIFI_SCAN_THROTTLE, desired)
        Thread.sleep(120)
        // غياب المفتاح = الافتراضي مفعّل (`1`) كما في قراءة اللقطة.
        val actual = SettingsAccess.getDirect("global", WIFI_SCAN_THROTTLE) ?: "1"
        return written && actual == desired
    }

    fun setMobileDataAlwaysOn(enabled: Boolean): Boolean {
        val desired = if (enabled) "1" else "0"
        val written = SettingsAccess.put("global", MOBILE_DATA_ALWAYS_ON, desired)
        Thread.sleep(120)
        val actual = SettingsAccess.getDirect("global", MOBILE_DATA_ALWAYS_ON)
        return written && actual == desired
    }

    /**
     * يوقف Wi-Fi ثم يعيده. لا يُنفَّذ إن كان Wi-Fi متوقفًا أصلًا، لأن العملية
     * ليست «تشغيلًا» بل إعادة تشغيل. والتحقق النهائي من الحالة الحيّة لا من رمز الأمر.
     */
    fun restartWifi(context: Context): Boolean {
        if (wifiEnabled(context) != true) return false
        if (!setWifiEnabled("disabled")) return false
        Thread.sleep(900)
        if (wifiEnabled(context) != false) {
            // إن تأخّر الإيقاف أو لم يقع، لا نترك Wi-Fi في حالة غير معروفة.
            setWifiEnabled("enabled")
            return false
        }
        if (!setWifiEnabled("enabled")) return false
        Thread.sleep(1_400)
        return wifiEnabled(context) == true
    }

    private fun setWifiEnabled(state: String): Boolean {
        val platform = PlatformShell.exec("cmd wifi set-wifi-enabled $state")
        if (platform?.ok == true) return true
        val command = if (state == "enabled") "svc wifi enable" else "svc wifi disable"
        return RootCommands.cmd(command).exec().isSuccess
    }

    /**
     * يغيّر MTU الواجهة ويعيد القيمة المقروءة. `executed` تعني أن الأمر نجح،
     * لكن الحكم النهائي في الواجهة هو `actual == value` لا رمز الخروج.
     */
    fun setMtu(interfaceName: String, value: Int): MtuOutcome {
        if (!Regex(INTERFACE_PATTERN).matches(interfaceName) || value !in 576..9000) {
            return MtuOutcome(false, readMtu(interfaceName))
        }
        val result = RootCommands.cmd("ip link set dev $interfaceName mtu $value").exec()
        if (!result.isSuccess) return MtuOutcome(false, readMtu(interfaceName))
        Thread.sleep(150)
        return MtuOutcome(true, readMtu(interfaceName))
    }

    /**
     * واجهة Wi-Fi النشطة فقط؛ MTU بيانات الجوال لا يُعرض لأن قيمة خاطئة فيه
     * تقطع الاتصال ولا يملك المستخدم مسار استعادة واضحًا.
     */
    fun activeInterface(context: Context): String? {
        val manager = context.getSystemService(ConnectivityManager::class.java) ?: return null
        val network = manager.activeNetwork ?: return null
        val capabilities = manager.getNetworkCapabilities(network) ?: return null
        if (!capabilities.hasTransport(NetworkCapabilities.TRANSPORT_WIFI)) return null
        return manager.getLinkProperties(network)?.interfaceName
    }

    /** القراءة من العقدة أولًا، ثم من كائن الواجهة؛ وكلتاهما بلا كتابة. */
    fun readMtu(interfaceName: String): Int? =
        runCatching {
            File("/sys/class/net/$interfaceName/mtu").readText().trim().toInt()
        }.getOrNull()
            ?: runCatching { NetworkInterface.getByName(interfaceName)?.mtu }.getOrNull()

    fun wifiEnabled(context: Context): Boolean? = runCatching {
        (context.getSystemService(Context.WIFI_SERVICE) as? WifiManager)?.isWifiEnabled
    }.getOrNull()
}
