package com.meqlause.fintrack.di

import com.meqlause.fintrack.core.common.time.ClockProvider
import com.meqlause.fintrack.core.common.time.SystemClockProvider
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import java.time.Clock
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object ClockModule {
    @Provides
    @Singleton
    fun provideClockProvider(): ClockProvider = SystemClockProvider()

    @Provides
    fun provideClock(clockProvider: ClockProvider): Clock = clockProvider.clock()
}
