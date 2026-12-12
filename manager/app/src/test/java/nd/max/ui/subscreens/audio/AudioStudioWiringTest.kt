/*
 * Copyright (C) 2026-2027 MaxManager contributors
 *
 * Licensed under the Apache License, Version 2.0.
 */
package nd.max.ui.subscreens.audio

import java.io.File
import org.junit.Assert.assertTrue
import org.junit.Assume.assumeTrue
import org.junit.Test

/**
 * **حارس مسار الأنماط بعد استعادة واجهة v4.0.**
 *
 * قسم الأنماط الكبير لم يكن في v4.0، فأُغلق بمفتاح `SHOW_SOUND_PRESETS` بدل حذف كوده. ويبقى
 * هذا الحارس ليثبت أنّ المفتاح مقفل، وأنّ كود القسم ما زال موصولًا بالـViewModel (لا يُحذف
 * صامتًا)، وأنّ شرائح المعادل الظاهرة تكتب عبر المحكِّم لا عبر `AudioEffectService` مباشرةً.
 *
 * الحارس النصّيّ هو الوسيلة المتاحة بلا جهاز؛ ولا يدّعي أنه يرى الشاشة.
 */
class AudioStudioWiringTest {

    @Test
    fun `the v4 studio hides the sound presets section behind its switch`() {
        val source = screenSource() ?: return
        assertTrue(
            "the v4.0 layout must keep the added section switched off",
            source.contains("private const val SHOW_SOUND_PRESETS = false"),
        )
        assertTrue(
            "the section must remain behind its switch, not be silently deleted",
            source.contains("if (SHOW_SOUND_PRESETS) {\n        AudioSoundPresetsSection("),
        )
    }

    @Test
    fun `every preset action the section offers is wired to the view model`() {
        val source = screenSource() ?: return
        listOf("applySoundPreset(", "compareSound(", "diagnoseSound(").forEach { call ->
            assertTrue(
                "the preset section offers an action that is not wired: $call",
                source.contains(call),
            )
        }
    }

    @Test
    fun `the gated presets remain before the manual knobs in source`() {
        val source = screenSource() ?: return
        val presets = source.indexOf("AudioSoundPresetsSection(")
        val knobs = source.indexOf("CyberCurveEqualizer(")
        assertTrue("both the presets and the equalizer must be on the screen", presets >= 0 && knobs >= 0)
        assertTrue("one tap to a sound profile comes before manual tuning", presets < knobs)
    }

    @Test
    fun `the preset chips write through the arbiter like the preset section does`() {
        val source = screenSource() ?: return
        val start = source.indexOf("onPresetSelect = {")
        assertTrue("the equalizer must still offer preset chips", start >= 0)
        val block = source.substring(start, minOf(source.length, start + 700))
        assertTrue(
            "the chips must go through the view model, not AudioEffectService directly",
            block.contains("applySoundPreset("),
        )
        assertTrue(
            "a second write path for the same action is a duplicate owner (ADR-11)",
            !block.contains("AudioEffectService.setPreset("),
        )
    }

    /** يقرأ ملف الشاشة من شجرة المصادر، ويُعلن التخطّي حين لا تُوجد (تشغيل من حزمة APK). */
    private fun screenSource(): String? {
        val file = File("src/main/java/nd/max/ui/subscreens/audio/AudioStudioScreen.kt")
        assumeTrue("screen source not available in this runtime", file.isFile)
        return file.readText()
    }
}
