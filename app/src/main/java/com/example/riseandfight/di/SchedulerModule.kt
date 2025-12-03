package com.example.riseandfight.di

import android.app.AlarmManager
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
     * Provides the system [AlarmManager] service.
     *
     * The returned instance is scoped as a [Singleton] to ensure that the same
     * [AlarmManager] is used throughout the application.
     *
     * @param context The application-level [Context], injected via
     * [ApplicationContext], used to obtain the system alarm service.
     *
     * @return The system [AlarmManager] used for scheduling alarms.
     */
    @Provides
    @Singleton
    fun provideAlarmManger(
        @ApplicationContext context: Context
    ): AlarmManager {
        return context.getSystemService(AlarmManager::class.java)
    }


    /**
     * Provides a singleton implementation of [AlarmScheduler].
     *
     * @param context The application [Context], injected using [ApplicationContext].
     * @return An [AlarmSchedulerImpl] instance implementing [AlarmScheduler].
     */
    @Provides
    @Singleton
    fun provideAlarmScheduler(
        @ApplicationContext context: Context,
        alarmManager: AlarmManager
    ): AlarmScheduler = AlarmSchedulerImpl(context, alarmManager)
}