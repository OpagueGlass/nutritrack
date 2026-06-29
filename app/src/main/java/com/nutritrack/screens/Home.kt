package com.nutritrack.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.outlined.KeyboardArrowRight
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import com.nutritrack.R
import com.nutritrack.data.viewModels.HomeViewModel
import com.nutritrack.navigation.BottomBar
import com.nutritrack.navigation.Screen


@Composable
fun HomeScreen(navController: NavHostController) {
    val context = LocalContext.current
    val viewModel: HomeViewModel = viewModel(factory = HomeViewModel.HomeViewModelFactory(context))
    Scaffold(
        bottomBar = { BottomBar(navController) },
        modifier = Modifier.fillMaxSize()
    ) { innerPadding ->
        HomeContent(viewModel, Modifier.padding(innerPadding), navController)

    }
}


@Composable
fun HomeContent(viewModel: HomeViewModel, modifier: Modifier, navController: NavHostController) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState())
    ) {
        Text("Hello,", color = Color.Gray)
        Text(viewModel.name, fontWeight = FontWeight.Bold, fontSize = 32.sp)
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                "You've already filled in your Food Intake Questionnaire, but you can change " +
                        "details here:",
                modifier = Modifier.fillMaxWidth(0.75F),
                fontSize = 12.sp
            )
            Button(
                onClick = {
                    navController.navigate(Screen.Questionnaire.route)
                },
                shape = RoundedCornerShape(8.dp),
                contentPadding = PaddingValues(12.dp, 8.dp)
            ) {
                Icon(Icons.Default.Edit, contentDescription = "Edit Icon")
                Spacer(Modifier.width(8.dp))
                Text("Edit")
            }
        }
        Image(
            painter = painterResource(R.drawable.home_image),
            contentDescription = "Home Image",
            modifier = Modifier
                .height(288.dp)
                .fillMaxWidth()
        )
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("My Score", fontWeight = FontWeight.Bold, fontSize = 20.sp)
            TextButton(
                onClick = {
                    navController.navigate(Screen.Insights.route)
                },
                contentPadding = PaddingValues(0.dp),
                colors = ButtonDefaults.textButtonColors(contentColor = Color.Gray)
            ) {
                Text("See All Scores")
                Spacer(Modifier.width(8.dp))
                Icon(
                    Icons.AutoMirrored.Outlined.KeyboardArrowRight,
                    contentDescription = "Insights Icon"
                )
            }
        }
        Spacer(Modifier.height(4.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(48.dp)
                        .background(Color(241, 244, 247), shape = CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = "Up Arrow Icon",
                        tint = Color.DarkGray,
                        modifier = Modifier
                            .size(24.dp)
                            .graphicsLayer(rotationZ = 90f)
                    )
                }
                Spacer(modifier = Modifier.width(8.dp))
                Text("Your Food Quality Score")
            }
            Text(
                "${viewModel.score}/100",
                fontWeight = FontWeight.Bold,
                color = Color(77, 151, 70),
                modifier = Modifier.padding(8.dp)
            )
        }
        Spacer(Modifier.height(24.dp))
        HorizontalDivider(color = Color.LightGray)
        Spacer(Modifier.height(16.dp))
        Text("What is the Food Quality Score?", fontWeight = FontWeight.Bold)
        Text(
            "Your Food Quality Score provides a snapshot of how well your eating patterns " +
                    "align with established food guidelines, helping you identify both strengths " +
                    "and opportunities for improvement in you diet.\n\n" +
                    "This personalized measurement considers various food groups including " +
                    "vegetables, fruits, whole grains, and proteins to give you practical " +
                    "insights for making healthier food choices.",
            fontSize = 12.sp
        )
    }
}