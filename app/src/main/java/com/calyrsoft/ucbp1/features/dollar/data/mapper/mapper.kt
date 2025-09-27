package com.calyrsoft.ucbp1.features.dollar.data.mapper

import com.calyrsoft.ucbp1.features.dollar.data.database.entity.DollarEntity
import com.calyrsoft.ucbp1.features.dollar.domain.model.DollarModel

fun DollarModel.toEntity(): DollarEntity = DollarEntity(
    official_buy = officialBuy,
    official_sell = officialSell,
    parallel_buy = parallelBuy,
    parallel_sell = parallelSell,
    timestamp = timestamp ?: System.currentTimeMillis()
)

fun DollarEntity.toModel(): DollarModel = DollarModel(
    officialBuy = official_buy,
    officialSell = official_sell,
    parallelBuy = parallel_buy,
    parallelSell = parallel_sell,
    timestamp = timestamp
)
