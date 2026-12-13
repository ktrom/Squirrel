package com.squirreled.app.domain.usecase

import com.squirreled.app.domain.model.Item
import com.squirreled.app.domain.repository.ItemRepository
import kotlinx.coroutines.flow.Flow

class SearchItemsUseCase(private val itemRepository: ItemRepository) {
    fun execute(query: String): Flow<List<Item>> {
        return itemRepository.searchItems(query)
    }
}
