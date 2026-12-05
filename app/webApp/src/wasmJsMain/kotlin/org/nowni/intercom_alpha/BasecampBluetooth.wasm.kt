package org.nowni.intercom_alpha

@JsFun("() => globalThis.basecampSupported()")
internal actual external fun basecampSupported(): Boolean

@JsFun("(event) => { globalThis.basecampConnect(event); }")
internal actual external fun basecampConnect(event: (String, String) -> Unit)

@JsFun("() => globalThis.basecampDisconnect()")
internal actual external fun basecampDisconnect()

@JsFun("(ping, failed) => { globalThis.basecampWrite(ping, failed); }")
internal actual external fun basecampWrite(ping: String, failed: (String) -> Unit)
