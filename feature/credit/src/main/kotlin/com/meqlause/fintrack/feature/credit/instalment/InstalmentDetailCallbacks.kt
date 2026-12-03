package com.meqlause.fintrack.feature.credit.instalment

internal data class InstalmentDetailCallbacks(
    val onBack: () -> Unit = {},
    val onPayOff: () -> Unit = {},
    val onRequestDelete: () -> Unit = {},
    val onDismissDelete: () -> Unit = {},
    val onConfirmDelete: () -> Unit = {},
)
