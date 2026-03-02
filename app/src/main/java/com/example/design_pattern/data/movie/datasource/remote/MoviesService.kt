package com.example.design_pattern.data.movie.datasource.remote

import com.example.design_pattern.data.movie.model.MovieResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface MoviesService {
    @GET("discover/movie")
    suspend fun getMovies(
        @Query("api_key") apiKey: String = "71ddca1effa9f38a5f61afe803adb266"
    ): MovieResponse
}