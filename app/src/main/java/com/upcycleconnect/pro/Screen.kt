package com.upcycleconnect.pro

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.upcycleconnect.pro.data.repository.*
import com.upcycleconnect.pro.ui.login.LoginScreen
import com.upcycleconnect.pro.ui.annonces.AnnoncesScreen
import com.upcycleconnect.pro.ui.scanner.ScannerScreen

sealed class Screen(val route: String) {
    object Login : Screen("login")
    object Annonces : Screen("annonces")
    object Scanner : Screen("scanner")
}

@Composable
fun AppNavigation(
    authRepository: AuthRepository,
    annonceRepository: AnnonceRepository,
    projetRepository: ProjetRepository,
    scannerRepository: ScannerRepository
) {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = Screen.Login.route) {
        composable(Screen.Login.route) {
            LoginScreen(
                authRepository = authRepository,
                onLoginSuccess = { token ->
                    navController.navigate(Screen.Annonces.route) {
                        popUpTo(Screen.Login.route) { inclusive = true }
                    }
                }
            )
        }

        composable(Screen.Annonces.route) {
            AnnoncesScreen(
                annonceRepository = annonceRepository,
                onAnnonceClick = { annonceId ->
                    // Logique pour le clic sur une annonce si nécessaire
                },
                onScanClick = {
                    navController.navigate(Screen.Scanner.route)
                }
            )
        }

        composable(Screen.Scanner.route) {
            ScannerScreen(
                scannerRepository = scannerRepository,
                onNavigateBack = {
                    navController.popBackStack()
                }
            )
        }
    }
}
