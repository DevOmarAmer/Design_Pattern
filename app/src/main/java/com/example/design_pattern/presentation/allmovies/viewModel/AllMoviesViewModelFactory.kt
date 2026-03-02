package com.example.design_pattern.presentation.allmovies.viewModel

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.design_pattern.data.db.AppDatabase
import com.example.design_pattern.data.movie.MoviesRepository
import com.example.design_pattern.data.movie.datasource.local.MoviesLocalDataSource
import com.example.design_pattern.data.movie.datasource.remote.MoviesRemoteDataSource

class AllMoviesViewModelFactory(private val context: Context) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        // Check if the requested ViewModel class is AllMoviesViewModel
        if (modelClass.isAssignableFrom(AllMoviesViewModel::class.java)) {

            val database = AppDatabase.getInstance(context)
            val localDataSource = MoviesLocalDataSource(database.moviesDao())

            val remoteDataSource = MoviesRemoteDataSource()

            val repository = MoviesRepository(remoteDataSource, localDataSource)

            @Suppress("UNCHECKED_CAST")
            return AllMoviesViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}