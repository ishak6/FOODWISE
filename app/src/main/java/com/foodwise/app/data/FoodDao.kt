package com.foodwise.app.data
import androidx.room.*
@Dao interface FoodDao {
 @Query("SELECT * FROM foods ORDER BY name COLLATE NOCASE") suspend fun getAll():List<FoodEntity>
 @Query("SELECT * FROM food_nutrients WHERE foodId=:foodId") suspend fun nutrientsFor(foodId:String):List<FoodNutrientEntity>
 @Query("SELECT * FROM food_allergens WHERE foodId=:foodId") suspend fun allergensFor(foodId:String):List<FoodAllergenEntity>
 @Insert(onConflict=OnConflictStrategy.REPLACE) suspend fun upsert(food:FoodEntity)
 @Insert(onConflict=OnConflictStrategy.REPLACE) suspend fun upsertNutrients(values:List<FoodNutrientEntity>)
 @Insert(onConflict=OnConflictStrategy.REPLACE) suspend fun upsertAllergens(values:List<FoodAllergenEntity>)
 @Insert(onConflict=OnConflictStrategy.REPLACE) suspend fun upsertSource(source:DataSourceEntity)
 @Query("DELETE FROM foods WHERE id=:id") suspend fun delete(id:String)
}