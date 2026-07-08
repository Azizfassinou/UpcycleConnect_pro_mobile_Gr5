package com.upcycleconnect.pro.ui.projets

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.upcycleconnect.pro.data.models.ProjetDto
import com.upcycleconnect.pro.data.repository.ProjetRepository

@Composable
fun ProjetsScreen(
    projetRepository: ProjetRepository
) {
    var projets by remember { mutableStateOf<List<ProjetDto>>(emptyList()) }
    var isLoading by remember { mutableStateOf(true) }

    LaunchedEffect(Unit) {
        try {
            projets = projetRepository.getMesProjets()
        } catch (e: Exception) {
        } finally {
            isLoading = false
        }
    }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("Mes Projets", style = MaterialTheme.typography.headlineSmall)
            Button(onClick = { /* TODO: Naviguer vers Créer Projet */ }) {
                Text("Nouveau")
            }
        }
        Spacer(modifier = Modifier.height(16.dp))

        if (isLoading) {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator()
            }
        } else if (projets.isEmpty()) {
            Text("Vous n'avez pas encore de projets.")
        } else {
            LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                items(projets) { projet ->
                    Card(modifier = Modifier.fillMaxWidth()) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text(projet.titre, fontWeight = FontWeight.Bold)
                            Text("Score d'impact : ${projet.score}")
                            Text("Déchets valorisés : ${projet.kgDechetsValorises} kg")
                        }
                    }
                }
            }
        }
    }
}
