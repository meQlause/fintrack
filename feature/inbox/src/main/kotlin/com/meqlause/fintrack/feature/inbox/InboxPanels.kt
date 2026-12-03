package com.meqlause.fintrack.feature.inbox

internal data class InboxPanels(
    val infoShown: Boolean,
    val resolvedOpen: Boolean,
    val onInfoDismiss: () -> Unit,
    val onToggleResolved: () -> Unit,
    val onPick: (InboxPicker) -> Unit,
)
