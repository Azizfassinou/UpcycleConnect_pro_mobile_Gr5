package com.upcycleconnect.pro.data.api

import com.upcycleconnect.pro.data.models.*
import retrofit2.http.*

interface UpcycleApi {

    @POST("auth/login")
    suspend fun login(
        @Body request: LoginRequest
    ): LoginResponse

    @GET("annonces")
    suspend fun getAnnonces(
        @Query("type") type: String? = null
    ): List<AnnonceDto>

    @GET("annonces/{id}")
    suspend fun getAnnonce(
        @Path("id") id: Int
    ): AnnonceDto

    @PUT("conteneurs/demandes/{id}/scanner")
    suspend fun scannerCodeBarcode(
        @Path("id") demandeId: Int,
        @Body request: ScanRequest
    ): ApiMessageResponse

    @PUT("conteneurs/scanner")
    suspend fun scannerCodeBarcodeDirect(
        @Body request: ScanRequest
    ): ApiMessageResponse

    @GET("projets/mes-projets")
    suspend fun getMesProjets(): List<ProjetDto>

    @POST("projets")
    suspend fun createProjet(
        @Body request: CreateProjetRequest
    ): CreateProjetResponse

    @POST("projets/{id}/etapes")
    suspend fun addEtapeProjet(
        @Path("id") projetId: Int,
        @Body request: CreateEtapeRequest
    ): EtapeDto

    @PUT("projets/{id}/publier")
    suspend fun publierProjet(
        @Path("id") projetId: Int
    ): ApiMessageResponse
}
