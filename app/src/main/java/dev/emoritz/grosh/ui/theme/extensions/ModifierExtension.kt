package dev.emoritz.grosh.ui.theme.extensions

import androidx.compose.foundation.shape.CornerSize
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.Dp
import dev.emoritz.grosh.ui.theme.dimensions.GroshDimensions

/**
 * Draws the icon button's focus outline outside its measured bounds without changing layout.
 */
fun Modifier.iconButtonFocusRing(
    isVisible: Boolean,
    color: Color,
    cornerSize: CornerSize
): Modifier = focusRing(
    isVisible = isVisible,
    color = color,
    cornerSize = cornerSize,
    gap = GroshDimensions.iconButtonFocusRingGap
)

/**
 * Draws a shared focus outline outside the container without changing its measured bounds.
 */
fun Modifier.focusRing(
    isVisible: Boolean,
    color: Color,
    cornerSize: CornerSize,
    gap: Dp
): Modifier = drawWithContent {
    drawContent()

    if (isVisible) {
        val strokeWidth = GroshDimensions.emphasizedBorderWidth.toPx()
        val outset = gap.toPx() + strokeWidth / 2f

        // Expand the corner radius with the bounds to keep the gap uniform during press morphing.
        val radius = cornerSize.toPx(size, this) + outset
        val ringSize = Size(width = size.width + outset * 2f, height = size.height + outset * 2f)

        drawRoundRect(
            color = color,
            topLeft = Offset(x = -outset, y = -outset),
            size = ringSize,
            cornerRadius = CornerRadius(x = radius, y = radius),
            style = Stroke(width = strokeWidth)
        )
    }
}
