/* Copyright (C) 2026 Nader Magdy. All rights reserved. */
package nd.max.core.hidden

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class HiddenSettingsCatalogTest {

    @Test
    fun catalogKeysAreUnique() {
        val keys = HiddenSettingsCatalog.specs.map { it.key }
        assertEquals(keys.size, keys.toSet().size)
    }

    @Test
    fun catalogEntriesAreWellFormed() {
        HiddenSettingsCatalog.specs.forEach { spec ->
            assertTrue("$spec has no packages", spec.packages.isNotEmpty())
            assertTrue("$spec has no patterns", spec.patterns.isNotEmpty())
            assertTrue("$spec has a blank package", spec.packages.none { it.isBlank() })
            assertTrue("$spec has a blank pattern", spec.patterns.none { it.isBlank() })
            assertEquals(
                "$spec has duplicate packages",
                spec.packages.size,
                spec.packages.toSet().size,
            )
            assertEquals(
                "$spec has duplicate patterns",
                spec.patterns.size,
                spec.patterns.toSet().size,
            )
        }
    }

    @Test
    fun discoveryMatchesKnownAospRadioInfo() {
        val matches = HiddenSettingsDiscovery.discover(
            installed = listOf(
                InstalledActivity(
                    packageName = "com.android.settings",
                    activityName = "com.android.settings.RadioInfo",
                )
            )
        )
        assertEquals(1, matches.size)
        assertEquals(HiddenSettingsKey.RadioInfo, matches.single().spec.key)
        assertEquals("com.android.settings", matches.single().packageName)
        assertEquals("com.android.settings.RadioInfo", matches.single().activityName)
    }

    @Test
    fun discoveryIgnoresUnrelatedActivity() {
        val matches = HiddenSettingsDiscovery.discover(
            installed = listOf(
                InstalledActivity("com.example.app", "com.example.app.MainActivity")
            )
        )
        assertTrue(matches.isEmpty())
    }

    @Test
    fun discoveryIgnoresKnownPatternInWrongPackage() {
        val matches = HiddenSettingsDiscovery.discover(
            installed = listOf(
                InstalledActivity("com.example.app", "com.example.app.RadioInfo")
            )
        )
        assertTrue(matches.isEmpty())
    }

    @Test
    fun discoveryIsCaseInsensitive() {
        val matches = HiddenSettingsDiscovery.discover(
            installed = listOf(
                InstalledActivity(
                    packageName = "com.android.settings",
                    activityName = "com.android.settings.radioinfo",
                )
            )
        )
        assertEquals(HiddenSettingsKey.RadioInfo, matches.single().spec.key)
    }

    @Test
    fun discoveryPrefersCatalogPackageOrder() {
        val matches = HiddenSettingsDiscovery.discover(
            installed = listOf(
                InstalledActivity("com.miui.securitycenter", "com.miui.securitycenter.RadioInfo"),
                InstalledActivity("com.android.settings", "com.android.settings.RadioInfo"),
            )
        )
        assertEquals(1, matches.size)
        assertEquals("com.android.settings", matches.single().packageName)
    }

    @Test
    fun discoveryPreservesCatalogOrder() {
        val matches = HiddenSettingsDiscovery.discover(
            installed = listOf(
                InstalledActivity("com.android.settings", "com.android.settings.RunningServices"),
                InstalledActivity("com.android.settings", "com.android.settings.RadioInfo"),
            )
        )
        assertEquals(
            listOf(HiddenSettingsKey.RadioInfo, HiddenSettingsKey.RunningServices),
            matches.map { it.spec.key },
        )
    }

    @Test
    fun discoveryDropsDuplicateComponentAcrossSpecs() {
        val first = HiddenSettingSpec(
            key = HiddenSettingsKey.RadioInfo,
            packages = listOf("com.android.settings"),
            patterns = listOf("RadioInfo"),
        )
        val second = HiddenSettingSpec(
            key = HiddenSettingsKey.NotificationHistory,
            packages = listOf("com.android.settings"),
            patterns = listOf("Radio"),
        )
        val matches = HiddenSettingsDiscovery.discover(
            specs = listOf(first, second),
            installed = listOf(
                InstalledActivity("com.android.settings", "com.android.settings.RadioInfo")
            ),
        )
        assertEquals(1, matches.size)
        assertEquals(HiddenSettingsKey.RadioInfo, matches.single().spec.key)
    }

    @Test
    fun emptyInstalledListYieldsNothing() {
        assertTrue(HiddenSettingsDiscovery.discover(installed = emptyList()).isEmpty())
    }

    @Test
    fun engineerModeMatchesOemPackage() {
        val matches = HiddenSettingsDiscovery.discover(
            installed = listOf(
                InstalledActivity(
                    packageName = "com.oplus.engineermode",
                    activityName = "com.oplus.engineermode.EngineerModeActivity",
                )
            )
        )
        assertEquals(HiddenSettingsKey.EngineerMode, matches.single().spec.key)
        assertEquals("com.oplus.engineermode", matches.single().packageName)
    }

    @Test
    fun everyKnownKeyHasASpec() {
        val declared = HiddenSettingsCatalog.specs.map { it.key }.toSet()
        HiddenSettingsKey.entries.forEach { key ->
            assertTrue("missing spec for $key", key in declared)
        }
    }

    @Test
    fun riskIsNeverNullOrUnexpected() {
        HiddenSettingsCatalog.specs.forEach { spec ->
            assertFalse(spec.key.name.isBlank())
            assertTrue(
                "$spec risk",
                spec.risk == HiddenSettingRisk.Standard || spec.risk == HiddenSettingRisk.Advanced,
            )
        }
    }
}
