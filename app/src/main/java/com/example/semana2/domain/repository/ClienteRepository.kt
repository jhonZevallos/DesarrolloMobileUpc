package com.example.semana2.domain.repository

import com.example.semana2.domain.model.Cliente
import kotlinx.coroutines.flow.Flow

interface ClienteRepository {
    fun getClientes(): Flow<List<Cliente>>
}
