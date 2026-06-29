package com.nutritrack.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import com.nutritrack.components.ErrorMessage
import com.nutritrack.data.viewModels.LoginViewModel
import com.nutritrack.navigation.Screen


@Composable
fun LoginScreen(navController: NavHostController) {
    val context = LocalContext.current
    val viewModel: LoginViewModel =
        viewModel(factory = LoginViewModel.LoginViewModelFactory(context))
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp, vertical = 0.dp)
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(Modifier.height(120.dp))
        Text("Log in", fontWeight = FontWeight.Bold, fontSize = 20.sp)
        Spacer(modifier = Modifier.height(16.dp))
        LoginIDOptions(viewModel)
        Spacer(modifier = Modifier.height(8.dp))
        PasswordInputBox(viewModel)
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            "This app is only for pre-registered users. Please enter your ID and password or" +
                    " Register to claim your account on your first visit",
            fontSize = 14.sp
        )
        Spacer(modifier = Modifier.height(16.dp))
        Button(
            modifier = Modifier
                .fillMaxWidth()
                .height(60.dp),
            shape = RoundedCornerShape(8.dp),
            onClick = {
                viewModel.authenticate()
                if (!viewModel.idError && !viewModel.loginError) {
                    navController.navigate(Screen.Questionnaire.route)
                }

            }
        ) {
            Text("Continue", fontSize = 18.sp)
        }
        Spacer(modifier = Modifier.height(16.dp))
        Button(
            modifier = Modifier
                .fillMaxWidth()
                .height(60.dp),
            shape = RoundedCornerShape(8.dp),
            onClick = {
                navController.navigate(Screen.Register.route)
            }
        ) {
            Text("Register", fontSize = 18.sp)
        }
        Spacer(modifier = Modifier.height(16.dp))
    }
}


@Composable
@OptIn(ExperimentalMaterial3Api::class)
fun LoginIDOptions(viewModel: LoginViewModel) {
    val ids by viewModel.registeredIDs.collectAsState(emptyList())

    ExposedDropdownMenuBox(
        expanded = viewModel.expanded,
        onExpandedChange = { viewModel.expanded = !viewModel.expanded }
    ) {
        OutlinedTextField(
            value = viewModel.idValue,
            onValueChange = {},
            modifier = Modifier
                .fillMaxWidth()
                .menuAnchor(),
            isError = viewModel.idError,
            label = {
                Text(
                    "My ID (Provided by your Clinician)",
                    fontWeight = FontWeight.Bold,
                    fontSize = 20.sp
                )
            },
            placeholder = { Text("Select your ID") },
            singleLine = true,
            shape = RoundedCornerShape(8.dp),
            trailingIcon = {
                ExposedDropdownMenuDefaults.TrailingIcon(expanded = viewModel.expanded)
            },
            readOnly = true
        )
        ExposedDropdownMenu(
            expanded = viewModel.expanded,
            onDismissRequest = { viewModel.expanded = false }
        ) {
            ids.forEach {
                DropdownMenuItem(
                    text = { Text("$it") },
                    onClick = {
                        viewModel.idValue = "$it"
                        viewModel.expanded = false
                    }
                )
            }
        }
    }
    ErrorMessage(viewModel.idError, "Invalid ID")
}


@Composable
fun PasswordInputBox(
    viewModel: LoginViewModel
) {
    OutlinedTextField(
        value = viewModel.password,
        onValueChange = { viewModel.password = it },
        modifier = Modifier.fillMaxWidth(),
        isError = viewModel.loginError,
        label = { Text("Password", fontWeight = FontWeight.Bold, fontSize = 20.sp) },
        placeholder = { Text("Enter your password") },
        singleLine = true,
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
        visualTransformation = PasswordVisualTransformation(),
        shape = RoundedCornerShape(8.dp),
    )
    ErrorMessage(viewModel.loginError, "Invalid Password")
}