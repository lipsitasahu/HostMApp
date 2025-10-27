package com.example.hostmapp

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.hostmapp.screen.dashboard.DashboardScreen
import com.example.hostmapp.screen.settings.SettingsScreen
import viewmodel.DashboardViewModel
import viewmodel.SettingsViewModel

class MainActivity : ComponentActivity() {

    private val dashboardViewModel = DashboardViewModel()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val settingsViewModel = SettingsViewModel(this)


        val serviceIntent = Intent("com.example.dashboardserviceapp.DASHBOARD_SERVICE")
        serviceIntent.setPackage("com.example.dashboardserviceapp")
        bindService(serviceIntent)

        setContent {
            val navController = rememberNavController()
            NavHost(navController = navController, startDestination = "dashboard") {
                composable("dashboard") {
                    DashboardScreen(
                        viewModel = dashboardViewModel,
                        onSettingsClick = { navController.navigate("settings") }
                    )
                }
                composable("settings") {
                    SettingsScreen(
                        viewModel = settingsViewModel,
                        onBackClick = { navController.popBackStack() }
                    )
                }
            }
        }
    }

    private fun bindService(intent: Intent) {
        dashboardViewModel.bindService(this)
    }

    override fun onDestroy() {
        dashboardViewModel.unbindService(this)
        super.onDestroy()
    }
}
