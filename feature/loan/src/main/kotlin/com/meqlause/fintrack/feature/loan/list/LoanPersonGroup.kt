package com.meqlause.fintrack.feature.loan.list

internal data class LoanPersonGroup(
    val personName: String,
    val rows: List<LoanListRow>,
)
