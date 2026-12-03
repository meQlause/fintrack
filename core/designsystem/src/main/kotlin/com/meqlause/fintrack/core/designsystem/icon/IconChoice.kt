package com.meqlause.fintrack.core.designsystem.icon

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.selection.selectable
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.semantics.Role
import com.meqlause.fintrack.core.designsystem.theme.FintrackTheme

@Composable
fun IconChoice(
    look: IconLook,
    selected: Boolean,
    onSelect: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val ring = FintrackTheme.colors.texts.onSurface
    Box(
        modifier =
            modifier
                .clip(FintrackTheme.shapes.categoryIcon)
                .selectable(selected = selected, role = Role.RadioButton, onClick = onSelect),
    ) {
        IconCircle(
            look = look,
            modifier =
                Modifier.border(
                    width = FintrackTheme.sizes.selectionRing,
                    color = if (selected) ring else ring.copy(alpha = 0f),
                    shape = FintrackTheme.shapes.categoryIcon,
                ),
        )
    }
}
