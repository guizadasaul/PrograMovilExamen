package com.calyrsoft.ucbp1.features.dollar.data.datasource

import com.calyrsoft.ucbp1.features.dollar.data.database.dao.IDollarDao
import com.calyrsoft.ucbp1.features.dollar.data.mapper.toEntity
import com.calyrsoft.ucbp1.features.dollar.data.mapper.toModel
import com.calyrsoft.ucbp1.features.dollar.domain.model.DollarModel

class DollarLocalDataSource(private val dao: IDollarDao) {
    suspend fun insert(model: DollarModel) = dao.insert(model.toEntity())
    suspend fun getLast(): DollarModel? = dao.getLast()?.toModel()
    suspend fun getList(): List<DollarModel> = dao.getList().map { it.toModel() }
    suspend fun clear() = dao.deleteAll()
}
