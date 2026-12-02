package com.example.lab_1.dto

data class TaskRetrofitDto(
    val id: Int,
    val todo: String,
    val completed: Boolean,
    val userId: Int
)