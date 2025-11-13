package com.example.riseandfight.di

import android.content.Context
import androidx.room.Room
import com.example.riseandfight.data.database.AlarmDao
import com.example.riseandfight.data.database.AlarmDatabase
import com.example.riseandfight.data.database.AppDatabase
import com.example.riseandfight.data.database.StatDao
import com.example.riseandfight.data.database.StatDatabase
import com.example.riseandfight.data.repositories.AlarmRepositoryImpl
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {
    @Singleton
    @Provides
    fun provideDatabase(
        @ApplicationContext app: Context
    ): AppDatabase = Room.databaseBuilder(
        app,
        AppDatabase::class.java,
        "rise_and_fight_database"
    ).build()

    @Provides
    fun provideAlarmDao(db: AppDatabase): AlarmDao {
        return db.getAlarmDao()
    }

    @Provides
    fun provideStatDao(db: AppDatabase): StatDao {
        return db.getStatDao()
    }
}