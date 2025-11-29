package com.madhur.omdbassignment.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.madhur.omdbassignment.ui.moviedetails.MovieDetailsScreen
import com.madhur.omdbassignment.ui.movielist.MovieListScreen
import com.madhur.omdbassignment.ui.settings.SettingsScreen

/**
 * Navigation routes
 */
sealed class Screen(val route: String) {
    data object MovieList : Screen("movie_list")
    data object MovieDetails : Screen("movie_details/{imdbId}") {
        fun createRoute(imdbId: String) = "movie_details/$imdbId"
    }
    data object Settings : Screen("settings")
}

@Composable
fun NavGraph(
    navController: NavHostController
) {
    NavHost(
        navController = navController,
        startDestination = Screen.MovieList.route
    ) {
        composable(route = Screen.MovieList.route) {
            MovieListScreen(
                onMovieClick = { imdbId ->
                    navController.navigate(Screen.MovieDetails.createRoute(imdbId))
                },
                onSettingsClick = {
                    navController.navigate(Screen.Settings.route)
                }
            )
        }

        composable(
            route = Screen.MovieDetails.route,
            arguments = listOf(
                navArgument("imdbId") {
                    type = NavType.StringType
                }
            )
        ) {
            MovieDetailsScreen(
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }

        composable(route = Screen.Settings.route) {
            SettingsScreen(
                onBackClick = {
                    navController.popBackStack()
                },
                onApiKeySaved = {
                    navController.popBackStack()
                }
            )
        }
    }
}
