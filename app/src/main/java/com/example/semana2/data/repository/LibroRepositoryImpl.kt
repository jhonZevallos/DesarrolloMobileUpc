package com.example.semana2.data.repository

import com.example.semana2.data.remote.api.LibroApiService
import com.example.semana2.data.remote.dto.InsertarLibroDto
import com.example.semana2.domain.model.Libro
import com.example.semana2.domain.repository.LibroRepository
import javax.inject.Inject

class LibroRepositoryImpl @Inject constructor(private val apiLibro: LibroApiService): LibroRepository {

    override suspend fun getLibros(): Result<List<Libro>> = runCatching {
        val response = apiLibro.getLibros()
        if(response.success){
            response.data.items.map { it.toDomain() }
        }else{
            throw Exception("Error en la respuesta del servidor")
        }
    }

    override suspend fun getLibroById(id: String): Result<Libro> = runCatching {
        val response = apiLibro.getLibroById(id)
        if(response.success && response.data != null){
            response.data.toDomain()
        }else{
            throw Exception("No se pudo obtener el detalle del libro")
        }
    }

    override suspend fun insertarLibro(libro: Libro): Result<Unit> = runCatching {
        val dto = InsertarLibroDto(
            titulo = libro.titulo,
            autor = libro.autor,
            anio = libro.anio,
            genero = libro.genero,
            descripcion = libro.descripcion
        )
        apiLibro.insertarLibro(dto)
    }

    override suspend fun actualizarLibro(id: String, libro: Libro): Result<Unit> = runCatching {
        val dto = InsertarLibroDto(
            titulo = libro.titulo,
            autor = libro.autor,
            anio = libro.anio,
            genero = libro.genero,
            descripcion = libro.descripcion
        )
        apiLibro.actualizarLibro(id, dto)
    }

    override suspend fun eliminarLibro(id: String): Result<Unit> = runCatching {
        val response = apiLibro.eliminarLibro(id)
        if(!response.isSuccessful){
            throw Exception("Error en la respuesta del servidor")
        }
    }
}