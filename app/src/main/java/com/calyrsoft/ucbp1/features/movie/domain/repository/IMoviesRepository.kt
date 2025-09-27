package com.calyrsoft.ucbp1.features.movie.domain.repository

import com.calyrsoft.ucbp1.features.movie.domain.model.MovieModel

interface IMoviesRepository {
    suspend fun fetchPopularMovies(): Result<List<MovieModel>>
    fun observeLikedIds(): kotlinx.coroutines.flow.Flow<Set<Int>>
    suspend fun toggleLike(movieId: Int)
}