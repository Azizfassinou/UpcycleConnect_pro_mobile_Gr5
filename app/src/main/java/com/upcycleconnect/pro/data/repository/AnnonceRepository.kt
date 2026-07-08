package com.upcycleconnect.pro.data.repository

import com.upcycleconnect.pro.data.api.UpcycleApi
import com.upcycleconnect.pro.data.models.AnnonceDto

class AnnonceRepository(
    private val api: UpcycleApi
) {
    suspend fun getAnnonces(type: String? = null): List<AnnonceDto> {
        return api.getAnnonces(type)
    }

    suspend fun getAnnonce(id: Int): AnnonceDto {
        return api.getAnnonce(id)
    }
}
