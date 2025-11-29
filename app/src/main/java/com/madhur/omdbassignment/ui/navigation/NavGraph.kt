package com.madhur.omdbassignment.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.madhur.omdbassignment.ui.moviedetails.MovieDetailsScreen
import com.madhur.omdbassignment.ui.movielist.MovieListScreen

/**
 * Navigation routes
 */
sealed class Screen(val route: String) {
    data object MovieList : Screen("movie_list")
    data object MovieDetails : Screen("movie_details/{imdbId}") {
        fun createRoute(imdbId: String) = "movie_details/$imdbId"
    }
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
    }
}
