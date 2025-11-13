package com.example.riseandfight.di

import com.example.riseandfight.data.database.AlarmDao
import com.example.riseandfight.data.repositories.AlarmRepositoryImpl
import com.example.riseandfight.domain.repositories.AlarmRepository
import com.example.riseandfight.domain.usecases.GetAllAlarmsUseCase
import com.example.riseandfight.domain.usecases.GetOneAlarmUseCase
import com.example.riseandfight.domain.usecases.InsertAlarmUseCase
import com.example.riseandfight.domain.usecases.UpdateAlarmUseCase
import com.example.riseandfight.domain.usecases.DeleteAlarmUseCase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AlarmModule {
    // Will be injected in the application class
    @Provides
    @Singleton
    fun provideAlarmRepository(
        dao: AlarmDao,
    ): AlarmRepository = AlarmRepositoryImpl(dao)
}
