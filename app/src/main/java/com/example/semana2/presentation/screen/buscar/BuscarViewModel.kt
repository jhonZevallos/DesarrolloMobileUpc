package com.example.semana2.presentation.screen.buscar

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
class BuscarViewModel @Inject constructor(
    private val getLibrosUseCase: GetLibrosUseCase,
    private val eventBus: UiEventBus
): ViewModel() {
    private val _uiState = MutableStateFlow(BuscarUiState())
    val uiState = _uiState.asStateFlow()

    init{
        cargarLibros()
    }

    private fun cargarLibros(){
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true) }
            getLibrosUseCase()
                .onSuccess { libros ->
                    _uiState.update {
                        it.copy(
                            allLibros = libros,
                            filteredLibros = libros,
                            isLoading = false
                        )
                    }
                }
                .onFailure { error ->
                    _uiState.update { it.copy(isLoading = false) }
                    eventBus.sendEvent(UiEvent.mostrarMensaje(error.message ?: "Error al cargar libros",))
                }
        }
    }

    fun onQueryChange(newQuery:String){
        _uiState.update { state ->
            val filtered = if(newQuery.isBlank()){
                state.allLibros
            }else{
                state.allLibros.filter { libro ->
                    libro.titulo.contains(newQuery, ignoreCase = true) || libro.autor.contains(newQuery, ignoreCase = true)
                }
            }
            state.copy(query = newQuery, filteredLibros = filtered)
        }
    }
}