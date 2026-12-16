package com.example.semana2.data.remote.api

import com.example.semana2.data.remote.dto.ApiResponseDto
import com.example.semana2.data.remote.dto.GenerosDataDto
import retrofit2.http.GET

interface GeneroApiService {
    @GET("generos")
    suspend fun getGeneros(): ApiResponseDto<GenerosDataDto>
}