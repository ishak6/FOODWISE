package com.foodwise.app.domain
import kotlinx.coroutines.runBlocking
import org.junit.Assert.*
import org.junit.Test
class DeleteFoodUseCaseTest {
    private class FakeRepository : FoodRepository {
        val saved = mutableListOf<FoodRecord>()
        override suspend fun listFoods() = saved.toList()
        override suspend fun saveFood(food: FoodRecord) {
            saved.add(food)
        }
        override suspend fun deleteFood(id: String) {
            saved.removeAll { it.id == id }
        }
    }

    @Test fun deletesExistingFood() = runBlocking {
        val repo = FakeRepository()
        repo.saveFood(
            FoodRecord("rice", "Rice", null, FoodState.UNKNOWN, emptyList(), emptySet(), emptySet())
        )
        DeleteFoodUseCase(repo)("rice")
        assertTrue(repo.saved.isEmpty())
    }

    @Test(expected = IllegalArgumentException::class)
    fun rejectsBlankId() = runBlocking { DeleteFoodUseCase(FakeRepository())(" ") }
}
