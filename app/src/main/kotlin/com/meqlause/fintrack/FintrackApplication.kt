package com.meqlause.fintrack

import android.app.Application
import androidx.hilt.work.HiltWorkerFactory
import androidx.lifecycle.ProcessLifecycleOwner
import androidx.work.Configuration
import com.meqlause.fintrack.budget.BudgetAlertWatcher
import com.meqlause.fintrack.core.notification.RawTextPurgeScheduler
import com.meqlause.fintrack.core.notification.ReminderScheduler
import com.meqlause.fintrack.lock.AppLockGate
import dagger.hilt.android.HiltAndroidApp
import javax.inject.Inject

@HiltAndroidApp
class FintrackApplication :
    Application(),
    Configuration.Provider {
    @Inject lateinit var workerFactory: HiltWorkerFactory

    @Inject lateinit var budgetAlertWatcher: BudgetAlertWatcher

    @Inject lateinit var appLockGate: AppLockGate

    override val workManagerConfiguration: Configuration
        get() = Configuration.Builder().setWorkerFactory(workerFactory).build()

    override fun onCreate() {
        super.onCreate()
        RawTextPurgeScheduler.schedule(this)
        ReminderScheduler.schedule(this)
        ReminderScheduler.scheduleBackupReminder(this)
        budgetAlertWatcher.start()
        ProcessLifecycleOwner.get().lifecycle.addObserver(appLockGate)
    }
}
