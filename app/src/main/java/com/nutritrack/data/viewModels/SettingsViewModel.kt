package com.nutritrack.data.viewModels

import android.content.Context
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.nutritrack.data.AuthManager
import com.nutritrack.data.patients.Patient
import com.nutritrack.data.patients.PatientsRepository
import com.nutritrack.util.hashPassword
import com.nutritrack.util.verifyHash
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking

class SettingsViewModel(context: Context) : ViewModel() {
    private val patientRepo = PatientsRepository(context)
    private val activeUserID = AuthManager.getPatientID()!!.toInt()
    // Patient can be changed when details are updated
    private var patient: MutableState<Patient>

    // Updates Patient in Database and ViewModel
    private fun updatePatient(updatedPatient: Patient) {
        patient.value = updatedPatient
        viewModelScope.launch {
            patientRepo.update(updatedPatient)
        }
    }

    init {
        runBlocking {
            val fetchedPatient = patientRepo.getPatientByID(activeUserID)
            patient = mutableStateOf(fetchedPatient)
        }
    }

    // Gets the latest name and phone number
    val displayName: String
        get() = patient.value.name!!

    val displayPhoneNumber: String
        get() = patient.value.phoneNumber

    val id = patient.value.id.toString()

    var phoneNumber by mutableStateOf(displayPhoneNumber)
    var name by mutableStateOf(displayName)
    var password by mutableStateOf("")
    var newPassword by mutableStateOf("")
    var confirmNewPassword by mutableStateOf("")
    var showDetailsModal by mutableStateOf(false)
    var showPasswordModal by mutableStateOf(false)

    var nameError by mutableStateOf(false)
    var numError by mutableStateOf(false)
    var passwordError by mutableStateOf(false)
    var newPasswordError by mutableStateOf(false)

    fun resetDetailsInput() {
        phoneNumber = displayPhoneNumber
        name = displayName
    }

    fun resetPasswordInput(){
        password = ""
        newPassword = ""
        confirmNewPassword = ""
    }

    fun updateDetails() {
        // Check if name and phone number is not empty
        nameError = name.isEmpty()
        numError = phoneNumber.isEmpty()
        if (!numError && !nameError) {
            // Create a new patient object with the updated name and phone number
            val updatedPatient = patient.value.copy(
                name = name,
                phoneNumber = phoneNumber
            )
            updatePatient(updatedPatient)
        }
    }

    fun updatePassword() {
        // Check if current password matches for security and confirmation and checks if new
        // password is not empty and new passwords match
        passwordError = !verifyHash(password, patient.value.password)
        newPasswordError = newPassword != confirmNewPassword || newPassword.isEmpty()
        if (!passwordError && !newPasswordError) {
            // Create a new patient object with the updated password
            val updatedPatient = patient.value.copy(
                password = hashPassword(newPassword)
            )
            updatePatient(updatedPatient)
        }
    }

    class SettingsViewModelFactory(context: Context) : ViewModelProvider.Factory {
        private val context = context.applicationContext
        override fun <T : ViewModel> create(modelClass: Class<T>) =
            SettingsViewModel(context) as T
    }
}