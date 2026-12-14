package com.squirreled.app.domain.usecase

import com.squirreled.app.domain.model.Location
import com.squirreled.app.domain.repository.LocationRepository

class UpdateLocationUseCase(private val locationRepository: LocationRepository) {
    suspend fun execute(location: Location): Location {
        locationRepository.updateLocation(location)
        return location
    }
}
