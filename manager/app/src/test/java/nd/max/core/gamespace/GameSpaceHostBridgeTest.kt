/*
 * Copyright (C) 2026 Nader Magdy. All rights reserved.
 *
 * MaxManager proprietary source. See LICENSE at the repository root: this file is
 * MaxManager-owned and carries no third-party licence obligations.
 */

package nd.max.core.gamespace

import nd.max.core.privilege.PrivilegeLevel
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * عقد فصل وربط مساحة الألعاب ([GameSpaceHostBridge] · [GameSpaceHostResolver]).
 * نقيّة على JVM — تضمن أن الوضع المستقل لا يدّعي قدرات جذر، وأن الربط بـ MaxManager
 * يُحسم بقواعد صريحة لا بتخمين.
 */
class GameSpaceHostBridgeTest {

    @After
    fun tearDown() {
        GameSpaceHost.resetToDefault()
    }

    @Test
    fun `in-process MaxManager resolves to linked in-process mode`() {
        val mode = GameSpaceHostResolver.resolve(
            inProcessMaxManager = true,
            externalMaxManagerBound = false,
            privilegeLevel = PrivilegeLevel.NONE,
        )
        assertEquals(
            GameSpaceHostMode.MaxManagerLinked(
                inProcess = true,
                protocolVersion = GameSpaceBridgeContract.PROTOCOL_VERSION,
            ),
            mode,
        )
    }

    @Test
    fun `external bound MaxManager resolves to linked out-of-process mode`() {
        val mode = GameSpaceHostResolver.resolve(
            inProcessMaxManager = false,
            externalMaxManagerBound = true,
            privilegeLevel = PrivilegeLevel.NONE,
        )
        assertEquals(
            GameSpaceHostMode.MaxManagerLinked(
                inProcess = false,
                protocolVersion = GameSpaceBridgeContract.PROTOCOL_VERSION,
            ),
            mode,
        )
    }

    @Test
    fun `standalone without MaxManager distinguishes basic and shizuku levels`() {
        assertEquals(
            GameSpaceHostMode.StandaloneBasic,
            GameSpaceHostResolver.resolve(
                inProcessMaxManager = false,
                externalMaxManagerBound = false,
                privilegeLevel = PrivilegeLevel.NONE,
            ),
        )
        assertEquals(
            GameSpaceHostMode.StandaloneShizuku,
            GameSpaceHostResolver.resolve(
                inProcessMaxManager = false,
                externalMaxManagerBound = false,
                privilegeLevel = PrivilegeLevel.SHIZUKU,
            ),
        )
    }

    @Test
    fun `standalone bridge refuses root mutations honestly and keeps local armed sync ok`() {
        GameSpaceHost.install(StandaloneGameSpaceBridge)

        val state = PanelControls.read()
        assertNull(state.profile)
        assertFalse(state.auto)
        assertEquals(BypassState.Unsupported, state.bypass)
        assertFalse(PanelControls.applyProfile("1"))
        assertFalse(PanelControls.setBypass(true))

        val outcome = SidePanelArmedStore.sync(setOf("com.example.game"))
        assertTrue(outcome.ok)
        assertFalse(outcome.wrote)
        assertEquals(1, outcome.packages)
        assertFalse(PanelToggles.touchAvailable())
        assertFalse(PanelToggles.touchOn())
        assertEquals(PanelClocks(), PanelClockReader.read())
        assertEquals(GameSpaceHostMode.StandaloneBasic, GameSpaceHost.mode(PrivilegeLevel.NONE))
    }

    @Test
    fun `protocol compatibility requires exact contract version`() {
        assertTrue(GameSpaceHostResolver.isProtocolCompatible(GameSpaceBridgeContract.PROTOCOL_VERSION))
        assertFalse(GameSpaceHostResolver.isProtocolCompatible(GameSpaceBridgeContract.PROTOCOL_VERSION + 1))
        assertFalse(GameSpaceHostResolver.isProtocolCompatible(0))
    }
}
