
package com.example.design_pattern.data.movie.datasource.remote

import com.example.design_pattern.data.movie.model.Movie
import com.example.design_pattern.data.network.RetrofitClient

class MoviesRemoteDataSource {
    private val moviesService: MoviesService = RetrofitClient.moviesService

    suspend fun getAllMovies(): List<Movie> {
        val response = moviesService.getMovies()
        return response.results
    }
}

