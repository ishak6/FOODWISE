package com.foodwise.app.domain
enum class LicenseState { APPROVED, REVIEW_REQUIRED, REJECTED, UNKNOWN }
data class FoodImportCandidate(
    val food: FoodRecord,
    val sourceFoodCode: String?,
    val licenseState: LicenseState
)
object FoodImportValidator {
    fun validate(candidate: FoodImportCandidate): List<String> = buildList {
        if (candidate.food.id.isBlank()) add("Food ID is required")
        if (candidate.food.name.isBlank()) add("Canonical food name is required")
        if (candidate.food.sourceIds.isEmpty()) add("At least one source is required")
        if (candidate.sourceFoodCode.isNullOrBlank()) add("Source food code is required")
        if (candidate.licenseState != LicenseState.APPROVED) add("Source license is not approved")
        candidate.food.nutrients.forEach { n ->
            if (n.sourceId.isBlank()) add("Nutrient ${n.nutrientId} has no source")
            if (n.value.amount != null &&
                (!n.value.amount.isFinite() || n.value.amount < 0)
            ) {
                add("Nutrient ${n.nutrientId} has invalid amount")
            }
        }
    }
}
