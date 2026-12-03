package com.meqlause.fintrack.core.designsystem.component

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.meqlause.fintrack.core.designsystem.theme.FintrackTheme
import com.meqlause.fintrack.core.designsystem.theme.toSpec

@Composable
fun UndoSlot(
    removed: Any?,
    message: String,
    onUndo: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val motion = FintrackTheme.motion
    AnimatedVisibility(
        visible = removed != null,
        modifier = modifier,
        enter = fadeIn(motion.medium.toSpec()) + expandVertically(motion.medium.toSpec()),
        exit = fadeOut(motion.medium.toSpec()) + shrinkVertically(motion.medium.toSpec()),
    ) {
        UndoSnackbar(message = message, onUndo = onUndo, restartKey = removed)
    }
}
