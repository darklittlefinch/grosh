package dev.emoritz.grosh.ui.compose.preview

import android.content.res.Configuration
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
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import dev.emoritz.grosh.ui.compose.buttons.PrimaryButtonComponent
import dev.emoritz.grosh.ui.compose.fields.PinCellComponent
import dev.emoritz.grosh.ui.theme.GroshTheme
import dev.emoritz.grosh.ui.theme.dimensions.GroshDimensions

private const val PREVIEW_PIN_LENGTH = 4

@Preview(name = "PIN cells - Light", uiMode = Configuration.UI_MODE_NIGHT_NO, widthDp = 360)
@Preview(name = "PIN cells - Dark", uiMode = Configuration.UI_MODE_NIGHT_YES, widthDp = 360)
@Composable
private fun PinCellComponentPreview() {
    GroshTheme(content = {
        val colors = GroshTheme.colors

        Surface(color = colors.screenBackground, contentColor = colors.primaryText) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(GroshDimensions.contentPadding),
                verticalArrangement = Arrangement.spacedBy(GroshDimensions.contentPadding)
            ) {
                PinCellRowComponentPreview(label = "Empty", filledCount = 0)

                PinCellRowComponentPreview(label = "Focused", filledCount = 0, focusedIndex = 0)

                PinCellRowComponentPreview(
                    label = "Partially filled",
                    filledCount = 2,
                    focusedIndex = 2
                )

                PinCellRowComponentPreview(label = "Filled", filledCount = PREVIEW_PIN_LENGTH)

                PinCellRowComponentPreview(
                    label = "Error",
                    filledCount = PREVIEW_PIN_LENGTH,
                    hasError = true
                )

                PinCellRowComponentPreview(
                    label = "Disabled",
                    filledCount = 2,
                    focusedIndex = 2,
                    isEnabled = false
                )
            }
        }
    })
}

@Preview(
    name = "Animated PIN cells - Light",
    uiMode = Configuration.UI_MODE_NIGHT_NO,
    widthDp = 360
)
@Preview(
    name = "Animated PIN cells - Dark",
    uiMode = Configuration.UI_MODE_NIGHT_YES,
    widthDp = 360
)
@Composable
private fun AnimatedPinCellComponentPreview() {
    var filledCount by remember { mutableIntStateOf(0) }
    val actionText = if (filledCount < PREVIEW_PIN_LENGTH) "Fill next cell" else "Clear cells"

    GroshTheme(content = {
        Surface(
            color = GroshTheme.colors.screenBackground,
            contentColor = GroshTheme.colors.primaryText
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(GroshDimensions.contentPadding),
                verticalArrangement = Arrangement.spacedBy(GroshDimensions.contentPadding)
            ) {
                PinCellRowComponentPreview(
                    label = "Use interactive preview to fill and clear cells",
                    filledCount = filledCount,
                    focusedIndex = filledCount.takeIf { it < PREVIEW_PIN_LENGTH }
                )

                PrimaryButtonComponent(
                    text = actionText,
                    onClick = { filledCount = (filledCount + 1) % (PREVIEW_PIN_LENGTH + 1) }
                )
            }
        }
    })
}

@Composable
private fun PinCellRowComponentPreview(
    label: String,
    filledCount: Int,
    modifier: Modifier = Modifier,
    focusedIndex: Int? = null,
    hasError: Boolean = false,
    isEnabled: Boolean = true
) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(GroshDimensions.listContentPadding)
    ) {
        Text(text = label, style = MaterialTheme.typography.bodyMedium)

        Row(horizontalArrangement = Arrangement.spacedBy(GroshDimensions.listContentPadding)) {
            repeat(PREVIEW_PIN_LENGTH) { index ->
                PinCellComponent(
                    isFilled = index < filledCount,
                    isFocused = index == focusedIndex,
                    hasError = hasError,
                    isEnabled = isEnabled
                )
            }
        }
    }
}
