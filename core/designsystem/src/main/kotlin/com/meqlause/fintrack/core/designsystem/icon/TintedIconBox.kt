package com.meqlause.fintrack.core.designsystem.icon

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
fun TintedIconBox(
    look: IconLook,
    tile: IconBox,
    modifier: Modifier = Modifier,
) {
    IconCircle(look = look, modifier = modifier, tile = tile)
}
