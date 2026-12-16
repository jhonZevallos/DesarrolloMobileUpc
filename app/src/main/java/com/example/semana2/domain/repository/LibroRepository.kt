package com.example.semana2.domain.repository

import com.example.semana2.domain.model.Libro

interface LibroRepository {

    suspend fun getLibros(): Result<List<Libro>>

    suspend fun getLibroById(id: String): Result<Libro>

    suspend fun insertarLibro(libro: Libro): Result<Unit>

    suspend fun actualizarLibro(id: String, libro: Libro): Result<Unit>

    suspend fun eliminarLibro(id: String): Result<Unit>
}