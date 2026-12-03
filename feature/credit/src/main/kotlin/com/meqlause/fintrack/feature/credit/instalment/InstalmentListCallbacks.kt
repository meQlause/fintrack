package com.meqlause.fintrack.feature.credit.instalment

internal data class InstalmentListCallbacks(
    val onBack: () -> Unit,
    val onPickFilter: (InstalmentFilter) -> Unit,
    val onOpenInstalment: (Long) -> Unit,
)
