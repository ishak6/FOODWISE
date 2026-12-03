package com.foodwise.app.data
import androidx.room.Entity
import androidx.room.PrimaryKey
@Entity(tableName = "data_sources")
data class DataSourceEntity(
    @PrimaryKey val id: String,
    val title: String,
    val version: String?,
    val sourceDate: String?,
    val license: String,
    val attribution: String?,
    val verificationStatus: String
)
