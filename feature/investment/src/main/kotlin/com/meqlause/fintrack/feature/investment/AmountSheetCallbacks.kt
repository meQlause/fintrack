package com.meqlause.fintrack.feature.investment

internal data class AmountSheetCallbacks(
    val onDigit: (String) -> Unit,
    val onBackspace: () -> Unit,
    val onSave: () -> Unit,
    val onDismiss: () -> Unit,
)
