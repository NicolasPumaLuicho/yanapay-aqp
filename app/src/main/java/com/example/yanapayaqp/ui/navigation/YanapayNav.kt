package com.example.yanapayaqp.ui.navigation

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.FastOutLinearInEasing
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Explore
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Map
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.outlined.AutoAwesome
import androidx.compose.material.icons.outlined.Explore
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Map
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.yanapayaqp.MainActivity
import com.example.yanapayaqp.MainViewModel
import com.example.yanapayaqp.R
import com.example.yanapayaqp.data.Category
import com.example.yanapayaqp.data.Lang
import com.example.yanapayaqp.data.Places
import com.example.yanapayaqp.ui.screens.AssistantScreen
import com.example.yanapayaqp.ui.screens.DetailScreen
import com.example.yanapayaqp.ui.screens.ExploreScreen
import com.example.yanapayaqp.ui.screens.FavoritesScreen
import com.example.yanapayaqp.ui.screens.HomeScreen
import com.example.yanapayaqp.ui.screens.MapScreen
import com.example.yanapayaqp.ui.screens.RouteScreen
import com.example.yanapayaqp.ui.screens.SettingsScreen

object Routes {
    const val HOME = "home"
    const val EXPLORE = "explore?cat={cat}"
    const val MAP = "map?place={place}"
    const val FAVORITES = "favorites"
    const val DETAIL = "detail/{id}"
    const val ROUTE = "route"
    const val SETTINGS = "settings"
    const val ASSISTANT = "assistant"

    fun explore(category: Category? = null): String =
        if (category == null) "explore" else "explore?cat=${category.name}"

    fun map(placeId: String? = null): String =
        if (placeId == null) "map" else "map?place=$placeId"

    fun detail(id: String): String = "detail/$id"
}

private data class TabItem(
    val route: String,
    val labelRes: Int,
    val icon: ImageVector,
    val selectedIcon: ImageVector
)

private val tabs = listOf(
    TabItem(Routes.HOME, R.string.nav_home, Icons.Outlined.Home, Icons.Filled.Home),
    TabItem(Routes.explore(), R.string.nav_explore, Icons.Outlined.Explore, Icons.Filled.Explore),
    TabItem(Routes.MAP, R.string.nav_map, Icons.Outlined.Map, Icons.Filled.Map),
    TabItem(Routes.FAVORITES, R.string.nav_favorites, Icons.Outlined.FavoriteBorder, Icons.Filled.Favorite),
    TabItem(Routes.ASSISTANT, R.string.nav_assistant, Icons.Outlined.AutoAwesome, Icons.Filled.AutoAwesome)
)

private fun tabIndex(route: String?): Int? = when {
    route == null -> null
    route == Routes.HOME -> 0
    route.startsWith("explore") -> 1
    route.startsWith("map") -> 2
    route == Routes.FAVORITES -> 3
    route == Routes.ASSISTANT -> 4
    else -> null
}

@Composable
fun AppRoot(viewModel: MainViewModel, lang: Lang) {
    val navController = rememberNavController()
    val context = LocalContext.current
    val favorites by viewModel.favorites.collectAsStateWithLifecycle()
    val routeIds by viewModel.routeIds.collectAsStateWithLifecycle()
    val routePlaces by viewModel.routePlaces.collectAsStateWithLifecycle()
    val theme by viewModel.theme.collectAsStateWithLifecycle()
    val chatMessages by viewModel.chat.collectAsStateWithLifecycle()
    val chatStatus by viewModel.chatState.collectAsStateWithLifecycle()
    val summaryStatus by viewModel.summaryState.collectAsStateWithLifecycle()
    val routeSummary by viewModel.routeSummary.collectAsStateWithLifecycle()

    LaunchedEffect(navController) {
        val activity = context as? MainActivity
        val placeId = activity?.intent?.getStringExtra(MainActivity.EXTRA_PLACE_ID)
        if (placeId != null) {
            activity.intent.removeExtra(MainActivity.EXTRA_PLACE_ID)
            if (Places.find(placeId) != null) {
                navController.navigate(Routes.detail(placeId))
            }
        }
    }

    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route
    val showBar = currentRoute == Routes.HOME ||
        currentRoute?.startsWith("explore") == true ||
        currentRoute?.startsWith("map") == true ||
        currentRoute == Routes.FAVORITES ||
        currentRoute == Routes.ASSISTANT

    Scaffold(
        contentWindowInsets = WindowInsets(0, 0, 0, 0),
        bottomBar = {
            AnimatedVisibility(
                visible = showBar,
                enter = slideInVertically(tween(380, easing = FastOutSlowInEasing)) { it / 2 } +
                    fadeIn(tween(240)),
                exit = slideOutVertically(tween(300, easing = FastOutLinearInEasing)) { it / 2 } +
                    fadeOut(tween(180))
            ) {
                Surface(
                    color = MaterialTheme.colorScheme.surfaceContainerHigh.copy(alpha = 0.97f),
                    shape = RoundedCornerShape(28.dp),
                    shadowElevation = 14.dp,
                    border = BorderStroke(
                        1.dp,
                        MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.45f)
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .navigationBarsPadding()
                        .padding(horizontal = 14.dp, vertical = 8.dp)
                ) {
                    NavigationBar(
                        containerColor = Color.Transparent,
                        tonalElevation = 0.dp,
                        windowInsets = WindowInsets(0, 0, 0, 0)
                    ) {
                        tabs.forEach { tab ->
                            val selected = when (tab.route) {
                                Routes.HOME -> currentRoute == Routes.HOME
                                Routes.FAVORITES -> currentRoute == Routes.FAVORITES
                                Routes.ASSISTANT -> currentRoute == Routes.ASSISTANT
                                else -> currentRoute?.startsWith(tab.route.substringBefore("?")) == true
                            }
                            val iconScale by animateFloatAsState(
                                targetValue = if (selected) 1.12f else 1f,
                                animationSpec = spring(
                                    dampingRatio = Spring.DampingRatioMediumBouncy,
                                    stiffness = Spring.StiffnessMedium
                                ),
                                label = "tabScale"
                            )
                            NavigationBarItem(
                                selected = selected,
                                modifier = Modifier.testTag("tab_${tab.route.substringBefore("?")}"),
                                onClick = {
                                    navController.navigate(tab.route) {
                                        popUpTo(navController.graph.findStartDestination().id) {
                                            saveState = true
                                        }
                                        launchSingleTop = true
                                        restoreState = true
                                    }
                                },
                                icon = {
                                    Icon(
                                        imageVector = if (selected) tab.selectedIcon else tab.icon,
                                        contentDescription = null,
                                        modifier = Modifier.scale(iconScale)
                                    )
                                },
                                label = {
                                    Text(
                                        text = stringResource(tab.labelRes),
                                        style = MaterialTheme.typography.labelMedium.copy(
                                            fontSize = 11.sp
                                        ),
                                        maxLines = 1,
                                        softWrap = false,
                                        overflow = TextOverflow.Ellipsis,
                                        textAlign = TextAlign.Center
                                    )
                                },
                                colors = NavigationBarItemDefaults.colors(
                                    indicatorColor = MaterialTheme.colorScheme.primaryContainer
                                )
                            )
                        }
                    }
                }
            }
        }
    ) { padding ->
        NavHost(
            navController = navController,
            startDestination = Routes.HOME,
            modifier = Modifier
                .fillMaxSize()
                .padding(bottom = padding.calculateBottomPadding()),
            enterTransition = {
                val from = tabIndex(initialState.destination.route)
                val to = tabIndex(targetState.destination.route)
                if (from != null && to != null) {
                    val direction = if (to >= from) 1 else -1
                    fadeIn(tween(300)) +
                        slideInHorizontally(tween(420, easing = FastOutSlowInEasing)) {
                            it / 10 * direction
                        } +
                        scaleIn(
                            animationSpec = tween(420, easing = FastOutSlowInEasing),
                            initialScale = 0.96f
                        )
                } else {
                    fadeIn(tween(280)) +
                        slideInHorizontally(tween(440, easing = FastOutSlowInEasing)) { it / 3 }
                }
            },
            exitTransition = {
                val from = tabIndex(initialState.destination.route)
                val to = tabIndex(targetState.destination.route)
                if (from != null && to != null) {
                    val direction = if (to >= from) 1 else -1
                    fadeOut(tween(200)) +
                        slideOutHorizontally(tween(360, easing = FastOutLinearInEasing)) {
                            -it / 14 * direction
                        } +
                        scaleOut(targetScale = 1.04f, animationSpec = tween(360))
                } else {
                    fadeOut(tween(220)) +
                        scaleOut(targetScale = 0.98f, animationSpec = tween(360))
                }
            },
            popEnterTransition = {
                fadeIn(tween(280)) +
                    slideInHorizontally(tween(420, easing = FastOutSlowInEasing)) { -it / 4 }
            },
            popExitTransition = {
                fadeOut(tween(200)) +
                    slideOutHorizontally(tween(380, easing = FastOutLinearInEasing)) { it / 3 }
            }
        ) {
            composable(Routes.HOME) {
                HomeScreen(
                    lang = lang,
                    favorites = favorites,
                    route = routePlaces,
                    onPlaceClick = { navController.navigate(Routes.detail(it.id)) },
                    onToggleFavorite = viewModel::toggleFavorite,
                    onCategory = { navController.navigate(Routes.explore(it)) },
                    onSeeAll = { navController.navigate(Routes.explore()) },
                    onRoute = { navController.navigate(Routes.ROUTE) },
                    onSettings = { navController.navigate(Routes.SETTINGS) }
                )
            }
            composable(
                route = Routes.EXPLORE,
                arguments = listOf(
                    navArgument("cat") {
                        type = NavType.StringType
                        nullable = true
                        defaultValue = null
                    }
                )
            ) { entry ->
                val category = entry.arguments?.getString("cat")
                    ?.let { runCatching { Category.valueOf(it) }.getOrNull() }
                ExploreScreen(
                    lang = lang,
                    favorites = favorites,
                    initialCategory = category,
                    onPlaceClick = { navController.navigate(Routes.detail(it.id)) },
                    onToggleFavorite = viewModel::toggleFavorite
                )
            }
            composable(
                route = Routes.MAP,
                arguments = listOf(
                    navArgument("place") {
                        type = NavType.StringType
                        nullable = true
                        defaultValue = null
                    }
                )
            ) { entry ->
                MapScreen(
                    lang = lang,
                    favorites = favorites,
                    initialPlaceId = entry.arguments?.getString("place"),
                    onPlaceClick = { navController.navigate(Routes.detail(it.id)) },
                    onToggleFavorite = viewModel::toggleFavorite
                )
            }
            composable(Routes.FAVORITES) {
                FavoritesScreen(
                    lang = lang,
                    favorites = favorites,
                    onPlaceClick = { navController.navigate(Routes.detail(it.id)) },
                    onToggleFavorite = viewModel::toggleFavorite,
                    onExplore = { navController.navigate(Routes.explore()) }
                )
            }
            composable(
                route = Routes.DETAIL,
                arguments = listOf(navArgument("id") { type = NavType.StringType })
            ) { entry ->
                val place = Places.find(entry.arguments?.getString("id"))
                if (place != null) {
                    DetailScreen(
                        place = place,
                        lang = lang,
                        favorite = place.id in favorites,
                        inRoute = place.id in routeIds,
                        onBack = { navController.popBackStack() },
                        onToggleFavorite = { viewModel.toggleFavorite(place.id) },
                        onToggleRoute = {
                            if (place.id in routeIds) viewModel.removeFromRoute(place.id)
                            else viewModel.addToRoute(place.id)
                        },
                        onOpenMap = { navController.navigate(Routes.map(place.id)) }
                    )
                }
            }
            composable(Routes.ROUTE) {
                RouteScreen(
                    lang = lang,
                    route = routePlaces,
                    aiStatus = summaryStatus,
                    routeSummary = routeSummary,
                    onRequestSummary = viewModel::requestRouteSummary,
                    onDismissSummary = viewModel::dismissRouteSummary,
                    onPlaceClick = { navController.navigate(Routes.detail(it.id)) },
                    onMove = viewModel::moveInRoute,
                    onRemove = viewModel::removeFromRoute,
                    onClear = viewModel::clearRoute,
                    onExplore = { navController.navigate(Routes.explore()) },
                    onBack = { navController.popBackStack() }
                )
            }
            composable(Routes.SETTINGS) {
                SettingsScreen(
                    lang = lang,
                    theme = theme,
                    onLanguage = viewModel::setLanguage,
                    onTheme = viewModel::setTheme,
                    onBack = { navController.popBackStack() }
                )
            }
            composable(Routes.ASSISTANT) {
                AssistantScreen(
                    lang = lang,
                    chat = chatMessages,
                    chatState = chatStatus,
                    routeIds = routeIds,
                    onBack = { navController.popBackStack() },
                    onSend = viewModel::sendChat,
                    onRetry = viewModel::retryChat,
                    onAddToRoute = viewModel::addToRoute
                )
            }
        }
    }
}
