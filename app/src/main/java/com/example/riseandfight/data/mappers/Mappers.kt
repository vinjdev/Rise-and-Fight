package com.example.riseandfight.data.mappers

import com.example.riseandfight.data.model.AlarmEntity
import com.example.riseandfight.data.model.StatEntity
import com.example.riseandfight.domain.models.AlarmModel
import com.example.riseandfight.domain.models.StatModel
import kotlin.Int

//  Mappers to convert domain model to data model, and visa versa

fun AlarmEntity.toDomain() = AlarmModel (
    id = this.id,
    label = this.label,
    days = this.days,
    hour = this.hour,
    minute = this.minute,
    enabled = this.enabled
)
fun AlarmModel.toEntity() = AlarmEntity (
    id = this.id,
    label = this.label,
    days = this.days,
    hour = this.hour,
    minute = this.minute,
    enabled = this.enabled
)

fun StatEntity.toDomain() = StatModel(
    id = id,
    date = date,
    taskTime = taskTime,
    alarmTime = alarmTime
)

fun StatModel.toEntity() = StatEntity (
    id = id,
    date = date,
    taskTime = taskTime,
    alarmTime = alarmTime
)