package dev.emoritz.grosh.ui.compose.fields

import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsFocusedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.text.selection.LocalTextSelectionColors
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.VisualTransformation
import dev.emoritz.grosh.R
import dev.emoritz.grosh.ui.theme.dimensions.GroshDimensions
import dev.emoritz.grosh.ui.theme.shapes.GroshShapes

private const val INVALID_MAX_LENGTH_MESSAGE = "maxLength must be at least zero"

/**
 * Outlined text field with a floating label, supporting text, error, counter, and clear action.
 * A nonblank [errorText] marks an error and replaces [supportingText].
 * [maxLength] limits user edits in UTF-16 code units, matching Compose's native length filter.
 * The default [Int.MAX_VALUE] leaves input unrestricted and hides the counter.
 */
@Composable
fun TextFieldComponent(
    value: String,
    label: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    isEnabled: Boolean = true,
    isReadOnly: Boolean = false,
    isSingleLine: Boolean = true,
    placeholder: String? = null,
    supportingText: String? = null,
    errorText: String? = null,
    maxLength: Int = Int.MAX_VALUE,
    hasCounter: Boolean = true,
    hasClearButton: Boolean = true,
    keyboardOptions: KeyboardOptions = KeyboardOptions.Default,
    keyboardActions: KeyboardActions = KeyboardActions.Default,
    interactionSource: MutableInteractionSource? = null
) {
    require(maxLength >= 0) { INVALID_MAX_LENGTH_MESSAGE }

    val fieldInteractionSource = interactionSource ?: remember { MutableInteractionSource() }
    val isFocused by fieldInteractionSource.collectIsFocusedAsState()
    val hasError = errorText.isNullOrBlank().not()
    val hasClearAction = hasClearButton && isEnabled && isReadOnly.not() &&
        isFocused && value.isNotEmpty()

    val resolvedSupportingText = if (hasError) errorText else supportingText
    val hasLengthLimit = maxLength < Int.MAX_VALUE
    val counterText = if (hasCounter && hasLengthLimit) "${value.length} / $maxLength" else null
    val hasSupportingText = resolvedSupportingText.isNullOrBlank().not() || counterText != null

    val colors = OutlinedTextFieldDefaults.colors()
    val typography = MaterialTheme.typography

    val textColor = when {
        isEnabled.not() -> colors.disabledTextColor
        hasError -> colors.errorTextColor
        isFocused -> colors.focusedTextColor
        else -> colors.unfocusedTextColor
    }
    val textStyle = typography.bodyLarge.copy(color = textColor)
    val cursorColor = if (hasError) colors.errorCursorColor else colors.cursorColor

    val labelTopPadding = with(LocalDensity.current) {
        typography.bodySmall.lineHeight.toDp() / 2
    }
    val unfocusedBorderWidth = if (hasError && isEnabled) {
        GroshDimensions.emphasizedBorderWidth
    } else {
        GroshDimensions.borderWidth
    }

    CompositionLocalProvider(LocalTextSelectionColors provides colors.textSelectionColors) {
        BasicTextField(
            value = value,
            onValueChange = { newValue ->
                val isWithinLimit = newValue.length <= maxLength
                val isReducingOverflow = newValue.length < value.length

                if (isWithinLimit || isReducingOverflow) {
                    onValueChange(newValue)
                }
            },
            modifier = modifier
                .padding(top = labelTopPadding)
                .defaultMinSize(
                    minWidth = OutlinedTextFieldDefaults.MinWidth,
                    minHeight = GroshDimensions.controlMinHeight
                ),
            enabled = isEnabled,
            readOnly = isReadOnly,
            textStyle = textStyle,
            cursorBrush = SolidColor(cursorColor),
            keyboardOptions = keyboardOptions,
            keyboardActions = keyboardActions,
            singleLine = isSingleLine,
            interactionSource = fieldInteractionSource,
            decorationBox = { innerTextField ->
                OutlinedTextFieldDefaults.DecorationBox(
                    value = value,
                    innerTextField = innerTextField,
                    enabled = isEnabled,
                    singleLine = isSingleLine,
                    visualTransformation = VisualTransformation.None,
                    interactionSource = fieldInteractionSource,
                    isError = hasError,
                    label = { Text(text = label) },
                    placeholder = if (placeholder != null) {
                        { Text(text = placeholder) }
                    } else {
                        null
                    },
                    trailingIcon = if (hasClearAction) {
                        { TextFieldClearButtonComponent(onClick = { onValueChange("") }) }
                    } else {
                        null
                    },
                    supportingText = if (hasSupportingText) {
                        {
                            TextFieldSupportingTextComponent(
                                text = resolvedSupportingText,
                                counterText = counterText
                            )
                        }
                    } else {
                        null
                    },
                    colors = colors,
                    container = {
                        OutlinedTextFieldDefaults.Container(
                            enabled = isEnabled,
                            isError = hasError,
                            interactionSource = fieldInteractionSource,
                            colors = colors,
                            shape = GroshShapes.medium,
                            focusedBorderThickness = GroshDimensions.emphasizedBorderWidth,
                            unfocusedBorderThickness = unfocusedBorderWidth
                        )
                    }
                )
            }
        )
    }
}

/**
 * Supporting text row with an optional trailing character counter.
 */
@Composable
private fun TextFieldSupportingTextComponent(
    text: String?,
    counterText: String?,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(GroshDimensions.listContentPadding)
    ) {
        if (text.isNullOrBlank().not()) {
            Text(text = text.orEmpty(), modifier = Modifier.weight(1f))
        } else {
            Spacer(modifier = Modifier.weight(1f))
        }

        if (counterText != null) {
            Text(text = counterText, maxLines = 1)
        }
    }
}

/**
 * Native clear action with a circular cross icon and a 48 dp touch target.
 */
@Composable
private fun TextFieldClearButtonComponent(
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val icon = painterResource(R.drawable.ic_cancel)

    IconButton(
        onClick = onClick,
        modifier = modifier.size(GroshDimensions.minimumTouchTargetSize),
        shape = GroshShapes.full
    ) {
        Icon(
            painter = icon,
            contentDescription = null,
            modifier = Modifier.size(GroshDimensions.iconSize)
        )
    }
}
