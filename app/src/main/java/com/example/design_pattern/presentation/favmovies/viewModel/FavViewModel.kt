package com.example.design_pattern.presentation.favmovies.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.design_pattern.data.movie.MoviesRepository
import com.example.design_pattern.data.movie.model.Movie
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class FavViewModel(private val repository: MoviesRepository) : ViewModel() {

   // val movies: LiveData<List<Movie>> = repository.getAllFavMovies()

    val movies  = repository.getAllFavMovies().stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    fun deleteFavMovie(movie: Movie) {
        viewModelScope.launch {
            repository.deleteMovieFromFav(movie)
        }
    }
}

