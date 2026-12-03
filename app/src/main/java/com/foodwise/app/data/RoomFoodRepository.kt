package com.foodwise.app.data
import android.content.Context
import com.foodwise.app.domain.FoodRecord
import com.foodwise.app.domain.FoodRepository
import com.foodwise.app.domain.FoodState
class RoomFoodRepository(context: Context) : FoodRepository {
    private val dao = FoodwiseDatabase.get(context).foodDao()
    override suspend fun listFoods(): List<FoodRecord> = dao.getAll().map { row ->
        FoodRecord(
            row.id,
            row.name,
            row.nameBn,
            runCatching {
                FoodState.valueOf(row.state)
            }.getOrDefault(FoodState.UNKNOWN),
            emptyList(),
            emptySet(),
            row.sourceId?.let { setOf(it) } ?: emptySet()
        )
    }
    override suspend fun saveFood(food: FoodRecord) {
        dao.upsert(
            FoodEntity(
                food.id,
                food.name,
                food.nameBn,
                food.state.name,
                food.sourceIds.firstOrNull()
            )
        )
    }
    override suspend fun deleteFood(id: String) {
        dao.delete(id)
    }
}
