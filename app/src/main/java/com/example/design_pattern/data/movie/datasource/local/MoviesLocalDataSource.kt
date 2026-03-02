package com.example.design_pattern.data.movie.datasource.local

import androidx.lifecycle.LiveData
import com.example.design_pattern.data.movie.model.Movie
import kotlinx.coroutines.flow.Flow

class MoviesLocalDataSource(private val moviesDao: MoviesDao) {

    suspend fun insertMovie(movie: Movie) {
        moviesDao.insertMovies(movie)
    }

    suspend fun deleteMovie(movie: Movie) {
        moviesDao.deleteMovies(movie)
    }

    fun getAllMovies(): Flow<List<Movie>> {
        return moviesDao.getAllMovies()
    }
}