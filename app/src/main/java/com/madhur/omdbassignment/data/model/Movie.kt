package com.madhur.omdbassignment.data.model

import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass

/**
 * Response model for movie search API
 */
@JsonClass(generateAdapter = true)
data class MovieSearchResponse(
    @Json(name = "Search") val movies: List<MovieItem>? = null,
    @Json(name = "totalResults") val totalResults: String? = null,
    @Json(name = "Response") val response: String,
    @Json(name = "Error") val error: String? = null
)

/**
 * Individual movie item from search results
 */
@JsonClass(generateAdapter = true)
data class MovieItem(
    @Json(name = "Title") val title: String,
    @Json(name = "Year") val year: String,
    @Json(name = "imdbID") val imdbId: String,
    @Json(name = "Type") val type: String,
    @Json(name = "Poster") val poster: String
)

/**
 * Detailed movie information from single movie API
 */
@JsonClass(generateAdapter = true)
data class MovieDetails(
    @Json(name = "Title") val title: String,
    @Json(name = "Year") val year: String,
    @Json(name = "Rated") val rated: String? = null,
    @Json(name = "Released") val released: String? = null,
    @Json(name = "Runtime") val runtime: String? = null,
    @Json(name = "Genre") val genre: String? = null,
    @Json(name = "Director") val director: String? = null,
    @Json(name = "Writer") val writer: String? = null,
    @Json(name = "Actors") val actors: String? = null,
    @Json(name = "Plot") val plot: String? = null,
    @Json(name = "Language") val language: String? = null,
    @Json(name = "Country") val country: String? = null,
    @Json(name = "Awards") val awards: String? = null,
    @Json(name = "Poster") val poster: String? = null,
    @Json(name = "Ratings") val ratings: List<Rating>? = null,
    @Json(name = "Metascore") val metascore: String? = null,
    @Json(name = "imdbRating") val imdbRating: String? = null,
    @Json(name = "imdbVotes") val imdbVotes: String? = null,
    @Json(name = "imdbID") val imdbId: String,
    @Json(name = "Type") val type: String? = null,
    @Json(name = "DVD") val dvd: String? = null,
    @Json(name = "BoxOffice") val boxOffice: String? = null,
    @Json(name = "Production") val production: String? = null,
    @Json(name = "Website") val website: String? = null,
    @Json(name = "Response") val response: String,
    @Json(name = "Error") val error: String? = null
)

@JsonClass(generateAdapter = true)
data class Rating(
    @Json(name = "Source") val source: String,
    @Json(name = "Value") val value: String
)

