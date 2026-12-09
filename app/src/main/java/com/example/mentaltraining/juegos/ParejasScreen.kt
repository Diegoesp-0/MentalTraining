package com.example.mentaltraining.juegos

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Anchor
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.Cake
import androidx.compose.material.icons.filled.Cloud
import androidx.compose.material.icons.filled.DirectionsCar
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.LocalFlorist
import androidx.compose.material.icons.filled.MusicNote
import androidx.compose.material.icons.filled.Pets
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.WbSunny
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.delay

private val Dibujos = listOf(
    Icons.Filled.Favorite,
    Icons.Filled.Star,
    Icons.Filled.Home,
    Icons.Filled.Pets,
    Icons.Filled.MusicNote,
    Icons.Filled.WbSunny,
    Icons.Filled.LocalFlorist,
    Icons.Filled.DirectionsCar,
    Icons.Filled.Cake,
    Icons.Filled.Anchor,
    Icons.Filled.Bolt,
    Icons.Filled.Cloud
)

private fun crearCartas(parejas: Int): List<ImageVector> {
    val elegidos = Dibujos.shuffled().take(parejas)
    return (elegidos + elegidos).shuffled()
}

@Composable
fun ParejasScreen(nivel: Int, onTerminar: (puntos: Int, detalle: String) -> Unit) {
    val parejas = listOf(4, 6, 8)[nivel]
    val cartas = remember { crearCartas(parejas) }
    val descubiertas = remember { mutableStateListOf<Int>() }
    val volteadas = remember { mutableStateListOf<Int>() }
    var intentos by remember { mutableIntStateOf(0) }

    LaunchedEffect(volteadas.size) {
        if (volteadas.size == 2) {
            if (cartas[volteadas[0]] == cartas[volteadas[1]]) {
                descubiertas.addAll(volteadas)
            } else {
                delay(800)
            }
            volteadas.clear()
        }
    }

    AlTerminar(descubiertas.size == cartas.size) {
        val puntos = (listOf(40, 70, 100)[nivel] - 3 * (intentos - parejas)).coerceAtLeast(10)
        onTerminar(puntos, "$parejas parejas en $intentos intentos")
    }

    fun voltear(i: Int) {
        if (volteadas.size == 2 || i in volteadas || i in descubiertas) return
        volteadas.add(i)
        if (volteadas.size == 2) intentos++
    }

    Column(
        Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Intentos: $intentos", style = MaterialTheme.typography.titleMedium)
        Text("Parejas: ${descubiertas.size / 2} de $parejas")
        Spacer(Modifier.height(16.dp))
        Cuadricula(columnas = 4, filas = parejas / 2) { i, modifier ->
            Carta(
                dibujo = cartas[i],
                visible = i in descubiertas || i in volteadas,
                modifier = modifier,
                onClick = { voltear(i) }
            )
        }
    }
}

@Composable
private fun Carta(dibujo: ImageVector, visible: Boolean, modifier: Modifier, onClick: () -> Unit) {
    val colores = MaterialTheme.colorScheme
    Button(
        onClick = onClick,
        shape = MaterialTheme.shapes.medium,
        contentPadding = PaddingValues(0.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = if (visible) colores.primaryContainer else colores.primary,
            contentColor = if (visible) colores.onPrimaryContainer else colores.onPrimary
        ),
        modifier = modifier.padding(4.dp)
    ) {
        if (visible) {
            Icon(dibujo, contentDescription = null, modifier = Modifier.size(36.dp))
        } else {
            Text("?", style = MaterialTheme.typography.headlineMedium)
        }
    }
}
