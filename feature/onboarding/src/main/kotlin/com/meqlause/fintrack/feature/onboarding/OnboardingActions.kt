package com.meqlause.fintrack.feature.onboarding

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.meqlause.fintrack.core.designsystem.component.FintrackButton
import com.meqlause.fintrack.core.designsystem.theme.FintrackTheme

@Composable
internal fun OnboardingActions(
    state: OnboardingUiState,
    callbacks: OnboardingCallbacks,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(FintrackTheme.spacing.small),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        when (state) {
            OnboardingUiState.Welcome, is OnboardingUiState.FirstWallet -> {
                NextButton(onClick = { callbacks.onAction(OnboardingAction.Continue) })
            }

            is OnboardingUiState.NotificationAccess -> {
                NotificationButtons(isGranted = state.isGranted, callbacks = callbacks)
            }

            is OnboardingUiState.Security -> {
                SecurityButtons(isSaving = state.isSaving, callbacks = callbacks)
            }

            OnboardingUiState.Completed -> {
                Unit
            }
        }
    }
}

@Composable
private fun NextButton(onClick: () -> Unit) {
    FintrackButton(text = stringResource(R.string.onboarding_next), onClick = onClick)
}

@Composable
private fun NotificationButtons(
    isGranted: Boolean,
    callbacks: OnboardingCallbacks,
) {
    if (isGranted) {
        NextButton(onClick = { callbacks.onAction(OnboardingAction.Continue) })
        return
    }
    FintrackButton(
        text = stringResource(R.string.onboarding_notification_enable),
        onClick = callbacks.onEnableNotifications,
    )
    TextAction(
        label = stringResource(R.string.onboarding_later),
        onClick = { callbacks.onAction(OnboardingAction.Continue) },
    )
}

@Composable
private fun SecurityButtons(
    isSaving: Boolean,
    callbacks: OnboardingCallbacks,
) {
    FintrackButton(
        text = stringResource(R.string.onboarding_start),
        onClick = { callbacks.onAction(OnboardingAction.Finish) },
        enabled = !isSaving,
    )
    TextAction(label = stringResource(R.string.onboarding_pin_setup), onClick = callbacks.onSetupPin)
}
