package com.example.semana2.presentation.screen.buscar

import com.example.semana2.domain.model.Libro

data class BuscarUiState(
    val query: String = "",
    val allLibros: List<Libro> = emptyList(),
    val filteredLibros: List<Libro> = emptyList(),
    val isLoading: Boolean = false
)
