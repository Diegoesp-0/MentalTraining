package com.example.mentaltraining.juegos

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.delay

@Composable
fun AlTerminar(terminado: Boolean, accion: () -> Unit) {
    LaunchedEffect(terminado) {
        if (terminado) {
            delay(800)
            accion()
        }
    }
}

@Composable
fun Cuadricula(
    columnas: Int,
    filas: Int,
    modifier: Modifier = Modifier,
    celda: @Composable (indice: Int, modifier: Modifier) -> Unit
) {
    Column(
        modifier
            .fillMaxWidth()
            .aspectRatio(columnas / filas.toFloat())
    ) {
        for (fila in 0 until filas) {
            Row(Modifier.weight(1f)) {
                for (columna in 0 until columnas) {
                    celda(fila * columnas + columna, Modifier.weight(1f).fillMaxHeight())
                }
            }
        }
    }
}

@Composable
fun OpcionesDeRespuesta(
    opciones: List<String>,
    correcta: String,
    elegida: String?,
    onElegir: (String) -> Unit
) {
    opciones.chunked(2).forEach { fila ->
        Row(
            Modifier
                .fillMaxWidth()
                .padding(vertical = 6.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            fila.forEach { opcion ->
                BotonRespuesta(
                    texto = opcion,
                    marcarCorrecta = elegida != null && opcion == correcta,
                    marcarError = opcion == elegida && opcion != correcta,
                    modifier = Modifier.weight(1f),
                    onClick = { if (elegida == null) onElegir(opcion) }
                )
            }
        }
    }
    if (elegida != null) {
        val acerto = elegida == correcta
        Spacer(Modifier.height(16.dp))
        Text(
            if (acerto) "Correcto" else "Incorrecto, era $correcta",
            style = MaterialTheme.typography.titleMedium,
            color = if (acerto) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.error
        )
    }
}

@Composable
private fun BotonRespuesta(
    texto: String,
    marcarCorrecta: Boolean,
    marcarError: Boolean,
    modifier: Modifier,
    onClick: () -> Unit
) {
    val colores = when {
        marcarCorrecta -> ButtonDefaults.buttonColors(
            containerColor = MaterialTheme.colorScheme.primaryContainer,
            contentColor = MaterialTheme.colorScheme.onPrimaryContainer
        )
        marcarError -> ButtonDefaults.buttonColors(
            containerColor = MaterialTheme.colorScheme.errorContainer,
            contentColor = MaterialTheme.colorScheme.onErrorContainer
        )
        else -> ButtonDefaults.buttonColors()
    }
    Button(onClick = onClick, colors = colores, modifier = modifier.height(60.dp)) {
        if (marcarCorrecta) Icon(Icons.Filled.Check, contentDescription = "Correcta", modifier = Modifier.size(20.dp))
        if (marcarError) Icon(Icons.Filled.Close, contentDescription = "Incorrecta", modifier = Modifier.size(20.dp))
        if (marcarCorrecta || marcarError) Spacer(Modifier.width(6.dp))
        Text(texto, style = MaterialTheme.typography.titleLarge)
    }
}
