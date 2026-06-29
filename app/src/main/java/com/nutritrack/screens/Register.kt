package com.nutritrack.screens


import android.widget.Toast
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
import com.nutritrack.data.viewModels.RegisterViewModel
import com.nutritrack.navigation.Screen


@Composable
fun RegisterScreen(navController: NavHostController) {
    val context = LocalContext.current
    val viewModel: RegisterViewModel =
        viewModel(factory = RegisterViewModel.RegisterViewModelFactory(context))
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp, vertical = 0.dp)
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(Modifier.height(120.dp))
        Text("Register", fontWeight = FontWeight.Bold, fontSize = 20.sp)
        Spacer(modifier = Modifier.height(16.dp))
        RegisterIDOptions(viewModel)
        Spacer(modifier = Modifier.height(8.dp))
        OutlinedTextField(
            value = viewModel.phoneNumber,
            // Only allows digits to be entered to prevent converting characters to integers
            onValueChange = { newValue ->
                viewModel.phoneNumber = newValue.filter { it.isDigit() }
            },
            modifier = Modifier.fillMaxWidth(),
            isError = viewModel.numError,
            label = { Text("Phone number", fontWeight = FontWeight.Bold, fontSize = 20.sp) },
            placeholder = { Text("Enter your number") },
            singleLine = true,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            visualTransformation = PasswordVisualTransformation(),
            shape = RoundedCornerShape(8.dp),
        )
        ErrorMessage(viewModel.numError, "Invalid Number")
        Spacer(modifier = Modifier.height(8.dp))
        OutlinedTextField(
            value = viewModel.name,
            onValueChange = { viewModel.name = it },
            modifier = Modifier.fillMaxWidth(),
            label = { Text("Name", fontWeight = FontWeight.Bold, fontSize = 20.sp) },
            placeholder = { Text("Enter your name") },
            singleLine = true,
            shape = RoundedCornerShape(8.dp),
        )
        ErrorMessage(viewModel.nameError, "Invalid Name")
        Spacer(modifier = Modifier.height(8.dp))
        OutlinedTextField(
            value = viewModel.password,
            onValueChange = { viewModel.password = it },
            modifier = Modifier.fillMaxWidth(),
            label = { Text("Password", fontWeight = FontWeight.Bold, fontSize = 20.sp) },
            placeholder = { Text("Enter your Password") },
            singleLine = true,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
            visualTransformation = PasswordVisualTransformation(),
            shape = RoundedCornerShape(8.dp),
        )
        Spacer(modifier = Modifier.height(8.dp))
        OutlinedTextField(
            value = viewModel.confirmPassword,
            onValueChange = { viewModel.confirmPassword = it },
            modifier = Modifier.fillMaxWidth(),
            label = {
                Text(
                    "Confirm Password",
                    fontWeight = FontWeight.Bold,
                    fontSize = 20.sp
                )
            },
            placeholder = { Text("Confirm your Password") },
            singleLine = true,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
            visualTransformation = PasswordVisualTransformation(),
            shape = RoundedCornerShape(8.dp),
        )
        ErrorMessage(viewModel.passwordError, "Passwords are empty or do not match")
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            "This app is only for pre-registered users. Please enter your ID, phone number, " +
                    "name and password to claim your account",
            fontSize = 14.sp
        )
        Spacer(modifier = Modifier.height(16.dp))
        Button(
            modifier = Modifier
                .fillMaxWidth()
                .height(60.dp),
            shape = RoundedCornerShape(8.dp),
            onClick = {
                viewModel.register()
                if (!viewModel.idError && !viewModel.numError && !viewModel.passwordError && !viewModel.nameError) {
                    Toast.makeText(context, "Account Registered", Toast.LENGTH_SHORT).show()
                }
            }
        ) {
            Text("Register", fontSize = 18.sp)
        }
        Spacer(modifier = Modifier.height(16.dp))
        Button(
            modifier = Modifier
                .fillMaxWidth()
                .height(60.dp),
            shape = RoundedCornerShape(8.dp),
            onClick = {
                navController.navigate(Screen.Login.route)
            }
        ) {
            Text("Login", fontSize = 18.sp)
        }
        Spacer(modifier = Modifier.height(16.dp))
    }
}


@Composable
@OptIn(ExperimentalMaterial3Api::class)
fun RegisterIDOptions(viewModel: RegisterViewModel) {
    val ids by viewModel.unregisteredIDs.collectAsState(emptyList())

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

