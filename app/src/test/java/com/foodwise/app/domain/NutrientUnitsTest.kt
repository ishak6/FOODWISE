package com.foodwise.app.domain
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test
class NutrientUnitsTest {
    @Test fun convertsMilligramsToGrams() {
        assertEquals(
            0.5,
            NutrientUnits.convert(NutrientValue(500.0, NutrientUnit.MG), NutrientUnit.G).amount!!,
            0.000001
        )
    }

    @Test fun preservesUnknownOnConversion() {
        assertNull(
            NutrientUnits.convert(NutrientValue(null, NutrientUnit.MG), NutrientUnit.G).amount
        )
    }

    @Test(expected = IllegalArgumentException::class)
    fun rejectsEnergyMassConversion() {
        NutrientUnits.convert(NutrientValue(10.0, NutrientUnit.KCAL), NutrientUnit.G)
    }
}
