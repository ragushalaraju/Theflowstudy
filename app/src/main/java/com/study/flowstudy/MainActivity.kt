package com.study.flowstudy

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.study.flowstudy.signup.SignupScreen
import com.study.flowstudy.ui.theme.FlowStudyTheme
import com.study.flowstudy.verification.AccountVerificationScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            FlowStudyTheme {
                NavigationStack()
            }
        }
    }
}

@Composable
fun NavigationStack() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "signup") {
        composable(route = "signup") {
            SignupScreen(navController = navController)
        }

        composable(route = "verification") {
            AccountVerificationScreen()
        }
    }
}