package com.example.riseandfight.domain.models


data class AlarmModel(
    val id: Int = 0,
    val label: String = "",
    val days: String = "0000000",
    val hour: Int = 0,
    val minute: Int = 0,
    val enabled: Boolean = false,
)