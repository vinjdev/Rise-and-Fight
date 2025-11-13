package com.example.riseandfight.data.mappers

import com.example.riseandfight.data.model.AlarmEntity
import com.example.riseandfight.domain.models.AlarmModel

//  Mappers to convert domain model to data model, and visa versa

fun AlarmEntity.toDomain() = AlarmModel (
    id = this.id,
    label = this.label,
    hour = this.hour,
    minute = this.minute,
    enabled = this.enabled
)
fun AlarmModel.toEntity() = AlarmEntity (
    id = this.id,
    label = this.label,
    hour = this.hour,
    minute = this.minute,
    enabled = this.enabled
)