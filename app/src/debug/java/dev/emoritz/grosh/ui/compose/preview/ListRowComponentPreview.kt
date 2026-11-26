package dev.emoritz.grosh.ui.compose.preview

import android.content.res.Configuration
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import dev.emoritz.grosh.R
import dev.emoritz.grosh.ui.compose.cards.CardComponent
import dev.emoritz.grosh.ui.compose.lists.ListRowComponent
import dev.emoritz.grosh.ui.compose.lists.ListRowPosition
import dev.emoritz.grosh.ui.compose.switches.SwitchComponent
import dev.emoritz.grosh.ui.theme.GroshTheme
import dev.emoritz.grosh.ui.theme.dimensions.GroshDimensions
import dev.emoritz.grosh.ui.theme.extensions.rowAmount

@Preview(name = "List rows - Light", uiMode = Configuration.UI_MODE_NIGHT_NO, widthDp = 360)
@Preview(name = "List rows - Dark", uiMode = Configuration.UI_MODE_NIGHT_YES, widthDp = 360)
@Preview(
    name = "List rows - Light, font scale 1.3",
    uiMode = Configuration.UI_MODE_NIGHT_NO,
    widthDp = 360,
    fontScale = 1.3f
)
@Preview(
    name = "List rows - Dark, font scale 1.3",
    uiMode = Configuration.UI_MODE_NIGHT_YES,
    widthDp = 360,
    fontScale = 1.3f
)
@Composable
private fun ListRowComponentPreview() {
    var isBalanceVisible by remember { mutableStateOf(true) }

    GroshTheme(content = {
        Surface(color = GroshTheme.colors.screenBackground) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(GroshDimensions.contentPadding),
                verticalArrangement = Arrangement.spacedBy(GroshDimensions.contentPadding)
            ) {
                CardComponent(content = {
                    Column(
                        modifier = Modifier.padding(GroshDimensions.listContentPadding),
                        verticalArrangement = Arrangement.spacedBy(GroshDimensions.spacingUnit)
                    ) {
                        ListRowComponent(
                            headlineContent = { Text("Продукты") },
                            position = ListRowPosition.FIRST,
                            supportingContent = { Text("Супермаркет") },
                            leadingContent = {
                                Icon(
                                    painter = painterResource(R.drawable.ic_trending_down),
                                    contentDescription = null
                                )
                            },
                            trailingContent = {
                                Text(
                                    text = "−1 250 ₽",
                                    style = MaterialTheme.typography.rowAmount,
                                    color = GroshTheme.colors.expense
                                )
                            },
                            onClick = {}
                        )

                        ListRowComponent(
                            headlineContent = { Text("Зарплата") },
                            position = ListRowPosition.MIDDLE,
                            leadingContent = {
                                Icon(
                                    painter = painterResource(R.drawable.ic_trending_up),
                                    contentDescription = null
                                )
                            },
                            trailingContent = {
                                Text(
                                    text = "+85 000 ₽",
                                    style = MaterialTheme.typography.rowAmount,
                                    color = GroshTheme.colors.income
                                )
                            },
                            onClick = {}
                        )

                        ListRowComponent(
                            headlineContent = { Text("Транспорт") },
                            position = ListRowPosition.MIDDLE,
                            supportingContent = { Text("Метро") },
                            leadingContent = {
                                Icon(
                                    painter = painterResource(R.drawable.ic_trending_down),
                                    contentDescription = null
                                )
                            },
                            trailingContent = {
                                Text(
                                    text = "−70 ₽",
                                    style = MaterialTheme.typography.rowAmount,
                                    color = GroshTheme.colors.expense
                                )
                            },
                            onClick = {}
                        )

                        ListRowComponent(
                            headlineContent = { Text("Изменение бюджета") },
                            position = ListRowPosition.LAST,
                            trailingContent = {
                                Text(
                                    text = "+2 000 ₽",
                                    style = MaterialTheme.typography.rowAmount,
                                    color = GroshTheme.colors.primaryText
                                )
                            }
                        )
                    }
                })

                CardComponent(content = {
                    Column(modifier = Modifier.padding(GroshDimensions.listContentPadding)) {
                        ListRowComponent(
                            headlineContent = { Text("Показывать баланс") },
                            trailingContent = {
                                SwitchComponent(
                                    isChecked = isBalanceVisible,
                                    onCheckedChange = { isBalanceVisible = it }
                                )
                            }
                        )
                    }
                })
            }
        }
    })
}
