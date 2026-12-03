package com.foodwise.app.domain
enum class NutrientId(val canonicalUnit:NutrientUnit) {
 ENERGY_KCAL(NutrientUnit.KCAL), ENERGY_KJ(NutrientUnit.KJ), PROTEIN(NutrientUnit.G), CARBOHYDRATE(NutrientUnit.G), TOTAL_FAT(NutrientUnit.G), SATURATED_FAT(NutrientUnit.G), FIBER(NutrientUnit.G), TOTAL_SUGARS(NutrientUnit.G), CHOLESTEROL(NutrientUnit.MG), SODIUM(NutrientUnit.MG), POTASSIUM(NutrientUnit.MG), CALCIUM(NutrientUnit.MG), IRON(NutrientUnit.MG), MAGNESIUM(NutrientUnit.MG), ZINC(NutrientUnit.MG), VITAMIN_A(NutrientUnit.MCG), VITAMIN_C(NutrientUnit.MG), VITAMIN_D(NutrientUnit.MCG), VITAMIN_E(NutrientUnit.MG), VITAMIN_K(NutrientUnit.MCG), FOLATE(NutrientUnit.MCG), VITAMIN_B12(NutrientUnit.MCG)
}
object NutrientUnits {
 fun convert(value:NutrientValue,target:NutrientUnit):NutrientValue {
  val factor=when(value.unit to target){
   NutrientUnit.G to NutrientUnit.MG -> 1000.0
   NutrientUnit.MG to NutrientUnit.G -> 0.001
   NutrientUnit.MG to NutrientUnit.MCG -> 1000.0
   NutrientUnit.MCG to NutrientUnit.MG -> 0.001
   else -> if(value.unit==target) 1.0 else throw IllegalArgumentException("Incompatible nutrient units")
  }
  return NutrientValue(value.amount?.times(factor),target,value.basisGrams)
 }
}