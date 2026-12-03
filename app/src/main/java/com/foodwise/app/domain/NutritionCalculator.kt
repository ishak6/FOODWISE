package com.foodwise.app.domain
object NutritionCalculator {
    fun perServing(value: NutrientValue, servingGrams: Double): NutrientValue {
        require(servingGrams > 0 && servingGrams.isFinite())
        return NutrientValue(
            value.amount?.let {
                it * servingGrams / value.basisGrams
            },
            value.unit,
            servingGrams
        )
    }
}
