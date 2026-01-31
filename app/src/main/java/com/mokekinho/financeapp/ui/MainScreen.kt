package com.mokekinho.financeapp.ui

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.rememberNavController
import com.mokekinho.financeapp.navigation.AppNavigation
import com.mokekinho.financeapp.ui.elements.LoginScreen

@Composable
fun MainScreen(
    modifier: Modifier = Modifier
) {

    val navController = rememberNavController()

    AppNavigation(
        navController = navController,
        modifier = Modifier
            .fillMaxSize()
    )
}