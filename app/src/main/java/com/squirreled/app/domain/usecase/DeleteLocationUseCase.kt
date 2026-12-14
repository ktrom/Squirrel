package com.squirreled.app.domain.usecase

import com.squirreled.app.domain.model.Location
import com.squirreled.app.domain.repository.LocationRepository

class DeleteLocationUseCase(private val locationRepository: LocationRepository) {
    suspend fun execute(location: Location): Unit {
        locationRepository.deleteLocation(location)
    }
}
