package com.example.riseandfight.di

import com.example.riseandfight.data.database.AlarmDao
import com.example.riseandfight.data.repositories.AlarmRepositoryImpl
import com.example.riseandfight.domain.repositories.AlarmRepository
import com.example.riseandfight.domain.usecases.GetAllAlarmsUseCase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
object AlarmModule {
    @Provides
    fun provideAlarmRepository(
        dao: AlarmDao,
    ): AlarmRepository = AlarmRepositoryImpl(dao)

    @Provides
    fun provideAlarmUseCase(
        repo: AlarmRepository
    ) : GetAllAlarmsUseCase = GetAllAlarmsUseCase(repo)
}
