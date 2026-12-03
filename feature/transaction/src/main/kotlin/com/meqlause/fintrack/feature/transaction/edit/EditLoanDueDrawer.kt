package com.meqlause.fintrack.feature.transaction.edit

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.meqlause.fintrack.core.ui.picker.CalendarSpec
import com.meqlause.fintrack.core.ui.picker.DueDateDrawer
import com.meqlause.fintrack.core.ui.picker.PickerActions
import com.meqlause.fintrack.feature.transaction.R

// FR-158, S-04: the due-date drawer on the standard calendar; "Tidak ada" clears the date
@Composable
internal fun EditLoanDueDrawer(
    state: EditTransactionUiState,
    onEvent: (EditTransactionEvent) -> Unit,
    modifier: Modifier = Modifier,
) {
    DueDateDrawer(
        spec =
            CalendarSpec(
                title = stringResource(R.string.loan_due_drawer_title),
                today = state.record.today,
                first = state.loan?.dueDate,
            ),
        actions =
            PickerActions(
                onPick = { onEvent(EditTransactionEvent.LoanEdited(LoanChange.DuePicked(it))) },
                onClose = { onEvent(EditTransactionEvent.SheetDismissed) },
            ),
        modifier = modifier,
    )
}
