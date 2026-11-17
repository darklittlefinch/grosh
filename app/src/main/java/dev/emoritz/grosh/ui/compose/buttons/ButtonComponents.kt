package dev.emoritz.grosh.ui.compose.buttons

import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.sizeIn
import androidx.compose.foundation.shape.CornerSize
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.Dp
import dev.emoritz.grosh.ui.theme.GroshTheme
import dev.emoritz.grosh.ui.theme.dimensions.GroshDimensions
import dev.emoritz.grosh.ui.theme.shapes.GroshShapes

private const val BUTTON_PRESS_PROGRESS_ANIMATION_LABEL = "Button press progress"

/**
 * Filled accent button for the screen's primary action.
 */
@Composable
fun PrimaryButtonComponent(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    isEnabled: Boolean = true,
    minHeight: Dp = GroshDimensions.controlMinHeight,
    interactionSource: MutableInteractionSource? = null
) {
    val colors = ButtonDefaults.buttonColors()

    ButtonComponent(
        text = text,
        colors = colors,
        modifier = modifier,
        isEnabled = isEnabled,
        minHeight = minHeight,
        interactionSource = interactionSource,
        onClick = onClick
    )
}

/**
 * Tonal button for secondary actions.
 */
@Composable
fun TonalButtonComponent(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    isEnabled: Boolean = true,
    minHeight: Dp = GroshDimensions.minimumTouchTargetSize,
    interactionSource: MutableInteractionSource? = null
) {
    val themeColors = GroshTheme.colors
    val colors = ButtonDefaults.filledTonalButtonColors(
        containerColor = themeColors.accentBackground,
        contentColor = themeColors.textOnAccentBackground
    )

    ButtonComponent(
        text = text,
        colors = colors,
        modifier = modifier,
        isEnabled = isEnabled,
        minHeight = minHeight,
        interactionSource = interactionSource,
        onClick = onClick
    )
}

/**
 * Accent text button without a filled background.
 */
@Composable
fun TextButtonComponent(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    isEnabled: Boolean = true,
    minHeight: Dp = GroshDimensions.minimumTouchTargetSize,
    interactionSource: MutableInteractionSource? = null
) {
    val colors = ButtonDefaults.textButtonColors()

    ButtonComponent(
        text = text,
        colors = colors,
        modifier = modifier,
        isEnabled = isEnabled,
        minHeight = minHeight,
        contentPadding = ButtonDefaults.TextButtonContentPadding,
        interactionSource = interactionSource,
        onClick = onClick
    )
}

/**
 * Text button for a destructive action.
 */
@Composable
fun DestructiveTextButtonComponent(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    isEnabled: Boolean = true,
    minHeight: Dp = GroshDimensions.minimumTouchTargetSize,
    interactionSource: MutableInteractionSource? = null
) {
    val themeColors = GroshTheme.colors
    val colors = ButtonDefaults.textButtonColors(contentColor = themeColors.error)

    ButtonComponent(
        text = text,
        colors = colors,
        modifier = modifier,
        isEnabled = isEnabled,
        minHeight = minHeight,
        contentPadding = ButtonDefaults.TextButtonContentPadding,
        interactionSource = interactionSource,
        onClick = onClick
    )
}

/**
 * Filled error button for the final confirmation of a destructive action.
 */
@Composable
fun DestructiveButtonComponent(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    isEnabled: Boolean = true,
    minHeight: Dp = GroshDimensions.minimumTouchTargetSize,
    interactionSource: MutableInteractionSource? = null
) {
    val themeColors = GroshTheme.colors
    val colors = ButtonDefaults.buttonColors(
        containerColor = themeColors.error,
        contentColor = themeColors.textOnError
    )

    ButtonComponent(
        text = text,
        colors = colors,
        modifier = modifier,
        isEnabled = isEnabled,
        minHeight = minHeight,
        interactionSource = interactionSource,
        onClick = onClick
    )
}

/**
 * Shared Material button foundation with morphing corners and haptic feedback.
 */
@Composable
private fun ButtonComponent(
    text: String,
    colors: ButtonColors,
    isEnabled: Boolean,
    minHeight: Dp,
    interactionSource: MutableInteractionSource?,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    contentPadding: PaddingValues = ButtonDefaults.ContentPadding
) {
    val buttonInteractionSource = interactionSource ?: remember { MutableInteractionSource() }
    val isPressed by buttonInteractionSource.collectIsPressedAsState()
    val pressProgress by animateFloatAsState(
        targetValue = if (isEnabled && isPressed) 1f else 0f,
        animationSpec = spring(
            dampingRatio = Spring.DampingRatioLowBouncy,
            stiffness = Spring.StiffnessMedium
        ),
        label = BUTTON_PRESS_PROGRESS_ANIMATION_LABEL
    )
    val shape = remember(pressProgress) {
        RoundedCornerShape(createButtonCornerSize(pressProgress))
    }
    val hapticFeedback = LocalHapticFeedback.current
    val textStyle = MaterialTheme.typography.labelLarge
    val buttonMinHeight = minHeight.coerceAtLeast(GroshDimensions.minimumTouchTargetSize)

    Button(
        onClick = {
            hapticFeedback.performHapticFeedback(HapticFeedbackType.VirtualKey)
            onClick()
        },
        modifier = modifier.sizeIn(
            minWidth = GroshDimensions.minimumTouchTargetSize,
            minHeight = buttonMinHeight
        ),
        enabled = isEnabled,
        shape = shape,
        colors = colors,
        elevation = null,
        contentPadding = contentPadding,
        interactionSource = buttonInteractionSource
    ) {
        Text(text = text, textAlign = TextAlign.Center, style = textStyle)
    }
}

private fun createButtonCornerSize(pressProgress: Float): CornerSize = object : CornerSize {
    override fun toPx(shapeSize: Size, density: Density): Float {
        val fullRadius = GroshShapes.full.topStart.toPx(shapeSize, density)
        val pressedRadius = GroshShapes.large.topStart.toPx(shapeSize, density)
        val progress = pressProgress.coerceIn(0f, 1f)

        return fullRadius + (pressedRadius - fullRadius) * progress
    }
}
