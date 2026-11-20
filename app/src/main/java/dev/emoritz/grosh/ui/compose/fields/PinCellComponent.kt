package dev.emoritz.grosh.ui.compose.fields

import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.snap
import androidx.compose.animation.core.spring
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import dev.emoritz.grosh.ui.theme.dimensions.GroshDimensions
import dev.emoritz.grosh.ui.theme.shapes.GroshShapes

private const val PIN_DOT_SCALE_ANIMATION_LABEL = "PIN dot scale"

/**
 * Square outlined PIN cell with a masked dot and caller-owned focus, error, and enabled states.
 * Visual focus belongs to the containing input; this cell is not a separate focus target.
 * Only [isFilled] is needed for masking, so the cell never receives the actual PIN digit.
 */
@Composable
fun PinCellComponent(
    isFilled: Boolean,
    modifier: Modifier = Modifier,
    isFocused: Boolean = false,
    hasError: Boolean = false,
    isEnabled: Boolean = true
) {
    val colors = OutlinedTextFieldDefaults.colors()
    val borderColor = when {
        isEnabled.not() -> colors.disabledIndicatorColor
        hasError -> colors.errorIndicatorColor
        isFocused -> colors.focusedIndicatorColor
        else -> colors.unfocusedIndicatorColor
    }
    val dotColor = when {
        isEnabled.not() -> colors.disabledTextColor
        hasError -> colors.errorTextColor
        else -> colors.unfocusedTextColor
    }
    val borderWidth = if (isEnabled && (isFocused || hasError)) {
        GroshDimensions.emphasizedBorderWidth
    } else {
        GroshDimensions.borderWidth
    }

    val dotScale by animateFloatAsState(
        targetValue = if (isFilled) 1f else 0f,
        animationSpec = if (isFilled) {
            spring(
                dampingRatio = Spring.DampingRatioLowBouncy,
                stiffness = Spring.StiffnessMedium
            )
        } else {
            snap()
        },
        label = PIN_DOT_SCALE_ANIMATION_LABEL
    )

    Box(
        modifier = modifier
            .size(GroshDimensions.controlMinHeight)
            .border(width = borderWidth, color = borderColor, shape = GroshShapes.medium),
        contentAlignment = Alignment.Center
    ) {
        Box(
            modifier = Modifier
                .size(GroshDimensions.pinDotSize)
                .graphicsLayer {
                    val scale = dotScale.coerceAtLeast(0f)
                    scaleX = scale
                    scaleY = scale
                    alpha = scale.coerceAtMost(1f)
                }
                .background(color = dotColor, shape = GroshShapes.full)
        )
    }
}
