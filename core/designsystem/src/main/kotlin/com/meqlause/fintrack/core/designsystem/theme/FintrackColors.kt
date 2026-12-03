package com.meqlause.fintrack.core.designsystem.theme

import androidx.compose.runtime.Immutable
import androidx.compose.ui.graphics.Color

@Immutable
data class FintrackColors(
    val surfaces: SurfaceColors,
    val texts: TextColors,
    val brands: BrandColors,
    val semantics: SemanticColors,
) {
    fun categoryColor(colorKey: String): Color = CategoryPalette.colorFor(colorKey, surfaces.background)
}
