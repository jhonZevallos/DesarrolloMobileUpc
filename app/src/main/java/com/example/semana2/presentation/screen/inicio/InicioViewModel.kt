package com.example.semana2.presentation.screen.inicio

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.semana2.domain.usecase.GetLibrosUseCase
import com.example.semana2.presentation.event.UiEvent
import com.example.semana2.presentation.event.UiEventBus
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class InicioViewModel @Inject constructor(
    private val getLibrosUseCase: GetLibrosUseCase,
    private val eventBus: UiEventBus
): ViewModel()  {
    private val _uiState = MutableStateFlow(InicioUiState())
    val uiState = _uiState.asStateFlow()

    fun cargarLibros(){
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true) }
            getLibrosUseCase()
                .onSuccess { libros ->
                    _uiState.update { it.copy(listaLibros = libros, isLoading = false) }
                }
                .onFailure { error ->
                    _uiState.update { it.copy(isLoading = false) }
                    eventBus.sendEvent(UiEvent.mostrarMensaje(error.message ?: "Error al cargar libros"))
                }
        }
    }
}