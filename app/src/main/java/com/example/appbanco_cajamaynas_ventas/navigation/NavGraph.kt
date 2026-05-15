package com.example.appbanco_cajamaynas_ventas.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.appbanco_cajamaynas_ventas.view.auth.LoginOficialScreen
import com.example.appbanco_cajamaynas_ventas.view.home.CarteraDiariaScreen
import com.example.appbanco_cajamaynas_ventas.viewmodel.AuthOficialViewModel
import com.example.appbanco_cajamaynas_ventas.viewmodel.CarteraViewModel

object Routes {
    const val LOGIN_OFICIAL = "login_oficial"
    const val CARTERA_DIARIA = "cartera_diaria"
}

@Composable
fun NavGraph() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Routes.LOGIN_OFICIAL
    ) {
        composable(Routes.LOGIN_OFICIAL) {
            val authViewModel: AuthOficialViewModel = viewModel()

            LoginOficialScreen(
                viewModel = authViewModel,
                onLoginSuccess = {
                    navController.navigate(Routes.CARTERA_DIARIA) {
                        popUpTo(Routes.LOGIN_OFICIAL) {
                            inclusive = true
                        }
                    }
                }
            )
        }

        composable(Routes.CARTERA_DIARIA) {
            val carteraViewModel: CarteraViewModel = viewModel()

            CarteraDiariaScreen(
                viewModel = carteraViewModel,
                onLogout = {
                    navController.navigate(Routes.LOGIN_OFICIAL) {
                        popUpTo(Routes.CARTERA_DIARIA) {
                            inclusive = true
                        }
                    }
                }
            )
        }
    }
}