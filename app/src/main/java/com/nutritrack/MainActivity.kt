package com.nutritrack

import android.content.Context
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.lifecycleScope
import com.nutritrack.data.AuthManager
import com.nutritrack.navigation.NutriTrackNavHost
import com.nutritrack.ui.theme.nutritrackTheme
import com.nutritrack.util.insertPatientsFromCsv
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    private val prefsName = "status"
    private val isFirstLaunchKey = "is_first_launch"
    private val csvFileName = "data.csv"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        handleFirstLaunch()
        AuthManager.getLastLoginUser(this@MainActivity)
        setContent {
            nutritrackTheme {
                NutriTrackNavHost()
            }
        }
    }

    private fun handleFirstLaunch() {
        // Check if it's the first launch and insert patients only on first launch
        val sharedPreferences = getSharedPreferences(prefsName, Context.MODE_PRIVATE)
        val isFirstLaunch = sharedPreferences.getBoolean(isFirstLaunchKey, true)
        if (isFirstLaunch) {
            lifecycleScope.launch {
                try {
                    insertPatientsFromCsv(this@MainActivity, csvFileName)
                    sharedPreferences.edit().putBoolean(isFirstLaunchKey, false).apply()
                } catch (e: Exception) {
                    e.printStackTrace()
                }
            }
        }
    }
}
