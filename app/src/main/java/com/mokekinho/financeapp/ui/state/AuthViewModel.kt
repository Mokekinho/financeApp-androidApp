package com.mokekinho.financeapp.ui.state

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.mokekinho.financeapp.data.FinanceRepository
import com.mokekinho.financeapp.manager.AuthManager
import dagger.hilt.android.lifecycle.HiltViewModel
import jakarta.inject.Inject
import kotlinx.coroutines.launch

@HiltViewModel
class AuthViewModel @Inject constructor(
    private val authManager: AuthManager,
    private val financeRepository: FinanceRepository
) : ViewModel() {

    val state = authManager.state

    init {
        isLogged()
    }

    fun login(token: String) = authManager.logIn(token)

    fun logout() = authManager.logOut()

    fun isLogged(){ // TODO  remover isso aquui, quando o endpoint do home estiver disponivel

        viewModelScope.launch {
            try {
                financeRepository.isLogged()
            }
            catch (e: Exception){
                // nao quero fazer nada
            }
        }
    }
}