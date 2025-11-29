package com.madhur.omdbassignment.data.repository

import com.madhur.omdbassignment.data.api.OmdbApiService
import com.madhur.omdbassignment.data.local.ApiKeyManager
import com.madhur.omdbassignment.data.model.MovieDetails
import com.madhur.omdbassignment.data.model.MovieItem
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Result wrapper for API responses
 */
sealed class Result<out T> {
    data class Success<T>(val data: T) : Result<T>()
    data class Error(val message: String) : Result<Nothing>()
    data object Loading : Result<Nothing>()
}

/**
 * Repository for movie data operations
 */
@Singleton
class MovieRepository @Inject constructor(
    private val apiService: OmdbApiService,
    private val apiKeyManager: ApiKeyManager
) {
    /**
     * Search for movies with the given query
     */
    fun searchMovies(query: String, page: Int = 1): Flow<Result<List<MovieItem>>> = flow {
        emit(Result.Loading)
        
        val apiKey = apiKeyManager.getApiKey()
        if (apiKey.isNullOrBlank()) {
            emit(Result.Error("API key not configured. Please add your OMDB API key in settings."))
            return@flow
        }
        
        try {
            val response = apiService.searchMovies(
                apiKey = apiKey,
                searchQuery = query,
                page = page
            )
            
            if (response.response == "True" && response.movies != null) {
                emit(Result.Success(response.movies))
            } else {
                emit(Result.Error(response.error ?: "No movies found"))
            }
        } catch (e: Exception) {
            emit(Result.Error(e.message ?: "An error occurred"))
        }
    }

    /**
     * Get detailed information about a specific movie
     */
    fun getMovieDetails(imdbId: String): Flow<Result<MovieDetails>> = flow {
        emit(Result.Loading)
        
        val apiKey = apiKeyManager.getApiKey()
        if (apiKey.isNullOrBlank()) {
            emit(Result.Error("API key not configured. Please add your OMDB API key in settings."))
            return@flow
        }
        
        try {
            val response = apiService.getMovieDetails(
                apiKey = apiKey,
                imdbId = imdbId
            )
            
            if (response.response == "True") {
                emit(Result.Success(response))
            } else {
                emit(Result.Error(response.error ?: "Movie details not found"))
            }
        } catch (e: Exception) {
            emit(Result.Error(e.message ?: "An error occurred"))
        }
    }
}
