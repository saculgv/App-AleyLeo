package com.example.myapplication.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val ColoresArtesania = lightColorScheme(
    primary = Terracota,
    onPrimary = Color.White,
    primaryContainer = TerracotaClaro,
    onPrimaryContainer = TextoOscuro,

    secondary = Cafe,
    onSecondary = Color.White,
    secondaryContainer = ArenaOscuro,
    onSecondaryContainer = TextoOscuro,

    tertiary = Oliva,
    onTertiary = Color.White,

    background = Crema,
    onBackground = TextoOscuro,
    surface = Crema,
    onSurface = TextoOscuro,
    surfaceVariant = Arena,
    onSurfaceVariant = TextoSuave,
    outline = Borde,

    surfaceContainerLowest = CremaClaro,
    surfaceContainerLow = CremaClaro,
    surfaceContainer = Arena,
    surfaceContainerHigh = Arena,
    surfaceContainerHighest = Arena
)

@Composable
fun MyApplicationTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = ColoresArtesania,
        typography = Typography,
        content = content
    )
}
