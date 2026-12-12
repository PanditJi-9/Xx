/* Copyright (C) 2026 Nader Magdy. All rights reserved. */
package nd.max.core.gamespace

import nd.max.core.platform.HudField
import org.junit.Assert.assertEquals
import org.junit.Assert.assertSame
import org.junit.Test

/**
 * حقول القارئ بحسب ما ترسمه اللوحة — القرار نفسه الذي تنفّذه الخدمة كل عيّنة.
 *
 * والقيمة المقيسة هنا ليست تجميلًا: مجموعة `Handle` تُبقي قراءة واحدة (حرارة) بدل قراءة كل
 * الحقول أثناء اللعب، والتسجيل الجاري يعيدها كاملة حتى لا ينقص سجلّ الجلسة.
 */
class GamePanelSamplerFieldsTest {

    @Test fun aFoldedHandleAsksOnlyForTheHeatItPaints() {
        assertEquals(setOf(HudField.Heat), samplerFieldsFor(GamePanelMode.Handle, recording = false))
    }

    @Test fun aHiddenPanelAsksOnlyForHeatToo() {
        assertEquals(setOf(HudField.Heat), samplerFieldsFor(GamePanelMode.Hidden, recording = false))
    }

    @Test fun anOpenPanelAsksForEveryFieldBecauseItShowsThem() {
        assertEquals(HudField.entries.toSet(), samplerFieldsFor(GamePanelMode.Open, recording = false))
        assertEquals(HudField.entries.size, samplerFieldsFor(GamePanelMode.Open, recording = false).size)
    }

    @Test fun anActiveRecordingKeepsEveryFieldEvenWhileFolded() {
        // سجلّ الجلسة يقيّد القراءة كاملة؛ لو بقيت الحرارة وحدها لبقي السجل ناقصًا بلا إعلان.
        assertEquals(HudField.entries.toSet(), samplerFieldsFor(GamePanelMode.Handle, recording = true))
        assertEquals(HudField.entries.toSet(), samplerFieldsFor(GamePanelMode.Hidden, recording = true))
    }

    @Test fun repeatedSamplesReuseTheSameSetAndDoNotAllocatePerSecond() {
        assertSame(
            samplerFieldsFor(GamePanelMode.Handle, recording = false),
            samplerFieldsFor(GamePanelMode.Handle, recording = false)
        )
        assertSame(
            samplerFieldsFor(GamePanelMode.Open, recording = false),
            samplerFieldsFor(GamePanelMode.Open, recording = false)
        )
    }
}
