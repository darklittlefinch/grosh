package dev.emoritz.grosh.ui.compose.tabs

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.indication
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.ripple
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import dev.emoritz.grosh.R
import dev.emoritz.grosh.ui.theme.GroshTheme
import dev.emoritz.grosh.ui.theme.dimensions.GroshDimensions
import dev.emoritz.grosh.ui.theme.shapes.GroshShapes

private const val NAVIGATION_TAB_INDICATOR_ANIMATION_LABEL = "Navigation tab indicator"
private const val ADD_OPERATION_BUTTON_CORNERS_ANIMATION_LABEL = "Add operation button corners"

/**
 * Floating navigation pill with four selectable sections and a central add-operation action.
 */
@Composable
fun NavigationTabBarComponent(
    selectedTab: NavigationTab,
    onTabClick: (NavigationTab) -> Unit,
    onAddOperationClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val colors = GroshTheme.colors

    val tabBarHeight = 52.dp
    val addButtonSize = 56.dp
    val addButtonSideGap = 8.dp
    val addButtonSlotWidth = addButtonSize + addButtonSideGap * 2
    val minWidth = addButtonSlotWidth +
        GroshDimensions.minimumTouchTargetSize * NavigationTab.entries.size

    BoxWithConstraints(
        modifier = modifier.fillMaxWidth(),
        contentAlignment = Alignment.Center
    ) {
        // Reduce the side margins on compact screens before reducing the tab touch targets.
        val barWidth = (maxWidth - 40.dp)
            .coerceIn(minWidth, 360.dp)
            .coerceAtMost(maxWidth)

        Box(
            modifier = Modifier
                .width(barWidth)
                .height(tabBarHeight + 8.dp)
        ) {
            Box(
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .fillMaxWidth()
                    .height(tabBarHeight)
                    .background(colors.accentBackground, GroshShapes.full)
                    .border(
                        width = GroshDimensions.borderWidth,
                        color = colors.accent.copy(alpha = 0.14f),
                        shape = GroshShapes.full
                    )
            )

            Row(
                modifier = Modifier
                    .matchParentSize()
                    .selectableGroup()
            ) {
                NavigationTab.entries.forEach { tab ->
                    if (tab == NavigationTab.HISTORY) {
                        AddOperationButtonComponent(
                            size = addButtonSize,
                            onClick = onAddOperationClick,
                            modifier = Modifier.padding(horizontal = addButtonSideGap)
                        )
                    }

                    NavigationTabItemComponent(
                        tab = tab,
                        isSelected = tab == selectedTab,
                        height = tabBarHeight,
                        onClick = { onTabClick(tab) },
                        modifier = Modifier
                            .weight(1f)
                            .align(Alignment.Bottom)
                    )
                }
            }
        }
    }
}

/**
 * Icon-only tab with a selection indicator.
 */
@Composable
private fun NavigationTabItemComponent(
    tab: NavigationTab,
    isSelected: Boolean,
    height: Dp,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val colors = GroshTheme.colors
    val interactionSource = remember { MutableInteractionSource() }
    val indicatorColor by animateColorAsState(
        targetValue = colors.accent.copy(alpha = if (isSelected) 0.26f else 0f),
        label = NAVIGATION_TAB_INDICATOR_ANIMATION_LABEL
    )

    Box(
        modifier = modifier
            .height(height)
            .selectable(
                selected = isSelected,
                interactionSource = interactionSource,
                indication = null,
                role = Role.Tab,
                onClick = onClick
            ),
        contentAlignment = Alignment.Center
    ) {
        Box(
            modifier = Modifier
                .size(48.dp, 40.dp)
                .clip(GroshShapes.full)
                .background(indicatorColor)
                .indication(interactionSource, ripple()),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                painter = painterResource(tab.iconRes),
                contentDescription = null,
                modifier = Modifier.size(GroshDimensions.iconSize),
                tint = colors.textOnAccentBackground
            )
        }
    }
}

/**
 * Accent action with a spring-driven shape change and tactile click feedback.
 */
@Composable
private fun AddOperationButtonComponent(
    size: Dp,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val colors = GroshTheme.colors
    val hapticFeedback = LocalHapticFeedback.current
    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()

    val cornerRadius by animateDpAsState(
        targetValue = if (isPressed) 18.dp else size / 2,
        animationSpec = spring(dampingRatio = Spring.DampingRatioLowBouncy),
        label = ADD_OPERATION_BUTTON_CORNERS_ANIMATION_LABEL
    )
    val shape = RoundedCornerShape(cornerRadius.coerceAtLeast(0.dp))

    Box(
        modifier = modifier
            .size(size)
            .clip(shape)
            .background(colors.accent)
            .clickable(
                interactionSource = interactionSource,
                indication = ripple(),
                role = Role.Button,
                onClick = {
                    hapticFeedback.performHapticFeedback(HapticFeedbackType.VirtualKey)
                    onClick()
                }
            ),
        contentAlignment = Alignment.Center
    ) {
        Icon(
            painter = painterResource(R.drawable.ic_add_operation),
            contentDescription = null,
            modifier = Modifier.size(32.dp),
            tint = colors.textOnAccent
        )
    }
}
