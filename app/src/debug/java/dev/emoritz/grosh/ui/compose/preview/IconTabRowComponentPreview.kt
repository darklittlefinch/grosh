package dev.emoritz.grosh.ui.compose.preview

import android.content.res.Configuration
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import dev.emoritz.grosh.R
import dev.emoritz.grosh.ui.compose.tabs.IconTabRowComponent
import dev.emoritz.grosh.ui.theme.GroshTheme
import dev.emoritz.grosh.ui.theme.dimensions.GroshDimensions

@Preview(name = "Tabs - Light", uiMode = Configuration.UI_MODE_NIGHT_NO, widthDp = 360)
@Preview(name = "Tabs - Dark", uiMode = Configuration.UI_MODE_NIGHT_YES, widthDp = 360)
@Preview(
    name = "Tabs - Light, font scale 1.3",
    uiMode = Configuration.UI_MODE_NIGHT_NO,
    widthDp = 360,
    fontScale = 1.3f
)
@Preview(
    name = "Tabs - Dark, font scale 1.3",
    uiMode = Configuration.UI_MODE_NIGHT_YES,
    widthDp = 360,
    fontScale = 1.3f
)
@Composable
private fun IconTabRowComponentPreview() {
    val labels = listOf("Расходы", "Доходы")

    GroshTheme(content = {
        Surface(color = GroshTheme.colors.screenBackground) {
            Column(
                modifier = Modifier.padding(GroshDimensions.contentPadding),
                verticalArrangement = Arrangement.spacedBy(GroshDimensions.contentPadding)
            ) {
                labels.indices.forEach { initialIndex ->
                    var selectedIndex by remember { mutableIntStateOf(initialIndex) }

                    IconTabRowComponent(
                        labels = labels,
                        selectedTabIndex = selectedIndex,
                        onTabSelected = { selectedIndex = it },
                        tabIcon = { index, _ ->
                            val icon = if (index == 0) {
                                R.drawable.ic_trending_down
                            } else {
                                R.drawable.ic_trending_up
                            }

                            painterResource(icon)
                        }
                    )
                }
            }
        }
    })
}
