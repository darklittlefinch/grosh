package dev.emoritz.grosh.ui.compose.tabs

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import dev.emoritz.grosh.R
import dev.emoritz.grosh.ui.compose.navigation.NavigationRoutes

/**
 * Top-level navigation destination with its title and tab icon.
 */
enum class NavigationTab(
    val route: String,
    @StringRes val titleRes: Int,
    @DrawableRes val iconRes: Int
) {

    HOME(
        route = NavigationRoutes.HOME,
        titleRes = R.string.navigation_home,
        iconRes = R.drawable.ic_home
    ),
    STATISTICS(
        route = NavigationRoutes.STATISTICS,
        titleRes = R.string.navigation_statistics,
        iconRes = R.drawable.ic_statistics
    ),
    HISTORY(
        route = NavigationRoutes.HISTORY,
        titleRes = R.string.navigation_history,
        iconRes = R.drawable.ic_history
    ),
    PROFILE(
        route = NavigationRoutes.PROFILE,
        titleRes = R.string.navigation_profile,
        iconRes = R.drawable.ic_profile
    )
}
