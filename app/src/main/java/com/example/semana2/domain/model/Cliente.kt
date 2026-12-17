package com.example.semana2.domain.model

data class Cliente(
    val idCliente: String,
    val nombre: String,
    val apellido: String,
    val correo: String,
    val telefono: String,
    val documentoIdentidad: String
)
