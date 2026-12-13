/*
 * Copyright (C) 2026 Nader Magdy. All rights reserved.
 * Proprietary and confidential — not licensed for use, copying, or distribution
 * without prior written permission from the copyright holder.
 */
/*
 * استوديو الصوت — **لوحة الحركة** أعلى تبويب المحرّك.
 *
 * ───────────────────────── Attribution (Apache-2.0) ─────────────────────────
 * The animated waveform banner and the pulsing equalizer glyph are adapted from
 * **LunarisDolby** — `project-sm7435/packages_apps_LunarisDolby`, branch `16.2`, licensed
 * **Apache-2.0** in its own file headers. This is a rework, not a copy: the source drew a fixed
 * decorative gaussian shape and animated it forever; here every bar draws **a reading we have** —
 * the live spectrum when capture runs, otherwise the target EQ curve. The credit is in
 * `README.md` → Credits and `docs/PROVENANCE.md`.
 *
 * **والحركة دائمة بطلب المالك (٢٠٢٦-١٢-١٣):** «اجعل متحرك دائمًا سواء تم تفعيل زر أم لا».
 * فالشريط لا يسكن، لكن **سعة الحركة تصدق**: خمولٌ ب±٥٪ لا يُقرأ معالجةً جارية، و±١٢٪ حين
 * يعمل المحرّك. أما الشكل الساكن تمامًا فكان يُقرأ عطلًا في الشاشة، لا صدقًا.
 */
package nd.max.ui.subscreens.audio

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import nd.max.core.audio.AudioEqBand
import nd.max.ui.design.MAX_VALUE_UNAVAILABLE
import nd.max.ui.design.MaxCapsule
import nd.max.ui.design.MaxGroup
import nd.max.ui.design.MaxSpace
import nd.max.ui.design.MaxTone
import nd.max.ui.viewmodel.AudioStudioUiState
import kotlin.math.abs
import kotlin.math.sin

/** لوحة الحركة: شريط من القراءة، أيقونة معادل، وثلاث حقائق مقروءة. */
@Composable
internal fun AudioMotionDeck(state: AudioStudioUiState) {
    val active = state.masterEnabled || state.spectrumRunning ||
        state.enabled.values.any { it == true }
    val liveBands = state.spectrum?.bands.orEmpty()
    val curve = remember(state.eq?.bands) { eqShape(state.eq?.bands.orEmpty()) }

    MaxGroup {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = MaxSpace.sm, vertical = MaxSpace.sm),
            verticalArrangement = Arrangement.spacedBy(MaxSpace.sm),
        ) {
            AudioWaveBanner(
                live = liveBands,
                fallback = curve,
                active = active,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(64.dp),
            )
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(MaxSpace.sm),
            ) {
                AudioEqGlyph(active = active)
                MaxCapsule(
                    text = state.activeDevice?.productName
                        ?: state.route?.active?.productName
                        ?: MAX_VALUE_UNAVAILABLE,
                    tone = MaxTone.Neutral,
                )
                MaxCapsule(
                    text = (state.eq?.bands?.size ?: 0).toString(),
                    tone = MaxTone.Neutral,
                )
            }
        }
    }
}

/** شكل المنحنى المستهدف `0..1` من مستويات النطاقات المعلَنة. */
private fun eqShape(bands: List<AudioEqBand>): FloatArray {
    if (bands.isEmpty()) return FloatArray(0)
    return FloatArray(bands.size) { index ->
        val band = bands[index]
        val level = band.levelMb ?: 0
        val span = maxOf(abs(band.levelMinMb ?: 1500), abs(band.levelMaxMb ?: 1500), 1)
        (0.5f + level.toFloat() / span / 2f).coerceIn(0.08f, 1f)
    }
}

/**
 * شريط موجي: طيف حيّ إن وُجد، وإلا منحنى المعادل المستهدف، وإلا خطّ ساكن.
 * والحركة `phase` تُستعمل فقط حين `active`، فالرسم نفسه يبقى صادقًا.
 */
@Composable
private fun AudioWaveBanner(
    live: List<Float>,
    fallback: FloatArray,
    active: Boolean,
    modifier: Modifier = Modifier,
) {
    val transition = rememberInfiniteTransition(label = "audio_wave_banner")
    val phase by transition.animateFloat(
        initialValue = 0f,
        targetValue = (2f * Math.PI).toFloat(),
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 2400, easing = LinearEasing),
            repeatMode = RepeatMode.Restart,
        ),
        label = "audio_wave_phase",
    )
    val color = MaterialTheme.colorScheme.primary
    val accent = MaterialTheme.colorScheme.tertiary

    Canvas(modifier = modifier) {
        val width = size.width
        val height = size.height
        if (width <= 0f || height <= 0f) return@Canvas
        val count = 48
        val slot = width / count
        val barWidth = slot * 0.5f
        val radius = CornerRadius(barWidth / 2f, barWidth / 2f)
        for (index in 0 until count) {
            val source = when {
                live.isNotEmpty() -> {
                    val at = index * live.size / count
                    live[at].coerceIn(0f, 1f)
                }
                fallback.isNotEmpty() -> {
                    val at = index * fallback.size / count
                    fallback[at]
                }
                else -> 0.35f
            }
            // **والشريط لا يسكن أبدًا (طلب المالك):** حركة الخمول مقصودة بذاتها — دليل حياةٍ
            // للقراءة لا ادّعاء معالجة؛ وسعتها ±٥٪ فقط، وحين يعمل المحرّك ±١٢٪. والسكون التام
            // كان يُقرأ عطلًا في الشاشة.
            val wave = if (active) 0.88f + 0.12f * sin(phase + index * 0.35f)
            else 0.94f + 0.05f * sin(phase + index * 0.30f)
            val level = (source * wave).coerceIn(0.06f, 1f)
            val barHeight = height * level
            drawRoundRect(
                color = if (level > 0.72f) accent else color,
                topLeft = Offset(index * slot + (slot - barWidth) / 2f, height - barHeight),
                size = Size(barWidth, barHeight),
                cornerRadius = radius,
            )
        }
    }
}

/** أيقونة معادل بخمسة أعمدة — تنبض مع المحرّك وتسكن معه. */
@Composable
private fun AudioEqGlyph(active: Boolean, modifier: Modifier = Modifier) {
    val transition = rememberInfiniteTransition(label = "audio_eq_glyph")
    val swell by transition.animateFloat(
        initialValue = 0.25f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 760, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse,
        ),
        label = "audio_eq_swell",
    )
    val color: Color = MaterialTheme.colorScheme.onSurface
    Canvas(modifier = modifier.height(20.dp).fillMaxWidth(0.12f)) {
        val width = size.width
        val height = size.height
        if (width <= 0f || height <= 0f) return@Canvas
        val count = 5
        val slot = width / count
        val barWidth = slot * 0.5f
        for (index in 0 until count) {
            val base = 0.3f + index * 0.12f
            val level = if (active) (base * (0.5f + swell)).coerceIn(0.12f, 1f)
            else (base * (0.90f + 0.14f * swell)).coerceIn(0.10f, 1f)
            val barHeight = height * level
            drawRoundRect(
                color = color,
                topLeft = Offset(index * slot + (slot - barWidth) / 2f, height - barHeight),
                size = Size(barWidth, barHeight),
                cornerRadius = CornerRadius(barWidth / 2f, barWidth / 2f),
            )
        }
    }
}
