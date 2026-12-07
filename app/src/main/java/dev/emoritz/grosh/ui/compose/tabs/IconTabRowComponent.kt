package dev.emoritz.grosh.ui.compose.tabs

import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.PrimaryTabRow
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRowDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import dev.emoritz.grosh.ui.theme.GroshTheme
import dev.emoritz.grosh.ui.theme.dimensions.GroshDimensions

private val indicatorShape = RoundedCornerShape(topStartPercent = 50, topEndPercent = 50)

/**
 * Fixed primary tabs with an icon above each label and an underline below the selected label.
 * [selectedTabIndex] identifies an entry in [labels]. The caller owns the selection.
 */
@Composable
fun IconTabRowComponent(
    labels: List<String>,
    selectedTabIndex: Int,
    onTabSelected: (Int) -> Unit,
    tabIcon: @Composable (index: Int, isSelected: Boolean) -> Painter,
    modifier: Modifier = Modifier
) {
    val colors = GroshTheme.colors
    require(selectedTabIndex in labels.indices) { "Selected tab index must reference a label." }

    PrimaryTabRow(
        selectedTabIndex = selectedTabIndex,
        modifier = modifier,
        indicator = {
            TabRowDefaults.PrimaryIndicator(
                modifier = Modifier.tabIndicatorOffset(selectedTabIndex, matchContentSize = true),
                width = Dp.Unspecified,
                shape = indicatorShape
            )
        }
    ) {
        labels.forEachIndexed { index, label ->
            val isSelected = index == selectedTabIndex

            Tab(
                selected = isSelected,
                onClick = { onTabSelected(index) },
                selectedContentColor = colors.accent,
                unselectedContentColor = colors.secondaryText,
                icon = {
                    Icon(
                        painter = tabIcon(index, isSelected),
                        contentDescription = null,
                        modifier = Modifier.size(GroshDimensions.iconSize)
                    )
                },
                text = {
                    Text(
                        text = label,
                        style = MaterialTheme.typography.labelLarge,
                        textAlign = TextAlign.Center,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            )
        }
    }
}
