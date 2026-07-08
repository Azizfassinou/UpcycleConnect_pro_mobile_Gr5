package com.upcycleconnect.pro.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.upcycleconnect.pro.data.repository.AnnonceRepository
import com.upcycleconnect.pro.data.repository.AuthRepository
import com.upcycleconnect.pro.data.repository.ProjetRepository
import com.upcycleconnect.pro.data.repository.ScannerRepository
import com.upcycleconnect.pro.ui.home.HomeScreen
import com.upcycleconnect.pro.ui.login.LoginScreen
import com.upcycleconnect.pro.ui.scanner.ScannerScreen

@Composable
fun AppNavigation(
    authRepository: AuthRepository,
    annonceRepository: AnnonceRepository,
    projetRepository: ProjetRepository,
    scannerRepository: ScannerRepository
) {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "login") {
        composable("login") {
            LoginScreen(
                authRepository = authRepository,
                onLoginSuccess = { token ->
                    navController.navigate("home") {
                        popUpTo("login") { inclusive = true }
                    }
                }
            )
        }
        
        composable("home") {
            HomeScreen(
                annonceRepository = annonceRepository,
                projetRepository = projetRepository,
                onNavigateToScanner = {
                    navController.navigate("scanner")
                }
            )
        }
        
        composable("scanner") {
            ScannerScreen(
                scannerRepository = scannerRepository,
                onNavigateBack = {
                    navController.popBackStack()
                }
            )
        }
    }
}
