package com.example.riseandfight.data.mappers

import com.example.riseandfight.data.model.AlarmEntity
import com.example.riseandfight.data.model.StatEntity
import com.example.riseandfight.domain.models.AlarmModel
import com.example.riseandfight.domain.models.StatModel
import kotlin.Int

/**
 * Extension functions to convert between data layer entities and domain models.
 *
 * These mappers allow converting database entities ([AlarmEntity], [StatEntity])
 * to domain layer models ([AlarmModel], [StatModel]) and vice versa.
 */

/**
 * Converts an [AlarmEntity] from the database into a domain [AlarmModel].
 */
fun AlarmEntity.toDomain() = AlarmModel (
    id = this.id,
    label = this.label,
    days = this.days,
    hour = this.hour,
    minute = this.minute,
    enabled = this.enabled
)

/**
 * Converts a domain [AlarmModel] into a database [AlarmEntity].
 */
fun AlarmModel.toEntity() = AlarmEntity (
    id = this.id,
    label = this.label,
    days = this.days,
    hour = this.hour,
    minute = this.minute,
    enabled = this.enabled
)

/**
 * Converts a [StatEntity] from the database into a domain [StatModel].
 */
fun StatEntity.toDomain() = StatModel(
    id = id,
    date = date,
    taskTime = taskTime,
    alarmTime = alarmTime
)

/**
 * Converts a domain [StatModel] into a database [StatEntity].
 */
fun StatModel.toEntity() = StatEntity (
    id = id,
    date = date,
    taskTime = taskTime,
    alarmTime = alarmTime
)