package et.bibleworld.app.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.material3.Typography
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val LightColors = lightColorScheme(
    primary = WorldIndigo,
    onPrimary = SurfaceWhite,
    secondary = WorldTeal,
    onSecondary = SurfaceWhite,
    tertiary = WorldGold,
    onTertiary = DeepInk,
    background = WarmCanvas,
    onBackground = DeepInk,
    surface = SurfaceWhite,
    onSurface = DeepInk,
    surfaceVariant = Color(0xFFF0EBE2),
    onSurfaceVariant = MutedInk
)

private val DarkColors = darkColorScheme(
    primary = WorldIndigoLight,
    onPrimary = NightBackground,
    secondary = WorldTealLight,
    onSecondary = NightBackground,
    tertiary = WorldGold,
    onTertiary = DeepInk,
    background = NightBackground,
    onBackground = Color(0xFFF7F2E8),
    surface = NightSurface,
    onSurface = Color(0xFFF7F2E8),
    surfaceVariant = Color(0xFF29374D),
    onSurfaceVariant = Color(0xFFC2CCDA)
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
