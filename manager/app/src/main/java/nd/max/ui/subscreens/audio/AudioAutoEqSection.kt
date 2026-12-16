/*
 * Copyright (C) 2026 Nader Magdy. All rights reserved.
 * Proprietary and confidential — not licensed for use, copying, or distribution
 * without prior written permission from the copyright holder.
 */
/*
 * استوديو الصوت — **تصحيح السمّاعات (AutoEq)**.
 *
 * الملفّ يُقرأ من مستند يختاره المستخدم، ويُحلَّل في الطبقة الصافية (`core/audio/AutoEqProfile`)،
 * ثمّ يُكتب عبر الـViewModel والمعاملة نفسها التي يمرّ بها النمط — **فلا مسار كتابة ثانٍ (ADR-11)**.
 *
 * **وثلاث حالات تُقال بصدق:** ملفّ لم يُقرأ · ملفّ قُرئ ولا منحنى فيه · منحنى طُبِّق أو رُفض بسببه.
 * ولا «نجاح» يُعرض قبل نتيجة المعاملة (ADR-07).
 *
 * ───────────────────────── Attribution (Apache-2.0) ─────────────────────────
 * The AutoEq profile shape (GraphicEQ points + Preamp) is adapted from **LunarisDolby** —
 * `project-sm7435/packages_apps_LunarisDolby`, branch `16.2`, licensed **Apache-2.0** in its own
 * file headers. See `THIRD_PARTY_NOTICES.md` and `README.md` → Credits.
 */
package nd.max.ui.subscreens.audio

import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Headphones
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import nd.max.R
import nd.max.core.audio.AutoEqApplyOutcome
import nd.max.core.audio.AutoEqCurve
import nd.max.core.audio.AutoEqProfile
import nd.max.core.audio.AudioEqSnapshot
import nd.max.ui.design.MaxCapsule
import nd.max.ui.design.MaxGroup
import nd.max.ui.design.MaxGroupDivider
import nd.max.ui.design.MaxRow
import nd.max.ui.design.MaxSection
import nd.max.ui.design.MaxTone

@Composable
internal fun AudioAutoEqSection(
    snapshot: AudioEqSnapshot?,
    outcome: AutoEqApplyOutcome?,
    onApply: (AutoEqCurve) -> Unit,
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    var reading by remember { mutableStateOf(false) }
    var errorRes by remember { mutableIntStateOf(0) }

    val launcher = rememberLauncherForActivityResult(ActivityResultContracts.OpenDocument()) { uri ->
        if (uri == null) return@rememberLauncherForActivityResult
        reading = true
        errorRes = 0
        scope.launch {
            val text = withContext(Dispatchers.IO) {
                runCatching {
                    context.contentResolver.openInputStream(uri)?.bufferedReader()?.use { reader ->
                        val builder = StringBuilder()
                        val buffer = CharArray(8192)
                        while (builder.length <= AutoEqProfile.MAX_CHARS) {
                            val count = reader.read(buffer)
                            if (count < 0) break
                            builder.append(buffer, 0, count)
                        }
                        builder.toString().takeIf { it.length <= AutoEqProfile.MAX_CHARS }
                    }
                }.getOrNull()
            }
            reading = false
            if (text.isNullOrBlank()) {
                errorRes = R.string.max_audio_autoeq_unreadable
                return@launch
            }
            val name = uri.lastPathSegment
                ?.substringAfterLast('/')
                ?.substringBeforeLast('.')
                ?.takeIf { it.isNotBlank() }
                ?: "AutoEq"
            val curve = AutoEqProfile.parse(text, name)
            if (curve == null) {
                errorRes = R.string.max_audio_autoeq_invalid
                return@launch
            }
            onApply(curve)
        }
    }

    val available = snapshot != null && snapshot.bands.isNotEmpty()
    // بلا طيّ ثانٍ: صار داخل طيّة «أدوات أخرى» في استوديو الصوت، والطيّ داخل الطيّ
    // يخفي المحتوى خلف نقرتين ويجعل الوصف مغلقًا مرّتين.
    MaxSection(
        title = stringResource(R.string.max_audio_autoeq_title),
        description = stringResource(R.string.max_audio_autoeq_note),
    ) {
        MaxGroup {
            MaxRow(
                title = stringResource(R.string.max_audio_autoeq_title),
                subtitle = if (available) {
                    stringResource(R.string.max_audio_autoeq_note)
                } else {
                    stringResource(R.string.max_audio_autoeq_no_eq)
                },
                icon = Icons.Rounded.Headphones,
                enabled = available && !reading,
                onClick = {
                    launcher.launch(arrayOf("text/plain", "text/csv", "application/octet-stream"))
                },
                trailing = {
                    MaxCapsule(
                        text = stringResource(
                            if (reading) R.string.max_audio_autoeq_reading
                            else R.string.max_audio_autoeq_import,
                        ),
                        tone = MaxTone.Neutral,
                    )
                },
            )
            val applied = outcome?.applied == true
            val note = outcome?.let { result ->
                if (result.applied) {
                    stringResource(R.string.max_audio_autoeq_applied, result.profileName)
                } else {
                    stringResource(
                        R.string.max_audio_autoeq_failed,
                        result.profileName,
                        engineReasonText(result.reason).ifBlank {
                            stringResource(R.string.max_audio_write_reason_none)
                        },
                    )
                }
            }
            if (note != null) {
                MaxGroupDivider()
                MaxRow(
                    title = note,
                    icon = Icons.Rounded.Headphones,
                    iconTone = if (applied) MaxTone.Positive else MaxTone.Neutral,
                )
            }
            if (errorRes != 0) {
                MaxGroupDivider()
                MaxRow(
                    title = stringResource(errorRes),
                    icon = Icons.Rounded.Headphones,
                    iconTone = MaxTone.Neutral,
                )
            }
        }
    }
}
