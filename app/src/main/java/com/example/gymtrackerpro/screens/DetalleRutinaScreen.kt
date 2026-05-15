package com.example.gymtrackerpro.screens

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.navigation.NavController
import com.example.gymtrackerpro.database.RutinaDao

@Composable
fun DetalleRutinaScreen(navController: NavController, rutinaDao: RutinaDao, rutinaId: Int) {
    Text("Detalle Rutina")
}