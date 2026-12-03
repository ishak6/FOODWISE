package com.foodwise.app.domain
class DeleteFoodUseCase(private val repository: FoodRepository) {
    suspend operator fun invoke(id: String) {
        require(id.isNotBlank()) { "Food ID is required" }
        repository.deleteFood(id)
    }
}
