package com.foodwise.app.data
import androidx.room.Entity
import androidx.room.PrimaryKey
@Entity(tableName = "foods")
data class FoodEntity(
    @PrimaryKey val id: String,
    val name: String,
    val nameBn: String?,
    val state: String,
    val sourceId: String? = null
)
