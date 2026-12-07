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
import androidx.compose.ui.unit.DpSize
import dev.emoritz.grosh.ui.theme.dimensions.GroshDimensions

/**
 * Draws the icon button's focus outline outside its measured bounds without changing layout.
 */
fun Modifier.iconButtonFocusRing(
    isVisible: Boolean,
    color: Color,
    cornerSize: CornerSize,
    gap: Dp = GroshDimensions.iconButtonFocusRingGap
): Modifier = focusRing(
    isVisible = isVisible,
    color = color,
    cornerSize = cornerSize,
    gap = gap
)

/**
 * Draws a focus outline around the container or a smaller centered control inside its touch target.
 */
fun Modifier.focusRing(
    isVisible: Boolean,
    color: Color,
    cornerSize: CornerSize,
    gap: Dp,
    controlSize: DpSize? = null
): Modifier = drawWithContent {
    drawContent()

    if (isVisible) {
        val strokeWidth = GroshDimensions.emphasizedBorderWidth.toPx()
        val outset = gap.toPx() + strokeWidth / 2f

        // Expand the corner radius with the bounds to keep the gap uniform during press morphing.
        val bounds = controlSize?.toSize() ?: size
        val radius = cornerSize.toPx(bounds, this) + outset
        val ringSize = Size(
            width = bounds.width + outset * 2f,
            height = bounds.height + outset * 2f
        )

        drawRoundRect(
            color = color,
            topLeft = Offset(center.x - ringSize.width / 2f, center.y - ringSize.height / 2f),
            size = ringSize,
            cornerRadius = CornerRadius(x = radius, y = radius),
            style = Stroke(width = strokeWidth)
        )
    }
}
