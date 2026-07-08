package com.upcycleconnect.pro.data.models

import com.google.gson.annotations.SerializedName

data class LoginRequest(
    val email: String,
    @SerializedName("mot_de_passe")
    val motDePasse: String
)

data class LoginResponse(
    val token: String,
    val user: UserDto
)

data class UserDto(
    val id: Int,
    val nom: String,
    val prenom: String,
    val email: String,
    val roles: List<String>
)
