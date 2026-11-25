package dev.emoritz.grosh.ui.compose.chips

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsFocusedAsState
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.material.ripple.RippleAlpha
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.InputChip
import androidx.compose.material3.InputChipDefaults
import androidx.compose.material3.LocalMinimumInteractiveComponentSize
import androidx.compose.material3.LocalRippleConfiguration
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RippleConfiguration
import androidx.compose.material3.RippleDefaults
import androidx.compose.material3.SelectableChipColors
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.compositeOver
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import dev.emoritz.grosh.R
import dev.emoritz.grosh.ui.theme.GroshTheme
import dev.emoritz.grosh.ui.theme.dimensions.GroshDimensions
import dev.emoritz.grosh.ui.theme.extensions.focusRing
import dev.emoritz.grosh.ui.theme.shapes.GroshShapes

private const val CHIP_PRESS_COLOR_ANIMATION_LABEL = "Chip press color"

/**
 * Outlined filter pill with external selection and a checkmark for the selected state.
 */
@Composable
fun FilterChipComponent(
    text: String,
    isSelected: Boolean,
    onSelectedChange: (Boolean) -> Unit,
    modifier: Modifier = Modifier,
    isEnabled: Boolean = true,
    interactionSource: MutableInteractionSource? = null
) {
    val border = FilterChipDefaults.filterChipBorder(
        enabled = isEnabled,
        selected = isSelected,
        borderColor = GroshTheme.colors.border,
        borderWidth = GroshDimensions.borderWidth
    )

    ChipInteractionComponent(
        isSelected = isSelected,
        isEnabled = isEnabled,
        interactionSource = interactionSource,
        defaultColors = FilterChipDefaults.filterChipColors(),
        modifier = modifier,
        content = { chipModifier, colors, source ->
            FilterChip(
                selected = isSelected,
                onClick = { onSelectedChange(isSelected.not()) },
                label = { ChipLabelComponent(text) },
                modifier = chipModifier,
                enabled = isEnabled,
                leadingIcon = if (isSelected) {
                    {
                        Icon(
                            painter = painterResource(R.drawable.ic_check),
                            contentDescription = null,
                            modifier = Modifier.size(FilterChipDefaults.IconSize)
                        )
                    }
                } else {
                    null
                },
                shape = GroshShapes.full,
                colors = colors,
                elevation = null,
                border = border,
                interactionSource = source
            )
        }
    )
}

/**
 * Accent pill for an active filter with a trailing removal cross.
 * Activation anywhere on the chip, including the cross, requests [onRemove].
 */
@Composable
fun InputChipComponent(
    text: String,
    onRemove: () -> Unit,
    modifier: Modifier = Modifier,
    isEnabled: Boolean = true,
    interactionSource: MutableInteractionSource? = null
) {
    ChipInteractionComponent(
        isSelected = true,
        isEnabled = isEnabled,
        interactionSource = interactionSource,
        defaultColors = InputChipDefaults.inputChipColors(),
        modifier = modifier,
        content = { chipModifier, colors, source ->
            InputChip(
                selected = true,
                onClick = onRemove,
                label = { ChipLabelComponent(text) },
                modifier = chipModifier,
                enabled = isEnabled,
                trailingIcon = {
                    Icon(
                        painter = painterResource(R.drawable.ic_close),
                        contentDescription = null,
                        modifier = Modifier.size(InputChipDefaults.IconSize)
                    )
                },
                shape = GroshShapes.full,
                colors = colors,
                elevation = null,
                interactionSource = source
            )
        }
    )
}

/**
 * Shared press feedback and external focus outline for selectable Material chips.
 */
@Composable
private fun ChipInteractionComponent(
    isSelected: Boolean,
    isEnabled: Boolean,
    interactionSource: MutableInteractionSource?,
    defaultColors: SelectableChipColors,
    content: @Composable (Modifier, SelectableChipColors, MutableInteractionSource) -> Unit,
    modifier: Modifier = Modifier
) {
    val source = interactionSource ?: remember { MutableInteractionSource() }
    val isPressed by source.collectIsPressedAsState()
    val isFocused by source.collectIsFocusedAsState()

    val themeColors = GroshTheme.colors
    val restingColor = if (isSelected) {
        themeColors.accent
    } else {
        themeColors.accentBackground.copy(alpha = 0f)
    }

    val pressedColor = if (isSelected) {
        themeColors.selectedIconButtonPressedOverlay.compositeOver(themeColors.accent)
    } else {
        themeColors.accentBackground
    }

    val containerColor by key(isEnabled, isSelected, themeColors) {
        animateColorAsState(
            targetValue = if (isEnabled && isPressed) pressedColor else restingColor,
            animationSpec = tween(),
            label = CHIP_PRESS_COLOR_ANIMATION_LABEL
        )
    }
    val colors = defaultColors.copy(
        containerColor = containerColor,
        selectedContainerColor = containerColor,
        labelColor = themeColors.textOnAccentBackground,
        selectedLabelColor = themeColors.textOnAccent,
        selectedLeadingIconColor = themeColors.textOnAccent,
        selectedTrailingIconColor = themeColors.textOnAccent,
        disabledSelectedContainerColor = themeColors.disabledSelectedIconButtonBackground
    )

    val ripple = if (isEnabled) {
        RippleConfiguration(color = pressedColor, rippleAlpha = chipRippleAlpha)
    } else {
        null
    }

    // Reserve Material's touch space outside the ring so it follows the visible pill.
    Box(modifier = modifier.minimumInteractiveComponentSize(), propagateMinConstraints = true) {
        val chipModifier = Modifier.focusRing(
            isVisible = isEnabled && isFocused,
            color = themeColors.accent,
            cornerSize = GroshShapes.full.topStart,
            gap = GroshDimensions.iconButtonFocusRingGap
        )

        CompositionLocalProvider(
            LocalMinimumInteractiveComponentSize provides Dp.Unspecified,
            LocalRippleConfiguration provides ripple
        ) {
            content(chipModifier, colors, source)
        }
    }
}

/**
 * Single-line chip label with truncation for long filter names.
 */
@Composable
private fun ChipLabelComponent(text: String) {
    Text(
        text = text,
        style = MaterialTheme.typography.labelMedium,
        maxLines = 1,
        overflow = TextOverflow.Ellipsis
    )
}

private val chipRippleAlpha = RippleDefaults.RippleAlpha.let { defaults ->
    RippleAlpha(
        draggedAlpha = defaults.draggedAlpha,
        focusedAlpha = 0f,
        hoveredAlpha = defaults.hoveredAlpha,
        pressedAlpha = defaults.pressedAlpha
    )
}
