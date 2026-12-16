package com.example.semana2.presentation.screen.formulario

import com.example.semana2.domain.model.Genero

data class FormularioUiState(
    val id: String? = null,
    val titulo: String = "",
    val autor: String = "",
    val anio: String = "",
    val genero: String = "",
    val descripcion: String = "",
    val generos: List<Genero> = emptyList(),
    val isLoading: Boolean = false,
    val isEditing: Boolean = false
)