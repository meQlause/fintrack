package com.meqlause.fintrack.core.designsystem.theme

import androidx.compose.runtime.Immutable
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.TextUnitType

private const val TABULAR_NUMBERS = "tnum"

@Immutable
class FintrackTypography {
    val numberHero: TextStyle = typeStyle(size = 40f, lineHeight = 48f, weight = 800, tabular = true)

    val numberDisplay: TextStyle = typeStyle(size = 44f, lineHeight = 46f, weight = 700, tabular = true)
    val prefixDisplay: TextStyle = typeStyle(size = 20f, lineHeight = 24f, weight = 600)

    val caption: TextStyle = typeStyle(size = 12f, lineHeight = 16f, weight = 600)
    val captionWide: TextStyle = typeStyle(size = 12.5f, lineHeight = 16f, weight = 600)
    val numberCompact: TextStyle = typeStyle(size = 13.5f, lineHeight = 18f, weight = 700, tabular = true)
    val badge: TextStyle = typeStyle(size = 10.5f, lineHeight = 14f, weight = 700)
    val tabLabel: TextStyle = typeStyle(size = 13f, lineHeight = 18f, weight = 600)
    val tabWide: TextStyle = typeStyle(size = 13.5f, lineHeight = 18f, weight = 600)
    val micro: TextStyle = typeStyle(size = 11f, lineHeight = 14f, weight = 600, tabular = true)
    val numberLarge: TextStyle = typeStyle(size = 28f, lineHeight = 36f, weight = 700, tabular = true)
    val numberTotal: TextStyle = typeStyle(size = 20f, lineHeight = 26f, weight = 700, tabular = true)
    val numberDetail: TextStyle = typeStyle(size = 30f, lineHeight = 38f, weight = 700, tabular = true)
    val numberMedium: TextStyle = typeStyle(size = 18f, lineHeight = 24f, weight = 700, tabular = true)

    val numberSmall: TextStyle = typeStyle(size = 15f, lineHeight = 20f, weight = 700, tabular = true)

    val numberRow: TextStyle = typeStyle(size = 14f, lineHeight = 20f, weight = 600, tabular = true)
    val headlineSmall: TextStyle = typeStyle(size = 24f, lineHeight = 32f, weight = 700)

    val tabTitle: TextStyle = typeStyle(size = 20f, lineHeight = 28f, weight = 700)
    val titleMedium: TextStyle = typeStyle(size = 16f, lineHeight = 24f, weight = 600)
    val bodyLarge: TextStyle = typeStyle(size = 16f, lineHeight = 24f, weight = 400)
    val bodyMedium: TextStyle = typeStyle(size = 14f, lineHeight = 20f, weight = 400)
    val labelLarge: TextStyle = typeStyle(size = 14f, lineHeight = 20f, weight = 600)
    val labelMedium: TextStyle = typeStyle(size = 12f, lineHeight = 16f, weight = 500)

    private fun typeStyle(
        size: Float,
        lineHeight: Float,
        weight: Int,
        tabular: Boolean = false,
    ): TextStyle =
        TextStyle(
            fontFamily = FintrackFont.family,
            fontWeight = FontWeight(weight = weight),
            fontSize = TextUnit(value = size, type = TextUnitType.Sp),
            lineHeight = TextUnit(value = lineHeight, type = TextUnitType.Sp),
            fontFeatureSettings = if (tabular) TABULAR_NUMBERS else null,
        )
}
