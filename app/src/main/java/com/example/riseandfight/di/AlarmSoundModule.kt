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

@Module
@InstallIn(SingletonComponent::class)
object AlarmSoundModule {
    @Provides
    @Singleton
    fun provideAlarmPlayer(
        @ApplicationContext context: Context
    ): AlarmPlayer = AlarmPlayerImpl(context)
}