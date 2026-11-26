package dev.emoritz.grosh.ui.compose.preview

import android.content.res.Configuration
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import dev.emoritz.grosh.ui.compose.cards.CardComponent
import dev.emoritz.grosh.ui.theme.GroshTheme
import dev.emoritz.grosh.ui.theme.dimensions.GroshDimensions

@Preview(name = "Card - Light", uiMode = Configuration.UI_MODE_NIGHT_NO, widthDp = 360)
@Preview(name = "Card - Dark", uiMode = Configuration.UI_MODE_NIGHT_YES, widthDp = 360)
@Preview(
    name = "Card - Light, font scale 1.3",
    uiMode = Configuration.UI_MODE_NIGHT_NO,
    widthDp = 360,
    fontScale = 1.3f
)
@Preview(
    name = "Card - Dark, font scale 1.3",
    uiMode = Configuration.UI_MODE_NIGHT_YES,
    widthDp = 360,
    fontScale = 1.3f
)
@Composable
private fun CardComponentPreview() {
    GroshTheme(content = {
        Surface(color = GroshTheme.colors.screenBackground) {
            CardComponent(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(GroshDimensions.contentPadding),
                content = {
                    Column(
                        modifier = Modifier.padding(GroshDimensions.contentPadding),
                        verticalArrangement = Arrangement.spacedBy(GroshDimensions.spacingUnit)
                    ) {
                        Text(
                            text = "Основной",
                            style = MaterialTheme.typography.titleMedium
                        )

                        Text(text = "76 450,50 ₽", style = MaterialTheme.typography.headlineLarge)
                    }
                }
            )
        }
    })
}
