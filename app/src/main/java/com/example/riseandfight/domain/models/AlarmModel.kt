package com.example.riseandfight.domain.models


data class AlarmModel(
    val id: Int? = null,
    val label: String = "",
    val hour: Int = 0,
    val minute: Int = 0,
    val enabled: Boolean = false,
)