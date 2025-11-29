package com.madhur.omdbassignment.data.model

import com.google.gson.annotations.SerializedName

/**
 * Response model for movie search API
 */
data class MovieSearchResponse(
    @SerializedName("Search") val movies: List<MovieItem>? = null,
    @SerializedName("totalResults") val totalResults: String? = null,
    @SerializedName("Response") val response: String,
    @SerializedName("Error") val error: String? = null
)

/**
 * Individual movie item from search results
 */
data class MovieItem(
    @SerializedName("Title") val title: String,
    @SerializedName("Year") val year: String,
    @SerializedName("imdbID") val imdbId: String,
    @SerializedName("Type") val type: String,
    @SerializedName("Poster") val poster: String
)

/**
 * Detailed movie information from single movie API
 */
data class MovieDetails(
    @SerializedName("Title") val title: String,
    @SerializedName("Year") val year: String,
    @SerializedName("Rated") val rated: String? = null,
    @SerializedName("Released") val released: String? = null,
    @SerializedName("Runtime") val runtime: String? = null,
    @SerializedName("Genre") val genre: String? = null,
    @SerializedName("Director") val director: String? = null,
    @SerializedName("Writer") val writer: String? = null,
    @SerializedName("Actors") val actors: String? = null,
    @SerializedName("Plot") val plot: String? = null,
    @SerializedName("Language") val language: String? = null,
    @SerializedName("Country") val country: String? = null,
    @SerializedName("Awards") val awards: String? = null,
    @SerializedName("Poster") val poster: String? = null,
    @SerializedName("Ratings") val ratings: List<Rating>? = null,
    @SerializedName("Metascore") val metascore: String? = null,
    @SerializedName("imdbRating") val imdbRating: String? = null,
    @SerializedName("imdbVotes") val imdbVotes: String? = null,
    @SerializedName("imdbID") val imdbId: String,
    @SerializedName("Type") val type: String? = null,
    @SerializedName("DVD") val dvd: String? = null,
    @SerializedName("BoxOffice") val boxOffice: String? = null,
    @SerializedName("Production") val production: String? = null,
    @SerializedName("Website") val website: String? = null,
    @SerializedName("Response") val response: String,
    @SerializedName("Error") val error: String? = null
)

data class Rating(
    @SerializedName("Source") val source: String,
    @SerializedName("Value") val value: String
)
