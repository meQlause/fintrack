package com.meqlause.fintrack.feature.credit.instalment

import java.time.LocalDate

internal data class StatementCutOff(
    val statementDay: Int,
    val today: LocalDate,
)
