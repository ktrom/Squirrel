package com.squirreled.app.domain.usecase

import com.squirreled.app.domain.model.Box
import com.squirreled.app.domain.repository.BoxRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class AddBoxUseCase(private val boxRepository: BoxRepository) {
    suspend fun execute(name: String, locationId: Long): Box {
        val box = Box(name = name, locationId = locationId)
        boxRepository.insertBox(box)
        return box
    }
}
