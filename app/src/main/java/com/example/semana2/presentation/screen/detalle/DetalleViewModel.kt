package com.example.semana2.presentation.screen.detalle

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.semana2.domain.usecase.EliminarLibroUseCase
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
class DetalleViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val getLibroUseCase: GetLibrosUseCase,
    private val eliminarLibroUseCase: EliminarLibroUseCase,
    private val eventBus: UiEventBus
): ViewModel() {
    private val _uiState = MutableStateFlow(DetalleUiState())
    val uiState = _uiState.asStateFlow()

    private val libroId: String? = savedStateHandle["id"]

    init {
        cargarLibro()
    }

    fun cargarLibro() {
        val id = libroId ?: return
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true) }
            getLibroUseCase(id)
                .onSuccess { libro ->
                    _uiState.update { it.copy(libro = libro, isLoading = false) }
                }
                .onFailure { error ->
                    _uiState.update { it.copy(isLoading = false) }
                    eventBus.sendEvent(
                        UiEvent.mostrarMensaje(error.message ?: "Error al obtener detalle")
                    )
                }
        }
    }

    fun showDeleteDialog() = _uiState.update { it.copy(showDeleteDialog = true) }
    fun dismissDeleteDialog() = _uiState.update { it.copy(showDeleteDialog = false) }

    fun confirmDelete(onDeleted: () -> Unit) {
        val id = libroId ?: return
        viewModelScope.launch {
            dismissDeleteDialog()
            _uiState.update { it.copy(isLoading = true) }
            eliminarLibroUseCase(id)
                .onSuccess {
                    _uiState.update { it.copy(isLoading = false) }
                    eventBus.sendEvent(
                        UiEvent.mostrarMensaje("Libro eliminado con éxito")
                    )
                    onDeleted()
                }
                .onFailure { error ->
                    _uiState.update { it.copy(isLoading = false) }
                    eventBus.sendEvent(
                        UiEvent.mostrarMensaje(error.message ?: "Error al eliminar el libro")
                    )
                }
        }
    }
}