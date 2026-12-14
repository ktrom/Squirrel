package com.squirreled.app.data.repository

import com.squirreled.app.data.dao.BoxDao
import com.squirreled.app.domain.model.Box
import com.squirreled.app.domain.repository.BoxRepository
import kotlinx.coroutines.flow.Flow

class BoxRepository(private val boxDao: BoxDao) : BoxRepository {
    override fun getAllBoxes(): Flow<List<Box>> = boxDao.getAllBoxes()
    override suspend fun insertBox(box: Box) = boxDao.insertBox(box)
    override suspend fun updateBox(box: Box) = boxDao.updateBox(box)
    override suspend fun deleteBox(box: Box) = boxDao.deleteBox(box)
}
