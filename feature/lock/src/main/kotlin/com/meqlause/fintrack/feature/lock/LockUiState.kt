package com.meqlause.fintrack.feature.lock

internal data class LockUiState(
    val digits: String = "",
    val notice: PinNotice = PinNotice.NONE,
    val remainingSeconds: Long = 0L,
    val shakeCount: Int = 0,
    val unlocked: Boolean = false,
    val biometricEnabled: Boolean = false,
)
