package com.upcycleconnect.pro.data.repository

import com.upcycleconnect.pro.data.api.UpcycleApi
import com.upcycleconnect.pro.data.api.TokenProvider
import com.upcycleconnect.pro.data.models.LoginRequest
import com.upcycleconnect.pro.data.models.LoginResponse

class AuthRepository(
    private val api: UpcycleApi,
    private val tokenProvider: TokenProvider
) {
    suspend fun login(email: String, motDePasse: String): LoginResponse {
        val response = api.login(LoginRequest(email, motDePasse))
        tokenProvider.saveToken(response.token)
        return response
    }

    suspend fun saveToken(token: String) {
        tokenProvider.saveToken(token)
    }

    suspend fun logout() {
        tokenProvider.clearToken()
    }
}
