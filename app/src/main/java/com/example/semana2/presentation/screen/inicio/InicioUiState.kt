package com.example.semana2.presentation.screen.inicio

import com.example.semana2.domain.model.Libro

data class InicioUiState (
    val listaLibros: List<Libro> = emptyList(),
    val isLoading: Boolean = false,
    val libroToDelete: Libro? = null
)