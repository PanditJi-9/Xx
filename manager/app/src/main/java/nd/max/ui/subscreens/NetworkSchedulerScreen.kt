/*
 * Copyright (C) 2026-2027 Zexshia
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

/*
 * Traffic & Scheduler.
 *
 * The old layout opened with a decorative card that counted how many knobs
 * the kernel exposed, then repeated an explanatory paragraph above every
 * group. Counting knobs is not a decision, so the card is gone and the screen
 * is now the controls themselves: current values live on the rows that change
 * them, the long-form explanation moved to the top bar help, and the raw
 * kernel parameters stay folded until asked for.
 */

package nd.max.ui.subscreens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.*
import androidx.compose.material.icons.rounded.*
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import nd.max.R
import nd.max.ui.component.CustomContentDialog
import nd.max.ui.component.ScreenAccentProvider
import nd.max.ui.design.MAX_VALUE_UNAVAILABLE
import nd.max.ui.design.MaxBullets
import nd.max.ui.design.MaxChoiceRow
import nd.max.ui.design.MaxCondition
import nd.max.ui.design.MaxConditionKind
import nd.max.ui.design.MaxGroup
import nd.max.ui.design.MaxGroupDivider
import nd.max.ui.design.MaxHelpAction
import nd.max.ui.design.MaxRow
import nd.max.ui.design.MaxScreen
import nd.max.ui.design.MaxSection
import nd.max.ui.design.MaxSpace
import nd.max.ui.design.MaxSwitchRow
import nd.max.ui.viewmodel.NetworkPolicyViewModel
import nd.max.ui.viewmodel.NetworkSchedulerViewModel

/** Kernel nodes this screen reads; shown as machine truth on condition panels. */
private const val KERNEL_SOURCES = "/proc/sys/net/ipv4 \u00b7 /proc/sys/kernel"

@Composable
fun NetworkSchedulerScreen(
    navController: NavController,
    viewModel: NetworkSchedulerViewModel = viewModel(),
    policyViewModel: NetworkPolicyViewModel = hiltViewModel()
) {
    val accent = MaterialTheme.colorScheme.primary

    LaunchedEffect(Unit) {
        viewModel.loadState()
        policyViewModel.loadState()
    }

    // Secondary choices and raw parameters are folded: one section, one idea.
    var congestionExpanded by remember { mutableStateOf(false) }
    var scalingExpanded by remember { mutableStateOf(false) }
    var advancedExpanded by remember { mutableStateOf(false) }

    val screenTitle = stringResource(R.string.net_sched_title)

    val condition = when (viewModel.isAvailable) {
        null -> MaxCondition(
            kind = MaxConditionKind.Loading,
            title = screenTitle,
            detail = stringResource(R.string.net_sched_probe_detail),
            technicalDetail = KERNEL_SOURCES
        )

        false -> if (policyViewModel.privateDnsSupported || policyViewModel.wifiScanAvailable || policyViewModel.mobileDataAlwaysOnAvailable) {
            null
        } else {
            MaxCondition(
                kind = MaxConditionKind.Unsupported,
                title = screenTitle,
                detail = stringResource(R.string.net_sched_unavailable),
                technicalDetail = KERNEL_SOURCES
            )
        }

        else -> null
    }

    ScreenAccentProvider(accent) {
        MaxScreen(
            title = screenTitle,
            onBack = { navController.popBackStack() },
            accentIcon = Icons.Rounded.NetworkCheck,
            accent = accent,
            condition = condition,
            actions = {
                MaxHelpAction(
                    title = screenTitle,
                    body = listOf(stringResource(R.string.net_sched_menu_desc), stringResource(R.string.sched_advanced_desc)).joinToString(separator = "\n\n")
                )
            }
        ) {
            NetworkSection(
                vm = viewModel,
                congestionExpanded = congestionExpanded,
                onToggleCongestion = { congestionExpanded = !congestionExpanded }
            )
            PrivateDnsSection(policyViewModel)
            WifiPolicySection(policyViewModel)
            MobilePolicySection(policyViewModel)
            MtuSection(policyViewModel)
            SchedulerSection(
                vm = viewModel,
                scalingExpanded = scalingExpanded,
                onToggleScaling = { scalingExpanded = !scalingExpanded }
            )
            UclampSection(vm = viewModel)
            AdvancedSection(
                vm = viewModel,
                expanded = advancedExpanded,
                onToggle = { advancedExpanded = !advancedExpanded }
            )
        }
    }
}

@Composable
private fun NetworkSection(
    vm: NetworkSchedulerViewModel,
    congestionExpanded: Boolean,
    onToggleCongestion: () -> Unit
) {
    val rows = buildList<@Composable () -> Unit> {
        if (vm.hasTcpCongestion) add {
            MaxRow(
                title = stringResource(R.string.net_congestion_title),
                subtitle = stringResource(R.string.net_congestion_desc),
                icon = Icons.Rounded.NetworkCheck,
                onClick = onToggleCongestion,
                trailing = {
                    ValueChevron(
                        value = vm.tcpCongestion.ifBlank { MAX_VALUE_UNAVAILABLE },
                        expanded = congestionExpanded
                    )
                }
            )
            if (congestionExpanded) {
                // Algorithm tokens come from the kernel, so they are not translated.
                vm.availableCongestion.forEach { algorithm ->
                    MaxGroupDivider()
                    MaxChoiceRow(
                        title = algorithm,
                        selected = algorithm == vm.tcpCongestion,
                        onSelect = { vm.setTcpCongestion(algorithm) }
                    )
                }
            }
        }
        if (vm.hasSyncookies) add {
            MaxSwitchRow(
                title = stringResource(R.string.net_syncookies_title),
                subtitle = stringResource(R.string.net_syncookies_desc),
                icon = Icons.Rounded.Security,
                checked = vm.syncookiesEnabled,
                onCheckedChange = vm::setSyncookies
            )
        }
        if (vm.hasTcpReuse) add {
            MaxSwitchRow(
                title = stringResource(R.string.net_tcp_reuse_title),
                subtitle = stringResource(R.string.net_tcp_reuse_desc),
                icon = Icons.Rounded.Sync,
                checked = vm.tcpReuseEnabled,
                onCheckedChange = vm::setTcpReuse
            )
        }
        if (vm.hasTcpFastopen) add {
            MaxSwitchRow(
                title = stringResource(R.string.net_tcp_fastopen_title),
                subtitle = stringResource(R.string.net_tcp_fastopen_desc),
                icon = Icons.Rounded.Bolt,
                checked = vm.tcpFastopenEnabled,
                onCheckedChange = vm::setTcpFastopen
            )
        }
        if (vm.hasTcpSack) add {
            MaxSwitchRow(
                title = stringResource(R.string.net_tcp_sack_title),
                subtitle = stringResource(R.string.net_tcp_sack_desc),
                icon = Icons.Rounded.CheckCircle,
                checked = vm.tcpSackEnabled,
                onCheckedChange = vm::setTcpSack
            )
        }
        if (vm.hasTcpEcn) add {
            MaxSwitchRow(
                title = stringResource(R.string.net_tcp_ecn_title),
                subtitle = stringResource(R.string.net_tcp_ecn_desc),
                icon = Icons.Rounded.Warning,
                checked = vm.tcpEcnEnabled,
                onCheckedChange = vm::setTcpEcn
            )
        }
        if (vm.hasTcpLowLatency) add {
            MaxSwitchRow(
                title = stringResource(R.string.net_tcp_low_latency_title),
                subtitle = stringResource(R.string.net_tcp_low_latency_desc),
                icon = Icons.Rounded.Speed,
                checked = vm.tcpLowLatencyEnabled,
                onCheckedChange = vm::setTcpLowLatency
            )
        }
    }
    if (rows.isEmpty()) return

    MaxSection(title = stringResource(R.string.net_section_title)) {
        MaxGroup {
            rows.forEachIndexed { index, row ->
                if (index > 0) MaxGroupDivider()
                row()
            }
        }
    }
}

@Composable
private fun SchedulerSection(
    vm: NetworkSchedulerViewModel,
    scalingExpanded: Boolean,
    onToggleScaling: () -> Unit
) {
    val rows = buildList<@Composable () -> Unit> {
        if (vm.hasBore) add {
            MaxSwitchRow(
                title = stringResource(R.string.sched_bore_title),
                subtitle = stringResource(R.string.sched_bore_desc),
                icon = Icons.Rounded.Speed,
                checked = vm.boreEnabled,
                onCheckedChange = vm::setBore
            )
        }
        if (vm.hasAutogroup) add {
            MaxSwitchRow(
                title = stringResource(R.string.sched_autogroup_title),
                subtitle = stringResource(R.string.sched_autogroup_desc),
                icon = Icons.Rounded.Sync,
                checked = vm.autogroupEnabled,
                onCheckedChange = vm::setAutogroup
            )
        }
        if (vm.hasChildRunsFirst) add {
            MaxSwitchRow(
                title = stringResource(R.string.sched_child_runs_first_title),
                subtitle = stringResource(R.string.sched_child_runs_first_desc),
                icon = Icons.Rounded.Bolt,
                checked = vm.childRunsFirstEnabled,
                onCheckedChange = vm::setChildRunsFirst
            )
        }
        if (vm.hasSchedstats) add {
            MaxSwitchRow(
                title = stringResource(R.string.sched_stats_title),
                subtitle = stringResource(R.string.sched_stats_desc),
                icon = Icons.Rounded.QueryStats,
                checked = vm.schedstatsEnabled,
                onCheckedChange = vm::setSchedstats
            )
        }
        if (vm.hasCstateAware) add {
            MaxSwitchRow(
                title = stringResource(R.string.sched_cstate_aware_title),
                subtitle = stringResource(R.string.sched_cstate_aware_desc),
                icon = Icons.Rounded.BatteryChargingFull,
                checked = vm.cstateAwareEnabled,
                onCheckedChange = vm::setCstateAware
            )
        }
        if (vm.hasTunableScaling) add {
            val labels = listOf(
                stringResource(R.string.sched_tunable_scaling_none),
                stringResource(R.string.sched_tunable_scaling_log),
                stringResource(R.string.sched_tunable_scaling_linear)
            )
            MaxRow(
                title = stringResource(R.string.sched_tunable_scaling_title),
                subtitle = stringResource(R.string.sched_tunable_scaling_desc),
                icon = Icons.Rounded.Tune,
                onClick = onToggleScaling,
                trailing = {
                    ValueChevron(
                        value = labels.getOrNull(vm.tunableScalingIndex)
                            ?: MAX_VALUE_UNAVAILABLE,
                        expanded = scalingExpanded
                    )
                }
            )
            if (scalingExpanded) {
                labels.forEachIndexed { index, label ->
                    MaxGroupDivider()
                    MaxChoiceRow(
                        title = label,
                        selected = index == vm.tunableScalingIndex,
                        onSelect = { vm.setTunableScaling(index) }
                    )
                }
            }
        }
    }
    if (rows.isEmpty()) return

    MaxSection(title = stringResource(R.string.sched_section_title)) {
        MaxGroup {
            rows.forEachIndexed { index, row ->
                if (index > 0) MaxGroupDivider()
                row()
            }
        }
    }
}

@Composable
private fun UclampSection(vm: NetworkSchedulerViewModel) {
    if (!vm.hasUclampMax && !vm.hasUclampMin) return

    MaxSection(title = stringResource(R.string.sched_uclamp_section_title)) {
        MaxGroup {
            if (vm.hasUclampMax) {
                RawValueRow(
                    title = stringResource(R.string.sched_uclamp_max_title),
                    value = vm.uclampMaxValue,
                    onConfirm = vm::setUclampMax
                )
            }
            if (vm.hasUclampMax && vm.hasUclampMin) MaxGroupDivider()
            if (vm.hasUclampMin) {
                RawValueRow(
                    title = stringResource(R.string.sched_uclamp_min_title),
                    value = vm.uclampMinValue,
                    onConfirm = vm::setUclampMin
                )
            }
        }
        // The 0-1024 capacity range is needed to type a valid value, so it stays
        // next to the fields instead of hiding in help.
        MaxBullets(lines = listOf(stringResource(R.string.sched_uclamp_desc)))
    }
}

@Composable
private fun AdvancedSection(
    vm: NetworkSchedulerViewModel,
    expanded: Boolean,
    onToggle: () -> Unit
) {
    val tunables = vm.genericTunables
    val count = tunables.size + if (vm.hasPrintk) 1 else 0
    if (count == 0) return

    MaxGroup {
        MaxRow(
            title = stringResource(R.string.sched_advanced_section_title),
            icon = Icons.Rounded.Tune,
            onClick = onToggle,
            trailing = {
                ValueChevron(value = count.toString(), expanded = expanded)
            }
        )
        if (expanded) {
            tunables.forEach { tunable ->
                MaxGroupDivider()
                RawValueRow(
                    title = stringResource(tunable.labelRes),
                    value = tunable.value,
                    onConfirm = { value -> vm.setGenericTunable(tunable.path, value) }
                )
            }
            if (vm.hasPrintk) {
                MaxGroupDivider()
                RawValueRow(
                    title = stringResource(R.string.sched_printk_title),
                    value = vm.printkValue,
                    onConfirm = vm::setPrintk,
                    subtitle = stringResource(R.string.sched_printk_desc)
                )
            }
        }
    }
}

@Composable
private fun PrivateDnsSection(vm: NetworkPolicyViewModel) {
    if (!vm.privateDnsSupported) return

    MaxSection(
        title = stringResource(R.string.net_policy_private_dns_title),
        description = stringResource(R.string.net_policy_private_dns_desc)
    ) {
        MaxGroup {
            MaxChoiceRow(
                title = stringResource(R.string.net_policy_private_dns_off),
                selected = vm.privateDnsMode == NetworkPolicyViewModel.MODE_OFF,
                enabled = !vm.privateDnsBusy,
                onSelect = { vm.setPrivateDns(NetworkPolicyViewModel.MODE_OFF) }
            )
            MaxGroupDivider()
            MaxChoiceRow(
                title = stringResource(R.string.net_policy_private_dns_auto),
                selected = vm.privateDnsMode == NetworkPolicyViewModel.MODE_OPPORTUNISTIC,
                enabled = !vm.privateDnsBusy,
                onSelect = { vm.setPrivateDns(NetworkPolicyViewModel.MODE_OPPORTUNISTIC) }
            )
            MaxGroupDivider()
            MaxChoiceRow(
                title = stringResource(R.string.net_policy_private_dns_hostname),
                selected = vm.privateDnsMode == NetworkPolicyViewModel.MODE_HOSTNAME,
                enabled = !vm.privateDnsBusy,
                onSelect = {
                    vm.setPrivateDns(
                        NetworkPolicyViewModel.MODE_HOSTNAME,
                        vm.privateDnsSpecifier.ifBlank {
                            NetworkPolicyViewModel.providers.first().host
                        }
                    )
                }
            )
        }

        if (vm.privateDnsMode == NetworkPolicyViewModel.MODE_HOSTNAME) {
            MaxGroup {
                NetworkPolicyViewModel.providers.forEachIndexed { index, provider ->
                    if (index > 0) MaxGroupDivider()
                    MaxChoiceRow(
                        title = provider.label,
                        subtitle = provider.host,
                        selected = vm.privateDnsSpecifier == provider.host,
                        enabled = !vm.privateDnsBusy,
                        onSelect = {
                            vm.setPrivateDns(NetworkPolicyViewModel.MODE_HOSTNAME, provider.host)
                        }
                    )
                }
                MaxGroupDivider()
                RawValueRow(
                    title = stringResource(R.string.net_policy_private_dns_custom),
                    value = vm.privateDnsSpecifier,
                    onConfirm = { value ->
                        vm.setPrivateDns(NetworkPolicyViewModel.MODE_HOSTNAME, value)
                    }
                )
            }
        }

        if (vm.privateDnsFailed) {
            PolicyNote(stringResource(R.string.net_policy_private_dns_failed))
        }
    }
}

@Composable
private fun WifiPolicySection(vm: NetworkPolicyViewModel) {
    if (!vm.wifiScanAvailable) return
    var confirmRestart by remember { mutableStateOf(false) }

    MaxSection(
        title = stringResource(R.string.net_policy_wifi_title),
        description = stringResource(R.string.net_policy_wifi_desc)
    ) {
        MaxGroup {
            MaxSwitchRow(
                title = stringResource(R.string.net_policy_wifi_scan),
                subtitle = stringResource(R.string.net_policy_wifi_scan_desc),
                icon = Icons.Rounded.Wifi,
                checked = vm.wifiScanEnabled,
                enabled = !vm.wifiScanBusy,
                onCheckedChange = vm::setWifiScan
            )
            if (vm.wifiScanThrottleAvailable) {
                MaxGroupDivider()
                MaxSwitchRow(
                    title = stringResource(R.string.net_policy_wifi_scan_throttle),
                    subtitle = stringResource(R.string.net_policy_wifi_scan_throttle_desc),
                    icon = Icons.Rounded.Speed,
                    checked = vm.wifiScanThrottleEnabled,
                    enabled = !vm.wifiScanThrottleBusy,
                    onCheckedChange = vm::setWifiScanThrottle
                )
            }
            MaxGroupDivider()
            MaxRow(
                title = stringResource(R.string.net_policy_wifi_restart),
                subtitle = if (vm.wifiEnabled == false) {
                    stringResource(R.string.net_policy_wifi_off)
                } else {
                    stringResource(R.string.net_policy_wifi_restart_desc)
                },
                icon = Icons.Rounded.Sync,
                enabled = !vm.wifiRestartBusy && vm.wifiEnabled != false,
                onClick = { confirmRestart = true }
            )
        }
        if (vm.wifiScanFailed) {
            PolicyNote(stringResource(R.string.net_policy_wifi_scan_failed))
        }
        if (vm.wifiScanThrottleFailed) {
            PolicyNote(stringResource(R.string.net_policy_write_failed))
        }
        if (vm.wifiRestartFailed) {
            PolicyNote(stringResource(R.string.net_policy_wifi_restart_failed))
        }
    }

    CustomContentDialog(
        visible = confirmRestart,
        title = stringResource(R.string.net_policy_wifi_restart_title),
        onDismiss = { confirmRestart = false },
        onConfirm = {
            confirmRestart = false
            vm.restartWifi()
        }
    ) {
        Text(
            text = stringResource(R.string.net_policy_wifi_restart_body),
            style = MaterialTheme.typography.bodyMedium
        )
    }
}

@Composable
private fun MobilePolicySection(vm: NetworkPolicyViewModel) {
    if (!vm.mobileDataAlwaysOnAvailable) return

    MaxSection(
        title = stringResource(R.string.net_policy_mobile_title),
        description = stringResource(R.string.net_policy_mobile_desc)
    ) {
        MaxGroup {
            MaxSwitchRow(
                title = stringResource(R.string.net_policy_mobile_always_on),
                subtitle = stringResource(R.string.net_policy_mobile_always_on_desc),
                icon = Icons.Rounded.NetworkCheck,
                checked = vm.mobileDataAlwaysOnEnabled,
                enabled = !vm.mobileDataAlwaysOnBusy,
                onCheckedChange = vm::setMobileDataAlwaysOn
            )
        }
        if (vm.mobileDataAlwaysOnFailed) {
            PolicyNote(stringResource(R.string.net_policy_write_failed))
        }
    }
}

@Composable
private fun MtuSection(vm: NetworkPolicyViewModel) {
    val iface = vm.interfaceName ?: return
    val current = vm.mtu ?: return

    MaxSection(
        title = stringResource(R.string.net_policy_mtu_title),
        description = stringResource(R.string.net_policy_mtu_desc, iface)
    ) {
        MaxGroup {
            MaxRow(
                title = stringResource(R.string.net_policy_mtu_current),
                subtitle = iface,
                trailing = {
                    Text(
                        text = current.toString(),
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold
                    )
                }
            )
            vm.mtuPresets.forEach { value ->
                MaxGroupDivider()
                MaxChoiceRow(
                    title = value.toString(),
                    selected = current == value,
                    enabled = !vm.mtuBusy,
                    onSelect = { vm.setMtu(value) }
                )
            }
        }
        if (vm.mtuFailed) {
            PolicyNote(stringResource(R.string.net_policy_mtu_failed))
        }
    }
}

@Composable
private fun PolicyNote(text: String) {
    Text(
        text = text,
        style = MaterialTheme.typography.bodySmall,
        color = MaterialTheme.colorScheme.error,
        modifier = Modifier.padding(horizontal = MaxSpace.groupPadding, vertical = MaxSpace.sm)
    )
}

/**
 * Trailing slot for a row that both reports the live value and expands to the
 * choices behind it. No trust chip: these are settings, not measurements.
 */
@Composable
private fun ValueChevron(value: String, expanded: Boolean) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(MaxSpace.xs)
    ) {
        Text(
            text = value,
            style = MaterialTheme.typography.titleSmall,
            fontWeight = FontWeight.Bold,
            maxLines = 1
        )
        Icon(
            imageVector = if (expanded) {
                Icons.Rounded.ExpandLess
            } else {
                Icons.Rounded.ExpandMore
            },
            contentDescription = null
        )
    }
}

/**
 * A kernel value that has no safe range to offer as a slider: the row shows
 * what the node currently holds and editing happens in a dialog, so a typo
 * cannot be written by dragging.
 */
@Composable
private fun RawValueRow(
    title: String,
    value: String,
    onConfirm: (String) -> Unit,
    subtitle: String? = null
) {
    var dialogVisible by remember { mutableStateOf(false) }
    var pendingValue by remember(value, dialogVisible) { mutableStateOf(value) }

    MaxRow(
        title = title,
        subtitle = subtitle,
        onClick = { dialogVisible = true },
        trailing = {
            Text(
                text = value.ifBlank { MAX_VALUE_UNAVAILABLE },
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.Bold,
                maxLines = 1
            )
        }
    )

    CustomContentDialog(
        visible = dialogVisible,
        title = title,
        onDismiss = { dialogVisible = false },
        onConfirm = {
            onConfirm(pendingValue.trim())
            dialogVisible = false
        }
    ) {
        OutlinedTextField(
            value = pendingValue,
            onValueChange = { pendingValue = it },
            label = { Text(stringResource(R.string.net_sched_edit_value)) },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )
    }
}
