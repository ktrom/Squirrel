package com.squirreled.app.data.repository

import com.squirreled.app.data.dao.ItemDao
import com.squirreled.app.domain.model.Item
import com.squirreled.app.domain.repository.ItemRepository
import kotlinx.coroutines.flow.Flow

open class ItemRepository(private val itemDao: ItemDao) : ItemRepository {
    override fun getAllItems(): Flow<List<Item>> = itemDao.getAllItems()
    override fun searchItems(query: String): Flow<List<Item>> = itemDao.searchItems(query)
    override suspend fun insertItem(item: Item) = itemDao.insertItem(item)
    override suspend fun updateItem(item: Item) = itemDao.updateItem(item)
    override suspend fun deleteItem(item: Item) = itemDao.deleteItem(item)
}
