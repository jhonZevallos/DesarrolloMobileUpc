package com.example.semana2.domain.usecase

import com.example.semana2.domain.model.Libro
import com.example.semana2.domain.repository.LibroRepository
import javax.inject.Inject

class ActualizarLibroUseCase @Inject constructor(private val repository: LibroRepository) {
    suspend operator fun invoke(id: String, libro: Libro): Result<Unit> = repository.actualizarLibro(id, libro)
}