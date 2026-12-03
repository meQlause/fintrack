package com.meqlause.fintrack.feature.lock

internal data class PinSetupUiState(
    val prompt: PinSetupPrompt = PinSetupPrompt(),
    val digits: String = "",
    val notice: PinNotice = PinNotice.NONE,
    val remainingSeconds: Long = 0L,
    val shakeCount: Int = 0,
    val done: Boolean = false,
)
