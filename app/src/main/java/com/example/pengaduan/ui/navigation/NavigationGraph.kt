package com.example.pengaduan.ui.navigation

import androidx.compose.runtime.Composable
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.pengaduan.ui.screen.FormPengaduanScreen
import com.example.pengaduan.ui.screen.LoginScreen
import com.example.pengaduan.ui.screen.RegisterScreen
import com.example.pengaduan.ui.screen.PengaduanListScreen
import com.example.pengaduan.viewmodel.PengaduanViewModel

sealed class Screen(val route: String) {
    object Login : Screen("login")
    object Register : Screen("register")
    object PengaduanList : Screen("pengaduan_list")
    object FormPengaduan : Screen("formPengaduan?pengaduanId={pengaduanId}")
}

@Composable
fun NavigationGraph(navController: NavHostController) {
    NavHost(navController = navController, startDestination = Screen.Login.route) {

        composable(Screen.Login.route) {
            LoginScreen(navController = navController)
        }

        composable(Screen.Register.route) {
            RegisterScreen(navController = navController)
        }

        composable(Screen.PengaduanList.route) {
            val viewModel: PengaduanViewModel = hiltViewModel()
            PengaduanListScreen(navController, viewModel)
        }

        composable(
            route = "formPengaduan?pengaduanId={pengaduanId}",
            arguments = listOf(
                navArgument("pengaduanId") {
                    type = NavType.IntType
                    defaultValue = -1
                }
            )
        ) { backStackEntry ->
            val pengaduanId = backStackEntry.arguments?.getInt("pengaduanId") ?: -1
            val viewModel: PengaduanViewModel = hiltViewModel()
            FormPengaduanScreen(
                pengaduanId = if (pengaduanId == -1) null else pengaduanId,
                navController = navController,
                viewModel = viewModel
            )
        }

    }
}
