package com.example.ujianpraktikumfix.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.ujianpraktikumfix.screen.CollectionScreen
import com.example.ujianpraktikumfix.screen.HomeScreen
import com.example.ujianpraktikumfix.screen.LoginScreen
import com.example.ujianpraktikumfix.screen.ProfileScreen
import com.example.ujianpraktikumfix.screen.RegisterScreen
import com.example.ujianpraktikumfix.screen.ResultScreen
import com.example.ujianpraktikumfix.model.viewModel.BooksViewModel
import com.example.ujianpraktikumfix.screen.UpdateProfileScreen

@Composable
fun SetupNavGraph(
    navController: NavHostController,
    modifier: Modifier = Modifier,
    userToken: String,
    viewModel: BooksViewModel
) {
    // Membuat NavHost untuk mengatur semua rute
    NavHost(
        navController = navController,
        startDestination = Screen.Login.route, // Halaman awal aplikasi
        modifier = modifier
    ) {

        // Halaman Home
        composable(
            route = Screen.Home.route
        ) {
            HomeScreen(navController)
        }

        // Halaman Result, membutuhkan parameter "title"
        composable(
            route = "result/{id_book}/{title}/{desc}/{image}",
            arguments = listOf(
                navArgument("id_book") { type = NavType.StringType},
                navArgument("title") { type = NavType.StringType },
                navArgument("desc") { type = NavType.StringType },
                navArgument("image") { type = NavType.StringType }
            )
        ) { backStackEntry ->
            val idbook = backStackEntry.arguments?.getString("id_book") ?: ""
            val title = backStackEntry.arguments?.getString("title") ?: ""
            val desc = backStackEntry.arguments?.getString("desc") ?: ""
            val image = backStackEntry.arguments?.getString("image") ?: ""
            ResultScreen(
                id_book = idbook,
                title = title,
                description = desc,
                imageUrl = image,
                navController = navController,
                viewModel = viewModel,
                userToken = userToken)
        }

        // Halaman Login
        composable(route = Screen.Login.route) {
            LoginScreen(navController)
        }

        // Halaman Register
        composable(route = Screen.Register.route) {
            RegisterScreen(navController)
        }

        //Halaman CollectionScreen
        composable(route = Screen.Collection.route) {
            CollectionScreen(
                navController = navController,
                viewModel = viewModel,
                userToken = userToken
            )
            }


        }
}