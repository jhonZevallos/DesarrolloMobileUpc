package com.example.semana2.domain.usecase

import com.example.semana2.domain.repository.LibroRepository
import javax.inject.Inject

class EliminarLibroUseCase @Inject constructor(private val repository: LibroRepository) {
    suspend operator fun invoke(id: String): Result<Unit> = repository.eliminarLibro(id)
}