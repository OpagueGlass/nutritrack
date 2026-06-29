package com.nutritrack.screens

import android.content.Context
import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Forum
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.TipsAndUpdates
import androidx.compose.material3.BasicAlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import coil.compose.AsyncImage
import com.nutritrack.components.TopBar
import com.nutritrack.data.genModel.UIState
import com.nutritrack.data.viewModels.NutriCoachViewModel
import com.nutritrack.navigation.BottomBar


@Composable
fun NutriCoachScreen(navController: NavHostController) {
    val context = LocalContext.current
    val viewModel: NutriCoachViewModel =
        viewModel(factory = NutriCoachViewModel.NutriCoachViewModelFactory(context))
    Scaffold(
        topBar = { TopBar("NutriCoach") },
        bottomBar = { BottomBar(navController) },
        modifier = Modifier.fillMaxSize()
    ) { innerPadding ->
        NutriCoachContent(context, viewModel, Modifier.padding(innerPadding))
    }
}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TipsModal(viewModel: NutriCoachViewModel) {
    val tips by viewModel.tips.collectAsState(emptyList())

    if (viewModel.showModal) {
        BasicAlertDialog(
            onDismissRequest = { viewModel.showModal = false },
            modifier = Modifier
                .clip(RoundedCornerShape(8.dp))
                .background(Color.White)
                .padding(16.dp)
                .fillMaxHeight(0.6F)
        ) {

            Column {
                Text("AI Tips", fontWeight = FontWeight.Bold, fontSize = 20.sp)
                Spacer(Modifier.height(24.dp))
                LazyColumn(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f)
                ) {
                    items(tips) { tip ->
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
                                Text(tip.content, fontSize = 12.sp)
                            }
                        }
                    }
                }
                Spacer(Modifier.height(16.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.End
                ) {
                    Button(
                        onClick = { viewModel.showModal = false },
                        shape = RoundedCornerShape(8.dp),
                    ) {
                        Text("Done")
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FruitDetails(context: Context, viewModel: NutriCoachViewModel){
    if (viewModel.isFruitScoreOptimal){
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(4.dp, 0.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            AsyncImage(
                model = "https://picsum.photos/800",
                contentDescription = "Random Image",
            )
        }
    }
    else {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(4.dp, 0.dp),
            horizontalAlignment = Alignment.Start
        ) {
            Text("Fruit Name", fontWeight = FontWeight.Bold)
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                BasicTextField(
                    modifier = Modifier
                        .fillMaxWidth(0.6F)
                        .height(40.dp)
                        .border(1.dp, Color.Gray, shape = RoundedCornerShape(16.dp)),
                    value = viewModel.fruitName,
                    onValueChange = {
                        viewModel.fruitName = it
                    },
                    interactionSource = viewModel.interactionSource,
                    singleLine = true,
                    decorationBox = { innerTextField ->
                        OutlinedTextFieldDefaults.DecorationBox(
                            value = viewModel.fruitName,
                            innerTextField = innerTextField,
                            placeholder = { Text("banana", modifier = Modifier.padding(0.dp)) },
                            enabled = true,
                            singleLine = true,
                            visualTransformation = VisualTransformation.None,
                            contentPadding = PaddingValues(8.dp, 0.dp),
                            interactionSource = viewModel.interactionSource,
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = Color.Transparent,
                                unfocusedBorderColor = Color.Transparent,
                                errorBorderColor = Color.Transparent
                            )
                        )
                    }
                )
                Spacer(modifier = Modifier.width(16.dp))
                Button(
                    onClick = {
                        viewModel.getFruitInfo()
                        if (viewModel.fruitError) {
                            Toast.makeText(context, "Fruit Not Found", Toast.LENGTH_SHORT).show()
                        }
                    },
                    shape = RoundedCornerShape(12.dp),
                    contentPadding = PaddingValues(8.dp),
                    modifier = Modifier
                        .width(128.dp)
                        .height(48.dp)
                ) {
                    Icon(Icons.Default.Search, "Fruit Details")
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Details", fontSize = 16.sp)
                }
            }
        }
        Spacer(modifier = Modifier.height(8.dp))
        Column(modifier = Modifier.padding(4.dp, 4.dp)) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .border(1.dp, color = Color.LightGray, shape = RoundedCornerShape(8.dp))
                    .padding(8.dp, 4.dp)
            ) {
                Text("Family", modifier = Modifier.fillMaxWidth(0.40F))
                Text(":  ${viewModel.family}")
            }
            Spacer(modifier = Modifier.height(4.dp))
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .border(1.dp, color = Color.LightGray, shape = RoundedCornerShape(8.dp))
                    .padding(8.dp, 4.dp)
            ) {
                Text("Calories", modifier = Modifier.fillMaxWidth(0.40F))
                Text(":  ${viewModel.calories}")
            }
            Spacer(modifier = Modifier.height(4.dp))
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .border(1.dp, color = Color.LightGray, shape = RoundedCornerShape(8.dp))
                    .padding(8.dp, 4.dp)
            ) {
                Text("Fat", modifier = Modifier.fillMaxWidth(0.40F))
                Text(":  ${viewModel.fat}")
            }
            Spacer(modifier = Modifier.height(4.dp))
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .border(1.dp, color = Color.LightGray, shape = RoundedCornerShape(8.dp))
                    .padding(8.dp, 4.dp)
            ) {
                Text("Sugar", modifier = Modifier.fillMaxWidth(0.40F))
                Text(":  ${viewModel.sugar}")
            }
            Spacer(modifier = Modifier.height(4.dp))
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .border(1.dp, color = Color.LightGray, shape = RoundedCornerShape(8.dp))
                    .padding(8.dp, 4.dp)
            ) {
                Text("Carbohydrates", modifier = Modifier.fillMaxWidth(0.4F))
                Text(":  ${viewModel.carbohydrates}")
            }
            Spacer(modifier = Modifier.height(4.dp))
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .border(1.dp, color = Color.LightGray, shape = RoundedCornerShape(8.dp))
                    .padding(8.dp, 4.dp)
            ) {
                Text("Protein", modifier = Modifier.fillMaxWidth(0.40F))
                Text(":  ${viewModel.protein}")
            }
            Spacer(modifier = Modifier.height(4.dp))
        }
    }
}




@Composable
fun NutriCoachContent(context: Context, viewModel: NutriCoachViewModel, modifier: Modifier) {
    val uiState by viewModel.uiState.collectAsState()
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp, 0.dp)
            .verticalScroll(rememberScrollState())
    ) {
        FruitDetails(context, viewModel)
        Spacer(Modifier.height(8.dp))
        HorizontalDivider(
            modifier = Modifier
                .fillMaxWidth()
                .padding(8.dp, 8.dp),
            color = Color.LightGray
        )
        Column(Modifier.padding(8.dp, 4.dp)) {
            Button(
                onClick = { viewModel.makePrompt() },
                shape = RoundedCornerShape(12.dp),
                contentPadding = PaddingValues(12.dp, 8.dp),
                enabled = uiState !is UIState.Loading
            ) {
                Icon(Icons.Default.Forum, "Get AI Motivational Message")
                Spacer(modifier = Modifier.width(8.dp))
                Text("Motivational Message (AI)")
            }
        }
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .defaultMinSize(minHeight = 256.dp)
        ) {
            when (uiState) {
                is UIState.Loading -> {
                    CircularProgressIndicator(modifier = Modifier.align(Alignment.CenterHorizontally))
                }

                is UIState.Success -> {
                    Text((uiState as UIState.Success).outputText)
        }

                is UIState.Error -> {
                    Text((uiState as UIState.Error).errorMessage, color = Color.Red)
                }
            }
        }
        Spacer(Modifier.height(8.dp))
        Row(
            horizontalArrangement = Arrangement.End,
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.fillMaxWidth()
        )
        {
            Button(
                onClick = { viewModel.showModal = true },
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.height(50.dp)
            ) {
                Icon(Icons.Default.TipsAndUpdates, "Fruit Details")
                Spacer(modifier = Modifier.width(8.dp))
                Text("Show All Tips", fontSize = 16.sp)
            }
        }
        Spacer(Modifier.height(16.dp))
        TipsModal(viewModel)
    }
}