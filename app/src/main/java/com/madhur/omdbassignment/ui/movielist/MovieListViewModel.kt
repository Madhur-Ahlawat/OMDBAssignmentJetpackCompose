package com.madhur.omdbassignment.ui.movielist

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.madhur.omdbassignment.data.local.ApiKeyManager
import com.madhur.omdbassignment.data.model.MovieItem
import com.madhur.omdbassignment.data.repository.MovieRepository
import com.madhur.omdbassignment.data.repository.Result
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.filter
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.launch
import javax.inject.Inject

/**
 * UI State for Movie List Screen
 */
data class MovieListUiState(
    val movies: List<MovieItem> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null,
    val searchQuery: String = "",
    val currentPage: Int = 1,
    val hasMorePages: Boolean = true,
    val hasApiKey: Boolean = false
)

@OptIn(FlowPreview::class)
@HiltViewModel
class MovieListViewModel @Inject constructor(
    private val movieRepository: MovieRepository,
    private val apiKeyManager: ApiKeyManager
) : ViewModel() {

    private val _uiState = MutableStateFlow(MovieListUiState())
    val uiState: StateFlow<MovieListUiState> = _uiState.asStateFlow()

    private val _searchQuery = MutableStateFlow("")

    init {
        // Check API key status
        updateApiKeyStatus()
        
        // Observe API key changes
        apiKeyManager.apiKeyState
            .onEach { 
                updateApiKeyStatus()
            }
            .launchIn(viewModelScope)
        
        // Debounce search queries to avoid too many API calls
        _searchQuery
            .debounce(500)
            .distinctUntilChanged()
            .filter { it.length >= 3 }
            .onEach { query ->
                searchMovies(query, 1)
            }
            .launchIn(viewModelScope)
    }

    private fun updateApiKeyStatus() {
        _uiState.value = _uiState.value.copy(
            hasApiKey = apiKeyManager.hasApiKey()
        )
    }

    /**
     * Update search query - debounced search
     */
    fun onSearchQueryChange(query: String) {
        _uiState.value = _uiState.value.copy(searchQuery = query)
        _searchQuery.value = query
        
        if (query.length < 3) {
            _uiState.value = _uiState.value.copy(
                movies = emptyList(),
                error = if (query.isNotEmpty()) "Enter at least 3 characters" else null
            )
        }
    }

    /**
     * Trigger immediate search
     */
    fun onSearchSubmit() {
        val query = _uiState.value.searchQuery
        if (query.length >= 3) {
            searchMovies(query, 1)
        }
    }

    /**
     * Load next page of results
     */
    fun loadNextPage() {
        val currentState = _uiState.value
        if (!currentState.isLoading && currentState.hasMorePages && currentState.searchQuery.length >= 3) {
            searchMovies(currentState.searchQuery, currentState.currentPage + 1, append = true)
        }
    }

    private fun searchMovies(query: String, page: Int, append: Boolean = false) {
        viewModelScope.launch {
            movieRepository.searchMovies(query, page).collect { result ->
                when (result) {
                    is Result.Loading -> {
                        _uiState.value = _uiState.value.copy(
                            isLoading = true,
                            error = null
                        )
                    }
                    is Result.Success -> {
                        val newMovies = if (append) {
                            _uiState.value.movies + result.data
                        } else {
                            result.data
                        }
                        _uiState.value = _uiState.value.copy(
                            movies = newMovies,
                            isLoading = false,
                            error = null,
                            currentPage = page,
                            hasMorePages = result.data.size >= 10
                        )
                    }
                    is Result.Error -> {
                        _uiState.value = _uiState.value.copy(
                            isLoading = false,
                            error = result.message,
                            hasMorePages = false
                        )
                    }
                }
            }
        }
    }

    /**
     * Clear error message
     */
    fun clearError() {
        _uiState.value = _uiState.value.copy(error = null)
    }
}
