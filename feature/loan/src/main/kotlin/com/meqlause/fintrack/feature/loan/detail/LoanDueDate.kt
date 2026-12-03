package com.meqlause.fintrack.feature.loan.detail

import com.meqlause.fintrack.core.domain.loan.LoanEntry
import java.time.LocalDate
import java.time.ZoneId

internal fun LoanEntry.dueOn(): LocalDate? =
    loan.agreement.dueDate
        ?.atZone(ZoneId.systemDefault())
        ?.toLocalDate()
