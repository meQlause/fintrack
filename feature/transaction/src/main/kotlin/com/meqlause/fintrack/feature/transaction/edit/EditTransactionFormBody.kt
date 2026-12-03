package com.meqlause.fintrack.feature.transaction.edit

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.meqlause.fintrack.core.designsystem.component.FintrackButton
import com.meqlause.fintrack.core.designsystem.component.NumericKeypad
import com.meqlause.fintrack.core.designsystem.component.SheetHeader
import com.meqlause.fintrack.core.designsystem.component.SheetTextField
import com.meqlause.fintrack.core.designsystem.theme.FintrackScreenSizes
import com.meqlause.fintrack.core.designsystem.theme.FintrackTheme
import com.meqlause.fintrack.core.model.TransactionType
import com.meqlause.fintrack.feature.transaction.R
import com.meqlause.fintrack.feature.transaction.history.HistorySegmentOption
import com.meqlause.fintrack.feature.transaction.history.HistorySegmented
import com.meqlause.fintrack.feature.transaction.history.SegmentChoice

private val TYPE_ORDER = listOf(TransactionType.EXPENSE, TransactionType.INCOME, TransactionType.TRANSFER)

@Composable
internal fun EditTransactionFormBody(
    state: EditTransactionUiState,
    onEvent: (EditTransactionEvent) -> Unit,
    onClose: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val spacing = FintrackTheme.spacing
    Column(modifier = modifier.fillMaxWidth().verticalScroll(rememberScrollState())) {
        EditTransactionHeader(state = state, onEvent = onEvent, onClose = onClose)
        TypeSwitch(state = state, onEvent = onEvent, modifier = Modifier.padding(top = spacing.small))
        EditTransactionAmountBlock(state = state, onEvent = onEvent)
        if (state.loan != null) {
            EditLoanRows(state = state, onEvent = onEvent)
        } else {
            EditTransactionRoutingRows(state = state, onEvent = onEvent)
        }
        SheetTextField(
            value = state.form.note,
            onValueChange = { note -> onEvent(EditTransactionEvent.NoteChanged(note)) },
            placeholder = stringResource(R.string.transaction_note_hint),
            modifier = Modifier.padding(top = spacing.medium),
        )
        NumericKeypad(
            onDigit = { digit -> onEvent(EditTransactionEvent.DigitTyped(digit)) },
            onBackspace = { onEvent(EditTransactionEvent.BackspacePressed) },
            modifier = Modifier.padding(top = spacing.medium),
        )
        FormFooter(state = state, onEvent = onEvent)
    }
}

@Composable
private fun EditTransactionHeader(
    state: EditTransactionUiState,
    onEvent: (EditTransactionEvent) -> Unit,
    onClose: () -> Unit,
) {
    val titleRes =
        when {
            state.isEditing -> R.string.transaction_title_edit
            state.loan != null -> R.string.transaction_title_loan
            else -> R.string.transaction_title_add
        }
    SheetHeader(title = stringResource(titleRes), onClose = onClose) {
        if (state.offersShortcutChip) {
            ShortcutChip(
                onClick = { onEvent(EditTransactionEvent.SheetOpened(EditSheet.SHORTCUTS)) },
                modifier = Modifier.padding(end = FintrackTheme.spacing.xxSmall),
            )
        }
    }
}

@Composable
private fun FormFooter(
    state: EditTransactionUiState,
    onEvent: (EditTransactionEvent) -> Unit,
) {
    val spacing = FintrackTheme.spacing
    if (state.canKeepShortcut) {
        EditShortcutKeepRow(state = state, onEvent = onEvent, modifier = Modifier.padding(top = spacing.medium))
    }
    FintrackButton(
        text = stringResource(R.string.transaction_save),
        onClick = { onEvent(EditTransactionEvent.SaveRequested) },
        enabled = state.canSave,
        modifier = Modifier.padding(top = FintrackScreenSizes.sheetTop),
    )
}

@Composable
private fun TypeSwitch(
    state: EditTransactionUiState,
    onEvent: (EditTransactionEvent) -> Unit,
    modifier: Modifier = Modifier,
) {
    val selected = if (state.loan != null) TYPE_ORDER.size else TYPE_ORDER.indexOf(state.form.type)
    HistorySegmented(
        options = typeOptions(),
        choice = SegmentChoice(selected = selected, onPick = { index -> onEvent(typeTabEvent(index)) }),
        modifier = modifier,
        trackHeight = FintrackScreenSizes.segmentTall,
    )
}

@Composable
private fun typeOptions(): List<HistorySegmentOption<Int>> {
    val colors = FintrackTheme.colors
    return listOf(
        HistorySegmentOption(0, stringResource(R.string.history_type_expense), activeColor = colors.semantics.expense),
        HistorySegmentOption(1, stringResource(R.string.history_type_income), activeColor = colors.semantics.income),
        HistorySegmentOption(
            2,
            stringResource(R.string.transaction_type_transfer),
            activeColor = colors.semantics.transfer,
        ),
        HistorySegmentOption(
            LOAN_TAB,
            stringResource(R.string.transaction_type_loan),
            activeColor = colors.brands.primary,
        ),
    )
}

private fun typeTabEvent(index: Int): EditTransactionEvent =
    if (index == TYPE_ORDER.size) {
        EditTransactionEvent.LoanEdited(LoanChange.TabSelected)
    } else {
        EditTransactionEvent.TypeSelected(TYPE_ORDER[index])
    }

private const val LOAN_TAB = 3
