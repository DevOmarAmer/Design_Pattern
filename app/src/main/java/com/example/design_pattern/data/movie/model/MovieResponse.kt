package com.example.design_pattern.data.movie.model

import com.google.gson.annotations.SerializedName


data class MovieResponse(
    @SerializedName("results")
    val results: List<Movie>
)

