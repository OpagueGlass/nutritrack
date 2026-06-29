package com.nutritrack.util

import android.content.Context
import com.nutritrack.data.patients.Patient
import com.nutritrack.data.patients.PatientsRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.BufferedReader
import java.io.InputStreamReader


suspend fun insertPatientsFromCsv(
    context: Context,
    fileName: String,
) {
    withContext(Dispatchers.IO) {
        val patients = mutableListOf<Patient>()
        val inputStream = context.assets.open(fileName)
        val reader = BufferedReader(InputStreamReader(inputStream))
        val patientRepo = PatientsRepository(context)

        reader.useLines { lines ->
            lines.drop(1).forEach { line ->
                val values = line.split(",")
                // Only store a single store based on sex
                val shift = if (values[2] == "Male") 0 else 1
                val patient = Patient(
                    id = values[1].toInt(),
                    phoneNumber = values[0],
                    sex = values[2],
                    heifatotalscore = values[3 + shift].toFloat(),
                    discretionaryHEIFAscore = values[5 + shift].toFloat(),
                    discretionaryservesize = values[7].toFloat(),
                    vegetablesHEIFAscore = values[8 + shift].toFloat(),
                    vegetableswithlegumesallocatedservesize = values[10].toFloat(),
                    legumesallocatedVegetables = values[11].toFloat(),
                    vegetablesvariationsscore = values[12].toFloat(),
                    vegetablesCruciferous = values[13].toFloat(),
                    vegetablesTuberandbulb = values[14].toFloat(),
                    vegetablesOther = values[15].toFloat(),
                    legumes = values[16].toFloat(),
                    vegetablesGreen = values[17].toFloat(),
                    vegetablesRedandorange = values[18].toFloat(),
                    fruitHEIFAscore = values[19 + shift].toFloat(),
                    fruitservesize = values[21].toFloat(),
                    fruitvariationsscore = values[22].toFloat(),
                    fruitPome = values[23].toFloat(),
                    fruitTropicalandsubtropical = values[24].toFloat(),
                    fruitBerry = values[25].toFloat(),
                    fruitStone = values[26].toFloat(),
                    fruitCitrus = values[27].toFloat(),
                    fruitOther = values[28].toFloat(),
                    grainsandcerealsHEIFAscore = values[29 + shift].toFloat(),
                    grainsandcerealsservesize = values[31].toFloat(),
                    grainsandcerealsNonwholegrains = values[32].toFloat(),
                    wholegrainsHEIFAscore = values[33 + shift].toFloat(),
                    wholegrainsservesize = values[35].toFloat(),
                    meatandalternativesHEIFAscore = values[36 + shift].toFloat(),
                    meatandalternativeswithlegumesallocatedservesize = values[38].toFloat(),
                    legumesallocatedMeatandalternatives = values[39].toFloat(),
                    dairyandalternativesHEIFAscore = values[40 + shift].toFloat(),
                    dairyandalternativesservesize = values[42].toFloat(),
                    sodiumHEIFAscore = values[43 + shift].toFloat(),
                    sodiummgmilligrams = values[45].toFloat(),
                    alcoholHEIFAscore = values[46 + shift].toFloat(),
                    alcoholstandarddrinks = values[48].toFloat(),
                    waterHEIFAscore = values[49 + shift].toFloat(),
                    water = values[51].toFloat(),
                    waterTotalmL = values[52].toFloat(),
                    beverageTotalmL = values[53].toFloat(),
                    sugarHEIFAscore = values[54 + shift].toFloat(),
                    sugar = values[56].toFloat(),
                    saturatedFatHEIFAscore = values[57 + shift].toFloat(),
                    saturatedFat = values[59].toFloat(),
                    unsaturatedFatHEIFAscore = values[60 + shift].toFloat(),
                    unsaturatedFatservesize = values[62].toFloat(),
                )
                patients.add(patient)
            }

            patients.forEach { patient ->
                patientRepo.insert(patient)
            }
        }
    }
}