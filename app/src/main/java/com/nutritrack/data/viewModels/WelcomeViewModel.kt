package com.nutritrack.data.viewModels

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.nutritrack.data.AuthManager
import com.nutritrack.data.foodIntakes.FoodIntakeRepository
import kotlinx.coroutines.runBlocking

class WelcomeViewModel(context: Context) : ViewModel() {
    private val foodIntakeRepo = FoodIntakeRepository(context)
    // Check whether the user has a saved questionnaire
    val savedQuestionnaire: Boolean = runBlocking {
        AuthManager.getPatientID()?.let {
            foodIntakeRepo.getFoodIntakeByID(it.toInt()) != null
        } ?: false
    }

    class WelcomeViewModelFactory(context: Context) : ViewModelProvider.Factory {
        private val context = context.applicationContext
        override fun <T : ViewModel> create(modelClass: Class<T>) =
            WelcomeViewModel(context) as T
    }
}