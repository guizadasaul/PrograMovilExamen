package com.calyrsoft.ucbp1.features.dollar.data.database.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.calyrsoft.ucbp1.features.dollar.data.database.entity.DollarEntity

@Dao
interface IDollarDao {
    @Query("SELECT * FROM dollars ORDER BY timestamp DESC LIMIT 1")
    suspend fun getLast(): DollarEntity?

    @Query("SELECT * FROM dollars ORDER BY timestamp DESC")
    suspend fun getList(): List<DollarEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(dollar: DollarEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertDollars(lists: List<DollarEntity>)

    @Query("DELETE FROM dollars")
    suspend fun deleteAll()
}
