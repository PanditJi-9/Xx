/* Copyright (C) 2026 Nader Magdy. All rights reserved. */
package nd.max.ui.hidden

import androidx.annotation.StringRes
import nd.max.R
import nd.max.core.hidden.HiddenSettingsKey

/**
 * ربط مفاتيح الكتالوج بنصوص العرض. مفصول عن `HiddenSettingsScreen` حتى تبقى الشاشة
 * تخطيطًا، ويبقى كل نصّ في مكان واحد قابل للمراجعة والترجمة.
 */
@StringRes
fun HiddenSettingsKey.titleRes(): Int = when (this) {
    HiddenSettingsKey.RadioInfo -> R.string.hidden_settings_radio_info
    HiddenSettingsKey.TestingSettings -> R.string.hidden_settings_testing
    HiddenSettingsKey.NotificationHistory -> R.string.hidden_settings_notification_history
    HiddenSettingsKey.RunningServices -> R.string.hidden_settings_running_services
    HiddenSettingsKey.MemorySettings -> R.string.hidden_settings_memory
    HiddenSettingsKey.DemoMode -> R.string.hidden_settings_demo_mode
    HiddenSettingsKey.NightDisplay -> R.string.hidden_settings_night_display
    HiddenSettingsKey.NotificationStation -> R.string.hidden_settings_notification_station
    HiddenSettingsKey.UsageAccess -> R.string.hidden_settings_usage_access
    HiddenSettingsKey.PremiumSms -> R.string.hidden_settings_premium_sms
    HiddenSettingsKey.EngineerMode -> R.string.hidden_settings_engineer_mode
}

@StringRes
fun HiddenSettingsKey.detailRes(): Int = when (this) {
    HiddenSettingsKey.RadioInfo -> R.string.hidden_settings_radio_info_detail
    HiddenSettingsKey.TestingSettings -> R.string.hidden_settings_testing_detail
    HiddenSettingsKey.NotificationHistory -> R.string.hidden_settings_notification_history_detail
    HiddenSettingsKey.RunningServices -> R.string.hidden_settings_running_services_detail
    HiddenSettingsKey.MemorySettings -> R.string.hidden_settings_memory_detail
    HiddenSettingsKey.DemoMode -> R.string.hidden_settings_demo_mode_detail
    HiddenSettingsKey.NightDisplay -> R.string.hidden_settings_night_display_detail
    HiddenSettingsKey.NotificationStation -> R.string.hidden_settings_notification_station_detail
    HiddenSettingsKey.UsageAccess -> R.string.hidden_settings_usage_access_detail
    HiddenSettingsKey.PremiumSms -> R.string.hidden_settings_premium_sms_detail
    HiddenSettingsKey.EngineerMode -> R.string.hidden_settings_engineer_mode_detail
}
