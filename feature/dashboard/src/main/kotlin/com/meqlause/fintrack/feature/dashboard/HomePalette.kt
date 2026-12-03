package com.meqlause.fintrack.feature.dashboard

import androidx.compose.ui.graphics.Color
import com.meqlause.fintrack.core.designsystem.theme.FintrackColors

internal fun homeSegmentColor(
    colors: FintrackColors,
    index: Int,
): Color {
    val palette =
        listOf(
            colors.brands.primary,
            colors.semantics.expense,
            colors.semantics.income,
            colors.semantics.transfer,
            colors.semantics.warning,
        )
    return palette[index % palette.size]
}
