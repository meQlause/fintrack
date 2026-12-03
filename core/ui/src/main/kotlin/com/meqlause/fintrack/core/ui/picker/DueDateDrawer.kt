package com.meqlause.fintrack.core.ui.picker

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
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
    var picked by remember { mutableStateOf(spec.first) }
    val none = stringResource(R.string.picker_no_date_summary)
    DateCalendarDrawer(
        spec = spec.copy(first = picked, last = picked, summary = if (picked == null) none else null),
        actions =
            CalendarActions(
                onTap = { picked = it },
                onSave = { actions.onPick(picked) },
                onClose = actions.onClose,
            ),
        modifier = modifier,
        footer = {
            FormRow(label = stringResource(R.string.picker_no_date), value = "", onClick = { picked = null })
        },
    )
}
