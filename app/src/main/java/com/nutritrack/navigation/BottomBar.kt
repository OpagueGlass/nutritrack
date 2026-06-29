package com.nutritrack.navigation

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Insights
import androidx.compose.material.icons.filled.Psychology
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.navigation.compose.currentBackStackEntryAsState
import java.util.Locale


@Composable
fun BottomBar(navController: NavHostController) {
    val routes = listOf(
        Screen.Home.route to Icons.Default.Home,
        Screen.Insights.route to Icons.Default.Insights,
        Screen.NutriCoach.route to Icons.Default.Psychology,
        Screen.Settings.route to Icons.Default.Settings
    )
    val currentBackStackEntry = navController.currentBackStackEntryAsState()
    val currentRoute = currentBackStackEntry.value?.destination?.route
    BottomAppBar(modifier = Modifier.height(72.dp)) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ) {
            routes.forEach { (route, icon) ->
                BottomBarItem(
                    label = route.replaceFirstChar {
                        if (it.isLowerCase()) it.titlecase(Locale.ROOT) else it.toString()
                    },
                    icon = icon,
                    isSelected = currentRoute == route ||
                            (currentRoute in listOf(
                                Screen.ClinicianLogin.route,
                                Screen.ClinicianDashboard.route
                            ) && route == Screen.Settings.route),
                    onClick = { navController.navigate(route) }
                )
            }
        }
    }
}

@Composable
fun BottomBarItem(
    label: String,
    icon: ImageVector,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    TextButton(
        onClick = onClick,
        contentPadding = PaddingValues(8.dp, 1.dp),
        enabled = !isSelected,
        colors = ButtonDefaults.textButtonColors(
            contentColor = Color.Gray,
            disabledContentColor = MaterialTheme.colorScheme.primary
        )
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Icon(icon, contentDescription = label)
            Text(label, fontSize = 12.sp)
        }
    }
}
