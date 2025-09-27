package com.calyrsoft.ucbp1.features.movies.data.database.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "movie_likes")
data class MovieLikeEntity(
    @PrimaryKey @ColumnInfo(name = "movie_id") val movieId: Int,
    @ColumnInfo(name = "liked") val liked: Boolean = true,
    @ColumnInfo(name = "liked_at") val likedAt: Long = System.currentTimeMillis()
)
