package com.squirreled.app.domain.usecase

import com.squirreled.app.domain.model.Box
import com.squirreled.app.domain.repository.BoxRepository

class DeleteBoxUseCase(private val boxRepository: BoxRepository) {
    suspend fun execute(box: Box): Unit {
        boxRepository.deleteBox(box)
    }
}
