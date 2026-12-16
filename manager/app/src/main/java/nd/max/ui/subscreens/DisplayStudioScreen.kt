/*
 * Copyright (C) 2026 Nader Magdy. All rights reserved.
 * Proprietary and confidential — not licensed for use, copying, or distribution
 * without prior written permission from the copyright holder.
 */
@file:OptIn(ExperimentalMaterial3Api::class)

package nd.max.ui.subscreens
import nd.max.ui.component.MaxDeviceInfoShortcut
import nd.max.ui.navigation.MaxDestination
import nd.max.ui.navigation.MaxNavActions

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.clickable
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material.icons.rounded.Animation
import androidx.compose.material.icons.rounded.AspectRatio
import androidx.compose.material.icons.rounded.Bedtime
import androidx.compose.material.icons.rounded.BlurOn
import androidx.compose.material.icons.rounded.ChevronRight
import androidx.compose.material.icons.rounded.Contrast
import androidx.compose.material.icons.rounded.DisplaySettings
import androidx.compose.material.icons.rounded.FormatSize
import androidx.compose.material.icons.rounded.InvertColors
import androidx.compose.material.icons.rounded.Nightlight
import androidx.compose.material.icons.rounded.NightlightRound
import androidx.compose.material.icons.rounded.PowerSettingsNew
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.Schedule
import androidx.compose.material.icons.rounded.Timer
import androidx.compose.material.icons.rounded.TouchApp
import androidx.compose.material.icons.rounded.Visibility
import androidx.compose.material.icons.rounded.WbSunny
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.LifecycleResumeEffect
import androidx.navigation.NavHostController
import nd.max.R
import nd.max.ui.component.*
import nd.max.ui.design.MaxHelpAction
import nd.max.ui.design.MaxListScreen
import nd.max.ui.design.MaxGroup
import nd.max.ui.design.MaxSection
import nd.max.ui.design.MaxSwitchRow
import nd.max.core.hardware.WriteVerification
import nd.max.core.policy.DangerConsent
import nd.max.ui.mainscreens.SectionLoadingIndicator
import nd.max.ui.mainscreens.TweaksSectionTitle
import nd.max.ui.viewmodel.DisplayStudioViewModel
import nd.max.ui.viewmodel.ResolutionViewModel
import nd.max.ui.viewmodel.TweakViewModel

private fun formatAnimationScale(scale: Float): String =
    if (scale == 0f) "Off" else "${if (scale == scale.toInt().toFloat()) scale.toInt() else scale}x"

private fun formatFontScale(scale: Float): String = "${(scale * 100).toInt()}%"

private fun formatTimeout(seconds: Int): String = when {
    seconds < 60 -> "${seconds}s"
    seconds < 3600 -> "${seconds / 60}m"
    else -> "${seconds / 3600}h"
}

private fun nearestPresetIndex(presets: List<Int>, value: Int): Int =
    presets.indices.minByOrNull { kotlin.math.abs(presets[it] - value) } ?: 0

@Composable
fun DisplayStudioScreen(
    navController: NavHostController,
    viewModel: DisplayStudioViewModel = hiltViewModel(),
    resolutionViewModel: ResolutionViewModel = viewModel(),
    tweakViewModel: TweakViewModel = viewModel()
) {
    val scrollBehavior = TopAppBarDefaults.exitUntilCollapsedScrollBehavior(rememberTopAppBarState())
    val listState = rememberLazyListState()
    val colorScheme = MaterialTheme.colorScheme
    val context = androidx.compose.ui.platform.LocalContext.current
    var showRefreshDialog by remember { mutableStateOf(false) }
    val sunlightRequest = remember { arrayOfNulls<Boolean>(1) }
    val sunlightGate = rememberDangerGate(
        id = DangerConsent.PANEL_SUNLIGHT,
        title = stringResource(R.string.sunlight_mode),
        message = stringResource(R.string.panel_sunlight_warning),
        confirmLabel = stringResource(R.string.node_tuning_apply),
    ) {
        val enabled = sunlightRequest[0]
        sunlightRequest[0] = null
        enabled?.let(viewModel::setSunlight)
    }

    LaunchedEffect(Unit) {
        resolutionViewModel.loadState()
        tweakViewModel.loadAllConfiguration(context)
    }
    LifecycleResumeEffect(viewModel) {
        viewModel.loadState(context)
        onPauseOrDispose { }
    }

    val activeW = resolutionViewModel.activeWidthPx
    val activeH = resolutionViewModel.activeHeightPx
    val nativeW = resolutionViewModel.nativeWidthPx.coerceAtLeast(1)
    val scale = (activeW.toFloat() / nativeW).coerceIn(0f, 1f)
    val currentHz = tweakViewModel.currentRefreshRate ?: resolutionViewModel.refreshRateHz
    val currentRateReason = tweakViewModel.currentRefreshRateReason

    ScreenAccentProvider(colorScheme.secondary) {
        MaxListScreen(
            title = stringResource(R.string.display_studio_title),
            onBack = { navController.popBackStack() },
            accentIcon = Icons.Rounded.DisplaySettings,
            accent = colorScheme.secondary,
            actions = {
                MaxHelpAction(
                    title = stringResource(R.string.display_studio_title),
                    body = stringResource(R.string.display_studio_desc),
                )
            }
        ) {
            if (!viewModel.isLoaded || !resolutionViewModel.isLoaded) {
                item {
                    Box(
                        Modifier.fillMaxWidth().padding(vertical = 48.dp),
                        contentAlignment = Alignment.Center
                    ) { SectionLoadingIndicator() }
                }
            } else {
                // الشرح انتقل إلى علامة الاستفهام في شريط العنوان.
                item {
                        DisplayHeroCard(
                            width = activeW,
                            height = activeH,
                            nativeWidth = resolutionViewModel.nativeWidthPx,
                            nativeHeight = resolutionViewModel.nativeHeightPx,
                            dpi = resolutionViewModel.activeDpi,
                            refresh = currentHz,
                            scale = scale,
                            onResolution = { MaxNavActions(navController).navigateTo(MaxDestination.Resolution) },
                            onRefresh = { showRefreshDialog = true },
                            trailing = {
                                // وبطاقة العرض تحشو نفسها ٢٠dp، فحاشية الباب صفر فلا يُحتسب
                                // البُعد مرّتين وتخرج الكلمة عن محاذاة عنوان البطاقة.
                                MaxDeviceInfoShortcut(
                                    navController = navController,
                                    from = MaxDestination.DisplayStudio,
                                    inset = 0.dp,
                                )
                            }
                        )
                    }

                    item { TweaksSectionTitle(stringResource(R.string.display_system_settings_title)) }
                    item {
                        val fontIndex = DisplayStudioViewModel.FONT_SCALE_PRESETS.indexOfFirst { it == viewModel.fontScale }.coerceAtLeast(0)
                        val timeoutIndex = DisplayStudioViewModel.SCREEN_TIMEOUT_PRESETS.indexOfFirst { it == viewModel.screenTimeoutSeconds }.coerceAtLeast(0)
                        ExpressiveList(
                            content = listOf(
                                {
                                    ExpressiveDropdownItem(
                                        icon = Icons.Rounded.FormatSize,
                                        title = stringResource(R.string.display_font_scale_title),
                                        items = DisplayStudioViewModel.FONT_SCALE_PRESETS.map(::formatFontScale),
                                        selectedIndex = fontIndex,
                                        onItemSelected = { viewModel.updateFontScale(DisplayStudioViewModel.FONT_SCALE_PRESETS[it]) }
                                    )
                                },
                                {
                                    ExpressiveDropdownItem(
                                        icon = Icons.Rounded.Timer,
                                        title = stringResource(R.string.display_screen_timeout_title),
                                        items = DisplayStudioViewModel.SCREEN_TIMEOUT_PRESETS.map(::formatTimeout),
                                        selectedIndex = timeoutIndex,
                                        onItemSelected = { viewModel.setScreenTimeout(DisplayStudioViewModel.SCREEN_TIMEOUT_PRESETS[it]) }
                                    )
                                },
                                {
                                    ExpressiveSwitchItem(
                                        icon = Icons.Rounded.NightlightRound,
                                        title = stringResource(R.string.display_night_light_title),
                                        summary = stringResource(R.string.display_night_light_desc),
                                        checked = viewModel.nightLightEnabled,
                                        onCheckedChange = viewModel::setNightLight
                                    )
                                },
                                {
                                    ExpressiveSwitchItem(
                                        icon = Icons.Rounded.Schedule,
                                        title = stringResource(R.string.display_night_schedule_title),
                                        summary = stringResource(R.string.display_night_schedule_desc),
                                        checked = viewModel.nightScheduleEnabled,
                                        onCheckedChange = { viewModel.setNightScheduleEnabled(context, it) }
                                    )
                                },
                                {
                                    ExpressiveDropdownItem(
                                        icon = Icons.Rounded.Nightlight,
                                        title = stringResource(R.string.display_night_start_title),
                                        items = HOUR_LABELS,
                                        enabled = viewModel.nightScheduleEnabled,
                                        selectedIndex = (viewModel.nightStartMinute / 60).coerceIn(0, HOUR_LABELS.lastIndex),
                                        onItemSelected = { viewModel.setNightStartMinute(context, it * 60) }
                                    )
                                },
                                {
                                    ExpressiveDropdownItem(
                                        icon = Icons.Rounded.WbSunny,
                                        title = stringResource(R.string.display_night_end_title),
                                        items = HOUR_LABELS,
                                        enabled = viewModel.nightScheduleEnabled,
                                        selectedIndex = (viewModel.nightEndMinute / 60).coerceIn(0, HOUR_LABELS.lastIndex),
                                        onItemSelected = { viewModel.setNightEndMinute(context, it * 60) }
                                    )
                                }
                            )
                        )
                    }

                    item { TweaksSectionTitle(stringResource(R.string.display_controls_title)) }
                    item {
                        ExpressiveList(
                            content = listOf(
                                {
                                    ExpressiveListItem(
                                        leadingContent = { LeadingIcon(icon = Icons.Rounded.AspectRatio) },
                                        headlineContent = { Text(stringResource(R.string.display_resolution_control_title)) },
                                        supportingContent = { Text("${activeW}×${activeH} · ${resolutionViewModel.activeDpi} DPI") },
                                        trailingContent = { Icon(Icons.Rounded.ChevronRight, null) },
                                        onClick = { MaxNavActions(navController).navigateTo(MaxDestination.Resolution) }
                                    )
                                },
                                {
                                    ExpressiveListItem(
                                        leadingContent = { LeadingIcon(icon = Icons.Rounded.Refresh) },
                                        headlineContent = { Text(stringResource(R.string.display_refresh_control_title)) },
                                        supportingContent = { Text(if (currentRateReason.equals("default", true)) "${currentHz} Hz · Auto" else "${currentHz} Hz · Fixed") },
                                        trailingContent = { Icon(Icons.Rounded.ChevronRight, null) },
                                        onClick = { showRefreshDialog = true }
                                    )
                                }
                            )
                        )
                    }

                    // **«الأهمّ أوّلًا»:** مقياس الحركة وعكس الألوان وضبابية النوافذ ووضع أشعة الشمس
                    // وضبط ألوان اللوحة إعدادات نادرة/متقدّمة؛ تجتمع في طيّة واحدة مغلقة في الذيل،
                    // ووصفها يخبر بما بداخلها قبل الفتح — لا تُحذف قدرة ولا يُخفى خيار.
                    item(key = "display_more_tools") {
                        MaxSection(
                            title = stringResource(R.string.max_more_tools_title),
                            description = stringResource(R.string.display_more_tools_note),
                            collapsible = true,
                            initiallyExpanded = false,
                        ) {
                            val animIndex = DisplayStudioViewModel.ANIMATION_SCALE_PRESETS.indexOfFirst { it == viewModel.animationScale }.coerceAtLeast(0)
                            val extraDimIndex = nearestPresetIndex(DisplayStudioViewModel.EXTRA_DIM_LEVEL_PRESETS, viewModel.extraDimLevel)
                            val stayAwakeLabels = listOf(
                                stringResource(R.string.display_stay_awake_never),
                                stringResource(R.string.display_stay_awake_ac),
                                stringResource(R.string.display_stay_awake_usb),
                                stringResource(R.string.display_stay_awake_wireless),
                                stringResource(R.string.display_stay_awake_any),
                            )
                            val stayAwakeIndex = DisplayStudioViewModel.STAY_AWAKE_MODES
                                .indexOf(viewModel.stayAwakeMode).coerceAtLeast(0)
                            val longPressIndex = DisplayStudioViewModel.LONG_PRESS_PRESETS
                                .indexOf(viewModel.longPressTimeoutMs)
                                .let { if (it >= 0) it else DisplayStudioViewModel.LONG_PRESS_PRESETS.indexOf(400).coerceAtLeast(0) }
                            ExpressiveList(
                                content = listOf(
                                    {
                                        ExpressiveDropdownItem(
                                            icon = Icons.Rounded.Animation,
                                            title = stringResource(R.string.display_animation_scale_title),
                                            items = DisplayStudioViewModel.ANIMATION_SCALE_PRESETS.map(::formatAnimationScale),
                                            selectedIndex = animIndex,
                                            enabled = !viewModel.animationScaleBusy,
                                            onItemSelected = { viewModel.updateAnimationScale(DisplayStudioViewModel.ANIMATION_SCALE_PRESETS[it]) }
                                        )
                                    },
                                    {
                                        ExpressiveSwitchItem(
                                            icon = Icons.Rounded.InvertColors,
                                            title = stringResource(R.string.display_color_inversion_title),
                                            summary = stringResource(R.string.display_color_inversion_desc),
                                            checked = viewModel.colorInversionEnabled,
                                            onCheckedChange = viewModel::setColorInversion
                                        )
                                    },
                                    {
                                        ExpressiveSwitchItem(
                                            icon = Icons.Rounded.Bedtime,
                                            title = stringResource(R.string.display_extra_dim_title),
                                            summary = stringResource(R.string.display_extra_dim_desc),
                                            checked = viewModel.extraDimEnabled,
                                            onCheckedChange = viewModel::setExtraDim
                                        )
                                    },
                                    {
                                        ExpressiveDropdownItem(
                                            icon = Icons.Rounded.Bedtime,
                                            title = stringResource(R.string.display_extra_dim_level_title),
                                            items = DisplayStudioViewModel.EXTRA_DIM_LEVEL_PRESETS.map { "$it%" },
                                            enabled = viewModel.extraDimEnabled,
                                            selectedIndex = extraDimIndex,
                                            onItemSelected = { viewModel.applyExtraDimLevel(DisplayStudioViewModel.EXTRA_DIM_LEVEL_PRESETS[it]) }
                                        )
                                    },
                                    {
                                        ExpressiveSwitchItem(
                                            icon = Icons.Rounded.Contrast,
                                            title = stringResource(R.string.display_grayscale_title),
                                            summary = stringResource(R.string.display_grayscale_desc),
                                            checked = viewModel.grayscaleEnabled,
                                            onCheckedChange = viewModel::setGrayscale
                                        )
                                    },
                                    {
                                        ExpressiveDropdownItem(
                                            icon = Icons.Rounded.PowerSettingsNew,
                                            title = stringResource(R.string.display_stay_awake_title),
                                            items = stayAwakeLabels,
                                            selectedIndex = stayAwakeIndex,
                                            onItemSelected = { viewModel.applyStayAwakeMode(DisplayStudioViewModel.STAY_AWAKE_MODES[it]) }
                                        )
                                    },
                                    {
                                        ExpressiveDropdownItem(
                                            icon = Icons.Rounded.Timer,
                                            title = stringResource(R.string.display_long_press_title),
                                            items = DisplayStudioViewModel.LONG_PRESS_PRESETS.map { "$it ms" },
                                            selectedIndex = longPressIndex,
                                            onItemSelected = { viewModel.setLongPressTimeout(DisplayStudioViewModel.LONG_PRESS_PRESETS[it]) }
                                        )
                                    },
                                    {
                                        ExpressiveSwitchItem(
                                            icon = Icons.Rounded.TouchApp,
                                            title = stringResource(R.string.display_touch_show_title),
                                            summary = stringResource(R.string.display_touch_show_desc),
                                            checked = viewModel.showTouchesEnabled,
                                            onCheckedChange = viewModel::setShowTouches
                                        )
                                    },
                                    {
                                        ExpressiveSwitchItem(
                                            icon = Icons.Rounded.Visibility,
                                            title = stringResource(R.string.display_pointer_location_title),
                                            summary = stringResource(R.string.display_pointer_location_desc),
                                            checked = viewModel.pointerLocationEnabled,
                                            onCheckedChange = viewModel::setPointerLocation
                                        )
                                    },
                                    {
                                        ExpressiveSwitchItem(
                                            icon = Icons.Rounded.BlurOn,
                                            title = stringResource(R.string.display_blur_title),
                                            summary = stringResource(R.string.display_blur_desc),
                                            checked = viewModel.windowBlurDisabled,
                                            onCheckedChange = viewModel::applyWindowBlurDisabled
                                        )
                                    }
                                )
                            )
                            if (viewModel.animationScaleFailed) {
                                Text(
                                    text = stringResource(R.string.display_animation_scale_failed),
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.error,
                                    modifier = Modifier.padding(horizontal = nd.max.ui.design.MaxSpace.md)
                                )
                            }
                            if (viewModel.sunlightNode != null) {
                                MaxSection(title = stringResource(R.string.sunlight_mode)) {
                                    MaxGroup {
                                        MaxSwitchRow(
                                            title = stringResource(R.string.sunlight_mode),
                                            subtitle = stringResource(R.string.panel_sunlight_desc),
                                            checked = viewModel.sunlightEnabled == true,
                                            enabled = !viewModel.sunlightBusy && viewModel.sunlightEnabled != null,
                                            lockedReason = if (viewModel.sunlightEnabled == null) stringResource(R.string.status_unknown) else null,
                                            onCheckedChange = { enabled ->
                                                if (enabled) {
                                                    sunlightRequest[0] = true
                                                    sunlightGate()
                                                } else {
                                                    viewModel.setSunlight(false)
                                                }
                                            },
                                        )
                                    }
                                    viewModel.sunlightOutcome?.let { outcome ->
                                        Text(stringResource(if (outcome == WriteVerification.Outcome.MATCHED) R.string.node_tuning_applied else R.string.node_tuning_unverified))
                                    }
                                }
                            }
                            PanelColorTuningSection()
                        }
                    }
                }
            }
    }

    RefreshRatePickerDialog(
        show = showRefreshDialog,
        currentReason = currentRateReason,
        onDismiss = { showRefreshDialog = false },
        onRefreshRatePicker = { reason -> tweakViewModel.executeSetRefreshRates(reason, context) }
    )
}

@Composable
private fun DisplayHeroCard(
    width: Int,
    height: Int,
    nativeWidth: Int,
    nativeHeight: Int,
    dpi: Int,
    refresh: Int?,
    scale: Float,
    onResolution: () -> Unit,
    onRefresh: () -> Unit,
    trailing: (@Composable () -> Unit)? = null
) {
    val cs = MaterialTheme.colorScheme
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(cs.surfaceContainerLow, MaterialTheme.shapes.extraLarge)
            .padding(20.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            ScreenAccentGlyph(Icons.Rounded.DisplaySettings, cs.secondary, 42.dp)
            Spacer(Modifier.width(12.dp))
            Column(Modifier.weight(1f)) {
                Text(stringResource(R.string.display_studio_badge_display), style = MaterialTheme.typography.labelLarge, color = cs.secondary, fontWeight = FontWeight.Bold)
                Text(stringResource(R.string.display_studio_live_panel_config), style = MaterialTheme.typography.bodyMedium, color = cs.onSurfaceVariant)
            }
            Surface(shape = MaterialTheme.shapes.large, color = cs.secondaryContainer) {
                Text(stringResource(R.string.display_studio_badge_live), Modifier.padding(horizontal = 12.dp, vertical = 7.dp), color = cs.onSecondaryContainer, style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold)
            }
        }
        Spacer(Modifier.height(18.dp))
        Text("${width} × ${height}", style = MaterialTheme.typography.displaySmall, fontWeight = FontWeight.Bold)
        Text(stringResource(R.string.display_studio_current_canvas), style = MaterialTheme.typography.bodyMedium, color = cs.onSurfaceVariant)
        Spacer(Modifier.height(16.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
            DisplayMetric(stringResource(R.string.display_studio_metric_refresh), "${refresh ?: 0} Hz", Modifier.weight(1f), onRefresh)
            DisplayMetric(stringResource(R.string.display_studio_metric_density), "$dpi DPI", Modifier.weight(1f), null)
            DisplayMetric(stringResource(R.string.display_studio_metric_scale), "${(scale * 100).toInt()}%", Modifier.weight(1f), onResolution)
        }
        Spacer(Modifier.height(12.dp))
        if (nativeWidth > 0 && nativeHeight > 0) {
            Text(stringResource(R.string.display_studio_native, nativeWidth, nativeHeight), style = MaterialTheme.typography.bodySmall, color = cs.onSurfaceVariant)
        }
        // وباب قسم الشاشة في «معلومات الجهاز» آخر بطاقة العرض — وهي أوّل بطاقة في الشاشة.
        // وبلا خطّ فاصل: هذه البطاقة تفصل بمقدار فراغ لا بخطوط، فالفاصل فيها عنصر غريب.
        trailing?.invoke()
    }
}

@Composable
private fun DisplayMetric(label: String, value: String, modifier: Modifier, onClick: (() -> Unit)?) {
    val cs = MaterialTheme.colorScheme
    Surface(
        modifier = modifier.then(
            if (onClick != null) Modifier.clickable(onClick = onClick) else Modifier
        ),
        shape = MaterialTheme.shapes.large,
        color = cs.surfaceContainer
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .then(if (onClick != null) Modifier.padding(12.dp) else Modifier.padding(12.dp)),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(label, style = MaterialTheme.typography.labelMedium, color = cs.onSurfaceVariant)
            Text(value, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
        }
    }
}

/**
 * ساعات اليوم كما تُختار من القائمة: `00:00`..`23:00`.
 *
 * الدقائق لا تُعرض: نافذة ليلية تُضبط بالساعة، ودقّة الدقيقة تُوهم بضبط لا يقع
 * فعلًا لأن المنبّه نفسه غير دقيق (يُجمعه النظام لتوفير البطارية).
 */
private val HOUR_LABELS: List<String> = (0..23).map { formatHour(it) }

private fun formatHour(hour: Int): String = "%02d:00".format(hour)
