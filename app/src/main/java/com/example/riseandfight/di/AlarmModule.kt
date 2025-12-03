package com.example.riseandfight.di

import com.example.riseandfight.data.database.AlarmDao
import com.example.riseandfight.data.repositories.AlarmRepositoryImpl
import com.example.riseandfight.domain.repositories.AlarmRepository
import com.example.riseandfight.domain.usecases.GetOneAlarmUseCase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

/**
 * Dagger-Hilt module providing dependencies related to alarms.
 *
 * Installs in [SingletonComponent], making provided dependencies
 * available throughout the application lifecycle.
 */
@Module
@InstallIn(SingletonComponent::class)
object AlarmModule {
    /**
     * Provides a singleton implementation of [AlarmRepository].
     *
     * @param dao The [AlarmDao] used by the repository to access the database.
     * @return A [AlarmRepositoryImpl] instance implementing [AlarmRepository].
     */
    @Provides
    @Singleton
    fun provideAlarmRepository(
        dao: AlarmDao,
    ): AlarmRepository = AlarmRepositoryImpl(dao)

    @Provides
    @Singleton
    fun provideGetOneAlarmUseCase(
        repository: AlarmRepository
    ): GetOneAlarmUseCase = GetOneAlarmUseCase(repository)
}
