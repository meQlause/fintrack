package com.meqlause.fintrack.feature.credit.detail

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle

@Composable
internal fun CreditDetailRoute(
    onBack: () -> Unit,
    onOpenInstalment: (Long) -> Unit,
    onOpenInstalments: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val viewModel: CreditDetailViewModel = hiltViewModel()
    val state by viewModel.state.collectAsStateWithLifecycle()
    CreditDetailScreen(
        state = state,
        callbacks =
            creditCallbacks(
                viewModel,
                onBack,
                CreditDetailCallbacks.Plans(onOpenInstalment, onOpenInstalments),
            ),
        modifier = modifier,
    )
}

private fun creditCallbacks(
    viewModel: CreditDetailViewModel,
    onBack: () -> Unit,
    plans: CreditDetailCallbacks.Plans,
): CreditDetailCallbacks =
    CreditDetailCallbacks(
        onBack = onBack,
        bill =
            CreditDetailCallbacks.Bill(
                onOpenPay = viewModel::openPay,
                onDismissPay = viewModel::dismissPay,
                onPay = viewModel::payBill,
            ),
        entry =
            CreditDetailCallbacks.Entry(
                onAmountChange = viewModel::setPayAmount,
                onPickSource = viewModel::pickSource,
                onFillRemaining = viewModel::fillRemaining,
                onClearEntry = viewModel::clearAmount,
            ),
        days =
            CreditDetailCallbacks.Days(
                onOpenPicker = viewModel::openPicker,
                onDismissPicker = viewModel::dismissPicker,
                onPickDay = viewModel::pickDay,
            ),
        plans = plans,
    )
