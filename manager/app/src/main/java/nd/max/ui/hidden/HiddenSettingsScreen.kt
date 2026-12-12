/* Copyright (C) 2026 Nader Magdy. All rights reserved. */
package nd.max.ui.hidden

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.Settings
import androidx.compose.material.icons.rounded.VisibilityOff
import androidx.compose.material.icons.rounded.WarningAmber
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.res.stringResource
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import nd.max.R
import nd.max.core.hidden.HiddenSettingRisk
import nd.max.ui.activitylauncher.LaunchOutcome
import nd.max.ui.design.MaxCondition
import nd.max.ui.design.MaxConditionKind
import nd.max.ui.design.MaxGroup
import nd.max.ui.design.MaxGroupDivider
import nd.max.ui.design.MaxListScreen
import nd.max.ui.design.MaxRow
import nd.max.ui.design.MaxTone

/**
 * الإعدادات المخفية: شاشات نظام يعلنها الروم فعليًا ولا يعرضها الإعدادات.
 *
 * **القراءة أولًا:** الصفوف لا تُبنى من الكتالوج وحده، بل من أنشطة `PackageManager`
 * المُتحقَّق منها على هذا الجهاز. فإن لم يوجد شيء، تقول الشاشة ذلك بصراحة بدل أن تعرض
 * أسماءً لا تفتح.
 *
 * **والفتح ليس كتابة:** نية صريحة عبر `ActivityLauncher`، ومسار جذر فقط للنشاط غير
 * المُصدَّر إن كان الجذر متاحًا. ولا قيمة تُكتب من التطبيق هنا؛ تحذير الشاشة يشرح أن
 * بعض هذه الشاشات يغيّر سلوك الراديو أو الشبكة أو العرض بنفسه.
 */
@Composable
fun HiddenSettingsScreen(navController: NavController) {
    val viewModel: HiddenSettingsViewModel = viewModel()
    val state by viewModel.state.collectAsStateWithLifecycle()
    val snackbarHostState = remember { SnackbarHostState() }

    val title = stringResource(R.string.hidden_settings_title)
    val startedText = stringResource(R.string.hidden_settings_started)
    val needsRootText = stringResource(R.string.hidden_settings_needs_root_outcome)
    val refusedText = stringResource(R.string.hidden_settings_refused)
    val missingText = stringResource(R.string.hidden_settings_not_found)

    LaunchedEffect(state.outcome) {
        val outcome = state.outcome ?: return@LaunchedEffect
        val message = when (outcome) {
            LaunchOutcome.STARTED -> startedText
            LaunchOutcome.NEEDS_ROOT -> needsRootText
            LaunchOutcome.REFUSED -> refusedText
            LaunchOutcome.NOT_FOUND -> missingText
        }
        snackbarHostState.showSnackbar(message)
        viewModel.consumeOutcome()
    }

    val condition = when {
        state.loading -> MaxCondition(
            kind = MaxConditionKind.Loading,
            title = title,
            detail = stringResource(R.string.hidden_settings_loading),
        )

        state.rows.isEmpty() -> MaxCondition(
            kind = MaxConditionKind.Empty,
            title = title,
            detail = stringResource(R.string.hidden_settings_empty),
        )

        else -> null
    }

    MaxListScreen(
        title = title,
        onBack = { navController.popBackStack() },
        subtitle = stringResource(R.string.hidden_settings_subtitle),
        accentIcon = Icons.Rounded.VisibilityOff,
        condition = condition,
        snackbarHostState = snackbarHostState,
        actions = {
            IconButton(onClick = viewModel::load) {
                Icon(
                    imageVector = Icons.Rounded.Refresh,
                    contentDescription = stringResource(R.string.hidden_settings_refresh),
                )
            }
        },
    ) {
        item(key = "hidden_settings_warning") {
            MaxGroup {
                MaxRow(
                    title = stringResource(R.string.hidden_settings_warning_title),
                    subtitle = stringResource(R.string.hidden_settings_warning_detail),
                    icon = Icons.Rounded.WarningAmber,
                    iconTone = MaxTone.Caution,
                )
            }
        }

        item(key = "hidden_settings_rows") {
            MaxGroup {
                state.rows.forEachIndexed { index, row ->
                    HiddenSettingRowItem(row = row, onClick = { viewModel.launch(row) })
                    if (index != state.rows.lastIndex) MaxGroupDivider()
                }
            }
        }
    }
}

@Composable
private fun HiddenSettingRowItem(
    row: HiddenSettingRow,
    onClick: () -> Unit,
) {
    val detail = stringResource(row.match.spec.key.detailRes())
    val advanced = stringResource(R.string.hidden_settings_advanced)
    val needsRoot = stringResource(R.string.hidden_settings_needs_root)
    val subtitle = buildList {
        add(detail)
        if (row.match.spec.risk == HiddenSettingRisk.Advanced) add(advanced)
        if (!row.exported) add(needsRoot)
    }.joinToString(" · ")

    MaxRow(
        title = stringResource(row.match.spec.key.titleRes()),
        subtitle = subtitle,
        icon = Icons.Rounded.Settings,
        iconTone = if (row.match.spec.risk == HiddenSettingRisk.Advanced) {
            MaxTone.Caution
        } else {
            MaxTone.Neutral
        },
        onClick = onClick,
    )
}
