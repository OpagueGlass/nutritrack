package com.nutritrack.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.nutritrack.data.foodIntakes.FoodIntake
import com.nutritrack.data.foodIntakes.FoodIntakeDao
import com.nutritrack.data.patients.Patient
import com.nutritrack.data.patients.PatientDao
import com.nutritrack.data.tips.Tip
import com.nutritrack.data.tips.TipDao

@Database(entities = [Patient::class, FoodIntake::class, Tip::class], version = 1, exportSchema = false)
abstract class NutriTrackDatabase : RoomDatabase() {
    abstract fun patientDao(): PatientDao
    abstract fun foodIntakeDao(): FoodIntakeDao
    abstract fun tipDao(): TipDao

    companion object {
        @Volatile
        private var Instance: NutriTrackDatabase? = null
        fun getDatabase(context: Context): NutriTrackDatabase {
            return Instance ?: synchronized(this) {
                Room.databaseBuilder(context, NutriTrackDatabase::class.java, "nutritrack_database")
                    .build().also { Instance = it }
            }
        }
    }

}