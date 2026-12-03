package com.foodwise.app.domain
import org.junit.Assert.*
import org.junit.Test
class FoodImportValidatorTest {
    private fun candidate(license: LicenseState = LicenseState.APPROVED, code: String? = "F001") =
        FoodImportCandidate(
            FoodRecord(
                "rice",
                "Rice",
                null,
                FoodState.RAW,
                listOf(FoodNutrient("protein", NutrientValue(2.5, NutrientUnit.G), "fct")),
                emptySet(),
                setOf("fct")
            ),
            code,
            license
        )

    @Test fun acceptsFullySourcedApprovedFood() {
        assertTrue(FoodImportValidator.validate(candidate()).isEmpty())
    }

    @Test fun blocksUnapprovedLicense() {
        assertTrue(
            FoodImportValidator.validate(candidate(LicenseState.REVIEW_REQUIRED)).any {
                it.contains("license")
            }
        )
    }

    @Test fun blocksMissingSourceCode() {
        assertTrue(FoodImportValidator.validate(candidate(code = null)).any { it.contains("code") })
    }
}
