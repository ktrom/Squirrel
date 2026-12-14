package com.squirreled.app.domain.usecase

import com.squirreled.app.domain.model.Location
import com.squirreled.app.domain.repository.LocationRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class GetLocationsUseCase(private val repository: LocationRepository) {
    operator fun invoke(): Flow<List<Location>> = repository.getAllLocations()
}
