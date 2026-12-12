/*
 * Copyright (C) 2026 Nader Magdy. All rights reserved.
 *
 * MaxManager proprietary source. See LICENSE at the repository root: this file is
 * MaxManager-owned and carries no third-party licence obligations.
 */

package nd.max.ui.viewmodel

import android.os.Build
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import nd.max.core.locale.PerAppLocaleCommand
import nd.max.core.privilege.PrivilegedShell
import nd.max.ui.settings.AppLanguage

/**
 * لغةُ تطبيقٍ آخر — لا لغتنا. تُقرأ وتُكتب بأمر `cmd locale` عبر [PrivilegedShell]، لأن
 * `CHANGE_CONFIGURATION` ليست منحةً لتطبيق عادي.
 *
 * **والحالة لا تُخمَّن:** كل كتابة يتبعها قراءة، وما يُعرض هو ما أرجعه النظام. وحالات الفشل
 * منفصلة: لا امتياز، وفشل القراءة، ورفض الكتابة، وفشل التحقق بعد الكتابة — لأن «تمّ» بلا
 * قراءة مرتجعة ادّعاء (ADR-07).
 */
data class PerAppLocaleUiState(
    val supported: Boolean = Build.VERSION.SDK_INT >= PerAppLocaleCommand.MIN_API,
    val loading: Boolean = false,
    val busy: Boolean = false,
    val locales: List<String> = emptyList(),
    val note: PerAppLocaleNote? = null,
)

enum class PerAppLocaleNote {
    /** لا جذر ولا Shizuku: لا مسار لتنفيذ الأمر. */
    Unavailable,

    /** فشل قراءة لغة التطبيق من النظام. */
    ReadFailed,

    /** رفض النظام أمر الكتابة (رمز خروج غير صفري أو فشل تنفيذ). */
    WriteFailed,

    /** أُرسلت الكتابة لكن قراءة التحقق فشلت؛ لا يُقال إنها نجحت. */
    ReadBackFailed,

    /** اسم حزمة أو وسم لغة غير صالح — لا يُبنى أمر أصلًا. */
    Invalid,
}

class PerAppLocaleViewModel : ViewModel() {

    private val _state = MutableStateFlow(PerAppLocaleUiState())
    val state: StateFlow<PerAppLocaleUiState> = _state.asStateFlow()

    /** يقرأ لغة [pkg] الفعلية من النظام. لا يكتب شيئًا. */
    fun load(pkg: String?) {
        val command = PerAppLocaleCommand.getCommand(pkg)
        if (command == null) {
            _state.value = _state.value.copy(loading = false, busy = false, note = PerAppLocaleNote.Invalid)
            return
        }
        if (!PerAppLocaleCommand.isSupported(Build.VERSION.SDK_INT)) {
            _state.value = _state.value.copy(loading = false, busy = false, supported = false)
            return
        }
        _state.value = _state.value.copy(loading = true, note = null)
        viewModelScope.launch {
            _state.value = when (val outcome = PrivilegedShell.exec(command)) {
                is PrivilegedShell.Outcome.Ran -> if (outcome.ok) {
                    val locales = PerAppLocaleCommand.parseLocalesStrict(outcome.output)
                    if (locales == null) {
                        _state.value.copy(loading = false, busy = false, note = PerAppLocaleNote.ReadFailed)
                    } else {
                        _state.value.copy(
                            loading = false,
                            busy = false,
                            locales = locales,
                            note = null,
                        )
                    }
                } else {
                    _state.value.copy(loading = false, busy = false, note = PerAppLocaleNote.ReadFailed)
                }
                is PrivilegedShell.Outcome.Refused -> _state.value.copy(
                    loading = false,
                    busy = false,
                    note = PerAppLocaleNote.Unavailable,
                )
                is PrivilegedShell.Outcome.Failed -> _state.value.copy(
                    loading = false,
                    busy = false,
                    note = PerAppLocaleNote.ReadFailed,
                )
            }
        }
    }

    /**
     * يغيّر لغة [pkg] إلى [tag]، أو يعيدها إلى لغة النظام عند `null`/`AppLanguage.AUTO`.
     * ثم يقرأ النظام مرة أخرى؛ ولا تُعرض نجاحًا إلّا إذا أكّدت القراءة النتيجة.
     */
    fun apply(pkg: String?, tag: String?) {
        val normalized = tag
            ?.takeIf { it.isNotBlank() && it != AppLanguage.AUTO }
            ?.let(AppLanguage::normalize)
        val set = PerAppLocaleCommand.setCommand(pkg, normalized)
        val get = PerAppLocaleCommand.getCommand(pkg)
        if (set == null || get == null) {
            _state.value = _state.value.copy(busy = false, note = PerAppLocaleNote.Invalid)
            return
        }
        if (!PerAppLocaleCommand.isSupported(Build.VERSION.SDK_INT)) {
            _state.value = _state.value.copy(busy = false, supported = false)
            return
        }
        _state.value = _state.value.copy(busy = true, note = null)
        viewModelScope.launch {
            when (val written = PrivilegedShell.exec(set)) {
                is PrivilegedShell.Outcome.Ran -> if (!written.ok) {
                    _state.value = _state.value.copy(busy = false, note = PerAppLocaleNote.WriteFailed)
                    return@launch
                }
                is PrivilegedShell.Outcome.Refused -> {
                    _state.value = _state.value.copy(busy = false, note = PerAppLocaleNote.Unavailable)
                    return@launch
                }
                is PrivilegedShell.Outcome.Failed -> {
                    _state.value = _state.value.copy(busy = false, note = PerAppLocaleNote.WriteFailed)
                    return@launch
                }
            }
            _state.value = when (val read = PrivilegedShell.exec(get)) {
                is PrivilegedShell.Outcome.Ran -> if (read.ok) {
                    val locales = PerAppLocaleCommand.parseLocalesStrict(read.output)
                    if (locales == null) {
                        _state.value.copy(busy = false, note = PerAppLocaleNote.ReadBackFailed)
                    } else {
                        _state.value.copy(
                            busy = false,
                            loading = false,
                            locales = locales,
                            note = null,
                        )
                    }
                } else {
                    _state.value.copy(busy = false, note = PerAppLocaleNote.ReadBackFailed)
                }
                is PrivilegedShell.Outcome.Refused -> _state.value.copy(
                    busy = false,
                    note = PerAppLocaleNote.Unavailable,
                )
                is PrivilegedShell.Outcome.Failed -> _state.value.copy(
                    busy = false,
                    note = PerAppLocaleNote.ReadBackFailed,
                )
            }
        }
    }
}
