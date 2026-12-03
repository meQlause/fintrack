package com.meqlause.fintrack.core.designsystem.component

import androidx.compose.runtime.Composable

data class RowSlots(
    val leading: @Composable () -> Unit,
    val trailing: @Composable () -> Unit = {},
)
