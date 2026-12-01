package dev.emoritz.grosh.ui.compose

import android.content.res.Configuration
import androidx.annotation.StringRes
import androidx.compose.animation.EnterTransition
import androidx.compose.animation.ExitTransition
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.IntState
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import dev.emoritz.grosh.R
import dev.emoritz.grosh.ui.compose.navigation.NavigationRoutes
import dev.emoritz.grosh.ui.compose.tabs.NavigationTab
import dev.emoritz.grosh.ui.compose.tabs.NavigationTabBarComponent
import dev.emoritz.grosh.ui.theme.GroshTheme
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.filter

/**
 * Root layout with the app navigation host and floating tab bar.
 */
@Composable
fun MainComponent(modifier: Modifier = Modifier) {
    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route
    val selectedTab = NavigationTab.entries.firstOrNull { it.route == currentRoute }

    val tabBarHeight = remember { mutableIntStateOf(0) }
    val tabScrollToTopRequestsFlow = remember {
        MutableSharedFlow<NavigationTab>(extraBufferCapacity = 1)
    }

    Scaffold(modifier = modifier.fillMaxSize()) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .consumeWindowInsets(innerPadding)
        ) {
            MainNavHostComponent(
                navController = navController,
                tabBarHeight = tabBarHeight,
                tabScrollToTopRequestsFlow = tabScrollToTopRequestsFlow,
                modifier = Modifier.fillMaxSize()
            )

            if (selectedTab != null) {
                NavigationTabBarComponent(
                    selectedTab = selectedTab,
                    onTabClick = { tab ->
                        if (tab == selectedTab) {
                            tabScrollToTopRequestsFlow.tryEmit(tab)
                        } else {
                            navController.navigate(tab.route) {
                                popUpTo(NavigationRoutes.HOME) { saveState = true }
                                launchSingleTop = true
                                restoreState = true
                            }
                        }
                    },
                    onAddOperationClick = {
                        navController.navigate(NavigationRoutes.NEW_OPERATION) {
                            launchSingleTop = true
                        }
                    },
                    modifier = Modifier
                        .align(Alignment.BottomCenter)
                        .onSizeChanged { tabBarHeight.intValue = it.height }
                        .padding(bottom = 16.dp)
                )
            }
        }
    }
}

/**
 * Navigation host for the top-level sections and the new operation destination.
 */
@Composable
private fun MainNavHostComponent(
    navController: NavHostController,
    tabBarHeight: IntState,
    tabScrollToTopRequestsFlow: MutableSharedFlow<NavigationTab>,
    modifier: Modifier = Modifier
) {
    NavHost(
        navController = navController,
        startDestination = NavigationRoutes.HOME,
        modifier = modifier,
        enterTransition = {
            if (targetState.destination.route == NavigationRoutes.NEW_OPERATION) {
                slideInVertically(initialOffsetY = { it })
            } else {
                fadeIn()
            }
        },
        exitTransition = {
            if (targetState.destination.route == NavigationRoutes.NEW_OPERATION) {
                ExitTransition.None
            } else {
                fadeOut()
            }
        },
        popEnterTransition = {
            if (initialState.destination.route == NavigationRoutes.NEW_OPERATION) {
                EnterTransition.None
            } else {
                fadeIn()
            }
        },
        popExitTransition = {
            if (initialState.destination.route == NavigationRoutes.NEW_OPERATION) {
                slideOutVertically(targetOffsetY = { it })
            } else {
                fadeOut()
            }
        },
        predictivePopEnterTransition = {
            if (initialState.destination.route == NavigationRoutes.NEW_OPERATION) {
                EnterTransition.None
            } else {
                fadeIn()
            }
        },
        predictivePopExitTransition = {
            if (initialState.destination.route == NavigationRoutes.NEW_OPERATION) {
                slideOutVertically(targetOffsetY = { it })
            } else {
                fadeOut()
            }
        }
    ) {
        NavigationTab.entries.forEach { tab ->
            composable(tab.route) {
                val bottomPadding = with(LocalDensity.current) {
                    tabBarHeight.intValue.toDp()
                }

                SectionPlaceholderComponent(
                    tab = tab,
                    bottomPadding = bottomPadding,
                    tabScrollToTopRequestsFlow = tabScrollToTopRequestsFlow
                )
            }
        }

        composable(NavigationRoutes.NEW_OPERATION) {
            NewOperationPlaceholderComponent(
                onClose = { navController.popBackStack(NavigationRoutes.NEW_OPERATION, inclusive = true) }
            )
        }
    }
}

/**
 * Full-screen new operation placeholder with a modal top bar.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun NewOperationPlaceholderComponent(
    onClose: () -> Unit,
    modifier: Modifier = Modifier
) {
    val colors = GroshTheme.colors

    Box(modifier = modifier.fillMaxSize().background(colors.screenBackground)) {
        TopAppBar(
            title = {
                Text(
                    text = stringResource(R.string.navigation_new_operation),
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            },
            navigationIcon = {
                IconButton(onClick = onClose) {
                    Icon(
                        painter = painterResource(R.drawable.ic_close),
                        contentDescription = null
                    )
                }
            },
            colors = TopAppBarDefaults.topAppBarColors(
                containerColor = colors.screenBackground,
                navigationIconContentColor = colors.primaryText,
                titleContentColor = colors.primaryText
            )
        )
    }
}

/**
 * Scrollable placeholder for a top-level section with space beneath the floating tab bar.
 */
@Composable
private fun SectionPlaceholderComponent(
    tab: NavigationTab,
    bottomPadding: Dp,
    tabScrollToTopRequestsFlow: MutableSharedFlow<NavigationTab>,
    modifier: Modifier = Modifier
) {
    val listState = rememberLazyListState()

    LaunchedEffect(tab, tabScrollToTopRequestsFlow) {
        tabScrollToTopRequestsFlow.filter { it == tab }.collectLatest {
            listState.animateScrollToItem(0)
        }
    }

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        state = listState,
        contentPadding = PaddingValues(bottom = bottomPadding)
    ) {
        item {
            DestinationPlaceholderComponent(
                titleRes = tab.titleRes,
                modifier = Modifier.fillParentMaxSize()
            )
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
