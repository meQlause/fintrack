package com.meqlause.fintrack.feature.loan.detail

import com.meqlause.fintrack.core.domain.loan.LoanEntry
import java.time.LocalDate
import java.time.ZoneId

// FR-158: the due date of a loan as a calendar day, or null when it has none
internal fun LoanEntry.dueOn(): LocalDate? =
    loan.agreement.dueDate
        ?.atZone(ZoneId.systemDefault())
        ?.toLocalDate()
