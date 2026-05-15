package com.example.gymtrackerpro.screens

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.navigation.NavController
import com.example.gymtrackerpro.database.RutinaDao

@Composable
fun ListaRutinasScreen(navController: NavController, rutinaDao: RutinaDao, usuarioId: Int) {
    Text("Lista Rutinas")
}