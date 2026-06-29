package com.nutritrack.data.viewModels

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.nutritrack.data.AuthManager
import com.nutritrack.data.patients.PatientsRepository
import kotlinx.coroutines.runBlocking

class HomeViewModel(context: Context) : ViewModel() {
    private val patientRepo = PatientsRepository(context)
    private val activeUserID = AuthManager.getPatientID()!!.toInt()
    var name: String
    var score: Int

    init {
        runBlocking {
            val fetchedPatient = patientRepo.getPatientByID(activeUserID)
            name = fetchedPatient.name!!
            score = fetchedPatient.heifatotalscore.toInt()
        }
    }

    class HomeViewModelFactory(context: Context) : ViewModelProvider.Factory {
        private val context = context.applicationContext
        override fun <T : ViewModel> create(modelClass: Class<T>) =
            HomeViewModel(context) as T
    }
}