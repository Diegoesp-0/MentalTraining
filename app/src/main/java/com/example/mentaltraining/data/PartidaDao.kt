package com.example.mentaltraining.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface PartidaDao {
    @Query("SELECT * FROM partidas ORDER BY fecha DESC")
    fun obtenerTodas(): Flow<List<Partida>>

    @Insert
    suspend fun insertar(partida: Partida)

    @Query("DELETE FROM partidas WHERE usuario = :usuario")
    suspend fun borrarTodas(usuario: String)
}
