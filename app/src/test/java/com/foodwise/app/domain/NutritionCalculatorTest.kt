package com.foodwise.app.domain
import org.junit.Assert.*
import org.junit.Test
class NutritionCalculatorTest {
    @Test fun scalesKnownValues() {
        assertEquals(
            5.0,
            NutritionCalculator.perServing(NutrientValue(10.0, NutrientUnit.G), 50.0).amount!!,
            0.0001
        )
    }

    @Test fun keepsUnknownNull() {
        assertNull(
            NutritionCalculator.perServing(NutrientValue(null, NutrientUnit.MG), 50.0).amount
        )
    }

    @Test(expected = IllegalArgumentException::class)
    fun rejectsInvalidServing() {
        NutritionCalculator.perServing(NutrientValue(2.0, NutrientUnit.G), 0.0)
    }
}
