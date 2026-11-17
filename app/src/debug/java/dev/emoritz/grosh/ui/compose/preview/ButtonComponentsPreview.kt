package dev.emoritz.grosh.ui.compose.preview

import android.content.res.Configuration
import androidx.compose.foundation.interaction.FocusInteraction
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.PressInteraction
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.tooling.preview.Preview
import dev.emoritz.grosh.ui.compose.buttons.DestructiveButtonComponent
import dev.emoritz.grosh.ui.compose.buttons.DestructiveTextButtonComponent
import dev.emoritz.grosh.ui.compose.buttons.PrimaryButtonComponent
import dev.emoritz.grosh.ui.compose.buttons.TextButtonComponent
import dev.emoritz.grosh.ui.compose.buttons.TonalButtonComponent
import dev.emoritz.grosh.ui.theme.GroshTheme
import dev.emoritz.grosh.ui.theme.dimensions.GroshDimensions

@Preview(name = "Buttons - Light", uiMode = Configuration.UI_MODE_NIGHT_NO, widthDp = 360)
@Preview(name = "Buttons - Dark", uiMode = Configuration.UI_MODE_NIGHT_YES, widthDp = 360)
@Preview(
    name = "Buttons - Light, font scale 1.3",
    uiMode = Configuration.UI_MODE_NIGHT_NO,
    widthDp = 360,
    fontScale = 1.3f
)
@Preview(
    name = "Buttons - Dark, font scale 1.3",
    uiMode = Configuration.UI_MODE_NIGHT_YES,
    widthDp = 360,
    fontScale = 1.3f
)
@Composable
private fun ButtonComponentsPreview() {
    GroshTheme(content = {
        ButtonSurfaceComponentPreview(content = {
            ButtonSamplesComponent(title = "Enabled")

            ButtonSamplesComponent(title = "Disabled", isEnabled = false)
        })
    })
}

@Preview(name = "Button sizes - Light", uiMode = Configuration.UI_MODE_NIGHT_NO, widthDp = 360)
@Preview(name = "Button sizes - Dark", uiMode = Configuration.UI_MODE_NIGHT_YES, widthDp = 360)
@Preview(
    name = "Button sizes - Light, font scale 1.3",
    uiMode = Configuration.UI_MODE_NIGHT_NO,
    widthDp = 360,
    fontScale = 1.3f
)
@Preview(
    name = "Button sizes - Dark, font scale 1.3",
    uiMode = Configuration.UI_MODE_NIGHT_YES,
    widthDp = 360,
    fontScale = 1.3f
)
@Composable
private fun SizingButtonComponentsPreview() {
    GroshTheme(content = {
        ButtonSurfaceComponentPreview(content = {
            ButtonSamplesComponent(title = "Long labels", hasLongLabels = true)

            PrimaryButtonComponent(
                text = "Save in dialog",
                modifier = Modifier.fillMaxWidth(),
                minHeight = GroshDimensions.minimumTouchTargetSize,
                onClick = {}
            )

            TextButtonComponent(text = "Cancel", onClick = {})
        })
    })
}

@Preview(name = "Button interactions - Light", uiMode = Configuration.UI_MODE_NIGHT_NO, widthDp = 360)
@Preview(name = "Button interactions - Dark", uiMode = Configuration.UI_MODE_NIGHT_YES, widthDp = 360)
@Preview(
    name = "Button interactions - Light, font scale 1.3",
    uiMode = Configuration.UI_MODE_NIGHT_NO,
    widthDp = 360,
    fontScale = 1.3f
)
@Preview(
    name = "Button interactions - Dark, font scale 1.3",
    uiMode = Configuration.UI_MODE_NIGHT_YES,
    widthDp = 360,
    fontScale = 1.3f
)
@Composable
private fun InteractionButtonComponentsPreview() {
    val pressedInteractionSource = remember { MutableInteractionSource() }
    val focusedInteractionSource = remember { MutableInteractionSource() }

    GroshTheme(content = {
        ButtonSurfaceComponentPreview(content = {
            ButtonSamplesComponent(title = "Pressed", interactionSource = pressedInteractionSource)

            ButtonSamplesComponent(title = "Focused", interactionSource = focusedInteractionSource)
        })
    })

    // Emit after the samples subscribe, keeping these states visible in interactive preview.
    LaunchedEffect(pressedInteractionSource, focusedInteractionSource) {
        pressedInteractionSource.emit(PressInteraction.Press(Offset.Zero))
        focusedInteractionSource.emit(FocusInteraction.Focus())
    }
}

@Composable
private fun ButtonSamplesComponent(
    title: String,
    modifier: Modifier = Modifier,
    isEnabled: Boolean = true,
    hasLongLabels: Boolean = false,
    interactionSource: MutableInteractionSource? = null
) {
    val textStyle = MaterialTheme.typography.titleMedium
    val primaryText = if (hasLongLabels) "Save this operation and return to the operation history" else "Save"
    val tonalText = if (hasLongLabels) "Reset all selected categories and date filters" else "Reset filters"
    val text = if (hasLongLabels) "Cancel these changes and continue editing this operation" else "Cancel"
    val destructiveText = if (hasLongLabels) "Delete this operation permanently from the account" else "Delete operation"
    val destructiveFilledText = if (hasLongLabels) "Delete all operations and reset application settings" else "Reset all data"

    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(GroshDimensions.listContentPadding)
    ) {
        Text(text = title, style = textStyle)

        PrimaryButtonComponent(
            text = primaryText,
            modifier = Modifier.fillMaxWidth(),
            isEnabled = isEnabled,
            interactionSource = interactionSource,
            onClick = {}
        )

        TonalButtonComponent(
            text = tonalText,
            modifier = Modifier.fillMaxWidth(),
            isEnabled = isEnabled,
            interactionSource = interactionSource,
            onClick = {}
        )

        TextButtonComponent(
            text = text,
            modifier = Modifier.fillMaxWidth(),
            isEnabled = isEnabled,
            interactionSource = interactionSource,
            onClick = {}
        )

        DestructiveTextButtonComponent(
            text = destructiveText,
            modifier = Modifier.fillMaxWidth(),
            isEnabled = isEnabled,
            interactionSource = interactionSource,
            onClick = {}
        )

        DestructiveButtonComponent(
            text = destructiveFilledText,
            modifier = Modifier.fillMaxWidth(),
            isEnabled = isEnabled,
            interactionSource = interactionSource,
            onClick = {}
        )
    }
}

@Composable
private fun ButtonSurfaceComponentPreview(
    content: @Composable ColumnScope.() -> Unit,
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
            verticalArrangement = Arrangement.spacedBy(GroshDimensions.contentPadding),
            content = content
        )
    }
}
