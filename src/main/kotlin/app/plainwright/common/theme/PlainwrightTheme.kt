package app.plainwright.common.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.lerp

/** The family colours, the same as on plainwright.app. */
object PlainwrightColors {
    val Ink = Color(0xFF15130F)
    val Paper = Color(0xFFF2EEE6)
    val Card = Color(0xFFFBF9F4)
    val Night = Color(0xFF1B1915)
    val NightCard = Color(0xFF26231E)
    val Spark = Color(0xFFFF5A1F)
}

/**
 * The shared Plainwright look. Every app passes its own colour as [accent], so each app keeps
 * its own character while the family stays recognisable.
 */
@Composable
fun PlainwrightTheme(
    accent: Color,
    onAccent: Color,
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit,
) {
    val colors = if (darkTheme) {
        darkColorScheme(
            primary = accent,
            onPrimary = onAccent,
            secondary = PlainwrightColors.Spark,
            background = PlainwrightColors.Night,
            onBackground = PlainwrightColors.Paper,
            surface = PlainwrightColors.Night,
            onSurface = PlainwrightColors.Paper,
            surfaceContainer = PlainwrightColors.NightCard,
            // Without these, Material fills in its own lilac.
            secondaryContainer = lerp(PlainwrightColors.Night, accent, 0.38f),
            onSecondaryContainer = PlainwrightColors.Paper,
            surfaceVariant = Color(0xFF3A362F),
            onSurfaceVariant = Color(0xFFC9C2B4),
            surfaceContainerLowest = Color(0xFF14120F),
            surfaceContainerLow = Color(0xFF211E19),
            surfaceContainerHigh = Color(0xFF2E2B25),
            surfaceContainerHighest = Color(0xFF38342D),
            surfaceTint = accent,
            outline = Color(0xFF8E8778),
            outlineVariant = Color(0xFF4A453C),
            inverseSurface = PlainwrightColors.Paper,
            inverseOnSurface = PlainwrightColors.Ink,
            inversePrimary = lerp(accent, PlainwrightColors.Ink, 0.45f),
        )
    } else {
        lightColorScheme(
            primary = accent,
            onPrimary = onAccent,
            secondary = PlainwrightColors.Spark,
            background = PlainwrightColors.Paper,
            onBackground = PlainwrightColors.Ink,
            surface = PlainwrightColors.Paper,
            onSurface = PlainwrightColors.Ink,
            surfaceContainer = PlainwrightColors.Card,
            secondaryContainer = lerp(PlainwrightColors.Paper, accent, 0.22f),
            onSecondaryContainer = PlainwrightColors.Ink,
            surfaceVariant = Color(0xFFE2DCCF),
            onSurfaceVariant = Color(0xFF5B554A),
            surfaceContainerLowest = Color.White,
            surfaceContainerLow = Color(0xFFF7F4EC),
            surfaceContainerHigh = Color(0xFFFBF9F4),
            surfaceContainerHighest = Color(0xFFE8E2D6),
            surfaceTint = accent,
            outline = Color(0xFF857E70),
            outlineVariant = Color(0xFFD0C9BA),
            inverseSurface = PlainwrightColors.Night,
            inverseOnSurface = PlainwrightColors.Paper,
            inversePrimary = lerp(accent, PlainwrightColors.Paper, 0.45f),
        )
    }
    MaterialTheme(colorScheme = colors, content = content)
}
