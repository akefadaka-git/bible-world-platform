package et.bibleworld.app.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle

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

// Raise the baseline slightly for comfortable reading while retaining Android's
// native fontScale multiplier. Compose already applies system accessibility
// scaling to sp units; multiplying fontScale here would scale text twice.
private const val READABILITY_SCALE = 1.12f

private fun TextStyle.withReadableBaseline(): TextStyle = copy(
    fontSize = fontSize * READABILITY_SCALE,
    lineHeight = lineHeight * READABILITY_SCALE
)

private fun readableTypography(base: Typography = Typography()): Typography = base.copy(
    displayLarge = base.displayLarge.withReadableBaseline(),
    displayMedium = base.displayMedium.withReadableBaseline(),
    displaySmall = base.displaySmall.withReadableBaseline(),
    headlineLarge = base.headlineLarge.withReadableBaseline(),
    headlineMedium = base.headlineMedium.withReadableBaseline(),
    headlineSmall = base.headlineSmall.withReadableBaseline(),
    titleLarge = base.titleLarge.withReadableBaseline(),
    titleMedium = base.titleMedium.withReadableBaseline(),
    titleSmall = base.titleSmall.withReadableBaseline(),
    bodyLarge = base.bodyLarge.withReadableBaseline(),
    bodyMedium = base.bodyMedium.withReadableBaseline(),
    bodySmall = base.bodySmall.withReadableBaseline(),
    labelLarge = base.labelLarge.withReadableBaseline(),
    labelMedium = base.labelMedium.withReadableBaseline(),
    labelSmall = base.labelSmall.withReadableBaseline()
)

@Composable
fun BibleWorldTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = if (darkTheme) DarkColors else LightColors,
        typography = readableTypography(),
        content = content
    )
}
