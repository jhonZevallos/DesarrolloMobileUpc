package com.example.semana2.domain.repository

import com.example.semana2.domain.model.Genero

interface GeneroRepository {
    suspend fun getGeneros(): Result<List<Genero>>
}