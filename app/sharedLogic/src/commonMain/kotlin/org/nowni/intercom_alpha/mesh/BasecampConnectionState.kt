package org.nowni.intercom_alpha.mesh

import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json

object BasecampDiagnosticWire {
    private val json = Json { classDiscriminator = "#type"; ignoreUnknownKeys = true }

    fun encodePing(ping: RepeaterPingPayload): String = json.encodeToString<MeshPacket>(
        MeshPacket.Control(ping.senderId, ControlType.REPEATER_PING, json.encodeToString(ping).encodeToByteArray())
    )

    fun decodePing(pingJson: String): RepeaterPingPayload? =
        runCatching { 
            val packet = json.decodeFromString<MeshPacket>(pingJson)
            if (packet is MeshPacket.Control && packet.type == ControlType.REPEATER_PING) {
                json.decodeFromString<RepeaterPingPayload>(json.encodeToString(packet.payload))
            } else null
        }.getOrNull()

    fun beacon(payload: String): RepeaterBeaconPayload? =
        runCatching { json.decodeFromString<RepeaterBeaconPayload>(payload) }.getOrNull()

    fun pong(payload: String): RepeaterPongPayload? =
        runCatching { json.decodeFromString<RepeaterPongPayload>(payload) }.getOrNull()
}

enum class BasecampConnection { DISCONNECTED, CONNECTING, CONNECTED, UNSUPPORTED, PERMISSION_DENIED }

enum class BasecampLinkCheck { IDLE, PENDING, PASSED, TIMED_OUT }

data class BasecampConnectionState(
    val connection: BasecampConnection = BasecampConnection.DISCONNECTED,
    val beacon: RepeaterBeaconPayload? = null,
    val stale: Boolean = false,
    val linkCheck: BasecampLinkCheck = BasecampLinkCheck.IDLE,
    private val pendingPing: RepeaterPingPayload? = null
) {
    fun withConnection(next: BasecampConnection): BasecampConnectionState =
        if (next == connection) this else copy(
            connection = next,
            stale = beacon != null,
            linkCheck = BasecampLinkCheck.IDLE,
            pendingPing = null
        )

    fun withBeacon(next: RepeaterBeaconPayload): BasecampConnectionState =
        if (connection == BasecampConnection.CONNECTED) copy(beacon = next, stale = false) else this

    fun withPing(ping: RepeaterPingPayload): BasecampConnectionState =
        if (connection == BasecampConnection.CONNECTED && pendingPing == null) {
            copy(linkCheck = BasecampLinkCheck.PENDING, pendingPing = ping)
        } else this

    fun withPong(pong: RepeaterPongPayload): BasecampConnectionState {
        val ping = pendingPing ?: return this
        if (pong.pingSenderId != ping.senderId || pong.pingTimestampMs != ping.timestampMs) return this
        return copy(linkCheck = BasecampLinkCheck.PASSED, pendingPing = null)
    }

    fun withTimeout(ping: RepeaterPingPayload): BasecampConnectionState =
        if (pendingPing == ping) copy(linkCheck = BasecampLinkCheck.TIMED_OUT, pendingPing = null) else this
}
