package com.example.riseandfight.di

import android.content.Context
import com.example.riseandfight.data.scheduler.AlarmSchedulerImpl
import com.example.riseandfight.domain.scheduler.AlarmScheduler
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Singleton

@Module
@InstallIn(Singleton::class)
object SchedulerModule {
    @Provides
    @Singleton
    fun provideAlarmScheduler(
        @ApplicationContext context: Context
    ): AlarmScheduler = AlarmSchedulerImpl(context)
}