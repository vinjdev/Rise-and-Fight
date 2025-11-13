package com.example.riseandfight.domain.repositories

import com.example.riseandfight.domain.models.AlarmModel
import com.example.riseandfight.domain.models.StatModel

interface StatRepository {
    suspend fun insert(stat: StatModel)
    suspend fun getAllStats(): List<StatModel>
}