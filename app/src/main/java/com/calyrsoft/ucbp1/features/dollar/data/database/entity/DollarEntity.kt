package com.calyrsoft.ucbp1.features.dollar.data.database.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "dollars")
data class DollarEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0L,
    val official_buy: Double?,
    val official_sell: Double?,
    val parallel_buy: Double?,
    val parallel_sell: Double?,
    val timestamp: Long?
)
