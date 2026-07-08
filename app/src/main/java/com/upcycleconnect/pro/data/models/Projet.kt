package com.upcycleconnect.pro.data.models

import com.google.gson.annotations.SerializedName

data class ProjetDto(
    val id: Int,
    val titre: String,
    val description: String,
    @SerializedName("impact_co2_kg")
    val impactCo2Kg: Double,
    @SerializedName("kg_dechets_valorises")
    val kgDechetsValorises: Double,
    val score: Double,
    val etapes: List<EtapeDto>?
)

data class CreateProjetRequest(
    val titre: String,
    val description: String,
    @SerializedName("impact_co2_kg")
    val impactCo2Kg: Double,
    @SerializedName("kg_dechets_valorises")
    val kgDechetsValorises: Double
)

data class CreateProjetResponse(
    val id: Int,
    val message: String
)

data class EtapeDto(
    val id: Int,
    val titre: String,
    val description: String
)

data class CreateEtapeRequest(
    val titre: String,
    val description: String
)
