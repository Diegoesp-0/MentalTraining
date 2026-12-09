package com.example.mentaltraining.data

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(entities = [Usuario::class, Partida::class], version = 2)
abstract class AppDatabase : RoomDatabase() {
    abstract fun usuarioDao(): UsuarioDao
    abstract fun partidaDao(): PartidaDao
}
