package com.meqlause.fintrack.feature.lock

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle

@Composable
internal fun PinSetupRoute(
    onDone: () -> Unit,
    onCancel: () -> Unit,
) {
    val viewModel: PinSetupViewModel = hiltViewModel()
    val state by viewModel.state.collectAsStateWithLifecycle()
    LaunchedEffect(state.done) {
        if (state.done) onDone()
    }
    PinSetupScreen(
        state = state,
        keypad = PinKeypadCallbacks(onDigit = viewModel::onDigit, onBackspace = viewModel::onBackspace),
        onCancel = onCancel,
    )
}
