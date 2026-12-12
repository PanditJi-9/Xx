/*
 * Copyright (C) 2026 Nader Magdy. All rights reserved.
 * Proprietary and confidential — not licensed for use, copying, or distribution
 * without prior written permission from the copyright holder.
 */
/*
 * العناية بالتخزين — **الشاشة الشاملة** (`STORAGE-CARE-01`، وأُعيد بناء هيكلها).
 *
 * أربعة تبويبات تجيب أربعة أسئلة، بدل لفة واحدة طويلة:
 *
 * 1. **التنظيف:** السعة، ثم الفئات في شبكة، ثم سجلّ ما جرى. الفئات مقسومة إلى
 *    «موصى بها» (المُشّر افتراضيًّا) و«راجعها أولًا» (ما قد يمسّ ملفًّا للمستخدم)،
 *    والقسمة من `StorageCareModel` لا من الشاشة.
 * 2. **التحليل:** مسح واحد للتركيب وأكبر المجلدات والملفات — كما كان، من
 *    `StorageCareAnalysis`.
 * 3. **التطبيقات:** أكبر التطبيقات، مع بحث وترتيب ومرشّحَي النظام والكاش.
 * 4. **الأدوات:** المحلّل الكامل، ومدير الملفات، وdex، والتجميد.
 *
 * **والعقد لم يتغيّر:** لا مسار حرّ من الواجهة، ولا حذف بلا سرد، ولا «حُرِّر» بلا
 * فرق مقيس. الشاشة تنادي، والـViewModel يحكم، والمحرّك ينفّذ.
 */
package nd.max.ui.subscreens

import android.content.ClipData
import androidx.annotation.StringRes
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.CleaningServices
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.ClipEntry
import androidx.compose.ui.platform.LocalClipboard
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalResources
import androidx.compose.ui.res.stringResource
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.LifecycleResumeEffect
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavHostController
import kotlinx.coroutines.launch
import nd.max.R
import nd.max.core.privilege.PrivilegeManager
import nd.max.ui.component.ConfirmDialogHost
import nd.max.ui.component.CustomBottomSheet
import nd.max.ui.component.rememberConfirmDialog
import nd.max.ui.design.MaxListScreen
import nd.max.ui.design.MaxSegmented
import nd.max.ui.navigation.MaxDestination
import nd.max.ui.navigation.MaxNavActions
import nd.max.ui.navigation.openAppSettings
import nd.max.ui.util.AppStorageFilter
import nd.max.ui.util.AppStorageReader
import nd.max.ui.util.StorageAppSort
import nd.max.ui.util.StorageCareCategory
import nd.max.ui.util.StorageCareModel
import nd.max.ui.viewmodel.StorageCareViewModel

/** تبويبات الشاشة — أربعة أسئلة، لا أربع شاشات. */
private enum class StorageCareTab(@StringRes val label: Int) {
    Clean(R.string.storage_care_tab_clean),
    Analyze(R.string.storage_care_tab_analyze),
    Apps(R.string.storage_care_tab_apps),
    Tools(R.string.storage_care_tab_tools),
}

@Composable
fun StorageCareScreen(
    navController: NavHostController,
    viewModel: StorageCareViewModel = hiltViewModel(),
) {
    val navActions = MaxNavActions(navController)
    val state by viewModel.state.collectAsStateWithLifecycle()
    val accent = androidx.compose.material3.MaterialTheme.colorScheme.primary
    val context = LocalContext.current
    val snackbarHostState = remember { SnackbarHostState() }
    val resources = LocalResources.current
    val clipboard = LocalClipboard.current
    val scope = rememberCoroutineScope()

    // الجذر يُقرأ هنا لكل تركيبة: من رجع من شاشة الصلاحيات يجب أن يرى الفئات فورًا.
    val root = PrivilegeManager.cachedRootGranted()
    // آخر طبقة رآها المستخدم — تغيّرها أثناء الغياب يعني إعادة قياس بالطبقة الجديدة.
    val observedRoot = remember { mutableStateOf(root) }

    var tabIndex by rememberSaveable { mutableIntStateOf(0) }
    var appQuery by rememberSaveable { mutableStateOf("") }
    var sortKey by rememberSaveable { mutableStateOf(StorageAppSort.Total.key) }
    var hideSystem by rememberSaveable { mutableStateOf(false) }
    var onlyWithCache by rememberSaveable { mutableStateOf(false) }

    val appSort = StorageAppSort.entries.firstOrNull { it.key == sortKey } ?: StorageAppSort.Total
    val visibleApps = remember(state.apps, appQuery, appSort, hideSystem, onlyWithCache) {
        AppStorageFilter.apply(
            apps = state.apps,
            query = appQuery,
            sort = appSort,
            hideSystem = hideSystem,
            onlyWithCache = onlyWithCache,
        )
    }
    val visibleCategories = StorageCareCategory.entries.filter {
        StorageCareModel.visibleAt(root, it)
    }
    val recommended = visibleCategories.filter { it.defaultChecked }
    val reviewFirst = visibleCategories.filter { !it.defaultChecked }
    // مؤشّر محفوظ من نسخة سابقة قد يقع خارج المدى بعد تغيير التبويبات — لا انهيار.
    val currentTab = StorageCareTab.entries.getOrElse(tabIndex) { StorageCareTab.Clean }
    val listState = rememberLazyListState()

    // تبديل التبويب يبدأ من أعلاه: قائمة طويلة في تبويب سابق لا تترك الجديد في منتصفه.
    LaunchedEffect(currentTab) { listState.scrollToItem(0) }

    // قياس واحد عند أول ظهور؛ وما بعده بتأشير المستخدم أو بعد التنظيف.
    LaunchedEffect(Unit) { viewModel.measureAll() }

    // عند كل عودة: الصلاحية تُفحص من جديد — من منحها من الإعدادات يرى الأرقام الدقيقة فورًا.
    LifecycleResumeEffect(Unit) {
        viewModel.refreshApps()
        // الجذر قد يُمنح من شاشة الصلاحيات أثناء غياب الشاشة: تغيّر الطبقة يعيد القياس
        // بالطبقة الجديدة، فلا تبقى الفئات مخفيّة حتى إعادة فتح التطبيق.
        val nowRoot = PrivilegeManager.cachedRootGranted()
        viewModel.measureAll(force = nowRoot != observedRoot.value)
        observedRoot.value = nowRoot
        onPauseOrDispose { }
    }

    // «مسح البيانات» يقف خلف تأكيد صريح: فعلٌ لا رجعة فيه، وبابه لا يُفتح بلمسة عابرة.
    val dataDialog = rememberConfirmDialog(
        onConfirm = { viewModel.clearAppDataNow() },
        onDismiss = {},
    )
    val dataConfirmTitle = stringResource(R.string.storage_care_app_data_confirm_title)
    val dataConfirmBody = stringResource(R.string.storage_care_app_data_confirm_body)
    val dataConfirmOk = stringResource(R.string.storage_care_app_data_confirm_ok)
    val dataConfirmCancel = stringResource(R.string.storage_care_app_data_confirm_cancel)

    // نسخ المسار: الحافظة قد ترفض، فلا يُقال «نُسخ» بلا قياس (نفس عقد شاشة تفصيل التخزين).
    val copyPath: (String) -> Unit = { path ->
        scope.launch {
            val copied = runCatching {
                clipboard.setClipEntry(
                    ClipEntry(
                        ClipData.newPlainText(
                            resources.getString(R.string.max_files_detail_copy_label),
                            path,
                        )
                    )
                )
            }.isSuccess
            snackbarHostState.showSnackbar(
                resources.getString(
                    if (copied) R.string.max_files_detail_copied else R.string.max_files_detail_copy_failed
                )
            )
        }
    }

    MaxListScreen(
        title = stringResource(R.string.storage_care_title),
        subtitle = stringResource(R.string.storage_care_tagline),
        accentIcon = Icons.Rounded.CleaningServices,
        accent = accent,
        onBack = { navActions.back() },
        snackbarHostState = snackbarHostState,
        scrollState = listState,
        header = {
            StorageHero(state = state, root = root, accent = accent)
        },
    ) {
        item(key = "storage_care_tabs") {
            MaxSegmented(
                options = StorageCareTab.entries.map { stringResource(it.label) },
                selectedIndex = currentTab.ordinal,
                onSelect = { tabIndex = it },
            )
        }
        when (currentTab) {
            StorageCareTab.Clean -> {
                item(key = "clean_command") {
                    CleanCommandPanel(
                        state = state,
                        onClean = viewModel::clean,
                        onSelectSafe = viewModel::selectSafe,
                        onMeasureAgain = { viewModel.measureAll(force = true) },
                        accent = accent,
                    )
                }
                item(key = "clean_scope") {
                    ScopeLine(root = root)
                }
                item(key = "clean_recommended") {
                    CategoryGridSection(
                        title = R.string.storage_care_recommended,
                        description = R.string.storage_care_recommended_desc,
                        categories = recommended,
                        state = state,
                        onToggle = viewModel::toggle,
                        onOpen = viewModel::openCategorySheet,
                        accent = accent,
                    )
                }
                item(key = "clean_review") {
                    CategoryGridSection(
                        title = R.string.storage_care_review,
                        description = R.string.storage_care_review_desc,
                        categories = reviewFirst,
                        state = state,
                        onToggle = viewModel::toggle,
                        onOpen = viewModel::openCategorySheet,
                        accent = accent,
                    )
                }
                item(key = "clean_history") {
                    CleanHistorySection(
                        history = state.history,
                        onClear = viewModel::clearHistory,
                        accent = accent,
                    )
                }
            }

            StorageCareTab.Analyze -> item(key = "analyze") {
                AnalysisSection(
                    state = state,
                    onScan = viewModel::scan,
                    onCancelScan = viewModel::cancelScan,
                    onDetails = { navActions.navigateTo(MaxDestination.StorageDetail) },
                    onCopyPath = copyPath,
                    accent = accent,
                )
            }

            StorageCareTab.Apps -> item(key = "apps") {
                AppsSection(
                    state = state,
                    visibleApps = visibleApps,
                    query = appQuery,
                    onQueryChange = { appQuery = it },
                    sort = appSort,
                    onSortChange = { sortKey = it.key },
                    hideSystem = hideSystem,
                    onToggleSystem = { hideSystem = !hideSystem },
                    onlyWithCache = onlyWithCache,
                    onToggleCache = { onlyWithCache = !onlyWithCache },
                    onGrant = { context.startActivity(AppStorageReader.usageAccessIntent()) },
                    onOpenSheet = viewModel::openAppSheet,
                    accent = accent,
                )
            }

            StorageCareTab.Tools -> item(key = "tools") {
                ToolsSection(navActions = navActions)
            }
        }
    }

    // ورقتان فوق الشاشة: سرد الفئة («ما سيُحذف بالضبط») وتفصيل التطبيق (أجزاؤه وأفعاله).
    CustomBottomSheet(visible = state.categorySheet != null, onDismiss = viewModel::closeCategorySheet) {
        state.categorySheet?.let { sheet ->
            CategorySheetContent(
                sheet = sheet,
                checked = sheet.category in state.selection,
                onToggle = { viewModel.toggle(sheet.category) },
                onClean = viewModel::cleanCategorySheetNow,
                onCopyPath = copyPath,
                onClose = viewModel::closeCategorySheet,
            )
        }
    }
    CustomBottomSheet(visible = state.appSheet != null, onDismiss = viewModel::closeAppSheet) {
        state.appSheet?.let { sheet ->
            AppSheetContent(
                sheet = sheet,
                onClearCache = viewModel::clearAppCacheNow,
                onClearData = {
                    dataDialog.showConfirm(
                        title = dataConfirmTitle,
                        content = dataConfirmBody,
                        confirm = dataConfirmOk,
                        dismiss = dataConfirmCancel,
                    )
                },
                onOpenSettings = { navController.openAppSettings(sheet.app.packageName) },
                onClose = viewModel::closeAppSheet,
            )
        }
    }
    ConfirmDialogHost(handle = dataDialog)
}
