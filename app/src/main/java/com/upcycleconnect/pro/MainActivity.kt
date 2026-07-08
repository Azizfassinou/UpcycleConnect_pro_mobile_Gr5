package com.upcycleconnect.pro

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import com.upcycleconnect.pro.data.api.RetrofitClient
import com.upcycleconnect.pro.data.repository.*
import com.upcycleconnect.pro.navigation.AppNavigation
import com.upcycleconnect.pro.ui.theme.UpcycleConnectProTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val tokenProvider = DataStoreTokenProvider(this)
        val api = RetrofitClient.createUpcycleApi(tokenProvider)

        val authRepository = AuthRepository(api, tokenProvider)
        val annonceRepository = AnnonceRepository(api)
        val projetRepository = ProjetRepository(api)
        val scannerRepository = ScannerRepository(api)

        setContent {
            UpcycleConnectProTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    AppNavigation(
                        authRepository = authRepository,
                        annonceRepository = annonceRepository,
                        projetRepository = projetRepository,
                        scannerRepository = scannerRepository
                    )
                }
            }
        }
    }
}
