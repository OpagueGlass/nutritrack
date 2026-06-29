package com.nutritrack.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Login
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import com.nutritrack.components.ErrorMessage
import com.nutritrack.components.TopBar
import com.nutritrack.data.viewModels.ClinicianLoginViewModel
import com.nutritrack.navigation.BottomBar
import com.nutritrack.navigation.Screen


@Composable
fun ClinicianLoginScreen(navController: NavHostController) {
    val viewModel: ClinicianLoginViewModel =
        viewModel(factory = ClinicianLoginViewModel.ClinicianLoginViewModelFactory())
    Scaffold(
        topBar = { TopBar("Clinician Login") },
        bottomBar = { BottomBar(navController) },
        modifier = Modifier.fillMaxSize()
    ) { innerPadding ->
        ClinicianLoginContent(viewModel, Modifier.padding(innerPadding), navController)
    }
}


@Composable
fun ClinicianLoginContent(viewModel: ClinicianLoginViewModel, modifier: Modifier, navController: NavHostController) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp, 0.dp)
            .verticalScroll(rememberScrollState())
    ) {
        Spacer(Modifier.height(32.dp))
        OutlinedTextField(
            value = viewModel.key,
            onValueChange = { viewModel.key = it },
            modifier = Modifier.fillMaxWidth(),
            isError = viewModel.keyError,
            label = { Text("Clinician Key", fontWeight = FontWeight.Bold, fontSize = 20.sp) },
            placeholder = { Text("Enter your clinician key") },
            singleLine = true,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
            visualTransformation = PasswordVisualTransformation(),
            shape = RoundedCornerShape(8.dp),
        )
        ErrorMessage(viewModel.keyError, "Invalid Clinician Key")
        Spacer(Modifier.height(64.dp))
        Button(
            modifier = Modifier.align(Alignment.End)
                .fillMaxWidth()
                .height(60.dp)
                .height(50.dp),
            shape = RoundedCornerShape(8.dp),
            onClick = {
                viewModel.validate()
                if (!viewModel.keyError) {
                    navController.navigate(Screen.ClinicianDashboard.route)
                }
            }
        ) {
            Icon(Icons.AutoMirrored.Filled.Login, "Clinician Login")
            Spacer(Modifier.width(8.dp))
            Text("Clinician Login", fontSize = 18.sp)
        }
    }

}
