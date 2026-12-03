package com.foodwise.app.domain
enum class FoodState { RAW, COOKED, DRIED, FROZEN, CANNED, PREPARED, UNKNOWN }
enum class NutrientUnit { G, MG, MCG, KCAL, KJ, IU }
data class NutrientValue(
    val amount: Double?,
    val unit: NutrientUnit,
    val basisGrams: Double = 100.0
) {
    init {
        require(amount == null || amount.isFinite())
        require(basisGrams > 0 && basisGrams.isFinite())
    }
}
data class FoodNutrient(val nutrientId: String, val value: NutrientValue, val sourceId: String)
data class FoodRecord(
    val id: String,
    val name: String,
    val nameBn: String?,
    val state: FoodState,
    val nutrients: List<FoodNutrient>,
    val allergenIds: Set<String>,
    val sourceIds: Set<String>
)
