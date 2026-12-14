package com.squirreled.app.domain.usecase

import com.squirreled.app.domain.model.Box
import com.squirreled.app.domain.repository.BoxRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class GetBoxesUseCase(private val repository: BoxRepository) {
    operator fun invoke(): Flow<List<Box>> = repository.getAllBoxes()
}
