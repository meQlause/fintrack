package com.meqlause.fintrack.core.domain.loan

import com.meqlause.fintrack.core.domain.repository.LoanRepository
import com.meqlause.fintrack.core.model.Loan
import com.meqlause.fintrack.core.model.LoanId
import kotlinx.coroutines.flow.first

internal suspend fun LoanRepository.findLoan(loanId: LoanId): Loan? =
    observeAll().first().firstOrNull { it.loanId == loanId }
