package com.example.rasanusantara.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val LightColors = lightColorScheme(
    primary = Color(0xFFB45309),
    onPrimary = Color.White,
    primaryContainer = Color(0xFFFFDDB8),
    onPrimaryContainer = Color(0xFF3D1E00),
    secondary = Color(0xFF7C4A22),
    onSecondary = Color.White,
    secondaryContainer = Color(0xFFFFDCC4),
    onSecondaryContainer = Color(0xFF2D1607),
    tertiary = Color(0xFF5D6F24),
    onTertiary = Color.White,
    tertiaryContainer = Color(0xFFE1F59A),
    onTertiaryContainer = Color(0xFF1B2100),
    background = Color(0xFFFFF8F1),
    onBackground = Color(0xFF211A15),
    surface = Color(0xFFFFFBF7),
    onSurface = Color(0xFF211A15),
    surfaceVariant = Color(0xFFF2DFD0),
    onSurfaceVariant = Color(0xFF51443A),
    outline = Color(0xFF837469)
)

private val DarkColors = darkColorScheme(
    primary = Color(0xFFFFB86B),
    onPrimary = Color(0xFF5F2E00),
    primaryContainer = Color(0xFF854400),
    onPrimaryContainer = Color(0xFFFFDDB8),
    secondary = Color(0xFFEFBF9D),
    onSecondary = Color(0xFF47290F),
    secondaryContainer = Color(0xFF633F24),
    onSecondaryContainer = Color(0xFFFFDCC4),
    tertiary = Color(0xFFC5D980),
    onTertiary = Color(0xFF303A00),
    tertiaryContainer = Color(0xFF46530E),
    onTertiaryContainer = Color(0xFFE1F59A),
    background = Color(0xFF18120D),
    onBackground = Color(0xFFF1DFD2),
    surface = Color(0xFF211915),
    onSurface = Color(0xFFF1DFD2),
    surfaceVariant = Color(0xFF51443A),
    onSurfaceVariant = Color(0xFFD6C3B5),
    outline = Color(0xFF9F8D80)
)

@Composable
fun RasaNusantaraTheme(
    darkTheme: Boolean,
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColors else LightColors

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography(),
        content = content
    )
}
