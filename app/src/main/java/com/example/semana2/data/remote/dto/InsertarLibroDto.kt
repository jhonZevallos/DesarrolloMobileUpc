package com.example.semana2.data.remote.dto

data class InsertarLibroDto(
    val titulo: String,
    val autor: String,
    val anio: Int,
    val genero: String,
    val descripcion: String
)