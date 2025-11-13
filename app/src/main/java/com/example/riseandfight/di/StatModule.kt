package com.example.riseandfight.di

import com.example.riseandfight.data.database.StatDao
import com.example.riseandfight.data.repositories.StatRepositoryImpl
import com.example.riseandfight.domain.repositories.StatRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object StatModule {
    @Provides
    @Singleton
    fun provideStatRepository(
        dao: StatDao,
    ): StatRepository = StatRepositoryImpl(dao)
}
