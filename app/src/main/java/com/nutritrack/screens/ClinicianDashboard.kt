package com.nutritrack.screens

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import com.nutritrack.components.TopBar
import com.nutritrack.data.genModel.UIState
import com.nutritrack.data.viewModels.ClinicianDashboardViewModel
import com.nutritrack.navigation.BottomBar
import com.nutritrack.navigation.Screen


@Composable
fun ClinicianDashboardScreen(
    navController: NavHostController
) {
    val context = LocalContext.current
    val viewModel: ClinicianDashboardViewModel =
        viewModel(factory = ClinicianDashboardViewModel.ClinicianDashboardViewModelFactory(context))
    Scaffold(
        topBar = { TopBar("Clinician Dashboard") },
        bottomBar = { BottomBar(navController) },
        modifier = Modifier.fillMaxSize()
    ) { innerPadding ->
        ClinicianDashboardContent(viewModel, Modifier.padding(innerPadding), navController)
    }
}

@Composable
fun ClinicianDashboardContent(
    viewModel: ClinicianDashboardViewModel,
    modifier: Modifier,
    navController: NavHostController
) {
    val uiState by viewModel.uiState.collectAsState()
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp, 0.dp)
            .verticalScroll(rememberScrollState())
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .border(1.dp, color = Color.LightGray, shape = RoundedCornerShape(8.dp))
                .padding(8.dp, 4.dp)
        ) {
            Text("Average HEIFA (Male)    ", fontWeight = FontWeight.Bold)
            Text(":  ${viewModel.averageMaleHEIFAScore}")
        }
        Spacer(modifier = Modifier.height(12.dp))
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .border(1.dp, color = Color.LightGray, shape = RoundedCornerShape(8.dp))
                .padding(8.dp, 4.dp)
        ) {
            Text("Average HEIFA (Female)", fontWeight = FontWeight.Bold)
            Text(":  ${viewModel.averageFemaleHEIFAScore}")
        }
        Spacer(Modifier.height(16.dp))
        HorizontalDivider(
            modifier = Modifier
                .fillMaxWidth()
                .padding(8.dp, 8.dp),
            color = Color.LightGray
        )
        Spacer(Modifier.height(8.dp))
        Button(
            modifier = Modifier
                .fillMaxWidth(0.8F)
                .height(60.dp),
            shape = RoundedCornerShape(8.dp),
            onClick = {
                viewModel.findDataPattern()
            },
            enabled = uiState !is UIState.Loading
        ) {
            Icon(Icons.Default.Search, "Search Patterns")
            Spacer(Modifier.width(8.dp))
            Text("Find Data Pattern", fontSize = 20.sp)
        }
        Spacer(Modifier.height(16.dp))
        Column(Modifier
            .fillMaxWidth()
            .defaultMinSize(minHeight = 456.dp)) {
            when (uiState) {
                is UIState.Loading -> {
                    CircularProgressIndicator(modifier = Modifier.align(Alignment.CenterHorizontally))
                }
                is UIState.Success -> {
                    viewModel.patterns.forEach { pattern ->
                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 8.dp, vertical = 4.dp),
                            elevation = CardDefaults.elevatedCardElevation()
                        ) {
                            Column(
                                verticalArrangement = Arrangement.Center,
                                modifier = Modifier.padding(4.dp)
                            ) {
                                Text(pattern.title, fontWeight = FontWeight.Bold)
                                Text(pattern.content, fontSize = 12.sp)
                            }
                        }
                    }
                }
                is UIState.Error -> {
                    Text((uiState as UIState.Error).errorMessage, color = Color.Red)
                }
            }
        }

        Spacer(Modifier.height(8.dp))
        Row(horizontalArrangement = Arrangement.End, modifier = Modifier.fillMaxWidth()) {

            Button(
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.height(50.dp),
                contentPadding = PaddingValues(36.dp, 8.dp),
                onClick = {
                    navController.navigate(Screen.Settings.route)
                }
            ) {
                Text("Done", fontSize = 20.sp)
            }
        }
        Spacer(Modifier.height(16.dp))
    }
}
