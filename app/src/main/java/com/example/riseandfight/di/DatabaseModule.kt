package com.example.riseandfight.di

import android.content.Context
import androidx.room.Room
import com.example.riseandfight.data.database.AlarmDao
import com.example.riseandfight.data.database.AlarmDatabase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Singleton

@Module
@InstallIn()
object DatabaseModule {
    @Singleton
    @Provides
    fun provideAlarmDatabase(
        @ApplicationContext app: Context,
    ) = Room.databaseBuilder(
        app,
        AlarmDatabase::class.java,
        "alarms_list_database"
    ).build()

    @Singleton
    @Provides
    fun provideAlarmDao(alarmDatabase: AlarmDatabase):
            AlarmDao {
            return alarmDatabase.getAlarmDao()
    }
}