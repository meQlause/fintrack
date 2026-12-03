package com.meqlause.fintrack.core.ui.picker

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.height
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

// DOC-08: the one rounded day cell of every picker; [extra] draws under the number (e.g. a data dot)
@Composable
fun CalendarDayCell(
    mark: DayMark,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    extra: @Composable ColumnScope.() -> Unit = {},
) {
    val colors = FintrackTheme.colors
    val shape = FintrackTheme.shapes.medium
    val ring = Modifier.border(FintrackCalendarSizes.ringWidth, colors.brands.primary, shape)
    Column(
        modifier =
            modifier
                .height(FintrackCalendarSizes.dayCell)
                .alpha(if (mark.isDisabled) FintrackCalendarSizes.disabledAlpha else 1f)
                .clip(shape)
                .background(fillOf(mark))
                .then(if (mark.isToday) ring else Modifier)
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
            color = if (mark.isPicked) colors.surfaces.background else colors.texts.onSurface,
        )
        extra()
    }
}

@Composable
private fun fillOf(mark: DayMark): Color =
    when {
        mark.isPicked -> FintrackTheme.colors.texts.onSurface
        mark.isRanged -> FintrackTheme.colors.surfaces.surfaceVariant
        else -> FintrackTheme.colors.surfaces.background
    }
