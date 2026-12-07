package dev.emoritz.grosh.ui.compose.buttons

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.border
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsFocusedAsState
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.sizeIn
import androidx.compose.foundation.shape.CornerSize
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonColors
import androidx.compose.material3.LocalRippleConfiguration
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.compositeOver
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.Dp
import dev.emoritz.grosh.ui.theme.GroshTheme
import dev.emoritz.grosh.ui.theme.colors.GroshColors
import dev.emoritz.grosh.ui.theme.dimensions.GroshDimensions
import dev.emoritz.grosh.ui.theme.extensions.iconButtonFocusRing
import dev.emoritz.grosh.ui.theme.shapes.GroshShapes

private const val BUTTON_PRESS_PROGRESS_ANIMATION_LABEL = "Button press progress"
private const val ICON_BUTTON_CONTAINER_COLOR_ANIMATION_LABEL = "Icon button container color"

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
 * Circular icon button for toolbar, filter, and clear actions.
 * The caller supplies a filled [selectedIcon] for a selected state.
 */
@Composable
fun IconButtonComponent(
    icon: Painter,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    isEnabled: Boolean = true,
    isSelected: Boolean = false,
    selectedIcon: Painter = icon,
    interactionSource: MutableInteractionSource? = null
) {
    val hapticFeedback = LocalHapticFeedback.current
    val buttonInteractionSource = interactionSource ?: remember { MutableInteractionSource() }
    val isPressed by buttonInteractionSource.collectIsPressedAsState()
    val isFocused by buttonInteractionSource.collectIsFocusedAsState()
    val hasActivePress = isEnabled && isPressed

    val themeColors = GroshTheme.colors
    val colors = createIconButtonColors(
        themeColors = themeColors,
        isSelected = isSelected,
        isPressed = hasActivePress
    )
    val painter = if (isSelected) selectedIcon else icon

    // Animate press feedback only; selection and theme changes keep icon/container contrast intact.
    val containerColor by key(isSelected, isEnabled, themeColors) {
        animateColorAsState(
            targetValue = colors.containerColor,
            animationSpec = tween(),
            label = ICON_BUTTON_CONTAINER_COLOR_ANIMATION_LABEL
        )
    }
    val animatedColors = colors.copy(containerColor = containerColor)

    val pressProgress by animateFloatAsState(
        targetValue = if (hasActivePress) 1f else 0f,
        animationSpec = spring(
            dampingRatio = Spring.DampingRatioLowBouncy,
            stiffness = Spring.StiffnessMedium
        ),
        label = BUTTON_PRESS_PROGRESS_ANIMATION_LABEL
    )
    val cornerSize = remember(pressProgress, isEnabled) {
        createButtonCornerSize(if (isEnabled) pressProgress else 0f)
    }
    val shape = remember(cornerSize) {
        RoundedCornerShape(cornerSize)
    }

    val borderColor = if (isEnabled) colors.contentColor else colors.disabledContentColor
    val borderModifier = if (isSelected) {
        Modifier
    } else {
        Modifier.border(GroshDimensions.emphasizedBorderWidth, borderColor, shape)
    }

    val focusRingGap = if (isSelected) {
        GroshDimensions.iconButtonFocusRingGap
    } else {
        GroshDimensions.outlinedIconButtonFocusRingGap
    }

    // Explicit press colors and the focus ring replace Material's additional state layer.
    CompositionLocalProvider(LocalRippleConfiguration provides null) {
        IconButton(
            onClick = {
                hapticFeedback.performHapticFeedback(HapticFeedbackType.VirtualKey)
                onClick()
            },
            modifier = modifier
                .size(GroshDimensions.minimumTouchTargetSize)
                .iconButtonFocusRing(
                    isVisible = isEnabled && isFocused,
                    color = themeColors.accent,
                    cornerSize = cornerSize,
                    gap = focusRingGap
                )
                .then(borderModifier),
            enabled = isEnabled,
            colors = animatedColors,
            interactionSource = buttonInteractionSource,
            shape = shape
        ) {
            Icon(
                painter = painter,
                contentDescription = null,
                modifier = Modifier.size(GroshDimensions.iconSize)
            )
        }
    }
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
    val textStyle = MaterialTheme.typography.labelLarge
    val buttonMinHeight = minHeight.coerceAtLeast(GroshDimensions.minimumTouchTargetSize)

    val hapticFeedback = LocalHapticFeedback.current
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

private fun createIconButtonColors(
    themeColors: GroshColors,
    isSelected: Boolean,
    isPressed: Boolean
): IconButtonColors {
    val containerColor = if (isSelected) themeColors.accent else themeColors.accentBackground
    val contentColor = if (isSelected) themeColors.textOnAccent else themeColors.accent

    val pressedOverlayColor = if (isSelected) {
        themeColors.selectedIconButtonPressedOverlay
    } else {
        themeColors.iconButtonPressedOverlay
    }

    val resolvedContainerColor = when {
        isPressed -> pressedOverlayColor.compositeOver(containerColor)
        isSelected -> containerColor
        else -> containerColor.copy(alpha = 0f)
    }

    val disabledContainerColor = if (isSelected) {
        themeColors.disabledSelectedBackground
    } else {
        Color.Transparent
    }

    val disabledContentColor = if (isSelected) {
        themeColors.textOnAccent
    } else {
        themeColors.disabledSelectedBackground
    }

    return IconButtonColors(
        containerColor = resolvedContainerColor,
        contentColor = contentColor,
        disabledContainerColor = disabledContainerColor,
        disabledContentColor = disabledContentColor
    )
}

private fun createButtonCornerSize(pressProgress: Float): CornerSize = object : CornerSize {
    override fun toPx(shapeSize: Size, density: Density): Float {
        val fullRadius = GroshShapes.full.topStart.toPx(shapeSize, density)
        val pressedRadius = GroshShapes.large.topStart.toPx(shapeSize, density)
        val progress = pressProgress.coerceIn(0f, 1f)

        return fullRadius + (pressedRadius - fullRadius) * progress
    }
}
