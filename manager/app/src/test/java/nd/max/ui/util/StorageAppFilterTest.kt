/*
 * Copyright (C) 2026 Nader Magdy. All rights reserved.
 * Proprietary and confidential — not licensed for use, copying, or distribution
 * without prior written permission from the copyright holder.
 */
package nd.max.ui.util

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

/** ترشيح التطبيقات — ترتيب ثابت، وبحث بالاسم والحزمة، ومرشّحا النظام والكاش. */
class StorageAppFilterTest {

    private fun app(
        packageName: String,
        label: String,
        bytes: Long,
        cache: Long? = null,
        data: Long? = null,
        system: Boolean = false,
    ) = AppStorageEntry(
        packageName = packageName,
        label = label,
        bytes = bytes,
        system = system,
        precise = cache != null,
        packageBytes = bytes,
        dataBytes = data,
        cacheBytes = cache,
    )

    private val apps = listOf(
        app("com.b", "Beta", 300L, cache = 20L, data = 100L),
        app("com.a", "Alpha", 500L, cache = 80L, data = 50L),
        app("com.system", "System", 900L, cache = 5L, data = 700L, system = true),
        app("com.c", "Gamma", 100L, cache = null, data = null),
    )

    @Test
    fun `total is the default and breaks ties by package`() {
        val sorted = StorageAppFilter.apply(apps, query = "", sort = StorageAppSort.Total)
        assertEquals(listOf("System", "Alpha", "Beta", "Gamma"), sorted.map { it.label })
    }

    @Test
    fun `cache sort puts the largest cache first and unknown caches last`() {
        val sorted = StorageAppFilter.apply(apps, query = "", sort = StorageAppSort.Cache)
        assertEquals(listOf("Alpha", "Beta", "System", "Gamma"), sorted.map { it.label })
    }

    @Test
    fun `search matches label or package without case sensitivity`() {
        val byName = StorageAppFilter.apply(apps, query = "alp", sort = StorageAppSort.Name)
        assertEquals(listOf("Alpha"), byName.map { it.label })
        val byPackage = StorageAppFilter.apply(apps, query = "COM.SYS", sort = StorageAppSort.Name)
        assertEquals(listOf("System"), byPackage.map { it.label })
    }

    @Test
    fun `system and cache filters are independent and additive`() {
        val withoutSystem = StorageAppFilter.apply(
            apps,
            query = "",
            sort = StorageAppSort.Name,
            hideSystem = true,
        )
        assertTrue(withoutSystem.none { it.system })

        val withCache = StorageAppFilter.apply(
            apps,
            query = "",
            sort = StorageAppSort.Name,
            onlyWithCache = true,
        )
        assertEquals(listOf("Alpha", "Beta", "System"), withCache.map { it.label })

        val both = StorageAppFilter.apply(
            apps,
            query = "",
            sort = StorageAppSort.Name,
            hideSystem = true,
            onlyWithCache = true,
        )
        assertEquals(listOf("Alpha", "Beta"), both.map { it.label })
    }

    @Test
    fun `a blank query never filters everything out`() {
        assertEquals(
            apps.size,
            StorageAppFilter.apply(apps, query = "   ", sort = StorageAppSort.Total).size,
        )
    }
}
