package com.example.marketpriceappfinal.ui.screens

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.marketpriceappfinal.viewmodel.MainViewModel

@Composable
fun AppNavigation(viewModel: MainViewModel) {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "home") {
        composable("home") {
            ProductListScreen(
                viewModel = viewModel, 
                onNavigateToAdd = { navController.navigate("add") }, 
                onNavigateToComparator = { navController.navigate("comparator") }
            )
        }
        composable("comparator") {
            ComparatorScreen(
                viewModel = viewModel, 
                onNavigateBack = { navController.popBackStack() }
            )
        }
        composable("add") {
            AddEditProductScreen(
                viewModel = viewModel, 
                onNavigateBack = { navController.popBackStack() }
            )
        }
    }
}
