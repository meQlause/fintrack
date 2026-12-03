package com.meqlause.fintrack.feature.onboarding

import android.content.ComponentName
import android.content.Context
import android.provider.Settings

internal object NotificationAccess {
    private const val ENABLED_LISTENERS = "enabled_notification_listeners"
    private const val LISTENER_SEPARATOR = ":"

    fun isGranted(context: Context): Boolean {
        val enabled = Settings.Secure.getString(context.contentResolver, ENABLED_LISTENERS) ?: return false
        return enabled.split(LISTENER_SEPARATOR).any { entry ->
            ComponentName.unflattenFromString(entry)?.packageName == context.packageName
        }
    }
}
