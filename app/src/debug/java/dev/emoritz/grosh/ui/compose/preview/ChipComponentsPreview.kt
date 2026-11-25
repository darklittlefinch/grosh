package dev.emoritz.grosh.ui.compose.preview

import android.content.res.Configuration
import androidx.compose.foundation.interaction.FocusInteraction
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.PressInteraction
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.focusProperties
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.tooling.preview.Preview
import dev.emoritz.grosh.ui.compose.chips.FilterChipComponent
import dev.emoritz.grosh.ui.compose.chips.InputChipComponent
import dev.emoritz.grosh.ui.theme.GroshTheme
import dev.emoritz.grosh.ui.theme.dimensions.GroshDimensions

@Preview(name = "Chips - Light", uiMode = Configuration.UI_MODE_NIGHT_NO, widthDp = 360)
@Preview(name = "Chips - Dark", uiMode = Configuration.UI_MODE_NIGHT_YES, widthDp = 360)
@Preview(
    name = "Chips - Light, font scale 1.3",
    uiMode = Configuration.UI_MODE_NIGHT_NO,
    widthDp = 360,
    fontScale = 1.3f
)
@Preview(
    name = "Chips - Dark, font scale 1.3",
    uiMode = Configuration.UI_MODE_NIGHT_YES,
    widthDp = 360,
    fontScale = 1.3f
)
@Composable
private fun ChipComponentsPreview() {
    val pressedInteractionSource = remember { MutableInteractionSource() }
    val focusedInteractionSource = remember { MutableInteractionSource() }
    val focusedPressedInteractionSource = remember { MutableInteractionSource() }
    val chipModifier = Modifier.focusProperties { canFocus = false }

    GroshTheme(content = {
        ChipSurfaceComponentPreview(content = {
            Text(text = "Filter chips", style = MaterialTheme.typography.titleLarge)

            Row(horizontalArrangement = Arrangement.spacedBy(GroshDimensions.listContentPadding)) {
                FilterChipComponent(
                    text = "Regular",
                    isSelected = false,
                    onSelectedChange = {},
                    modifier = chipModifier
                )

                FilterChipComponent(
                    text = "Selected",
                    isSelected = true,
                    onSelectedChange = {},
                    modifier = chipModifier
                )
            }

            Row(horizontalArrangement = Arrangement.spacedBy(GroshDimensions.listContentPadding)) {
                FilterChipComponent(
                    text = "Disabled",
                    isSelected = false,
                    onSelectedChange = {},
                    modifier = chipModifier,
                    isEnabled = false
                )

                FilterChipComponent(
                    text = "Disabled",
                    isSelected = true,
                    onSelectedChange = {},
                    modifier = chipModifier,
                    isEnabled = false
                )
            }

            Row(horizontalArrangement = Arrangement.spacedBy(GroshDimensions.listContentPadding)) {
                FilterChipComponent(
                    text = "Pressed",
                    isSelected = false,
                    onSelectedChange = {},
                    modifier = chipModifier,
                    interactionSource = pressedInteractionSource
                )

                FilterChipComponent(
                    text = "Pressed",
                    isSelected = true,
                    onSelectedChange = {},
                    modifier = chipModifier,
                    interactionSource = pressedInteractionSource
                )
            }

            Row(horizontalArrangement = Arrangement.spacedBy(GroshDimensions.listContentPadding)) {
                FilterChipComponent(
                    text = "Focused",
                    isSelected = false,
                    onSelectedChange = {},
                    modifier = chipModifier,
                    interactionSource = focusedInteractionSource
                )

                FilterChipComponent(
                    text = "Focused",
                    isSelected = true,
                    onSelectedChange = {},
                    modifier = chipModifier,
                    interactionSource = focusedInteractionSource
                )
            }

            Row(horizontalArrangement = Arrangement.spacedBy(GroshDimensions.listContentPadding)) {
                FilterChipComponent(
                    text = "Focus + press",
                    isSelected = false,
                    onSelectedChange = {},
                    modifier = chipModifier,
                    interactionSource = focusedPressedInteractionSource
                )

                FilterChipComponent(
                    text = "Focus + press",
                    isSelected = true,
                    onSelectedChange = {},
                    modifier = chipModifier,
                    interactionSource = focusedPressedInteractionSource
                )
            }

            FilterChipComponent(
                text = "A long category name that must leave room for its selected checkmark",
                isSelected = true,
                onSelectedChange = {},
                modifier = chipModifier.fillMaxWidth()
            )

            Text(text = "Active filter chips", style = MaterialTheme.typography.titleLarge)

            Row(horizontalArrangement = Arrangement.spacedBy(GroshDimensions.listContentPadding)) {
                InputChipComponent(text = "Groceries", onRemove = {}, modifier = chipModifier)

                InputChipComponent(
                    text = "Disabled",
                    onRemove = {},
                    modifier = chipModifier,
                    isEnabled = false
                )
            }

            Row(horizontalArrangement = Arrangement.spacedBy(GroshDimensions.listContentPadding)) {
                InputChipComponent(
                    text = "Pressed",
                    onRemove = {},
                    modifier = chipModifier,
                    interactionSource = pressedInteractionSource
                )

                InputChipComponent(
                    text = "Focused",
                    onRemove = {},
                    modifier = chipModifier,
                    interactionSource = focusedInteractionSource
                )
            }

            InputChipComponent(
                text = "Focus + press",
                onRemove = {},
                modifier = chipModifier,
                interactionSource = focusedPressedInteractionSource
            )

            InputChipComponent(
                text = "A long active filter name that must leave room for its removal cross",
                onRemove = {},
                modifier = chipModifier.fillMaxWidth()
            )
        })
    })

    LaunchedEffect(
        pressedInteractionSource,
        focusedInteractionSource,
        focusedPressedInteractionSource
    ) {
        pressedInteractionSource.emit(PressInteraction.Press(Offset.Zero))
        focusedInteractionSource.emit(FocusInteraction.Focus())
        focusedPressedInteractionSource.emit(FocusInteraction.Focus())
        focusedPressedInteractionSource.emit(PressInteraction.Press(Offset.Zero))
    }
}

@Preview(name = "Interactive chips - Light", uiMode = Configuration.UI_MODE_NIGHT_NO, widthDp = 360)
@Preview(name = "Interactive chips - Dark", uiMode = Configuration.UI_MODE_NIGHT_YES, widthDp = 360)
@Preview(
    name = "Interactive chips - Light, font scale 1.3",
    uiMode = Configuration.UI_MODE_NIGHT_NO,
    widthDp = 360,
    fontScale = 1.3f
)
@Preview(
    name = "Interactive chips - Dark, font scale 1.3",
    uiMode = Configuration.UI_MODE_NIGHT_YES,
    widthDp = 360,
    fontScale = 1.3f
)
@Composable
private fun InteractiveChipComponentsPreview() {
    var isSelected by remember { mutableStateOf(false) }

    GroshTheme(content = {
        ChipSurfaceComponentPreview(content = {
            Text(
                text = "Select a filter, then remove its active chip.",
                style = MaterialTheme.typography.bodyMedium
            )

            FilterChipComponent(
                text = "Groceries",
                isSelected = isSelected,
                onSelectedChange = { isSelected = it }
            )

            if (isSelected) {
                InputChipComponent(
                    text = "Category: Groceries",
                    onRemove = { isSelected = false }
                )
            } else {
                Text(text = "No active filters", style = MaterialTheme.typography.bodyMedium)
            }
        })
    })
}

@Composable
private fun ChipSurfaceComponentPreview(
    content: @Composable ColumnScope.() -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier,
        color = GroshTheme.colors.screenBackground,
        contentColor = GroshTheme.colors.primaryText
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(GroshDimensions.contentPadding),
            verticalArrangement = Arrangement.spacedBy(GroshDimensions.listContentPadding),
            content = content
        )
    }
}
