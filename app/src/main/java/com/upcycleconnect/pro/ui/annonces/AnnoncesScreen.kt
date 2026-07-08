package com.upcycleconnect.pro.ui.annonces

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.upcycleconnect.pro.data.models.AnnonceDto
import com.upcycleconnect.pro.data.repository.AnnonceRepository

@Composable
fun AnnoncesScreen(
    annonceRepository: AnnonceRepository,
    onAnnonceClick: (Int) -> Unit,
    onScanClick: () -> Unit
) {
    var annonces by remember { mutableStateOf<List<AnnonceDto>>(emptyList()) }
    var isLoading by remember { mutableStateOf(true) }
    var errorMessage by remember { mutableStateOf<String?>(null) }

    LaunchedEffect(Unit) {
        try {
            annonces = annonceRepository.getAnnonces()
        } catch (e: Exception) {
            errorMessage = e.message
        } finally {
            isLoading = false
        }
    }

    Scaffold(
        floatingActionButton = {
            FloatingActionButton(onClick = onScanClick) {
                // Utilisation de Icons.Default.Add car QrCodeScanner nécessite la bibliothèque material-icons-extended
                Icon(Icons.Default.Add, contentDescription = "Scanner")
            }
        }
    ) { paddingValues ->
        Column(modifier = Modifier.fillMaxSize().padding(paddingValues).padding(16.dp)) {
            Text("Annonces disponibles", style = MaterialTheme.typography.headlineSmall, modifier = Modifier.padding(bottom = 16.dp))

            if (isLoading) {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    CircularProgressIndicator()
                }
            } else if (errorMessage != null) {
                Text(text = "Erreur : $errorMessage", color = MaterialTheme.colorScheme.error)
            } else if (annonces.isEmpty()) {
                Text("Aucune annonce disponible pour le moment.")
            } else {
                LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(annonces) { annonce ->
                        AnnonceItem(annonce = annonce, onClick = { onAnnonceClick(annonce.id) })
                    }
                }
            }
        }
    }
}

@Composable
fun AnnonceItem(annonce: AnnonceDto, onClick: () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth().clickable(onClick = onClick),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = annonce.titre, fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleMedium)
            Spacer(modifier = Modifier.height(4.dp))
            Text(text = "Type : ${annonce.type}")
            if (annonce.type == "vente" && annonce.prixHt != null) {
                Text(text = "Prix : ${annonce.prixHt} € HT")
            }
            Spacer(modifier = Modifier.height(4.dp))
            Text(text = annonce.description, maxLines = 2, style = MaterialTheme.typography.bodyMedium)
        }
    }
}
