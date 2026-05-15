package com.example.gymtrackerpro.database

import androidx.room.*
import com.example.gymtrackerpro.model.Rutina

@Dao
interface RutinaDao {

    @Insert
    suspend fun insertar(rutina: Rutina)

    @Update
    suspend fun actualizar(rutina: Rutina)

    @Delete
    suspend fun eliminar(rutina: Rutina)

    @Query("SELECT * FROM Rutina WHERE usuario_id = :usuarioId")
    suspend fun listarPorUsuario(usuarioId: Int): List<Rutina>

    @Query("SELECT * FROM Rutina WHERE id = :id LIMIT 1")
    suspend fun buscarPorId(id: Int): Rutina?

    @Query("SELECT COUNT(*) FROM Rutina WHERE usuario_id = :id")
    suspend fun contarRutinas(id: Int): Int
}