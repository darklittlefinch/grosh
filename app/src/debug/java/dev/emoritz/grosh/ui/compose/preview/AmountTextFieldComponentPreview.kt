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
import dev.emoritz.grosh.ui.compose.fields.AmountTextFieldComponent
import dev.emoritz.grosh.ui.theme.GroshTheme
import dev.emoritz.grosh.ui.theme.dimensions.GroshDimensions

@Preview(name = "Amount field - Light", uiMode = Configuration.UI_MODE_NIGHT_NO, widthDp = 360)
@Preview(name = "Amount field - Dark", uiMode = Configuration.UI_MODE_NIGHT_YES, widthDp = 360)
@Preview(
    name = "Amount field - Light, font scale 1.3",
    uiMode = Configuration.UI_MODE_NIGHT_NO,
    widthDp = 360,
    fontScale = 1.3f
)
@Preview(
    name = "Amount field - Dark, font scale 1.3",
    uiMode = Configuration.UI_MODE_NIGHT_YES,
    widthDp = 360,
    fontScale = 1.3f
)
@Composable
private fun AmountTextFieldComponentPreview() {
    val focusedInteractionSource = remember { MutableInteractionSource() }
    val fieldModifier = Modifier
        .fillMaxWidth()
        .focusProperties { canFocus = false }

    GroshTheme(content = {
        AmountTextFieldSurfaceComponentPreview(content = {
            AmountTextFieldComponent(
                value = "",
                label = "Starting budget",
                onValueChange = {},
                modifier = fieldModifier,
                currency = "₽",
                placeholder = "0,00",
                supportingText = "An empty budget can be confirmed as zero."
            )

            AmountTextFieldComponent(
                value = "12500.50",
                label = "Filled amount",
                onValueChange = {},
                modifier = fieldModifier,
                currency = "₽"
            )

            AmountTextFieldComponent(
                value = "12,",
                label = "Focused, incomplete fraction",
                onValueChange = {},
                modifier = fieldModifier,
                currency = "₽",
                interactionSource = focusedInteractionSource
            )

            AmountTextFieldComponent(
                value = "12345678,90",
                label = "Long amount",
                onValueChange = {},
                modifier = fieldModifier,
                currency = "₽"
            )

            AmountTextFieldComponent(
                value = "123456789012345678,90",
                label = "Focused, horizontally scrolling amount",
                onValueChange = {},
                modifier = fieldModifier,
                currency = "₽",
                interactionSource = focusedInteractionSource
            )

            AmountTextFieldComponent(
                value = "12500,50",
                label = "Without currency",
                onValueChange = {},
                modifier = fieldModifier
            )

            AmountTextFieldComponent(
                value = "12500,50",
                label = "Disabled amount",
                onValueChange = {},
                modifier = fieldModifier,
                currency = "₽",
                isEnabled = false
            )

            AmountTextFieldComponent(
                value = "0",
                label = "Error from the screen",
                onValueChange = {},
                modifier = fieldModifier,
                currency = "₽",
                errorText = "Enter an amount greater than zero."
            )
        })
    })

    LaunchedEffect(focusedInteractionSource) {
        focusedInteractionSource.emit(FocusInteraction.Focus())
    }
}

@Preview(name = "Editable amount - Light", uiMode = Configuration.UI_MODE_NIGHT_NO, widthDp = 360)
@Preview(name = "Editable amount - Dark", uiMode = Configuration.UI_MODE_NIGHT_YES, widthDp = 360)
@Preview(
    name = "Editable amount - Light, font scale 1.3",
    uiMode = Configuration.UI_MODE_NIGHT_NO,
    widthDp = 360,
    fontScale = 1.3f
)
@Preview(
    name = "Editable amount - Dark, font scale 1.3",
    uiMode = Configuration.UI_MODE_NIGHT_YES,
    widthDp = 360,
    fontScale = 1.3f
)
@Composable
private fun EditableAmountTextFieldComponentPreview() {
    var amount by remember { mutableStateOf("12500,50") }
    var wholeAmount by remember { mutableStateOf("12500") }

    GroshTheme(content = {
        AmountTextFieldSurfaceComponentPreview(content = {
            AmountTextFieldComponent(
                value = amount,
                label = "Editable amount",
                onValueChange = { amount = it },
                modifier = Modifier.fillMaxWidth(),
                currency = "₽",
                supportingText = "Type, paste grouped digits, move the cursor, select, and clear.",
                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Next)
            )

            AmountTextFieldComponent(
                value = wholeAmount,
                label = "Currency without fractional units",
                onValueChange = { wholeAmount = it },
                modifier = Modifier.fillMaxWidth(),
                currency = "¥",
                maxFractionDigits = 0,
                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Done)
            )
        })
    })
}

@Composable
private fun AmountTextFieldSurfaceComponentPreview(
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
