package com.meqlause.fintrack.core.database

import android.content.Context
import androidx.room.Room
import androidx.test.core.app.ApplicationProvider

internal fun openInMemoryDatabase(): FintrackDatabase {
    val context = ApplicationProvider.getApplicationContext<Context>()
    return Room.inMemoryDatabaseBuilder(context, FintrackDatabase::class.java).build()
}
