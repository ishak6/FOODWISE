package com.foodwise.app.domain
import org.junit.Assert.*
import org.junit.Test
class AddFoodUseCaseTest {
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

    @Test fun trimsAndPersistsFoodName() {
        val repo = FakeRepository()
        val saved = runBlockingTest { AddFoodUseCase(repo)("  Rice  ") }
        assertEquals("Rice", saved.name)
        assertEquals(1, repo.saved.size)
    }

    @Test(expected = IllegalArgumentException::class)
    fun rejectsBlankName() {
        runBlockingTest { AddFoodUseCase(FakeRepository())("  ") }
    }
    private fun <T> runBlockingTest(block: suspend () -> T): T =
        kotlinx.coroutines.runBlocking { block() }
}
