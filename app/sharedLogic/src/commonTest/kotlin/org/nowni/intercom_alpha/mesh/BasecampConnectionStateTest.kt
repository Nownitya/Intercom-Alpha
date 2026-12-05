package org.nowni.intercom_alpha.mesh

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class BasecampConnectionStateTest {
    @Test
    fun reconnectRequiresFreshTelemetryAndPing() {
        val beacon = RepeaterBeaconPayload("relay", "Basecamp", 72, 1, 3, 10)
        val ping = RepeaterPingPayload("operator", 10, 1)
        val pong = RepeaterPongPayload("relay", "operator", 10, 11, 72, 3)
        val connected = BasecampConnectionState()
            .withConnection(BasecampConnection.CONNECTING)
            .withConnection(BasecampConnection.CONNECTED)
            .withBeacon(beacon)
        val pending = connected.withPing(ping)
        assertEquals(BasecampLinkCheck.PENDING, pending.withPong(pong.copy(pingTimestampMs = 9)).linkCheck)
        assertEquals(BasecampLinkCheck.PASSED, pending.withPong(pong).linkCheck)
        val timedOut = pending.withTimeout(ping)
        assertEquals(BasecampLinkCheck.TIMED_OUT, timedOut.withPong(pong).linkCheck)
        val disconnected = pending.withConnection(BasecampConnection.DISCONNECTED)
        assertTrue(disconnected.stale)
        assertEquals(beacon, disconnected.beacon)
        val reconnected = disconnected.withConnection(BasecampConnection.CONNECTED)
        assertTrue(reconnected.stale)
        assertEquals(BasecampLinkCheck.IDLE, reconnected.withPong(pong).linkCheck)
        assertFalse(reconnected.withBeacon(beacon).stale)
    }
}
