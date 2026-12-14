package com.squirreled.app.data.repository

import com.squirreled.app.data.dao.ItemDao
import com.squirreled.app.domain.model.Item
import com.squirreled.app.domain.repository.ItemRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.first

class FakeItemRepository(private val itemDao: ItemDao) : ItemRepository {
    override fun getAllItems(): Flow<List<Item>> = flow {
        emit(listOf(
            Item(id = 1, name = "Item 1", description = "Description 1", category = "General"),
            Item(id = 2, name = "Item 2", description = "Description 2", category = "General"),
            Item(id = 3, name = "Item 3", description = "Description 3", category = "General")
        ))
    }

    override fun searchItems(query: String): Flow<List<Item>> = flow {
        val items = itemDao.getAllItems().first()
        val filteredItems = if (query.isEmpty()) {
            items
        } else {
            items.filter { it.name.contains(query, ignoreCase = true) || it.description.contains(query, ignoreCase = true) }
        }
        emit(filteredItems)
    }

    override suspend fun insertItem(item: Item) {
        itemDao.insertItem(item)
    }

    override suspend fun updateItem(item: Item) {
        itemDao.updateItem(item)
    }

    override suspend fun deleteItem(item: Item) {
        itemDao.deleteItem(item)
    }
}
