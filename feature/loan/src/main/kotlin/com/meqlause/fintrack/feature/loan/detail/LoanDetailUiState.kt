package com.meqlause.fintrack.feature.loan.detail

import com.meqlause.fintrack.core.domain.loan.LoanEntry
import com.meqlause.fintrack.core.model.LoanDirection
import com.meqlause.fintrack.core.model.LoanStatus
import com.meqlause.fintrack.core.model.Wallet
import java.time.LocalDate

internal data class LoanDetailUiState(
    val entry: LoanEntry? = null,
    val isLoaded: Boolean = false,
    val wallets: List<Wallet> = emptyList(),
    val overlay: LoanOverlay = LoanOverlay(),
    val repayment: RepaymentForm = RepaymentForm(),
    val finished: Boolean = false,
) {
    val canRepay: Boolean
        get() = entry?.loan?.status == LoanStatus.OPEN

    val canWriteOff: Boolean
        get() = canRepay && entry?.loan?.agreement?.direction == LoanDirection.LENT
}

internal data class LoanOverlay(
    val sheet: LoanDetailSheet? = null,
    val dialog: LoanDialog? = null,
    val today: LocalDate = LocalDate.ofEpochDay(0L),
)
