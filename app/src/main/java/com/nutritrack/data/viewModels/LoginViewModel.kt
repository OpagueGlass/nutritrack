package com.nutritrack.data.viewModels

import android.content.Context
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.nutritrack.data.AuthManager
import com.nutritrack.data.patients.PatientsRepository
import com.nutritrack.util.verifyHash
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.runBlocking

class LoginViewModel(context: Context) : ViewModel() {
    private val patientRepo = PatientsRepository(context)
    private val defaultIDValue = "Select your ID"

    val registeredIDs: Flow<List<Int>> = patientRepo.registeredIDs
    var expanded by mutableStateOf(false)
    var idValue by mutableStateOf(defaultIDValue)
    var password by mutableStateOf("")

    var idError by mutableStateOf(false)
    var loginError by mutableStateOf(false)

    fun authenticate() {
        idError = idValue == defaultIDValue
        if (!idError) {
            val id = idValue.toInt()
            runBlocking {
                val patient = patientRepo.getPatientByID(id)
                loginError = !verifyHash(password, patient.password)
            }
        }
        else {
            loginError = true
        }

        if (!loginError && !idError) {
            AuthManager.login(idValue)
        }
    }


    class LoginViewModelFactory(context: Context) : ViewModelProvider.Factory {
        private val context = context.applicationContext
        override fun <T : ViewModel> create(modelClass: Class<T>) = LoginViewModel(context) as T
    }
}