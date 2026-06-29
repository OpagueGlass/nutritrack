package com.nutritrack.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.nutritrack.screens.ClinicianDashboardScreen
import com.nutritrack.screens.ClinicianLoginScreen
import com.nutritrack.screens.HomeScreen
import com.nutritrack.screens.InsightsScreen
import com.nutritrack.screens.LoginScreen
import com.nutritrack.screens.NutriCoachScreen
import com.nutritrack.screens.QuestionnaireScreen
import com.nutritrack.screens.RegisterScreen
import com.nutritrack.screens.SettingsScreen
import com.nutritrack.screens.Welcome

@Composable
fun NutriTrackNavHost(navController: NavHostController = rememberNavController()) {
    NavHost(
        navController = navController,
        startDestination = Screen.Welcome.route
    ) {
        Screen.entries.forEach { screen ->
            composable(screen.route) { screen.content(navController) }
        }
    }
}

enum class Screen(val route: String, val content: @Composable (NavHostController) -> Unit) {
    Welcome("welcome", { Welcome(it) }),
    Login("login", { LoginScreen(it) }),
    Register("register", { RegisterScreen(it) }),
    Questionnaire("questionnaire", { QuestionnaireScreen(it) }),
    Home("home", { HomeScreen(it) }),
    Insights("insights", { InsightsScreen(it) }),
    NutriCoach("nutriCoach", { NutriCoachScreen(it) }),
    Settings("settings", { SettingsScreen(it) }),
    ClinicianLogin("clinicianLogin", { ClinicianLoginScreen(it) }),
    ClinicianDashboard("clinicianDashboard", { ClinicianDashboardScreen(it) });
}