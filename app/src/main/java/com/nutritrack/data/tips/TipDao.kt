package com.nutritrack.data.tips

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface TipDao {
    @Insert
    suspend fun insert(tip: Tip)

    @Delete
    suspend fun delete(tip: Tip)

    @Update
    suspend fun update(tip: Tip)

    @Query("SELECT * FROM tips WHERE patientID = :id ORDER BY id DESC")
    fun getAllPatientTips(id: Int): Flow<List<Tip>>
}