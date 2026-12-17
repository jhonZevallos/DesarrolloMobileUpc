package com.example.semana2.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.semana2.presentation.screen.buscar.BuscarScreen
import com.example.semana2.presentation.screen.clientes.ClientesScreen
import com.example.semana2.presentation.screen.detalle.DetalleScreen
import com.example.semana2.presentation.screen.formulario.FormularioScreen
import com.example.semana2.presentation.screen.inicio.InicioScreen

@Composable
fun AppNavigation(navController: NavHostController){
    NavHost(
        navController = navController,
        startDestination = BottomNavItem.Inicio.ruta,
        modifier = Modifier
    ){
        composable(BottomNavItem.Inicio.ruta){
            InicioScreen(
                onDetalleLibro = { id ->
                    navController.navigate(BottomNavItem.Detalle.passId(id))
                }
            )
        }

        composable(route = BottomNavItem.Detalle.ruta) {
            DetalleScreen(onLibroDeleted = {
                navController.popBackStack()
            },
                onEditClick = { id ->
                navController.navigate(BottomNavItem.Form.passId(id))
            })
        }

        composable(route = BottomNavItem.Form.ruta) {
            FormularioScreen(onSuccess = {navController.popBackStack()})
        }

        composable(BottomNavItem.Buscar.ruta){
            BuscarScreen(onDetalleLibro = {id->
                navController.navigate(BottomNavItem.Detalle.passId(id))
            })
        }

        composable(BottomNavItem.Clientes.ruta){
            ClientesScreen()
        }
    }
}