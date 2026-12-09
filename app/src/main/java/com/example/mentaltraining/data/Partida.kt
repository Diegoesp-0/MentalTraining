package com.example.mentaltraining.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "partidas")
data class Partida(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val usuario: String,
    val juego: String,
    val nivel: Int,
    val puntos: Int,
    val detalle: String,
    val dia: Long,
    val fecha: Long
)
