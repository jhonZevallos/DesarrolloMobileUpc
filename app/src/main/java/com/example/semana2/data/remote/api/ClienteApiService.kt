package com.example.semana2.data.remote.api

import com.example.semana2.data.remote.dto.ClienteResponseDto
import retrofit2.Response
import retrofit2.http.GET

interface ClienteApiService {
    @GET("clientes")
    suspend fun getClientes(): Response<ClienteResponseDto>
}
