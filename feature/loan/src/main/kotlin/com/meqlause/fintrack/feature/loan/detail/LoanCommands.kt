package com.meqlause.fintrack.feature.loan.detail

import com.meqlause.fintrack.core.domain.usecase.ChangeLoanDueDateUseCase
import com.meqlause.fintrack.core.domain.usecase.DeleteLoanUseCase
import com.meqlause.fintrack.core.domain.usecase.RecordRepaymentUseCase
import com.meqlause.fintrack.core.domain.usecase.WriteOffLoanUseCase
import com.meqlause.fintrack.core.model.LoanId
import com.meqlause.fintrack.core.model.Money
import com.meqlause.fintrack.core.model.WalletId
import java.time.LocalDate
import javax.inject.Inject

internal class LoanCommands
    @Inject
    constructor(
        private val repaymentUseCase: RecordRepaymentUseCase,
        private val writeOffUseCase: WriteOffLoanUseCase,
        private val dueDateUseCase: ChangeLoanDueDateUseCase,
        private val deleteUseCase: DeleteLoanUseCase,
    ) {
        suspend fun recordRepayment(
            loanId: LoanId,
            amount: Money,
            walletId: WalletId?,
        ) = repaymentUseCase(loanId, amount, walletId)

        suspend fun writeOff(loanId: LoanId) = writeOffUseCase(loanId)

        suspend fun changeDueDate(
            loanId: LoanId,
            dueDate: LocalDate?,
        ) = dueDateUseCase(loanId, dueDate)

        suspend fun delete(loanId: LoanId) = deleteUseCase(loanId)
    }
