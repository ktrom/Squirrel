package com.squirreled.app.domain.model

data class Item(
    val id: Long = 0,
    val name: String,
    val description: String,
    val category: String,
    val boxId: Long = 0
)
