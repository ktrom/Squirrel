package com.squirreled.app.data.repository

import com.squirreled.app.data.dao.LocationDao
import com.squirreled.app.domain.model.Location
import kotlinx.coroutines.flow.Flow

class LocationRepository(private val locationDao: LocationDao) {
    fun getAllLocations(): Flow<List<Location>> = locationDao.getAllLocations()
    suspend fun insertLocation(location: Location) = locationDao.insertLocation(location)
    suspend fun updateLocation(location: Location) = locationDao.updateLocation(location)
    suspend fun deleteLocation(location: Location) = locationDao.deleteLocation(location)
}
