package com.example.esanworks

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.NavType
import androidx.navigation.navArgument

@Composable
fun SetupNavGraph() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "input") {

        //Formulario
        composable("input") {
            LoanInputScreen { cuota, monto, interes ->
                // Navega a la ruta "result" pasando los valores como texto
                navController.navigate("result/$cuota/$monto/$interes")
            }
        }

        //Resultados
        composable(
            "result/{cuota}/{monto}/{interes}",
            arguments = listOf(
                navArgument("cuota") { type = NavType.StringType },
                navArgument("monto") { type = NavType.StringType },
                navArgument("interes") { type = NavType.StringType }
            )
        ) { backStack ->
            LoanResultScreen(
                cuota = backStack.arguments?.getString("cuota")?.toDoubleOrNull() ?: 0.0,
                monto = backStack.arguments?.getString("monto")?.toDoubleOrNull() ?: 0.0,
                interes = backStack.arguments?.getString("interes")?.toDoubleOrNull() ?: 0.0,
                onBack = { navController.popBackStack() }
            )
        }
    }
}