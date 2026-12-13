/*
 * Copyright (C) 2026 Nader Magdy. All rights reserved.
 * Proprietary and confidential — not licensed for use, copying, or distribution
 * without prior written permission from the copyright holder.
 */
package nd.max.service

import nd.max.core.security.SecurityEnforcement
import nd.max.core.security.IntegrityCheckpoint
import android.content.Context
import android.content.Intent
import android.media.audiofx.AudioEffect
import android.media.audiofx.BassBoost
import android.media.audiofx.Equalizer
import android.media.audiofx.LoudnessEnhancer
import android.media.audiofx.Virtualizer
import android.os.Handler
import android.os.HandlerThread
import androidx.lifecycle.LifecycleService
import nd.max.R
import nd.max.core.audio.AudioEffectKind
import nd.max.core.audio.AudioEffectSession
import nd.max.core.audio.AudioApplyAttempt
import nd.max.core.audio.AudioApplyVerification
import nd.max.core.audio.AudioSessionTracker
import nd.max.core.audio.AudioSoundPreset
import nd.max.core.audio.audioPresetValues
import nd.max.core.audio.eqGainsForBands
import nd.max.core.audio.scaledBy
import nd.max.core.audio.strengthFromPercent
import nd.max.core.platform.EventLog
import nd.max.ui.util.AudioEffectPrefs
import java.util.concurrent.ConcurrentHashMap

/**
 * خدمة معالجة واستمرار مؤثرات الصوت الحية في الخلفية (`AudioEffectService`).
 *
 * **محرك الجلسات الشامل (Universal Audio Engine):**
 * يضمن تطبيق المؤثرات الصوتية على كافة الهواتف (Snapdragon و MediaTek) بدون استثناء:
 * 1. يستمع لتغيرات جلسات تشغيل الصوت لحظياً عبر [AudioSessionTracker].
 * 2. يطبق المعادل ومضخم الجهير والصوت المحيطي ومضخم الصوت على كل جلسة فور بدء العزف.
 * 3. يربط الجلسة العامة (0) بالتوازي للأجهزة التي تدعم المعالجة الشاملة.
 * 4. يتيح التحديث الفوري المباشر من واجهة المستخدم دون أي تقطيع في الصوت.
 */
class AudioEffectService : LifecycleService() {

    companion object {
        /**
         * هل الخدمة حيّة الآن؟ تُقرأ من خيط التطبيق وخيط التطبيقية معًا، فتُعلَن `@Volatile`.
         */
        @Volatile
        var isRunning = false
            private set

        /**
         * تمكين المحرّك. الافتراضي **false** لا true: إعلانُ «مُمكَّن» قبل أن يبدأ شيء كان
         * يكذب على الواجهة (نبض التبويب، مقابض فعّالة) وعلى المستخدم. ومن بدأ فعلًا يكتبها true.
         */
        @Volatile
        var masterEnabled: Boolean = false
            private set

        @Volatile
        var activePreset: AudioSoundPreset = AudioSoundPreset.OFF
            private set

        @Volatile
        var activeIntensity: Int = 50
            private set

        @Volatile
        var manualEqBands: List<Int> = List(10) { 0 }
            private set

        @Volatile
        var bassBoostPercent: Int = 0
            private set

        @Volatile
        var virtualizerPercent: Int = 0
            private set

        @Volatile
        var loudnessGainMb: Int = 0
            private set

        /**
         * عدّاد التطبيق وآخر حكمٍ قاسته الخدمة على الجلسة العامة.
         *
         * **لماذا في الخدمة لا في الواجهة:** كانت الواجهة تعقد معاملةً ثانية للمؤثّرات نفسها،
         * فتنازع الخدمة على ملكية الجلسة ٠ وتُرفض `control-not-owned-by-us`، بينما الخدمة
         * تكتب بنجاح. صارت الخدمة المالك الوحيد، وهذا الحكم (المقروء بعد كل كتابة) مرآتها.
         */
        @Volatile
        private var applyGeneration: Long = 0L

        @Volatile
        private var lastApplyVerdict: AudioApplyVerification.Verdict? = null

        fun applyReport(): Pair<Long, AudioApplyVerification.Verdict?> =
            applyGeneration to lastApplyVerdict

        const val CHANNEL_ID = "maxmanager_audio_effect_service"
        const val NOTIF_ID = 9030
        const val ACTION_START = "nd.max.service.AudioEffectService.START"
        const val ACTION_STOP = "nd.max.service.AudioEffectService.STOP"
        const val ACTION_UPDATE = "nd.max.service.AudioEffectService.UPDATE"
        const val EXTRA_PRESET = "extra_preset"
        const val EXTRA_INTENSITY = "extra_intensity"

        /** تأجيل حفظ القيم المتغيّرة بسرعة (سحب المقبض) — يمنع كتابة تفضيل لكل بكسل. */
        private const val PERSIST_DELAY_MS = 500L

        private val sessionEffects = ConcurrentHashMap<Int, MutableMap<AudioEffectKind, AudioEffectSession>>()

        /** سياق التطبيق لكتابة التفضيلات من خيط التطبيق بلا تسريب نشاط. */
        @Volatile
        private var appContext: Context? = null

        /** هل حُمّلت قيم المحرّك (من وصفة أو تفضيلات)؟ يمنع محو قيم المستخدم عند تشغيل بلا وصفة. */
        @Volatile
        private var engineLoaded = false

        /**
         * خيط واحد لتطبيق المؤثرات — لا خيط الواجهة.
         *
         * كان كل `update*` (وأثناء سحب المقبض: كل بكسل) ينادي `applyCurrentSettingsToAllSessions()`
         * **على خيط المنادي**، فيُنشئ المؤثرات ويكتبها على كل جلسة نشطة في مسار اللمس نفسه. صار
         * التطبيق يُصفّ في هذا الخيط ويُدمج (آخر طلب يُلغي ما قبله)، فالسحب لا يحجز الواجهة ولا
         * يُنشئ مؤثرًا لكل حركة. و`AudioEffect` يحتاج `Looper`، وهذا الخيط يملكه.
         */
        private val applyThread: HandlerThread by lazy {
            HandlerThread("max-audio-apply").apply { start() }
        }
        private val applyHandler: Handler by lazy { Handler(applyThread.looper) }
        private val applyRunnable = Runnable { applyNow() }
        private val persistRunnable = Runnable { persistNow() }

        private fun rememberContext(context: Context) {
            appContext = context.applicationContext
        }

        /**
         * تحميل قيم المقابض المحفوظة متى لم تكن محمّلة. لا تمسّ التمكين ولا الوصفة.
         *
         * وُجدت لأن `start` كانت تكتب الوصفة وشدّتها فقط، فمن ضبط المقابض يدويًّا ثم أُعيد تشغيل
         * العملية عاد المحرّك إلى أصفار (أو قيم وصفة) وضاع ضبطه «المُطبَّق».
         */
        private fun loadEngineFromPrefs(context: Context) {
            if (engineLoaded) return
            val saved = AudioEffectPrefs.load(context)
            manualEqBands = saved.eqBands
            bassBoostPercent = saved.bassPercent
            virtualizerPercent = saved.virtualizerPercent
            loudnessGainMb = saved.loudnessMb
            engineLoaded = true
        }

        /**
         * يُظهر قيم المقابض المحفوظة للواجهة حين لا تكون الخدمة حيّة (فتح الشاشة بعد إقلاع).
         * ولا يعيد الكتابة ولا يشغّل شيئًا — قراءة فقط.
         */
        fun restoreEngineFromPrefs(context: Context) {
            rememberContext(context)
            loadEngineFromPrefs(context)
        }

        private fun persistNow() {
            val context = appContext ?: return
            AudioEffectPrefs.save(
                context,
                enabled = masterEnabled,
                preset = activePreset,
                intensity = activeIntensity,
                eqBands = manualEqBands,
                bassPercent = bassBoostPercent,
                virtualizerPercent = virtualizerPercent,
                loudnessMb = loudnessGainMb,
            )
        }

        private fun persistSoon() {
            if (appContext == null) return
            applyHandler.removeCallbacks(persistRunnable)
            applyHandler.postDelayed(persistRunnable, PERSIST_DELAY_MS)
        }

        private fun scheduleApply() {
            applyHandler.removeCallbacks(applyRunnable)
            applyHandler.post(applyRunnable)
        }

        private fun scheduleReleaseAll() {
            applyHandler.removeCallbacks(applyRunnable)
            applyHandler.post { releaseAllEffectsNow() }
        }

        /** الوصفة تُنسخ إلى قيم المحرّك مرة واحدة، فيقرأ التطبيق ما سيُسمع لا ما كُتب في الواجهة. */
        private fun applyPresetValues(preset: AudioSoundPreset, intensity: Int) {
            val values = audioPresetValues(preset).scaledBy(intensity)
            // **عدد النطاقات يبقى عدد المحرّك:** جداول الوصفة ٧ قيم، والجهاز يعلن ٥ (بلوتوث)
            // أو ١٠. وكانت الوصفة تُسند كما هي فيصير `manualEqBands` ٧ عناصر: تُرسم ٧ نقاط
            // على محورٍ من ١٠، ويُكتب للجهاز أول ٥ من ٧ بدل منحنى ٥ نطاقات مُقحَّم. فالإقحام
            // هنا يحفظ العدد ويوزّع المنحنى على ما يعلنه الجهاز فعلًا.
            manualEqBands = if (values.eqGainsDb.isEmpty()) {
                List(manualEqBands.size) { 0 }
            } else {
                eqGainsForBands(values.eqGainsDb, manualEqBands.size)
            }
            bassBoostPercent = values.bassPercent
            virtualizerPercent = values.virtualizerPercent
            loudnessGainMb = values.loudnessMb
            engineLoaded = true
        }

        /** تحرير يدوي يفصل الوصفة: المقبض صار المصدر، لا وصفة قديمة تُعاد فوقه. */
        private fun markManualEdit() {
            activePreset = AudioSoundPreset.OFF
            engineLoaded = true
            scheduleApply()
            persistSoon()
        }

        private val trackerListener = object : AudioSessionTracker.SessionListener {
            override fun onSessionOpened(sessionId: Int, packageName: String?) {
                if (!isRunning || !masterEnabled) return
                applyHandler.post { applyCurrentSettingsToSession(sessionId) }
            }

            override fun onSessionClosed(sessionId: Int) {
                applyHandler.post { releaseSession(sessionId) }
            }
        }

        fun start(context: Context, preset: AudioSoundPreset = activePreset, intensity: Int = activeIntensity) {
            rememberContext(context)
            masterEnabled = true
            activePreset = preset
            activeIntensity = intensity
            // القيم تُحسب **الآن** لا في `onStartCommand` وحدها: الشاشة تقرأ الاستاتيكات فورًا،
            // وكانت تراها قديمة حتى يصل الأمر إلى الخدمة. والوصفة OFF لا تمسح قيم المستخدم.
            if (preset != AudioSoundPreset.OFF) applyPresetValues(preset, intensity)
            else loadEngineFromPrefs(context)
            // القرار وقيمه يُحفظان قبل الإقلاع: من أُعيد جهازه يجد الصوت كما تركه (§3 من الطلب).
            persistNow()
            val intent = Intent(context, AudioEffectService::class.java).apply {
                action = ACTION_START
                putExtra(EXTRA_PRESET, preset.token)
                putExtra(EXTRA_INTENSITY, intensity)
            }
            runCatching { context.startForegroundService(intent) }
                .onFailure { runCatching { context.startService(intent) } }
        }

        fun stop(context: Context) {
            rememberContext(context)
            masterEnabled = false
            activePreset = AudioSoundPreset.OFF
            persistNow()
            val intent = Intent(context, AudioEffectService::class.java).apply {
                action = ACTION_STOP
            }
            runCatching { context.stopService(intent) }
            releaseAllEffects()
        }

        fun setPreset(context: Context, preset: AudioSoundPreset, intensity: Int = 50) {
            rememberContext(context)
            activePreset = preset
            activeIntensity = intensity
            if (preset != AudioSoundPreset.OFF) applyPresetValues(preset, intensity)
            persistNow()
            if (!isRunning && preset != AudioSoundPreset.OFF) {
                start(context, preset, intensity)
            } else {
                applyCurrentSettingsToAllSessions()
            }
        }

        /**
         * إرجاع المعالجة إلى الحياد مع إبقاء المفتاح العام على حاله.
         *
         * **ولا نستعمل `applyPresetValues(OFF)`:** قيم الوصفة `OFF` في
         * [audioPresetValues] تحمل `eqGainsDb` فارغة، فتكسر افتراض عشرة نطاقات. ولا نستعمل
         * `stop()` أيضًا: كان يُطفئ المفتاح العام كلّه، فيظنّ المستخدم أنّ «Off» تعني إيقاف
         * المحرّك، ثم يُعيد تشغيله فيعود آخر نمطٍ من التفضيلات — فيسمع معالجةً ويرى «Off».
         * فالمعنى هنا صريح: الحياد في القيم، والمحرّك كما اختاره صاحبه.
         */
        fun clearPreset(context: Context) {
            rememberContext(context)
            manualEqBands = List(manualEqBands.size) { 0 }
            bassBoostPercent = 0
            virtualizerPercent = 0
            loudnessGainMb = 0
            activePreset = AudioSoundPreset.OFF
            engineLoaded = true
            persistNow()
            if (isRunning) applyCurrentSettingsToAllSessions()
        }

        fun updateEqualizerBand(bandIndex: Int, gainDb: Int) {
            val updated = manualEqBands.toMutableList()
            if (bandIndex in updated.indices) {
                updated[bandIndex] = gainDb.coerceIn(-15, 15)
                manualEqBands = updated
                markManualEdit()
            }
        }

        fun updateAllEqualizerBands(bands: List<Int>) {
            manualEqBands = bands.map { it.coerceIn(-15, 15) }
            markManualEdit()
        }

        fun updateBassBoost(percent: Int) {
            bassBoostPercent = percent.coerceIn(0, 100)
            markManualEdit()
        }

        fun updateVirtualizer(percent: Int) {
            virtualizerPercent = percent.coerceIn(0, 100)
            markManualEdit()
        }

        fun updateLoudness(gainMb: Int) {
            loudnessGainMb = gainMb.coerceIn(0, 3000)
            markManualEdit()
        }

        fun toggleMaster(context: Context, enabled: Boolean) {
            rememberContext(context)
            masterEnabled = enabled
            if (!engineLoaded) loadEngineFromPrefs(context)
            persistNow()
            if (enabled) {
                if (!isRunning) start(context)
                else applyCurrentSettingsToAllSessions()
            } else {
                releaseAllEffects()
            }
        }

        fun onSessionOpened(context: Context, sessionId: Int) {
            rememberContext(context)
            if (!isRunning || !masterEnabled) return
            applyHandler.post { applyCurrentSettingsToSession(sessionId) }
        }

        fun onSessionClosed(sessionId: Int) {
            applyHandler.post { releaseSession(sessionId) }
        }

        private fun releaseSession(sessionId: Int) {
            val map = sessionEffects.remove(sessionId) ?: return
            map.values.forEach { session ->
                runCatching { session.release() }
            }
        }

        /** يُدمج الطلب على خيط التطبيق: أحدث حالة فقط تُطبَّق، لا طابور طلبات. */
        private fun applyCurrentSettingsToAllSessions() {
            scheduleApply()
        }

        /** جسم التطبيق الفعلي — لا يُنادى إلا من خيط `max-audio-apply`. */
        private fun applyNow() {
            if (!masterEnabled) return
            // تطبيق على الجلسة العامة 0
            applyCurrentSettingsToSession(0)

            // تطبيق على كافة الجلسات النشطة المستكشفة
            val activeSessions = AudioSessionTracker.get().activeSessions.value.keys
            activeSessions.forEach { sessionId ->
                applyCurrentSettingsToSession(sessionId)
            }
        }

        private fun applyCurrentSettingsToSession(sessionId: Int) {
            if (!masterEnabled) return
            val currentMap = sessionEffects.getOrPut(sessionId) {
                ConcurrentHashMap<AudioEffectKind, AudioEffectSession>()
            }
            val attempts = mutableListOf<AudioApplyAttempt>()

            // 1. معادل الصوت (Equalizer)
            val hasEq = manualEqBands.any { it != 0 }
            if (hasEq) {
                attempts += applyEqualizer(currentMap, sessionId)
            } else {
                currentMap.remove(AudioEffectKind.EQUALIZER)?.let { runCatching { it.release() } }
                attempts += AudioApplyAttempt(AudioEffectKind.EQUALIZER, requested = false)
            }

            // 2. مضخم الجهير (Bass Boost)
            if (bassBoostPercent > 0) {
                attempts += applyBassBoost(currentMap, sessionId)
            } else {
                currentMap.remove(AudioEffectKind.BASS_BOOST)?.let { runCatching { it.release() } }
                attempts += AudioApplyAttempt(AudioEffectKind.BASS_BOOST, requested = false)
            }

            // 3. المحيط المجسم (Virtualizer)
            if (virtualizerPercent > 0) {
                attempts += applyVirtualizer(currentMap, sessionId)
            } else {
                currentMap.remove(AudioEffectKind.VIRTUALIZER)?.let { runCatching { it.release() } }
                attempts += AudioApplyAttempt(AudioEffectKind.VIRTUALIZER, requested = false)
            }

            // 4. مضخم الصوت الذكي (Loudness Enhancer)
            if (loudnessGainMb > 0) {
                attempts += applyLoudness(currentMap, sessionId)
            } else {
                currentMap.remove(AudioEffectKind.LOUDNESS)?.let { runCatching { it.release() } }
                attempts += AudioApplyAttempt(AudioEffectKind.LOUDNESS, requested = false)
            }

            // **والحكم من القراءة لا من الطلب:** كان السجلّ يقول `applied` بعد الإنشاء والكتابة
            // بلا قراءة واحدة، فمؤثّر ترفضه المنصّة يُسجَّل «طُبِّق» ولو لم يُكتب فيه شيء.
            // الآن كل مؤثّر يُقرأ بعد كتابته ويُقارَن بما أُريد، والنتيجة `applied`/`partial`/
            // `failed`/`unverified` بسبب مكتوب (ADR-07: المجهول ليس نجاحًا).
            val verdict = AudioApplyVerification.of(sessionId, attempts)
            // الجلسة ٠ هي التي تعني «الصوت المسموع» في هذا البناء؛ تُثبَّت وحدها مرآةً للواجهة.
            if (sessionId == 0) {
                lastApplyVerdict = verdict
                applyGeneration++
            }
            runCatching {
                EventLog.audioOp(
                    target = "service_apply_profile",
                    outcome = verdict.outcome,
                    reason = verdict.reason,
                    actual = verdict.summary,
                )
            }
        }

        /** يطبّق المعادل ويقرأ كل درجة من المؤثّر نفسه — أو يسجّل سبب فشل الإنشاء/الكتابة. */
        private fun applyEqualizer(
            map: MutableMap<AudioEffectKind, AudioEffectSession>,
            sessionId: Int,
        ): AudioApplyAttempt = try {
            val session = map.getOrPut(AudioEffectKind.EQUALIZER) {
                AudioEffectSession(AudioEffectKind.EQUALIZER, Equalizer(0, sessionId), sessionId)
            }
            val eq = session.effect as? Equalizer
            if (eq == null) {
                AudioApplyAttempt(AudioEffectKind.EQUALIZER, requested = true, failure = "kind mismatch")
            } else {
                // مؤثّر يعلن صفر درجات يعني «لا شيء طُبِّق» — لا «طُبِّق بنجاح».
                val applied = minOf(eq.numberOfBands.toInt(), manualEqBands.size)
                if (applied <= 0) {
                    AudioApplyAttempt(AudioEffectKind.EQUALIZER, requested = true, failure = "no bands")
                } else {
                    eq.enabled = true
                    val intended = (0 until applied).map { (manualEqBands[it] * 100).coerceIn(-1500, 1500) }
                    for (band in 0 until applied) {
                        eq.setBandLevel(band.toShort(), intended[band].toShort())
                    }
                    val actual = runCatching {
                        (0 until applied).map { eq.getBandLevel(it.toShort()).toInt() }
                    }.getOrNull()
                    AudioApplyAttempt(
                        AudioEffectKind.EQUALIZER,
                        requested = true,
                        intended = intended,
                        actual = actual,
                    )
                }
            }
        } catch (failure: Throwable) {
            AudioApplyAttempt(
                AudioEffectKind.EQUALIZER,
                requested = true,
                failure = failure.javaClass.simpleName,
            )
        }

        /** يطبّق الجهير ويقرأ قوّته الفعلية (`roundedStrength`) — لا يُدّعى تطبيقٌ بلا قراءة. */
        private fun applyBassBoost(
            map: MutableMap<AudioEffectKind, AudioEffectSession>,
            sessionId: Int,
        ): AudioApplyAttempt = try {
            val session = map.getOrPut(AudioEffectKind.BASS_BOOST) {
                AudioEffectSession(AudioEffectKind.BASS_BOOST, BassBoost(0, sessionId), sessionId)
            }
            val effect = session.effect as? BassBoost
            if (effect == null) {
                AudioApplyAttempt(AudioEffectKind.BASS_BOOST, requested = true, failure = "kind mismatch")
            } else {
                effect.enabled = true
                val intended = strengthFromPercent(bassBoostPercent).coerceIn(0, 1000)
                effect.setStrength(intended.toShort())
                val actual = runCatching { effect.roundedStrength.toInt() }.getOrNull()
                AudioApplyAttempt(
                    AudioEffectKind.BASS_BOOST,
                    requested = true,
                    intended = listOf(intended),
                    actual = actual?.let { listOf(it) },
                )
            }
        } catch (failure: Throwable) {
            AudioApplyAttempt(
                AudioEffectKind.BASS_BOOST,
                requested = true,
                failure = failure.javaClass.simpleName,
            )
        }

        /** يطبّق المحيط ويقرأ قوّته الفعلية — نفس قاعدة الجهير. */
        private fun applyVirtualizer(
            map: MutableMap<AudioEffectKind, AudioEffectSession>,
            sessionId: Int,
        ): AudioApplyAttempt = try {
            val session = map.getOrPut(AudioEffectKind.VIRTUALIZER) {
                AudioEffectSession(AudioEffectKind.VIRTUALIZER, Virtualizer(0, sessionId), sessionId)
            }
            val effect = session.effect as? Virtualizer
            if (effect == null) {
                AudioApplyAttempt(AudioEffectKind.VIRTUALIZER, requested = true, failure = "kind mismatch")
            } else {
                effect.enabled = true
                val intended = strengthFromPercent(virtualizerPercent).coerceIn(0, 1000)
                effect.setStrength(intended.toShort())
                val actual = runCatching { effect.roundedStrength.toInt() }.getOrNull()
                AudioApplyAttempt(
                    AudioEffectKind.VIRTUALIZER,
                    requested = true,
                    intended = listOf(intended),
                    actual = actual?.let { listOf(it) },
                )
            }
        } catch (failure: Throwable) {
            AudioApplyAttempt(
                AudioEffectKind.VIRTUALIZER,
                requested = true,
                failure = failure.javaClass.simpleName,
            )
        }

        /** يطبّق الجهارة ويقرأ `targetGain` الفعلي بالـmB — لا قيمةً من الطلب. */
        private fun applyLoudness(
            map: MutableMap<AudioEffectKind, AudioEffectSession>,
            sessionId: Int,
        ): AudioApplyAttempt = try {
            val session = map.getOrPut(AudioEffectKind.LOUDNESS) {
                AudioEffectSession(AudioEffectKind.LOUDNESS, LoudnessEnhancer(sessionId), sessionId)
            }
            val effect = session.effect as? LoudnessEnhancer
            if (effect == null) {
                AudioApplyAttempt(AudioEffectKind.LOUDNESS, requested = true, failure = "kind mismatch")
            } else {
                effect.enabled = true
                val intended = loudnessGainMb.coerceIn(0, 3000)
                effect.setTargetGain(intended)
                // `targetGain` يُرجَع هنا `Float` (بينما `setTargetGain` يأخذ Int)، فتُحوَّل القراءة
                // إلى الوحدة نفسها التي طُلب بها قبل المقارنة — وإلا قارنّا تفاحة بملي-بيل عائم.
                val actual = runCatching { effect.targetGain.toInt() }.getOrNull()
                AudioApplyAttempt(
                    AudioEffectKind.LOUDNESS,
                    requested = true,
                    intended = listOf(intended),
                    actual = actual?.let { listOf(it) },
                )
            }
        } catch (failure: Throwable) {
            AudioApplyAttempt(
                AudioEffectKind.LOUDNESS,
                requested = true,
                failure = failure.javaClass.simpleName,
            )
        }

        /** يُدمج التحرير على خيط التطبيق — لا يُحرَّر مؤثر أثناء تطبيق مقبض عليه. */
        private fun releaseAllEffects() {
            scheduleReleaseAll()
        }

        /** تحرير فعلي — لا يُنادى إلا من خيط `max-audio-apply`. */
        private fun releaseAllEffectsNow() {
            sessionEffects.values.forEach { map ->
                map.values.forEach { runCatching { it.release() } }
            }
            sessionEffects.clear()
        }
    }

    override fun onCreate() {
        super.onCreate()
        // بوّابة الخدمة: خدمة تعمل على نسخة معدَّلة تُنفّذ طلب المعدِّل بلا واجهة أصلًا.
        if (SecurityEnforcement.refuseService(this, IntegrityCheckpoint.SERVICE)) return
        isRunning = true
        rememberContext(this)
        // استعادة ما حُفظ قبل إنشاء الخدمة: إعادة تشغيل النظام تُنشئها بلا نيّة، فبلا هذا كانت
        // القيم تعود أصفارًا وتُمحى وصفة المستخدم — أو تُقرأ مطفأةً وهي محفوظة مُمكَّنة.
        AudioEffectPrefs.load(this).let { saved ->
            masterEnabled = saved.enabled
            activePreset = saved.preset
            activeIntensity = saved.intensity
        }
        loadEngineFromPrefs(this)
        startOverlayForeground(
            OverlayNotice(
                channelId = CHANNEL_ID,
                notificationId = NOTIF_ID,
                channelNameRes = R.string.audio_presets_title,
                titleRes = R.string.max_audio_studio_title,
                stopLabelRes = R.string.audio_presets_off,
                stopAction = ACTION_STOP,
                serviceClass = AudioEffectService::class.java,
            )
        )

        // بدء المراقبة المستمرة لجلسات التشغيل في النظام
        AudioSessionTracker.get().addListener(trackerListener)
        AudioSessionTracker.get().startMonitoring(this)

        // تطبيق الإعدادات الحالية على الجلسات المتوفرة
        applyCurrentSettingsToAllSessions()
    }

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        super.onStartCommand(intent, flags, startId)
        val action = intent?.action
        if (action == ACTION_STOP) {
            // إيقاف الإشعار كان يُنهي الخدمة وحدها، فيبقى التفضيل `enabled=true` ويُعاد تشغيلها
            // عند الإقلاع التالي — «إيقاف» لا يُوقف. صار يُحفظ القرار قبل الإنهاء.
            masterEnabled = false
            activePreset = AudioSoundPreset.OFF
            persistNow()
            stopSelf()
            return START_NOT_STICKY
        }
        val token = intent?.getStringExtra(EXTRA_PRESET)
        // رمز غير معروف يُتجاهل، فلا يُطفئ مؤثّرًا نشطًا بصمت.
        val preset = token?.let { AudioSoundPreset.ofToken(it) }
        if (intent != null && preset != null) {
            val intensity = intent.getIntExtra(EXTRA_INTENSITY, activeIntensity)
            masterEnabled = true
            activePreset = preset
            activeIntensity = intensity
            if (preset != AudioSoundPreset.OFF) {
                applyPresetValues(preset, intensity)
            }
            persistNow()
        }

        applyCurrentSettingsToAllSessions()
        return START_STICKY
    }

    override fun onDestroy() {
        isRunning = false
        AudioSessionTracker.get().removeListener(trackerListener)
        AudioSessionTracker.get().stopMonitoring(this)
        // إزالة الطلبات المعلّقة ثم تحرير فعلي على خيط التطبيق: لا تطبيق يبدأ بعد التحرير.
        applyHandler.removeCallbacks(applyRunnable)
        applyHandler.removeCallbacks(persistRunnable)
        scheduleReleaseAll()
        super.onDestroy()
    }
}
