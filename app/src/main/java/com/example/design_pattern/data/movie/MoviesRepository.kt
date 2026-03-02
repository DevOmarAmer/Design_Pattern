package com.example.design_pattern.data.movie

import androidx.lifecycle.LiveData
import com.example.design_pattern.data.movie.datasource.local.MoviesLocalDataSource
import com.example.design_pattern.data.movie.datasource.remote.MoviesRemoteDataSource
import com.example.design_pattern.data.movie.model.Movie
import kotlinx.coroutines.flow.Flow

class MoviesRepository(
    private val remoteDataSource: MoviesRemoteDataSource,
    private val localDataSource: MoviesLocalDataSource
) {

    suspend fun getAllMovies(): List<Movie> {
        return remoteDataSource.getAllMovies()
    }

    suspend fun insertMovieToFav(movie: Movie) {
        localDataSource.insertMovie(movie)
    }

    suspend fun deleteMovieFromFav(movie: Movie) {
        localDataSource.deleteMovie(movie)
    }

//    fun getAllFavMovies(): LiveData<List<Movie>>{
//        return localDataSource.getAllMovies()
//    }

    fun getAllFavMovies(): Flow<List<Movie>>{
        return localDataSource.getAllMovies()
    }
}
