package com.nutritrack.data.foodIntakes

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update

@Dao
interface FoodIntakeDao {
    @Insert
    suspend fun insert(foodIntake: FoodIntake)

    @Delete
    suspend fun delete(foodIntake: FoodIntake)

    @Update
    suspend fun update(foodIntake: FoodIntake)

    @Query("SELECT * FROM food_intakes WHERE foodIntakeID = :foodIntakeID")
    suspend fun getFoodIntakeByID(foodIntakeID: Int): FoodIntake?
}