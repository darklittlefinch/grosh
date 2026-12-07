package dev.emoritz.grosh.ui.compose.lists

import androidx.compose.foundation.clickable
import androidx.compose.material3.ListItem
import androidx.compose.material3.ListItemDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import dev.emoritz.grosh.ui.theme.GroshTheme

/**
 * Section list row with position-based corners and optional content and action slots.
 */
@Composable
fun ListRowComponent(
    headlineContent: @Composable () -> Unit,
    modifier: Modifier = Modifier,
    position: ListRowPosition = ListRowPosition.SINGLE,
    supportingContent: @Composable (() -> Unit)? = null,
    leadingContent: @Composable (() -> Unit)? = null,
    trailingContent: @Composable (() -> Unit)? = null,
    onClick: (() -> Unit)? = null
) {
    val themeColors = GroshTheme.colors
    val colors = ListItemDefaults.colors(containerColor = themeColors.listItemBackground)
    val clickModifier = onClick?.let { Modifier.clickable(onClick = it) } ?: Modifier

    ListItem(
        headlineContent = headlineContent,
        modifier = modifier
            .clip(position.shape)
            .then(clickModifier),
        supportingContent = supportingContent,
        leadingContent = leadingContent,
        trailingContent = trailingContent,
        colors = colors
    )
}
