package com.foodwise.app.domain

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class NutritionCalculatorTest {
    @Test
    fun scalesKnownValues() {
        val perServing = NutritionCalculator.perServing(
            NutrientValue(10.0, NutrientUnit.G),
            50.0
        )

        assertEquals(5.0, perServing.amount!!, 0.0001)
    }

    @Test
    fun keepsUnknownNull() {
        val perServing = NutritionCalculator.perServing(
            NutrientValue(null, NutrientUnit.MG),
            50.0
        )

        assertNull(perServing.amount)
    }

    @Test(expected = IllegalArgumentException::class)
    fun rejectsInvalidServing() {
        NutritionCalculator.perServing(
            NutrientValue(2.0, NutrientUnit.G),
            0.0
        )
    }
}
