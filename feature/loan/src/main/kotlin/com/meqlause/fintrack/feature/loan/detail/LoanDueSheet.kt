package com.meqlause.fintrack.feature.loan.detail

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.meqlause.fintrack.core.ui.picker.CalendarSpec
import com.meqlause.fintrack.core.ui.picker.DueDateDrawer
import com.meqlause.fintrack.core.ui.picker.PickerActions
import com.meqlause.fintrack.feature.loan.R

// FR-158, S-17: the due-date drawer on the standard calendar; "Tidak ada" clears the date
@Composable
internal fun LoanDueSheet(
    state: LoanDetailUiState,
    onEvent: (LoanDetailEvent) -> Unit,
    modifier: Modifier = Modifier,
) {
    DueDateDrawer(
        spec =
            CalendarSpec(
                title = stringResource(R.string.loan_due_drawer_title),
                today = state.overlay.today,
                first = state.entry?.dueOn(),
            ),
        actions =
            PickerActions(
                onPick = { onEvent(LoanDetailEvent.DuePicked(it)) },
                onClose = { onEvent(LoanDetailEvent.DismissSheet) },
            ),
        modifier = modifier,
    )
}
