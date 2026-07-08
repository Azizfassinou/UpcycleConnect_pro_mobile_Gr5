package com.upcycleconnect.pro.ui.home

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.upcycleconnect.pro.data.repository.AnnonceRepository
import com.upcycleconnect.pro.data.repository.ProjetRepository
import com.upcycleconnect.pro.ui.annonces.AnnoncesScreen
import com.upcycleconnect.pro.ui.projets.ProjetsScreen

@Composable
fun HomeScreen(
    annonceRepository: AnnonceRepository,
    projetRepository: ProjetRepository,
    onNavigateToScanner: () -> Unit
) {
    val navController = rememberNavController()
    var selectedItem by remember { mutableIntStateOf(0) }
    val items = listOf("Annonces", "Projets")

    Scaffold(
        bottomBar = {
            NavigationBar {
                NavigationBarItem(
                    icon = { Icon(Icons.Filled.List, contentDescription = "Annonces") },
                    label = { Text("Annonces") },
                    selected = selectedItem == 0,
                    onClick = {
                        selectedItem = 0
                        navController.navigate("annonces")
                    }
                )
                NavigationBarItem(
                    icon = { Icon(Icons.Filled.Build, contentDescription = "Projets") },
                    label = { Text("Projets") },
                    selected = selectedItem == 1,
                    onClick = {
                        selectedItem = 1
                        navController.navigate("projets")
                    }
                )
            }
        },
        floatingActionButton = {
            FloatingActionButton(onClick = onNavigateToScanner) {
                Icon(Icons.Filled.ShoppingCart, contentDescription = "Scanner un objet")
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = "annonces",
            modifier = Modifier.padding(innerPadding)
        ) {
            composable("annonces") {
                AnnoncesScreen(
                    annonceRepository = annonceRepository,
                    onAnnonceClick = { /* TODO Detail */ },
                    onScanClick = onNavigateToScanner
                )
            }
            composable("projets") {
                ProjetsScreen(projetRepository = projetRepository)
            }
        }
    }
}
