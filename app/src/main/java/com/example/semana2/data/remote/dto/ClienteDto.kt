package com.example.semana2.data.remote.dto

import com.google.gson.annotations.SerializedName

data class ClienteResponseDto(
    @SerializedName("success") val success: Boolean,
    @SerializedName("data") val data: ClienteDataDto
)

data class ClienteDataDto(
    @SerializedName("items") val items: List<ClienteDto>
)

data class ClienteDto(
    @SerializedName("id_cliente") val idCliente: String?,
    @SerializedName("nombre") val nombre: String?,
    @SerializedName("apellido") val apellido: String?,
    @SerializedName("correo") val correo: String?,
    @SerializedName("telefono") val telefono: String?,
    @SerializedName("documento_identidad") val documentoIdentidad: String?
)
