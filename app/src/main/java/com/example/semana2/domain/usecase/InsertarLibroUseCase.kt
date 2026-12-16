package com.example.semana2.domain.usecase

import com.example.semana2.domain.model.Libro
import com.example.semana2.domain.repository.LibroRepository
import javax.inject.Inject

class InsertarLibroUseCase @Inject constructor(private val repository: LibroRepository) {
    suspend operator fun invoke(libro: Libro): Result<Unit> = repository.insertarLibro(libro)
}