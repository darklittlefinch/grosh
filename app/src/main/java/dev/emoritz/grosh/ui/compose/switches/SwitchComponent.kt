package dev.emoritz.grosh.ui.compose.switches

import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.snap
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.gestures.detectHorizontalDragGestures
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsFocusedAsState
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.sizeIn
import androidx.compose.foundation.selection.toggleable
import androidx.compose.material3.SwitchDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.lerp
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.LayoutDirection
import dev.emoritz.grosh.ui.theme.GroshTheme
import dev.emoritz.grosh.ui.theme.colors.DarkColors
import dev.emoritz.grosh.ui.theme.dimensions.GroshDimensions
import dev.emoritz.grosh.ui.theme.extensions.focusRing
import dev.emoritz.grosh.ui.theme.shapes.GroshShapes

private const val SWITCH_POSITION_ANIMATION_LABEL = "Switch thumb position"
private const val SWITCH_COLOR_ANIMATION_LABEL = "Switch color progress"
private const val SWITCH_THUMB_SIZE_ANIMATION_LABEL = "Switch thumb size"
private const val SWITCH_CHECKED_THRESHOLD = 0.5f

/**
 * Material-style switch with caller-owned selection, horizontal dragging, and toggle haptics.
 * The thumb follows the finger; release past the midpoint requests a state change.
 * Canceled drags and rejected changes return to [isChecked], without owning selection state.
 * Native toggleable semantics provide switch, keyboard, focus, and disabled behavior.
 */
@Composable
fun SwitchComponent(
    isChecked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
    modifier: Modifier = Modifier,
    isEnabled: Boolean = true,
    interactionSource: MutableInteractionSource? = null
) {
    val switchInteractionSource = interactionSource ?: remember { MutableInteractionSource() }
    val isPressed by switchInteractionSource.collectIsPressedAsState()
    val isFocused by switchInteractionSource.collectIsFocusedAsState()
    val hapticFeedback = LocalHapticFeedback.current
    val layoutDirection = LocalLayoutDirection.current
    val density = LocalDensity.current

    var dragProgress by remember(isChecked, isEnabled, layoutDirection) {
        mutableStateOf<Float?>(null)
    }
    val isDragging = dragProgress != null
    val targetProgress = dragProgress ?: if (isChecked) 1f else 0f
    val thumbTravel = GroshDimensions.switchTrackWidth - GroshDimensions.switchTrackHeight
    val thumbTravelPx = with(density) { thumbTravel.toPx() }
    val dragDirection = if (layoutDirection == LayoutDirection.Rtl) -1f else 1f

    val onToggle: (Boolean) -> Unit = { newValue ->
        if (isEnabled && newValue != isChecked) {
            val feedback = if (newValue) {
                HapticFeedbackType.ToggleOn
            } else {
                HapticFeedbackType.ToggleOff
            }

            hapticFeedback.performHapticFeedback(feedback)
            onCheckedChange(newValue)
        }
    }
    val currentOnToggle by rememberUpdatedState(onToggle)

    val positionProgress by animateFloatAsState(
        targetValue = targetProgress,
        animationSpec = if (isDragging) {
            snap()
        } else {
            spring(
                dampingRatio = Spring.DampingRatioLowBouncy,
                stiffness = Spring.StiffnessMedium
            )
        },
        label = SWITCH_POSITION_ANIMATION_LABEL
    )
    val currentPositionProgress by rememberUpdatedState(positionProgress)
    val colorProgress by animateFloatAsState(
        targetValue = targetProgress,
        animationSpec = if (isDragging) snap() else tween(),
        label = SWITCH_COLOR_ANIMATION_LABEL
    )
    val thumbSize by animateDpAsState(
        targetValue = when {
            isEnabled && (isPressed || isDragging) -> GroshDimensions.switchPressedThumbSize
            isChecked -> GroshDimensions.switchCheckedThumbSize
            else -> GroshDimensions.switchUncheckedThumbSize
        },
        animationSpec = spring(
            dampingRatio = Spring.DampingRatioLowBouncy,
            stiffness = Spring.StiffnessMedium
        ),
        label = SWITCH_THUMB_SIZE_ANIMATION_LABEL
    )

    val themeColors = GroshTheme.colors
    val defaultColors = SwitchDefaults.colors()
    val isDarkTheme = themeColors === DarkColors

    val disabledCheckedThumbColor = if (isDarkTheme) {
        themeColors.screenBackground
    } else {
        defaultColors.disabledCheckedThumbColor
    }
    val disabledUncheckedTrackColor = if (isDarkTheme) {
        themeColors.screenBackground
    } else {
        defaultColors.disabledUncheckedTrackColor
    }

    val colors = SwitchDefaults.colors(
        uncheckedThumbColor = themeColors.accent,
        uncheckedTrackColor = defaultColors.checkedThumbColor,
        uncheckedBorderColor = themeColors.accent,
        disabledCheckedThumbColor = disabledCheckedThumbColor,
        disabledCheckedTrackColor = themeColors.disabledSelectedIconButtonBackground,
        disabledUncheckedTrackColor = disabledUncheckedTrackColor,
        disabledUncheckedThumbColor = themeColors.disabledSelectedIconButtonBackground,
        disabledUncheckedBorderColor = themeColors.disabledSelectedIconButtonBackground
    )
    val checkedTrackColor = if (isEnabled) {
        colors.checkedTrackColor
    } else {
        colors.disabledCheckedTrackColor
    }
    val uncheckedTrackColor = if (isEnabled) {
        colors.uncheckedTrackColor
    } else {
        colors.disabledUncheckedTrackColor
    }

    val checkedThumbColor = if (isEnabled) {
        colors.checkedThumbColor
    } else {
        colors.disabledCheckedThumbColor
    }
    val uncheckedThumbColor = if (isEnabled) {
        colors.uncheckedThumbColor
    } else {
        colors.disabledUncheckedThumbColor
    }

    val checkedBorderColor = if (isEnabled) {
        colors.checkedBorderColor
    } else {
        colors.disabledCheckedBorderColor
    }
    val uncheckedBorderColor = if (isEnabled) {
        colors.uncheckedBorderColor
    } else {
        colors.disabledUncheckedBorderColor
    }

    val colorFraction = colorProgress.coerceIn(0f, 1f)
    val trackColor = lerp(uncheckedTrackColor, checkedTrackColor, colorFraction)
    val thumbColor = lerp(uncheckedThumbColor, checkedThumbColor, colorFraction)
    val borderColor = lerp(uncheckedBorderColor, checkedBorderColor, colorFraction)

    Box(
        modifier = modifier
            .sizeIn(
                minWidth = GroshDimensions.minimumTouchTargetSize,
                minHeight = GroshDimensions.minimumTouchTargetSize
            )
            .toggleable(
                value = isChecked,
                enabled = isEnabled,
                role = Role.Switch,
                interactionSource = switchInteractionSource,
                indication = null,
                onValueChange = onToggle
            )
            .pointerInput(isChecked, isEnabled, layoutDirection, thumbTravelPx) {
                if (isEnabled) {
                    detectHorizontalDragGestures(
                        onDragStart = { dragProgress = currentPositionProgress.coerceIn(0f, 1f) },
                        onDragEnd = {
                            val isTargetChecked = (dragProgress ?: targetProgress) >=
                                SWITCH_CHECKED_THRESHOLD
                            dragProgress = null
                            currentOnToggle(isTargetChecked)
                        },
                        onDragCancel = { dragProgress = null },
                        onHorizontalDrag = { change, dragAmount ->
                            change.consume()
                            val progress = dragProgress ?: targetProgress
                            val delta = dragAmount * dragDirection / thumbTravelPx
                            dragProgress = (progress + delta).coerceIn(0f, 1f)
                        }
                    )
                }
            },
        contentAlignment = Alignment.Center
    ) {
        Box(
            modifier = Modifier
                .size(
                    width = GroshDimensions.switchTrackWidth,
                    height = GroshDimensions.switchTrackHeight
                )
                .focusRing(
                    isVisible = isEnabled && isFocused,
                    color = themeColors.accent,
                    cornerSize = GroshShapes.full.topStart,
                    gap = GroshDimensions.switchFocusRingGap
                )
                .border(GroshDimensions.emphasizedBorderWidth, borderColor, GroshShapes.full)
                .background(trackColor, GroshShapes.full)
        ) {
            Box(
                modifier = Modifier
                    .align(Alignment.CenterStart)
                    .offset {
                        val progress = positionProgress.coerceIn(0f, 1f)
                        val center = GroshDimensions.switchTrackHeight / 2 + thumbTravel * progress
                        IntOffset(x = (center - thumbSize / 2).roundToPx(), y = 0)
                    }
                    .size(thumbSize)
                    .background(thumbColor, GroshShapes.full)
            )
        }
    }
}
