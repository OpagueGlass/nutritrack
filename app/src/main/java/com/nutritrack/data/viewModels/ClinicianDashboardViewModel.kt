package com.nutritrack.data.viewModels

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.nutritrack.data.genModel.GenModelRepository
import com.nutritrack.data.genModel.UIState
import com.nutritrack.data.patients.Patient
import com.nutritrack.data.patients.PatientsRepository
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import kotlin.math.round


class ClinicianDashboardViewModel(context: Context) : ViewModel() {
    private val patientRepo = PatientsRepository(context)
    private val genModelRepo = GenModelRepository()
    private val _uiState: MutableStateFlow<UIState> = MutableStateFlow(UIState.Initial)
    private var patients: List<Patient>
    val uiState: StateFlow<UIState> = _uiState.asStateFlow()
    var averageMaleHEIFAScore: String
    var averageFemaleHEIFAScore: String
    var patterns = emptyList<Pattern>()

    init {
        runBlocking {
            // Round scores to 1 decimal place for readability
            averageMaleHEIFAScore =
                (round(patientRepo.getAverageMaleHEIFAScore() * 10) / 10).toString()
            averageFemaleHEIFAScore =
                (round(patientRepo.getAverageFemaleHEIFAScore() * 10) / 10).toString()
            patients = patientRepo.getAllPatients()
        }
    }
    private fun generatePatientHeader(): String {
        return "Sex, HEIFA total score, Discretionary HEIFA score, Discretionary serve size, Vegetables HEIFA score, " +
                "Vegetables with legumes allocated serve size, Legumes allocated Vegetables, Vegetables variations score, " +
                "Vegetables Cruciferous, Vegetables Tuber and bulb, Vegetables Other, Legumes, Vegetables Green, " +
                "Vegetables Red and orange, Fruit HEIFA score, Fruit serve size, Fruit variations score, Fruit Pome, " +
                "Fruit Tropical and subtropical, Fruit Berry, Fruit Stone, Fruit Citrus, Fruit Other, Grains and cereals " +
                "HEIFA score, Grains and cereals serve size, Grains and cereals Non whole grains, Whole grains HEIFA score, " +
                "Whole grains serve size, Meat and alternatives HEIFA score, Meat and alternatives with legumes allocated " +
                "serve size, Legumes allocated Meat and alternatives, Dairy and alternatives HEIFA score, Dairy and " +
                "alternatives serve size, Sodium HEIFA score, Sodium mg milligrams, Alcohol HEIFA score, Alcohol standard " +
                "drinks, Water HEIFA score, Water, Water Total mL, Beverage Total mL, Sugar HEIFA score, Sugar, Saturated " +
                "Fat HEIFA score, Saturated Fat, Unsaturated Fat HEIFA score, Unsaturated Fat serve size\n"
    }

    private fun generatePatientValues(patient: Patient): String {
        return "${patient.sex}, ${patient.heifatotalscore}, ${patient.discretionaryHEIFAscore}, ${patient.discretionaryservesize}, " +
                "${patient.vegetablesHEIFAscore}, ${patient.vegetableswithlegumesallocatedservesize}, " +
                "${patient.legumesallocatedVegetables}, ${patient.vegetablesvariationsscore}, ${patient.vegetablesCruciferous}, " +
                "${patient.vegetablesTuberandbulb}, ${patient.vegetablesOther}, ${patient.legumes}, ${patient.vegetablesGreen}, " +
                "${patient.vegetablesRedandorange}, ${patient.fruitHEIFAscore}, ${patient.fruitservesize}, " +
                "${patient.fruitvariationsscore}, ${patient.fruitPome}, ${patient.fruitTropicalandsubtropical}, " +
                "${patient.fruitBerry}, ${patient.fruitStone}, ${patient.fruitCitrus}, ${patient.fruitOther}, " +
                "${patient.grainsandcerealsHEIFAscore}, ${patient.grainsandcerealsservesize}, ${patient.grainsandcerealsNonwholegrains}, " +
                "${patient.wholegrainsHEIFAscore}, ${patient.wholegrainsservesize}, ${patient.meatandalternativesHEIFAscore}, " +
                "${patient.meatandalternativeswithlegumesallocatedservesize}, ${patient.legumesallocatedMeatandalternatives}, " +
                "${patient.dairyandalternativesHEIFAscore}, ${patient.dairyandalternativesservesize}, ${patient.sodiumHEIFAscore}, " +
                "${patient.sodiummgmilligrams}, ${patient.alcoholHEIFAscore}, ${patient.alcoholstandarddrinks}, " +
                "${patient.waterHEIFAscore}, ${patient.water}, ${patient.waterTotalmL}, ${patient.beverageTotalmL}, " +
                "${patient.sugarHEIFAscore}, ${patient.sugar}, ${patient.saturatedFatHEIFAscore}, ${patient.saturatedFat}, " +
                "${patient.unsaturatedFatHEIFAscore}, ${patient.unsaturatedFatservesize}\n"
    }

    private fun generatePatternPrompt(patients: List<Patient>): String {
        return "Find 3 interesting patterns by analysing the patient data below\n" +
                generatePatientHeader() +
                patients.joinToString("") { generatePatientValues(it) } +
                "Only output 3 raw JSON objects, each with a \"title\" as the main heading and " +
                "\"content\" as the respective text. Keep the content concise. Do not include any" +
                " extra explanation or formatting.\n The format is shown below: \n" +
                "{\"title\": main heading, \"content\": Content of the pattern}\n" +
                "{\"title\": main heading, \"content\": Content of the pattern}\n" +
                "{\"title\": main heading, \"content\": Content of the pattern}\n"
    }

    data class Pattern(
        val title: String,
        val content: String
    )

    private fun parseResult(result: String): List<Pattern> {
        // Remove formatting from the output and convert to a list
        val cleanedJsonList = result
            .replace("```json", "")
            .replace("```", "")
            .trim()
            .split("\n")
            .filter { it.isNotBlank() }
            .joinToString(",", prefix = "[", postfix = "]")
        val gson = Gson()
        val listType = object : TypeToken<List<Pattern>>() {}.type
        return gson.fromJson(cleanedJsonList, listType)
    }


    fun findDataPattern() {
        _uiState.value = UIState.Loading
        viewModelScope.launch {
            try {
                val prompt = generatePatternPrompt(patients)
                val response = genModelRepo.generateText(prompt)
                response.text?.let { result ->
                    patterns = parseResult(result)
                    _uiState.value = UIState.Success("Output Generated")
                }
            } catch (e: Exception) {
                _uiState.value = UIState.Error(e.localizedMessage ?: "")
            }
        }
    }


    class ClinicianDashboardViewModelFactory(context: Context) : ViewModelProvider.Factory {
        private val context = context.applicationContext
        override fun <T : ViewModel> create(modelClass: Class<T>) =
            ClinicianDashboardViewModel(context) as T
    }
}