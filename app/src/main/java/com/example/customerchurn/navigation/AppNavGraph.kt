package com.example.customerchurn.navigation

import androidx.compose.runtime.Composable
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.customerchurn.ui.form.FormScreen
import com.example.customerchurn.ui.form.FormViewModel
import com.example.customerchurn.ui.result.ResultScreen

object Routes {
    const val FORM = "form"
    const val RESULT = "result"
}

@Composable
fun AppNavGraph(navController: NavHostController) {
    val formViewModel: FormViewModel = hiltViewModel()

    NavHost(
        navController = navController,
        startDestination = Routes.FORM
    ) {
        composable(Routes.FORM) {
            FormScreen(navController, viewModel = formViewModel)
        }
        composable(Routes.RESULT) {
            ResultScreen(
                viewModel = formViewModel,
                navController = navController
            )
        }
    }
}
