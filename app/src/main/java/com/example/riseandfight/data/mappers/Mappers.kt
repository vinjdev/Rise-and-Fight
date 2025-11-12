package com.example.riseandfight.data.mappers

import com.example.riseandfight.data.model.AlarmEntity
import com.example.riseandfight.domain.models.AlarmModel

//  Mappers to convert domain model to data model

fun AlarmEntity.toDomain() = AlarmModel (
    id = id,
    label = label,
    hour = hour,
    minute = minute,
    enabled = enabled
)

fun AlarmModel.toEntity() = AlarmEntity (
    id = id ?: throw IllegalStateException("Cannot update alarm without ID"),
    label = label,
    hour = hour,
    minute = minute,
    enabled = enabled
)