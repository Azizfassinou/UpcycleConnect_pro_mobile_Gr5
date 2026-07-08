package com.upcycleconnect.pro.data.models

import com.google.gson.annotations.SerializedName

data class AnnonceDto(
    val id: Int,
    val titre: String,
    val description: String,
    val type: String,
    @SerializedName("prix_ht")
    val prixHt: Double?,
    val statut: String,
    val photos: List<PhotoDto>?
)

data class PhotoDto(
    val id: Int,
    val chemin: String,
    val principale: Boolean
)
