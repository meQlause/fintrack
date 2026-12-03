package com.meqlause.fintrack.di

import com.meqlause.fintrack.core.parser.NotificationParserRegistry
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object ParserModule {
    @Provides
    @Singleton
    fun provideNotificationParserRegistry(): NotificationParserRegistry = NotificationParserRegistry(emptyList())
}
