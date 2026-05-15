package com.example.gymtrackerpro.screens

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.navigation.NavController
import com.example.gymtrackerpro.database.UsuarioDao

@Composable
fun LoginScreen(navController: NavController, usuarioDao: UsuarioDao) {
    Text("Login")
}