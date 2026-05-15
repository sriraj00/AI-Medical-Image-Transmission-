package com.example.myapplication.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.myapplication.ui.screens.splash.SplashScreen
import com.example.myapplication.ui.screens.auth.LoginScreen
import com.example.myapplication.ui.screens.auth.RegisterScreen
import com.example.myapplication.ui.screens.dashboard.DashboardScreen
import com.example.myapplication.ui.screens.upload.UploadScreen
import com.example.myapplication.ui.screens.processing.ProcessingScreen
import com.example.myapplication.ui.screens.results.ResultsScreen
import com.example.myapplication.ui.screens.doctor.DoctorDashboardScreen
import com.example.myapplication.ui.screens.LandingScreen

import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.myapplication.ui.screens.upload.MedicalImageViewModel

@Composable
fun NavGraph(navController: NavHostController) {
    val medicalViewModel: MedicalImageViewModel = viewModel()

    NavHost(
        navController = navController,
        startDestination = Screen.Splash.route
    ) {
        composable(Screen.Splash.route) {
            SplashScreen(navController)
        }
        composable(Screen.Landing.route) {
            LandingScreen(navController)
        }
        composable(Screen.Login.route) {
            LoginScreen(navController)
        }
        composable(Screen.Register.route) {
            RegisterScreen(navController)
        }
        composable(Screen.Dashboard.route) {
            DashboardScreen(navController)
        }
        composable(Screen.Upload.route) {
            UploadScreen(navController, medicalViewModel)
        }
        composable(Screen.Processing.route) {
            ProcessingScreen(navController)
        }
        composable(Screen.Results.route) {
            ResultsScreen(navController, medicalViewModel)
        }
        composable(Screen.DoctorDashboard.route) {
            DoctorDashboardScreen(navController)
        }
    }
}
