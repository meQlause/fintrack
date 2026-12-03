package com.meqlause.fintrack.core.designsystem.component

data class BackAction(
    val label: String,
    val onBack: () -> Unit,
)
