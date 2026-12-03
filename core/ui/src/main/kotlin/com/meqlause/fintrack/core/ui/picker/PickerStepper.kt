package com.meqlause.fintrack.core.ui.picker

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.Role
import com.meqlause.fintrack.core.designsystem.theme.FintrackCalendarSizes
import com.meqlause.fintrack.core.designsystem.theme.FintrackScreenText
import com.meqlause.fintrack.core.designsystem.theme.FintrackTheme
import com.meqlause.fintrack.core.designsystem.R as DesignR

private const val HALF_TURN = 180f

// DOC-08: the shown label of a [PickerStepper] and the spoken names of its two chevrons
data class StepLabels(
    val current: String,
    val previous: String,
    val next: String,
)

// DOC-08: a year or a month between two chevrons; each tap shifts by one step, forward may be disabled
@Composable
fun PickerStepper(
    labels: StepLabels,
    canAdvance: Boolean,
    onShift: (Int) -> Unit,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier.fillMaxWidth().padding(vertical = FintrackTheme.spacing.small),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween,
    ) {
        StepChevron(description = labels.previous, turn = HALF_TURN, enabled = true) { onShift(-1) }
        Text(
            text = labels.current,
            style = FintrackScreenText.style(size = 16f, weight = 700),
            color = FintrackTheme.colors.texts.onSurface,
        )
        StepChevron(description = labels.next, turn = 0f, enabled = canAdvance) { onShift(1) }
    }
}

@Composable
private fun StepChevron(
    description: String,
    turn: Float,
    enabled: Boolean,
    onClick: () -> Unit,
) {
    Box(
        modifier =
            Modifier
                .size(FintrackCalendarSizes.chevronTarget)
                .clip(FintrackTheme.shapes.full)
                .alpha(if (enabled) 1f else FintrackCalendarSizes.disabledAlpha)
                .clickable(enabled = enabled, role = Role.Button, onClick = onClick),
        contentAlignment = Alignment.Center,
    ) {
        Icon(
            painter = painterResource(DesignR.drawable.ic_chevron_right),
            contentDescription = description,
            tint = FintrackTheme.colors.texts.onSurface,
            modifier = Modifier.size(FintrackTheme.sizes.iconSmall).rotate(turn),
        )
    }
}
