package com.meqlause.fintrack.feature.onboarding

internal data class OnboardingCallbacks(
    val onAction: (OnboardingAction) -> Unit = {},
    val onEnableNotifications: () -> Unit = {},
    val onSetupPin: () -> Unit = {},
)
