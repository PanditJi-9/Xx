/*
 * Copyright (C) 2026 Nader Magdy. All rights reserved.
 * Proprietary and confidential — not licensed for use, copying, or distribution
 * without prior written permission from the copyright holder.
 */

package nd.max.core.locale

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * عقد `cmd locale` — يُقاس بلا جهاز: نصّ الأمر، وحارس الحقن، وتفسير المخرج.
 *
 * وما لا يُثبته هذا الاختبار: هل يقبل النظام الأمر على جهاز حقيقي، وهل يعيد التطبيق الهدف
 * إنشاء واجهته. هذا يحتاج جهازًا، ويُقال ذلك صراحةً في التسليم.
 */
class PerAppLocaleCommandTest {

    private val pkg = "com.example.app"

    @Test
    fun `get command is exact and read only`() {
        assertEquals(
            "cmd locale get-app-locales com.example.app --user current",
            PerAppLocaleCommand.getCommand(pkg),
        )
    }

    @Test
    fun `set command appends locales only when a tag is present`() {
        assertEquals(
            "cmd locale set-app-locales com.example.app --user current --locales ar",
            PerAppLocaleCommand.setCommand(pkg, "ar"),
        )
        assertEquals(
            "cmd locale set-app-locales com.example.app --user current --locales en-US",
            PerAppLocaleCommand.setCommand(pkg, "en-US"),
        )
    }

    @Test
    fun `omitting locales resets to the system language`() {
        val reset = "cmd locale set-app-locales com.example.app --user current"
        assertEquals(reset, PerAppLocaleCommand.setCommand(pkg, null))
        assertEquals(reset, PerAppLocaleCommand.setCommand(pkg, ""))
        assertEquals(reset, PerAppLocaleCommand.setCommand(pkg, "   "))
    }

    @Test
    fun `invalid package names never reach the shell`() {
        val invalid = listOf(
            null,
            "",
            "com..app",
            "com.example.app; rm -rf /",
            "com.example.app --user 0",
            "com.example-app",
            ".com.example.app",
        )
        invalid.forEach { candidate ->
            assertFalse("should reject $candidate", PerAppLocaleCommand.validPackage(candidate))
            assertNull(PerAppLocaleCommand.getCommand(candidate))
            assertNull(PerAppLocaleCommand.setCommand(candidate, "ar"))
        }
    }

    @Test
    fun `two segment package is valid`() {
        assertTrue(PerAppLocaleCommand.validPackage("com.example"))
    }

    @Test
    fun `invalid tags never reach the shell`() {
        val invalid = listOf(
            "en US",
            "en_US",
            "-ar",
            "ar;",
            "ar --locales de",
            "e",
            "english",
            "ar-",
        )
        invalid.forEach { candidate ->
            assertFalse("should reject $candidate", PerAppLocaleCommand.validTag(candidate))
            assertNull(PerAppLocaleCommand.setCommand(pkg, candidate))
        }
    }

    @Test
    fun `valid tags cover language script and region`() {
        listOf("ar", "en-US", "sr-Latn", "es-419", "zh-Hans-CN", "fil").forEach { tag ->
            assertTrue("should accept $tag", PerAppLocaleCommand.validTag(tag))
        }
    }

    @Test
    fun `parses the AOSP get output`() {
        assertEquals(
            listOf("en-US"),
            PerAppLocaleCommand.parseLocales("Locales for com.example.app for user 0 are [en-US]"),
        )
        assertEquals(
            listOf("ar", "en-US"),
            PerAppLocaleCommand.parseLocales("Locales for com.example.app for user 0 are [ar, en-US]"),
        )
    }

    @Test
    fun `empty and malformed output are empty not success`() {
        assertEquals(emptyList<String>(), PerAppLocaleCommand.parseLocales("Locales for com.example.app for user 0 are []"))
        assertEquals(emptyList<String>(), PerAppLocaleCommand.parseLocales(null))
        assertEquals(emptyList<String>(), PerAppLocaleCommand.parseLocales(""))
        assertEquals(emptyList<String>(), PerAppLocaleCommand.parseLocales("Error: package not found"))
        assertEquals(emptyList<String>(), PerAppLocaleCommand.parseLocales("Exception occurred while executing 'get-app-locales'"))
    }

    @Test
    fun `strict parser distinguishes empty system list from malformed output`() {
        assertEquals(emptyList<String>(), PerAppLocaleCommand.parseLocalesStrict("Locales for com.example.app for user 0 are []"))
        assertEquals(listOf("en-US"), PerAppLocaleCommand.parseLocalesStrict("Locales for com.example.app for user 0 are [en-US]"))
        assertEquals(listOf("en-US", "ar"), PerAppLocaleCommand.parseLocalesStrict("en-US, ar"))
        assertNull(PerAppLocaleCommand.parseLocalesStrict("Error: package not found"))
        assertNull(PerAppLocaleCommand.parseLocalesStrict("Exception occurred while executing 'get-app-locales'"))
        assertNull(PerAppLocaleCommand.parseLocalesStrict(null))
        assertNull(PerAppLocaleCommand.parseLocalesStrict(""))
    }

    @Test
    fun `bare tag list is accepted for defensive parsing`() {
        assertEquals(listOf("en-US", "ar"), PerAppLocaleCommand.parseLocales("en-US, ar"))
    }

    @Test
    fun `support boundary is Android 13`() {
        assertFalse(PerAppLocaleCommand.isSupported(32))
        assertTrue(PerAppLocaleCommand.isSupported(33))
        assertTrue(PerAppLocaleCommand.isSupported(36))
    }
}
