package com.mokekinho.financeapp.data

import com.mokekinho.financeapp.data.dto.LoginRequest
import com.mokekinho.financeapp.data.dto.LoginResponse
import com.mokekinho.financeapp.manager.AuthManager
import com.mokekinho.financeapp.manager.TokenManager
import jakarta.inject.Inject

class FinanceRepository @Inject constructor(
    private val financeApi: FinanceApi,
    private val authManager: AuthManager
) {

    suspend fun logIn(
        loginRequest: LoginRequest
    ): LoginResponse{
        val response = financeApi.logIn(loginRequest)

        authManager.logIn(response.token) // to salvando o token

        return response
    }

    suspend fun isLogged() = financeApi.isLogged()
}