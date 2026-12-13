package com.squirreled.app.domain.usecase

import com.squirreled.app.domain.model.Item
import com.squirreled.app.domain.repository.ItemRepository

class AddItemUseCase(private val itemRepository: ItemRepository) {
    suspend fun execute(item: Item) {
        itemRepository.insertItem(item)
    }
}
