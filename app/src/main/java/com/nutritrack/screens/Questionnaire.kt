package com.nutritrack.screens

import android.annotation.SuppressLint
import android.app.TimePickerDialog
import android.content.Context
import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material3.BasicAlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import com.nutritrack.components.TopBar
import com.nutritrack.data.AuthManager
import com.nutritrack.data.viewModels.QuestionnaireViewModel
import com.nutritrack.navigation.Screen
import java.util.Calendar


@Composable
fun QuestionnaireScreen(navController: NavHostController) {
    val context = LocalContext.current
    val viewModel: QuestionnaireViewModel =
        viewModel(factory = QuestionnaireViewModel.FoodIntakeViewModelFactory(context))
    Scaffold(
        topBar = {
            TopBar("Food Intake Questionnaire") {
                IconButton(
                    onClick = {
                        AuthManager.logout()
                        navController.navigate(Screen.Login.route) {
                            popUpTo(0) { inclusive = true }
                        }
                    }
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = "Localized Description"
                    )
                }
            }
        },
        modifier = Modifier.fillMaxSize()
    ) { innerPadding ->
        QuestionnaireContent(context, viewModel, Modifier.padding(innerPadding), navController)
    }

}


@SuppressLint("DefaultLocale")
@Composable
fun timePickerFunction(mTime: MutableState<String>): TimePickerDialog {
    val mContext = LocalContext.current
    val mCalendar = Calendar.getInstance()
    val mHour = mCalendar.get(Calendar.HOUR_OF_DAY)
    val mMinute = mCalendar.get(Calendar.MINUTE)
    mCalendar.time = Calendar.getInstance().time
    return TimePickerDialog(
        mContext,
        { _, hour, minute -> mTime.value = String.format("%02d:%02d", hour, minute) },
        mHour,
        mMinute,
        false
    )
}


@Composable
fun TimeQuery(question: String, dialog: TimePickerDialog, state: MutableState<String>) {
    Row(modifier = Modifier.fillMaxWidth()) {
        Text(question, modifier = Modifier.fillMaxWidth(0.6F), fontSize = 14.sp)
        OutlinedTextField(
            value = state.value,
            onValueChange = {},
            placeholder = { Text("00:00") },
            singleLine = true,
            shape = RoundedCornerShape(8.dp),
            leadingIcon = {
                IconButton(onClick = { dialog.show() }) {
                    Icon(Icons.Default.DateRange, contentDescription = "Time Picker")
                }
            },
            readOnly = true
        )
    }
    Spacer(Modifier.height((8.dp)))
}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PersonaModal(viewModel: QuestionnaireViewModel) {
    // Shows the modal with the details of the selected persona
    if (viewModel.showModal) {
        val (name, description, id) = viewModel.personas[viewModel.viewIndex]
        BasicAlertDialog(
            onDismissRequest = { viewModel.showModal = false },
            modifier = Modifier
                .clip(RoundedCornerShape(8.dp))
                .background(Color.White)
                .padding(16.dp)
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center,
            ) {
                Image(
                    painter = painterResource(id),
                    contentDescription = "$name Image",
                    modifier = Modifier.height(144.dp)
                )
                Spacer(Modifier.height(8.dp))
                Text(name, fontWeight = FontWeight.Bold, fontSize = 20.sp)
                Text(description, fontSize = 10.sp, textAlign = TextAlign.Center)
                Spacer(Modifier.height(8.dp))
                Button(
                    onClick = { viewModel.showModal = false },
                    shape = RoundedCornerShape(8.dp),
                    contentPadding = PaddingValues(36.dp, 12.dp)
                ) { Text("Dismiss") }
            }
        }
    }
}


@Composable
@OptIn(ExperimentalMaterial3Api::class)
fun PersonaOptions(viewModel: QuestionnaireViewModel) {
    ExposedDropdownMenuBox(
        expanded = viewModel.expanded,
        onExpandedChange = { viewModel.expanded = !viewModel.expanded }
    ) {
        OutlinedTextField(
            value = viewModel.personaValue,
            onValueChange = {},
            modifier = Modifier
                .fillMaxWidth()
                .menuAnchor(),
            placeholder = { Text("Select option") },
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
            // Changes the selected index when chosen
            viewModel.personas.forEachIndexed { index, id ->
                DropdownMenuItem(
                    text = { Text(id.first) },
                    onClick = {
                        viewModel.persona = index
                        viewModel.personaValue = id.first
                        viewModel.expanded = false
                    }
                )
            }
        }
    }
}


@Composable
fun QuestionnaireContent(
    context: Context,
    viewModel: QuestionnaireViewModel,
    modifier: Modifier,
    navController: NavHostController
) {
    // Allows each time state to be modified with the time picker
    val timeDialog = viewModel.times.map { timePickerFunction(it) }
    Column(modifier = modifier.verticalScroll(rememberScrollState())) {
        HorizontalDivider(color = Color.LightGray)
        Spacer(Modifier.height(8.dp))
        Column(Modifier.padding(16.dp, 0.dp)) {
            Text(
                "Tick all the food categories you can eat",
                fontWeight = FontWeight.Bold
            )
            // Shows the grid of checkboxes of the keys based on their states
            Row {
                viewModel.categories.chunked(3).forEachIndexed { i, row ->
                    Column {
                        row.forEachIndexed { j, item ->
                            val checkedState = viewModel.foods[3 * i + j]
                            Row(
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Checkbox(
                                    checked = checkedState.value,
                                    onCheckedChange = { checkedState.value = it }
                                )
                                Text(item, fontSize = 15.sp)
                            }
                        }
                    }
                }
            }
            Text(
                "Your Persona",
                fontWeight = FontWeight.Bold,
            )
            Text(
                "People can be broadly classified into 6 different types based on their eating " +
                        "preferences. Click on each button below to find out the different types, " +
                        "and select the type that best fits you!",
                fontSize = 12.sp
            )
            PersonaModal(viewModel)
            // Splits the list into sub-lists of size 3
            viewModel.personas.chunked(3).forEachIndexed { i, row ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    row.forEachIndexed { j, persona ->
                        Button(
                            // Calculate the index of the selected persona in the list based on the
                            // inner and outer index of the sub-list
                            onClick = {
                                viewModel.viewIndex = 3 * i + j
                                viewModel.showModal = true
                            },
                            shape = RoundedCornerShape(8.dp),
                            contentPadding = PaddingValues(8.dp)
                        ) { Text(persona.first, fontSize = 12.sp) }
                    }
                }
            }
        }
        HorizontalDivider(Modifier.padding(0.dp, 8.dp), color = Color.LightGray)
        Column(Modifier.padding(16.dp, 0.dp)) {
            Text("Which persona best fits you?", fontWeight = FontWeight.Bold)
            PersonaOptions(viewModel)
            Spacer(Modifier.height((32.dp)))
            Text("Timings", fontWeight = FontWeight.Bold)
            viewModel.questions.forEachIndexed { index, question ->
                TimeQuery(question, timeDialog[index], viewModel.times[index])
            }

            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Button(
                    shape = RoundedCornerShape(16.dp),
                    contentPadding = PaddingValues(48.dp, 10.dp),
                    onClick = {
                        viewModel.saveFoodIntake()
                        if (!viewModel.personaError && !viewModel.timesError) {
                            Toast.makeText(
                                context,
                                "Preferences have been saved successfully",
                                Toast.LENGTH_SHORT
                            ).show()
                            navController.navigate(Screen.Home.route)
                        } else if (viewModel.personaError) {
                            Toast.makeText(
                                context,
                                "Please select the persona",
                                Toast.LENGTH_SHORT
                            ).show()
                        } else {
                            Toast.makeText(
                                context,
                                "Please enter the times without duplicates",
                                Toast.LENGTH_SHORT
                            ).show()
                        }
                    }
                ) {
                    Icon(Icons.Default.CheckCircle, contentDescription = "Save Icon")
                    Spacer(Modifier.width(8.dp))
                    Text("Save")
                }
            }
        }
    }
}


