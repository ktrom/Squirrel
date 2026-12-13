package com.squirreled.app.data.dao

import androidx.room.*
import com.squirreled.app.domain.model.Box
import kotlinx.coroutines.flow.Flow

@Dao
interface BoxDao {
    @Query("SELECT * FROM boxes")
    fun getAllBoxes(): Flow<List<Box>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertBox(box: Box)

    @Update
    suspend fun updateBox(box: Box)

    @Delete
    suspend fun deleteBox(box: Box)
}
