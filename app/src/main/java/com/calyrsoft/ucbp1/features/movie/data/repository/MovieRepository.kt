package com.calyrsoft.ucbp1.features.movie.data.repository

import com.calyrsoft.ucbp1.features.movie.data.datasource.MovieRemoteDataSource
import com.calyrsoft.ucbp1.features.movie.domain.model.MovieModel
import com.calyrsoft.ucbp1.features.movie.domain.repository.IMoviesRepository
import com.calyrsoft.ucbp1.features.movies.data.database.MovieLikeDao
import com.calyrsoft.ucbp1.features.movies.data.database.entity.MovieLikeEntity
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class MovieRepository(
    private val remote: MovieRemoteDataSource,
    private val likeDao: MovieLikeDao
): IMoviesRepository {
    override suspend fun fetchPopularMovies(): Result<List<MovieModel>> {
        return remote.fetchPopularMovies()
    }

    override fun observeLikedIds(): Flow<Set<Int>> =
        likeDao.observeAll().map { list -> list.map { it.movieId }.toSet() }

    override suspend fun toggleLike(movieId: Int) {
        val liked = likeDao.isLiked(movieId)
        if (liked) likeDao.removeLike(movieId)
        else likeDao.insertLike(MovieLikeEntity(movieId = movieId))
    }
}