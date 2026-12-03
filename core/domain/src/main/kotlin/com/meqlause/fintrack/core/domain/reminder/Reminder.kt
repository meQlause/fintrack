package com.meqlause.fintrack.core.domain.reminder

/** BR-045, BR-055: one notification the daily reminder job may post */
public sealed interface Reminder {
    public val reminderKey: String
}
