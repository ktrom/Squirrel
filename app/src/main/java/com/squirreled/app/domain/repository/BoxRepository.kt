package com.squirreled.app.domain.repository

import com.squirreled.app.domain.model.Box
import kotlinx.coroutines.flow.Flow

interface BoxRepository {
    fun getAllBoxes(): Flow<List<Box>>
    suspend fun insertBox(box: Box)
    suspend fun updateBox(box: Box)
    suspend fun deleteBox(box: Box)
}
