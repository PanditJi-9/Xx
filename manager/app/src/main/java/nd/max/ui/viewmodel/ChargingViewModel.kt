/*
 * Copyright (C) 2026-2027 Zexshia
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package nd.max.ui.viewmodel

import nd.max.MaxManagerProps
import nd.max.core.diagnostics.DiagnosticCenter
import nd.max.core.hardware.ChargingHardwareBackend

import android.content.Context
import android.provider.Settings
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.topjohnwu.superuser.Shell
import nd.max.core.hardware.RootFileAccess
import nd.max.ui.design.MAX_VALUE_UNAVAILABLE
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import nd.max.core.platform.PropertyUtils

/**
 * The device's own charging state, as a code rather than a sentence.
 *
 * It replaces the English literal that the old battery screen built inline
 * ("Charging"/"Discharging"/…), which was untranslatable and mixed into an
 * Arabic UI.
 */
enum class BatteryStatus { Charging, Discharging, Full, NotCharging, Unknown }

/**
 * The kernel/BatteryManager verdict on the pack's condition.
 *
 * Deliberately separate from [ChargingViewModel.batteryHealthPercent]: that one
 * is our own ratio (full ÷ design), and this one is the driver's opinion. When
 * they disagree the user should see both, not one of them silently chosen.
 */
enum class BatteryHealthVerdict { Good, Overheat, Dead, OverVoltage, Cold, Unknown }

/**
 * مفتاح موفّر البطارية في `Settings.Global` — **نصًّا لأن الـSDK العام لا يعلن ثابته**
 * (أمسكها `compileReleaseKotlin`: `Unresolved reference 'LOW_POWER'` في ثابت الـSDK).
 * وهو **المفتاح نفسه** الذي تقرؤه `settings get global low_power` حرفيًّا — فلا يتغيّر
 * المعنى ولا المصدر، وإنما الطريق: قراءة من الـContentResolver بدل رحلة صدفة.
 */
private const val LOW_POWER_KEY = "low_power"

/** مفاتيح إعدادات الطاقة الثانوية في `Settings.Global` بأسمائها النصّية. */
private const val LOW_POWER_TRIGGER_KEY = "low_power_trigger_level"
private const val ADAPTIVE_BATTERY_KEY = "adaptive_battery_management_enabled"
private const val APP_STANDBY_KEY = "app_standby_enabled"

class ChargingViewModel : ViewModel() {

    companion object {
        // power_supply node names vary (battery/bms/main), so we probe a few.
        private val BATTERY_DIRS = listOf(
            "/sys/class/power_supply/battery",
            "/sys/class/power_supply/bms"
        )
        private val FAST_CHARGE_CURRENT_CANDIDATES = listOf(
            "constant_charge_current_max",
            "fast_charge_current_max",
            "input_current_limit"
        )
        // Xiaomi's silicon-carbon battery boost charging node ("sic_mode"), seen
        // exposed under a few different power_supply/proc locations depending on
        // the platform (Qualcomm vs MediaTek) and MIUI/HyperOS version.
        private val SIC_MODE_CANDIDATES = listOf(
            "/sys/class/power_supply/battery/sic_mode",
            "/sys/class/power_supply/bms/sic_mode",
            "/sys/class/qcom-battery/sic_mode",
            "/proc/mtk_battery_cmd/sic_mode"
        )
        private const val SIC_MODE_BOOST_VALUE = "8"
        private const val SIC_MODE_OFF_VALUE = "0"
        private const val PROP_FASTCHG_MA = MaxManagerProps.Charging.FASTCHARGE_MA
        private const val PROP_SIC_BOOST = MaxManagerProps.Mali.SIC_BOOST
        private const val PROP_CHARGE_LIMIT = MaxManagerProps.Charging.CHARGE_LIMIT_PERCENT
        // Most common node for MIUI/HyperOS and several AOSP-derived kernels; a
        // percentage 0-100 written here stops charging once capacity reaches it.
        private const val CHARGE_LIMIT_NODE_NAME = "charge_control_limit"
        private const val CHARGE_LIMIT_DEFAULT_ON_PERCENT = 80
        private const val CHARGE_LIMIT_DISABLED_PERCENT = 100
        // عقدتان تدعمان الشاحن على أجهزة مختلفة: بعض النوى تعلن خطوة الشحن، وبعضها يوقف الإدخال
        // بدل حدّ النسبة. وجودهما يُقاس عند فتح الشاشة، ولا يُفترض.
        private const val STEP_CHARGING_NODE_NAME = "step_charging_enabled"
        private const val INPUT_SUSPEND_NODE_NAME = "input_suspend"
    }

    var isCharging by mutableStateOf(false)
        private set
    var capacityPercent by mutableStateOf(0)
        private set
    var voltageMv by mutableStateOf(0)
        private set
    /** Current into the battery in mA. Positive always means charging. */
    var currentMa by mutableStateOf(0)
        private set
    var temperatureC by mutableStateOf(0f)
        private set
    // القيمة الخامّ من عقدة النواة قد تكون `Unknown` الإنجليزية، وهي كلمة لا تُعرض في
    // واجهة عربية. فما لم تكن رمزًا حقيقيًّا (SDP · CDP · DCP · PD) تُقرأ «—» كبقية
    // مجاهيل الشاشة (ADR-07)؛ ولا يُخترع نوع شحن لم تقله النواة.
    var chargerType by mutableStateOf(MAX_VALUE_UNAVAILABLE)
        private set
    var usbConnected by mutableStateOf(false)
        private set

    var sicModeNodePath by mutableStateOf<String?>(null)
        private set
    var sicBoostEnabled by mutableStateOf(false)
        private set
    var sicModeCurrentValue by mutableStateOf<String?>(null)
        private set

    var stepChargingNodePath by mutableStateOf<String?>(null)
        private set
    var stepChargingEnabled by mutableStateOf(false)
        private set
    var inputSuspendNodePath by mutableStateOf<String?>(null)
        private set
    var inputSuspendEnabled by mutableStateOf(false)
        private set

    var fastChargeAvailable by mutableStateOf(false)
        private set
    var fastChargeNodePath by mutableStateOf<String?>(null)
        private set
    var fastChargeMaxMa by mutableStateOf(0)
        private set
    var fastChargeCurrentMa by mutableStateOf(0)
        private set

    /** Wear level as a percentage of design capacity (charge_full / charge_full_design). Null if unreadable. */
    var batteryHealthPercent by mutableStateOf<Int?>(null)
        private set
    var cycleCount by mutableStateOf<Int?>(null)
        private set
    var batteryTechnology by mutableStateOf("-")
        private set

    /** What the node says right now. Always a code; the screen owns the wording. */
    var batteryStatus by mutableStateOf(BatteryStatus.Unknown)
        private set
    /** The driver's own verdict on the pack, read once. Independent of our own ratio. */
    var healthVerdict by mutableStateOf(BatteryHealthVerdict.Unknown)
        private set
    /** Nameplate capacity, so a worn pack can be read against what it was built as. */
    var designCapacityMah by mutableStateOf<Int?>(null)
        private set
    /** Capacity the pack reports as full right now. */
    var fullCapacityMah by mutableStateOf<Int?>(null)
        private set

    var chargeLimitSupported by mutableStateOf(false)
        private set
    var chargeLimitNodePath by mutableStateOf<String?>(null)
        private set
    /** 100 means "no limit" (charge to full); anything below is the enabled cutoff. */
    var chargeLimitPercent by mutableStateOf(CHARGE_LIMIT_DISABLED_PERCENT)
        private set

    var batterySaverEnabled by mutableStateOf(false)
        private set
    var lowPowerTriggerLevel by mutableStateOf(0)
        private set
    var adaptiveBatteryEnabled by mutableStateOf(true)
        private set
    var appStandbyEnabled by mutableStateOf(true)
        private set

    private var batteryDir: String? = null
    private var pollJob: kotlinx.coroutines.Job? = null

    /**
     * فتح الشاشة: **ثلاث رحلات صدفة أُزيلت من مسار الأوّل** (عطب سرعة مُبلَّغ عنه).
     *
     * وكانت هنا ثلاث مرّات `Shell.cmd("test -e … && echo 1 || echo 0")` لسؤال **وجود عقدة**،
     * و`Shell.cmd("settings get global low_power")` لسؤال **حالة المنصّة** — وكلّها في
     * الصدفة الواحدة المُسلسَلة التي تنتظر خلفها الشاشات. والبديلان ليسا ترجيحًا: سؤال الوجود
     * تجيبه الطبقة الموحّدة `RootFileAccess` (نفسها المستعملة في أعلاه بسطرين)، وسؤال موفّر
     * البطارية تجيبه المنصّة من **المفتاح نفسه** (`Settings.Global.LOW_POWER` هو ما تقرؤه
     * `settings get global low_power` حرفيًّا).
     */
    fun loadState(context: Context) {
        viewModelScope.launch(Dispatchers.IO) {
            // دور مجلد البطارية ومرشّحو عقدة الشحن السريع: كلاهما كان حلقة `test` عبر صدفة
            // لكل مرشّح — وصار سؤالًا واحدًا للقائمة كلها (دفعة أصلية ثم احتياط مصرَّح).
            batteryDir = RootFileAccess.firstExisting(BATTERY_DIRS) { it }

            val dir = batteryDir
            if (dir != null) {
                fastChargeNodePath = RootFileAccess
                    .firstExisting(FAST_CHARGE_CURRENT_CANDIDATES) { "$dir/$it" }
                fastChargeNodePath?.let { path ->
                    val maxPath = "${path}_max" // some drivers expose a *_max sibling; harmless if absent
                    fastChargeMaxMa = (RootFileAccess.read(maxPath)?.toLongOrNull()?.div(1000))
                        ?.toInt() ?: 4000
                    fastChargeAvailable = true
                }

                val limitPath = "$dir/$CHARGE_LIMIT_NODE_NAME"
                // وجود العقدة: الطبقة الموحّدة تسأل العملية أوّلًا ثم IPC ثم الصدفة — أي أن
                // القدرة محفوظة حرفيًّا، والكلفة في الحالة الشائعة بلا صدفة.
                if (RootFileAccess.exists(limitPath)) {
                    chargeLimitNodePath = limitPath
                    chargeLimitSupported = true
                }

                // العقدتان تُقرأان لا تُفترضان: الغياب يعني «غير مدعوم على هذه النواة»،
                // والقيمة الحيّة هي ما يُعرض — لا رغبة محفوظة من جلسة سابقة.
                val stepPath = "$dir/$STEP_CHARGING_NODE_NAME"
                if (RootFileAccess.exists(stepPath)) {
                    stepChargingNodePath = stepPath
                    stepChargingEnabled = RootFileAccess.read(stepPath)?.trim() == "1"
                }
                val suspendPath = "$dir/$INPUT_SUSPEND_NODE_NAME"
                if (RootFileAccess.exists(suspendPath)) {
                    inputSuspendNodePath = suspendPath
                    inputSuspendEnabled = RootFileAccess.read(suspendPath)?.trim() == "1"
                }

                loadStaticBatteryInfo(dir)
            }

            val savedMa = PropertyUtils.get(PROP_FASTCHG_MA).toIntOrNull()
            savedMa?.let { fastChargeCurrentMa = it }

            // مرشّحو SIC في **نداء واحد** للقائمة كلّها — كما في مجلد البطارية أعلاه؛
            // كانت حلقة `test -e` عبر صدفة **لكلّ مرشّح**.
            sicModeNodePath = RootFileAccess.firstExisting(SIC_MODE_CANDIDATES) { it }
            sicBoostEnabled = PropertyUtils.get(PROP_SIC_BOOST) == "1"
            if (sicBoostEnabled) applySicBoostInternal(true)

            val savedLimit = PropertyUtils.get(PROP_CHARGE_LIMIT).toIntOrNull()
            if (savedLimit != null && chargeLimitSupported) {
                chargeLimitPercent = savedLimit
                if (savedLimit < CHARGE_LIMIT_DISABLED_PERCENT) applyChargeLimitInternal(savedLimit)
            }

            // بلا صدفة وبلا جذر: المفتاح نفسه من الـContentResolver. و«غير مضبوط» يُرجع
            // `0` — وهو ما يعنيه الشرط القديم (`== "1"`) حرفيًّا.
            batterySaverEnabled = runCatching {
                Settings.Global.getInt(context.contentResolver, LOW_POWER_KEY, 0) == 1
            }.getOrDefault(false)
            lowPowerTriggerLevel = runCatching {
                Settings.Global.getInt(context.contentResolver, LOW_POWER_TRIGGER_KEY, 0)
            }.getOrDefault(0).coerceIn(0, 75)
            adaptiveBatteryEnabled = runCatching {
                Settings.Global.getInt(context.contentResolver, ADAPTIVE_BATTERY_KEY, 1) == 1
            }.getOrDefault(true)
            appStandbyEnabled = runCatching {
                Settings.Global.getInt(context.contentResolver, APP_STANDBY_KEY, 1) == 1
            }.getOrDefault(true)

            refreshStats()
            startPolling()
        }
    }

    /** Reads battery facts that don't change during a charge session, so they're read once instead of every poll tick. */
    private fun loadStaticBatteryInfo(dir: String) {
        batteryTechnology = RootFileAccess.read("$dir/technology").orEmpty().ifEmpty { "-" }
        cycleCount = readInt("$dir/cycle_count")

        val full = readLong("$dir/charge_full")
        val design = readLong("$dir/charge_full_design")
        batteryHealthPercent = if (full != null && design != null && design > 0) {
            ((full.toDouble() / design.toDouble()) * 100).toInt().coerceIn(0, 100)
        } else {
            null
        }
        // µAh on the node, mAh in the UI. `null` when the node has nothing to say —
        // never 0, which would read as "this battery holds no charge".
        designCapacityMah = design?.takeIf { it > 0 }?.div(1000)?.toInt()
        fullCapacityMah = full?.takeIf { it > 0 }?.div(1000)?.toInt()

        healthVerdict = when (
            RootFileAccess.read("$dir/health").orEmpty().lowercase()
        ) {
            "good" -> BatteryHealthVerdict.Good
            "overheat", "hot" -> BatteryHealthVerdict.Overheat
            "dead" -> BatteryHealthVerdict.Dead
            "over voltage" -> BatteryHealthVerdict.OverVoltage
            "cold" -> BatteryHealthVerdict.Cold
            else -> BatteryHealthVerdict.Unknown
        }
    }

    private fun refreshStats() {
        val dir = batteryDir ?: return
        capacityPercent = readInt("$dir/capacity") ?: capacityPercent
        voltageMv = (readLong("$dir/voltage_now")?.div(1000))?.toInt() ?: voltageMv
        temperatureC = (readInt("$dir/temp")?.div(10f)) ?: temperatureC
        val status = RootFileAccess.read("$dir/status").orEmpty()
        batteryStatus = when (status.lowercase()) {
            "charging" -> BatteryStatus.Charging
            "discharging" -> BatteryStatus.Discharging
            "full" -> BatteryStatus.Full
            "not charging" -> BatteryStatus.NotCharging
            else -> BatteryStatus.Unknown
        }
        isCharging = status.equals("Charging", ignoreCase = true) || status.equals("Full", ignoreCase = true)

        // Kernels disagree on current_now polarity: many report a negative value
        // while current enters the battery. The UI contract is intentionally
        // direction-stable: positive means charging, negative means discharging.
        val rawCurrentMa = (readLong("$dir/current_now")?.div(1000))?.toInt()
        currentMa = rawCurrentMa?.let { current ->
            when {
                isCharging -> kotlin.math.abs(current)
                else -> -kotlin.math.abs(current)
            }
        } ?: currentMa

        // USB type/online live under power_supply/usb, a sibling of the battery node.
        // الرمز الحقيقي يُعرض كما ورد؛ وأمّا الفراغ و`Unknown` و`-` فليست نوعًا، فتُقرأ «—».
        chargerType = RootFileAccess.read("/sys/class/power_supply/usb/type")
            .orEmpty()
            .trim()
            .takeIf { token ->
                token.isNotEmpty() && token != "-" && !token.equals("Unknown", ignoreCase = true)
            }
            ?: MAX_VALUE_UNAVAILABLE
        usbConnected = RootFileAccess.read("/sys/class/power_supply/usb/online") == "1"

        fastChargeNodePath?.let { path ->
            fastChargeCurrentMa = (readLong(path)?.div(1000))?.toInt() ?: fastChargeCurrentMa
        }
        sicModeNodePath?.let { path ->
            sicModeCurrentValue = RootFileAccess.read(path)
        }
        // العقدة المقروءة هي الحقيقة الوحيدة للمفتاح: كتابة رفضها السائق أو أزالها
        // شيء آخر تُظهر نفسها خلال دورة القراءة بدل أن يبقى المفتاح معروضًا "مفعّلًا".
        // وعقدة غير مقروءة (null) لا تُغيّر الحالة — فالمجهول ليس إثباتًا ولا نفيًا.
        sicModeCurrentValue?.let { live -> sicBoostEnabled = live == SIC_MODE_BOOST_VALUE }
    }

    // المساعدان يخدمان كل قراءات هذه الشاشة (حلقة استقصاء ٣ ثوانٍ): من `cat` عبر صدفة
    // إلى الطبقة الموحّدة (أصلي ← IPC ← ملف ← صدفة) — نفس الدلالة، بلا رحلة لكل عقدة.
    private fun readInt(path: String): Int? = RootFileAccess.read(path)?.toIntOrNull()

    private fun readLong(path: String): Long? = RootFileAccess.read(path)?.toLongOrNull()

    private fun startPolling() {
        pollJob?.cancel()
        pollJob = viewModelScope.launch(Dispatchers.IO) {
            while (isActive) {
                refreshStats()
                delay(3000)
            }
        }
    }

    override fun onCleared() {
        super.onCleared()
        pollJob?.cancel()
    }

    /**
     * حكم الكتابة على الحالة والقيمة المحفوظة — من **محصّلة العتاد** لا من الطلب.
     *
     * كان الثلاثة يكتبون ثم يُضبطون الحالة والخاصية على المطلوب بلا قراءة بعده، فحدُّ
     * شحن رفضه السائق يبقى معروضًا «مفعّلًا» والجهاز يشحن إلى ١٠٠٪. والقاعدة الآن:
     * ما ثبت يُعتمد ويُحفظ · وما رُفض لا يُحفظ وتعود الحالة إلى ما كانت (فلا تغيير
     * وقع فعلًا) · وما كُتب ولم يُمكن التحقّق منه يُعتمد لكن يُسجّل صريحًا بلا ادّعاء
     * تحقّق (انظر `ChargingHardwareBackend.Verdict`).
     *
     * @return true إن كُتب الطلب (متحقَّقًا أو غير قابل للتحقق) فيُعتمد ويُحفظ.
     */
    private fun acceptChargingWrite(
        knob: String,
        path: String,
        outcome: ChargingHardwareBackend.Outcome,
    ): Boolean {
        when (outcome.verdict) {
            ChargingHardwareBackend.Verdict.REFUSED -> {
                DiagnosticCenter.record(
                    "charging",
                    "charging write refused knob=$knob path=$path requested=${outcome.requested} " +
                        "actual=${outcome.actual ?: "none"} reason=${outcome.error ?: "unknown"}",
                )
                return false
            }
            ChargingHardwareBackend.Verdict.APPLIED_UNVERIFIED -> DiagnosticCenter.record(
                "charging",
                "charging write unverifiable knob=$knob path=$path requested=${outcome.requested} " +
                    "reason=${outcome.error ?: "node-not-readable-back"}",
                level = DiagnosticCenter.Level.WARN,
            )
            ChargingHardwareBackend.Verdict.VERIFIED -> Unit
        }
        return true
    }

    fun applyFastChargeCurrentMa(ma: Int) {
        val path = fastChargeNodePath ?: return
        val previous = fastChargeCurrentMa
        fastChargeCurrentMa = ma
        viewModelScope.launch(Dispatchers.IO) {
            // العقدة بالميكروأمبير والحالة بالمليأمبير — نفس تحويل fastChargeMaxMa أعلاه.
            val outcome = ChargingHardwareBackend.write(path, (ma * 1000).toString())
            if (acceptChargingWrite("fast_charge_current", path, outcome)) {
                PropertyUtils.set(PROP_FASTCHG_MA, ma.toString())
            } else {
                // الكبح المعلن أولى من العودة: إن أعاد السائق قيمة أخرى (وهو الشائع —
                // يثبّت أقرب تردد/تيار معلن) فالمعروض يصير ما يقرؤه العتاد لا ما طلبناه.
                fastChargeCurrentMa = outcome.actual?.toLongOrNull()?.div(1000)?.toInt() ?: previous
            }
        }
    }

    fun setSicBoost(enabled: Boolean) {
        val previous = sicBoostEnabled
        sicBoostEnabled = enabled
        viewModelScope.launch(Dispatchers.IO) {
            val outcome = applySicBoostInternal(enabled)
            if (acceptChargingWrite("sic_mode", outcome.path ?: "none", outcome)) {
                PropertyUtils.set(PROP_SIC_BOOST, if (enabled) "1" else "0")
            } else {
                sicBoostEnabled = outcome.actual?.let { it == SIC_MODE_BOOST_VALUE } ?: previous
            }
        }
    }

    private fun applySicBoostInternal(enabled: Boolean): ChargingHardwareBackend.Outcome {
        val value = if (enabled) SIC_MODE_BOOST_VALUE else SIC_MODE_OFF_VALUE
        return ChargingHardwareBackend.write(sicModeNodePath, value)
    }

    /**
     * الشحن المتدرّج: عقدة منطقية يعلنها بعض السائقين.
     *
     * ولا تُحفظ الرغبة في خاصية: العقدة نفسها هي الحالة، وتُقرأ عند كل فتح. ولو حفظنا رغبة
     * ثم أُعيد تشغيل الجهاز لَعاد السائق إلى وضعه الافتراضي وبقيت الواجهة تدّعي خلافه.
     */
    fun setStepCharging(enabled: Boolean) {
        val previous = stepChargingEnabled
        stepChargingEnabled = enabled
        viewModelScope.launch(Dispatchers.IO) {
            val outcome = ChargingHardwareBackend.write(stepChargingNodePath, if (enabled) "1" else "0")
            if (!acceptChargingWrite("step_charging", outcome.path ?: "none", outcome)) {
                stepChargingEnabled = outcome.actual?.trim()?.let { it == "1" } ?: previous
            }
        }
    }

    /**
     * إيقاف إدخال الشاحن: يقطع الشحن فعليًّا حتى يُعاد إلى `0`.
     *
     * وهذا أخطر مفتاح في الشاشة، ولذلك يُعرض بوصفه الصريح: «الهاتف يتوقّف عن الشحن ما دام
     * مفعّلًا». ولا يُشغَّل تلقائيًّا ولا يُستعاد بعد الإقلاع — فالنواة تعيده إلى حالته.
     */
    fun setInputSuspend(enabled: Boolean) {
        val previous = inputSuspendEnabled
        inputSuspendEnabled = enabled
        viewModelScope.launch(Dispatchers.IO) {
            val outcome = ChargingHardwareBackend.write(inputSuspendNodePath, if (enabled) "1" else "0")
            if (!acceptChargingWrite("input_suspend", outcome.path ?: "none", outcome)) {
                inputSuspendEnabled = outcome.actual?.trim()?.let { it == "1" } ?: previous
            }
        }
    }

    /** Toggles the charge limit on/off, defaulting a fresh enable to [CHARGE_LIMIT_DEFAULT_ON_PERCENT]. */
    fun setChargeLimitEnabled(enabled: Boolean) {
        applyChargeLimit(if (enabled) CHARGE_LIMIT_DEFAULT_ON_PERCENT else CHARGE_LIMIT_DISABLED_PERCENT)
    }

    /** Sets the exact cutoff percentage; [CHARGE_LIMIT_DISABLED_PERCENT] (100) turns the limit off. */
    fun applyChargeLimit(percent: Int) {
        val previous = chargeLimitPercent
        chargeLimitPercent = percent
        viewModelScope.launch(Dispatchers.IO) {
            val outcome = applyChargeLimitInternal(percent)
            if (acceptChargingWrite("charge_limit", outcome.path ?: "none", outcome)) {
                PropertyUtils.set(PROP_CHARGE_LIMIT, percent.toString())
            } else {
                // لا تُحفظ رغبة لم تثبت على العقدة: وإلا فُعِّل الحفظ من جديد عند
                // الإقلاع التالي على قيمة السائق لم يقبلها. والمعروض يتبع الحيّ إن قُرئ.
                chargeLimitPercent = outcome.actual?.toIntOrNull() ?: previous
            }
        }
    }

    private fun applyChargeLimitInternal(percent: Int): ChargingHardwareBackend.Outcome {
        val path = chargeLimitNodePath
        return ChargingHardwareBackend.write(path, percent.toString())
    }

    private fun readGlobalSetting(key: String): String? =
        nd.max.core.platform.SettingsAccess.getDirect("global", key)
            ?: nd.max.core.privilege.RootCommands.cmd("settings get global $key").exec()
                .out.joinToString("").trim()
                .takeIf { it.isNotEmpty() && it != "null" }

    fun applyLowPowerTriggerLevel(level: Int) {
        val clamped = level.coerceIn(0, 75)
        val previous = lowPowerTriggerLevel
        lowPowerTriggerLevel = clamped
        viewModelScope.launch(Dispatchers.IO) {
            nd.max.core.platform.SettingsAccess.put("global", LOW_POWER_TRIGGER_KEY, clamped.toString())
            delay(120)
            val actual = readGlobalSetting(LOW_POWER_TRIGGER_KEY)?.toIntOrNull()?.coerceIn(0, 75)
            lowPowerTriggerLevel = actual ?: previous
        }
    }

    fun setAdaptiveBattery(enabled: Boolean) {
        val previous = adaptiveBatteryEnabled
        adaptiveBatteryEnabled = enabled
        viewModelScope.launch(Dispatchers.IO) {
            val desired = if (enabled) "1" else "0"
            nd.max.core.platform.SettingsAccess.put("global", ADAPTIVE_BATTERY_KEY, desired)
            delay(120)
            val actual = readGlobalSetting(ADAPTIVE_BATTERY_KEY)
            adaptiveBatteryEnabled = actual?.let { it == "1" } ?: previous
        }
    }

    fun setAppStandby(enabled: Boolean) {
        val previous = appStandbyEnabled
        appStandbyEnabled = enabled
        viewModelScope.launch(Dispatchers.IO) {
            val desired = if (enabled) "1" else "0"
            nd.max.core.platform.SettingsAccess.put("global", APP_STANDBY_KEY, desired)
            delay(120)
            val actual = readGlobalSetting(APP_STANDBY_KEY)
            appStandbyEnabled = actual?.let { it == "1" } ?: previous
        }
    }

    fun setBatterySaver(enabled: Boolean) {
        viewModelScope.launch(Dispatchers.IO) {
            val value = if (enabled) "1" else "0"
            nd.max.core.platform.SettingsAccess.put("global", "low_power", value)
            // القراءة بواجهة المنصّة أوّلًا (بلا جذر)، والصدفة إن لم تُضبط/رُفضت — كما كانت.
            var live = nd.max.core.platform.SettingsAccess.getDirect("global", "low_power")
                ?: nd.max.core.privilege.RootCommands.cmd("settings get global low_power").exec().out.joinToString("").trim()
            if (live != value) {
                nd.max.core.privilege.RootCommands.cmd("cmd power set-mode ${if (enabled) 1 else 0}").exec()
                live = nd.max.core.platform.SettingsAccess.getDirect("global", "low_power")
                    ?: nd.max.core.privilege.RootCommands.cmd("settings get global low_power").exec().out.joinToString("").trim()
            }
            withContext(Dispatchers.Main) { batterySaverEnabled = live == value }
        }
    }
}
