package com.mokekinho.financeapp.manager

import com.mokekinho.financeapp.data.FinanceRepository
import jakarta.inject.Inject
import jakarta.inject.Singleton
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

@Singleton // vou criar so um desse
class AuthManager @Inject constructor(
    private val tokenManager: TokenManager
){
    private val _state = MutableStateFlow(isLogged()) // aqui vai receber um boolean true ou false

    val state: StateFlow<Boolean> = _state.asStateFlow()

    fun isLogged() = tokenManager.getToken() != null

    fun logOut(){
        tokenManager.clearToken() // vou remover o token
        _state.value = false // estou mudadno o valor, usuario deslogado
    }

    fun logIn(
        token: String
    ){
        tokenManager.saveToken(token)
        _state.value = true // mudando o estado
    }

}