package dev.emoritz.grosh.ui.compose.preview

import android.content.res.Configuration
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import dev.emoritz.grosh.ui.compose.tabs.NavigationTab
import dev.emoritz.grosh.ui.compose.tabs.NavigationTabBarComponent
import dev.emoritz.grosh.ui.theme.GroshTheme
import dev.emoritz.grosh.ui.theme.dimensions.GroshDimensions

@Preview(name = "Navigation Tab Bar - Light", uiMode = Configuration.UI_MODE_NIGHT_NO, widthDp = 360)
@Preview(name = "Navigation Tab Bar - Dark", uiMode = Configuration.UI_MODE_NIGHT_YES, widthDp = 360)
@Composable
private fun NavigationTabBarComponentPreview() {
    GroshTheme(content = {
        Surface(color = GroshTheme.colors.screenBackground) {
            Column(
                modifier = Modifier.padding(vertical = GroshDimensions.contentPadding),
                verticalArrangement = Arrangement.spacedBy(GroshDimensions.contentPadding)
            ) {
                NavigationTab.entries.forEach { initialTab ->
                    var selectedTab by remember { mutableStateOf(initialTab) }

                    NavigationTabBarComponent(
                        selectedTab = selectedTab,
                        onTabClick = { selectedTab = it },
                        onAddOperationClick = {}
                    )
                }
            }
        }
    })
}
