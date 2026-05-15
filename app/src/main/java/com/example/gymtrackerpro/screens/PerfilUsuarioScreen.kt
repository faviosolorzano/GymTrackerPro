package com.example.gymtrackerpro.screens

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.navigation.NavController
import com.example.gymtrackerpro.database.RutinaDao
import com.example.gymtrackerpro.database.UsuarioDao

@Composable
fun PerfilUsuarioScreen(navController: NavController, usuarioDao: UsuarioDao, rutinaDao: RutinaDao, usuarioId: Int) {
    Text("Perfil")
}