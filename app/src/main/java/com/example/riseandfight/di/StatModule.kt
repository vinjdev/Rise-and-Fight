package com.example.riseandfight.di

import com.example.riseandfight.data.database.StatDao
import com.example.riseandfight.data.repositories.StatRepositoryImpl
import com.example.riseandfight.domain.repositories.StatRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

/**
 * Dagger-Hilt module providing dependencies related to statistics.
 *
 * Installs in [SingletonComponent], making the provided [StatRepository]
 * singleton available throughout the application lifecycle.
 */
@Module
@InstallIn(SingletonComponent::class)
object StatModule {
    /**
     * Provides a singleton implementation of [StatRepository].
     *
     * @param dao The [StatDao] used by the repository to access the database.
     * @return A [StatRepositoryImpl] instance implementing [StatRepository].
     */
    @Provides
    @Singleton
    fun provideStatRepository(
        dao: StatDao,
    ): StatRepository = StatRepositoryImpl(dao)
}
