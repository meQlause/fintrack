package com.meqlause.fintrack.feature.settings

import com.meqlause.fintrack.core.ui.picker.PickerOption

internal data class MonitoredAppsCallbacks(
    val onBack: () -> Unit = {},
    val onOpenAccessSettings: () -> Unit = {},
    val onToggle: (String, Boolean) -> Unit = { _, _ -> },
    val onOpenPicker: (String) -> Unit = {},
    val onPickWallet: (PickerOption) -> Unit = {},
    val onDismissPicker: () -> Unit = {},
)
