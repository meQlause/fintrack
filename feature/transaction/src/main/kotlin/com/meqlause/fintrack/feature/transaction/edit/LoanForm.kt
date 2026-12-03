package com.meqlause.fintrack.feature.transaction.edit

import com.meqlause.fintrack.core.model.LoanDirection
import java.time.LocalDate

internal data class LoanForm(
    val direction: LoanDirection = LoanDirection.LENT,
    val personName: String = "",
    val dueDate: LocalDate? = null,
)
