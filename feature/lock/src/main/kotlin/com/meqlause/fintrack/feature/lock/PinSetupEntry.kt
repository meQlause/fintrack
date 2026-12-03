package com.meqlause.fintrack.feature.lock

internal data class PinSetupEntry(
    val step: PinStep,
    val digits: String = "",
    val firstDigits: String = "",
    val notice: PinNotice = PinNotice.NONE,
    val shakeCount: Int = 0,
    val done: Boolean = false,
)
