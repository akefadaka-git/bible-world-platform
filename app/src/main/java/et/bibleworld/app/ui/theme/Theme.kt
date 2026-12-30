package et.bibleworld.app.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.material3.Typography
import androidx.compose.runtime.Composable

private val LightColors = lightColorScheme(
    primary = ArnaGreen,
    onPrimary = WarmPaper,
    secondary = ArnaGold,
    background = WarmPaper,
    surface = WarmPaper,
    onSurface = DeepInk
)

private val DarkColors = darkColorScheme(
    primary = ArnaGreenLight,
    onPrimary = ForestNight,
    secondary = ArnaGold,
    background = ForestNight,
    surface = DeepInk,
    onSurface = WarmPaper
)

@Composable
fun BibleWorldTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = if (darkTheme) DarkColors else LightColors,
        typography = Typography(),
        content = content
    )
}
