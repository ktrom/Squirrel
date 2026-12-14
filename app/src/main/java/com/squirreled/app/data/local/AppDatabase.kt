package com.squirreled.app.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.Room
import com.squirreled.app.data.dao.BoxDao
import com.squirreled.app.data.dao.ItemDao
import com.squirreled.app.data.dao.LocationDao
import com.squirreled.app.domain.model.Box
import com.squirreled.app.domain.model.Item
import com.squirreled.app.domain.model.Location

@Database(entities = [Item::class, Box::class, Location::class], version = 1)
abstract class AppDatabase : RoomDatabase() {
    abstract fun itemDao(): ItemDao
    abstract fun boxDao(): BoxDao
    abstract fun locationDao(): LocationDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "squirreled_database"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}
