package org.nowni.intercom_alpha

internal actual external fun basecampSupported(): Boolean
internal actual external fun basecampConnect(event: (String, String) -> Unit)
internal actual external fun basecampDisconnect()
internal actual external fun basecampWrite(ping: String, failed: (String) -> Unit)
