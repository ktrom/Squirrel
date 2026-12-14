package com.squirreled.app.domain.usecase

import com.squirreled.app.domain.model.Location
import com.squirreled.app.domain.repository.LocationRepository

class AddLocationUseCase(private val locationRepository: LocationRepository) {
    suspend fun execute(name: String): Location {
        val location = Location(name = name)
        locationRepository.insertLocation(location)
        return location
    }
}
