package com.squirreled.app.data.repository

import com.squirreled.app.data.dao.LocationDao
import com.squirreled.app.domain.model.Location
import com.squirreled.app.domain.repository.LocationRepository
import kotlinx.coroutines.flow.Flow

class LocationRepository(private val locationDao: LocationDao) : LocationRepository {
    override fun getAllLocations(): Flow<List<Location>> = locationDao.getAllLocations()
    override suspend fun insertLocation(location: Location) = locationDao.insertLocation(location)
    override suspend fun updateLocation(location: Location) = locationDao.updateLocation(location)
    override suspend fun deleteLocation(location: Location) = locationDao.deleteLocation(location)
}
