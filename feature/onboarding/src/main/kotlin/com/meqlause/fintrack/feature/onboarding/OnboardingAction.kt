package com.meqlause.fintrack.feature.onboarding

import com.meqlause.fintrack.core.model.WalletType

internal sealed interface OnboardingAction {
    data object SkipIntro : OnboardingAction

    data object Continue : OnboardingAction

    data object Finish : OnboardingAction

    data object BackspaceTyped : OnboardingAction

    data class NameChanged(
        val name: String,
    ) : OnboardingAction

    data class TypeSelected(
        val type: WalletType,
    ) : OnboardingAction

    data class DigitTyped(
        val digits: String,
    ) : OnboardingAction
}
