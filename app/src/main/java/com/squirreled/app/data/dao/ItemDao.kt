package com.squirreled.app.data.dao

import androidx.room.*
import com.squirreled.app.domain.model.Item
import kotlinx.coroutines.flow.Flow

@Dao
interface ItemDao {
    @Query("SELECT * FROM items")
    fun getAllItems(): Flow<List<Item>>

    @Query("""
        SELECT items.* FROM items 
        LEFT JOIN boxes ON items.boxId = boxes.id 
        LEFT JOIN locations ON boxes.locationId = locations.id 
        WHERE items.name LIKE '%' || :query || '%' 
           OR items.description LIKE '%' || :query || '%' 
           OR items.category LIKE '%' || :query || '%' 
           OR boxes.name LIKE '%' || :query || '%' 
           OR locations.name LIKE '%' || :query || '%'
    """)
    fun searchItems(query: String): Flow<List<Item>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertItem(item: Item)

    @Update
    suspend fun updateItem(item: Item)

    @Delete
    suspend fun deleteItem(item: Item)
}
