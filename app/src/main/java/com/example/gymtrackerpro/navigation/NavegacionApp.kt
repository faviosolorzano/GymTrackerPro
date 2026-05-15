package com.example.gymtrackerpro.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.gymtrackerpro.database.AppDatabase
import com.example.gymtrackerpro.screens.LoginScreen
import com.example.gymtrackerpro.screens.RegistroScreen
import com.example.gymtrackerpro.screens.MenuPrincipalScreen
import com.example.gymtrackerpro.screens.AgregarRutinaScreen
import com.example.gymtrackerpro.screens.ListaRutinasScreen
import com.example.gymtrackerpro.screens.DetalleRutinaScreen
import com.example.gymtrackerpro.screens.PerfilUsuarioScreen

@Composable
fun NavegacionApp() {
    val navController = rememberNavController()
    val context = LocalContext.current
    val db = AppDatabase.getDatabase(context)
    val usuarioDao = db.usuarioDao()
    val rutinaDao = db.rutinaDao()

    NavHost(navController = navController, startDestination = "login") {
        composable("login") {
            LoginScreen(navController, usuarioDao)
        }
        composable("registro") {
            RegistroScreen(navController, usuarioDao)
        }
        composable("menu/{usuarioId}",
            arguments = listOf(navArgument("usuarioId") { type = NavType.IntType })
        ) { backStackEntry ->
            val usuarioId = backStackEntry.arguments?.getInt("usuarioId") ?: 0
            MenuPrincipalScreen(navController, usuarioId)
        }
        composable("agregarRutina/{usuarioId}",
            arguments = listOf(navArgument("usuarioId") { type = NavType.IntType })
        ) { backStackEntry ->
            val usuarioId = backStackEntry.arguments?.getInt("usuarioId") ?: 0
            AgregarRutinaScreen(navController, rutinaDao, usuarioId)
        }
        composable("listaRutinas/{usuarioId}",
            arguments = listOf(navArgument("usuarioId") { type = NavType.IntType })
        ) { backStackEntry ->
            val usuarioId = backStackEntry.arguments?.getInt("usuarioId") ?: 0
            ListaRutinasScreen(navController, rutinaDao, usuarioId)
        }
        composable("detalleRutina/{rutinaId}",
            arguments = listOf(navArgument("rutinaId") { type = NavType.IntType })
        ) { backStackEntry ->
            val rutinaId = backStackEntry.arguments?.getInt("rutinaId") ?: 0
            DetalleRutinaScreen(navController, rutinaDao, rutinaId)
        }
        composable("perfil/{usuarioId}",
            arguments = listOf(navArgument("usuarioId") { type = NavType.IntType })
        ) { backStackEntry ->
            val usuarioId = backStackEntry.arguments?.getInt("usuarioId") ?: 0
            PerfilUsuarioScreen(navController, usuarioDao, rutinaDao, usuarioId)
        }
    }
}