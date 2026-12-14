package com.squirreled.app.domain.repository

import com.squirreled.app.domain.model.Location
import kotlinx.coroutines.flow.Flow

interface LocationRepository {
    fun getAllLocations(): Flow<List<Location>>
    suspend fun insertLocation(location: Location)
    suspend fun updateLocation(location: Location)
    suspend fun deleteLocation(location: Location)
}
