package com.meqlause.fintrack.core.designsystem.component

import androidx.compose.foundation.layout.PaddingValues
import com.meqlause.fintrack.core.designsystem.theme.FintrackScreenSizes

data class RowStyle(
    val showDivider: Boolean = false,
    val stackAtLargeText: Boolean = false,
    val onClick: (() -> Unit)? = null,
    val onLongClick: (() -> Unit)? = null,
    val contentPadding: PaddingValues =
        PaddingValues(
            horizontal = FintrackScreenSizes.rowPaddingHorizontal,
            vertical = FintrackScreenSizes.rowPaddingVertical,
        ),
)
