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
    @Provides
    @Singleton
    fun provideAlarmRepository(
        dao: AlarmDao,
    ): AlarmRepository = AlarmRepositoryImpl(dao)

    @Provides
    @Singleton
    fun provideAlarmGetAllAlarmUseCase(
        repo: AlarmRepository
    ): GetAllAlarmsUseCase = GetAllAlarmsUseCase(repo)

    @Provides
    @Singleton
    fun provideAlarmInsertUseCase(
        repo: AlarmRepository
    ): InsertAlarmUseCase = InsertAlarmUseCase(repo)

    @Provides
    @Singleton
    fun provideAlarmUpdateUseCase(
        repo: AlarmRepository
    ): UpdateAlarmUseCase = UpdateAlarmUseCase(repo)

    @Provides
    @Singleton
    fun proivdeAlarmGetOneUseCase(
        repo: AlarmRepository
    ): GetOneAlarmUseCase = GetOneAlarmUseCase(repo)
}
