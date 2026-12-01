package dev.emoritz.grosh.ui.compose.checkboxes

import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsFocusedAsState
import androidx.compose.foundation.shape.CornerSize
import androidx.compose.material.ripple.RippleAlpha
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.LocalRippleConfiguration
import androidx.compose.material3.RippleConfiguration
import androidx.compose.material3.RippleDefaults
import androidx.compose.material3.TriStateCheckbox
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.state.ToggleableState
import androidx.compose.ui.unit.DpSize
import dev.emoritz.grosh.ui.theme.GroshTheme
import dev.emoritz.grosh.ui.theme.dimensions.GroshDimensions
import dev.emoritz.grosh.ui.theme.extensions.focusRing

private const val CHECKBOX_PRESSED_ALPHA = 0.4f

/**
 * Binary checkbox for an individual item. A null callback delegates interaction to the parent row.
 */
@Composable
fun CheckboxComponent(
    isChecked: Boolean,
    onCheckedChange: ((Boolean) -> Unit)?,
    modifier: Modifier = Modifier,
    isEnabled: Boolean = true,
    interactionSource: MutableInteractionSource? = null
) {
    TriStateCheckboxComponent(
        state = ToggleableState(isChecked),
        onClick = onCheckedChange?.let { change -> { change(isChecked.not()) } },
        modifier = modifier,
        isEnabled = isEnabled,
        interactionSource = interactionSource
    )
}

/**
 * Material checkbox for a group with all, some, or none of its items selected.
 * A null callback delegates interaction and haptic feedback to the parent row.
 */
@Composable
fun TriStateCheckboxComponent(
    state: ToggleableState,
    onClick: (() -> Unit)?,
    modifier: Modifier = Modifier,
    isEnabled: Boolean = true,
    interactionSource: MutableInteractionSource? = null
) {
    val hapticFeedback = LocalHapticFeedback.current
    val source = interactionSource ?: remember { MutableInteractionSource() }
    val isFocused by source.collectIsFocusedAsState()

    val themeColors = GroshTheme.colors
    val checkmarkColor = if (isEnabled) Color.Unspecified else themeColors.screenBackground
    val disabledFill = themeColors.disabledSelectedBackground
    val colors = CheckboxDefaults.colors(
        checkedColor = themeColors.accent,
        uncheckedColor = themeColors.accent,
        checkmarkColor = checkmarkColor,
        disabledCheckedColor = disabledFill,
        disabledUncheckedColor = disabledFill,
        disabledIndeterminateColor = disabledFill
    )

    val checkboxRippleAlpha = remember {
        RippleAlpha(
            draggedAlpha = RippleDefaults.RippleAlpha.draggedAlpha,
            focusedAlpha = 0f,
            hoveredAlpha = RippleDefaults.RippleAlpha.hoveredAlpha,
            pressedAlpha = CHECKBOX_PRESSED_ALPHA
        )
    }

    val ripple = if (isEnabled) {
        RippleConfiguration(
            color = themeColors.dimmedFixedAccent,
            rippleAlpha = checkboxRippleAlpha
        )
    } else {
        null
    }

    CompositionLocalProvider(LocalRippleConfiguration provides ripple) {
        TriStateCheckbox(
            state = state,
            onClick = onClick?.let { click ->
                {
                    hapticFeedback.performHapticFeedback(HapticFeedbackType.VirtualKey)
                    click()
                }
            },
            modifier = modifier.focusRing(
                isVisible = isEnabled && isFocused,
                color = themeColors.accent,
                cornerSize = CornerSize(GroshDimensions.checkboxCornerRadius),
                gap = GroshDimensions.iconButtonFocusRingGap,
                controlSize = DpSize(GroshDimensions.checkboxSize, GroshDimensions.checkboxSize)
            ),
            enabled = isEnabled,
            colors = colors,
            interactionSource = source
        )
    }
}
