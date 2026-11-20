package dev.emoritz.grosh.ui.compose.preview

import android.content.res.Configuration
import androidx.compose.foundation.interaction.FocusInteraction
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.foundation.text.input.clearText
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusProperties
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.tooling.preview.Preview
import dev.emoritz.grosh.ui.compose.buttons.TextButtonComponent
import dev.emoritz.grosh.ui.compose.fields.PinInputComponent
import dev.emoritz.grosh.ui.theme.GroshTheme
import dev.emoritz.grosh.ui.theme.dimensions.GroshDimensions

private const val PREVIEW_PIN_ERROR = "Incorrect PIN. Try again."

@Preview(name = "PIN input - Light", uiMode = Configuration.UI_MODE_NIGHT_NO, widthDp = 360)
@Preview(name = "PIN input - Dark", uiMode = Configuration.UI_MODE_NIGHT_YES, widthDp = 360)
@Preview(
    name = "PIN input - Light, font scale 1.3",
    uiMode = Configuration.UI_MODE_NIGHT_NO,
    widthDp = 360,
    fontScale = 1.3f
)
@Preview(
    name = "PIN input - Dark, font scale 1.3",
    uiMode = Configuration.UI_MODE_NIGHT_YES,
    widthDp = 360,
    fontScale = 1.3f
)
@Composable
private fun PinInputComponentPreview() {
    GroshTheme(content = {
        PinInputSurfaceComponentPreview(content = {
            PinInputSampleComponentPreview(label = "Empty", value = "")

            PinInputSampleComponentPreview(
                label = "Focused, partially filled",
                value = "12",
                isFocused = true
            )

            PinInputSampleComponentPreview(label = "Filled", value = "1234")

            PinInputSampleComponentPreview(
                label = "Error",
                value = "1234",
                errorText = "Incorrect PIN. Please try again."
            )

            PinInputSampleComponentPreview(
                label = "Disabled",
                value = "12",
                isEnabled = false
            )
        })
    })
}

@Preview(
    name = "Editable PIN input - Light",
    uiMode = Configuration.UI_MODE_NIGHT_NO,
    widthDp = 360,
    heightDp = 640
)
@Preview(
    name = "Editable PIN input - Dark",
    uiMode = Configuration.UI_MODE_NIGHT_YES,
    widthDp = 360,
    heightDp = 640
)
@Preview(
    name = "Editable PIN input - Light, font scale 1.3",
    uiMode = Configuration.UI_MODE_NIGHT_NO,
    widthDp = 360,
    heightDp = 640,
    fontScale = 1.3f
)
@Preview(
    name = "Editable PIN input - Dark, font scale 1.3",
    uiMode = Configuration.UI_MODE_NIGHT_YES,
    widthDp = 360,
    heightDp = 640,
    fontScale = 1.3f
)
@Composable
private fun EditablePinInputComponentPreview() {
    val state = remember { TextFieldState() }
    val focusRequester = remember { FocusRequester() }

    var completionCount by remember { mutableIntStateOf(0) }
    var errorText by remember { mutableStateOf<String?>(null) }
    var errorEventId by remember { mutableLongStateOf(0L) }

    GroshTheme(content = {
        PinInputSurfaceComponentPreview(
            modifier = Modifier.imePadding(),
            content = {
                Text(text = "Enter four digits", style = MaterialTheme.typography.titleLarge)

                Text(
                    text = "Each complete PIN reports an error. Use the button to repeat it.",
                    style = MaterialTheme.typography.bodyMedium
                )

                PinInputComponent(
                    state = state,
                    onComplete = {
                        completionCount++
                        errorText = PREVIEW_PIN_ERROR
                        errorEventId++
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .focusRequester(focusRequester),
                    errorText = errorText,
                    errorEventId = errorEventId
                )

                Text(
                    text = "Completed entries: $completionCount",
                    style = MaterialTheme.typography.bodyMedium
                )

                Row {
                    TextButtonComponent(
                        text = "Repeat error",
                        onClick = {
                            errorText = PREVIEW_PIN_ERROR
                            errorEventId++
                        }
                    )

                    TextButtonComponent(
                        text = "Clear",
                        onClick = {
                            state.clearText()
                            errorText = null
                            focusRequester.requestFocus()
                        }
                    )
                }
            }
        )
    })

    LaunchedEffect(focusRequester) {
        focusRequester.requestFocus()
    }
}

@Composable
private fun PinInputSampleComponentPreview(
    label: String,
    value: String,
    modifier: Modifier = Modifier,
    errorText: String? = null,
    isEnabled: Boolean = true,
    isFocused: Boolean = false
) {
    val state = remember(value) { TextFieldState(initialText = value) }
    val interactionSource = remember { MutableInteractionSource() }

    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(GroshDimensions.listContentPadding)
    ) {
        Text(text = label, style = MaterialTheme.typography.bodyMedium)

        PinInputComponent(
            state = state,
            onComplete = {},
            modifier = Modifier.focusProperties { canFocus = false },
            isEnabled = isEnabled,
            errorText = errorText,
            interactionSource = interactionSource
        )
    }

    LaunchedEffect(interactionSource, isFocused) {
        if (isFocused) {
            interactionSource.emit(FocusInteraction.Focus())
        }
    }
}

@Composable
private fun PinInputSurfaceComponentPreview(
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
            verticalArrangement = Arrangement.spacedBy(GroshDimensions.contentPadding),
            content = content
        )
    }
}
