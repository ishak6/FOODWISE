package com.foodwise.app.data
import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
@Entity(tableName="food_allergens",primaryKeys=["foodId","allergenId"],foreignKeys=[ForeignKey(entity=FoodEntity::class,parentColumns=["id"],childColumns=["foodId"],onDelete=ForeignKey.CASCADE)],indices=[Index("foodId")])
data class FoodAllergenEntity(val foodId:String,val allergenId:String,val evidenceSourceId:String?,val status:String)