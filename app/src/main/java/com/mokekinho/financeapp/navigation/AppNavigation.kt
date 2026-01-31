package com.mokekinho.financeapp.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.mokekinho.financeapp.ui.elements.HomeScreen
import com.mokekinho.financeapp.ui.elements.LoginScreen
import com.mokekinho.financeapp.ui.state.AuthViewModel
import kotlinx.serialization.Serializable
import javax.inject.Inject

@Composable
fun AppNavigation(
    navController: NavHostController,
    modifier: Modifier = Modifier,
    viewModel: AuthViewModel = hiltViewModel()
) {

    val isLogged by viewModel.state.collectAsStateWithLifecycle()

    LaunchedEffect(isLogged) { //se o valor mudar ele vai navegar pra tela de login ou home dependendo da cituação
        if (isLogged) {
            navController.navigate(HomeNav) {
                popUpTo(LoginNav) { inclusive = true }
            }
        } else {
            navController.navigate(LoginNav) {
                popUpTo(HomeNav) { inclusive = true }
            }
        }
    }

    NavHost(
        navController = navController,
        startDestination = LoginNav
    ) {
        composable<LoginNav> {
            LoginScreen(modifier)
        }
        composable<HomeNav> {
            HomeScreen(modifier)
        }
    }
}

@Serializable
object LoginNav

@Serializable
object HomeNav