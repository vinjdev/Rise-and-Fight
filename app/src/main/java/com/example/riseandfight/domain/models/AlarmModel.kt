package com.example.riseandfight.domain.models


data class AlarmModel(
    val id: Int = 0,
    val label: String = "",
    val hour: String = "",
    val minute: String = "",
    val enabled: Boolean = false,
)