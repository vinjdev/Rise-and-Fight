package com.example.riseandfight.domain.models

import java.text.SimpleDateFormat
import java.time.LocalTime
import java.time.ZoneId
import java.util.Date


data class StatModel(
    val id: Int = 0,
    val date: String = "",
    val taskTime: Int = 0,
    val alarmTime: Int = 0
)