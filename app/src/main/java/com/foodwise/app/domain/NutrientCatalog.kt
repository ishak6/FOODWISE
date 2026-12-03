package com.foodwise.app.domain
enum class NutrientId(val canonicalUnit: NutrientUnit) {
    ENERGY_KCAL(NutrientUnit.KCAL),
    ENERGY_KJ(NutrientUnit.KJ),
    PROTEIN(NutrientUnit.G),
    CARBOHYDRATE(NutrientUnit.G),
    TOTAL_FAT(NutrientUnit.G),
    SATURATED_FAT(NutrientUnit.G),
    TRANS_FAT(NutrientUnit.G),
    MONOUNSATURATED_FAT(NutrientUnit.G),
    POLYUNSATURATED_FAT(NutrientUnit.G),
    OMEGA_3(NutrientUnit.G),
    OMEGA_6(NutrientUnit.G),
    FIBER(NutrientUnit.G),
    TOTAL_SUGARS(NutrientUnit.G),
    ADDED_SUGARS(NutrientUnit.G),
    CHOLESTEROL(NutrientUnit.MG),
    SODIUM(NutrientUnit.MG),
    POTASSIUM(NutrientUnit.MG),
    CALCIUM(NutrientUnit.MG),
    PHOSPHORUS(NutrientUnit.MG),
    IRON(NutrientUnit.MG),
    MAGNESIUM(NutrientUnit.MG),
    ZINC(NutrientUnit.MG),
    COPPER(NutrientUnit.MG),
    MANGANESE(NutrientUnit.MG),
    SELENIUM(NutrientUnit.MCG),
    IODINE(NutrientUnit.MCG),
    VITAMIN_A(NutrientUnit.MCG),
    VITAMIN_B1(NutrientUnit.MG),
    VITAMIN_B2(NutrientUnit.MG),
    VITAMIN_B3(NutrientUnit.MG),
    VITAMIN_B5(NutrientUnit.MG),
    VITAMIN_B6(NutrientUnit.MG),
    BIOTIN(NutrientUnit.MCG),
    FOLATE(NutrientUnit.MCG),
    VITAMIN_B12(NutrientUnit.MCG),
    VITAMIN_C(NutrientUnit.MG),
    VITAMIN_D(NutrientUnit.MCG),
    VITAMIN_E(NutrientUnit.MG),
    VITAMIN_K(NutrientUnit.MCG),
    CHOLINE(NutrientUnit.MG)
}
object NutrientUnits {
    fun convert(value: NutrientValue, target: NutrientUnit): NutrientValue {
        val factor = when (value.unit to target) {
            NutrientUnit.G to NutrientUnit.MG -> 1000.0
            NutrientUnit.MG to NutrientUnit.G -> 0.001
            NutrientUnit.MG to NutrientUnit.MCG -> 1000.0
            NutrientUnit.MCG to NutrientUnit.MG -> 0.001
            else -> if (value.unit ==
                target
            ) {
                1.0
            } else {
                throw IllegalArgumentException("Incompatible nutrient units")
            }
        }
        return NutrientValue(value.amount?.times(factor), target, value.basisGrams)
    }
}
