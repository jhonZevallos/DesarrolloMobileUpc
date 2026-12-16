package com.example.semana2.data.remote.api

import com.example.semana2.data.remote.dto.ApiResponseDto
import com.example.semana2.data.remote.dto.InsertarLibroDto
import com.example.semana2.data.remote.dto.LibroDto
import com.example.semana2.data.remote.dto.LibrosDataDto
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path

interface LibroApiService {
    @GET("libros")
    suspend fun getLibros(): ApiResponseDto<LibrosDataDto>

    @GET("libros/{id}")
    suspend fun getLibroById(@Path("id") id: String): ApiResponseDto<LibroDto>

    @POST("libros")
    suspend fun insertarLibro(@Body libro: InsertarLibroDto): ApiResponseDto<LibroDto>

    @PUT("libros/{id}")
    suspend fun actualizarLibro(@Path("id") id: String, @Body libro: InsertarLibroDto): ApiResponseDto<LibroDto>

    @DELETE("libros/{id}")
    suspend fun eliminarLibro(@Path("id") id: String): Response<Unit>
}