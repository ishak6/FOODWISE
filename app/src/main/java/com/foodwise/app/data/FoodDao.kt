package com.foodwise.app.data
import androidx.room.*
@Dao abstract class FoodDao {
    @Query("SELECT * FROM foods ORDER BY name COLLATE NOCASE")
    abstract suspend fun getAll(): List<FoodEntity>

    @Query("SELECT * FROM food_nutrients WHERE foodId=:foodId")
    abstract suspend fun nutrientsFor(foodId: String): List<FoodNutrientEntity>

    @Query("SELECT * FROM food_allergens WHERE foodId=:foodId")
    abstract suspend fun allergensFor(foodId: String): List<FoodAllergenEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    abstract suspend fun upsert(food: FoodEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    abstract suspend fun upsertNutrients(values: List<FoodNutrientEntity>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    abstract suspend fun upsertAllergens(values: List<FoodAllergenEntity>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    abstract suspend fun upsertSource(source: DataSourceEntity)

    @Query("DELETE FROM foods WHERE id=:id")
    abstract suspend fun delete(id: String)

    @Transaction open suspend fun saveBundle(
        food: FoodEntity,
        source: DataSourceEntity,
        nutrients: List<FoodNutrientEntity>,
        allergens: List<FoodAllergenEntity>
    ) {
        upsertSource(source)
        upsert(food)
        upsertNutrients(nutrients)
        upsertAllergens(allergens)
    }
}
