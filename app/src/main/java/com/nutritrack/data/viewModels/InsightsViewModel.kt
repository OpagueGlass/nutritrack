package com.nutritrack.data.viewModels

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.nutritrack.data.AuthManager
import com.nutritrack.data.patients.PatientScores
import com.nutritrack.data.patients.PatientsRepository
import kotlinx.coroutines.runBlocking
import kotlin.math.floor

class InsightsViewModel(context: Context) : ViewModel() {
    private val patientRepo = PatientsRepository(context)
    private val activeUserID = AuthManager.getPatientID()!!.toInt()
    private var patientScores: PatientScores
    private var scoresList: List<Float>

    private val categories =
        listOf(
            Pair("Vegetables", 10F),
            Pair("Fruits", 10F),
            Pair("Grains & Cereals", 5F),
            Pair("Whole Grains", 5F),
            Pair("Meat & Alternatives", 10F),
            Pair("Dairy",10F),
            Pair("Water",5F),
            Pair("Saturated Fats", 5F),
            Pair("Unsaturated Fats",5F),
            Pair("Sodium",10F),
            Pair("Sugar",10F),
            Pair("Alcohol",5F),
            Pair("Discretionary Foods", 10F)
        )


    init {
        runBlocking {
            val fetchedScores = patientRepo.getPatientScoresByID(activeUserID)
            patientScores = fetchedScores
            scoresList = listOf(
                fetchedScores.vegetablesHEIFAscore,
                fetchedScores.fruitHEIFAscore,
                fetchedScores.grainsandcerealsHEIFAscore,
                fetchedScores.wholegrainsHEIFAscore,
                fetchedScores.meatandalternativesHEIFAscore,
                fetchedScores.dairyandalternativesHEIFAscore,
                fetchedScores.waterHEIFAscore,
                fetchedScores.saturatedFatHEIFAscore,
                fetchedScores.unsaturatedFatHEIFAscore,
                fetchedScores.sodiumHEIFAscore,
                fetchedScores.sugarHEIFAscore,
                fetchedScores.alcoholHEIFAscore,
                fetchedScores.discretionaryHEIFAscore,
            )
        }
    }

    val score = patientScores.heifatotalscore.toInt()
    val scoreProgress = patientScores.heifatotalscore / 100F
    val scores = categories.mapIndexed { index, category ->
        Triple(
            category.first,
            floor(scoresList[index]) / category.second,
            "${scoresList[index].toInt()}/${category.second.toInt()}"
        )
    }

    class InsightsViewModelFactory(context: Context) : ViewModelProvider.Factory {
        private val context = context.applicationContext
        override fun <T : ViewModel> create(modelClass: Class<T>) =
            InsightsViewModel(context) as T
    }
}