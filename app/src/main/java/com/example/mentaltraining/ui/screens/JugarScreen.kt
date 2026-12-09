package com.example.mentaltraining.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import com.example.mentaltraining.juegos.CalculoScreen
import com.example.mentaltraining.juegos.ColoresScreen
import com.example.mentaltraining.juegos.EnOrdenScreen
import com.example.mentaltraining.juegos.PalabrasScreen
import com.example.mentaltraining.juegos.ParejasScreen
import com.example.mentaltraining.juegos.SecuenciaScreen
import com.example.mentaltraining.juegos.SudokuScreen
import com.example.mentaltraining.model.Juego
import com.example.mentaltraining.model.niveles

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun JugarScreen(
    juego: Juego,
    nivel: Int,
    onTerminar: (puntos: Int, detalle: String) -> Unit,
    onSalir: () -> Unit
) {
    var mostrarDialogo by remember { mutableStateOf(false) }
    BackHandler { mostrarDialogo = true }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("${juego.titulo} · ${niveles[nivel]}") },
                navigationIcon = {
                    IconButton(onClick = { mostrarDialogo = true }) {
                        Icon(imageVector = Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Salir")
                    }
                }
            )
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            when (juego) {
                Juego.SUDOKU -> SudokuScreen(nivel, onTerminar)
                Juego.PAREJAS -> ParejasScreen(nivel, onTerminar)
                Juego.SECUENCIA -> SecuenciaScreen(nivel, onTerminar)
                Juego.CALCULO -> CalculoScreen(nivel, onTerminar)
                Juego.COLORES -> ColoresScreen(nivel, onTerminar)
                Juego.PALABRAS -> PalabrasScreen(nivel, onTerminar)
                Juego.EN_ORDEN -> EnOrdenScreen(nivel, onTerminar)
            }
        }
    }

    if (mostrarDialogo) {
        AlertDialog(
            onDismissRequest = { mostrarDialogo = false },
            title = { Text("¿Salir del juego?") },
            text = { Text("Esta partida no se guardará.") },
            confirmButton = {
                TextButton(onClick = { mostrarDialogo = false }) { Text("Seguir jugando") }
            },
            dismissButton = {
                TextButton(onClick = onSalir) { Text("Salir") }
            }
        )
    }
}
