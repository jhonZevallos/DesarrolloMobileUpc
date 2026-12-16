package com.example.semana2.data.repository

import com.example.semana2.data.remote.api.GeneroApiService
import com.example.semana2.domain.model.Genero
import com.example.semana2.domain.repository.GeneroRepository
import javax.inject.Inject

class GeneroRepositoryImpl @Inject constructor(private val apiGenero: GeneroApiService): GeneroRepository {
    override suspend fun getGeneros(): Result<List<Genero>> = runCatching {
        val response = apiGenero.getGeneros()
        if (response.success) {
            response.data.items.map { it.toDomain() }
        } else {
            throw Exception("Error al cargar los géneros")
        }
    }
}