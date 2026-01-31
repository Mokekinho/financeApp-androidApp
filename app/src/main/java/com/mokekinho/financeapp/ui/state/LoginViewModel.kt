package com.mokekinho.financeapp.ui.state

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.mokekinho.financeapp.data.FinanceRepository
import com.mokekinho.financeapp.data.dto.LoginRequest
import com.mokekinho.financeapp.data.dto.LoginResponse
import dagger.hilt.android.lifecycle.HiltViewModel
import jakarta.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class LoginState(
    val username: String = "",
    val password: String = "",
    val token: String? = null,
    val isLoading: Boolean = false,
    val error: String? = null,
)

sealed class LoginEvent{
    data class OnUsernameChanged(val username: String): LoginEvent()
    data class OnPasswordChanged(val password: String): LoginEvent()
}

@HiltViewModel
class LoginViewModel @Inject constructor(
    private val financeRepository: FinanceRepository
): ViewModel(){

    private val _state = MutableStateFlow(LoginState())
    val state: StateFlow<LoginState> = _state.asStateFlow()
    fun logIn(){
        viewModelScope.launch {
            try{
                _state.update {
                    it.copy(
                        isLoading = true,
                        error = null
                    )
                }

                val loginResponse = financeRepository.logIn(
                    loginRequest = LoginRequest(
                        name = _state.value.username,
                        password = _state.value.password
                    )
                )
                _state.update {
                    it.copy(
                        isLoading = false,
                        error = null,

                        token = loginResponse.token
                    )
                }


            }
            catch (e: Exception){
                _state.update {
                    it.copy(
                        isLoading = false,
                        error = e.message
                    )
                }
            }
        }
    }

    fun onEvent(event: LoginEvent){
        when(event){
            is LoginEvent.OnUsernameChanged -> {
                _state.update {
                    it.copy(
                        username = event.username
                    )
                }
            }
            is LoginEvent.OnPasswordChanged -> {
                _state.update {
                    it.copy(
                        password = event.password
                    )
                }
            }
        }
    }
}