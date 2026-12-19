package com.example.a209532_khairunyasminnabila_drnorizal_project1

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable

object Routes {
    const val HOME = "home"
    const val DETAIL = "detail/{itemId}"
    const val SAVED = "saved"
    const val PROFILE = "profile"
    const val ADD_ITEM = "add_item" // Route baru untuk AddItemScreen

    fun detailRoute(itemId: Int): String {
        return "detail/$itemId"
    }
}

@Composable
fun ThriftNavGraph(navController: NavHostController, viewModel: ThriftViewModel) {
    NavHost(navController = navController, startDestination = Routes.HOME) {

        // 1. SKRIN HOME
        composable(Routes.HOME) {
            HomeScreen(viewModel = viewModel, navController = navController)
        }

        // 2. SKRIN ADD ITEM (BARU)
        composable(Routes.ADD_ITEM) {
            AddItemScreen(viewModel = viewModel, navController = navController)
        }

        // 3. SKRIN DETAIL
        composable(Routes.DETAIL) { backStackEntry ->
            val itemId = backStackEntry.arguments?.getString("itemId")?.toIntOrNull() ?: 0
            val item = viewModel.getItemById(itemId)

            if (item != null) {
                DetailScreen(
                    item = item,
                    onBackClick = { navController.popBackStack() },
                    isSaved = item.id in viewModel.savedItemIds,
                    onSaveClick = { viewModel.toggleSave(item.id) }
                )
            }
        }

        // 4. SKRIN SAVED
        composable(Routes.SAVED) {
            SavedScreen(viewModel = viewModel, navController = navController)
        }

        // 5. SKRIN PROFILE
        composable(Routes.PROFILE) {
            ProfileScreen(navController = navController)
        }
    }
}