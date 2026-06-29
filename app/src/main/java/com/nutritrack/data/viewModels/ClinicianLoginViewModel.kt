package com.nutritrack.data.viewModels
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider

class ClinicianLoginViewModel : ViewModel() {
    private val clinicianKey = "dollar-entry-apples"
    var key by mutableStateOf("")
    var keyError by mutableStateOf(false)

    fun validate() {
        keyError = key != clinicianKey
    }

    class ClinicianLoginViewModelFactory : ViewModelProvider.Factory {
        override fun <T : ViewModel> create(modelClass: Class<T>) =
            ClinicianLoginViewModel() as T
    }
}