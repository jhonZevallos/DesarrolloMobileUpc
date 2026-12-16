package com.example.semana2.presentation.common

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.navigation.NavHostController
import com.example.semana2.presentation.event.UiEvent
import com.example.semana2.presentation.event.UiEventBus
import kotlinx.coroutines.flow.collectLatest

@Composable
fun AppScaffold(navController: NavHostController, eventBus: UiEventBus, content: @Composable (PaddingValues) -> Unit){
    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(Unit) {
        eventBus.events.collectLatest { event ->
            when (event) {
                is UiEvent.mostrarMensaje -> {
                    snackbarHostState.showSnackbar(event.mensaje)
                }
            }
        }
    }

    Scaffold(
        snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
        topBar = { AppTopBar(navController) },
        bottomBar = {AppBottomBar(navController)}
    ) {paddingValues ->
        content(paddingValues)
    }
}