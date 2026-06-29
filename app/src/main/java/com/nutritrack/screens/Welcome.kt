package com.nutritrack.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import com.nutritrack.R
import com.nutritrack.data.AuthManager
import com.nutritrack.data.viewModels.WelcomeViewModel
import com.nutritrack.navigation.Screen


@Composable
fun Welcome(navController: NavHostController) {
    val context = LocalContext.current
    val viewModel: WelcomeViewModel =
        viewModel(factory = WelcomeViewModel.WelcomeViewModelFactory(context))
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Bottom
    ) {
        Text("NutriTrack", fontWeight = FontWeight.Bold, fontSize = 48.sp)
        Image(
            painter = painterResource(id = R.drawable.nutritrack_logo),
            contentDescription = "FIT Logo",
            modifier = Modifier.height(144.dp)
        )
        Text(
            "This app provides general health and nutrition information for " +
                    "educational purposes only. It is not intended as medical advice, " +
                    "diagnosis, or treatment. Always consult a qualified healthcare " +
                    "professional before making any changes to your diet, exercise, or " +
                    "health regimen.\n" +
                    "Use this app at your own risk.\n" +
                    "If you’d like to an Accredited Practicing Dietitian (APD), please " +
                    "visit the Monash Nutrition/Dietetics Clinic (discounted rates for " +
                    "students):\n" +
                    "https://www.monash.edu/medicine/scs/nutrition/clinics/nutrition",
            textAlign = TextAlign.Center,
            fontSize = 14.sp,
            modifier = Modifier.padding(16.dp)
        )
        Spacer(Modifier.padding(8.dp))
        Button(
            modifier = Modifier
                .fillMaxWidth()
                .height(60.dp),
            shape = RoundedCornerShape(8.dp),
            onClick = {
                val id = AuthManager.getPatientID()
                if (id != null) {
                    // Head to home page if user has filled in the questionnaire, otherwise head to
                    // questionnaire
                    if (viewModel.savedQuestionnaire) {
                        navController.navigate(Screen.Home.route)
                    }
                    else {
                        navController.navigate(Screen.Questionnaire.route)
                    }
                } else {
                    // Login if no last logged in user
                    navController.navigate(Screen.Login.route)
                }
            }
        ) {
            Text("Login", fontSize = 18.sp)
        }
        Spacer(Modifier.padding(24.dp))
        Text(
            "Designed with ❤️ by Jonah Yip Mathivanan",
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(16.dp)
        )
    }
}