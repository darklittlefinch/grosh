package dev.emoritz.grosh.ui.compose

import android.content.res.Configuration
import androidx.annotation.StringRes
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import dev.emoritz.grosh.R
import dev.emoritz.grosh.ui.theme.GroshTheme

private const val HOME_ROUTE = "home"
private const val STATISTICS_ROUTE = "statistics"
private const val HISTORY_ROUTE = "history"
private const val PROFILE_ROUTE = "profile"
private const val NEW_OPERATION_ROUTE = "new_operation"

/**
 * Root layout and navigation host for the app's primary destinations.
 */
@Composable
fun MainComponent(modifier: Modifier = Modifier) {
    val navController = rememberNavController()

    Scaffold(modifier = modifier.fillMaxSize()) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = HOME_ROUTE,
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .consumeWindowInsets(innerPadding)
        ) {
            composable(HOME_ROUTE) {
                DestinationPlaceholderComponent(R.string.navigation_home)
            }

            composable(STATISTICS_ROUTE) {
                DestinationPlaceholderComponent(R.string.navigation_statistics)
            }

            composable(HISTORY_ROUTE) {
                DestinationPlaceholderComponent(R.string.navigation_history)
            }

            composable(PROFILE_ROUTE) {
                DestinationPlaceholderComponent(R.string.navigation_profile)
            }

            composable(NEW_OPERATION_ROUTE) {
                DestinationPlaceholderComponent(R.string.navigation_new_operation)
            }
        }
    }
}

/**
 * Temporary title-only content for a navigation destination.
 */
@Composable
private fun DestinationPlaceholderComponent(
    @StringRes titleRes: Int,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = stringResource(titleRes),
            color = GroshTheme.colors.primaryText,
            style = MaterialTheme.typography.headlineMedium
        )
    }
}

@Preview(name = "Light", uiMode = Configuration.UI_MODE_NIGHT_NO, showBackground = true)
@Preview(name = "Dark", uiMode = Configuration.UI_MODE_NIGHT_YES, showBackground = true)
@Composable
private fun MainPreviewComponent() {
    GroshTheme(content = {
        MainComponent()
    })
}
