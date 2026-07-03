package com.altarih.simulator

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.altarih.simulator.model.SurveyAnswers
import com.altarih.simulator.navigation.Screen
import com.altarih.simulator.ui.home.HomeScreen
import com.altarih.simulator.ui.result.ResultScreen
import com.altarih.simulator.ui.survey.SurveyScreen
import com.altarih.simulator.ui.theme.TarihSimulatoruTheme
import com.altarih.simulator.viewmodel.SurveyViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            TarihSimulatoruTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    AppNavHost()
                }
            }
        }
    }
}

@androidx.compose.runtime.Composable
fun AppNavHost() {
    val navController = rememberNavController()
    var lastAnswers by remember { mutableStateOf(SurveyAnswers()) }

    NavHost(navController = navController, startDestination = Screen.Home.route) {
        composable(Screen.Home.route) {
            HomeScreen(onStartClick = {
                navController.navigate(Screen.Survey.route)
            })
        }
        composable(Screen.Survey.route) {
            val surveyViewModel: SurveyViewModel = viewModel()
            SurveyScreen(
                viewModel = surveyViewModel,
                onFinished = {
                    lastAnswers = surveyViewModel.answers
                    navController.navigate(Screen.Result.route)
                }
            )
        }
        composable(Screen.Result.route) {
            ResultScreen(
                answers = lastAnswers,
                onRestart = {
                    navController.popBackStack(Screen.Home.route, inclusive = false)
                }
            )
        }
    }
}
