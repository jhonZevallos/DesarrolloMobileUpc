package com.example.semana2.data.repository

import com.example.semana2.data.remote.api.ClienteApiService
import com.example.semana2.domain.model.Cliente
import com.example.semana2.domain.repository.ClienteRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject

class ClienteRepositoryImpl @Inject constructor(
    private val api: ClienteApiService
) : ClienteRepository {
    override fun getClientes(): Flow<List<Cliente>> = flow {
        val response = api.getClientes()
        if (response.isSuccessful) {
            val body = response.body()
            if (body != null && body.success) {
                val clientes = body.data.items.map { dto ->
                    Cliente(
                        idCliente = dto.idCliente.orEmpty(),
                        nombre = dto.nombre.orEmpty(),
                        apellido = dto.apellido.orEmpty(),
                        correo = dto.correo.orEmpty(),
                        telefono = dto.telefono.orEmpty(),
                        documentoIdentidad = dto.documentoIdentidad.orEmpty()
                    )
                }
                emit(clientes)
            } else {
                emit(emptyList())
            }
        } else {
            throw Exception("Error al obtener clientes: ${response.message()}")
        }
    }
}
