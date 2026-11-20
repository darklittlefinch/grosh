package dev.emoritz.grosh.ui.compose.preview

import android.content.res.Configuration
import androidx.compose.foundation.interaction.FocusInteraction
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.focusProperties
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.tooling.preview.Preview
import dev.emoritz.grosh.ui.compose.fields.TextFieldComponent
import dev.emoritz.grosh.ui.theme.GroshTheme
import dev.emoritz.grosh.ui.theme.dimensions.GroshDimensions

@Preview(name = "Text field - Light", uiMode = Configuration.UI_MODE_NIGHT_NO, widthDp = 360)
@Preview(name = "Text field - Dark", uiMode = Configuration.UI_MODE_NIGHT_YES, widthDp = 360)
@Preview(
    name = "Text field - Light, font scale 1.3",
    uiMode = Configuration.UI_MODE_NIGHT_NO,
    widthDp = 360,
    fontScale = 1.3f
)
@Preview(
    name = "Text field - Dark, font scale 1.3",
    uiMode = Configuration.UI_MODE_NIGHT_YES,
    widthDp = 360,
    fontScale = 1.3f
)
@Composable
private fun TextFieldComponentPreview() {
    val focusedInteractionSource = remember { MutableInteractionSource() }
    val fieldModifier = Modifier
        .fillMaxWidth()
        .focusProperties { canFocus = false }

    GroshTheme(content = {
        TextFieldSurfaceComponentPreview(content = {
            TextFieldComponent(
                value = "",
                label = "Empty category name",
                onValueChange = {},
                modifier = fieldModifier,
                placeholder = "Enter a category",
                supportingText = "Up to 30 characters",
                maxLength = 30
            )

            TextFieldComponent(
                value = "Groceries",
                label = "Filled category name",
                onValueChange = {},
                modifier = fieldModifier,
                maxLength = 30
            )

            TextFieldComponent(
                value = "",
                label = "Focused, empty",
                onValueChange = {},
                modifier = fieldModifier,
                placeholder = "Enter a category",
                maxLength = 30,
                interactionSource = focusedInteractionSource
            )

            TextFieldComponent(
                value = "Groceries",
                label = "Focused, with clear action",
                onValueChange = {},
                modifier = fieldModifier,
                maxLength = 30,
                interactionSource = focusedInteractionSource
            )

            TextFieldComponent(
                value = "Groceries",
                label = "Error without focus",
                onValueChange = {},
                modifier = fieldModifier,
                supportingText = "This hint is replaced by the error",
                errorText = "A category with this name already exists. Choose another name.",
                maxLength = 30
            )

            TextFieldComponent(
                value = "Groceries",
                label = "Focused error",
                onValueChange = {},
                modifier = fieldModifier,
                errorText = "A category with this name already exists",
                maxLength = 30,
                interactionSource = focusedInteractionSource
            )

            TextFieldComponent(
                value = "Groceries",
                label = "Disabled",
                onValueChange = {},
                modifier = fieldModifier,
                isEnabled = false,
                maxLength = 30
            )

            TextFieldComponent(
                value = "Groceries, cafes, transport and other everyday expenses",
                label = "A longer label for a read-only category field",
                onValueChange = {},
                modifier = fieldModifier,
                isReadOnly = true,
                supportingText = "Long supporting text should wrap without a fixed height."
            )
        })
    })

    // Native focus interactions drive the actual label, border, and clear-button states.
    LaunchedEffect(focusedInteractionSource) {
        focusedInteractionSource.emit(FocusInteraction.Focus())
    }
}

@Preview(name = "Editable field - Light", uiMode = Configuration.UI_MODE_NIGHT_NO, widthDp = 360)
@Preview(name = "Editable field - Dark", uiMode = Configuration.UI_MODE_NIGHT_YES, widthDp = 360)
@Preview(
    name = "Editable field - Light, font scale 1.3",
    uiMode = Configuration.UI_MODE_NIGHT_NO,
    widthDp = 360,
    fontScale = 1.3f
)
@Preview(
    name = "Editable field - Dark, font scale 1.3",
    uiMode = Configuration.UI_MODE_NIGHT_YES,
    widthDp = 360,
    fontScale = 1.3f
)
@Composable
private fun EditableTextFieldComponentPreview() {
    var value by remember { mutableStateOf("Groceries") }

    GroshTheme(content = {
        TextFieldSurfaceComponentPreview(content = {
            TextFieldComponent(
                value = value,
                label = "Editable category name",
                onValueChange = { value = it },
                modifier = Modifier.fillMaxWidth(),
                supportingText = "Use interactive preview to type, paste, select, and clear text.",
                maxLength = 30,
                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Done)
            )
        })
    })
}

@Composable
private fun TextFieldSurfaceComponentPreview(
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
