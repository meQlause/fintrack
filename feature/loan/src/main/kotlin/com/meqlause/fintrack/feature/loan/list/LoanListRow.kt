package com.meqlause.fintrack.feature.loan.list

import com.meqlause.fintrack.core.model.LoanStatus
import com.meqlause.fintrack.core.model.Money
import java.time.LocalDate

internal data class LoanListRow(
    val loanId: Long,
    val personName: String,
    val outstanding: Money,
    val progress: Float,
    val dueInfo: LoanDue,
    val status: LoanStatus,
)

internal data class LoanDue(
    val date: LocalDate?,
    val overdue: Boolean,
)
