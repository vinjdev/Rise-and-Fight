package com.example.riseandfight.di

import android.content.Context
import com.example.riseandfight.data.scheduler.AlarmSchedulerImpl
import com.example.riseandfight.domain.scheduler.AlarmScheduler
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

/**
 * Dagger-Hilt module providing dependencies for alarm scheduling.
 *
 * Installs in [SingletonComponent], making the provided [AlarmScheduler]
 * singleton available throughout the application lifecycle.
 */
@Module
@InstallIn(SingletonComponent::class)
object SchedulerModule {
    /**
     * Provides a singleton implementation of [AlarmScheduler].
     *
     * @param context The application [Context], injected using [ApplicationContext].
     * @return An [AlarmSchedulerImpl] instance implementing [AlarmScheduler].
     */
    @Provides
    @Singleton
    fun provideAlarmScheduler(
        @ApplicationContext context: Context
    ): AlarmScheduler = AlarmSchedulerImpl(context)
}