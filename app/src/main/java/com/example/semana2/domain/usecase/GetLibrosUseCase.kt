package com.example.semana2.domain.usecase

import com.example.semana2.domain.model.Libro
import com.example.semana2.domain.repository.LibroRepository
import javax.inject.Inject

class GetLibrosUseCase @Inject constructor(private val repository: LibroRepository) {
    suspend operator fun invoke(): Result<List<Libro>> = repository.getLibros()

    suspend operator fun invoke(id: String): Result<Libro> = repository.getLibroById(id)
}