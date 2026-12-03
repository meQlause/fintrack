package com.meqlause.fintrack.feature.transaction.edit

internal sealed interface CategoryChange {
    data object AddStarted : CategoryChange

    data class NameChanged(
        val name: String,
    ) : CategoryChange

    data class IconChanged(
        val iconKey: String,
    ) : CategoryChange

    data class ColorChanged(
        val colorKey: String,
    ) : CategoryChange

    data object SaveRequested : CategoryChange
}
