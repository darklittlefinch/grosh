package dev.emoritz.grosh.ui.compose.sheets

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.unit.dp
import dev.emoritz.grosh.ui.theme.GroshTheme
import dev.emoritz.grosh.ui.theme.dimensions.GroshDimensions

private const val SHEET_MAX_HEIGHT_FRACTION = 0.9f

/**
 * Modal sheet with a fixed title, scrollable column content, and optional full-width footer.
 * The caller owns visibility and removes the sheet in [onDismissRequest].
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BottomSheetComponent(
    title: String,
    onDismissRequest: () -> Unit,
    content: @Composable ColumnScope.() -> Unit,
    modifier: Modifier = Modifier,
    footer: @Composable (() -> Unit)? = null
) {
    val colors = GroshTheme.colors
    val windowHeight = LocalConfiguration.current.screenHeightDp.dp
    val topGap = windowHeight * (1f - SHEET_MAX_HEIGHT_FRACTION)
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)

    ModalBottomSheet(
        onDismissRequest = onDismissRequest,
        modifier = modifier,
        sheetState = sheetState,
        containerColor = colors.cardBackground,
        contentColor = colors.primaryText
    ) {
        // Keep the native drag anchors relative to the full window height.
        BoxWithConstraints {
            val contentMaxHeight = (maxHeight - topGap).coerceAtLeast(0.dp)

            BottomSheetContentComponent(
                title = title,
                content = content,
                footer = footer,
                modifier = Modifier.heightIn(max = contentMaxHeight)
            )
        }
    }
}

/**
 * Shared sheet layout with a scrollable body between the title and footer.
 */
@Composable
private fun BottomSheetContentComponent(
    title: String,
    content: @Composable ColumnScope.() -> Unit,
    footer: @Composable (() -> Unit)?,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier.fillMaxWidth()) {
        Text(
            text = title,
            modifier = Modifier.padding(
                start = GroshDimensions.contentPadding,
                end = GroshDimensions.contentPadding,
                bottom = GroshDimensions.contentPadding
            ),
            style = MaterialTheme.typography.titleLarge
        )

        Column(
            modifier = Modifier
                .weight(1f, fill = false)
                .fillMaxWidth()
                .verticalScroll(rememberScrollState())
                .padding(bottom = GroshDimensions.listContentPadding),
            content = content
        )

        if (footer != null) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(GroshDimensions.contentPadding),
                propagateMinConstraints = true
            ) {
                footer()
            }
        }
    }
}
