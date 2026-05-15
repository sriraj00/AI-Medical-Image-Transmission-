package com.example.myapplication.ui.navigation

sealed class Screen(val route: String) {
    object Splash : Screen("splash")
    object Landing : Screen("landing")
    object Login : Screen("login")
    object Register : Screen("register")
    object Dashboard : Screen("dashboard")
    object Upload : Screen("upload")
    object Processing : Screen("processing")
    object Results : Screen("results")
    object DoctorDashboard : Screen("doctor_dashboard")
}
