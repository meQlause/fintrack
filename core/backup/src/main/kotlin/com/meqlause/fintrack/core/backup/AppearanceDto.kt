package com.meqlause.fintrack.core.backup

import com.meqlause.fintrack.core.model.Appearance
import kotlinx.serialization.Serializable

@Serializable
internal data class AppearanceDto(
    val iconKey: String,
    val colorKey: String,
) {
    fun toModel(): Appearance = Appearance(iconKey = iconKey, colorKey = colorKey)

    companion object {
        fun from(appearance: Appearance): AppearanceDto = AppearanceDto(appearance.iconKey, appearance.colorKey)
    }
}
