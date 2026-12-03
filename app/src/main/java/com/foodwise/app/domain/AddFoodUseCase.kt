package com.foodwise.app.domain
class AddFoodUseCase(private val repository: FoodRepository) {
    suspend operator fun invoke(rawName: String): FoodRecord {
        val name = rawName.trim()
        require(name.isNotEmpty()) { "Food name is required" }
        val id = name.lowercase().replace(Regex("[^\\p{L}\\p{N}]+"), "-").trim('-')
        require(id.isNotEmpty()) { "Food name must contain letters or numbers" }
        return FoodRecord(
            id,
            name,
            null,
            FoodState.UNKNOWN,
            emptyList(),
            emptySet(),
            emptySet()
        ).also {
            repository.saveFood(it)
        }
    }
}
