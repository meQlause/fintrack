package com.meqlause.fintrack.core.designsystem.component

import androidx.compose.runtime.Immutable

@Immutable
data class FintrackBottomBarCallbacks(
    val onSelect: (Int) -> Unit,
    val onAddClick: () -> Unit,
)
