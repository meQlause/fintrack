package com.meqlause.fintrack.feature.settings

import android.content.Context
import android.os.PowerManager

internal fun isOptimisationIgnored(context: Context): Boolean {
    val power = context.getSystemService(PowerManager::class.java)
    return power.isIgnoringBatteryOptimizations(context.packageName)
}
