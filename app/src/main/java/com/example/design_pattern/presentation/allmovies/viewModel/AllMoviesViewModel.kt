package com.example.design_pattern.presentation.allmovies.viewModel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.design_pattern.data.movie.MoviesRepository
import com.example.design_pattern.data.movie.model.Movie
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.launch

class AllMoviesViewModel(
    private val repository: MoviesRepository
) : ViewModel() {

    // lab 1
    private val _movies = MutableLiveData<List<Movie>>()
    val movies: LiveData<List<Movie>> = _movies

    private val _isLoading = MutableLiveData<Boolean>()
    val isLoading: LiveData<Boolean> = _isLoading

    private val _errorMessage = MutableLiveData<String?>()
    val errorMessage: LiveData<String?> = _errorMessage


    // lab 2

    private var originalMovies = listOf<Movie>()
    private val _searchQuery = MutableSharedFlow<String>()

    init {
        fetchAllMovies()
        observeSearchQuery()
    }

    private fun fetchAllMovies() {
        _isLoading.value = true
        viewModelScope.launch {
            try {
                val result = repository.getAllMovies()
                originalMovies = result
                _movies.postValue(result)
                _isLoading.postValue(false)
            } catch (e: Exception) {
                _errorMessage.postValue(e.message ?: "Unknown Error")
            } finally {
                _isLoading.postValue(false)
            }
        }
    }

    fun onSearchQueryChanged(query: String) {
        viewModelScope.launch {
            _searchQuery.emit(query)
        }
    }
    // each char is an event/signal cross flow
    private fun observeSearchQuery() {
        viewModelScope.launch {
            _searchQuery.debounce(300).distinctUntilChanged().collectLatest { query ->
                if (query.isBlank()) {
                    _movies.postValue(originalMovies)
                } else {
                    val filteredList = originalMovies.filter { movie ->
                        movie.title.startsWith(query, ignoreCase = true)
                    }
                    _movies.postValue(filteredList)
                }
            }
        }
    }

    fun addToFav(movie: Movie) {
        viewModelScope.launch {
            repository.insertMovieToFav(movie)
        }
    }
}


// lifeData -- > help to observe data changes in the UI and update the UI accordingly
// without needing to manually refresh or check for updates. It is lifecycle-aware,
// meaning it respects the lifecycle of the components
// (like Activities and Fragments) that are observing it, preventing memory leaks and crashes.

// SharedFlow --> One-time Event
// act as send signal , not store states
