package com.meqlause.fintrack.feature.lock

internal data class LockEntry(
    val digits: String = "",
    val notice: PinNotice = PinNotice.NONE,
    val shakeCount: Int = 0,
    val unlocked: Boolean = false,
)
