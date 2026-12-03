package com.meqlause.fintrack.feature.settings

import com.meqlause.fintrack.core.domain.detection.NotificationAccess

internal class FakeNotificationAccess(
    var granted: Boolean,
) : NotificationAccess {
    override fun isGranted(): Boolean = granted
}
