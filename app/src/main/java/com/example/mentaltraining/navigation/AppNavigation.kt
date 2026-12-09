package com.example.mentaltraining.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.mentaltraining.model.Juego
import com.example.mentaltraining.ui.screens.DetalleJuegoScreen
import com.example.mentaltraining.ui.screens.HistorialScreen
import com.example.mentaltraining.ui.screens.JugarScreen
import com.example.mentaltraining.ui.screens.LoginScreen
import com.example.mentaltraining.ui.screens.MenuScreen
import com.example.mentaltraining.ui.screens.PerfilScreen
import com.example.mentaltraining.ui.screens.RecuperarScreen
import com.example.mentaltraining.ui.screens.RegistroScreen
import com.example.mentaltraining.ui.screens.ResultadoScreen
import com.example.mentaltraining.viewmodel.MentalViewModel

@Composable
fun AppNavigation(viewModel: MentalViewModel) {
    val navController = rememberNavController()

    fun cerrarSesion() {
        viewModel.cerrarSesion()
        navController.navigate("login") {
            popUpTo(navController.graph.id) { inclusive = true }
        }
    }

    NavHost(
        navController = navController,
        startDestination = if (viewModel.sesionIniciada) "menu" else "login"
    ) {
        composable("login") {
            LoginScreen(
                viewModel = viewModel,
                onEntrar = {
                    navController.navigate("menu") {
                        popUpTo("login") { inclusive = true }
                    }
                },
                onCrearCuenta = {
                    navController.navigate("registro")
                },
                onRecuperar = {
                    navController.navigate("recuperar")
                }
            )
        }

        composable("recuperar") {
            RecuperarScreen(
                viewModel = viewModel,
                onVolver = {
                    navController.popBackStack()
                }
            )
        }

        composable("registro") {
            RegistroScreen(
                viewModel = viewModel,
                onCuentaCreada = {
                    navController.navigate("menu") {
                        popUpTo(navController.graph.id) { inclusive = true }
                    }
                },
                onVolver = {
                    navController.popBackStack()
                }
            )
        }

        composable("menu") {
            MenuScreen(
                viewModel = viewModel,
                onJuego = { juego -> navController.navigate("detalle/${juego.name}") },
                onHistorial = { navController.navigate("historial") },
                onPerfil = { navController.navigate("perfil") },
                onCerrarSesion = { cerrarSesion() }
            )
        }

        composable(
            route = "detalle/{juego}",
            arguments = listOf(navArgument("juego") { type = NavType.StringType })
        ) { backStackEntry ->
            val juego = Juego.valueOf(backStackEntry.arguments?.getString("juego") ?: "SUDOKU")
            DetalleJuegoScreen(
                viewModel = viewModel,
                juego = juego,
                onEmpezar = { nivel -> navController.navigate("jugar/${juego.name}/$nivel") },
                onVolver = { navController.popBackStack() }
            )
        }

        composable(
            route = "jugar/{juego}/{nivel}",
            arguments = listOf(
                navArgument("juego") { type = NavType.StringType },
                navArgument("nivel") { type = NavType.IntType }
            )
        ) { backStackEntry ->
            val juego = Juego.valueOf(backStackEntry.arguments?.getString("juego") ?: "SUDOKU")
            val nivel = backStackEntry.arguments?.getInt("nivel") ?: 0
            JugarScreen(
                juego = juego,
                nivel = nivel,
                onTerminar = { puntos, detalle ->
                    viewModel.guardarPartida(juego, nivel, puntos, detalle)
                    navController.navigate("resultado/${juego.name}/$nivel") {
                        popUpTo("jugar/{juego}/{nivel}") { inclusive = true }
                    }
                },
                onSalir = { navController.popBackStack() }
            )
        }

        composable(
            route = "resultado/{juego}/{nivel}",
            arguments = listOf(
                navArgument("juego") { type = NavType.StringType },
                navArgument("nivel") { type = NavType.IntType }
            )
        ) { backStackEntry ->
            val juego = backStackEntry.arguments?.getString("juego") ?: "SUDOKU"
            val nivel = backStackEntry.arguments?.getInt("nivel") ?: 0
            ResultadoScreen(
                viewModel = viewModel,
                onJugarOtraVez = {
                    navController.navigate("jugar/$juego/$nivel") {
                        popUpTo("resultado/{juego}/{nivel}") { inclusive = true }
                    }
                },
                onMenu = { navController.popBackStack("menu", inclusive = false) }
            )
        }

        composable("historial") {
            HistorialScreen(
                viewModel = viewModel,
                onVolver = { navController.popBackStack() }
            )
        }

        composable("perfil") {
            PerfilScreen(
                viewModel = viewModel,
                onVolver = { navController.popBackStack() },
                onCerrarSesion = { cerrarSesion() }
            )
        }
    }
}
