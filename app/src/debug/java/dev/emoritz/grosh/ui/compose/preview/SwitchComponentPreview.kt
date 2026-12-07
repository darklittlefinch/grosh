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
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.focusProperties
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.tooling.preview.Preview
import dev.emoritz.grosh.ui.compose.switches.SwitchComponent
import dev.emoritz.grosh.ui.theme.GroshTheme
import dev.emoritz.grosh.ui.theme.dimensions.GroshDimensions

@Preview(name = "Switch - Light", uiMode = Configuration.UI_MODE_NIGHT_NO, widthDp = 360)
@Preview(name = "Switch - Dark", uiMode = Configuration.UI_MODE_NIGHT_YES, widthDp = 360)
@Composable
private fun SwitchComponentPreview() {
    val pressedInteractionSource = remember { MutableInteractionSource() }
    val focusedInteractionSource = remember { MutableInteractionSource() }

    GroshTheme(content = {
        SwitchSurfaceComponentPreview(content = {
            SwitchSampleComponentPreview(label = "Off", isChecked = false)

            SwitchSampleComponentPreview(label = "On", isChecked = true)

            SwitchSampleComponentPreview(
                label = "Disabled, off",
                isChecked = false,
                isEnabled = false
            )

            SwitchSampleComponentPreview(
                label = "Disabled, on",
                isChecked = true,
                isEnabled = false
            )

            SwitchSampleComponentPreview(
                label = "Pressed, off",
                isChecked = false,
                interactionSource = pressedInteractionSource
            )

            SwitchSampleComponentPreview(
                label = "Pressed, on",
                isChecked = true,
                interactionSource = pressedInteractionSource
            )

            SwitchSampleComponentPreview(
                label = "Focused, off",
                isChecked = false,
                interactionSource = focusedInteractionSource
            )

            SwitchSampleComponentPreview(
                label = "Focused, on",
                isChecked = true,
                interactionSource = focusedInteractionSource
            )
        })
    })

    LaunchedEffect(pressedInteractionSource, focusedInteractionSource) {
        pressedInteractionSource.emit(PressInteraction.Press(Offset.Zero))
        focusedInteractionSource.emit(FocusInteraction.Focus())
    }
}

@Preview(
    name = "Interactive switch - Light",
    uiMode = Configuration.UI_MODE_NIGHT_NO,
    widthDp = 360
)
@Preview(
    name = "Interactive switch - Dark",
    uiMode = Configuration.UI_MODE_NIGHT_YES,
    widthDp = 360
)
@Composable
private fun InteractiveSwitchComponentPreview() {
    var isChecked by remember { mutableStateOf(false) }

    GroshTheme(content = {
        SwitchSurfaceComponentPreview(content = {
            Text(
                text = "Tap or swipe. Release past the midpoint to change the value.",
                style = MaterialTheme.typography.bodyMedium
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = if (isChecked) "On" else "Off",
                    style = MaterialTheme.typography.bodyLarge
                )

                SwitchComponent(
                    isChecked = isChecked,
                    onCheckedChange = { isChecked = it }
                )
            }
        })
    })
}

@Composable
private fun SwitchSampleComponentPreview(
    label: String,
    isChecked: Boolean,
    modifier: Modifier = Modifier,
    isEnabled: Boolean = true,
    interactionSource: MutableInteractionSource? = null
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(GroshDimensions.contentPadding),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = label,
            modifier = Modifier.weight(1f),
            style = MaterialTheme.typography.bodyMedium
        )

        SwitchComponent(
            isChecked = isChecked,
            onCheckedChange = {},
            modifier = Modifier.focusProperties { canFocus = false },
            isEnabled = isEnabled,
            interactionSource = interactionSource
        )
    }
}

@Composable
private fun SwitchSurfaceComponentPreview(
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
