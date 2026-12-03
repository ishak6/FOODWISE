package com.foodwise.app.data
import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
@Entity(
    tableName = "food_nutrients",
    primaryKeys = ["foodId", "nutrientId", "foodState"],
    foreignKeys = [
        ForeignKey(
            entity = FoodEntity::class,
            parentColumns = ["id"],
            childColumns = ["foodId"],
            onDelete = ForeignKey.CASCADE
        ), ForeignKey(
            entity = DataSourceEntity::class,
            parentColumns = ["id"],
            childColumns = ["sourceId"],
            onDelete = ForeignKey.RESTRICT
        )
    ],
    indices = [Index("foodId"), Index("sourceId")]
)
data class FoodNutrientEntity(
    val foodId: String,
    val nutrientId: String,
    val foodState: String,
    val amount: Double?,
    val unit: String,
    val basisGrams: Double,
    val sourceId: String
)
