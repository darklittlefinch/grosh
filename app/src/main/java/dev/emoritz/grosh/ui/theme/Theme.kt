package dev.emoritz.grosh.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.remember
import androidx.compose.runtime.staticCompositionLocalOf
import dev.emoritz.grosh.ui.theme.colors.DarkColors
import dev.emoritz.grosh.ui.theme.colors.GroshColors
import dev.emoritz.grosh.ui.theme.colors.LightColors
import dev.emoritz.grosh.ui.theme.extensions.createMaterialColorScheme
import dev.emoritz.grosh.ui.theme.shapes.Shapes
import dev.emoritz.grosh.ui.theme.typography.Typography

private val LocalGroshColors = staticCompositionLocalOf<GroshColors> {
    error("GroshTheme must provide colors.")
}

/**
 * Access point for the current Grosh palette without exposed theme selection.
 */
object GroshTheme {

    val colors: GroshColors
        @Composable
        @ReadOnlyComposable
        get() = LocalGroshColors.current
}

/**
 * Theme wrapper with a shared light or dark palette for Grosh and Material components.
 */
@Composable
fun GroshTheme(
    content: @Composable () -> Unit,
    darkTheme: Boolean = isSystemInDarkTheme()
) {
    val colors = if (darkTheme) DarkColors else LightColors
    val colorScheme = remember(colors) { colors.createMaterialColorScheme() }

    CompositionLocalProvider(LocalGroshColors provides colors) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = Typography,
            shapes = Shapes,
            content = content
        )
    }
}