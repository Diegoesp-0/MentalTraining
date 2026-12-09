package com.example.mentaltraining.data

import android.content.Context
import android.content.SharedPreferences

class PreferencesManager(context: Context) {
    private val sharedPreferences: SharedPreferences =
        context.getSharedPreferences("MentalTrainingPreferences", Context.MODE_PRIVATE)

    companion object {
        const val KEY_SESION = "key_sesion"
        const val KEY_EMAIL = "key_email"
        const val KEY_NOMBRE = "key_nombre"
        const val KEY_FOTO = "key_foto_"
    }

    fun guardarSesion(email: String, nombre: String) {
        val editor = sharedPreferences.edit()
        editor.putBoolean(KEY_SESION, true)
        editor.putString(KEY_EMAIL, email)
        editor.putString(KEY_NOMBRE, nombre)
        editor.apply()
    }

    fun cerrarSesion() {
        sharedPreferences.edit().putBoolean(KEY_SESION, false).apply()
    }

    fun guardarFoto(email: String, ruta: String) {
        sharedPreferences.edit().putString(KEY_FOTO + email, ruta).apply()
    }

    fun getSesion(): Boolean {
        return sharedPreferences.getBoolean(KEY_SESION, false)
    }

    fun getEmail(): String {
        return sharedPreferences.getString(KEY_EMAIL, "") ?: ""
    }

    fun getNombre(): String {
        return sharedPreferences.getString(KEY_NOMBRE, "") ?: ""
    }

    fun getFoto(email: String): String {
        return sharedPreferences.getString(KEY_FOTO + email, "") ?: ""
    }
}
