package com.example.semana2.data.remote.dto

data class ApiResponseDto<T>(
    val success: Boolean,
    val data: T,
    val timestamp: String?
)
