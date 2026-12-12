/* Copyright (C) 2026 Nader Magdy. All rights reserved. */
package nd.max.ui.hidden

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import nd.max.ui.activitylauncher.ActivityLauncher
import nd.max.ui.activitylauncher.LaunchOutcome
import nd.max.ui.util.RootUtils

/**
 * حالة شاشة الإعدادات المخفية.
 * @param loading القراءة جارية؛ الشاشة تعرض شرط تحميل لا قائمة فارغة كاذبة.
 * @param rows الإعدادات المُتحقَّق منها على هذا الجهاز.
 * @param outcome نتيجة آخر فتح، تُستهلك مرة واحدة في Snackbar.
 */
data class HiddenSettingsUiState(
    val loading: Boolean = true,
    val rows: List<HiddenSettingRow> = emptyList(),
    val outcome: LaunchOutcome? = null,
)

/**
 * يقرأ الإعدادات المخفية من `PackageManager` على خيط خلفي، ويفتحها عبر المسار القائم
 * `ActivityLauncher` — النية الصريحة أولًا، ثم `launchAsRoot` عند `NEEDS_ROOT` إن كان
 * الجذر متاحًا.
 *
 * **ولا نجاح مزعوم:** إن رفض النظام الفتح أو لم يجد النشاط، تعود النتيجة كما هي وتُعرض
 * للمستخدم. و`isRootGranted` مخبّأة ورخيصة، فلا تُشغّل صدفة جديدة عند كل نقرة.
 */
class HiddenSettingsViewModel(application: Application) : AndroidViewModel(application) {

    private val _state = MutableStateFlow(HiddenSettingsUiState())
    val state: StateFlow<HiddenSettingsUiState> = _state.asStateFlow()

    init {
        load()
    }

    fun load() {
        viewModelScope.launch {
            _state.update { current -> current.copy(loading = true, outcome = null) }
            val rows = withContext(Dispatchers.IO) {
                HiddenSettingsRepository.load(getApplication())
            }
            _state.update { current -> current.copy(loading = false, rows = rows) }
        }
    }

    fun launch(row: HiddenSettingRow) {
        viewModelScope.launch {
            val outcome = withContext(Dispatchers.IO) {
                val direct = ActivityLauncher.launch(
                    getApplication(),
                    row.match.packageName,
                    row.match.activityName,
                )
                val rooted = direct == LaunchOutcome.NEEDS_ROOT &&
                    RootUtils.isRootGranted() &&
                    ActivityLauncher.launchAsRoot(
                        row.match.packageName,
                        row.match.activityName,
                    )
                if (rooted) LaunchOutcome.STARTED else direct
            }
            _state.update { current -> current.copy(outcome = outcome) }
        }
    }

    fun consumeOutcome() {
        _state.update { current -> current.copy(outcome = null) }
    }
}
