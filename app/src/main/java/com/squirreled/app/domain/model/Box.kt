package com.squirreled.app.domain.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "boxes")
data class Box(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val name: String,
    val locationId: Long = 0
)
