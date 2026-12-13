package com.squirreled.app.data.repository

import com.squirreled.app.data.dao.BoxDao
import com.squirreled.app.domain.model.Box
import kotlinx.coroutines.flow.Flow

class BoxRepository(private val boxDao: BoxDao) {
    fun getAllBoxes(): Flow<List<Box>> = boxDao.getAllBoxes()
    suspend fun insertBox(box: Box) = boxDao.insertBox(box)
    suspend fun updateBox(box: Box) = boxDao.updateBox(box)
    suspend fun deleteBox(box: Box) = boxDao.deleteBox(box)
}
