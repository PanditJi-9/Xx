/*
 * Copyright (C) 2026 Nader Magdy. All rights reserved.
 * Proprietary and confidential — not licensed for use, copying, or distribution
 * without prior written permission from the copyright holder.
 */
/*
 * العناية بالتخزين — **لوحة القيادة**: السعة، والتنظيف المقيس، وشبكة الفئات،
 * وسجلّ ما جرى، وقسم التطبيقات والأدوات.
 *
 * فُصلت عن `StorageCareScreen.kt` لتبقى الشاشة هيكلًا (تبويبات، أوراق، تنقّل)،
 * ويبقى العرض هنا. والقاعدة لم تتغيّر: لا قرار تنظيف ولا مسار في ملفّ واجهة —
 * الأرقام من `StorageCareViewModel`، والقوالب من `StorageCareEngine`، والقرارات
 * من `StorageCareModel`.
 *
 * **والشكل الجديد يجيب ثلاثة أسئلة بترتيبها:** كم ممتلئ؟ ماذا أستطيع تحريره الآن؟
 * ماذا حدث آخر مرّة؟ ولذلك السعة أولًا، ثم الفئات في شبكة تُقرأ بنظرة، ثم السجلّ.
 * وكل رقم لا يُقاس يبقى «لم يُقس» ولا يصير صفرًا (ADR-07).
 */
package nd.max.ui.subscreens

import android.text.format.DateUtils
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Android
import androidx.compose.material.icons.rounded.AppSettingsAlt
import androidx.compose.material.icons.rounded.BugReport
import androidx.compose.material.icons.rounded.Cached
import androidx.compose.material.icons.rounded.ContentCopy
import androidx.compose.material.icons.rounded.DataUsage
import androidx.compose.material.icons.rounded.Delete
import androidx.compose.material.icons.rounded.DeleteSweep
import androidx.compose.material.icons.rounded.Folder
import androidx.compose.material.icons.rounded.History
import androidx.compose.material.icons.rounded.Image
import androidx.compose.material.icons.rounded.LinkOff
import androidx.compose.material.icons.rounded.Storage
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.sp
import nd.max.R
import nd.max.ui.component.ExpressiveListItem
import nd.max.ui.component.NeuralCaption
import nd.max.ui.component.NeuralPanel
import nd.max.ui.component.NeuralPill
import nd.max.ui.component.NeuralTile
import nd.max.ui.component.AppIconImage
import nd.max.ui.component.neuralPalette
import nd.max.ui.design.MaxGroup
import nd.max.ui.design.MaxGroupDivider
import nd.max.ui.design.MaxNavigationRow
import nd.max.ui.design.MaxRow
import nd.max.ui.design.MaxSearchField
import nd.max.ui.design.MaxSection
import nd.max.ui.design.MaxSegmented
import nd.max.ui.design.MaxSize
import nd.max.ui.design.MaxSpace
import nd.max.ui.design.MaxTone
import nd.max.ui.design.MaxVisualSpec
import nd.max.ui.navigation.MaxDestination
import nd.max.ui.navigation.MaxNavActions
import nd.max.ui.navigation.maxDestinationRole
import nd.max.ui.util.AppStorageEntry
import nd.max.ui.util.CleanMeasurement
import nd.max.ui.util.StorageAppSort
import nd.max.ui.util.StorageCareCategory
import nd.max.ui.util.StorageCareModel
import nd.max.ui.util.StorageCleanRun
import nd.max.ui.util.StorageScanModel
import nd.max.ui.viewmodel.StorageCareUiState
import kotlin.math.roundToInt

private const val LTR = "\u200E"

/**
 * رأس الشاشة: حلقة السعة، والحالة، والمساحة الحرة، وآخر تنظيف.
 *
 * ولا يُرسم شريط لنقطة لم تُقس: «غير متاحة» سطرٌ بلا نسبة، لأن شريطًا فارغًا يُقرأ
 * «فارغ» — وهو خبر آخر (ADR-07).
 */
@Composable
internal fun StorageHero(
    state: StorageCareUiState,
    root: Boolean,
    accent: Color,
) {
    val p = neuralPalette()
    val mount = state.mount
    val measured = mount?.isMeasured == true
    val fraction = mount?.usedFraction ?: 0f
    val tone = when {
        !measured -> p.muted
        fraction >= DANGER_FRACTION -> p.danger
        fraction >= BUSY_FRACTION -> p.warn
        else -> accent
    }
    val title = when {
        mount == null -> stringResource(R.string.detail_storage_reading_mounts)
        !measured -> stringResource(R.string.detail_storage_unavailable)
        fraction >= DANGER_FRACTION -> stringResource(R.string.detail_storage_nearly_full)
        fraction >= BUSY_FRACTION -> stringResource(R.string.detail_storage_busy)
        else -> stringResource(R.string.detail_storage_headroom)
    }
    val last = state.lastClean
    NeuralPanel(accent = tone) {
        Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
            if (measured) {
                StorageRing(fraction = fraction, tone = tone)
                Spacer(Modifier.width(MaxSpace.md))
            }
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(MaxSpace.xs),
            ) {
                Text(
                    title,
                    style = MaterialTheme.typography.titleMedium,
                    color = tone,
                    fontWeight = FontWeight.SemiBold,
                )
                if (measured && mount != null) {
                    Text(
                        stringResource(
                            R.string.storage_care_used_of,
                            "$LTR${StorageScanModel.formatBytes(mount.usedBytes ?: 0L)}$LTR",
                            "$LTR${StorageScanModel.formatBytes(mount.totalBytes ?: 0L)}$LTR",
                        ),
                        style = MaterialTheme.typography.bodySmall,
                        color = p.text,
                    )
                    Text(
                        stringResource(
                            R.string.storage_care_free,
                            "$LTR${StorageScanModel.formatBytes(mount.freeBytes ?: 0L)}$LTR",
                        ),
                        style = MaterialTheme.typography.bodySmall,
                        color = p.muted,
                    )
                } else {
                    NeuralCaption(
                        stringResource(
                            if (mount == null) {
                                R.string.detail_storage_reading_mounts
                            } else {
                                R.string.storage_care_hero_unavailable
                            },
                        ),
                        color = p.muted,
                    )
                }
                NeuralPill(
                    text = stringResource(
                        if (root) R.string.max_privilege_level_root else R.string.home_access_basic,
                    ),
                    accent = if (root) p.ok else p.muted,
                    filled = true,
                    dot = true,
                )
            }
        }
        NeuralCaption(
            text = if (last != null) {
                stringResource(R.string.storage_care_hero_last_clean, relativeTime(last.atMs))
            } else {
                stringResource(R.string.storage_care_hero_never_cleaned)
            },
            color = p.muted,
        )
    }
}

/** حلقة السعة: النسبة في المركز، والقوس يحيطها. */
@Composable
private fun StorageRing(fraction: Float, tone: Color) {
    val p = neuralPalette()
    Box(
        modifier = Modifier.size(MaxVisualSpec.hero),
        contentAlignment = Alignment.Center,
    ) {
        CircularProgressIndicator(
            progress = { fraction.coerceIn(0f, 1f) },
            modifier = Modifier.fillMaxSize(),
            color = tone,
            trackColor = p.border,
            strokeWidth = MaxSize.activeRing * 4,
            strokeCap = StrokeCap.Round,
        )
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(
                text = "$LTR${(fraction.coerceIn(0f, 1f) * 100f).roundToInt()}%$LTR",
                color = p.text,
                fontSize = 28.sp,
                lineHeight = 32.sp,
                fontWeight = FontWeight.Bold,
            )
            NeuralCaption(stringResource(R.string.storage_care_percent_used), color = p.muted)
        }
    }
}

/**
 * لوحة الفعل: الزرّ الكبير يحمل المجموع المقيس، وبجانبه الاختيار الآمن وإعادة القياس.
 *
 * **والزرّ لا يقول «نظّف» بلا رقم:** المجموع مجموع المختار المقيس، وما فشل قياسه
 * يُعلَن نقصًا لا صفرًا.
 */
@Composable
internal fun CleanCommandPanel(
    state: StorageCareUiState,
    onClean: () -> Unit,
    onSelectSafe: () -> Unit,
    onMeasureAgain: () -> Unit,
    accent: Color,
) {
    val p = neuralPalette()
    val total = state.totalBytes
    val enabled = state.canClean
    val biggest = state.measurements.rows
        .filter { it.bytes != null }
        .maxByOrNull { it.bytes ?: 0L }
    NeuralPanel(accent = if (enabled) accent else p.muted) {
        Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
            NeuralPill(
                text = if (total > 0L) {
                    stringResource(R.string.storage_care_clean_amount, StorageScanModel.formatBytes(total))
                } else {
                    stringResource(R.string.storage_care_clean_selected)
                },
                accent = if (enabled) accent else p.muted,
                filled = enabled,
                onClick = if (enabled) onClean else null,
            )
            Spacer(Modifier.width(MaxSpace.sm))
            NeuralPill(
                text = stringResource(R.string.storage_care_select_safe),
                accent = p.muted,
                compact = true,
                onClick = onSelectSafe,
            )
        }
        Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
            NeuralPill(
                text = stringResource(R.string.storage_care_measure_again),
                accent = p.muted,
                compact = true,
                onClick = if (state.canMeasureAgain) onMeasureAgain else null,
            )
            Spacer(Modifier.width(MaxSpace.sm))
            Text(
                stringResource(
                    R.string.storage_care_clean_scope,
                    state.selection.size,
                    StorageScanModel.formatBytes(total),
                ),
                style = MaterialTheme.typography.bodySmall,
                color = p.muted,
                modifier = Modifier.weight(1f),
            )
        }
        if (biggest != null) {
            NeuralCaption(
                stringResource(
                    R.string.storage_care_biggest_category,
                    stringResource(categoryTitle(biggest.category)),
                    StorageScanModel.formatBytes(biggest.bytes ?: 0L),
                ),
                color = p.muted,
            )
        }
        if (state.totalIsPartial) {
            NeuralCaption(stringResource(R.string.storage_care_partial), color = p.warn)
        }
        if (state.measuring) {
            NeuralCaption(stringResource(R.string.storage_care_measuring_background), color = p.muted)
        }
        val freed = state.freedBytes
        when {
            freed != null && freed > 0L -> NeuralCaption(
                stringResource(R.string.storage_care_freed, StorageScanModel.formatBytes(freed)),
                color = p.ok,
            )

            freed != null -> NeuralCaption(
                stringResource(R.string.storage_care_freed_none),
                color = p.muted,
            )
        }
        if (state.measurementsFromCacheAtMs != null && !state.measuring) {
            NeuralCaption(stringResource(R.string.storage_care_from_cache), color = p.muted)
        }
    }
}

/** سطر النطاق: عند أي طبقة نعمل، وما الذي يوسّع التنظيف. */
@Composable
internal fun ScopeLine(root: Boolean) {
    val p = neuralPalette()
    NeuralPanel(accent = if (root) p.ok else p.muted) {
        Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
            NeuralPill(
                text = stringResource(
                    if (root) R.string.max_privilege_level_root else R.string.home_access_basic,
                ),
                accent = if (root) p.ok else p.muted,
                filled = true,
                dot = true,
            )
            Spacer(Modifier.width(MaxSpace.sm))
            Text(
                stringResource(
                    if (root) R.string.storage_care_scope_root else R.string.storage_care_scope_limited,
                ),
                color = p.muted,
                fontSize = 11.sp,
                lineHeight = 15.sp,
                modifier = Modifier.weight(1f),
            )
        }
    }
}

/**
 * شبكة الفئات: بطاقتان في الصف، لكل فئة مقاسها وتأشيرها وبابها.
 *
 * والمجموعتان ليستا تصنيفًا جماليًّا: **المُشّر افتراضيًّا** هو ما يملكه المحرّك آمنًا
 * (كاش، بقايا، صور مصغّرة، سجلات)، و**المراجعة أولًا** ما قد يمسّ ملفًّا للمستخدم
 * (APK، مجلدات فارغة، مكرّرات، قواعد بيانات، روابط، سلة). وهذا هو العقد نفسه الذي
 * يفرضه `StorageCareModel`، معروضًا لا مخفيًّا.
 */
@Composable
internal fun CategoryGridSection(
    title: Int,
    description: Int,
    categories: List<StorageCareCategory>,
    state: StorageCareUiState,
    onToggle: (StorageCareCategory) -> Unit,
    onOpen: (StorageCareCategory) -> Unit,
    accent: Color,
) {
    if (categories.isEmpty()) return
    MaxSection(
        title = stringResource(title),
        description = stringResource(description),
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(MaxSpace.sm)) {
            categories.chunked(2).forEach { row ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(IntrinsicSize.Min),
                    horizontalArrangement = Arrangement.spacedBy(MaxSpace.sm),
                ) {
                    row.forEach { category ->
                        CategoryTile(
                            category = category,
                            measurement = state.measurements.of(category),
                            checked = category in state.selection,
                            pending = category in state.pendingCategories,
                            onToggle = { onToggle(category) },
                            onOpen = { onOpen(category) },
                            accent = accent,
                            modifier = Modifier
                                .weight(1f)
                                .fillMaxHeight(),
                        )
                    }
                    if (row.size == 1) {
                        Spacer(Modifier.weight(1f))
                    }
                }
            }
        }
    }
}

@Composable
private fun CategoryTile(
    category: StorageCareCategory,
    measurement: CleanMeasurement?,
    checked: Boolean,
    pending: Boolean,
    onToggle: () -> Unit,
    onOpen: () -> Unit,
    accent: Color,
    modifier: Modifier = Modifier,
) {
    val p = neuralPalette()
    val sizeText = when {
        pending -> stringResource(R.string.storage_care_measuring)
        measurement == null || measurement.bytes == null -> stringResource(R.string.storage_care_unmeasured)
        StorageCareModel.showsCount(category) ->
            stringResource(R.string.storage_care_count_folders, measurement.count)
        else -> StorageScanModel.formatBytes(measurement.bytes)
    }
    val measured = !pending && measurement?.bytes != null
    NeuralTile(
        modifier = modifier,
        accent = if (checked) accent else null,
        onClick = onOpen,
    ) {
        Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
            Icon(
                imageVector = categoryIcon(category),
                contentDescription = null,
                tint = if (checked) accent else p.muted,
                modifier = Modifier.size(MaxSize.iconGlyph),
            )
            Spacer(Modifier.weight(1f))
            Checkbox(checked = checked, onCheckedChange = { onToggle() })
        }
        Text(
            stringResource(categoryTitle(category)),
            style = MaterialTheme.typography.bodyMedium,
            color = p.text,
            fontWeight = FontWeight.Medium,
            maxLines = 2,
            overflow = TextOverflow.Ellipsis,
        )
        Text(
            sizeText,
            style = MaterialTheme.typography.labelLarge,
            color = if (measured) p.text else p.muted,
            fontWeight = if (measured) FontWeight.SemiBold else FontWeight.Normal,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
        )
    }
}

/**
 * سجلّ الجولات: ما حُرِّر فعلًا، ومتى، وهل تحقّق الحذف.
 *
 * **ولا «حُرِّر» بلا قياس:** الرقم يأتي من فرق قبل/بعد في المحرّك، لا من حجم ما طُلب،
 * و`verified` تقول هل قُرئت العقدة بعد الحذف. والفشل لا يُكتب نجاحًا.
 */
@Composable
internal fun CleanHistorySection(
    history: List<StorageCleanRun>,
    onClear: () -> Unit,
    accent: Color,
) {
    val p = neuralPalette()
    MaxSection(
        title = stringResource(R.string.storage_care_history_title),
        description = stringResource(R.string.storage_care_history_desc),
    ) {
        if (history.isEmpty()) {
            NeuralPanel(accent = p.muted) {
                NeuralCaption(stringResource(R.string.storage_care_history_empty), color = p.muted)
            }
        } else {
            MaxGroup {
                history.take(5).forEachIndexed { index, run ->
                    if (index > 0) MaxGroupDivider()
                    MaxRow(
                        title = if (run.freedBytes > 0L) {
                            stringResource(
                                R.string.storage_care_freed,
                                StorageScanModel.formatBytes(run.freedBytes),
                            )
                        } else {
                            stringResource(R.string.storage_care_history_nothing)
                        },
                        subtitle = historySubtitle(run),
                        icon = Icons.Rounded.History,
                        iconTone = if (run.verified) MaxTone.Positive else MaxTone.Caution,
                    )
                }
            }
            Spacer(Modifier.height(MaxSpace.sm))
            NeuralPill(
                text = stringResource(R.string.storage_care_history_clear),
                accent = accent,
                compact = true,
                onClick = onClear,
            )
        }
    }
}

@Composable
private fun historySubtitle(run: StorageCleanRun): String {
    // `map` هنا inline فتسمح بـ`stringResource`، بخلاف `joinToString` الذي يأخذ
    // تحويلًا عاديًّا — والنداء داخله لا يقع في سياق composable.
    val labels = run.categories.take(2).map { stringResource(categoryTitle(it)) }
    val names = labels.joinToString(" · ")
    val more = if (run.categories.size > 2) " +${run.categories.size - 2}" else ""
    val verdict = stringResource(
        if (run.verified) R.string.storage_care_history_verified else R.string.storage_care_history_unverified,
    )
    return "$names$more · ${relativeTime(run.atMs)} · $verdict"
}

private fun relativeTime(atMs: Long): String = DateUtils.getRelativeTimeSpanString(
    atMs,
    System.currentTimeMillis(),
    DateUtils.MINUTE_IN_MILLIS,
    DateUtils.FORMAT_ABBREV_RELATIVE,
).toString()

/**
 * قسم التطبيقات: بحث وترتيب ومرشّحان، ثم الصفوف.
 *
 * والبحث والترشيح **عرض** لا قياس: `AppStorageReader` يقرأ أعلى اثني عشر تطبيقًا،
 * والمرشّحات تعمل على تلك القائمة ولا تدّعي أنها كل تطبيقات الجهاز.
 */
@Composable
internal fun AppsSection(
    state: StorageCareUiState,
    visibleApps: List<AppStorageEntry>,
    query: String,
    onQueryChange: (String) -> Unit,
    sort: StorageAppSort,
    onSortChange: (StorageAppSort) -> Unit,
    hideSystem: Boolean,
    onToggleSystem: () -> Unit,
    onlyWithCache: Boolean,
    onToggleCache: () -> Unit,
    onGrant: () -> Unit,
    onOpenSheet: (AppStorageEntry) -> Unit,
    accent: Color,
) {
    val p = neuralPalette()
    MaxSection(
        title = stringResource(R.string.storage_care_apps_title),
        description = stringResource(
            if (state.usageAccess) {
                R.string.storage_care_apps_desc_precise
            } else {
                R.string.storage_care_apps_desc_apk
            },
        ),
    ) {
        NeuralPanel(accent = if (state.usageAccess) accent else p.warn) {
            if (!state.usageAccess) {
                NeuralPill(
                    text = stringResource(R.string.storage_care_apps_grant),
                    accent = p.warn,
                    filled = true,
                    onClick = onGrant,
                )
            }
            MaxSearchField(
                value = query,
                onValueChange = onQueryChange,
                placeholder = stringResource(R.string.storage_care_apps_search),
                clearContentDescription = stringResource(R.string.storage_care_apps_search_clear),
            )
            MaxSegmented(
                options = StorageAppSort.entries.map { stringResource(appSortLabel(it)) },
                selectedIndex = StorageAppSort.entries.indexOf(sort).coerceAtLeast(0),
                onSelect = { index -> onSortChange(StorageAppSort.entries[index]) },
            )
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(MaxSpace.sm),
            ) {
                NeuralPill(
                    text = stringResource(R.string.storage_care_apps_filter_system),
                    accent = if (hideSystem) accent else p.muted,
                    filled = hideSystem,
                    compact = true,
                    onClick = onToggleSystem,
                )
                NeuralPill(
                    text = stringResource(R.string.storage_care_apps_filter_cache),
                    accent = if (onlyWithCache) accent else p.muted,
                    filled = onlyWithCache,
                    compact = true,
                    onClick = onToggleCache,
                )
            }
            NeuralCaption(
                stringResource(R.string.storage_care_apps_count, visibleApps.size),
                color = p.muted,
            )
        }
        when {
            state.appsLoading -> NeuralPanel(accent = p.muted) {
                NeuralCaption(stringResource(R.string.storage_care_apps_loading), color = p.muted)
            }

            state.apps.isEmpty() -> NeuralPanel(accent = p.muted) {
                NeuralCaption(stringResource(R.string.storage_care_apps_empty), color = p.muted)
            }

            visibleApps.isEmpty() -> NeuralPanel(accent = p.muted) {
                NeuralCaption(stringResource(R.string.storage_care_apps_no_match), color = p.muted)
            }

            else -> MaxGroup {
                visibleApps.forEachIndexed { index, app ->
                    if (index > 0) MaxGroupDivider()
                    AppRow(app = app, onClick = { onOpenSheet(app) })
                }
            }
        }
    }
}

@Composable
private fun AppRow(app: AppStorageEntry, onClick: () -> Unit) {
    val p = neuralPalette()
    val unmeasured = stringResource(R.string.storage_care_unmeasured)
    val subtitle = run {
        val base = if (app.precise) {
            stringResource(
                R.string.storage_care_app_parts,
                app.packageBytes?.let(StorageScanModel::formatBytes) ?: unmeasured,
                app.dataBytes?.let(StorageScanModel::formatBytes) ?: unmeasured,
                app.cacheBytes?.let(StorageScanModel::formatBytes) ?: unmeasured,
            )
        } else {
            app.packageName
        }
        if (app.system) base + " · " + stringResource(R.string.storage_care_apps_system) else base
    }
    ExpressiveListItem(
        onClick = onClick,
        headlineContent = {
            Text(
                app.label,
                fontSize = 14.sp,
                lineHeight = 18.sp,
                fontWeight = FontWeight.Medium,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
        },
        supportingContent = {
            Text(
                subtitle,
                fontSize = 11.sp,
                lineHeight = 15.sp,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
        },
        leadingContent = {
            AppIconImage(
                packageName = app.packageName,
                size = MaxSize.rowIconContainer,
                contentDescription = null,
            )
        },
        trailingContent = {
            Text(
                StorageScanModel.formatBytes(app.bytes),
                color = if (app.precise) p.text else p.muted,
                fontSize = 12.sp,
                lineHeight = 16.sp,
                fontWeight = FontWeight.SemiBold,
            )
        },
    )
}

/** أدوات تتفرّق عادةً: المحلّل الكامل، ومدير الملفات، وترجمة dex، والتجميد. */
@Composable
internal fun ToolsSection(navActions: MaxNavActions) {
    MaxSection(title = stringResource(R.string.storage_care_tools_title)) {
        MaxGroup {
            MaxNavigationRow(
                title = stringResource(R.string.detail_storage),
                subtitle = stringResource(maxDestinationRole(MaxDestination.StorageDetail)),
                icon = Icons.Rounded.DataUsage,
                onClick = { navActions.navigateTo(MaxDestination.StorageDetail) },
            )
            MaxGroupDivider()
            MaxNavigationRow(
                title = stringResource(R.string.max_files_title),
                subtitle = stringResource(maxDestinationRole(MaxDestination.FileManager)),
                icon = Icons.Rounded.Folder,
                onClick = { navActions.navigateTo(MaxDestination.FileManager) },
            )
            MaxGroupDivider()
            MaxNavigationRow(
                title = stringResource(R.string.dex2oat_title),
                subtitle = stringResource(maxDestinationRole(MaxDestination.Dex2oat)),
                icon = Icons.Rounded.AppSettingsAlt,
                onClick = { navActions.navigateTo(MaxDestination.Dex2oat) },
            )
            MaxGroupDivider()
            MaxNavigationRow(
                title = stringResource(R.string.debloat_freeze_title),
                subtitle = stringResource(maxDestinationRole(MaxDestination.DebloatFreeze)),
                icon = Icons.Rounded.DeleteSweep,
                onClick = { navActions.navigateTo(MaxDestination.DebloatFreeze) },
            )
        }
    }
}

private fun appSortLabel(sort: StorageAppSort): Int = when (sort) {
    StorageAppSort.Total -> R.string.storage_care_apps_sort_total
    StorageAppSort.Cache -> R.string.storage_care_apps_sort_cache
    StorageAppSort.Data -> R.string.storage_care_apps_sort_data
    StorageAppSort.Name -> R.string.storage_care_apps_sort_name
}

/** أيقونة الفئة — من سجلّ واحد، فلا رمزان لفئة واحدة. */
internal fun categoryIcon(category: StorageCareCategory): ImageVector = when (category) {
    StorageCareCategory.AppCaches -> Icons.Rounded.Cached
    StorageCareCategory.SharedCaches -> Icons.Rounded.Folder
    StorageCareCategory.CorpseData -> Icons.Rounded.DeleteSweep
    StorageCareCategory.Thumbnails -> Icons.Rounded.Image
    StorageCareCategory.InstallerFiles -> Icons.Rounded.Android
    StorageCareCategory.EmptyFolders -> Icons.Rounded.Folder
    StorageCareCategory.SystemLogs -> Icons.Rounded.BugReport
    StorageCareCategory.Duplicates -> Icons.Rounded.ContentCopy
    StorageCareCategory.BrokenSymlinks -> Icons.Rounded.LinkOff
    StorageCareCategory.Databases -> Icons.Rounded.Storage
    StorageCareCategory.RecycleBin -> Icons.Rounded.Delete
}

/** عنوان الفئة — من سجلّ واحد، فلا نصّان لفئة واحدة. */
internal fun categoryTitle(category: StorageCareCategory): Int = when (category) {
    StorageCareCategory.AppCaches -> R.string.storage_care_cat_app_caches
    StorageCareCategory.SharedCaches -> R.string.storage_care_cat_shared
    StorageCareCategory.CorpseData -> R.string.storage_care_cat_corpse
    StorageCareCategory.Thumbnails -> R.string.storage_care_cat_thumbs
    StorageCareCategory.InstallerFiles -> R.string.storage_care_cat_apk
    StorageCareCategory.EmptyFolders -> R.string.storage_care_cat_empty
    StorageCareCategory.SystemLogs -> R.string.storage_care_cat_logs
    StorageCareCategory.Duplicates -> R.string.storage_care_cat_duplicates
    StorageCareCategory.BrokenSymlinks -> R.string.storage_care_cat_broken_symlinks
    StorageCareCategory.Databases -> R.string.storage_care_cat_databases
    StorageCareCategory.RecycleBin -> R.string.storage_care_cat_recycle_bin
}

internal fun categoryDescription(category: StorageCareCategory): Int = when (category) {
    StorageCareCategory.AppCaches -> R.string.storage_care_cat_app_caches_desc
    StorageCareCategory.SharedCaches -> R.string.storage_care_cat_shared_desc
    StorageCareCategory.CorpseData -> R.string.storage_care_cat_corpse_desc
    StorageCareCategory.Thumbnails -> R.string.storage_care_cat_thumbs_desc
    StorageCareCategory.InstallerFiles -> R.string.storage_care_cat_apk_desc
    StorageCareCategory.EmptyFolders -> R.string.storage_care_cat_empty_desc
    StorageCareCategory.SystemLogs -> R.string.storage_care_cat_logs_desc
    StorageCareCategory.Duplicates -> R.string.storage_care_cat_duplicates_desc
    StorageCareCategory.BrokenSymlinks -> R.string.storage_care_cat_broken_symlinks_desc
    StorageCareCategory.Databases -> R.string.storage_care_cat_databases_desc
    StorageCareCategory.RecycleBin -> R.string.storage_care_cat_recycle_bin_desc
}
