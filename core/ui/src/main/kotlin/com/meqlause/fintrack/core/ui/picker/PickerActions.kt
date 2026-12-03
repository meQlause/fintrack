package com.meqlause.fintrack.core.ui.picker

data class PickerActions<T>(
    val onPick: (T) -> Unit,
    val onClose: () -> Unit,
)
