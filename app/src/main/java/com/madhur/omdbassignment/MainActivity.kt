package com.madhur.omdbassignment

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import com.madhur.omdbassignment.ui.moviedetails.MovieDetailsScreen
import com.madhur.omdbassignment.ui.movielist.MovieListScreen
import com.madhur.omdbassignment.ui.theme.OMDBAssignmentTheme
import dagger.hilt.android.AndroidEntryPoint

/**
 * Sealed class representing app screens
 */
sealed class Screen {
    data object MovieList : Screen()
    data class MovieDetails(val imdbId: String) : Screen()
}

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            OMDBAssignmentTheme(dynamicColor = false) {
                AppContent()
            }
        }
    }
}

@Composable
fun AppContent() {
    var currentScreen: Screen by rememberSaveable { mutableStateOf(Screen.MovieList) }

    // Handle back press
    BackHandler(enabled = currentScreen !is Screen.MovieList) {
        currentScreen = Screen.MovieList
    }

    when (val screen = currentScreen) {
        is Screen.MovieList -> {
            MovieListScreen(
                onMovieClick = { imdbId ->
                    currentScreen = Screen.MovieDetails(imdbId)
                }
            )
        }
        is Screen.MovieDetails -> {
            MovieDetailsScreen(
                imdbId = screen.imdbId,
                onBackClick = {
                    currentScreen = Screen.MovieList
                }
            )
        }
    }
}
