package com.example.semana2.presentation.screen.formulario

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.semana2.domain.model.Libro
import com.example.semana2.domain.usecase.ActualizarLibroUseCase
import com.example.semana2.domain.usecase.GetGenerosUseCase
import com.example.semana2.domain.usecase.GetLibrosUseCase
import com.example.semana2.domain.usecase.InsertarLibroUseCase
import com.example.semana2.presentation.event.UiEvent
import com.example.semana2.presentation.event.UiEventBus
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class FormularioViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val getGenerosUseCase: GetGenerosUseCase,
    private val insertarLibroUseCase: InsertarLibroUseCase,
    private val getLibroUseCase: GetLibrosUseCase,
    private val actualizarLibroUseCase: ActualizarLibroUseCase,
    private val eventBus: UiEventBus
): ViewModel() {
    private val _uiState = MutableStateFlow(FormularioUiState())
    val uiState = _uiState.asStateFlow()

    init {
        cargarGeneros()
        val libroId: String? = savedStateHandle["id"]
        if(!libroId.isNullOrEmpty() && libroId != "{id}"){
            _uiState.update { it.copy(id = libroId, isEditing = true) }
            cargarLibroData(libroId)
        }
    }

    private fun cargarGeneros(){
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true) }
            getGenerosUseCase()
                .onSuccess { generos ->
                    _uiState.update { it.copy(generos = generos, isLoading = false) }
                }
                .onFailure { error ->
                    _uiState.update { it.copy(isLoading = false) }
                    eventBus.sendEvent(
                        UiEvent.mostrarMensaje(error.message ?: "Error al cargar los géneros")
                    )
                }
        }
    }

    fun onTituloChange(value: String) = _uiState.update { it.copy(titulo = value) }
    fun onAutorChange(value: String) = _uiState.update { it.copy(autor = value) }
    fun onAnioChange(value: String) = _uiState.update { it.copy(anio = value) }
    fun onGeneroChange(value: String) = _uiState.update { it.copy(genero = value) }
    fun onDescripcionChange(value: String) = _uiState.update { it.copy(descripcion = value) }

    fun guardarLibro(onSucces: () -> Unit){
        val state = _uiState.value

        if(state.titulo.isBlank() || state.autor.isBlank() || state.anio.isBlank() || state.genero.isBlank() || state.descripcion.isBlank()){
            viewModelScope.launch {
                eventBus.sendEvent(UiEvent.mostrarMensaje("Todos los campos son obligatorios"))
            }
            return
        }

        val anioInt = state.anio.toIntOrNull()
        if (anioInt == null || anioInt <= 0){
            viewModelScope.launch {
                eventBus.sendEvent(UiEvent.mostrarMensaje("El año debe ser válido"))
            }
            return
        }

        val libro = Libro(
            id = state.id.orEmpty(),
            titulo = state.titulo,
            autor = state.autor,
            anio = anioInt,
            genero = state.genero,
            descripcion = state.descripcion
        )

        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true) }
            val result = if(state.isEditing){
                actualizarLibroUseCase(state.id!!,libro)
            }else{
                insertarLibroUseCase(libro)
            }
            result.onSuccess {
                _uiState.update { it.copy(isLoading = false) }
                val mensaje = if (state.isEditing) "Libro actualizado con éxito" else "Libro guardado con éxito"
                eventBus.sendEvent(UiEvent.mostrarMensaje(mensaje))
                onSucces()
            }.onFailure { error ->
                _uiState.update { it.copy(isLoading = false) }
                eventBus.sendEvent(UiEvent.mostrarMensaje(error.message ?: "Error al guardar el libro"))
            }
        }
    }

    fun cancelar(onSucces: () -> Unit){
        onSucces()
    }

    private fun cargarLibroData(id: String){
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true) }
            getLibroUseCase(id)
                .onSuccess { libro ->
                    _uiState.update {
                        it.copy(
                            titulo = libro.titulo,
                            autor = libro.autor,
                            anio = libro.anio.toString(),
                            genero = libro.genero,
                            descripcion = libro.descripcion,
                            isLoading = false
                        )
                    }
                }
                .onFailure {
                    _uiState.update { it.copy(isLoading = false) }
                }
        }
    }
}
