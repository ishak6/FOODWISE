package com.foodwise.app.data
import android.content.Context
import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import kotlinx.coroutines.runBlocking
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
@RunWith(AndroidJUnit4::class)
class FoodwiseDatabaseTest {
    private lateinit var database: FoodwiseDatabase

    @Before fun create() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        database =
            Room.inMemoryDatabaseBuilder(
                context,
                FoodwiseDatabase::class.java
            ).allowMainThreadQueries().build()
    }

    @After fun close() {
        database.close()
    }

    @Test fun bundlePersistsWithProvenanceAndCascadesDelete() = runBlocking {
        val dao = database.foodDao()
        dao.saveBundle(
            FoodEntity("rice", "Rice", "ভাত", "RAW"),
            DataSourceEntity(
                "fct",
                "Bangladesh FCT",
                "2013",
                "2013",
                "review-required",
                "FAO",
                "REVIEW_REQUIRED"
            ),
            listOf(FoodNutrientEntity("rice", "protein", "RAW", 2.7, "G", 100.0, "fct")),
            listOf(FoodAllergenEntity("rice", "peanut", "fct", "UNKNOWN"))
        )
        assertEquals(1, dao.getAll().size)
        assertEquals("fct", dao.nutrientsFor("rice").single().sourceId)
        assertEquals("UNKNOWN", dao.allergensFor("rice").single().status)
        dao.delete("rice")
        assertEquals(0, dao.getAll().size)
        assertEquals(0, dao.nutrientsFor("rice").size)
        assertEquals(0, dao.allergensFor("rice").size)
    }
}
