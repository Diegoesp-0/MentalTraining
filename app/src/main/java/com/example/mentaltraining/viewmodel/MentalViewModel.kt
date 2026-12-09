package com.example.mentaltraining.viewmodel

import android.app.Application
import android.graphics.Bitmap
import android.net.Uri
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import androidx.room.Room
import com.example.mentaltraining.data.AppDatabase
import com.example.mentaltraining.data.ArchivoFoto
import com.example.mentaltraining.data.Partida
import com.example.mentaltraining.data.PreferencesManager
import com.example.mentaltraining.data.Usuario
import com.example.mentaltraining.data.calcularMejorRacha
import com.example.mentaltraining.data.calcularRacha
import com.example.mentaltraining.data.cifrarPassword
import com.example.mentaltraining.data.hoy
import com.example.mentaltraining.model.Juego
import kotlinx.coroutines.launch

const val INVITADO = "invitado"

data class Resultado(
    val juego: Juego,
    val nivel: Int,
    val puntos: Int,
    val detalle: String,
    val esRecord: Boolean
)

class MentalViewModel(application: Application) : AndroidViewModel(application) {
    private val database = Room.databaseBuilder(application, AppDatabase::class.java, "mental_training.db")
        .fallbackToDestructiveMigration(true)
        .build()
    private val usuarioDao = database.usuarioDao()
    private val partidaDao = database.partidaDao()
    private val preferences = PreferencesManager(application)

    var sesionIniciada by mutableStateOf(preferences.getSesion())
        private set
    var email by mutableStateOf(preferences.getEmail())
        private set
    var nombre by mutableStateOf(preferences.getNombre())
        private set
    var foto by mutableStateOf(preferences.getFoto(email))
        private set
    var ultimoResultado by mutableStateOf<Resultado?>(null)
        private set
    private var todasLasPartidas by mutableStateOf(emptyList<Partida>())

    init {
        viewModelScope.launch {
            partidaDao.obtenerTodas().collect { lista -> todasLasPartidas = lista }
        }
    }

    val esInvitado: Boolean
        get() = email == INVITADO

    val partidas: List<Partida>
        get() = todasLasPartidas.filter { it.usuario == email }

    private val diasJugados: Set<Long>
        get() = partidas.map { it.dia }.toSet()

    val racha: Int
        get() = calcularRacha(diasJugados, hoy())

    val mejorRacha: Int
        get() = calcularMejorRacha(diasJugados)

    val jugoHoy: Boolean
        get() = hoy() in diasJugados

    val puntosTotales: Int
        get() = partidas.sumOf { it.puntos }

    fun record(juego: Juego): Int? {
        return partidas.filter { it.juego == juego.name }.maxOfOrNull { it.puntos }
    }

    fun iniciarSesion(email: String, password: String, onExito: () -> Unit, onError: (String) -> Unit) {
        viewModelScope.launch {
            val usuario = usuarioDao.buscarPorEmail(email.trim().lowercase())
            if (usuario == null || usuario.password != cifrarPassword(password)) {
                onError("Email o contraseña incorrectos.")
            } else {
                entrar(usuario.email, usuario.nombre)
                onExito()
            }
        }
    }

    fun crearCuenta(
        nombre: String,
        email: String,
        password: String,
        pregunta: String,
        respuesta: String,
        onExito: () -> Unit,
        onError: (String) -> Unit
    ) {
        val emailLimpio = email.trim().lowercase()
        viewModelScope.launch {
            if (usuarioDao.buscarPorEmail(emailLimpio) != null) {
                onError("Ya existe una cuenta con ese email.")
            } else {
                usuarioDao.insertar(
                    Usuario(
                        nombre = nombre.trim(),
                        email = emailLimpio,
                        password = cifrarPassword(password),
                        pregunta = pregunta,
                        respuesta = cifrarPassword(respuesta.trim().lowercase())
                    )
                )
                entrar(emailLimpio, nombre.trim())
                onExito()
            }
        }
    }

    fun buscarPregunta(email: String, onEncontrada: (String) -> Unit, onError: (String) -> Unit) {
        viewModelScope.launch {
            val usuario = usuarioDao.buscarPorEmail(email.trim().lowercase())
            if (usuario == null) {
                onError("No existe una cuenta con ese email.")
            } else {
                onEncontrada(usuario.pregunta)
            }
        }
    }

    fun cambiarPassword(
        email: String,
        respuesta: String,
        nuevaPassword: String,
        onExito: () -> Unit,
        onError: (String) -> Unit
    ) {
        val emailLimpio = email.trim().lowercase()
        viewModelScope.launch {
            val usuario = usuarioDao.buscarPorEmail(emailLimpio)
            if (usuario == null || usuario.respuesta != cifrarPassword(respuesta.trim().lowercase())) {
                onError("La respuesta no es correcta.")
            } else {
                usuarioDao.actualizarPassword(emailLimpio, cifrarPassword(nuevaPassword))
                onExito()
            }
        }
    }

    fun entrarComoInvitado() {
        entrar(INVITADO, "Invitado")
    }

    private fun entrar(email: String, nombre: String) {
        preferences.guardarSesion(email, nombre)
        this.email = email
        this.nombre = nombre
        foto = preferences.getFoto(email)
        sesionIniciada = true
    }

    fun cerrarSesion() {
        preferences.cerrarSesion()
        sesionIniciada = false
    }

    fun guardarFotoDeCamara(bitmap: Bitmap) {
        cambiarFoto(ArchivoFoto.guardarBitmap(getApplication(), bitmap))
    }

    fun guardarFotoDeGaleria(uri: Uri) {
        cambiarFoto(ArchivoFoto.copiarDesdeGaleria(getApplication(), uri))
    }

    private fun cambiarFoto(nuevaRuta: String) {
        ArchivoFoto.borrar(foto)
        preferences.guardarFoto(email, nuevaRuta)
        foto = nuevaRuta
    }

    fun guardarPartida(juego: Juego, nivel: Int, puntos: Int, detalle: String) {
        val esRecord = puntos > (record(juego) ?: 0)
        ultimoResultado = Resultado(juego, nivel, puntos, detalle, esRecord)
        viewModelScope.launch {
            partidaDao.insertar(
                Partida(
                    usuario = email,
                    juego = juego.name,
                    nivel = nivel,
                    puntos = puntos,
                    detalle = detalle,
                    dia = hoy(),
                    fecha = System.currentTimeMillis()
                )
            )
        }
    }

    fun borrarHistorial() {
        viewModelScope.launch {
            partidaDao.borrarTodas(email)
        }
    }

    override fun onCleared() {
        database.close()
    }
}
