package dev.emoritz.grosh.ui.compose.preview

import android.content.res.Configuration
import androidx.compose.foundation.interaction.FocusInteraction
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.PressInteraction
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.focusProperties
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import dev.emoritz.grosh.R
import dev.emoritz.grosh.ui.compose.buttons.IconButtonComponent
import dev.emoritz.grosh.ui.theme.GroshTheme
import dev.emoritz.grosh.ui.theme.dimensions.GroshDimensions

@Preview(name = "Icon buttons - Light", uiMode = Configuration.UI_MODE_NIGHT_NO, widthDp = 360)
@Preview(name = "Icon buttons - Dark", uiMode = Configuration.UI_MODE_NIGHT_YES, widthDp = 360)
@Composable
private fun IconButtonComponentsPreview() {
    val pressedInteractionSource = remember { MutableInteractionSource() }
    val focusedInteractionSource = remember { MutableInteractionSource() }
    val pressedAndFocusedInteractionSource = remember { MutableInteractionSource() }

    GroshTheme(content = {
        IconButtonSurfaceComponentPreview(content = {
            IconButtonSamplesComponent(title = "Enabled: regular / selected")

            IconButtonSamplesComponent(title = "Disabled: regular / selected", isEnabled = false)

            IconButtonSamplesComponent(
                title = "Pressed: regular / selected",
                interactionSource = pressedInteractionSource
            )

            IconButtonSamplesComponent(
                title = "Focused: regular / selected",
                interactionSource = focusedInteractionSource
            )

            IconButtonSamplesComponent(
                title = "Focused + pressed: regular / selected",
                interactionSource = pressedAndFocusedInteractionSource
            )
        })
    })

    // Emit after the samples subscribe, keeping these states visible in interactive preview.
    LaunchedEffect(
        pressedInteractionSource,
        focusedInteractionSource,
        pressedAndFocusedInteractionSource
    ) {
        pressedInteractionSource.emit(PressInteraction.Press(Offset.Zero))
        focusedInteractionSource.emit(FocusInteraction.Focus())
        pressedAndFocusedInteractionSource.emit(FocusInteraction.Focus())
        pressedAndFocusedInteractionSource.emit(PressInteraction.Press(Offset.Zero))
    }
}

@Composable
private fun IconButtonSamplesComponent(
    title: String,
    modifier: Modifier = Modifier,
    isEnabled: Boolean = true,
    interactionSource: MutableInteractionSource? = null
) {
    val textStyle = MaterialTheme.typography.titleMedium

    // Keep sample states controlled by their interaction sources, not Studio's automatic focus.
    val buttonModifier = Modifier.focusProperties { canFocus = false }

    val icon = painterResource(R.drawable.ic_preview_filter_alt)
    val selectedIcon = painterResource(R.drawable.ic_preview_filter_alt_filled)

    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(GroshDimensions.listContentPadding)
    ) {
        Text(text = title, style = textStyle)

        Row(horizontalArrangement = Arrangement.spacedBy(GroshDimensions.contentPadding)) {
            IconButtonComponent(
                icon = icon,
                onClick = {},
                modifier = buttonModifier,
                isEnabled = isEnabled,
                selectedIcon = selectedIcon,
                interactionSource = interactionSource
            )

            IconButtonComponent(
                icon = icon,
                onClick = {},
                modifier = buttonModifier,
                isEnabled = isEnabled,
                isSelected = true,
                selectedIcon = selectedIcon,
                interactionSource = interactionSource
            )
        }
    }
}

@Composable
private fun IconButtonSurfaceComponentPreview(
    content: @Composable () -> Unit,
    modifier: Modifier = Modifier
) {
    val colors = GroshTheme.colors

    Surface(
        modifier = modifier,
        color = colors.screenBackground,
        contentColor = colors.primaryText
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(GroshDimensions.contentPadding),
            verticalArrangement = Arrangement.spacedBy(GroshDimensions.contentPadding)
        ) {
            content()
        }
    }
}
