package com.meqlause.fintrack.feature.settings

import androidx.annotation.StringRes

internal data class BatteryGuide(
    @param:StringRes val brand: Int,
    @param:StringRes val steps: List<Int>,
)
