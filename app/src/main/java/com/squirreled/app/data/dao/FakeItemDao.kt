package com.squirreled.app.data.dao

import com.squirreled.app.domain.model.Item
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

class FakeItemDao : ItemDao {
    override fun getAllItems(): Flow<List<Item>> = flow {
        emit(listOf(
            Item(id = 1, name = "Item 1", description = "Description 1", category = "General"),
            Item(id = 2, name = "Item 2", description = "Description 2", category = "General"),
            Item(id = 3, name = "Item 3", description = "Description 3", category = "General")
        ))
    }

    override fun searchItems(query: String): Flow<List<Item>> = flow {
        emit(listOf(
            Item(id = 1, name = "Item 1", description = "Description 1", category = "General")
        ))
    }

    override suspend fun insertItem(item: Item) {}
    override suspend fun updateItem(item: Item) {}
    override suspend fun deleteItem(item: Item) {}
}
