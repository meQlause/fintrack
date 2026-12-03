package com.meqlause.fintrack.feature.onboarding

internal sealed interface OnboardingUiState {
    val page: OnboardingPage

    data object Welcome : OnboardingUiState {
        override val page: OnboardingPage = OnboardingPage.WELCOME
    }

    data class FirstWallet(
        val form: FirstWalletForm,
    ) : OnboardingUiState {
        override val page: OnboardingPage = OnboardingPage.WALLET
    }

    data class NotificationAccess(
        val isGranted: Boolean,
    ) : OnboardingUiState {
        override val page: OnboardingPage = OnboardingPage.NOTIFICATION
    }

    data class Security(
        val isSaving: Boolean,
    ) : OnboardingUiState {
        override val page: OnboardingPage = OnboardingPage.SECURITY
    }

    data object Completed : OnboardingUiState {
        override val page: OnboardingPage = OnboardingPage.SECURITY
    }
}
