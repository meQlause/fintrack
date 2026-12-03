package com.meqlause.fintrack.di

import com.meqlause.fintrack.core.domain.detection.NotificationAccess
import com.meqlause.fintrack.core.domain.port.BudgetAlertNotifier
import com.meqlause.fintrack.core.notification.BudgetNotifier
import com.meqlause.fintrack.core.notification.NotificationAccessChecker
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
abstract class NotificationModule {
    @Binds
    abstract fun bindNotificationAccess(checker: NotificationAccessChecker): NotificationAccess

    @Binds
    abstract fun bindBudgetAlertNotifier(notifier: BudgetNotifier): BudgetAlertNotifier
}
