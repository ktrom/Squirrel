package com.squirreled.app.domain.usecase

import com.squirreled.app.domain.model.Item
import com.squirreled.app.domain.repository.ItemRepository
import kotlinx.coroutines.flow.Flow

class GetItemsUseCase(private val itemRepository: ItemRepository) {
    fun execute(): Flow<List<Item>> {
        return itemRepository.getAllItems()
    }
}
