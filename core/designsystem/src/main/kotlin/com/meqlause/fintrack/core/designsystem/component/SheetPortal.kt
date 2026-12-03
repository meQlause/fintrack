package com.meqlause.fintrack.core.designsystem.component

import androidx.compose.runtime.mutableStateListOf

class SheetPortal {
    private val shown = mutableStateListOf<SheetEntry>()

    val entries: List<SheetEntry> get() = shown

    fun open(entry: SheetEntry) {
        shown.add(entry)
    }

    fun close(entry: SheetEntry) {
        shown.remove(entry)
    }
}
