package com.calyrsoft.ucbp1.features.dollar.domain.model

data class DollarModel(
    val officialBuy: Double? = null,
    val officialSell: Double? = null,
    val parallelBuy: Double? = null,
    val parallelSell: Double? = null,
    val timestamp: Long? = null
)