package com.nutritrack.data.foodIntakes

import android.content.Context
import com.nutritrack.data.NutriTrackDatabase

class FoodIntakeRepository(context: Context) {
    private val foodIntakeDao: FoodIntakeDao =
        NutriTrackDatabase.getDatabase(context).foodIntakeDao()

    suspend fun insert(foodIntake: FoodIntake) {
        foodIntakeDao.insert(foodIntake)
    }

    suspend fun delete(foodIntake: FoodIntake) {
        foodIntakeDao.delete(foodIntake)
    }

    suspend fun update(foodIntake: FoodIntake) {
        foodIntakeDao.update(foodIntake)
    }

    suspend fun getFoodIntakeByID(foodIntakeID: Int): FoodIntake? =
        foodIntakeDao.getFoodIntakeByID(foodIntakeID)
}