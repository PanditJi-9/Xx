/*
 * Copyright (C) 2026-2027 MaxManager contributors
 *
 * Licensed under the Apache License, Version 2.0.
 */
package nd.max.ui.util

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class NetworkPolicyEngineTest {

    @Test
    fun providerHostsAreValidPrivateDnsNames() {
        assertTrue(NetworkPolicyEngine.providers.isNotEmpty())
        NetworkPolicyEngine.providers.forEach { provider ->
            assertTrue(
                "${provider.label}: ${provider.host}",
                NetworkPolicyEngine.isValidPrivateDnsHost(provider.host)
            )
        }
    }

    @Test
    fun hostValidationRejectsShellSyntaxAndBadEdges() {
        listOf(
            "",
            " ",
            "dns.google;reboot",
            "dns.google && id",
            "two words",
            "-bad.example",
            "bad-.example",
        ).forEach { host ->
            assertFalse(host, NetworkPolicyEngine.isValidPrivateDnsHost(host))
        }
    }

    @Test
    fun mtuPresetsStayInsideTheAcceptedRange() {
        assertTrue(NetworkPolicyEngine.mtuPresets.isNotEmpty())
        NetworkPolicyEngine.mtuPresets.forEach { mtu ->
            assertTrue("MTU $mtu", mtu in 576..9000)
        }
    }
}
