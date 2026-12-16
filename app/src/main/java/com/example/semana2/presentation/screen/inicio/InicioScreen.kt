package com.example.semana2.presentation.screen.inicio

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Book
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.example.semana2.presentation.common.CuadroInfo
import com.example.semana2.presentation.common.LibroItem
import com.example.semana2.presentation.common.LoadingScreen

@Composable
fun InicioScreen(onDetalleLibro:(String) -> Unit, viewModel: InicioViewModel = hiltViewModel()) {

    val uiState by viewModel.uiState.collectAsState()

    LaunchedEffect(Unit) {
        viewModel.cargarLibros()
    }

    if(uiState.isLoading){
        LoadingScreen()
    }else {

        Column(
            modifier = Modifier.fillMaxSize().padding(top = 20.dp, bottom = 10.dp),
        ) {
            Row(
                modifier = Modifier.fillMaxWidth().padding(end = 10.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Spacer(modifier = Modifier.weight(1f))
                CuadroInfo(Icons.Default.Book, texto = "Total: ${uiState.listaLibros.size} libros registrados")
            }

            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(uiState.listaLibros, key = {it.id}) { libro->
                    LibroItem(
                        libro = libro,
                        onDetalleClick = { onDetalleLibro(libro.id)}
                    )
                }
            }
        }
    }
}