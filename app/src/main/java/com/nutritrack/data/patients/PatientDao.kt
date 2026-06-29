package com.nutritrack.data.patients

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface PatientDao {
    @Insert
    suspend fun insert(patient: Patient)

    @Update
    suspend fun update(patient: Patient)

    @Delete
    suspend fun delete(patient: Patient)

    @Query("UPDATE patients SET name = :name, password = :password WHERE id = :id")
    suspend fun register(id: Int, name: String, password: String)

    @Query("SELECT * FROM patients WHERE id = :id ORDER BY id ASC")
    suspend fun getPatientByID(id: Int): Patient

    @Query("SELECT AVG(heifatotalscore) FROM patients WHERE sex =\"Male\"")
    suspend fun getAverageMaleHEIFAScore(): Float

    @Query("SELECT AVG(heifatotalscore) FROM patients WHERE sex =\"Female\"")
    suspend fun getAverageFemaleHEIFAScore(): Float

    @Query(
        """
        SELECT heifatotalscore, vegetablesHEIFAscore, fruitHEIFAscore, grainsandcerealsHEIFAscore, 
               wholegrainsHEIFAscore, meatandalternativesHEIFAscore, dairyandalternativesHEIFAscore, 
               waterHEIFAscore, saturatedFatHEIFAscore, unsaturatedFatHEIFAscore, sodiumHEIFAscore, 
               sugarHEIFAscore, alcoholHEIFAscore, discretionaryHEIFAscore 
        FROM patients 
        WHERE id = :id
        """
    )
    suspend fun getPatientScoresByID(id: Int): PatientScores

    @Query("SELECT id FROM patients WHERE password IS NOT NULL ORDER BY id ASC")
    fun getAllRegisteredPatientIDs(): Flow<List<Int>>

    @Query("SELECT id FROM patients WHERE password IS NULL ORDER BY id ASC")
    fun getAllUnregisteredPatientIDs(): Flow<List<Int>>

    @Query("SELECT * FROM patients ORDER BY id ASC")
    suspend fun getAllPatients(): List<Patient>
}