package com.mokekinho.financeapp.ui.elements

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.mokekinho.financeapp.ui.state.LoginEvent
import com.mokekinho.financeapp.ui.state.LoginViewModel

@Composable
fun LoginScreen(
    modifier: Modifier = Modifier,
    viewModel: LoginViewModel = hiltViewModel()
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    val token = state.token

    val username = state.username
    val password = state.password
    val error = state.error

    Column(
        modifier = modifier
            .fillMaxSize()
        ,
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text(token ?: "")

        if(error != null){
            Text(
                text = "Username/Password Incorrect: $error",
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.error
            )
        }

        OutlinedTextField(
            value = username,
            onValueChange = {
                viewModel.onEvent(LoginEvent.OnUsernameChanged(it))
            },
            label = {
                Text("Username")
            }
        )
        OutlinedTextField(
            value = password,
            onValueChange = {
                viewModel.onEvent(LoginEvent.OnPasswordChanged(it))
            },
            label = {
                Text("Password")
            }
        )
        Button(
            onClick = {
                viewModel.logIn()
            }
        ) {
            Text("Login")
        }
    }

}