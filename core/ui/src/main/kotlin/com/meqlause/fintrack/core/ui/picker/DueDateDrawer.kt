package com.meqlause.fintrack.core.ui.picker

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.meqlause.fintrack.core.designsystem.component.FormRow
import com.meqlause.fintrack.core.ui.R
import java.time.LocalDate

@Composable
fun DueDateDrawer(
    spec: CalendarSpec,
    actions: PickerActions<LocalDate?>,
    modifier: Modifier = Modifier,
) {
    DateCalendarDrawer(
        spec = spec,
        actions = PickerActions(onPick = actions.onPick, onClose = actions.onClose),
        modifier = modifier,
        footer = {
            FormRow(label = stringResource(R.string.picker_no_date), value = "", onClick = { actions.onPick(null) })
        },
    )
}
