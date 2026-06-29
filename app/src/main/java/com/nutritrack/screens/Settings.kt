package com.nutritrack.screens

import android.content.Context
import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ListAlt
import androidx.compose.material.icons.automirrored.outlined.ExitToApp
import androidx.compose.material.icons.automirrored.outlined.KeyboardArrowRight
import androidx.compose.material.icons.filled.AccountBox
import androidx.compose.material.icons.filled.Password
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material3.BasicAlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import com.nutritrack.components.ErrorMessage
import com.nutritrack.components.TopBar
import com.nutritrack.data.AuthManager
import com.nutritrack.data.viewModels.SettingsViewModel
import com.nutritrack.navigation.BottomBar
import com.nutritrack.navigation.Screen


@Composable
fun SettingsScreen(navController: NavHostController) {
    val context = LocalContext.current
    val viewModel: SettingsViewModel =
        viewModel(factory = SettingsViewModel.SettingsViewModelFactory(context))
    Scaffold(
        topBar = { TopBar("Settings") },
        bottomBar = { BottomBar(navController) },
        modifier = Modifier.fillMaxSize()
    ) { innerPadding ->
        SettingsContent(context, viewModel, Modifier.padding(innerPadding), navController)
    }
}

@Composable
fun SettingsContent(context: Context, viewModel: SettingsViewModel, modifier: Modifier, navController: NavHostController) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp, 0.dp)
            .verticalScroll(rememberScrollState())
    ) {
        Text("Account", color = Color.Gray, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(32.dp))
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(8.dp, 0.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                Icons.Default.Person,
                contentDescription = "Name"
            )
            Spacer(Modifier.width(24.dp))
            Text(viewModel.displayName)
        }
        Spacer(Modifier.height(24.dp))
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(8.dp, 0.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                Icons.Default.Phone,
                contentDescription = "Phone Number"
            )
            Spacer(Modifier.width(24.dp))
            Text(viewModel.displayPhoneNumber)
        }
        Spacer(Modifier.height(24.dp))
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(8.dp, 0.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                Icons.Default.AccountBox,
                contentDescription = "Patient ID"
            )
            Spacer(Modifier.width(24.dp))
            Text(viewModel.id)
        }
        Spacer(Modifier.height(24.dp))
        HorizontalDivider(modifier = Modifier.fillMaxWidth(), color = Color.LightGray)
        Spacer(Modifier.height(32.dp))
        Text("Other Settings", color = Color.Gray, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(8.dp))
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(8.dp, 8.dp)
                .clickable {
                    viewModel.showDetailsModal = true
                },
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row {
                Icon(
                    Icons.AutoMirrored.Filled.ListAlt,
                    contentDescription = "Change Details"
                )
                Spacer(Modifier.width(24.dp))
                Text("Change Details")
            }
            Icon(
                Icons.AutoMirrored.Outlined.KeyboardArrowRight,
                "Change User Details",
                tint = Color.Gray,
                modifier = Modifier.size(48.dp)
            )

        }
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(8.dp, 8.dp)
                .clickable {
                    viewModel.showPasswordModal = true
                },
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row {
                Icon(
                    Icons.Default.Password,
                    contentDescription = "Change Password"
                )
                Spacer(Modifier.width(24.dp))
                Text("Change Password")
            }
            Icon(
                Icons.AutoMirrored.Outlined.KeyboardArrowRight,
                "Update user password",
                tint = Color.Gray,
                modifier = Modifier.size(48.dp)
            )
        }
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(8.dp, 8.dp)
                .clickable {
                    AuthManager.logout()
                    // Prevent users from going back after logging out
                    navController.navigate(Screen.Login.route) {
                        popUpTo(0) { inclusive = true }
                    }
                },
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row {
                Icon(
                    Icons.AutoMirrored.Outlined.ExitToApp,
                    contentDescription = "Logout"
                )
                Spacer(Modifier.width(24.dp))
                Text("Logout")
            }
            Icon(
                Icons.AutoMirrored.Outlined.KeyboardArrowRight,
                "Logout of App",
                tint = Color.Gray,
                modifier = Modifier.size(48.dp)
            )

        }
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(8.dp, 8.dp)
                .clickable {
                    navController.navigate(Screen.ClinicianLogin.route)
                },
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row {
                Icon(
                    Icons.Default.Person,
                    contentDescription = "Clinician Login"
                )
                Spacer(Modifier.width(24.dp))
                Text("Clinician Login")
            }
            Icon(
                Icons.AutoMirrored.Outlined.KeyboardArrowRight,
                "Start Clinician Login",
                tint = Color.Gray,
                modifier = Modifier.size(48.dp)
            )
        }
    }
    DetailsModal(context, viewModel)
    PasswordModal(context,viewModel)
}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailsModal(context: Context, viewModel: SettingsViewModel) {
    if (viewModel.showDetailsModal) {
        BasicAlertDialog(
            onDismissRequest = { viewModel.showDetailsModal = false },
            modifier = Modifier
                .clip(RoundedCornerShape(8.dp))
                .background(Color.White)
                .padding(16.dp)
        ) {
            Column {
                Text("Change Details", fontWeight = FontWeight.Bold, fontSize = 20.sp)
                Spacer(Modifier.height(24.dp))
                OutlinedTextField(
                    value = viewModel.phoneNumber,
                    // Only allows digits to be entered to prevent converting characters to integers
                    onValueChange = { newValue ->
                        viewModel.phoneNumber = newValue.filter { it.isDigit() }
                    },
                    modifier = Modifier.fillMaxWidth(),
                    isError = viewModel.numError,
                    label = {
                        Text(
                            "Phone number",
                            fontWeight = FontWeight.Bold,
                            fontSize = 20.sp
                        )
                    },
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
                Spacer(Modifier.height(64.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Button(
                        onClick = {
                            viewModel.showDetailsModal = false
                            viewModel.resetDetailsInput()
                        },
                        shape = RoundedCornerShape(8.dp),
                    ) {
                        Text("Cancel")
                    }
                    Button(
                        onClick = {
                            viewModel.updateDetails()
                            if (!viewModel.numError && !viewModel.nameError) {
                                viewModel.showDetailsModal = false
                                viewModel.resetDetailsInput()
                                Toast.makeText(context,
                                    "Account Details Updated", Toast.LENGTH_SHORT).show()
                            }
                        },
                        shape = RoundedCornerShape(8.dp),
                    ) {
                        Text("Update Details")
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PasswordModal(context: Context, viewModel: SettingsViewModel) {
    if (viewModel.showPasswordModal) {
        BasicAlertDialog(
            onDismissRequest = { viewModel.showPasswordModal = false },
            modifier = Modifier
                .clip(RoundedCornerShape(8.dp))
                .background(Color.White)
                .padding(16.dp)
        ) {
            Column {
                Text("Change Password", fontWeight = FontWeight.Bold, fontSize = 20.sp)
                Spacer(Modifier.height(24.dp))
                OutlinedTextField(
                    value = viewModel.password,
                    onValueChange = { viewModel.password = it },
                    modifier = Modifier.fillMaxWidth(),
                    label = {
                        Text(
                            "Current Password",
                            fontWeight = FontWeight.Bold,
                            fontSize = 20.sp
                        )
                    },
                    placeholder = { Text("Enter your current Password") },
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                    visualTransformation = PasswordVisualTransformation(),
                    shape = RoundedCornerShape(8.dp),
                )
                ErrorMessage(viewModel.passwordError, "Wrong Current Password")
                Spacer(modifier = Modifier.height(8.dp))
                OutlinedTextField(
                    value = viewModel.newPassword,
                    onValueChange = { viewModel.newPassword = it },
                    modifier = Modifier.fillMaxWidth(),
                    label = {
                        Text(
                            "New Password",
                            fontWeight = FontWeight.Bold,
                            fontSize = 20.sp
                        )
                    },
                    placeholder = { Text("Enter your new Password") },
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                    visualTransformation = PasswordVisualTransformation(),
                    shape = RoundedCornerShape(8.dp),
                )
                Spacer(modifier = Modifier.height(8.dp))
                OutlinedTextField(
                    value = viewModel.confirmNewPassword,
                    onValueChange = { viewModel.confirmNewPassword = it },
                    modifier = Modifier.fillMaxWidth(),
                    label = {
                        Text(
                            "Confirm New Password",
                            fontWeight = FontWeight.Bold,
                            fontSize = 20.sp
                        )
                    },
                    placeholder = { Text("Confirm your new Password") },
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                    visualTransformation = PasswordVisualTransformation(),
                    shape = RoundedCornerShape(8.dp),
                )
                ErrorMessage(viewModel.newPasswordError, "New Passwords are empty or do not match")
                Spacer(Modifier.height(64.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Button(
                        onClick = {
                            viewModel.showPasswordModal = false
                            viewModel.resetPasswordInput()
                        },
                        shape = RoundedCornerShape(8.dp),
                    ) {
                        Text("Cancel")
                    }
                    Button(
                        onClick = {
                            viewModel.updatePassword()
                            if (!viewModel.passwordError && !viewModel.newPasswordError) {
                                viewModel.showPasswordModal = false
                                viewModel.resetPasswordInput()
                                Toast.makeText(context,
                                    "Account Password Updated", Toast.LENGTH_SHORT).show()
                            }
                        },
                        shape = RoundedCornerShape(8.dp),
                    ) {
                        Text("Update Password")
                    }
                }
            }
        }
    }
}

