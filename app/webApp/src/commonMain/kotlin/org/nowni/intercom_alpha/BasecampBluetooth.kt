package org.nowni.intercom_alpha

/**
 * Basecamp Bluetooth interface for web (Web Bluetooth API).
 * Provides direct BLE connection to Android phone in repeater mode.
 */
internal expect fun basecampSupported(): Boolean
internal expect fun basecampConnect(event: (String, String) -> Unit)
internal expect fun basecampDisconnect()
internal expect fun basecampWrite(ping: String, failed: (String) -> Unit)