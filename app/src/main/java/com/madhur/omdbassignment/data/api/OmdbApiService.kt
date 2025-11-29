package com.madhur.omdbassignment.data.api

import com.madhur.omdbassignment.data.model.MovieDetails
import com.madhur.omdbassignment.data.model.MovieSearchResponse
import retrofit2.http.GET
import retrofit2.http.Query

/**
 * OMDB API Service interface
 */
interface OmdbApiService {

    /**
     * Search for movies by title
     * @param apiKey API key for OMDB
     * @param searchQuery Search term
     * @param page Page number for pagination (1-100)
     */
    @GET("/")
    suspend fun searchMovies(
        @Query("apikey") apiKey: String,
        @Query("s") searchQuery: String,
        @Query("page") page: Int = 1
    ): MovieSearchResponse

    /**
     * Get detailed movie information by IMDb ID
     * @param apiKey API key for OMDB
     * @param imdbId Valid IMDb ID (e.g., tt1285016)
     * @param plot short or full plot
     */
    @GET("/")
    suspend fun getMovieDetails(
        @Query("apikey") apiKey: String,
        @Query("i") imdbId: String,
        @Query("plot") plot: String = "full"
    ): MovieDetails
}

