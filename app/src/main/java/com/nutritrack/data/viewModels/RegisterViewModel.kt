package com.nutritrack.data.viewModels

import android.content.Context
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.nutritrack.data.patients.PatientsRepository
import com.nutritrack.util.hashPassword
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking

class RegisterViewModel(context: Context) : ViewModel() {
    private val patientRepo = PatientsRepository(context)
    private val defaultIDValue = "Select your ID"
    val unregisteredIDs: Flow<List<Int>> = patientRepo.unregisteredIDs
    var expanded by mutableStateOf(false)

    var idValue by mutableStateOf(defaultIDValue)
    var phoneNumber by mutableStateOf("")
    var name by mutableStateOf("")
    var password by mutableStateOf("")
    var confirmPassword by mutableStateOf("")

    var idError by mutableStateOf(false)
    var nameError by mutableStateOf(false)
    var numError by mutableStateOf(false)
    var passwordError by mutableStateOf(false)

    fun register() {
        idError = idValue == defaultIDValue
        if (!idError) {
            val id = idValue.toInt()
            runBlocking {
                val patient = patientRepo.getPatientByID(id)
                numError = patient.phoneNumber != phoneNumber
            }
        }
        else {
            numError = true
        }
        if (!idError && !numError) {
            // Check if name and password are not empty, and passwords match
            nameError = name.isEmpty()
            passwordError = password != confirmPassword || password.isEmpty()
            if (!passwordError && !nameError) {
                val id = idValue.toInt()
                viewModelScope.launch {
                    // Hash the password when storing in the database
                    patientRepo.register(id, name, hashPassword(password))
                    // Reset inputs to avoid user registering with the same ID
                    idValue = defaultIDValue
                    phoneNumber = ""
                    name = ""
                    password = ""
                    confirmPassword = ""
                }
            }
        }
    }

    class RegisterViewModelFactory(context: Context) : ViewModelProvider.Factory {
        private val context = context.applicationContext
        override fun <T : ViewModel> create(modelClass: Class<T>) = RegisterViewModel(context) as T
    }
}