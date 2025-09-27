package com.calyrsoft.ucbp1.features.movies.data.database

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.calyrsoft.ucbp1.features.movies.data.database.entity.MovieLikeEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface MovieLikeDao {

    @Query("SELECT * FROM movie_likes")
    fun observeAll(): Flow<List<MovieLikeEntity>>

    @Query("SELECT EXISTS(SELECT 1 FROM movie_likes WHERE movie_id = :movieId)")
    suspend fun isLiked(movieId: Int): Boolean

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertLike(entity: MovieLikeEntity)

    @Query("DELETE FROM movie_likes WHERE movie_id = :movieId")
    suspend fun removeLike(movieId: Int)
}
