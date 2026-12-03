package com.meqlause.fintrack.core.ui.picker

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.selection.selectable
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.Role
import com.meqlause.fintrack.core.designsystem.theme.FintrackCalendarSizes
import com.meqlause.fintrack.core.designsystem.theme.FintrackScreenText
import com.meqlause.fintrack.core.designsystem.theme.FintrackTheme

@Composable
fun CalendarDayCell(
    mark: DayMark,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    extra: @Composable ColumnScope.() -> Unit = {},
) {
    val shape = FintrackTheme.shapes.medium
    Column(
        modifier =
            modifier
                .aspectRatio(FintrackCalendarSizes.tileAspect)
                .padding(FintrackCalendarSizes.tileGap)
                .alpha(if (mark.isDisabled) FintrackCalendarSizes.disabledAlpha else 1f)
                .clip(shape)
                .background(fillOf(mark))
                .border(edgeOf(mark), shape)
                .selectable(
                    selected = mark.isPicked,
                    enabled = !mark.isDisabled,
                    role = Role.Button,
                    onClick = onClick,
                ),
        verticalArrangement = Arrangement.spacedBy(FintrackCalendarSizes.dotGap, Alignment.CenterVertically),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Text(
            text = mark.label,
            style = FintrackScreenText.number(size = 14f, weight = 500),
            color = numberColorOf(mark),
        )
        extra()
    }
}

@Composable
private fun numberColorOf(mark: DayMark): Color {
    val colors = FintrackTheme.colors
    return when {
        mark.isPicked -> colors.surfaces.background
        mark.isSunday -> colors.semantics.expense
        else -> colors.texts.onSurface
    }
}

@Composable
private fun edgeOf(mark: DayMark): BorderStroke {
    val colors = FintrackTheme.colors
    return when {
        mark.isToday -> BorderStroke(FintrackCalendarSizes.ringWidth, colors.brands.primary)
        mark.isPicked -> BorderStroke(FintrackTheme.sizes.hairline, colors.texts.onSurface)
        else -> BorderStroke(FintrackTheme.sizes.hairline, colors.surfaces.outline)
    }
}

@Composable
private fun fillOf(mark: DayMark): Color =
    when {
        mark.isPicked -> FintrackTheme.colors.texts.onSurface
        mark.isRanged -> FintrackTheme.colors.surfaces.surfaceVariant
        else -> FintrackTheme.colors.surfaces.surface
    }
