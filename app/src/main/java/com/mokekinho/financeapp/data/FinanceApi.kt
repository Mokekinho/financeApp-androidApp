package com.mokekinho.financeapp.data

import com.mokekinho.financeapp.data.dto.LoginRequest
import com.mokekinho.financeapp.data.dto.LoginResponse
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST

interface FinanceApi {

    @POST("auth/login")
    suspend fun logIn(
        @Body loginRequest: LoginRequest
    ): LoginResponse

    @GET("auth/me")
    suspend fun isLogged(): String
}