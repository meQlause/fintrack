package com.meqlause.fintrack.core.ui.picker

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.stringResource
import com.meqlause.fintrack.core.designsystem.component.FintrackButton
import com.meqlause.fintrack.core.designsystem.theme.FintrackScreenText
import com.meqlause.fintrack.core.designsystem.theme.FintrackTheme
import com.meqlause.fintrack.core.ui.R

@Composable
internal fun PickerSummary(
    text: String,
    modifier: Modifier = Modifier,
) {
    val colors = FintrackTheme.colors
    val shape = FintrackTheme.shapes.full
    Text(
        text = text,
        style = FintrackScreenText.style(size = 12.5f, weight = 600),
        color = colors.texts.onSurface,
        modifier =
            modifier
                .clip(shape)
                .background(colors.surfaces.surface)
                .border(FintrackTheme.sizes.hairline, colors.surfaces.outline, shape)
                .padding(horizontal = FintrackTheme.spacing.medium, vertical = FintrackTheme.spacing.small),
    )
}

@Composable
internal fun PickerSaveButton(
    enabled: Boolean,
    onClick: () -> Unit,
) {
    FintrackButton(
        text = stringResource(R.string.picker_save),
        onClick = onClick,
        enabled = enabled,
        modifier = Modifier.padding(top = FintrackTheme.spacing.large),
    )
}
