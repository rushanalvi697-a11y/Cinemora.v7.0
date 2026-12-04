package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.EnterTransition
import androidx.compose.animation.ExitTransition
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.LiveTv
import androidx.compose.material.icons.filled.Movie
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.outlined.AutoAwesome
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.LiveTv
import androidx.compose.material.icons.outlined.Movie
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.NavigationRailItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.example.data.CatalogProvider
import com.example.model.MediaItem
import com.example.ui.CinemoraUiState
import com.example.ui.CinemoraViewModel
import com.example.ui.navigation.CinemoraRoute
import com.example.ui.screens.AnimeScreen
import com.example.ui.screens.DetailsScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.MoviesScreen
import com.example.ui.screens.PlayerScreen
import com.example.ui.screens.ProfileScreen
import com.example.ui.screens.SearchScreen
import com.example.ui.screens.SeriesScreen
import com.example.ui.theme.CinemoraBlack
import com.example.ui.theme.CinemoraPurple
import com.example.ui.theme.CinemoraRed
import com.example.ui.theme.CinemoraSurface
import com.example.ui.theme.CinemoraTextPrimary
import com.example.ui.theme.CinemoraTextSecondary
import com.example.ui.theme.CinemoraTheme

private data class BottomNavTab(
    val route: CinemoraRoute,
    val label: String,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector
)

private val bottomTabs = listOf(
    BottomNavTab(CinemoraRoute.Home, "Home", Icons.Filled.Home, Icons.Outlined.Home),
    BottomNavTab(CinemoraRoute.Movies, "Movies", Icons.Filled.Movie, Icons.Outlined.Movie),
    BottomNavTab(CinemoraRoute.Series, "Series", Icons.Filled.LiveTv, Icons.Outlined.LiveTv),
    BottomNavTab(CinemoraRoute.Anime, "Anime", Icons.Filled.AutoAwesome, Icons.Outlined.AutoAwesome),
    BottomNavTab(CinemoraRoute.Profile, "Profile", Icons.Filled.Person, Icons.Outlined.Person)
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.dark(android.graphics.Color.TRANSPARENT),
            navigationBarStyle = SystemBarStyle.dark(CinemoraSurface.toArgb())
        )
        val app = application as CinemoraApp
        setContent {
            CinemoraTheme {
                val vm: CinemoraViewModel = viewModel(
                    factory = CinemoraViewModel.factory(app.repository)
                )
                val uiState by vm.uiState.collectAsStateWithLifecycle()
                CinemoraRootApp(
                    uiState = uiState,
                    viewModel = vm
                )
            }
        }
    }
}

@Composable
private fun CinemoraRootApp(
    uiState: CinemoraUiState,
    viewModel: CinemoraViewModel
) {
    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = backStackEntry?.destination

    val showChrome = currentDestination?.let { dest ->
        bottomTabs.any { tab -> dest.hasRoute(tab.route::class) }
    } ?: true

    val navigateToTopTab: (CinemoraRoute) -> Unit = { route ->
        navController.navigate(route) {
            popUpTo(navController.graph.findStartDestination().id) {
                saveState = true
            }
            launchSingleTop = true
            restoreState = true
        }
    }

    val openDetails: (MediaItem) -> Unit = { media ->
        navController.navigate(CinemoraRoute.Details(media.id))
    }

    val playMedia: (MediaItem, Int) -> Unit = { media, ep ->
        navController.navigate(CinemoraRoute.Player(media.id, ep))
    }

    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val useNavRail = maxWidth >= 600.dp && showChrome

        Scaffold(
            containerColor = CinemoraBlack,
            contentWindowInsets = WindowInsets(0, 0, 0, 0),
            bottomBar = {
                if (showChrome && !useNavRail) {
                    NavigationBar(
                        containerColor = CinemoraSurface,
                        tonalElevation = 0.dp,
                        modifier = Modifier.navigationBarsPadding()
                    ) {
                        bottomTabs.forEach { tab ->
                            val selected = currentDestination?.hierarchy?.any {
                                it.hasRoute(tab.route::class)
                            } == true
                            NavigationBarItem(
                                selected = selected,
                                onClick = { navigateToTopTab(tab.route) },
                                icon = {
                                    Icon(
                                        imageVector = if (selected) tab.selectedIcon else tab.unselectedIcon,
                                        contentDescription = tab.label
                                    )
                                },
                                label = {
                                    Text(
                                        text = tab.label,
                                        style = MaterialTheme.typography.labelSmall,
                                        maxLines = 1
                                    )
                                },
                                colors = NavigationBarItemDefaults.colors(
                                    selectedIconColor = Color.White,
                                    selectedTextColor = CinemoraTextPrimary,
                                    indicatorColor = CinemoraRed,
                                    unselectedIconColor = CinemoraTextSecondary,
                                    unselectedTextColor = CinemoraTextSecondary
                                ),
                                modifier = Modifier.testTag("nav_${tab.label.lowercase()}")
                            )
                        }
                    }
                }
            }
        ) { innerPadding ->
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            ) {
                if (useNavRail) {
                    NavigationRail(
                        containerColor = CinemoraSurface,
                        modifier = Modifier.statusBarsPadding()
                    ) {
                        bottomTabs.forEach { tab ->
                            val selected = currentDestination?.hierarchy?.any {
                                it.hasRoute(tab.route::class)
                            } == true
                            NavigationRailItem(
                                selected = selected,
                                onClick = { navigateToTopTab(tab.route) },
                                icon = {
                                    Icon(
                                        imageVector = if (selected) tab.selectedIcon else tab.unselectedIcon,
                                        contentDescription = tab.label
                                    )
                                },
                                label = { Text(tab.label, style = MaterialTheme.typography.labelSmall) },
                                colors = NavigationRailItemDefaults.colors(
                                    selectedIconColor = Color.White,
                                    selectedTextColor = CinemoraTextPrimary,
                                    indicatorColor = CinemoraPurple,
                                    unselectedIconColor = CinemoraTextSecondary,
                                    unselectedTextColor = CinemoraTextSecondary
                                )
                            )
                        }
                    }
                }

                NavHost(
                    navController = navController,
                    startDestination = CinemoraRoute.Home,
                    enterTransition = { fadeIn() },
                    exitTransition = { fadeOut() },
                    popEnterTransition = { EnterTransition.None },
                    popExitTransition = { ExitTransition.None },
                    modifier = Modifier.weight(1f)
                ) {
                    composable<CinemoraRoute.Home> {
                        HomeScreen(
                            uiState = uiState,
                            onOpenDetails = openDetails,
                            onPlayMedia = playMedia,
                            onToggleWatchlist = viewModel::toggleWatchlist,
                            onRemoveHistory = viewModel::removeHistoryItem,
                            onSearchClick = { navController.navigate(CinemoraRoute.Search) }
                        )
                    }

                    composable<CinemoraRoute.Movies> {
                        MoviesScreen(
                            uiState = uiState,
                            onSelectCategory = viewModel::selectMovieCategory,
                            onOpenDetails = openDetails,
                            onSearchClick = { navController.navigate(CinemoraRoute.Search) }
                        )
                    }

                    composable<CinemoraRoute.Series> {
                        SeriesScreen(
                            uiState = uiState,
                            onSelectCategory = viewModel::selectSeriesCategory,
                            onOpenDetails = openDetails,
                            onSearchClick = { navController.navigate(CinemoraRoute.Search) }
                        )
                    }

                    composable<CinemoraRoute.Anime> {
                        AnimeScreen(
                            uiState = uiState,
                            onSelectCategory = viewModel::selectAnimeCategory,
                            onOpenDetails = openDetails,
                            onSearchClick = { navController.navigate(CinemoraRoute.Search) }
                        )
                    }

                    composable<CinemoraRoute.Profile> {
                        ProfileScreen(
                            uiState = uiState,
                            onOpenDetails = openDetails,
                            onPlayMedia = playMedia,
                            onRemoveWatchlist = viewModel::toggleWatchlist,
                            onRemoveFavorite = viewModel::toggleFavorite,
                            onRemoveHistory = viewModel::removeHistoryItem,
                            onClearHistory = viewModel::clearWatchHistory,
                            onUpdateProfile = viewModel::updateProfile,
                            onBrowseHome = { navigateToTopTab(CinemoraRoute.Home) }
                        )
                    }

                    composable<CinemoraRoute.Search> {
                        SearchScreen(
                            uiState = uiState,
                            onQueryChange = viewModel::updateSearchQuery,
                            onSubmitSearch = viewModel::submitSearch,
                            onOpenDetails = openDetails,
                            onPlayMedia = playMedia,
                            onBackClick = { navController.popBackStack() }
                        )
                    }

                    composable<CinemoraRoute.Details> { entry ->
                        val args = entry.toRoute<CinemoraRoute.Details>()
                        val media = CatalogProvider.findById(args.mediaId)
                        if (media != null) {
                            DetailsScreen(
                                media = media,
                                uiState = uiState,
                                onBackClick = { navController.popBackStack() },
                                onPlayClick = playMedia,
                                onToggleWatchlist = viewModel::toggleWatchlist,
                                onToggleFavorite = viewModel::toggleFavorite,
                                onRateContent = viewModel::rateContent,
                                onOpenDetails = openDetails
                            )
                        }
                    }

                    composable<CinemoraRoute.Player> { entry ->
                        val args = entry.toRoute<CinemoraRoute.Player>()
                        val media = CatalogProvider.findById(args.mediaId)
                        if (media != null) {
                            val (savedEp, savedPos) = viewModel.getInitialEpisodeAndPosition(media.id)
                            val startPos = if (args.episodeNumber == savedEp) savedPos else 0L
                            PlayerScreen(
                                media = media,
                                initialEpisodeNumber = args.episodeNumber,
                                initialPositionMs = startPos,
                                preferredAudio = uiState.profile.preferredAudio,
                                preferredSubtitle = uiState.profile.preferredSubtitle,
                                dataSaverEnabled = uiState.profile.dataSaverEnabled,
                                autoPlayNext = uiState.profile.autoPlayNext,
                                onSaveProgress = { ep, pos, dur ->
                                    viewModel.savePlaybackProgress(media.id, ep, pos, dur)
                                },
                                onBackClick = { navController.popBackStack() }
                            )
                        }
                    }
                }
            }
        }
    }
}
