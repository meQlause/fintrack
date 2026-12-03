package com.meqlause.fintrack.feature.category

internal data class CategoryEditorCallbacks(
    val onNameChange: (String) -> Unit = {},
    val onIconChange: (String) -> Unit = {},
    val onColorChange: (String) -> Unit = {},
    val onSave: () -> Unit = {},
    val onDismissEditor: () -> Unit = {},
)
