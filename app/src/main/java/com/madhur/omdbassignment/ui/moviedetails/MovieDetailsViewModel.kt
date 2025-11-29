package com.madhur.omdbassignment.ui.moviedetails

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.madhur.omdbassignment.data.model.MovieDetails
import com.madhur.omdbassignment.data.repository.MovieRepository
import com.madhur.omdbassignment.data.repository.Result
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

/**
 * UI State for Movie Details Screen
 */
data class MovieDetailsUiState(
    val movieDetails: MovieDetails? = null,
    val isLoading: Boolean = false,
    val error: String? = null
)

@HiltViewModel
class MovieDetailsViewModel @Inject constructor(
    private val movieRepository: MovieRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(MovieDetailsUiState())
    val uiState: StateFlow<MovieDetailsUiState> = _uiState.asStateFlow()

    private var currentImdbId: String = ""

    fun loadMovieDetails(imdbId: String) {
        if (imdbId == currentImdbId && _uiState.value.movieDetails != null) {
            return // Already loaded
        }
        currentImdbId = imdbId
        
        viewModelScope.launch {
            movieRepository.getMovieDetails(imdbId).collect { result ->
                when (result) {
                    is Result.Loading -> {
                        _uiState.value = _uiState.value.copy(
                            isLoading = true,
                            error = null
                        )
                    }
                    is Result.Success -> {
                        _uiState.value = _uiState.value.copy(
                            movieDetails = result.data,
                            isLoading = false,
                            error = null
                        )
                    }
                    is Result.Error -> {
                        _uiState.value = _uiState.value.copy(
                            isLoading = false,
                            error = result.message
                        )
                    }
                }
            }
        }
    }

    fun retry() {
        if (currentImdbId.isNotEmpty()) {
            currentImdbId = "" // Reset to force reload
            loadMovieDetails(currentImdbId)
        }
    }
}
