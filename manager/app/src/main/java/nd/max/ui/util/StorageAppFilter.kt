/*
 * Copyright (C) 2026 Nader Magdy. All rights reserved.
 * Proprietary and confidential — not licensed for use, copying, or distribution
 * without prior written permission from the copyright holder.
 */
/*
 * ترشيح وترتيب قائمة التطبيقات — **قرار خالص يُقاس على JVM**.
 *
 * شاشة العناية بالتخزين تعرض أكبر التطبيقات، لكن السؤال يختلف: «من الأكبر؟» أو «من
 * كاشه أكبر؟» أو «أين التطبيق الفلاني؟». ووضع هذا القرار في `Composable` كان سيجعله
 * غير قابل للاختبار، ويخلط البحث بالعرض. هنا دالّة واحدة تأخذ القائمة والسؤال وتُعيد
 * القائمة، ولا تعرف Compose ولا Android.
 *
 * **والترتيب ثابت عند التعادل:** الحزمة تكسر التعادل، فلا تتبدّل الصفوف بين جولتين
 * بلا تغيّر في القياس.
 */
package nd.max.ui.util

import java.util.Locale

/** كيف تُرتَّب قائمة التطبيقات. المفتاح نصّي ليُحفظ في حالة الشاشة بلا اعتماد على ترتيب enum. */
enum class StorageAppSort(val key: String) {
    Total("total"),
    Cache("cache"),
    Data("data"),
    Name("name"),
}

object StorageAppFilter {

    /**
     * يطبّق البحث والمرشّحات والترتيب على قائمة التطبيقات.
     *
     * @param query نصّ البحث؛ يقارن الاسم والحزمة بلا حساسية لحالة الأحرف.
     * @param hideSystem إخفاء تطبيقات النظام (لا تُحذف من القياس، بل من العرض).
     * @param onlyWithCache إبقاء ما له كاش مقيس موجب فقط.
     */
    fun apply(
        apps: List<AppStorageEntry>,
        query: String,
        sort: StorageAppSort,
        hideSystem: Boolean = false,
        onlyWithCache: Boolean = false,
    ): List<AppStorageEntry> {
        val needle = query.trim().lowercase(Locale.ROOT)
        val filtered = apps.asSequence()
            .filter { !hideSystem || !it.system }
            .filter { !onlyWithCache || (it.cacheBytes ?: 0L) > 0L }
            .filter { app ->
                needle.isEmpty() ||
                    app.label.lowercase(Locale.ROOT).contains(needle) ||
                    app.packageName.lowercase(Locale.ROOT).contains(needle)
            }
        return when (sort) {
            StorageAppSort.Total -> filtered.sortedWith(
                compareByDescending<AppStorageEntry> { it.bytes }.thenBy { it.packageName },
            )

            StorageAppSort.Cache -> filtered.sortedWith(
                compareByDescending<AppStorageEntry> { it.cacheBytes ?: Long.MIN_VALUE }
                    .thenByDescending { it.bytes }
                    .thenBy { it.packageName },
            )

            StorageAppSort.Data -> filtered.sortedWith(
                compareByDescending<AppStorageEntry> { it.dataBytes ?: Long.MIN_VALUE }
                    .thenByDescending { it.bytes }
                    .thenBy { it.packageName },
            )

            StorageAppSort.Name -> filtered.sortedWith(
                compareBy<AppStorageEntry> { it.label.lowercase(Locale.ROOT) }
                    .thenBy { it.packageName },
            )
        }.toList()
    }
}
