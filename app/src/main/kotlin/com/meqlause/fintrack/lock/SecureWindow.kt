package com.meqlause.fintrack.lock

import android.view.Window
import android.view.WindowManager

internal fun Window.applyHideFromRecents(hide: Boolean) {
    if (hide) {
        addFlags(WindowManager.LayoutParams.FLAG_SECURE)
    } else {
        clearFlags(WindowManager.LayoutParams.FLAG_SECURE)
    }
}
