package com.foodwise.app.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [
        FoodEntity::class,
        DataSourceEntity::class,
        FoodNutrientEntity::class,
        FoodAllergenEntity::class
    ],
    version = 1,
    exportSchema = true
)
abstract class FoodwiseDatabase : RoomDatabase() {
    abstract fun foodDao(): FoodDao

    companion object {
        @Volatile
        private var instance: FoodwiseDatabase? = null

        fun get(context: Context): FoodwiseDatabase =
            instance ?: synchronized(this) {
                instance
                    ?: Room.databaseBuilder(
                        context.applicationContext,
                        FoodwiseDatabase::class.java,
                        "foodwise.db"
                    ).build().also { database ->
                        instance = database
                    }
            }
    }
}
