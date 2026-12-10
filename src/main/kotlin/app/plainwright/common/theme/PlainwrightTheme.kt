package app.plainwright.common.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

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
        )
    }
    MaterialTheme(colorScheme = colors, content = content)
}
