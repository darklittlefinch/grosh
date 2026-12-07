package dev.emoritz.grosh.ui.compose.cards

import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import dev.emoritz.grosh.ui.theme.GroshTheme
import dev.emoritz.grosh.ui.theme.shapes.GroshShapes

/**
 * Filled section card with the themed surface color and 28 dp corners.
 */
@Composable
fun CardComponent(
    content: @Composable ColumnScope.() -> Unit,
    modifier: Modifier = Modifier
) {
    val themeColors = GroshTheme.colors
    val colors = CardDefaults.cardColors(
        containerColor = themeColors.cardBackground,
        contentColor = themeColors.primaryText
    )

    Card(
        modifier = modifier,
        shape = GroshShapes.extraLarge,
        colors = colors,
        content = content
    )
}
