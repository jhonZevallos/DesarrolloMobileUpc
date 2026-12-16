package com.example.semana2.domain.usecase

import com.example.semana2.domain.model.Genero
import com.example.semana2.domain.repository.GeneroRepository
import javax.inject.Inject

class GetGenerosUseCase @Inject constructor(private val repository: GeneroRepository) {
    suspend operator fun invoke(): Result<List<Genero>> = repository.getGeneros()
}