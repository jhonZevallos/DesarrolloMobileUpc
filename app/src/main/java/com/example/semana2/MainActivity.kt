package com.example.semana2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.rememberNavController
import com.example.semana2.presentation.common.AppScaffold
import com.example.semana2.presentation.event.UiEventBus
import com.example.semana2.presentation.navigation.AppNavigation
import com.example.semana2.presentation.screen.detalle.DetalleScreen
import com.example.semana2.presentation.screen.formulario.FormularioScreen
import com.example.semana2.presentation.screen.inicio.InicioScreen
import com.example.semana2.presentation.screen.pc1.Pc1Screen
import com.example.semana2.ui.theme.Semana2Theme
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    @Inject
    lateinit var eventBus: UiEventBus

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Semana2Theme {
                val navController = rememberNavController()
                AppScaffold(navController, eventBus){paddingValues ->
                    Box(modifier = Modifier.fillMaxSize().padding(paddingValues)
                    ) {
                        AppNavigation(navController)
                    }
                }
            }
        }
    }
}