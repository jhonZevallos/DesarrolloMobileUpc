package com.example.semana2.presentation.navigation

object RutasNav {
    const val INICIO = "inicio"
    const val FORMULARIO = "form?id={id}"
    const val BUSCAR = "buscar"
    const val DETALLE = "detalle/{id}"
    const val CLIENTES = "clientes"

    fun getTitulo(ruta: String?): String{
        return when{
            ruta == INICIO -> "Catálogo Académico"
            ruta?.startsWith("form") == true -> "Formulario"
            ruta?.startsWith(BUSCAR) == true -> "Buscar"
            ruta?.startsWith(CLIENTES) == true -> "EB Final"
            ruta?.startsWith("detalle") == true -> "Detalle del Libro"
            else -> "Catálogo Académico"
        }
    }
}