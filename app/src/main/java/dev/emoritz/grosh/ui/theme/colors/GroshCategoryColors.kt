package dev.emoritz.grosh.ui.theme.colors

import androidx.compose.runtime.Immutable
import androidx.compose.ui.graphics.Color

/**
 * Color group for a chart segment, legend, and opaque category icon.
 */
@Immutable
data class GroshCategoryColors(
    val chartSegment: Color,
    val iconBackground: Color,
    val icon: Color
)
