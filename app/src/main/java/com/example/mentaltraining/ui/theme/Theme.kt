package com.example.mentaltraining.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable

private val EsquemaMentalTraining = darkColorScheme(
    primary = Menta,
    onPrimary = TextoOscuro,
    primaryContainer = SuperficieAlta,
    onPrimaryContainer = Crema,
    secondary = MentaLogo,
    onSecondary = TextoOscuro,
    secondaryContainer = Superficie,
    onSecondaryContainer = Crema,
    tertiary = Ambar,
    background = Fondo,
    onBackground = Crema,
    surface = Fondo,
    onSurface = Crema,
    surfaceVariant = Superficie,
    onSurfaceVariant = TextoSuave,
    surfaceContainerLowest = FondoProfundo,
    surfaceContainerLow = Superficie,
    surfaceContainer = Superficie,
    surfaceContainerHigh = Superficie,
    surfaceContainerHighest = Superficie,
    outline = MentaLogo,
    outlineVariant = Borde,
    error = Coral,
    errorContainer = Coral,
    onErrorContainer = TextoOscuro
)

@Composable
fun MentalTrainingTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = EsquemaMentalTraining,
        typography = Typography,
        content = content
    )
}
