package com.foodwise.app.domain
interface FoodRepository {
    suspend fun listFoods(): List<FoodRecord>
    suspend fun saveFood(food: FoodRecord)
    suspend fun deleteFood(id: String)
}
