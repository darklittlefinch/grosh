package dev.emoritz.grosh.ui.compose.preview

import android.content.res.Configuration
import android.view.ViewGroup.LayoutParams
import androidx.compose.foundation.interaction.FocusInteraction
import androidx.compose.foundation.interaction.Interaction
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
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.focusProperties
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.platform.ComposeView
import androidx.compose.ui.state.ToggleableState
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.viewinterop.AndroidView
import dev.emoritz.grosh.ui.compose.checkboxes.CheckboxComponent
import dev.emoritz.grosh.ui.compose.checkboxes.TriStateCheckboxComponent
import dev.emoritz.grosh.ui.theme.GroshTheme
import dev.emoritz.grosh.ui.theme.dimensions.GroshDimensions
import kotlinx.coroutines.flow.onStart

@Preview(name = "Checkboxes - Light", uiMode = Configuration.UI_MODE_NIGHT_NO, widthDp = 360)
@Preview(name = "Checkboxes - Dark", uiMode = Configuration.UI_MODE_NIGHT_YES, widthDp = 360)
@Composable
private fun CheckboxComponentsPreview() {
    val pressedSource = remember {
        createPreviewInteractionSource(PressInteraction.Press(Offset.Zero))
    }
    val focusedSource = remember { createPreviewInteractionSource(FocusInteraction.Focus()) }
    val pressedFocusedSource = remember {
        createPreviewInteractionSource(
            FocusInteraction.Focus(),
            PressInteraction.Press(Offset.Zero)
        )
    }

    GroshTheme(content = {
        Surface(color = GroshTheme.colors.screenBackground) {
            Column(modifier = Modifier.padding(GroshDimensions.contentPadding)) {
                Text(text = "Off / On / Partial", style = MaterialTheme.typography.titleMedium)

                StateCheckboxComponentsPreview(label = "Enabled")

                StateCheckboxComponentsPreview(label = "Disabled", isEnabled = false)

                StateCheckboxComponentsPreview(label = "Pressed", interactionSource = pressedSource)

                StateCheckboxComponentsPreview(label = "Focused", interactionSource = focusedSource)

                // A second ComposeView lets all six held Material ripples share this preview.
                // Material supports five simultaneous ripples per ComposeView.
                AndroidView(
                    modifier = Modifier.fillMaxWidth(),
                    factory = { context ->
                        ComposeView(context).apply {
                            layoutParams = LayoutParams(
                                LayoutParams.MATCH_PARENT,
                                LayoutParams.WRAP_CONTENT
                            )
                            setContent {
                                StateCheckboxComponentsPreview(
                                    label = "Pressed + Focused",
                                    interactionSource = pressedFocusedSource
                                )
                            }
                        }
                    }
                )

                InteractiveCheckboxComponentsPreview()
            }
        }
    })
}

private fun createPreviewInteractionSource(
    vararg initialInteractions: Interaction
): MutableInteractionSource {
    val source = MutableInteractionSource()

    return object : MutableInteractionSource by source {
        override val interactions = source.interactions.onStart {
            initialInteractions.forEach { emit(it) }
        }
    }
}

@Composable
private fun StateCheckboxComponentsPreview(
    label: String,
    isEnabled: Boolean = true,
    interactionSource: MutableInteractionSource? = null
) {
    val sampleModifier = Modifier.focusProperties { canFocus = false }

    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(text = label, modifier = Modifier.weight(1f))

        CheckboxComponent(
            isChecked = false,
            onCheckedChange = {},
            modifier = sampleModifier,
            isEnabled = isEnabled,
            interactionSource = interactionSource
        )

        CheckboxComponent(
            isChecked = true,
            onCheckedChange = {},
            modifier = sampleModifier,
            isEnabled = isEnabled,
            interactionSource = interactionSource
        )

        TriStateCheckboxComponent(
            state = ToggleableState.Indeterminate,
            onClick = {},
            modifier = sampleModifier,
            isEnabled = isEnabled,
            interactionSource = interactionSource
        )
    }
}

@Composable
private fun InteractiveCheckboxComponentsPreview() {
    var isFoodSelected by remember { mutableStateOf(true) }
    var isTransportSelected by remember { mutableStateOf(false) }

    val groupState = when {
        isFoodSelected && isTransportSelected -> ToggleableState.On
        isFoodSelected || isTransportSelected -> ToggleableState.Indeterminate
        else -> ToggleableState.Off
    }

    Text(text = "Category selection", style = MaterialTheme.typography.titleMedium)

    Row(verticalAlignment = Alignment.CenterVertically) {
        TriStateCheckboxComponent(
            state = groupState,
            onClick = {
                val selectAll = groupState != ToggleableState.On
                isFoodSelected = selectAll
                isTransportSelected = selectAll
            }
        )

        Text(text = "All categories")
    }

    Row(
        horizontalArrangement = Arrangement.spacedBy(GroshDimensions.spacingUnit),
        verticalAlignment = Alignment.CenterVertically
    ) {
        CheckboxComponent(isChecked = isFoodSelected, onCheckedChange = { isFoodSelected = it })

        Text(text = "Food")

        CheckboxComponent(
            isChecked = isTransportSelected,
            onCheckedChange = { isTransportSelected = it }
        )

        Text(text = "Transport")
    }
}
