/*
 * Copyright (C) 2026 Nader Magdy. All rights reserved.
 * Proprietary and confidential — not licensed for use, copying, or distribution
 * without prior written permission from the copyright holder.
 */
package nd.max.ui.subscreens.audio

import java.io.File
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Assume.assumeTrue
import org.junit.Test

/**
 * مسار الكتابة الواحد في استوديو الصوت — حارسٌ نصّي على الشاشة نفسها، بلا جهاز ولا محرّك.
 *
 * العطب الذي يمنعه مُقاسٌ في الكود: `AudioEngineTab` كانت تنادي
 * `AudioEffectService.toggleMaster` و`updateBassBoost`/`updateVirtualizer`/`updateLoudness`/
 * `updateEqualizerBand` مباشرةً من داخل التركيب. فكل بكسل سحب يبني المؤثّرات على كل الجلسات
 * في خيط الواجهة، وكل فعل يفلت من سطر `EventLog.audioOp` ومن تحديث حالة الشاشة.
 *
 * والقاعدة الآن: الشاشة تنادي ViewModel فقط (`setMasterEnabled` / `applyEngineStrength` /
 * `applyEngineEqBand`)، والـViewModel وحده يكلّم الخدمة. هذا الملف يفشل إن عاد أحد المسارين.
 */
class AudioEngineWritePathTest {

    private fun screenSource(): String {
        val file = File("src/main/java/nd/max/ui/subscreens/audio/AudioStudioScreen.kt")
        assumeTrue("screen source not present in this working directory", file.isFile)
        return file.readText()
    }

    @Test
    fun `the engine tab never writes the audio service directly`() {
        val source = screenSource()
        val forbidden = listOf(
            "AudioEffectService.toggleMaster(",
            "AudioEffectService.updateBassBoost(",
            "AudioEffectService.updateVirtualizer(",
            "AudioEffectService.updateLoudness(",
            "AudioEffectService.updateEqualizerBand(",
        )
        forbidden.forEach { call ->
            assertFalse("direct service write is back: $call", source.contains(call))
        }
    }

    @Test
    fun `every engine write goes through the view-model`() {
        val source = screenSource()
        assertTrue(source.contains("setMasterEnabled("))
        assertTrue(source.contains("applyEngineStrength("))
        assertTrue(source.contains("applyEngineEqBand("))
    }

    @Test
    fun `the clarity knob is derived from the curve, not a local orphan`() {
        val source = screenSource()
        assertTrue(source.contains("AudioClarityMapping.percentFor"))
        // الحالة المحليّة اليتيمة القديمة لا تعود.
        assertFalse(source.contains("var vocalClarity by remember"))
    }

    @Test
    fun `the loudness knob does not promise more than the declared ceiling`() {
        val source = screenSource()
        assertTrue(source.contains("loudnessMaxDb"))
        assertFalse("hard-coded 30 dB range is back", source.contains("range = 0..30"))
    }
}
