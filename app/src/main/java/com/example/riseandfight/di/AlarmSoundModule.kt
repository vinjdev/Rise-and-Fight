package com.example.riseandfight.di

import android.content.Context
import com.example.riseandfight.domain.scheduler.AlarmPlayer
import com.example.riseandfight.data.scheduler.AlarmPlayerImpl
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

/**
 * Dagger-Hilt module providing dependencies for alarm sounds.
 *
 * Installs in [SingletonComponent], making the provided [AlarmPlayer]
 * singleton available throughout the application lifecycle.
 */
@Module
@InstallIn(SingletonComponent::class)
object AlarmSoundModule {
    /**
     * Provides a singleton implementation of [AlarmPlayer].
     *
     * @param context The application [Context], injected using [ApplicationContext].
     * @return An [AlarmPlayerImpl] instance implementing [AlarmPlayer].
     */
    @Provides
    @Singleton
    fun provideAlarmPlayer(
        @ApplicationContext context: Context
    ): AlarmPlayer = AlarmPlayerImpl(context)
}