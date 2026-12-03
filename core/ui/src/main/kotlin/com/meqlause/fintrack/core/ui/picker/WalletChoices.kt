package com.meqlause.fintrack.core.ui.picker

data class WalletChoices(
    val rows: List<WalletPickerRow>,
    val allowCredit: Boolean = true,
    val allowInvestment: Boolean = false,
)
