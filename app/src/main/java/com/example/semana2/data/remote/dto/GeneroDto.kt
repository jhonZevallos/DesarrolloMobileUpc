package com.example.semana2.data.remote.dto

import com.example.semana2.domain.model.Genero

data class GeneroDto(val id: String?, val nombre: String?) {
    fun toDomain(): Genero {
        return Genero(
            id = id.orEmpty(),
            nombre = nombre.orEmpty()
        )
    }
}
