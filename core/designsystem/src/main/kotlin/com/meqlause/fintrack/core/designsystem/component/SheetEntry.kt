package com.meqlause.fintrack.core.designsystem.component

import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier

class SheetEntry(
    initialModifier: Modifier,
    initialDismiss: () -> Unit,
    initialContent: @Composable ColumnScope.() -> Unit,
) {
    var modifier: Modifier by mutableStateOf(initialModifier)

    var dismiss: () -> Unit by mutableStateOf(initialDismiss)

    var content: @Composable ColumnScope.() -> Unit by mutableStateOf(initialContent)
}
