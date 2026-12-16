package com.example.semana2.presentation.screen.detalle

import com.example.semana2.domain.model.Libro

data class DetalleUiState(
    val libro: Libro? = null,
    val isLoading: Boolean = false,
    val showDeleteDialog: Boolean = false
)