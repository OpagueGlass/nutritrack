package com.nutritrack.screens

import android.content.Context
import android.content.Intent
import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.ThumbUp
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.LocalMinimumInteractiveComponentEnforcement
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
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
import com.nutritrack.data.viewModels.InsightsViewModel
import com.nutritrack.navigation.BottomBar
import com.nutritrack.navigation.Screen

@Composable
fun InsightsScreen(navController: NavHostController) {
    val context = LocalContext.current
    val viewModel: InsightsViewModel =
        viewModel(factory = InsightsViewModel.InsightsViewModelFactory(context))
    Scaffold(
        topBar = { TopBar("Insights: Food Score") },
        bottomBar = { BottomBar(navController) },
        modifier = Modifier.fillMaxSize()
    ) { innerPadding ->
        InsightsContent(context, viewModel, Modifier.padding(innerPadding), navController)
    }

}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CustomSlider(modifier: Modifier, value: Float) {
    CompositionLocalProvider(LocalMinimumInteractiveComponentEnforcement provides false) {
        Slider(
            value = value,
            onValueChange = {},
            enabled = false,
            steps = 9,
            colors = SliderDefaults.colors(
                disabledThumbColor = Color.White,
                disabledActiveTrackColor = MaterialTheme.colorScheme.primary,
                disabledInactiveTrackColor = MaterialTheme.colorScheme.secondary,
                disabledActiveTickColor = Color.White,
                disabledInactiveTickColor = Color.Gray
            ),
            thumb = {
                Box(
                    modifier = Modifier
                        .size(24.dp)
                        .background(Color.White, shape = CircleShape)
                        .border(
                            1.dp,
                            MaterialTheme.colorScheme.primary,
                            shape = CircleShape
                        )
                )
            },
            modifier = modifier
        )
    }
}


@Composable
fun InsightsContent(
    context: Context,
    viewModel: InsightsViewModel,
    modifier: Modifier,
    navController: NavHostController
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState())
    ) {
        viewModel.scores.forEach {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(it.first, modifier = Modifier.fillMaxWidth(0.39F))
                CustomSlider(Modifier.fillMaxWidth(0.78F), it.second)
                Spacer(Modifier.width(4.dp))
                Text(it.third)
            }
            Spacer(Modifier.height(12.dp))
        }
        Spacer(Modifier.height(24.dp))
        Text(
            "Total Food Quality Score",
            fontWeight = FontWeight.Bold,
            fontSize = 24.sp,
            color = Color.DarkGray
        )
        Spacer(Modifier.height(8.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            CustomSlider(Modifier.fillMaxWidth(0.84F), viewModel.scoreProgress)
            Spacer(Modifier.width(4.dp))
            Text("${viewModel.score}/100")
        }
        Spacer(Modifier.height(24.dp))
        Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Button(
                shape = RoundedCornerShape(12.dp),
                contentPadding = PaddingValues(8.dp),
                onClick = {
                    val shareIntent = Intent().apply {
                        action = Intent.ACTION_SEND
                        putExtra(
                            Intent.EXTRA_TEXT,
                            "My total food quality score is ${viewModel.score}/100"
                        )
                        type = "text/plain"
                    }
                    context.startActivity(Intent.createChooser(shareIntent, "Share via"))
                }
            ) {
                Icon(Icons.Default.Share, contentDescription = "Share")
                Spacer(Modifier.width(8.dp))
                Text("Share with someone")
            }
        }
        Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Button(
                shape = RoundedCornerShape(12.dp),
                contentPadding = PaddingValues(8.dp),
                onClick = {
                    navController.navigate(Screen.NutriCoach.route)
                }
            ) {
                Icon(Icons.Default.ThumbUp, contentDescription = "Improve diet")
                Spacer(Modifier.width(8.dp))
                Text("Improve my diet!")
            }
        }
    }
}