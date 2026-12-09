package com.example.mentaltraining.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query

@Dao
interface UsuarioDao {
    @Query("SELECT * FROM usuarios WHERE email = :email LIMIT 1")
    suspend fun buscarPorEmail(email: String): Usuario?

    @Insert
    suspend fun insertar(usuario: Usuario)

    @Query("UPDATE usuarios SET password = :password WHERE email = :email")
    suspend fun actualizarPassword(email: String, password: String)
}
