package com.meqlause.fintrack.feature.loan.list

import com.meqlause.fintrack.core.model.LoanDirection

internal data class LoanListCallbacks(
    val onBack: () -> Unit,
    val onPickDirection: (LoanDirection) -> Unit,
    val onOpenLoan: (Long) -> Unit,
)
