package com.example.riseandfight.data.database

import androidx.room.*
import com.example.riseandfight.data.model.StatEntity
import kotlinx.coroutines.flow.Flow

// Dao defines the database operations
@Dao
interface StatDao {
    @Query("SELECT * FROM stats")
    fun getAllStats(): Flow<List<StatEntity>>

    @Query("SELECT * FROM stats")
    suspend fun getAllStatsOnce(): List<StatEntity>

    @Query("SELECT * FROM stats WHERE id = :id")
    suspend fun getStatById(id: Int): StatEntity?

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insert(statEntity: StatEntity)
}