package com.meqlause.fintrack.feature.lock

internal data class PinKeypadCallbacks(
    val onDigit: (String) -> Unit = {},
    val onBackspace: () -> Unit = {},
)
