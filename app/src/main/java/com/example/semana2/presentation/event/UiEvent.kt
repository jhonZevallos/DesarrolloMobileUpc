package com.example.semana2.presentation.event

interface UiEvent {
    data class mostrarMensaje(val mensaje: String) : UiEvent
}