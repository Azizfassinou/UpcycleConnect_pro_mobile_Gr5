package com.upcycleconnect.pro.data.repository

import com.upcycleconnect.pro.data.api.UpcycleApi
import com.upcycleconnect.pro.data.models.*

class ProjetRepository(
    private val api: UpcycleApi
) {
    suspend fun getMesProjets(): List<ProjetDto> {
        return api.getMesProjets()
    }

    suspend fun createProjet(
        titre: String, 
        description: String, 
        impactCo2Kg: Double, 
        kgDechetsValorises: Double
    ): CreateProjetResponse {
        return api.createProjet(CreateProjetRequest(titre, description, impactCo2Kg, kgDechetsValorises))
    }

    suspend fun addEtapeProjet(projetId: Int, titre: String, description: String): EtapeDto {
        return api.addEtapeProjet(projetId, CreateEtapeRequest(titre, description))
    }

    suspend fun publierProjet(projetId: Int): ApiMessageResponse {
        return api.publierProjet(projetId)
    }
}
