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
 private lateinit var database:FoodwiseDatabase
 @Before fun create(){val context=ApplicationProvider.getApplicationContext<Context>();database=Room.inMemoryDatabaseBuilder(context,FoodwiseDatabase::class.java).allowMainThreadQueries().build()}
 @After fun close(){database.close()}
 @Test fun foodNutrientsAndAllergensPersistAndCascadeDelete()=runBlocking {
  val dao=database.foodDao()
  dao.upsert(FoodEntity("rice","Rice","ভাত","RAW"))
  dao.upsertNutrients(listOf(FoodNutrientEntity("rice","protein","RAW",2.7,"G",100.0,"fct")))
  dao.upsertAllergens(listOf(FoodAllergenEntity("rice","peanut",null,"UNKNOWN")))
  assertEquals(1,dao.getAll().size)
  assertEquals(1,dao.nutrientsFor("rice").size)
  assertEquals(1,dao.allergensFor("rice").size)
  dao.delete("rice")
  assertEquals(0,dao.getAll().size)
  assertEquals(0,dao.nutrientsFor("rice").size)
  assertEquals(0,dao.allergensFor("rice").size)
 }
}