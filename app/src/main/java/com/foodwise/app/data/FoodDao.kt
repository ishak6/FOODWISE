package com.foodwise.app.data
import androidx.room.*
@Dao interface FoodDao {
 @Query("SELECT * FROM foods ORDER BY name COLLATE NOCASE") suspend fun getAll():List<FoodEntity>
 @Insert(onConflict=OnConflictStrategy.REPLACE) suspend fun upsert(food:FoodEntity)
 @Query("DELETE FROM foods WHERE id=:id") suspend fun delete(id:String)
}