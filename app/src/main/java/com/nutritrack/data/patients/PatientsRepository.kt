package com.nutritrack.data.patients

import android.content.Context
import com.nutritrack.data.NutriTrackDatabase
import kotlinx.coroutines.flow.Flow

class PatientsRepository(context: Context) {
    private val patientDao: PatientDao = NutriTrackDatabase.getDatabase(context).patientDao()

    val registeredIDs: Flow<List<Int>> = patientDao.getAllRegisteredPatientIDs()
    val unregisteredIDs: Flow<List<Int>> = patientDao.getAllUnregisteredPatientIDs()

    suspend fun insert(patient: Patient) {
        patientDao.insert(patient)
    }

    suspend fun delete(patient: Patient) {
        patientDao.delete(patient)
    }

    suspend fun update(patient: Patient) {
        patientDao.update(patient)
    }

    suspend fun register(id: Int, name: String, password: String) {
        patientDao.register(id, name, password)
    }

    suspend fun getPatientByID(id: Int) : Patient {
        return patientDao.getPatientByID(id)
    }

    suspend fun getAverageMaleHEIFAScore(): Float {
        return patientDao.getAverageMaleHEIFAScore()
    }

    suspend fun getAverageFemaleHEIFAScore(): Float {
        return patientDao.getAverageFemaleHEIFAScore()
    }

    suspend fun getAllPatients(): List<Patient> {
        return patientDao.getAllPatients()
    }

    suspend fun getPatientScoresByID(id: Int): PatientScores = patientDao.getPatientScoresByID(id)
}