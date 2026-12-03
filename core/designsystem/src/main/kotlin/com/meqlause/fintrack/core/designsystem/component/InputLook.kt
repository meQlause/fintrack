package com.meqlause.fintrack.core.designsystem.component

import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.ui.text.TextStyle

data class InputLook(
    val placeholder: String,
    val style: TextStyle,
    val keyboardOptions: KeyboardOptions = KeyboardOptions.Default,
)
