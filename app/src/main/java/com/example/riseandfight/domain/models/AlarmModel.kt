package com.example.riseandfight.domain.models


data class AlarmModel(
    val id: String = "",
    val label: String = "",
    val hour: String = "",
    val minute: String = "",
    val enabled: Boolean = false,
)