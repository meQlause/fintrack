package com.meqlause.fintrack.core.designsystem.component

import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.setValue

class SheetCover {
    private var openCount by mutableIntStateOf(0)

    val isCovered: Boolean get() = openCount > 0

    fun opened() {
        openCount += 1
    }

    fun closed() {
        openCount -= 1
    }
}

@Composable
internal fun ReportSheetOpen() {
    val cover = LocalSheetCover.current
    DisposableEffect(cover) {
        cover.opened()
        onDispose { cover.closed() }
    }
}
