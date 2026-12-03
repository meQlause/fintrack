package com.meqlause.fintrack.core.ui.picker

import com.meqlause.fintrack.core.designsystem.icon.IconLook

data class PickerOption(
    val optionKey: String,
    val label: String,
    val hint: String? = null,
    val look: IconLook? = null,
    val isEnabled: Boolean = true,
)
