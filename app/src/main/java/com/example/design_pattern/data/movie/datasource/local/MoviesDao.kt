package com.example.design_pattern.data.movie.datasource.local

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.design_pattern.data.movie.model.Movie
import kotlinx.coroutines.flow.Flow

@Dao
interface MoviesDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertMovies(movie: Movie)

    @Delete
    suspend fun deleteMovies(movie: Movie)

    @Query("SELECT * FROM movies")
    fun getAllMovies():Flow<List<Movie>>
}

// let's break down the code and explain why we don't need to make getAllMovies() a suspend function:

// no need for suspend fun getAllMovies() because we are returning LiveData, which is already designed
// to be observed and will automatically update the UI when the data changes. LiveData is lifecycle-aware,
// so it will only update the UI when the associated lifecycle (like an Activity or Fragment) is active,
// preventing memory leaks and crashes.

// by default work in background thread and not block the main thread,
// so we can safely return LiveData without making it a suspend function.
