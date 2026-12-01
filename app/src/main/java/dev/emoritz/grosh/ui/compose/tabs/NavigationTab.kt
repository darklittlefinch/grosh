package dev.emoritz.grosh.ui.compose.tabs

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import dev.emoritz.grosh.R

/**
 * Top-level navigation destination with its title and tab icon.
 */
enum class NavigationTab(
    val route: String,
    @StringRes val titleRes: Int,
    @DrawableRes val iconRes: Int
) {

    HOME(
        route = "home",
        titleRes = R.string.navigation_home,
        iconRes = R.drawable.ic_home
    ),
    STATISTICS(
        route = "statistics",
        titleRes = R.string.navigation_statistics,
        iconRes = R.drawable.ic_statistics
    ),
    HISTORY(
        route = "history",
        titleRes = R.string.navigation_history,
        iconRes = R.drawable.ic_history
    ),
    PROFILE(
        route = "profile",
        titleRes = R.string.navigation_profile,
        iconRes = R.drawable.ic_profile
    )
}
