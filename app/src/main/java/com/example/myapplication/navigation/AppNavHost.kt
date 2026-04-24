package com.example.myapplication.navigation

import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.myapplication.BuildConfig
import com.example.myapplication.feature.cart.CartScreen
import com.example.myapplication.feature.debug.SheetGalleryScreen
import com.example.myapplication.feature.home.HomeScreen
import com.example.myapplication.feature.shop.ShopScreen
import com.example.myapplication.feature.store.StoreScreen
import com.example.myapplication.feature.you.YouScreen
import com.example.myapplication.ui.components.FloatingNavBar
import com.example.myapplication.ui.components.FloatingSearchBar
import com.example.myapplication.ui.theme.WW
import dev.chrisbanes.haze.HazeState
import dev.chrisbanes.haze.hazeSource

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun AppNavHost(
    navController: NavHostController,
    navigator: AppNavigatorImpl,
    modifier: Modifier = Modifier,
) {
    LaunchedEffect(navigator) {
        navigator.navigationCommands.collect { command ->
            when (command) {
                is NavigationCommand.NavigateTo -> navController.navigate(command.destination.route) {
                    popUpTo(navController.graph.findStartDestination().id) {
                        saveState = true
                    }
                    launchSingleTop = true
                    restoreState = true
                }
                is NavigationCommand.Back -> navController.popBackStack()
            }
        }
    }

    val hazeState = remember { HazeState() }
    var isScrolling by remember { mutableStateOf(false) }
    val blurRadius by animateDpAsState(
        targetValue = if (isScrolling) 12.dp else 24.dp,
        animationSpec = tween(durationMillis = 150),
        label = "blurRadius",
    )

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(WW.Bg),
    ) {
        // Content layer — haze source for glass elements
        NavHost(
            navController = navController,
            startDestination = AppDestinations.HOME.route,
            modifier = Modifier
                .fillMaxSize()
                .hazeSource(hazeState),
        ) {
            composable(AppDestinations.HOME.route) {
                HomeScreen(hazeState, onScrollingChanged = { isScrolling = it })
            }
            composable(AppDestinations.SHOP.route) { ShopScreen(hazeState, onScrollingChanged = { isScrolling = it }) }
            composable(AppDestinations.YOU.route) { YouScreen() }
            composable(AppDestinations.STORE.route) { StoreScreen() }
            composable(AppDestinations.CART.route) { CartScreen() }
            if (BuildConfig.DEBUG) {
                composable("debug/sheets") { SheetGalleryScreen(hazeState) }
            }
        }

        // Floating search bar (top) — long-press to open Sheet Gallery in debug
        FloatingSearchBar(
            hazeState = hazeState,
            blurRadius = blurRadius,
            modifier = Modifier
                .align(Alignment.TopCenter)
                .padding(start = 16.dp, end = 16.dp, top = 60.dp)
                .then(
                    if (BuildConfig.DEBUG) {
                        Modifier.combinedClickable(
                            onClick = {},
                            onLongClick = {
                                navController.navigate("debug/sheets") {
                                    launchSingleTop = true
                                }
                            },
                        )
                    } else {
                        Modifier
                    }
                ),
        )

        // Floating nav bar (bottom)
        FloatingNavBar(
            navController = navController,
            navigator = navigator,
            hazeState = hazeState,
            blurRadius = blurRadius,
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(14.dp),
        )
    }
}
