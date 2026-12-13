/*
 * Copyright (C) 2026 Nader Magdy. All rights reserved.
 * Proprietary and confidential — not licensed for use, copying, or distribution
 * without prior written permission from the copyright holder.
 */
/*
 * استوديو الصوت — **قائمة الوحدات**: مفتاح تشغيل لكل مؤثّر يملكه الجهاز فعلًا.
 *
 * **والفكرة لا الشكل:** قائمة وحداتٍ بمفتاحٍ لكل واحدة هي مفردة شائعة في تطبيقات DSP (ومنها
 * ViPER4Android). وقد كُتبت هنا **من الصفر**: لا سطر منقول، ولا اسم تجاريّ، ولا وحدة تُعرض بلا مسار
 * كتابة. وكل صفّ مبنيّ على `state.enabled[kind]` المقروء من المنصّة، والمفتاح ينادي
 * `AudioStudioViewModel.setEffectEnabled` ← المحكِّم ← قراءة تحقّق. وما لا يُعلنه الجهاز يُعرض
 * **مُعطَّلًا بسببه** لا مفتاحًا وهميًّا (ADR-07).
 *
 * ولا وحدات «تزيينيًّة» هنا: Convolver/DDC/Spectrum extension وأمثالها لا محرّك لها عندنا، فغيابها
 * مقصود — عرضها مفتاحًا لا يفعل شيئًا أسوأ من غيابها.
 */
package nd.max.ui.subscreens.audio

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.GraphicEq
import androidx.compose.material.icons.rounded.Tune
import androidx.compose.material.icons.rounded.Waves
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import nd.max.R
import nd.max.core.audio.AudioEffectKind
import nd.max.ui.design.MaxGroup
import nd.max.ui.design.MaxGroupDivider
import nd.max.ui.design.MaxSection
import nd.max.ui.design.MaxSwitchRow
import nd.max.ui.viewmodel.AudioStudioUiState

/** صفّ وحدة: نوع المؤثّر، عنوانه، وأيقونته. */
private data class AudioModule(
    val kind: AudioEffectKind,
    val titleRes: Int,
    val icon: ImageVector,
)

private val MODULES = listOf(
    AudioModule(AudioEffectKind.EQUALIZER, R.string.max_audio_eq_title, Icons.Rounded.GraphicEq),
    AudioModule(AudioEffectKind.DYNAMICS, R.string.max_audio_dyn_title, Icons.Rounded.Tune),
    AudioModule(AudioEffectKind.BASS_BOOST, R.string.audio_knob_bass_title, Icons.Rounded.GraphicEq),
    AudioModule(AudioEffectKind.VIRTUALIZER, R.string.audio_knob_surround_title, Icons.Rounded.Waves),
    AudioModule(
        AudioEffectKind.LOUDNESS,
        R.string.audio_knob_loudness_title,
        Icons.AutoMirrored.Rounded.VolumeUp,
    ),
)

@Composable
internal fun AudioModuleDeck(
    state: AudioStudioUiState,
    onEnabled: (AudioEffectKind, Boolean) -> Unit,
) {
    MaxSection(
        title = stringResource(R.string.max_audio_modules_title),
        description = stringResource(R.string.max_audio_modules_note),
        collapsible = true,
        initiallyExpanded = true,
    ) {
        MaxGroup {
            MODULES.forEachIndexed { index, module ->
                if (index > 0) MaxGroupDivider()
                val readable = state.enabled.containsKey(module.kind)
                MaxSwitchRow(
                    title = stringResource(module.titleRes),
                    subtitle = if (readable) null else stringResource(R.string.max_audio_modules_unreadable),
                    icon = module.icon,
                    checked = state.enabled[module.kind] == true,
                    enabled = readable && !state.presetBusy,
                    lockedReason = if (!readable) stringResource(R.string.max_audio_modules_unreadable) else null,
                    onCheckedChange = { enabled -> onEnabled(module.kind, enabled) },
                )
            }
        }
    }
}
