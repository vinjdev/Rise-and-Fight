package com.example.riseandfight.di

import android.content.Context
import androidx.room.Room
import com.example.riseandfight.data.database.AppDatabase
import com.example.riseandfight.data.database.AlarmDao
import com.example.riseandfight.data.database.StatDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

/**
 * Dagger-Hilt module providing dependencies for the Room database
 * and its DAOs.
 *
 * Installs in [SingletonComponent], making the database and DAO
 * singletons available throughout the application lifecycle.
 */
@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {
    /**
     * Provides a singleton [AppDatabase] instance.
     *
     * @param app The application [Context], injected using [ApplicationContext].
     * @return A Room database instance for the app.
     */
    @Singleton
    @Provides
    fun provideDatabase(
        @ApplicationContext app: Context
    ): AppDatabase = Room.databaseBuilder(
        app,
        AppDatabase::class.java,
        "rise_and_fight_database"
    ).build()

    /**
     * Provides the [AlarmDao] from the [AppDatabase].
     *
     * @param db The [AppDatabase] instance.
     * @return The DAO for accessing alarm data.
     */
    @Provides
    @Singleton
    fun provideAlarmDao(db: AppDatabase): AlarmDao {
        return db.getAlarmDao()
    }

    /**
     * Provides the [StatDao] from the [AppDatabase].
     *
     * @param db The [AppDatabase] instance.
     * @return The DAO for accessing statistics data.
     */
    @Provides
    @Singleton
    fun provideStatDao(db: AppDatabase): StatDao {
        return db.getStatDao()
    }
}