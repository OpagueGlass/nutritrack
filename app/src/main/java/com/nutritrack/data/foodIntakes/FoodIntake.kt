package com.nutritrack.data.foodIntakes

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.PrimaryKey
import com.nutritrack.data.patients.Patient

@Entity(
    tableName = "food_intakes",
    foreignKeys = [
        ForeignKey(
            entity = Patient::class,
            parentColumns = ["id"],
            childColumns = ["foodIntakeID"],
            onDelete = ForeignKey.CASCADE
        )
    ]
)
data class FoodIntake (
    @PrimaryKey val foodIntakeID: Int = 0,
    val fruits: Boolean = false,
    val vegetables: Boolean = false,
    val grains: Boolean = false,
    val redMeat: Boolean = false,
    val seafood: Boolean = false,
    val poultry: Boolean = false,
    val fish: Boolean = false,
    val eggs: Boolean = false,
    val nutsSeeds: Boolean = false,
    val persona: Int = -1, // Default Index outside persona list
    val eatTime: String = "00:00",
    val sleepTime: String = "00:00",
    val wakeTime: String = "00:00"
)