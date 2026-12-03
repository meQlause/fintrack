package com.meqlause.fintrack.feature.lock

import com.meqlause.fintrack.feature.lock.navigation.PinSetupMode

internal data class PinSetupPrompt(
    val mode: PinSetupMode = PinSetupMode.SET,
    val step: PinStep = PinStep.NEW,
)
