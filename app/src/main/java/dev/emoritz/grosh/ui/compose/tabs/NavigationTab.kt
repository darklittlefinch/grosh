package dev.emoritz.grosh.ui.compose.tabs

import androidx.annotation.DrawableRes
import dev.emoritz.grosh.R

/**
 * Selectable top-level section with its icon.
 */
enum class NavigationTab(
    @DrawableRes val iconRes: Int
) {

    HOME(R.drawable.ic_home),
    STATISTICS(R.drawable.ic_statistics),
    HISTORY(R.drawable.ic_history),
    PROFILE(R.drawable.ic_profile)
}
