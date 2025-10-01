package com.example.composenavigate

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            SimpleApp()
        }
    }
}

// ✅ Sealed class NavDestination ditaruh di sini
sealed class NavDestinations(val route: String) {
    object Login : NavDestinations("login")
    object Detail : NavDestinations("detail")
}

@Composable
fun SimpleApp() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = NavDestinations.Login.route
    ) {
        composable(NavDestinations.Login.route) {
            LoginScreen(
                onLogin = { navController.navigate(NavDestinations.Detail.route) },
                onRegister = { navController.navigate(NavDestinations.Detail.route) }
            )
        }
        composable(NavDestinations.Detail.route) {
            DetailScreen(
                nim = "225150600111000",
                nama = "Olivia Putri",
                email = "olivia@mail.com",
                alamat = "Jl. Contoh No. 123",
                onDaftar = { navController.navigate(NavDestinations.Login.route) }
            )
        }
    }
}
