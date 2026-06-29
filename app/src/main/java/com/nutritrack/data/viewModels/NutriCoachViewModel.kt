package com.nutritrack.data.viewModels

import android.content.Context
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.nutritrack.data.AuthManager
import com.nutritrack.data.fruit.FruitInfoRepository
import com.nutritrack.data.genModel.GenModelRepository
import com.nutritrack.data.genModel.UIState
import com.nutritrack.data.patients.Patient
import com.nutritrack.data.patients.PatientsRepository
import com.nutritrack.data.tips.Tip
import com.nutritrack.data.tips.TipRepository

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking

class NutriCoachViewModel(context: Context) : ViewModel() {
    private val patientRepo = PatientsRepository(context)
    private val tipDao = TipRepository(context)
    private val activeUserID = AuthManager.getPatientID()!!.toInt()
    private val fruitInfoRepo = FruitInfoRepository()
    private val genModelRepo = GenModelRepository()
    private var patient: Patient
    private val _uiState: MutableStateFlow<UIState> = MutableStateFlow(UIState.Initial)
    private val defaultPrompt =
        "Generate a short encouraging message to help someone improve their fruit intake."

    private fun generatePatientPrompt(patient: Patient?): String {
        if (patient == null) {
            return defaultPrompt
        }
        return "Using the person's current fruit intake data—fruit HEIFA score is " +
                "${patient.fruitHEIFAscore}/10, with ${patient.fruitservesize} serves and " +
                "${patient.fruitvariationsscore} varieties of fruit consumed—and " +
                "the different types of fruits consumed across categories are " +
                "pome fruit (${patient.fruitPome}), tropical and subtropical fruit " +
                "(${patient.fruitTropicalandsubtropical}), berry fruit (${patient.fruitBerry}), stone" +
                " fruit (${patient.fruitStone}), citrus fruit (${patient.fruitCitrus}), and other " +
                "fruit (${patient.fruitOther}) —and their vegetable intake data—vegetables HEIFA " +
                "score is ${patient.vegetablesHEIFAscore}/10, and serve size of " +
                "${patient.vegetableswithlegumesallocatedservesize} with legumes allocated and" +
                "legumes allocated to vegetables is ${patient.legumesallocatedVegetables}, " +
                "and ${patient.vegetablesvariationsscore} varieties of vegetables consumed-and the " +
                "different types of vegetables consumed are: cruciferous " +
                "(${patient.vegetablesCruciferous}), tuber and bulb (${patient.vegetablesTuberandbulb})," +
                " other vegetables (${patient.vegetablesOther}), legumes (${patient.legumes}), green " +
                "vegetables (${patient.vegetablesGreen}), and red and orange vegetables " +
                "(${patient.vegetablesRedandorange})—write a short, positive, and encouraging " +
                "message within 90 words to motivate them to include more fruits and vegetables in " +
                "their daily meals. Focus on the benefits of variety and regular fruit and " +
                "vegetable consumption while briefly mentioning the category they are lacking in, " +
                "and keep the tone friendly, supportive and use emojis."
    }

    val uiState: StateFlow<UIState> = _uiState.asStateFlow()
    val interactionSource = MutableInteractionSource()
    val tips = tipDao.getPatientTips(activeUserID)

    init {
        runBlocking {
            patient = patientRepo.getPatientByID(activeUserID)
        }
    }
    val isFruitScoreOptimal = patient.fruitservesize >= 2 && patient.fruitvariationsscore >= 5
    var fruitName by mutableStateOf("")
    var family by mutableStateOf("")
    var calories by mutableStateOf("")
    var fat by mutableStateOf("")
    var sugar by mutableStateOf("")
    var carbohydrates by mutableStateOf("")
    var protein by mutableStateOf("")

    var fruitError by mutableStateOf(false)
    var showModal by mutableStateOf(false)

    fun getFruitInfo() {
        viewModelScope.launch {
            if (fruitName.lowercase() != "all") {
                val fruitInfo = fruitInfoRepo.getFruitInfo(fruitName)
                if (fruitInfo != null) {
                    family = fruitInfo.family
                    val nutrition = fruitInfo.nutritions
                    calories = nutrition.calories.toString()
                    fat = nutrition.fat.toString()
                    sugar = nutrition.sugar.toString()
                    carbohydrates = nutrition.carbohydrates.toString()
                    protein = nutrition.protein.toString()
                    fruitError = false
                } else {
                    fruitError = true
                }
            } else {
                fruitError = true
            }
        }
    }

    fun makePrompt() {
        _uiState.value = UIState.Loading
        val prompt = generatePatientPrompt(patient)
        viewModelScope.launch {
            try {
                val response = genModelRepo.generateText(prompt)
                response.text?.let { result ->
                    _uiState.value = UIState.Success(result)
                    val tip = Tip(patientID = activeUserID, content = result)
                    tipDao.insert(tip)
                }
            } catch (e: Exception) {
                _uiState.value = UIState.Error(e.localizedMessage ?: "")
            }
        }
    }


    class NutriCoachViewModelFactory(context: Context) : ViewModelProvider.Factory {
        private val context = context.applicationContext
        override fun <T : ViewModel> create(modelClass: Class<T>) =
            NutriCoachViewModel(context) as T
    }
}